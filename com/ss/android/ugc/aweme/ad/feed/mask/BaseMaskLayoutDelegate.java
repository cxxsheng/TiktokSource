package com.ss.android.ugc.aweme.ad.feed.mask;

import X.C0YX3;
import X.C10788043r;
import X.C12YW;
import X.C1554350qRS;
import X.C192U;
import X.C193I;
import X.C193J;
import X.C196Y;
import X.C197F;
import X.C197G;
import X.C197J;
import X.C197K;
import X.C19818112Zc;
import X.C21400218iD;
import X.C215161192e;
import X.C21615119bm;
import X.C877410YNk;
import X.C879350YUw;
import X.C930390aD4;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public abstract class BaseMaskLayoutDelegate implements View.OnClickListener {
    public final ViewGroup a;
    public final C215161192e b;
    public final Context c;
    public final Aweme d;
    public final C21615119bm e;
    public final C192U f;
    public final String g;
    public C197G h;
    public boolean i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8497m;

    public abstract void LJIIIIZZ(View view);

    public final TextView LJ() {
        return (TextView) this.j.getValue();
    }

    public final double LIZLLL() {
        AwemeAdData awemeAdData;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && awemeAdData.getUseNewStyleGuide()) {
            return 8.0d;
        }
        return 2.0d;
    }

    public final boolean LIZJ() {
        boolean z;
        C21615119bm c21615119bm = this.e;
        if (c21615119bm != null && c21615119bm.isRealAuthor()) {
            z = false;
        } else {
            z = true;
        }
        if (this.d.isAd() || !z) {
            return false;
        }
        UIUtils.displayToast(this.c, R.string.__res_0x7f110287);
        return true;
    }

    public final void LJFF() throws JSONException {
        this.i = false;
        if (this.e.isAd()) {
            if (C193I.LJIIJJI(this.g)) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d);
                if (awemeRawAdLIZIZ != null) {
                    String creativeId = awemeRawAdLIZIZ.getCreativeIdStr();
                    String logExtra = awemeRawAdLIZIZ.getLogExtra();
                    Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                    C12YW.LIZIZ("replay", creativeId, "background", logExtra);
                }
            } else {
                C12YW.LIZLLL(AwemeRawAdExtensions.LIZIZ(this.d));
            }
        }
        this.f.LIZJ(true, false);
    }

    public void LJII() {
        ViewGroup viewGroup = this.a;
        int paddingLeft = viewGroup.getPaddingLeft();
        int paddingTop = viewGroup.getPaddingTop();
        int paddingRight = viewGroup.getPaddingRight();
        C197K c197k = this.b.LJI;
        C197K c197k2 = null;
        if (c197k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("depend");
            c197k = null;
        }
        int iLIZ = c197k.LIZ();
        C197K c197k3 = this.b.LJI;
        if (c197k3 != null) {
            c197k2 = c197k3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("depend");
        }
        viewGroup.setPadding(paddingLeft, paddingTop, paddingRight, iLIZ - c197k2.LIZIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i1u));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i1t));
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.197D] */
    public void LJIIIZ() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int maskCountdown;
        this.i = true;
        C10788043r.LIZ(LJ());
        C879350YUw c879350YUw = new C879350YUw(UnitUtils.dp2px(LIZLLL()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.__res_0x7f0611a5));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.__res_0x7f061728);
        if (SplashAdServices.LIZIZ().LIZ(this.d)) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.white);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C193I.LIZ(AwemeRawAdExtensions.LIZIZ(this.d)));
        }
        C10788043r.LIZJ(LJ(), c879350YUw, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ != null && (maskCountdown = awemeRawAdLIZIZ.getMaskCountdown() * 1000) > 0) {
            this.h = new C197G(maskCountdown, new C197J() { // from class: X.197D
                @Override // X.C197J
                public final void onCancel() {
                    ((View) this.LIZ.l.getValue()).setVisibility(8);
                }

                @Override // X.C197J
                public final void onStart() {
                    ((View) this.LIZ.l.getValue()).setVisibility(0);
                }

                @Override // X.C197J
                public final void onFinish() throws JSONException {
                    this.LIZ.LJFF();
                    ((View) this.LIZ.l.getValue()).setVisibility(8);
                }

                @Override // X.C197J
                public final void onTick(long j) {
                    ((TextView) this.LIZ.l.getValue()).setText(this.LIZ.c.getString(R.string.__res_0x7f112f4e, Integer.valueOf((int) ((j + LivePhotoEditExperiments.DEFAULT) / 1000))));
                }
            });
        }
        C197G c197g = this.h;
        if (c197g != null) {
            C197F c197f = c197g.LIZIZ;
            if (c197f != null) {
                CallbackContextCarrier.captureAndSet(c197f);
            }
            c197f.start();
            c197g.LIZ.onStart();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJI() throws Resources.NotFoundException {
        String strLIZ;
        TextView textViewLJ;
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.d.isAd()) {
            TextView textViewLJ2 = LJ();
            Aweme aweme = this.d;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getNativeCardType() == 7) {
                strLIZ = this.c.getResources().getString(R.string.__res_0x7f11314f);
            } else {
                strLIZ = C0YX3.LIZ(this.c, this.d, true);
            }
            textViewLJ2.setText(strLIZ);
            if (AwemeRawAdExtensions.LJIIIIZZ(this.d) && C193I.LJIIJJI(this.b.LIZJ()) && (textViewLJ = LJ()) != null) {
                textViewLJ.setText(C877410YNk.LJI(this.a.getContext(), AwemeRawAdExtensions.LIZIZ(this.d), textViewLJ.getContext().getDrawable(R.drawable.__res_0x7f081f87)));
            }
            if (SplashAdServices.LIZIZ().LIZ(this.b.LIZIZ())) {
                LJ().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.__res_0x7f0603d9));
                LJ().setBackground(new C879350YUw(UnitUtils.dp2px(LIZLLL()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.white)));
            } else {
                C879350YUw c879350YUw = new C879350YUw(UnitUtils.dp2px(LIZLLL()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.__res_0x7f0611a5));
                Drawable drawable = c879350YUw;
                if (C193I.LJIILL(AwemeRawAdExtensions.LIZIZ(this.d))) {
                    drawable = c879350YUw;
                    if (!SplashAdServices.LIZIZ().LIZ(this.d)) {
                        Drawable drawableMutate = c879350YUw.mutate();
                        C10788043r.LIZLLL(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.__res_0x7f061728));
                        Intrinsics.checkNotNullExpressionValue(drawableMutate, "tintDrawable(...)");
                        drawable = drawableMutate;
                    }
                }
                LJ().setBackground(drawable);
            }
        }
        TextView textViewLJ3 = LJ();
        Intrinsics.checkNotNullExpressionValue(textViewLJ3, "<get-feedAdDownloadBtn>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLJ3, new ACListenerS16S0200000_2(textViewLJ3, this, 296));
        View view = (View) this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-feedAdReplay>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 297));
        LIZIZ(LJ(), this.k.getValue());
        C10788043r.LIZ(LJ());
        C10788043r.LIZ((View) this.k.getValue());
    }

    public static void LIZIZ(View... btnTypeViews) {
        Intrinsics.checkNotNullParameter(btnTypeViews, "btnTypeViews");
        for (View view : btnTypeViews) {
            if (view != null) {
                view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wcb
                    @Override // android.view.View.AccessibilityDelegate
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.setClassName(Button.class.getName());
                    }
                });
            }
        }
    }

    public final View LIZ(int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i1u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.c), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf;
        User author;
        AwemeRawAd awemeRawAdLIZIZ;
        ViewEventTracker.onViewClick(view);
        C197G c197g = this.h;
        if (c197g != null) {
            c197g.LIZIZ.cancel();
            c197g.LIZ.onCancel();
        }
        if (LIZJ()) {
            return;
        }
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.ic__res_0x7f0a3a0e) {
                if (C193I.LJIIJJI(this.g)) {
                    if (this.d.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d)) != null && awemeRawAdLIZIZ.getAdStyleType() == 11) {
                        C196Y c196y = C196Y.LIZIZ;
                        c196y.LJIIIIZZ(this.d, "homepage_hot");
                        c196y.LJIIIZ(this.d);
                    }
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.d);
                    if (awemeRawAdLIZIZ2 != null && (Intrinsics.areEqual(awemeRawAdLIZIZ2.getType(), "dial") || Intrinsics.areEqual(awemeRawAdLIZIZ2.getType(), "counsel"))) {
                        C21400218iD.LIZJ();
                        CommercializeGlueService.LJJIFFI().LIZLLL(C1554350qRS.LIZ.LIZ(this.d, "bg_more_button", "draw_ad"), this.c).execute();
                        if (Intrinsics.areEqual(awemeRawAdLIZIZ2.getType(), "dial")) {
                            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", "click", String.valueOf(awemeRawAdLIZIZ2.getCreativeId()), awemeRawAdLIZIZ2.getLogExtra(), this.d.getGroupIdForMob(), null);
                            c19818112ZcLIZ.LIZLLL("bg_more_button", "refer");
                            c19818112ZcLIZ.LJIIIZ();
                            ISendTrackService.LIZ.getClass();
                            C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ2.getClickTrackUrlList(), awemeRawAdLIZIZ2.getCreativeId(), awemeRawAdLIZIZ2.getLogExtra());
                            return;
                        }
                        return;
                    }
                    this.f.LIZIZ(26);
                } else {
                    if (this.d.isAd() && (author = this.d.getAuthor()) != null && author.isLive()) {
                        C196Y.LIZIZ.LJIIIIZZ(this.d, this.g);
                    }
                    this.f.LIZIZ(3);
                }
                C192U c192u = this.f;
                C193J c193j = C193J.LIZIZ;
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.d);
                c193j.getClass();
                c192u.LIZJ(C193J.LJ(awemeRawAdLIZIZ3), true);
                return;
            }
            if (numValueOf.intValue() == R.id.idc || numValueOf.intValue() == R.id.idd || numValueOf.intValue() == R.id.idf || numValueOf.intValue() == R.id.ic_) {
                if (this.i) {
                    LJFF();
                    return;
                }
                return;
            }
        }
        LJIIIIZZ(view);
    }

    public BaseMaskLayoutDelegate(ViewGroup feedAdLayout, C215161192e adMaskParams) {
        Intrinsics.checkNotNullParameter(feedAdLayout, "feedAdLayout");
        Intrinsics.checkNotNullParameter(adMaskParams, "adMaskParams");
        this.a = feedAdLayout;
        this.b = adMaskParams;
        Context context = adMaskParams.LIZ;
        C21615119bm c21615119bm = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.c = context;
        this.d = adMaskParams.LIZIZ();
        C21615119bm c21615119bm2 = adMaskParams.LIZJ;
        if (c21615119bm2 != null) {
            c21615119bm = c21615119bm2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("adViewController");
        }
        this.e = c21615119bm;
        this.f = adMaskParams.LIZ();
        this.g = adMaskParams.LIZJ();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 117));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 118));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 116));
        this.f8497m = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 119));
    }
}
