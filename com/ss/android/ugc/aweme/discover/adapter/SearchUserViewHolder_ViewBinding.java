package com.ss.android.ugc.aweme.discover.adapter;

import X.C0YII;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.widget.AvatarImageWithVerifyAndLive2;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;

/* loaded from: classes15.dex */
public class SearchUserViewHolder_ViewBinding implements Unbinder {
    public C0YII LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        C0YII c0yii = this.LIZ;
        if (c0yii != null) {
            this.LIZ = null;
            c0yii.i = null;
            c0yii.j = null;
            c0yii.k = null;
            c0yii.l = null;
            c0yii.f2575m = null;
            c0yii.getClass();
            c0yii.n = null;
            c0yii.o = null;
            c0yii.p = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public SearchUserViewHolder_ViewBinding(C0YII c0yii, View view) {
        this.LIZ = c0yii;
        c0yii.i = (AvatarImageWithVerifyAndLive2) Utils.findRequiredViewAsType(view, R.id.iv_avatar, "field 'mIvAvator'", AvatarImageWithVerifyAndLive2.class);
        c0yii.j = (LiveCircleView) Utils.findRequiredViewAsType(view, R.id.l_q_res_0x7f0a5322, "field 'mLiveCircle'", LiveCircleView.class);
        c0yii.k = (FollowUserBtn) Utils.findRequiredViewAsType(view, R.id.ch8, "field 'mBtnFollow'", FollowUserBtn.class);
        c0yii.l = (TextView) Utils.findRequiredViewAsType(view, R.id._3i7_res_0x7f0abfc9, "field 'mTvUsername'", TextView.class);
        c0yii.f2575m = (TextView) Utils.findRequiredViewAsType(view, R.id._1q6_res_0x7f0ab473, "field 'mTvAwemeId'", TextView.class);
        Utils.findRequiredViewAsType(view, R.id._1_k_res_0x7f0ab7a8, "field 'mTvFansCnt'", TextView.class);
        c0yii.getClass();
        c0yii.n = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_desc, "field 'mTvDesc'", TextView.class);
        c0yii.o = (TextView) Utils.findRequiredViewAsType(view, R.id._24a_res_0x7f0abcd2, "field 'mTvRecommendReason'", TextView.class);
        c0yii.p = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.iu2, "field 'mFlAvatar'", FrameLayout.class);
    }
}
