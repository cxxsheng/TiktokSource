package com.bytedance.android.xr.ringtone.ui.select.page.viewholder;

import X.C0BGQ;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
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
import com.ss.android.ugc.aweme.music.network.bean.SearchMusic;
import com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrRingToneSearchItemViewHolder extends RecyclerView.ViewHolder {
    public static final float q = UExKt.dp(8);
    public final XrRingToneMediatorViewModel a;
    public final ViewGroup b;
    public final RemoteImageView c;
    public final View d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final View i;
    public final View j;
    public final DuxImageView k;
    public final DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public SearchMusic f7407m;
    public final MusicPlayingAnimationView n;
    public final RecyclerView o;
    public final int p;

    public final void h2(boolean z) {
        DuxImageView duxImageView = this.k;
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
        View view = this.d;
        int i5 = 0;
        if (view != null) {
            if (z) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            view.setVisibility(i4);
        }
        View view2 = this.j;
        if (view2 != null) {
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            view2.setVisibility(i3);
        }
        DuxImageView duxImageView = this.k;
        if (duxImageView != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            duxImageView.setVisibility(i2);
        }
        DuxTextView duxTextView = this.e;
        if (duxTextView != null) {
            duxTextView.setSelected(z);
            if (z) {
                i = this.p;
            } else {
                i = UserPublishActiveness.INVALID_VALUE;
            }
            duxTextView.setMaxWidth(i);
        }
        MusicPlayingAnimationView musicPlayingAnimationView = this.n;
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
    public XrRingToneSearchItemViewHolder(View itemView, LifecycleOwner lifeCycleOwner, XrRingToneMediatorViewModel mediratorViewModel) {
        GenericDraweeHierarchy hierarchy;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(mediratorViewModel, "mediratorViewModel");
        this.a = mediratorViewModel;
        this.p = (int) (UIUtils.getScreenWidth(itemView.getContext()) - UExKt.dp(ReportExperiment.MASK_REPORT));
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_n);
        this.c = remoteImageView;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_o);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2qi_res_0x7f0abaa6);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p3_res_0x7f0aba93);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p__res_0x7f0aba9d);
        this.n = (MusicPlayingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbn);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hp4);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3in_res_0x7f0abfb4);
        this.o = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u6z);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_s_res_0x7f0a0cac);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cqe);
        this.l = duxTextView;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._14h_res_0x7f0ab68c);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ck6);
        this.k = duxImageView;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(q));
        }
        mediratorViewModel.h.observe(lifeCycleOwner, new C0BGQ(new ALambdaS920S0100000_36(this, 66)));
        mediratorViewModel.j.observe(lifeCycleOwner, new C0BGQ(new ALambdaS920S0100000_36(this, 67)));
        mediratorViewModel.f.observe(lifeCycleOwner, new C0BGQ(new ALambdaS920S0100000_36(this, 68)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS43S0100000_6(this, 324));
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS19S0200000_6(this, itemView, 59));
        }
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS43S0100000_6(this, 325));
        }
    }
}
