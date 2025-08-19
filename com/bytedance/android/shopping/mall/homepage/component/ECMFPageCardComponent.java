package com.bytedance.android.shopping.mall.homepage.component;

import X.C01P4;
import X.C582510MmE;
import X.C582770Mme;
import X.C583180MnJ;
import X.C583660Mo5;
import X.C588060MvB;
import X.C588210MvQ;
import X.C589700Mxp;
import X.C590460Mz3;
import X.C591460N1p;
import X.C591470N1q;
import X.C591500N1t;
import X.C615020NxZ;
import X.InterfaceC582520MmF;
import X.InterfaceC583690Mo8;
import X.InterfaceC591520N1v;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeArgument;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.api.mall.model.SingleCardData;
import com.bytedance.android.shopping.api.mall.opt.ECMallPopupRenderOptConfig;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import com.bytedance.android.shopping.mall.homepage.pagecard.PageCard;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.homepage.tools.PageCardTimer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS19S0000100_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECMFPageCardComponent extends C583180MnJ implements InterfaceC583690Mo8 {
    public final PageCardTimer b = new PageCardTimer();
    public FrameLayout c;
    public boolean d;
    public boolean e;
    public final C583660Mo5 f;

    public final C588060MvB LJIILL() {
        return LJIILIIL().LJJIJIIJI;
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onDestroy() {
        C588210MvQ c588210MvQLJIL = LJIILIIL().LJIL();
        if (c588210MvQLJIL != null) {
            c588210MvQLJIL.onDestroy();
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Mo5] */
    public ECMFPageCardComponent() {
        final ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 324);
        final ALambdaS845S0100000_14 aLambdaS845S0100000_142 = new ALambdaS845S0100000_14(this, 325);
        this.f = new InterfaceC582520MmF(aLambdaS845S0100000_14, aLambdaS845S0100000_142) { // from class: X.0Mo5
            public final Function0<String> a;
            public final Function0<Unit> b;

            @Override // X.InterfaceC582520MmF
            public final void LIZ() {
            }

            @Override // X.InterfaceC582520MmF
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC582520MmF
            public final void LJFF(boolean z) {
            }

            @Override // X.InterfaceC582520MmF
            public final void LJI() {
            }

            @Override // X.InterfaceC582520MmF
            public final void LIZLLL() {
                this.b.invoke();
            }

            @Override // X.InterfaceC582520MmF
            public final void onNAStraightOutRenderEnd() {
                this.b.invoke();
            }

            @Override // X.InterfaceC582520MmF
            public final void LJ(boolean z) {
                List<String> enabledPages;
                if (z) {
                    C583670Mo6 c583670Mo6 = ECMallPopupRenderOptConfig.Companion;
                    String strInvoke = this.a.invoke();
                    c583670Mo6.getClass();
                    if (strInvoke != null && strInvoke.length() != 0) {
                        List<String> enabledPages2 = C583670Mo6.LIZ().getEnabledPages();
                        if ((enabledPages2 != null && !enabledPages2.isEmpty() && ((enabledPages = C583670Mo6.LIZ().getEnabledPages()) == null || !enabledPages.contains(strInvoke))) || C583670Mo6.LIZ().getPageCardStrategy() <= 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.b.invoke();
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS845S0100000_14, "pageNameProvider");
                Intrinsics.checkNotNullParameter(aLambdaS845S0100000_142, "handlePageCardViewCreate");
                this.a = aLambdaS845S0100000_14;
                this.b = aLambdaS845S0100000_142;
            }
        };
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LIZLLL(HomePageDTO homePageDTO) {
        SingleCardData popup;
        String lynxData;
        HomePageBffDTO bff = homePageDTO.getBff();
        if (bff != null && (popup = bff.getPopup()) != null && (lynxData = popup.getLynxData()) != null && lynxData.length() != 0 && !this.e) {
            this.e = true;
            C588210MvQ c588210MvQLIZ = LJIILL().LIZ();
            if (c588210MvQLIZ != null) {
                c588210MvQLIZ.LJ(lynxData);
            }
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void Y3(boolean z) {
        if (z) {
            C588210MvQ c588210MvQLJIL = LJIILIIL().LJIL();
            if (c588210MvQLJIL != null) {
                c588210MvQLJIL.onAppForeground();
                return;
            }
            return;
        }
        C588210MvQ c588210MvQLJIL2 = LJIILIIL().LJIL();
        if (c588210MvQLJIL2 == null) {
            return;
        }
        c588210MvQLJIL2.onAppBackground();
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void bottomTabChange(boolean z) {
        C588210MvQ c588210MvQLJIL = LJIILIIL().LJIL();
        if (c588210MvQLJIL != null) {
            c588210MvQLJIL.LIZIZ.LIZLLL("ec.mallActionBottomTabChange", MapsKt__MapsJVMKt.mapOf(new Pair("inMall", Boolean.valueOf(z))), false);
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void topTabChange(boolean z) {
        C588210MvQ c588210MvQLJIL = LJIILIIL().LJIL();
        if (c588210MvQLJIL != null) {
            c588210MvQLJIL.LIZIZ.LIZLLL("ec.mallActionTopTabChange", MapsKt__MapsJVMKt.mapOf(new Pair("inMall", Boolean.valueOf(z))), false);
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LJ(HomePageDTO homePageDTO) {
        String lynxData;
        SingleCardData popup;
        String lynxData2;
        SingleCardData popup2;
        C588210MvQ c588210MvQLIZ = LJIILL().LIZ();
        if (c588210MvQLIZ != null && c588210MvQLIZ.LIZJ) {
            if (!this.e) {
                this.e = true;
                C588210MvQ c588210MvQLIZ2 = LJIILL().LIZ();
                if (c588210MvQLIZ2 != null) {
                    HomePageBffDTO bff = homePageDTO.getBff();
                    if (bff != null && (popup2 = bff.getPopup()) != null) {
                        lynxData2 = popup2.getLynxData();
                    } else {
                        lynxData2 = null;
                    }
                    c588210MvQLIZ2.LJ(lynxData2);
                    return;
                }
                return;
            }
            return;
        }
        LJIILIIL().LJIIIIZZ.LIZJ(this.f);
        this.e = true;
        HomePageBffDTO bff2 = homePageDTO.getBff();
        if (bff2 == null || (popup = bff2.getPopup()) == null || (lynxData = popup.getLynxData()) == null) {
            lynxData = "";
        }
        LJIILLIIL(lynxData);
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onCreate(Bundle bundle) {
        String pageCardSchema;
        C615020NxZ.LIZ(InterfaceC583690Mo8.class, this, LJIIL());
        if (!LJIILIIL().LJJIJIIJIL) {
            C588060MvB c588060MvBLJIILL = LJIILL();
            IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL = LJIILJJIL();
            Long lValueOf = null;
            if (iECNativeHomeArgumentLJIILJJIL != null) {
                pageCardSchema = iECNativeHomeArgumentLJIILJJIL.getPageCardSchema();
            } else {
                pageCardSchema = null;
            }
            IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL2 = LJIILJJIL();
            if (iECNativeHomeArgumentLJIILJJIL2 != null) {
                lValueOf = Long.valueOf(iECNativeHomeArgumentLJIILJJIL2.getPageCardDynamicParamTimeout());
            }
            c588060MvBLJIILL.LIZIZ(lValueOf, pageCardSchema);
        }
        C588210MvQ c588210MvQLJIL = LJIILIIL().LJIL();
        if (c588210MvQLJIL != null) {
            c588210MvQLJIL.LLJJJ(LJIILIIL().LJIILLIIL());
            PageCard pageCard = c588210MvQLJIL.LIZIZ;
            if (pageCard != null) {
                ((ArrayList) pageCard.LJIIJJI).add(new C590460Mz3() { // from class: X.0Mo7
                });
            }
        }
    }

    public final void LJIILLIIL(String str) {
        FrameLayout frameLayout;
        FragmentActivity activity = LJIIL().getActivity();
        Context context = LJIIL().getContext();
        if (this.c == null) {
            View view = LJIIL().getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.syn);
            } else {
                frameLayout = null;
            }
            this.c = frameLayout;
        }
        FrameLayout frameLayout2 = this.c;
        if (context != null) {
            if ((activity != null && activity.isFinishing()) || frameLayout2 == null) {
                return;
            }
            Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(LJIILIIL().LJIILIIL());
            mutableMap.put("page_card_load_start_time", Long.valueOf(System.currentTimeMillis()));
            if (HybridAppInfoService.INSTANCE.isLocalTest()) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT);
                layoutParams.gravity = 8388691;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
            C588210MvQ c588210MvQLJIL = LJIILIIL().LJIL();
            if (c588210MvQLJIL == null) {
                return;
            }
            Lifecycle lifecycle = LJIIL().getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            c588210MvQLJIL.LIZIZ(context, lifecycle, frameLayout2, mutableMap, C589700Mxp.LJII(), LJIILIIL().LJIJJLI(), LJIILIIL().LJIIIZ(), str);
        }
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [X.0MnH] */
    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LJIIIZ(String result) {
        C591470N1q c591470N1q;
        boolean z;
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.d) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            c591470N1q = new C591470N1q(result);
            if (C591470N1q.LIZIZ("native_open_ab", c591470N1q.LIZJ) == 1) {
                C591460N1p c591460N1p = new C591460N1p(new InterfaceC591520N1v() { // from class: X.0MnH
                    @Override // X.InterfaceC591520N1v
                    public final boolean LIZ() {
                        return this.LIZ.LJIILIIL().LJIILIIL;
                    }

                    @Override // X.InterfaceC591520N1v
                    public final long LIZIZ() {
                        return this.LIZ.LJIILIIL().LJIILJJIL;
                    }

                    @Override // X.InterfaceC591520N1v
                    public final Context getContext() {
                        return this.LIZ.LJIIL().getContext();
                    }

                    @Override // X.InterfaceC591520N1v
                    public final String getPageName() {
                        return this.LIZ.LJIILIIL().LJIIJ();
                    }

                    @Override // X.InterfaceC591520N1v
                    public final boolean w2() {
                        IECNativeHomeHost iECNativeHomeHost = this.LIZ.LJIILIIL().LIZJ;
                        if (iECNativeHomeHost != null) {
                            return iECNativeHomeHost.w2();
                        }
                        return false;
                    }
                }, c591470N1q, LJIILIIL().LJIIL(), new C591500N1t(LJIILIIL().LJIILIIL()));
                c591460N1p.LIZIZ();
                LJIILIIL().LJJIII = c591460N1p;
            }
            z = false;
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.di.api2", "gboosaf", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.com3.ecm27", "apimar1res2g", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (JSONObjectProtectorUtils.getBoolean(c591470N1q.LIZJ, "popup_data_is_valid") && C591470N1q.LIZIZ("popup_optimize_ab", c591470N1q.LIZJ) == 1) {
            this.d = true;
            C588210MvQ c588210MvQLIZ = LJIILL().LIZ();
            if (c588210MvQLIZ != null && c588210MvQLIZ.LIZJ) {
                z = true;
            }
            C582770Mme c582770Mme = null;
            C582770Mme c582770Mme2 = null;
            unit = null;
            Unit unit = null;
            if (!z) {
                LJIILIIL().LJIIIIZZ.LIZJ(this.f);
                if (C591470N1q.LIZIZ("native_open_ab", c591470N1q.LIZJ) == 1) {
                    C591460N1p c591460N1p2 = LJIILIIL().LJJIII;
                    if (c591460N1p2 != null) {
                        c582770Mme = c591460N1p2.LJIIIIZZ;
                    }
                    LJIILLIIL(c591470N1q.LIZLLL(c582770Mme));
                } else {
                    LJIILLIIL(result);
                }
                unit = Unit.INSTANCE;
            } else if (C591470N1q.LIZIZ("native_open_ab", c591470N1q.LIZJ) == 1) {
                C588210MvQ c588210MvQLIZ2 = LJIILL().LIZ();
                if (c588210MvQLIZ2 != null) {
                    C591460N1p c591460N1p3 = LJIILIIL().LJJIII;
                    if (c591460N1p3 != null) {
                        c582770Mme2 = c591460N1p3.LJIIIIZZ;
                    }
                    c588210MvQLIZ2.LJ(c591470N1q.LIZLLL(c582770Mme2));
                    unit = Unit.INSTANCE;
                }
            } else {
                C588210MvQ c588210MvQLIZ3 = LJIILL().LIZ();
                if (c588210MvQLIZ3 != null) {
                    c588210MvQLIZ3.LJ(result);
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
            ECMallFragment eCMallFragment = LJIILIIL().LIZ;
            ALambdaS19S0000100_14 aLambdaS19S0000100_14 = new ALambdaS19S0000100_14(jCurrentTimeMillis, 6);
            eCMallFragment.getClass();
            DataEngineWrapper dataEngineWrapper = eCMallFragment.b1;
            if (dataEngineWrapper != null) {
                dataEngineWrapper.LJIIZILJ(aLambdaS19S0000100_14);
            }
        }
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Map<String, String> landingInfo;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL = LJIILJJIL();
        if (iECNativeHomeArgumentLJIILJJIL != null && iECNativeHomeArgumentLJIILJJIL.getPageCardDelayInit() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PageCardTimer pageCardTimer = this.b;
            IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL2 = LJIILJJIL();
            if (iECNativeHomeArgumentLJIILJJIL2 != null && (landingInfo = iECNativeHomeArgumentLJIILJJIL2.getLandingInfo()) != null && (str = landingInfo.get("schema")) != null) {
                List<String> listLIZ = ((C01P4) pageCardTimer.LIZ.getValue()).LIZ();
                if (listLIZ != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                            LJIILLIIL("");
                            return;
                        }
                    }
                }
            } else {
                pageCardTimer.getClass();
            }
            C582510MmE c582510MmE = LJIILIIL().LJIIIIZZ;
            C583660Mo5 lifeCycle = this.f;
            c582510MmE.getClass();
            Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
            c582510MmE.a.add(lifeCycle);
            return;
        }
        LJIILLIIL("");
    }

    @Override // X.C583140MnF, X.InterfaceC583130MnE
    public final void LJI(boolean z, boolean z2, boolean z3) {
        C588210MvQ c588210MvQLJIL;
        IECNativeHomeArgument iECNativeHomeArgumentLJIILJJIL = LJIILJJIL();
        if ((iECNativeHomeArgumentLJIILJJIL == null || !iECNativeHomeArgumentLJIILJJIL.getEnableTopBar()) && (c588210MvQLJIL = LJIILIIL().LJIL()) != null) {
            c588210MvQLJIL.LIZ(z, false);
        }
    }
}
