package com.bytedance.android.xr.ringtone.ui.select.page.viewholder;

import X.C0BGP;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.graphics.PorterDuff;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.common.utils.UExKt;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRingToneNormalViewHolder extends RecyclerView.ViewHolder {
    public static final float l = UExKt.dp(8);
    public final XrRingToneMediatorViewModel a;
    public final RemoteImageView b;
    public final View c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final View f;
    public final DuxImageView g;
    public final DuxTextView h;
    public Music i;
    public final MusicPlayingAnimationView j;
    public final int k;

    public final void h2(boolean z) {
        DuxImageView duxImageView = this.g;
        if (duxImageView != null) {
            duxImageView.setSelected(z);
            if (z) {
                duxImageView.clearColorFilter();
            } else {
                duxImageView.setColorFilter(ResourcesCompat.getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f062549, null), PorterDuff.Mode.SRC_IN);
            }
        }
    }

    public final void i2(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        View view = this.c;
        int i5 = 0;
        if (view != null) {
            if (z) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            view.setVisibility(i4);
        }
        View view2 = this.f;
        if (view2 != null) {
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view2.setVisibility(i3);
        }
        DuxImageView duxImageView = this.g;
        if (duxImageView != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            duxImageView.setVisibility(i2);
        }
        DuxTextView duxTextView = this.d;
        int i6 = UserPublishActiveness.INVALID_VALUE;
        if (duxTextView != null) {
            duxTextView.setSelected(z);
            if (z) {
                i = this.k;
            } else {
                i = UserPublishActiveness.INVALID_VALUE;
            }
            duxTextView.setMaxWidth(i);
        }
        DuxTextView duxTextView2 = this.e;
        if (duxTextView2 != null) {
            if (z) {
                i6 = this.k;
            }
            duxTextView2.setMaxWidth(i6);
        }
        MusicPlayingAnimationView musicPlayingAnimationView = this.j;
        if (musicPlayingAnimationView != null) {
            if (!z) {
                i5 = 8;
            }
            musicPlayingAnimationView.setVisibility(i5);
            if (z) {
                musicPlayingAnimationView.LIZ();
            } else {
                musicPlayingAnimationView.LIZIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneNormalViewHolder(View itemView, LifecycleOwner lifeCycleOwner, XrRingToneMediatorViewModel mediratorViewModel) {
        GenericDraweeHierarchy hierarchy;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(mediratorViewModel, "mediratorViewModel");
        this.a = mediratorViewModel;
        this.k = (int) (UIUtils.getScreenWidth(itemView.getContext()) - UExKt.dp(ReportExperiment.MASK_REPORT));
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_n);
        this.b = remoteImageView;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_o);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2qi_res_0x7f0abaa6);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p3_res_0x7f0aba93);
        this.j = (MusicPlayingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbn);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hp4);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cqe);
        this.h = duxTextView;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ck6);
        this.g = duxImageView;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(l));
        }
        mediratorViewModel.h.observe(lifeCycleOwner, new C0BGP(new ALambdaS920S0100000_36(this, 63)));
        mediratorViewModel.j.observe(lifeCycleOwner, new C0BGP(new ALambdaS920S0100000_36(this, 64)));
        mediratorViewModel.f.observe(lifeCycleOwner, new C0BGP(new ALambdaS920S0100000_36(this, 65)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS43S0100000_6(this, 322));
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS19S0200000_6(this, itemView, 58));
        }
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS43S0100000_6(this, 323));
        }
    }
}
