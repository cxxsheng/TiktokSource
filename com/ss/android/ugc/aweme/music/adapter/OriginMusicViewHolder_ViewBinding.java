package com.ss.android.ugc.aweme.music.adapter;

import X.C2199591Aw6;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;

/* loaded from: classes42.dex */
public class OriginMusicViewHolder_ViewBinding implements Unbinder {
    public C2199591Aw6 LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C2199591Aw6 c2199591Aw6 = this.LIZ;
        if (c2199591Aw6 != null) {
            this.LIZ = null;
            c2199591Aw6.a = null;
            c2199591Aw6.b = null;
            c2199591Aw6.c = null;
            c2199591Aw6.d = null;
            c2199591Aw6.e = null;
            c2199591Aw6.f = null;
            c2199591Aw6.g = null;
            c2199591Aw6.h = null;
            c2199591Aw6.i = null;
            c2199591Aw6.j = null;
            c2199591Aw6.k = null;
            c2199591Aw6.l = null;
            c2199591Aw6.f4595m = null;
            c2199591Aw6.n = null;
            c2199591Aw6.o = null;
            c2199591Aw6.p = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public OriginMusicViewHolder_ViewBinding(C2199591Aw6 c2199591Aw6, View view) {
        this.LIZ = c2199591Aw6;
        c2199591Aw6.a = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_name, "field 'mNameView'", TextView.class);
        c2199591Aw6.b = (TextView) Utils.findRequiredViewAsType(view, R.id.yxz, "field 'mDurationView'", TextView.class);
        c2199591Aw6.c = (RemoteImageView) Utils.findRequiredViewAsType(view, R.id.wzp, "field 'mCoverView'", RemoteImageView.class);
        c2199591Aw6.d = (ConstraintLayout) Utils.findRequiredViewAsType(view, R.id.wdf, "field 'mRightView'", ConstraintLayout.class);
        c2199591Aw6.e = (ImageView) Utils.findRequiredViewAsType(view, R.id.nlg, "field 'mPlayView'", ImageView.class);
        c2199591Aw6.f = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.wd__res_0x7f0a92c9, "field 'mRlUseContainer'", ViewGroup.class);
        c2199591Aw6.g = (TextView) Utils.findRequiredViewAsType(view, R.id._3im_res_0x7f0abfb3, "field 'mTvUseToShoot'", TextView.class);
        c2199591Aw6.h = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.pua, "field 'mTopView'", LinearLayout.class);
        c2199591Aw6.i = (CheckableImageView) Utils.findRequiredViewAsType(view, R.id.m_m, "field 'mIvMusicCollect'", CheckableImageView.class);
        c2199591Aw6.j = (ProgressBar) Utils.findRequiredViewAsType(view, R.id.s9i, "field 'mProgressBarView'", ProgressBar.class);
        c2199591Aw6.k = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.rs7, "field 'musicItemll'", LinearLayout.class);
        c2199591Aw6.l = (ImageView) Utils.findRequiredViewAsType(view, R.id.rr5, "field 'ivDetail'", ImageView.class);
        c2199591Aw6.f4595m = (TextView) Utils.findRequiredViewAsType(view, R.id._3iu_res_0x7f0abfbb, "field 'txtUserCount'", TextView.class);
        c2199591Aw6.n = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.pez, "field 'mLlChartContainer'", ViewGroup.class);
        Utils.findRequiredViewAsType(view, R.id._1w8_res_0x7f0ab567, "field 'mTvChartNum'", TextView.class);
        Utils.findRequiredViewAsType(view, R.id._1w9_res_0x7f0ab568, "field 'mTvChartNumShadow'", TextView.class);
        Utils.findRequiredViewAsType(view, R.id._1w0_res_0x7f0ab55f, "field 'mTvChartDesc'", TextView.class);
        c2199591Aw6.o = (TextView) Utils.findRequiredViewAsType(view, R.id._4jm_res_0x7f0ac62d, "field 'mVideoTag'", TextView.class);
        c2199591Aw6.p = (LottieAnimationView) Utils.findRequiredViewAsType(view, R.id.pxv, "field 'mPlayLottie'", LottieAnimationView.class);
    }
}
