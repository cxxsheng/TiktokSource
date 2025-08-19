package com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor;

import X.AbstractC1339370kqi;
import X.C0XNL;
import X.C1331590keA;
import X.C1339240kqV;
import X.C1339270kqY;
import X.C1339290kqa;
import X.C1339350kqg;
import X.C1339360kqh;
import X.C1339430kqo;
import X.C1347180l3J;
import X.C1347420l3h;
import X.C780180UcH;
import X.InterfaceC1339410kqm;
import Y.ACListenerS49S0100000_12;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.QuickFlowOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.musicact.MusicActivityController;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class FeedBottomMusicAnchorLayout extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final C1347180l3J a;
    public final C1339360kqh b;
    public final MusicActivityController c;
    public final C1331590keA d;
    public final C1347420l3h e;
    public final C1339430kqo f;
    public View g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedBottomMusicAnchorLayout(Context context) {
        this(context, null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedBottomMusicAnchorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setParams(VideoItemParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        EventBusWrapper.register(this);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        EventBusWrapper.unregister(this);
        this.c.LIZ();
        super.onDetachedFromWindow();
    }

    public final void setNormalContentDescription(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C1347180l3J c1347180l3J = this.a;
        c1347180l3J.getClass();
        c1347180l3J.LJFF.setContentDescription(content);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.fee6.FeedBottomMusicAnchorLayout", "com_ss_android_ugc_aweme_feed_widget_feedbottommusicanchor_FeedBottomMusicAnchorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void receivePageChangedEvent(C780180UcH data) {
        Music music;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.LIZLLL) {
            MusicActivityController musicActivityController = this.c;
            musicActivityController.getClass();
            View view = musicActivityController.LIZIZ;
            if (view != null && view.getVisibility() == 0) {
                Aweme aweme = data.LIZIZ;
                Music music2 = null;
                if (aweme != null) {
                    music = aweme.getMusic();
                } else {
                    music = null;
                }
                C1339240kqV c1339240kqV = musicActivityController.LIZJ;
                if (c1339240kqV != null) {
                    music2 = c1339240kqV.LIZJ;
                }
                if (Intrinsics.areEqual(music, music2)) {
                    musicActivityController.LJI();
                }
            }
        }
    }

    public final void LIZ(C1339240kqV c1339240kqV) {
        View view = this.g;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        C1339290kqa c1339290kqa = MusicAnchorType.Companion;
        Aweme aweme = c1339240kqV.LIZ;
        Music music = c1339240kqV.LIZJ;
        Boolean bool = c1339240kqV.LIZLLL;
        String str = c1339240kqV.LIZIZ;
        Boolean boolValueOf = Boolean.valueOf(c1339240kqV.LJI);
        Boolean boolValueOf2 = Boolean.valueOf(c1339240kqV.LJII);
        c1339290kqa.getClass();
        MusicAnchorType musicAnchorTypeLIZ = C1339290kqa.LIZ(aweme, music, bool, str, boolValueOf, boolValueOf2);
        if (musicAnchorTypeLIZ == null) {
            return;
        }
        switch (C1339270kqY.LIZ[musicAnchorTypeLIZ.ordinal()]) {
            case 1:
                LJ(c1339240kqV);
                this.a.LIZ();
                LIZ();
                this.c.LIZ();
                this.e.LIZ();
                this.f.LIZ();
                break;
            case 2:
                this.a.LJ(c1339240kqV);
                LIZ();
                this.c.LIZ();
                LIZ();
                this.e.LIZ();
                this.f.LIZ();
                break;
            case 3:
                LJ(c1339240kqV);
                this.a.LIZ();
                this.c.LIZ();
                LIZ();
                this.e.LIZ();
                this.f.LIZ();
                break;
            case 4:
                this.c.LJ(c1339240kqV);
                this.a.LIZ();
                LIZ();
                LIZ();
                this.e.LIZ();
                this.f.LIZ();
                break;
            case 5:
            case 6:
            case 7:
                this.e.LJ(c1339240kqV);
                this.c.LIZ();
                this.a.LIZ();
                LIZ();
                LIZ();
                this.f.LIZ();
                break;
            case 8:
                this.f.LJ(c1339240kqV);
                this.a.LIZ();
                LIZ();
                this.c.LIZ();
                LIZ();
                this.e.LIZ();
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0kqf] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0kqh] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0keA] */
    public FeedBottomMusicAnchorLayout(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        if (((Boolean) QuickFlowOptAB.LIZ.getValue()).booleanValue()) {
            C1339350kqg.LIZ.LIZIZ(R.layout.__res_0x7f0d08e4, 0, 3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09e2, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rsx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = new C1347180l3J((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._45q_res_0x7f0ac9a9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        final ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = new AbstractC1339370kqi(viewStub) { // from class: X.0kqh
            public static final /* synthetic */ int LJI = 0;
            public final ViewStub LJFF;

            @Override // X.AbstractC1339370kqi
            public final View LIZIZ() {
                View viewInflate = this.LJFF.inflate();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, this.LIZLLL);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
                return viewInflate;
            }

            {
                Intrinsics.checkNotNullParameter(viewStub, "viewStub");
                this.LJFF = viewStub;
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._45__res_0x7f0ac9c2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = new MusicActivityController((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new InterfaceC1339410kqm() { // from class: X.0kqf
            @Override // X.InterfaceC1339410kqm
            public final void LIZ(boolean z) {
                if (z) {
                    View view = this.LIZ.g;
                    if (view != null) {
                        view.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                View view2 = this.LIZ.g;
                if (view2 == null || view2.getAlpha() == 1.0f) {
                    return;
                }
                view2.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                InterpolatorC836940Wld interpolatorC836940Wld = MusicActivityController.LJIILL;
                viewPropertyAnimatorAnimate.setInterpolator(MusicActivityController.LJIILL).alpha(1.0f).setDuration(300L).start();
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._444_res_0x7f0ac98f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        final ViewStub viewStub2 = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = new AbstractC1339370kqi(viewStub2) { // from class: X.0keA
            public static final /* synthetic */ int LJII = 0;
            public final ViewStub LJFF;
            public View LJI;

            @Override // X.AbstractC1339370kqi
            public final View LIZIZ() {
                View viewInflate = this.LJFF.inflate();
                Context context2 = viewInflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                float fDip2Px = UIUtils.dip2Px(context2, 4.0f);
                float[] fArr = new float[8];
                int i2 = 0;
                do {
                    fArr[i2] = fDip2Px;
                    i2++;
                } while (i2 < 8);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pio);
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewInflate.getResources(), R.color.__res_0x7f06116c), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewInflate.getResources(), R.color.__res_0x7f06116b)});
                gradientDrawable.setCornerRadii(fArr);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackground(gradientDrawable);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2a3_res_0x7f0ab834)).setText(viewInflate.getResources().getString(R.string.__res_0x7f113628));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS49S0100000_12(this, 66));
                this.LJI = viewInflate;
                Intrinsics.checkNotNull(viewInflate);
                return viewInflate;
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
            @Override // X.AbstractC1339370kqi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL() {
                /*
                    r18 = this;
                    com.ss.android.ugc.aweme.services.external.DuetMobEventConfig r4 = new com.ss.android.ugc.aweme.services.external.DuetMobEventConfig
                    java.lang.String r5 = "duet_entrance_show"
                    r3 = r18
                    X.0kqV r2 = r3.LIZJ
                    r1 = 0
                    if (r2 == 0) goto L6c
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
                    if (r0 == 0) goto L13
                    java.lang.String r6 = r0.duetOriginItemId
                    if (r6 != 0) goto L1b
                L13:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
                    if (r0 == 0) goto L6c
                    java.lang.String r6 = r0.getAid()
                L1b:
                    X.0kqV r0 = r3.LIZJ
                    if (r0 == 0) goto L6a
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
                    if (r0 == 0) goto L6a
                    java.lang.String r7 = r0.getAid()
                L27:
                    X.0kqV r0 = r3.LIZJ
                    if (r0 == 0) goto L68
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
                    if (r0 == 0) goto L68
                    java.lang.Integer r0 = r0.duration
                    if (r0 == 0) goto L68
                    int r8 = r0.intValue()
                L37:
                    java.lang.String r9 = "click_icon_chorus"
                    X.0kqV r0 = r3.LIZJ
                    if (r0 == 0) goto L66
                    java.lang.String r10 = r0.LIZIZ
                L3f:
                    r11 = 0
                    if (r0 == 0) goto L44
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.LIZ
                L44:
                    int r0 = X.C21629519e6.LIZJ(r1)
                    java.lang.Integer r17 = java.lang.Integer.valueOf(r0)
                    r2 = r4
                    java.lang.String r15 = "duet"
                    r12 = r11
                    r13 = r11
                    r14 = r11
                    r16 = r11
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                    com.ss.android.ugc.aweme.services.IExternalService$Companion r1 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                    r0 = 1
                    com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r1, r11, r0, r11)
                    com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService r0 = r0.duetAndDuetSingService()
                    r0.mobEvent(r2)
                    return
                L66:
                    r10 = r1
                    goto L3f
                L68:
                    r8 = 0
                    goto L37
                L6a:
                    r7 = r1
                    goto L27
                L6c:
                    r6 = r1
                    goto L1b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1331590keA.LIZLLL():void");
            }

            {
                Intrinsics.checkNotNullParameter(viewStub2, "viewStub");
                this.LJFF = viewStub2;
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._46a_res_0x7f0ac9c3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = new C1347420l3h((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = new C1339430kqo((SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
    }
}
