package com.ss.android.ugc.aweme.search.vision;

import X.C02V1;
import X.C0QLV;
import X.C1189180gwT;
import X.C1198550hBa;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC1017790cU2;
import X.InterfaceC1178950gfy;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchActivity extends CommoditySearchActivity implements InterfaceC1178950gfy, C0QLV {
    public final Lazy g = LazyKt__LazyJVMKt.lazy((PhotoSearchActivity$sActivities$2) new Function0<Map<Object, ? extends Object>>() { // from class: com.ss.android.ugc.aweme.search.vision.PhotoSearchActivity$sActivities$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Object, ? extends Object> invoke() {
            return C02V1.LIZ();
        }
    });
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 964));

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        return (InterfaceC1017790cU2) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final boolean h4() {
        List<String> tabNameList;
        String searchChannel;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        C1189180gwT c1189180gwT = this.b;
        String searchEntrance = null;
        if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
            tabNameList = photoEnterModel3.getTabNameList();
        } else {
            tabNameList = null;
        }
        C1189180gwT c1189180gwT2 = this.b;
        if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
            searchChannel = photoEnterModel2.getSearchChannel();
        } else {
            searchChannel = null;
        }
        C1189180gwT c1189180gwT3 = this.b;
        if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
            searchEntrance = photoEnterModel.getSearchEntrance();
        }
        if (tabNameList != null && tabNameList.size() > 1 && !C1198550hBa.LIZ(searchChannel, searchEntrance)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity, com.ss.android.ugc.aweme.search.vision.PhotoSearchWithAssignUiModeActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.PhotoSearchActivity", "com_ss_android_ugc_aweme_search_vision_PhotoSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.vis.PhotoSearchActivity", "com_ss_android_ugc_aweme_search_vision_PhotoSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    @Override // com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String X3() {
        /*
            r4 = this;
            boolean r0 = r4.h4()
            if (r0 == 0) goto Ld
            X.0hBq r0 = X.C1198390hBK.n
            java.lang.String r0 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r0)
            return r0
        Ld:
            X.0gwT r0 = r4.b
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig r0 = r0.b
            if (r0 == 0) goto L44
            boolean r0 = r0.getResultPanelRightAnim()
            r3 = 1
            if (r0 != r3) goto L44
        L1c:
            X.0gwT r0 = r4.b
            r2 = 0
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L42
            java.lang.String r1 = r0.getSearchEntrance()
        L29:
            X.0gwT r0 = r4.b
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L35
            java.lang.String r2 = r0.getSearchChannel()
        L35:
            boolean r0 = com.ss.android.ugc.aweme.search.vision.util.Utils.LJIJJLI(r1, r2, r3)
            if (r0 == 0) goto L46
            X.0hBr r0 = com.ss.android.ugc.aweme.search.vision.result.FindSimilarSearchFragment.k
            java.lang.String r0 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r0)
            return r0
        L42:
            r1 = r2
            goto L29
        L44:
            r3 = 0
            goto L1c
        L46:
            X.0hBx r0 = com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment.y
            java.lang.String r0 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.PhotoSearchActivity.X3():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity
    public final void a4() {
        String searchEntrance;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchUIConfig photoSearchUIConfig2;
        C1189180gwT c1189180gwT = this.b;
        boolean z = true;
        if (c1189180gwT != null && (photoSearchUIConfig2 = c1189180gwT.b) != null && photoSearchUIConfig2.getResultPanelFadeAnim() == 2) {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            return;
        }
        C1189180gwT c1189180gwT2 = this.b;
        if (c1189180gwT2 == null || (photoSearchUIConfig = c1189180gwT2.b) == null || !photoSearchUIConfig.getResultPanelRightAnim()) {
            z = false;
        }
        C1189180gwT c1189180gwT3 = this.b;
        String searchChannel = null;
        if (c1189180gwT3 != null && (photoEnterModel2 = c1189180gwT3.a) != null) {
            searchEntrance = photoEnterModel2.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        C1189180gwT c1189180gwT4 = this.b;
        if (c1189180gwT4 != null && (photoEnterModel = c1189180gwT4.a) != null) {
            searchChannel = photoEnterModel.getSearchChannel();
        }
        if (!Utils.LJIJJLI(searchEntrance, searchChannel, z) && !Utils.LJIILLIIL(this.b)) {
            overridePendingTransition(0, 0);
        } else {
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity
    public final void c4() {
        String searchEntrance;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoSearchUIConfig photoSearchUIConfig;
        PhotoSearchUIConfig photoSearchUIConfig2;
        C1189180gwT c1189180gwT = this.b;
        boolean z = true;
        if (c1189180gwT != null && (photoSearchUIConfig2 = c1189180gwT.b) != null && photoSearchUIConfig2.getResultPanelFadeAnim() == 2) {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            return;
        }
        C1189180gwT c1189180gwT2 = this.b;
        if (c1189180gwT2 == null || (photoSearchUIConfig = c1189180gwT2.b) == null || !photoSearchUIConfig.getResultPanelRightAnim()) {
            z = false;
        }
        C1189180gwT c1189180gwT3 = this.b;
        String searchChannel = null;
        if (c1189180gwT3 != null && (photoEnterModel2 = c1189180gwT3.a) != null) {
            searchEntrance = photoEnterModel2.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        C1189180gwT c1189180gwT4 = this.b;
        if (c1189180gwT4 != null && (photoEnterModel = c1189180gwT4.a) != null) {
            searchChannel = photoEnterModel.getSearchChannel();
        }
        if (!Utils.LJIJJLI(searchEntrance, searchChannel, z) && !Utils.LJIILLIIL(this.b)) {
            overridePendingTransition(0, 0);
        } else {
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    @Override // com.ss.android.ugc.aweme.search.vision.CommoditySearchActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment getFragment() {
        /*
            r4 = this;
            boolean r0 = r4.h4()
            if (r0 == 0) goto Lc
            X.0hBK r0 = new X.0hBK
            r0.<init>()
            return r0
        Lc:
            X.0gwT r0 = r4.b
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig r0 = r0.b
            if (r0 == 0) goto L42
            boolean r0 = r0.getResultPanelRightAnim()
            r3 = 1
            if (r0 != r3) goto L42
        L1b:
            X.0gwT r0 = r4.b
            r2 = 0
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L40
            java.lang.String r1 = r0.getSearchEntrance()
        L28:
            X.0gwT r0 = r4.b
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L34
            java.lang.String r2 = r0.getSearchChannel()
        L34:
            boolean r0 = com.ss.android.ugc.aweme.search.vision.util.Utils.LJIJJLI(r1, r2, r3)
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.search.vision.result.FindSimilarSearchFragment r0 = new com.ss.android.ugc.aweme.search.vision.result.FindSimilarSearchFragment
            r0.<init>()
            return r0
        L40:
            r1 = r2
            goto L28
        L42:
            r3 = 0
            goto L1b
        L44:
            X.0gwT r0 = r4.b
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.getSearchEntrance()
            if (r0 != 0) goto L62
        L52:
            X.0gwT r0 = r4.b
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel r0 = r0.a
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getEnterFromSecond()
            if (r0 != 0) goto L62
        L60:
            java.lang.String r0 = ""
        L62:
            boolean r0 = X.C1200190hEE.LIZ(r0)
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment r0 = new com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment
            r0.<init>()
            return r0
        L6e:
            com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment r0 = new com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.PhotoSearchActivity.getFragment():androidx.fragment.app.Fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBackPressed() {
        /*
            r4 = this;
            androidx.fragment.app.FragmentManager r1 = r4.getSupportFragmentManager()
            java.lang.String r0 = r4.X3()
            androidx.fragment.app.Fragment r1 = r1.findFragmentByTag(r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment
            java.lang.String r2 = "back_key_return"
            r3 = 0
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment r1 = (com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment) r1
            kotlin.Lazy r0 = r1.r
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment r0 = (com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment) r0
            if (r0 == 0) goto L27
            boolean r0 = r0.handleBackPressed()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L3f
            super.onBackPressed()
            kotlin.Lazy r0 = r1.r
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment r0 = (com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment) r0
            if (r0 == 0) goto L3f
            r0.ZV(r2)
        L3f:
            return
        L40:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.vision.result.FindSimilarSearchFragment
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.search.vision.result.FindSimilarSearchFragment r1 = (com.ss.android.ugc.aweme.search.vision.result.FindSimilarSearchFragment) r1
            com.ss.android.ugc.aweme.search.vision.FindSimilarSearchResultFragment r0 = r1.uV()
        L4a:
            if (r0 == 0) goto L54
            boolean r1 = r0.handleBackPressed()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
        L54:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r1 != 0) goto L64
            super.onBackPressed()
            if (r0 == 0) goto L64
            r0.eW(r2)
        L64:
            return
        L65:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment r1 = (com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment) r1
            kotlin.Lazy r0 = r1.r
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment r0 = (com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment) r0
            goto L4a
        L74:
            boolean r0 = r1 instanceof X.C1198390hBK
            if (r0 == 0) goto L83
            X.0hBK r1 = (X.C1198390hBK) r1
            X.0hBG r0 = r1.uV()
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment r0 = r0.e
            goto L4a
        L83:
            r0 = r3
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.PhotoSearchActivity.onBackPressed():void");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        int intValue;
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (Build.VERSION.SDK_INT >= 30 && ((intValue = ABManager.getInstance().getIntValue(true, "ecom_search_srp_recycle_opt", 31744, 0)) == 1 || intValue == 3)) {
            C02V1.LIZIZ(this, (Map) this.g.getValue());
        }
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(1);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && ("PhotoSearchActivity".equals("LivePlayActivity") || "PhotoSearchActivity".equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = 1;
        }
        super.setRequestedOrientation(1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PhotoSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
