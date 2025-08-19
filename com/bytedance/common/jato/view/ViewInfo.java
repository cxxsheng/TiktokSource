package com.bytedance.common.jato.view;

import android.view.View;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes49.dex */
public class ViewInfo {
    public String activity;
    public long attachedTime;
    public long createTime;
    public long detachedTime;
    public Object extraInfo;
    public long firstAttachedTime;
    public int flags;
    public int id;
    public InflateInfo inflateInfo;
    public long lastLifeChangeTime;
    public long lastLifeTimeDiff;
    public String name;
    public int notified;
    public ViewState preState;
    public long ptr;
    public String scene;
    public ViewState state;
    public int threadId;
    public String threadName;
    public ViewInfoManager.InfoItem viewRef;

    public String getActivity() {
        return this.activity;
    }

    public long getAttachedTime() {
        return this.attachedTime;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public long getDetachedTime() {
        return this.detachedTime;
    }

    public Object getExtraInfo() {
        return this.extraInfo;
    }

    public long getFirstAttachedTime() {
        return this.firstAttachedTime;
    }

    public int getId() {
        return this.id;
    }

    public InflateInfo getInflateInfo() {
        return this.inflateInfo;
    }

    public long getLastLifeChangeTime() {
        return this.lastLifeChangeTime;
    }

    public long getLastLifeTimeDiff() {
        return this.lastLifeTimeDiff;
    }

    public String getName() {
        return this.name;
    }

    public ViewState getPreState() {
        return this.preState;
    }

    public long getPtr() {
        return this.ptr;
    }

    public String getScene() {
        return this.scene;
    }

    public ViewState getState() {
        return this.state;
    }

    public int getThreadId() {
        return this.threadId;
    }

    public String getThreadName() {
        return this.threadName;
    }

    public ViewInfo() {
        ViewState viewState = ViewState.Unknown;
        this.state = viewState;
        this.preState = viewState;
    }

    public View getView() {
        ViewInfoManager.InfoItem infoItem = this.viewRef;
        if (infoItem != null) {
            return infoItem.get();
        }
        return null;
    }

    public boolean isFirstAttached() {
        if (this.firstAttachedTime == this.attachedTime) {
            return true;
        }
        return false;
    }

    /* renamed from: com.bytedance.common.jato.view.ViewInfo$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$common$jato$view$ViewState;

        static {
            int[] iArr = new int[ViewState.values().length];
            $SwitchMap$com$bytedance$common$jato$view$ViewState = iArr;
            try {
                iArr[ViewState.Attached.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.v.ViewInfo$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$common$jato$view$ViewState[ViewState.Detached.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.v.ViewInfo$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public void release() {
        this.lastLifeChangeTime = 0L;
        this.lastLifeTimeDiff = 0L;
        this.createTime = 0L;
        this.attachedTime = 0L;
        this.firstAttachedTime = 0L;
        this.detachedTime = 0L;
        this.notified = 0;
        this.ptr = 0L;
        ViewState viewState = ViewState.Unknown;
        this.state = viewState;
        this.preState = viewState;
        this.inflateInfo = null;
        this.viewRef = null;
        this.flags = 0;
        this.threadId = 0;
        this.activity = null;
        this.scene = null;
        this.threadName = null;
        this.extraInfo = null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewInfo{id=");
        sb.append(this.id);
        sb.append(", ptr=");
        sb.append(this.ptr);
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", lastLifeChangeTime=");
        sb.append(this.lastLifeChangeTime);
        sb.append(", lastLifeTimeDiff=");
        sb.append(this.lastLifeTimeDiff);
        sb.append(", notified=");
        sb.append(this.notified);
        sb.append(", inflateInfo=");
        sb.append(this.inflateInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setActivity(String str) {
        this.activity = str;
    }

    public void setExtraInfo(Object obj) {
        this.extraInfo = obj;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setInflateInfo(InflateInfo inflateInfo) {
        this.inflateInfo = inflateInfo;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPtr(long j) {
        this.ptr = j;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public void setThreadId(int i) {
        this.threadId = i;
    }

    public void setThreadName(String str) {
        this.threadName = str;
    }

    public void setViewRef(ViewInfoManager.InfoItem infoItem) {
        this.viewRef = infoItem;
    }

    public void clearFlag(int i) {
        this.flags = (~i) & this.flags;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
        this.lastLifeChangeTime = j;
    }

    public void setFlag(int i) {
        this.flags = i | this.flags;
    }

    public boolean hasFlag(int i) {
        if ((i & this.flags) != 0) {
            return true;
        }
        return false;
    }

    public boolean setState(ViewState viewState) {
        return setState(viewState, TimeUtils.getNow());
    }

    public boolean isNotified(ViewState viewState) {
        if (viewState == null || ((1 << viewState.getValue()) & this.notified) == 0) {
            return false;
        }
        return true;
    }

    public void onStateChange(ViewState viewState, ViewState viewState2) {
        this.flags &= -65536;
    }

    public boolean hasFlags(int i, int i2) {
        if ((i & this.flags) == i2) {
            return true;
        }
        return false;
    }

    public void setFlag(int i, int i2) {
        this.flags = (i & i2) | (this.flags & (~i));
    }

    public boolean setState(ViewState viewState, long j) {
        if (viewState == this.state || viewState == null) {
            return false;
        }
        int value = 1 << viewState.getValue();
        long j2 = this.lastLifeChangeTime;
        if (j2 != 0) {
            this.lastLifeTimeDiff = j - j2;
        }
        this.lastLifeChangeTime = j;
        if (this.createTime == 0) {
            this.createTime = j;
        }
        ViewState viewState2 = this.state;
        this.preState = viewState2;
        this.state = viewState;
        onStateChange(viewState2, viewState);
        int i = AnonymousClass1.$SwitchMap$com$bytedance$common$jato$view$ViewState[viewState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.detachedTime = j;
            }
        } else {
            this.attachedTime = j;
            if (this.firstAttachedTime == 0) {
                this.firstAttachedTime = j;
            }
        }
        int i2 = this.notified;
        if ((i2 & value) != 0) {
            return false;
        }
        this.notified = i2 | value;
        return true;
    }
}
