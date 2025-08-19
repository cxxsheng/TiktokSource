package com.bytedance.ies.ugc.aweme.hangout.service;

import X.AbstractC1121480fBH;
import X.AbstractC21647719h2;
import X.AbstractC383540Eu5;
import X.C0FG1;
import X.C0G0D;
import X.C1105450elQ;
import X.C1110230et8;
import X.C1110240et9;
import X.C1110250etA;
import X.C1110350etK;
import X.C1117860f5R;
import X.C1121490fBI;
import X.C11IY;
import X.C1BKR;
import X.C1BKT;
import X.C20293114Lu;
import X.C464450I3c;
import X.C565630M0g;
import X.InterfaceC1110430etS;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutDesktopChannelGuideEnableAB;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutDesktopChannelGuideTypeAB;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HangoutWidgetGuideServiceImpl implements C1BKT, InterfaceC1110430etS {
    public static boolean c;
    public static final List<List<C0FG1<? extends Object>>> f;
    public static final Lazy g;
    public static final HangoutWidgetGuideServiceImpl a = new HangoutWidgetGuideServiceImpl();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final List<AppWidgetKey> d = CollectionsKt__CollectionsKt.listOf((Object[]) new AppWidgetKey[]{AppWidgetKey.DESKTOP_ICON_HANGOUT, AppWidgetKey.DESKTOP_WIDGET_HANGOUT_22, AppWidgetKey.DESKTOP_WIDGET_HANGOUT_42, AppWidgetKey.DESKTOP_WIDGET_HANGOUT_44});
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(100));

    @Override // X.C1BKT
    public final C11IY LJIIJ() {
        return PhotosDetailWidgetBarHandlerImpl.LIZ;
    }

    @Override // X.C1BKT
    public final boolean LJIIJJI() {
        return ((Boolean) HangoutDesktopChannelGuideEnableAB.LIZ.getValue()).booleanValue();
    }

    @Override // X.C1BKT
    public final void LJI() {
        if (!LJIIJJI()) {
            return;
        }
        InterceptorImpl interceptorImpl = InterceptorImpl.a;
        if (!InterceptorImpl.b) {
            InterceptorImpl.b = true;
            SmartRouter.addInterceptor(interceptorImpl);
            Lazy lazy = HangoutWidgetUtils.LIZ;
            HangoutWidgetUtils.LIZJ("initLandingInterceptor", "hangout_widget");
        }
    }

    public final AbstractC21647719h2 LJIJJ() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (!(mainActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivity) == null) {
            return null;
        }
        AbstractC21647719h2.w.getClass();
        return C565630M0g.LIZ(fragmentActivity);
    }

    public static boolean LJIJJLI() {
        List<AppWidgetKey> list = d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AppWidgetKey appWidgetKey : list) {
            Lazy lazy = HangoutWidgetUtils.LIZ;
            Intrinsics.checkNotNullParameter(appWidgetKey, "<this>");
            InstallStatusUtil.LIZ.getClass();
            if (InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJIIZILJ() {
        String strBl1;
        AbstractC21647719h2 abstractC21647719h2LJIJJ = LJIJJ();
        String str = null;
        if (abstractC21647719h2LJIJJ != null) {
            strBl1 = abstractC21647719h2LJIJJ.bl1();
        } else {
            strBl1 = null;
        }
        if (Intrinsics.areEqual(strBl1, "IFeedListType.HANGOUT")) {
            AbstractC21647719h2 abstractC21647719h2LJIJJ2 = LJIJJ();
            if (abstractC21647719h2LJIJJ2 != null) {
                str = abstractC21647719h2LJIJJ2.j;
            }
            if (Intrinsics.areEqual(str, "HOME")) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        List<AbstractC383540Eu5<? extends Object>> list = AbstractC383540Eu5.LIZJ;
        List<C1121490fBI> list2 = AbstractC1121480fBH.LIZJ;
        f = CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{AbstractC383540Eu5.LIZJ, AbstractC1121480fBH.LIZJ});
        g = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(114));
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILIIL(C1110350etK sceneInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
    }

    public static final class InterceptorImpl implements IInterceptor {
        public static final InterceptorImpl a = new InterceptorImpl();
        public static volatile boolean b;

        @Override // com.bytedance.router.interceptor.IInterceptor
        public final /* synthetic */ String getName() {
            return getClass().getName();
        }

        @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
        public final /* synthetic */ int getPriority() {
            return IInterceptor.CC.$default$getPriority(this);
        }

        @Override // com.bytedance.router.interceptor.IInterceptor
        public final boolean matchInterceptRules(RouteIntent routeIntent) {
            return HangoutWidgetGuideServiceImpl.a.LJIILL(routeIntent, AFLambdaS360S0000000_8.get$arr$(135));
        }

        @Override // com.bytedance.router.interceptor.IInterceptor
        public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
            if (!HangoutWidgetGuideServiceImpl.a.LJIIZILJ()) {
                return false;
            }
            Lazy lazy = HangoutWidgetUtils.LIZ;
            HangoutWidgetUtils.LIZJ("onInterceptRoute", "hangout_widget");
            return true;
        }
    }

    @Override // X.C1BKT
    public final void LIZ(Activity activity) {
        LJIJ(new ALambdaS909S0100000_25(activity, 23));
    }

    @Override // X.C1BKT
    public final boolean LIZJ(String str) {
        return CollectionsKt___CollectionsKt.contains(d, C1117860f5R.LIZIZ(str));
    }

    @Override // X.C1BKT
    public final void LJIIIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putInt("snackbar_guide_pic_res_id", R.drawable.__res_0x7f080090);
        bundle.putInt("snackbar_fallback_top_pic_res_id", R.drawable.__res_0x7f0823f8);
    }

    public static void LJIJ(Function1 function1) {
        Iterator it = ((List) e.getValue()).iterator();
        while (it.hasNext()) {
            Object value = ((BaseHangoutWidgetAction) it.next()).h.getValue();
            if (value != null) {
                function1.invoke(value);
            }
        }
    }

    public final boolean LJIIL(Map map) {
        boolean z;
        Fragment fragmentRl1;
        ViewModel viewModelLJJIJIIJI;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Fragment fragmentRl12;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null && ActivityStack.getTopActivity() == mainActivity) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            map.put(MiPushCommandMessage.KEY_REASON, "current_not_hangout");
            return false;
        }
        if (!LJIIZILJ()) {
            map.put(MiPushCommandMessage.KEY_REASON, "current_not_hangout");
            return false;
        }
        AbstractC21647719h2 abstractC21647719h2LJIJJ = LJIJJ();
        ViewModel viewModelLJJIJIIJI2 = null;
        if (abstractC21647719h2LJIJJ != null) {
            fragmentRl1 = abstractC21647719h2LJIJJ.Rl1();
        } else {
            fragmentRl1 = null;
        }
        if (fragmentRl1 == null) {
            viewModelLJJIJIIJI = null;
        } else {
            Lazy lazy = HangoutWidgetUtils.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vmOfFragment ");
            sb.append(fragmentRl1);
            sb.append(' ');
            sb.append(C20293114Lu.class);
            HangoutWidgetUtils.LIZJ(StringBuilderCache.release(sb), "hangout_widget");
            viewModelLJJIJIIJI = CommonUtilsKt.LJJIJIIJI(C20293114Lu.class, fragmentRl1);
        }
        C20293114Lu c20293114Lu = (C20293114Lu) viewModelLJJIJIIJI;
        if (c20293114Lu == null || (boolValueOf = Boolean.valueOf(C0G0D.LIZLLL(c20293114Lu.i.getValue()))) == null) {
            return false;
        }
        if (boolValueOf.booleanValue()) {
            map.put(MiPushCommandMessage.KEY_REASON, "dislike_panel_showing");
            return false;
        }
        AbstractC21647719h2 abstractC21647719h2LJIJJ2 = LJIJJ();
        if (abstractC21647719h2LJIJJ2 != null && (fragmentRl12 = abstractC21647719h2LJIJJ2.Rl1()) != null) {
            Lazy lazy2 = HangoutWidgetUtils.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("vmOfFragment ");
            sb2.append(fragmentRl12);
            sb2.append(' ');
            sb2.append(StaggeredFeedRequestVM.class);
            HangoutWidgetUtils.LIZJ(StringBuilderCache.release(sb2), "hangout_widget");
            viewModelLJJIJIIJI2 = CommonUtilsKt.LJJIJIIJI(StaggeredFeedRequestVM.class, fragmentRl12);
        }
        StaggeredFeedRequestVM staggeredFeedRequestVM = (StaggeredFeedRequestVM) viewModelLJJIJIIJI2;
        if (staggeredFeedRequestVM != null && (boolValueOf2 = Boolean.valueOf(staggeredFeedRequestVM.f)) != null && !boolValueOf2.booleanValue()) {
            map.put(MiPushCommandMessage.KEY_REASON, "wait_refresh");
            return false;
        }
        if (!LJIJJLI()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1110430etS
    public final void LIZIZ(C1110350etK c1110350etK, String str) {
        C1105450elQ.LJFF(c1110350etK, str);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LJ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LIZJ(c1110350etK, c1110230et8);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
        C1105450elQ.LIZ(c1110350etK, c1110250etA);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
    }

    public static void LJIL(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIJ(new ALambdaS498S0200000_25(context, aweme, 6));
    }

    @Override // X.InterfaceC1110430etS
    public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
        C1105450elQ.LIZLLL(sceneInfo, desktopAppGuideClickInfo);
        String str = desktopAppGuideClickInfo.LIZIZ;
        if (!LIZJ(str) || !Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE.getType())) {
            return;
        }
        Lazy lazy = HangoutWidgetUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDesktopAppInstallClick ");
        sb.append(str);
        HangoutWidgetUtils.LIZJ(StringBuilderCache.release(sb), "hangout_widget");
        LJIJ(new ALambdaS76S1000000_25(str, 0));
    }

    public final boolean LJIILL(RouteIntent routeIntent, Function1<? super String, Boolean> function1) {
        Bundle extras;
        if (routeIntent == null) {
            return false;
        }
        if (!Intrinsics.areEqual(routeIntent.getScheme(), "sslocal")) {
            String scheme = routeIntent.getScheme();
            C464450I3c.LIZ.getClass();
            if (!Intrinsics.areEqual(scheme, C464450I3c.LIZIZ())) {
                return false;
            }
        }
        if (Intrinsics.areEqual(routeIntent.getHost(), "land_tab") && (extras = routeIntent.getExtra().getExtras()) != null) {
            String string = extras.getString("is_from_widget");
            String string2 = extras.getString("widget_type");
            if (Intrinsics.areEqual(string, "true") && LIZJ(string2) && (function1 == null || function1.invoke(string2).booleanValue())) {
                Lazy lazy = HangoutWidgetUtils.LIZ;
                HangoutWidgetUtils.LIZJ("matchInterceptRules", "hangout_widget");
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        if (r4.equals("homepage_hangout") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0085, code lost:
    
        if (r4.equals("homepage_hangout_exit_inflow") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        if (r4.equals("hangout_outer_operate_card") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0097, code lost:
    
        if (r4.equals("photos_detail_fixed_bar") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        if (r4.equals("search_experience_outer_card") == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a9, code lost:
    
        r2 = LJIIL(r2);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    @Override // X.C1BKT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(java.lang.String r4, org.json.JSONObject r5) {
        /*
            r3 = this;
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.hangout.ab.HangoutDesktopEnterFromWhiteList.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto Laf
            boolean r0 = r3.LJIIJJI()
            java.lang.String r1 = "reason"
            if (r0 != 0) goto L46
            java.lang.String r0 = "disable"
            r2.put(r1, r0)
        L25:
            r2 = 0
        L26:
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canExecuteShow: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", enterFrom="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "hangout_widget"
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils.LIZJ(r1, r0)
            return r2
        L46:
            int r0 = r4.hashCode()
            switch(r0) {
                case -732924174: goto L9a;
                case 100476504: goto L91;
                case 411708850: goto L88;
                case 434833952: goto L7f;
                case 625896011: goto L76;
                case 1861296810: goto L64;
                default: goto L4d;
            }
        L4d:
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canExecuteShow unknown "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils.LIZLLL(r1, r0)
            goto L25
        L64:
            java.lang.String r0 = "hangout_slide_stay"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L4d
            boolean r0 = com.bytedance.ies.ugc.aweme.hangout.service.HangoutWidgetGuideServiceImpl.c
            if (r0 == 0) goto La3
            java.lang.String r0 = "is_touching"
            r2.put(r1, r0)
            goto L25
        L76:
            java.lang.String r0 = "homepage_hangout"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto La9
            goto L4d
        L7f:
            java.lang.String r0 = "homepage_hangout_exit_inflow"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto La9
            goto L4d
        L88:
            java.lang.String r0 = "hangout_outer_operate_card"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Laf
            goto L4d
        L91:
            java.lang.String r0 = "photos_detail_fixed_bar"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Laf
            goto L4d
        L9a:
            java.lang.String r0 = "search_experience_outer_card"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto Laf
            goto L4d
        La3:
            boolean r2 = r3.LJIIL(r2)
            goto L26
        La9:
            boolean r2 = r3.LJIIL(r2)
            goto L26
        Laf:
            r2 = 1
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.service.HangoutWidgetGuideServiceImpl.LIZLLL(java.lang.String, org.json.JSONObject):boolean");
    }

    @Override // X.C1BKT
    public final void LJIIIIZZ(Integer num, String str) {
        if (!LJIIJJI()) {
            return;
        }
        Lazy lazy = HangoutDesktopChannelGuideTypeAB.LIZ;
        if (ArraysKt___ArraysKt.contains(new Integer[]{1, 2}, Integer.valueOf(((Number) HangoutDesktopChannelGuideTypeAB.LIZ.getValue()).intValue())) && ((Boolean) HangoutDesktopChannelGuideEnableAB.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, C1BKR.LIZIZ.getEventType()) && num != null && num.intValue() == 39 && !LJIJJLI()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Default_");
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "empty";
            }
            sb.append(strTryGetDeviceId);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            DesktopRequestData desktopRequestData = new DesktopRequestData("homepage_hangout", "homepage_hangout_exit_inflow", "", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb), null);
            DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
            ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(desktopRequestData, 1);
            desktopAppManager.getClass();
            DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS962S0100000_25);
        }
    }
}
