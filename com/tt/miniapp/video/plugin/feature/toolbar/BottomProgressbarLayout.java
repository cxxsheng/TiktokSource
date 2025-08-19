package com.tt.miniapp.video.plugin.feature.toolbar;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.util.VideoUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class BottomProgressbarLayout extends BaseVideoToolbar {
    public int mDuration;
    public ProgressBar mProgressBar;

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getLayoutId(Bundle bundle) {
        return R.layout.__res_0x7f0d24fe;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public int getRootId() {
        return R.id.nrq;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public List<View> getCloneableViewList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mProgressBar);
        return arrayList;
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void reset() {
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar != null) {
            progressBar.setProgress(0);
            this.mProgressBar.setSecondaryProgress(0);
        }
    }

    public void updateBuffer(int i) {
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar != null) {
            progressBar.setSecondaryProgress(i);
        }
    }

    public void setProgress(int i) {
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar != null) {
            progressBar.setProgress(VideoUtils.timeToPercent(i, this.mDuration));
        }
    }

    public void setProgressBarColor(int i) {
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) this.mProgressBar.getProgressDrawable()).findDrawableByLayerId(android.R.id.progress);
        if (drawableFindDrawableByLayerId != null) {
            drawableFindDrawableByLayerId.setColorFilter(i, PorterDuff.Mode.SRC);
        }
    }

    public void updateTime(int i, int i2) {
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar != null) {
            this.mDuration = i2;
            progressBar.setProgress(VideoUtils.timeToPercent(i, i2));
        }
    }

    @Override // com.tt.miniapp.video.plugin.feature.toolbar.BaseVideoToolbar
    public void initView(Context context, ViewGroup viewGroup) throws Throwable {
        super.initView(context, viewGroup);
        View view = this.mRootView;
        if (view == null) {
            return;
        }
        this.mProgressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nrq);
    }
}
