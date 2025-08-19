package com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity;

import X.C098S;
import X.C1000570c2G;
import X.C1000580c2H;
import X.C1000600c2J;
import X.C1000630c2M;
import X.C1000700c2T;
import X.C1000780c2b;
import X.C1006140cBF;
import X.C1007020cCf;
import X.C1007040cCh;
import X.C1B2O;
import X.C788130Up6;
import X.C972830bJW;
import X.C978470bSc;
import X.C979750bUg;
import X.C985020bdB;
import X.C988360biZ;
import X.C990460blx;
import X.C994330bsC;
import X.C994450bsO;
import X.C999990c1K;
import X.InterfaceC1000440c23;
import Y.ACListenerS13S0500000_23;
import Y.ACListenerS5S0500000_23;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyLocationReminder;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS142S0400000_23;
import kotlin.jvm.internal.ALambdaS297S0300000_23;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes17.dex */
public final class CityChangeHandler {
    public final C1B2O LIZ;
    public final C990460blx LIZIZ;
    public final NearbyPageType LIZJ;
    public final C1007020cCf LIZLLL;

    public final boolean LIZ(NearbyPageType nearbyPageType) {
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility != null && iMFPageAbility.F80()) {
                return true;
            }
            return false;
        }
        NearbyPageType nearbyPageType2 = NearbyPageType.PAGE_GROUP_BUY;
        if (nearbyPageType == nearbyPageType2) {
            return C988360biZ.LIZJ(nearbyPageType2);
        }
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1000440c23 interfaceC1000440c23 = (InterfaceC1000440c23) C788130Up6.LJFF(InterfaceC1000440c23.class, activity);
        if (interfaceC1000440c23 != null && interfaceC1000440c23.Qd() && this.LIZ.isViewValid() && this.LIZ.getUserVisibleHint()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C990090blM r14, final X.C1000600c2J r15) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler.LIZIZ(X.0blM, X.0c2J):void");
    }

    public final void LIZLLL(NearbyCities.CityBean cityBean, C1000600c2J c1000600c2J) {
        HashMap<String, String> map;
        HashMap<String, String> map2;
        LocalTestApi localTestApi = LocalTest.get();
        Context context = this.LIZ.getContext();
        if (context == null || localTestApi.isOscarRun(context)) {
            return;
        }
        FragmentActivity activity = this.LIZ.getActivity();
        if (this.LIZ.isViewValid() && activity != null && !activity.isFinishing()) {
            if (C999990c1K.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZJ);
                sb.append(" showChangeCityDialog canShowCityChangeDialog = false, return");
                CrashlyticsWrapper.log("NearbyC2Feed", StringBuilderCache.release(sb));
                return;
            }
            C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(this.LIZJ);
            Boolean boolValueOf = null;
            if (nearbyMobCommonManagerLIZ != null) {
                map = nearbyMobCommonManagerLIZ.LJ();
                String name = cityBean.nearbyLabelName;
                if (name == null && (name = cityBean.getName()) == null) {
                    name = "";
                }
                map.put("change_city_name", name);
            } else {
                map = null;
            }
            NearbyBaseMonitorType nearbyBaseMonitorType = NearbyBaseMonitorType.REPORT_TEA;
            C978470bSc c978470bSc = new C978470bSc("nearby_change_city_dialog_show_monitor", nearbyBaseMonitorType);
            c978470bSc.LIZIZ("page_type", C979750bUg.LIZLLL(this.LIZJ), NearbyMonitorParameterType.METRIC);
            c978470bSc.LIZIZ("display", "full", NearbyMonitorParameterType.METRIC);
            C994330bsC.LIZIZ(c978470bSc, this.LIZJ);
            if (map == null) {
                map2 = new HashMap<>();
            } else {
                map2 = map;
            }
            c978470bSc.LIZ(MapsKt__MapsKt.toMutableMap(map2), NearbyMonitorParameterType.METRIC);
            c978470bSc.report();
            C978470bSc c978470bSc2 = new C978470bSc("nearby_change_city_dialog_click_monitor", nearbyBaseMonitorType);
            c978470bSc2.LIZIZ("page_type", C979750bUg.LIZLLL(this.LIZJ), NearbyMonitorParameterType.METRIC);
            c978470bSc2.LIZIZ("display", "full", NearbyMonitorParameterType.METRIC);
            if (map == null) {
                map = new HashMap<>();
            }
            c978470bSc2.LIZ(MapsKt__MapsKt.toMutableMap(map), NearbyMonitorParameterType.METRIC);
            C994330bsC.LIZIZ(c978470bSc2, this.LIZJ);
            c1000600c2J.LIZIZ = true;
            NearbyPageType nearbyPageType = this.LIZJ;
            if (nearbyPageType == NearbyPageType.TAB_NEARBY) {
                C1000780c2b.LJ = false;
            } else if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                C1000780c2b.LJIIL = false;
            }
            NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
            AlertDialog.Builder builder = new AlertDialog.Builder(this.LIZ.requireContext());
            C972830bJW<NearbyLocationReminder> c972830bJW2 = NearbyLocationReminder.LIZIZ;
            NearbyLocationReminder nearbyLocationReminderLIZ = C994450bsO.LIZ(this.LIZJ);
            if (nearbyLocationReminderLIZ != null) {
                boolValueOf = Boolean.valueOf(nearbyLocationReminderLIZ.LIZ());
            }
            if (C098S.LIZIZ(boolValueOf)) {
                builder.setMessage(this.LIZ.getResources().getString(R.string.__res_0x7f1183e6, cityBean.getName()));
            } else {
                builder.setMessage(this.LIZ.getResources().getString(R.string.__res_0x7f112274, cityBean.getName()));
            }
            builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS13S0500000_23(this, c1000600c2J, c978470bSc2, cityBeanLIZ, cityBean, 0));
            builder.setPositiveButton(R.string.__res_0x7f1186f3, new ACListenerS13S0500000_23(this, c1000600c2J, c978470bSc2, cityBean, cityBeanLIZ, 1));
            C1007020cCf c1007020cCf = this.LIZLLL;
            AlertDialog alertDialogCreate = builder.create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            c1007020cCf.LIZJ(new C1000580c2H(alertDialogCreate, new C1007040cCh("city_change", LivePhotoEditExperiments.DEFAULT, 0, false, true, 80), new C1000570c2G(new ALambdaS548S0200000_23(this, cityBean, 2), new ALambdaS142S0400000_23(this, c1000600c2J, c978470bSc2, cityBean, 0))), null);
        }
    }

    public CityChangeHandler(C1B2O fragment, C990460blx lifecycleOwner, NearbyPageType pageType, C1007020cCf guideManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(guideManager, "guideManager");
        this.LIZ = fragment;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = pageType;
        this.LIZLLL = guideManager;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.bytedance.dux.popover.DuxPopover] */
    public static final void LIZJ(Context context, View view, FragmentActivity fragmentActivity, CityChangeHandler cityChangeHandler, C1000600c2J c1000600c2J, NearbyCities.CityBean cityBean, int[] iArr) {
        c1000600c2J.LIZIZ = true;
        if (iArr.length == 0) {
            iArr[0] = 0;
        }
        int i = iArr[0];
        int i2 = -i;
        float measuredWidth = (i + (view.getMeasuredWidth() / 2.0f)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - DuxPopoverLayout.C);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d266c, null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1wg_res_0x7f0ab54b);
        Object[] objArr = new Object[1];
        String name = cityBean.getName();
        if (name == null) {
            name = context.getString(R.string.__res_0x7f11300c);
            Intrinsics.checkNotNullExpressionValue(name, "getString(...)");
        }
        objArr[0] = name;
        textView.setText(context.getString(R.string.__res_0x7f110e94, objArr));
        NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cgl), new ACListenerS5S0500000_23(cityChangeHandler, c1000600c2J, cityBean, cityBeanLIZ, objectRef, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kw__res_0x7f0a4a11), new ACListenerS5S0500000_23(cityChangeHandler, c1000600c2J, cityBeanLIZ, cityBean, objectRef, 1));
        float f = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pe5), new FrameLayout.LayoutParams(UIUtils.getScreenWidth(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        builder.setAutoDismissDelayMillis(5000L);
        builder.setUseDefaultView(false);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
        builder.LIZJ(UIUtils.getScreenWidth(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.setXOffset(i2 + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.setArrowOffset(measuredWidth);
        Intrinsics.checkNotNull(viewInflate);
        builder.setView(viewInflate);
        ?? duxPopover = new DuxPopover(builder);
        cityChangeHandler.LIZLLL.LIZJ(new C1000630c2M(duxPopover, new C1007040cCh("city_change", LivePhotoEditExperiments.DEFAULT, 0, true, false, 112), new C1000700c2T(view, new ALambdaS297S0300000_23(cityChangeHandler, c1000600c2J, cityBean, 3), new ALambdaS548S0200000_23(cityChangeHandler, cityBean, 1), null, null, 96)), null);
        objectRef.element = duxPopover;
    }
}
