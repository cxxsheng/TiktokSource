package com.tt.miniapp.video.plugin.feature.toolbar;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapp.video.base.PreloadVideoMgr;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public abstract class BaseVideoToolbar {
    public View mAddedRootView;
    public List<View> mOldViewList;
    public View mRootView;
    public int mVisibility = UserPublishActiveness.INVALID_VALUE;

    public void changeView(Context context, ViewGroup viewGroup, Bundle bundle) {
    }

    public List<View> getCloneableViewList() {
        return null;
    }

    public abstract int getLayoutId(Bundle bundle);

    public abstract int getRootId();

    public void reset() {
    }

    public boolean isVisible() {
        if (this.mVisibility == 0) {
            return true;
        }
        return false;
    }

    private void updateVisibility() {
        if (this.mRootView == null) {
            BdpLogger.e("video_BaseVideoToolbar", "updateVisibility, mRootView cannot be null");
        }
        int i = this.mVisibility;
        if (i != Integer.MAX_VALUE) {
            UIUtils.setViewVisibility(this.mRootView, i);
        }
    }

    public void onSaveChangeViewState() {
        this.mOldViewList = new ArrayList();
        List<View> cloneableViewList = getCloneableViewList();
        if (cloneableViewList != null) {
            this.mOldViewList.addAll(cloneableViewList);
        }
    }

    public void onRestoreChangeViewState() {
        int id;
        int id2;
        List<View> list = this.mOldViewList;
        this.mOldViewList = null;
        List<View> cloneableViewList = getCloneableViewList();
        if (cloneableViewList != null && !cloneableViewList.isEmpty() && list != null && !list.isEmpty()) {
            for (View view : cloneableViewList) {
                if (view != null && (id = view.getId()) != -1) {
                    for (View view2 : list) {
                        if (view2 != null && (id2 = view2.getId()) != -1 && id2 == id && view2.getClass() == view2.getClass()) {
                            view.setVisibility(view2.getVisibility());
                            if (view instanceof TextView) {
                                ((TextView) view).setText(((TextView) view2).getText());
                            }
                            if (view instanceof SeekBar) {
                                ProgressBar progressBar = (ProgressBar) view;
                                ProgressBar progressBar2 = (ProgressBar) view2;
                                progressBar.setProgress(progressBar2.getProgress());
                                progressBar.setSecondaryProgress(progressBar2.getSecondaryProgress());
                            }
                        }
                    }
                }
            }
        }
    }

    public void setVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        this.mVisibility = i;
        updateVisibility();
    }

    public void initView(Context context, ViewGroup viewGroup) throws Throwable {
        if (context != null && viewGroup != null) {
            int layoutId = getLayoutId(new Bundle());
            View viewTakeVideoLayout = PreloadVideoMgr.INSTANCE.takeVideoLayout(layoutId);
            if (viewTakeVideoLayout == null) {
                viewTakeVideoLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutId, viewGroup, false);
            }
            this.mRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewTakeVideoLayout, getRootId());
            viewGroup.addView(viewTakeVideoLayout);
            this.mAddedRootView = viewTakeVideoLayout;
        }
    }

    public void invalidate(Context context, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        if (context != null && viewGroup != null) {
            onSaveChangeViewState();
            int iIndexOfChild = viewGroup.indexOfChild(this.mAddedRootView);
            View view = this.mAddedRootView;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(bundle), viewGroup, false);
            this.mRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, getRootId());
            if (iIndexOfChild != -1) {
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, iIndexOfChild);
            } else {
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            this.mAddedRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            changeView(context, viewGroup, bundle);
            updateVisibility();
            onRestoreChangeViewState();
        }
    }
}
