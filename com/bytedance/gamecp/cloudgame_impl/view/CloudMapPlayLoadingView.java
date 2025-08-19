package com.bytedance.gamecp.cloudgame_impl.view;

import X.C0XNL;
import X.C122J;
import X.C124W;
import X.C1420205aP;
import X.C1618880s7X;
import X.C19662011pX;
import X.C197358123l;
import X.C197382124j;
import X.C19756012Bf;
import X.C19756812Bn;
import X.C19756912Bo;
import X.C19758012Bz;
import X.C19776212Iz;
import X.C1EWE;
import X.C826900WPd;
import X.RunnableC197463127m;
import X.RunnableC19756212Bh;
import X.RunnableC19756612Bl;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.GameGiftInfo;
import com.bytedance.gamecp.cloudgame_impl.api.GiftPackage;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGMapPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.view.CloudMapPlayLoadingView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class CloudMapPlayLoadingView extends C19756012Bf {
    public final RunnableC19756612Bl A;
    public Function0<Unit> B;
    public String n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7551t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final String x;
    public final RunnableC19756212Bh y;
    public final RunnableC197463127m z;

    private final SimpleDraweeView getGameIcon() {
        return (SimpleDraweeView) this.o.getValue();
    }

    private final ConstraintLayout getGameIconContainer() {
        return (ConstraintLayout) this.w.getValue();
    }

    private final SimpleDraweeView getGameLoadingBg() {
        return (SimpleDraweeView) this.u.getValue();
    }

    private final TextView getGameName() {
        return (TextView) this.q.getValue();
    }

    private final View getMask() {
        return (View) this.s.getValue();
    }

    private final PackageItemView getPackageView() {
        return (PackageItemView) this.r.getValue();
    }

    private final SimpleDraweeView getSmallGameIcon() {
        return (SimpleDraweeView) this.p.getValue();
    }

    private final TextView getTvProgress() {
        return (TextView) this.f7551t.getValue();
    }

    @Override // X.C19756012Bf
    public final void D1() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.y);
        TimonTransmit.android_view_View_postDelayed(this, this.z, 300L);
    }

    public final void P1() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.l);
        TimonTransmit.android_view_View_removeCallbacks(this, this.k);
        TimonTransmit.android_view_View_removeCallbacks(this, this.A);
    }

    public final TextView getTipView() {
        return (TextView) this.v.getValue();
    }

    @Override // X.C19756012Bf
    public final void E1() {
        C1EWE.LIZIZ(4, this.x, "loadFail");
        L1(0.0d);
        P1();
        TimonTransmit.android_view_View_removeCallbacks(this, this.y);
    }

    @Override // X.C19756012Bf
    public final void hideLoading() {
        C1EWE.LIZIZ(4, this.x, "hideLoading");
        UtilityKotlinExtentionsKt.LJIIJJI(this, false);
        TimonTransmit.android_view_View_removeCallbacks(this, this.y);
        L1(0.0d);
    }

    @Override // X.C19756012Bf
    public final void showLoading() {
        C1EWE.LIZIZ(4, this.x, "showLoading");
        L1(0.0d);
        UtilityKotlinExtentionsKt.LJIIJJI(this, true);
    }

    public final boolean Q1() {
        C19758012Bz c19758012Bz;
        CGMapPlayProvider cGMapPlayProvider;
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(this.n);
        if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null && (cGMapPlayProvider = (CGMapPlayProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGMapPlayProvider.class))) != null && !cGMapPlayProvider.f) {
            return true;
        }
        return false;
    }

    public final void T1() {
        if (Q1()) {
            P1();
            setFraction(1.0d);
            setInputProgress(0.0d);
            setCurrentProgress(0.0d);
            TimonTransmit.android_view_View_post(this, this.A);
            return;
        }
        this.a = 1.0d;
        this.b = 0.0d;
        this.c = 0.0d;
        TimonTransmit.android_view_View_post(this, this.l);
    }

    @Override // X.C19756012Bf
    public final void H1() {
        long jLongValue;
        C1EWE.LIZIZ(4, this.x, "startFakeLoad");
        TimonTransmit.android_view_View_removeCallbacks(this, this.z);
        T1();
        if (Q1()) {
            if (isLoading()) {
                getTipView().setText(C826900WPd.LJIIJ(R.string.__res_0x7f1134c9));
                TextView tipView = getTipView();
                Intrinsics.checkNotNullExpressionValue(tipView, "<get-tipView>(...)");
                UtilityKotlinExtentionsKt.LJIIJJI(tipView, true);
                return;
            }
            return;
        }
        Long lLJI = C19756912Bo.LIZ.getValue().LJI();
        if (lLJI != null) {
            jLongValue = lLJI.longValue();
        } else {
            jLongValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        TimonTransmit.android_view_View_postDelayed(this, this.y, jLongValue);
    }

    @Override // X.C19756012Bf
    public void setOnExitGameOnClick(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.B = onClick;
    }

    @Override // X.C19756012Bf
    public void setCloudGameId(String cgId) {
        Intrinsics.checkNotNullParameter(cgId, "cgId");
        super.setCloudGameId(cgId);
        this.n = cgId;
    }

    @Override // X.C19756012Bf
    public void setGameName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        getGameName().setText(name);
    }

    @Override // X.C19756012Bf, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.g.cl.v.clo70", "com_bytedance_gamecp_cloudgame_impl_view_CloudMapPlayLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C19756012Bf
    public void setGameIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(url));
        C1618880s7X.LIZIZ(getGameIcon(), imageModel);
        C1618880s7X.LIZIZ(getSmallGameIcon(), imageModel);
    }

    @Override // X.C19756012Bf
    public final void L1(double d) {
        String str = this.x;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateProcess process = ");
        sb.append(d);
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
        int iFloor = (int) Math.floor(100 * d);
        if (d == 0.0d) {
            getTvProgress().setText("");
            return;
        }
        TextView tvProgress = getTvProgress();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iFloor);
        sb2.append('%');
        tvProgress.setText(StringBuilderCache.release(sb2));
    }

    @Override // X.C19756012Bf
    public void setLoadingBg(String str) {
        boolean z;
        Activity activity;
        String strLIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ImageModel imageModel = new ImageModel();
            imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(str));
            C1618880s7X.LIZIZ(getGameLoadingBg(), imageModel);
            ConstraintLayout gameIconContainer = getGameIconContainer();
            if (gameIconContainer != null) {
                UtilityKotlinExtentionsKt.LJIIL(gameIconContainer, false);
            }
            TextView gameName = getGameName();
            Intrinsics.checkNotNullExpressionValue(gameName, "<get-gameName>(...)");
            UtilityKotlinExtentionsKt.LJIIL(gameName, false);
            return;
        }
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (C122J.LIZ(activity)) {
            strLIZIZ = C19756812Bn.LIZ.getValue().LIZ();
        } else {
            strLIZIZ = C19756812Bn.LIZ.getValue().LIZIZ();
        }
        SimpleDraweeView gameLoadingBg = getGameLoadingBg();
        ImageModel imageModel2 = new ImageModel();
        imageModel2.setUrls(CollectionsKt__CollectionsKt.arrayListOf(strLIZIZ));
        C1618880s7X.LIZIZ(gameLoadingBg, imageModel2);
        ConstraintLayout gameIconContainer2 = getGameIconContainer();
        if (gameIconContainer2 != null) {
            UtilityKotlinExtentionsKt.LJIIL(gameIconContainer2, true);
        }
        TextView gameName2 = getGameName();
        Intrinsics.checkNotNullExpressionValue(gameName2, "<get-gameName>(...)");
        UtilityKotlinExtentionsKt.LJIIL(gameName2, true);
    }

    @Override // X.C19756012Bf
    public void setPackageList(GiftPackage giftPackage) {
        GameGiftInfo gameGiftInfo;
        Object objCreateFailure;
        C19758012Bz c19758012Bz;
        C124W c124w;
        C197382124j c197382124j;
        C19758012Bz c19758012Bz2;
        CGMapPlayProvider cGMapPlayProvider;
        if (giftPackage != null) {
            int i = giftPackage.f;
            List<GameGiftInfo> list = giftPackage.e;
            if (list != null && (gameGiftInfo = list.get(i)) != null) {
                String str = gameGiftInfo.d;
                if (str.length() == 0) {
                    getPackageView().setVisibility(8);
                    getMask().setVisibility(8);
                    return;
                }
                Object obj = null;
                try {
                    Type type = new TypeToken<List<? extends C1420205aP>>() { // from class: X.089W
                    }.getType();
                    Gson gson = C19776212Iz.LIZJ;
                    if (gson != null) {
                        objCreateFailure = (List) gson.fromJson(str, type);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.v.clo70", "sepacli", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                List<C1420205aP> list2 = (List) obj;
                if (list2 != null && !list2.isEmpty()) {
                    getPackageView().setVisibility(0);
                    getMask().setVisibility(0);
                    getPackageView().LIZ(list2, gameGiftInfo.h);
                    C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(this.n);
                    if (c197358123lLIZJ != null && (c19758012Bz2 = c197358123lLIZJ.LIZ) != null && (cGMapPlayProvider = (CGMapPlayProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGMapPlayProvider.class))) != null) {
                        cGMapPlayProvider.d = gameGiftInfo.b;
                    }
                    C197358123l c197358123lLIZJ2 = CGInstanceManagerV2.LIZJ(this.n);
                    if (c197358123lLIZJ2 != null && (c19758012Bz = c197358123lLIZJ2.LIZ) != null && (c124w = (C124W) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null && (c197382124j = c124w.j) != null) {
                        c197382124j.LIZ.LJL("livesdk_cg_challenge_gift_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("gift_type", "challenge_package")));
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.12Bh] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.127m] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.12Bl] */
    public CloudMapPlayLoadingView(Context context, AttributeSet attributeSet, int i) {
        Activity activity;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = "";
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 372));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 378));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 375));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 377));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 376));
        this.f7551t = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 380));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 374));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 379));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 373));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudMapPlayLoadingView ");
        sb.append(hashCode());
        this.x = StringBuilderCache.release(sb);
        this.y = new Runnable() { // from class: X.12Bh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                if (this.a.isLoading()) {
                    Function0<Boolean> onCheckArchive = this.a.getOnCheckArchive();
                    if (onCheckArchive != null && onCheckArchive.invoke().booleanValue()) {
                        i2 = R.string.__res_0x7f11346f;
                    } else {
                        i2 = R.string.__res_0x7f1134da;
                    }
                    this.a.getTipView().setText(C826900WPd.LJIIJ(i2));
                    TextView tipView = this.a.getTipView();
                    Intrinsics.checkNotNullExpressionValue(tipView, "access$getTipView(...)");
                    UtilityKotlinExtentionsKt.LJIIJJI(tipView, true);
                }
            }
        };
        this.z = new Runnable() { // from class: X.127m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19758012Bz c19758012Bz;
                CGMapPlayProvider cGMapPlayProvider;
                this.a.P1();
                C1EWE.LIZIZ(4, this.a.x, "finishLoad");
                this.a.hideLoading();
                C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(this.a.n);
                if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null && (cGMapPlayProvider = (CGMapPlayProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGMapPlayProvider.class))) != null) {
                    cGMapPlayProvider.d = null;
                }
            }
        };
        this.A = new Runnable() { // from class: X.12Bl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getCurrentProgress() < 0.99d) {
                    CloudMapPlayLoadingView cloudMapPlayLoadingView = this.a;
                    cloudMapPlayLoadingView.setCurrentProgress(cloudMapPlayLoadingView.getCurrentProgress() + 0.01d);
                    CloudMapPlayLoadingView cloudMapPlayLoadingView2 = this.a;
                    cloudMapPlayLoadingView2.L1(cloudMapPlayLoadingView2.getCurrentProgress());
                    TimonTransmit.android_view_View_postDelayed(this.a, this, PageSessionHandleDelay.DEFAULT);
                }
            }
        };
        Context context2 = getContext();
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        } else {
            activity = null;
        }
        if (C122J.LIZ(activity)) {
            ViewGroup.inflate(context, R.layout.__res_0x7f0d1383, this);
        } else {
            ViewGroup.inflate(context, R.layout.__res_0x7f0d1384, this);
        }
        setBackgroundColor(C826900WPd.LIZJ(R.color.__res_0x7f060c9e));
        ConstraintLayout gameIconContainer = getGameIconContainer();
        if (gameIconContainer != null) {
            layoutParams = gameIconContainer.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
            if (C19662011pX.LIZ()) {
                layoutParams2.verticalBias = 0.3f;
            } else {
                if (C122J.LIZ(context instanceof Activity ? (Activity) context : null)) {
                    layoutParams2.verticalBias = 0.2f;
                } else {
                    layoutParams2.verticalBias = 0.3f;
                }
            }
            ConstraintLayout gameIconContainer2 = getGameIconContainer();
            if (gameIconContainer2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gameIconContainer2, layoutParams2);
            }
        }
    }
}
