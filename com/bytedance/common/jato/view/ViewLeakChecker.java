package com.bytedance.common.jato.view;

import android.view.View;
import com.android.internal.policy.DecorView;
import com.bytedance.common.jato.gc.LightLeakObject;
import com.bytedance.common.jato.view.ViewInfoManager;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes49.dex */
public class ViewLeakChecker implements ViewInfoManager.ViewInfoStatistics<ViewInfo>, LightLeakObject.LeakChecker {
    public static volatile boolean isRunning;
    public long lastCheckTime;
    public long now;
    public int leakTimeThreshold = 60000;
    public int checkInterval = 30000;
    public boolean includeNotAttached = true;
    public final HashSet<ViewInfo> viewInfos = new HashSet<>();
    public int sampleRate = 1;

    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakChecker
    public int sampleRate() {
        return this.sampleRate;
    }

    private void trackLeakViews() {
        if (this.viewInfos.isEmpty()) {
            return;
        }
        Iterator<ViewInfo> it = this.viewInfos.iterator();
        while (it.hasNext()) {
            ViewInfo next = it.next();
            View view = next.getView();
            if (view != null) {
                LightLeakObject.getInstance().addLeakObject(view, new LightLeakObject.LeakInfo(view, next, this, TimeUtils.microToMill(next.getLastLifeChangeTime())));
            }
        }
        this.viewInfos.clear();
    }

    public void checkLeakedViews() {
        long now = TimeUtils.getNow();
        this.now = now;
        if (now - this.lastCheckTime < this.checkInterval * 1000) {
            return;
        }
        synchronized (ViewLeakChecker.class) {
            if (isRunning) {
                return;
            }
            isRunning = true;
            try {
                this.viewInfos.clear();
                ViewInfoManager.getInstance().statistics(this);
                trackLeakViews();
                synchronized (ViewLeakChecker.class) {
                    isRunning = false;
                }
                this.lastCheckTime = this.now;
            } catch (Throwable th) {
                synchronized (ViewLeakChecker.class) {
                    isRunning = false;
                    this.lastCheckTime = this.now;
                    throw th;
                }
            }
        }
    }

    public void setCheckInterval(int i) {
        this.checkInterval = i;
    }

    public void setIncludeNotAttached(boolean z) {
        this.includeNotAttached = z;
    }

    public void setLeakTimeThreshold(int i) {
        this.leakTimeThreshold = i;
    }

    public void setSampleRate(int i) {
        this.sampleRate = i;
    }

    public boolean isLeakView(ViewInfo viewInfo) {
        if ((viewInfo.getState() == ViewState.Detached || (this.includeNotAttached && viewInfo.getState() == ViewState.Created)) && viewInfo.getLastLifeChangeTime() < this.now - (this.leakTimeThreshold * 1000)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.jato.view.ViewInfoManager.ViewInfoStatistics
    public void onViewInfo(ViewInfo viewInfo) {
        View view;
        if (viewInfo == null || viewInfo.hasFlag(1) || !isLeakView(viewInfo) || (view = viewInfo.getView()) == null) {
            return;
        }
        if (view.getParent() == null) {
            this.viewInfos.add(viewInfo);
            viewInfo.setFlag(1);
        } else {
            if (!(view instanceof DecorView)) {
                return;
            }
            this.viewInfos.add(viewInfo);
            viewInfo.setFlag(1);
        }
    }

    @Override // com.bytedance.common.jato.gc.LightLeakObject.LeakChecker
    public LightLeakObject.LeakResult isLeaked(Object obj, LightLeakObject.LeakInfo leakInfo) {
        if (obj instanceof View) {
            ViewInfo viewInfo = (ViewInfo) leakInfo.extraInfo;
            if (viewInfo.getView() != obj) {
                return LightLeakObject.LeakResult.REMOVE_CHECK;
            }
            if (viewInfo.getState() == ViewState.Detached || (this.includeNotAttached && viewInfo.getState() == ViewState.Created)) {
                if (viewInfo.getLastLifeChangeTime() < TimeUtils.getNow() - this.leakTimeThreshold) {
                    return LightLeakObject.LeakResult.LEAK;
                }
                return LightLeakObject.LeakResult.NEXT_CHECK;
            }
            viewInfo.clearFlag(1);
            return LightLeakObject.LeakResult.REMOVE_CHECK;
        }
        return LightLeakObject.LeakResult.REMOVE_CHECK;
    }
}
