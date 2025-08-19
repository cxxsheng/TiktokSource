package com.ss.android.ugc.aweme.fund.redpacket.preview;

import X.AbstractC2184481AUp;
import X.C1AV1;
import X.C2184461AUn;
import X.C2184571AUy;
import X.C2185381AYb;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS33S0200000_20;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.preview.RedPacketPreviewDetailPanel;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.utils.VideoPlayHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class RedPacketPreviewDetailPanel extends AbstractC2184481AUp {
    public final RedPacketCoverPreviewActivity c;
    public final View d;
    public final ImageView e;
    public final AppBarLayout f;
    public final CollapsingToolbarLayout g;
    public final RelativeLayout h;
    public final ImageView i;
    public final KeepSurfaceTextureView j;
    public final LinearLayout k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f10291m;
    public final LinearLayout n;
    public final DuxTextView o;
    public final DuxTextView p;
    public final RedPacketReceiveActivity.PanelType q;
    public VideoPlayHelper r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f10292t;

    @Override // X.AbstractC2184481AUp
    public final View LJIIJ() {
        return this.d;
    }

    @Override // X.AbstractC2184481AUp
    public final RedPacketReceiveActivity.PanelType LJIIJJI() {
        return this.q;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIIIZZ() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        VideoPlayHelper videoPlayHelper = this.r;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILJJIL() {
        VideoPlayHelper videoPlayHelper = this.r;
        if (videoPlayHelper != null && !videoPlayHelper.LIZJ()) {
            this.s = true;
            VideoPlayHelper videoPlayHelper2 = this.r;
            if (videoPlayHelper2 != null) {
                videoPlayHelper2.LJI(true);
            }
            VideoPlayHelper videoPlayHelper3 = this.r;
            if (videoPlayHelper3 != null) {
                videoPlayHelper3.LIZLLL();
            }
        }
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILL() {
        if (this.s) {
            this.s = false;
            VideoPlayHelper videoPlayHelper = this.r;
            if (videoPlayHelper != null) {
                videoPlayHelper.LJI(false);
            }
            VideoPlayHelper videoPlayHelper2 = this.r;
            if (videoPlayHelper2 != null) {
                videoPlayHelper2.LJ();
            }
        }
    }

    @Override // X.AbstractC2184481AUp
    public final boolean LJIILLIIL() {
        C2184571AUy.LIZJ(this.d, this.c._$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e), new ALambdaS851S0100000_20(this, 432));
        return false;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIJ() {
        if (this.b.getVisibility() != 0) {
            return;
        }
        C2184571AUy.LJIIJ(this.f, this.f10292t, new C1AV1() { // from class: X.1AUr
            @Override // X.C1AV1
            public final void onEndCallback() {
            }

            @Override // X.C1AV1
            public final void onStartCallback() {
                C2184571AUy.LJIIJ(this.LIZ.l, 30, null, 300L);
                RedPacketPreviewDetailPanel redPacketPreviewDetailPanel = this.LIZ;
                C2184571AUy.LJIIJ(redPacketPreviewDetailPanel.g, redPacketPreviewDetailPanel.f10292t, null, 300L);
            }
        }, 300L);
        this.n.setAlpha(1.0f);
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIJI() {
        if (this.b.getVisibility() != 0) {
            return;
        }
        C2184571AUy.LJIIJ(this.f, 540, new C1AV1() { // from class: X.1AUq
            @Override // X.C1AV1
            public final void onEndCallback() {
            }

            @Override // X.C1AV1
            public final void onStartCallback() {
                C2184571AUy.LJIIJ(this.LIZ.l, 40, null, 300L);
                C2184571AUy.LJIIJ(this.LIZ.g, LivePhotoEditExperiments.DEFAULT, null, 300L);
                KeepSurfaceTextureView keepSurfaceTextureView = this.LIZ.j;
                RedPacketUtils.LIZ.getClass();
                ObjectAnimator.ofFloat(keepSurfaceTextureView, "translationY", 0.0f, RedPacketUtils.LJ(80.0f)).setDuration(300L).start();
            }
        }, 300L);
        this.k.setVisibility(8);
        this.n.setAlpha(0.15f);
    }

    public final <T extends View> T LJIJJ(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIL(C2185381AYb params) {
        C2184461AUn c2184461AUn;
        Intrinsics.checkNotNullParameter(params, "params");
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if ((params instanceof C2184461AUn) && (c2184461AUn = (C2184461AUn) params) != null) {
            this.b.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = UIUtils.getStatusBarHeight(this.c);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, marginLayoutParams);
            for (AppCompatTextView appCompatTextView : CollectionsKt__CollectionsKt.listOf((Object[]) new DuxTextView[]{this.p, this.o})) {
                RedPacketUtils.LIZ.getClass();
                appCompatTextView.setTypeface(RedPacketUtils.LIZIZ, 0);
            }
            String str = c2184461AUn.LJIIIIZZ;
            if (str != null && str.length() != 0) {
                Intrinsics.checkNotNull(str);
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.i);
                frescoLoadParams.LIZLLL = str;
                frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
                frescoLoadParams.LJJIIJ = ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.im_red_packet_card_bg);
                frescoLoadParams.setCallerId("cause_RedPacketCoverPreviewActivity");
                ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            }
            String str2 = c2184461AUn.LJII;
            if (str2 != null && str2.length() != 0) {
                Intrinsics.checkNotNull(str2);
                this.j.setVisibility(0);
                VideoPlayHelper videoPlayHelper = new VideoPlayHelper(String.valueOf(str2.hashCode()));
                videoPlayHelper.LIZIZ(this.j, str2);
                this.r = videoPlayHelper;
                TimonTransmit.android_view_View_postDelayed(this.j, new Runnable() { // from class: X.1AUs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoPlayHelper videoPlayHelper2 = this.a.r;
                        if (videoPlayHelper2 != null) {
                            videoPlayHelper2.LJ();
                        }
                    }
                }, 300L);
            }
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 580);
            redPacketUtils.getClass();
            aLambdaS877S0100000_46.invoke();
            ImageView imageView = this.e;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS33S0200000_20(this, imageView, 62));
            LinearLayout linearLayout = this.k;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, this, 586));
            C2184571AUy.LIZLLL(this.n);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketPreviewDetailPanel(RedPacketCoverPreviewActivity activity, ViewGroup container) throws Throwable {
        super(container, activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        this.c = activity;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d1b23, container, true);
        this.d = LJIJJ(R.id.oep);
        this.e = (ImageView) LJIJJ(R.id.iv_back);
        this.f = (AppBarLayout) LJIJJ(R.id.m5a);
        this.g = (CollapsingToolbarLayout) LJIJJ(R.id._0rn_res_0x7f0aae2b);
        this.h = (RelativeLayout) LJIJJ(R.id.wb__res_0x7f0a9279);
        this.i = (ImageView) LJIJJ(R.id.kda);
        this.j = (KeepSurfaceTextureView) LJIJJ(R.id.m5d);
        this.k = (LinearLayout) LJIJJ(R.id.cmt);
        this.l = LJIJJ(R.id.kl5);
        this.f10291m = (ImageView) LJIJJ(R.id.m_6_res_0x7f0a597f);
        this.n = (LinearLayout) LJIJJ(R.id.content_layout);
        this.o = (DuxTextView) LJIJJ(R.id.ws__res_0x7f0a9525);
        this.p = (DuxTextView) LJIJJ(R.id._1n9_res_0x7f0ab3fe);
        this.q = RedPacketReceiveActivity.PanelType.PREVIEW_OPEN;
        this.f10292t = 320;
    }
}
