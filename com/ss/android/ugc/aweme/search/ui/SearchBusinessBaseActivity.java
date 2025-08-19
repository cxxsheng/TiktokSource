package com.ss.android.ugc.aweme.search.ui;

import X.C0YR2;
import X.C1190960gzL;
import X.C1IUN;
import X.C878160YQh;
import X.C888000Yln;
import X.InterfaceC1162440gFL;
import X.InterfaceC1178520gfH;
import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public class SearchBusinessBaseActivity extends AmeSSActivity implements InterfaceC1162440gFL {
    public final List<InterfaceC1178520gfH> a;
    public final CopyOnWriteArrayList<InterfaceC1178520gfH> b;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C1IUN.LIZJ.getSearchSessionId();
        Lazy lazy = SearchTools.LIZ;
        SearchTools.LJJIIJZLJL(this);
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZJ = hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ui.SearchBusinessBaseActivity", "com_ss_android_ugc_aweme_search_ui_SearchBusinessBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public SearchBusinessBaseActivity() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(830));
        this.a = new ArrayList();
        this.b = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C878160YQh.LIZ.getClass();
        C878160YQh.LJJIJ(this);
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LJIIJ(hashCode());
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZ(hashCode());
        C888000Yln.LIZJ.LIZJ();
        C0YR2.LJFF(hashCode());
    }

    @Override // X.InterfaceC1162440gFL
    public final void H0(InterfaceC1178520gfH interfaceC1178520gfH) {
        if (interfaceC1178520gfH != null) {
            this.b.remove(interfaceC1178520gfH);
        }
    }

    @Override // X.InterfaceC1162440gFL
    public final void LLJJIJIL(InterfaceC1178520gfH interfaceC1178520gfH) {
        if (interfaceC1178520gfH != null) {
            this.b.add(interfaceC1178520gfH);
        }
    }

    @Override // X.InterfaceC1162440gFL
    public final void LLLII(InterfaceC1178520gfH interfaceC1178520gfH) {
        if (interfaceC1178520gfH != null) {
            ((ArrayList) this.a).remove(interfaceC1178520gfH);
        }
    }

    @Override // X.InterfaceC1162440gFL
    public final void e(InterfaceC1178520gfH interfaceC1178520gfH) {
        if (interfaceC1178520gfH != null) {
            ((ArrayList) this.a).add(interfaceC1178520gfH);
        }
    }

    public final void X3(boolean z) {
        super.onWindowFocusChanged(z);
        Iterator<InterfaceC1178520gfH> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onWindowFocusChanged(z);
        }
        Iterator<InterfaceC1178520gfH> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().onWindowFocusChanged(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C878160YQh.LIZ.getClass();
        C878160YQh.LJJIIJZLJL(this);
        C0YR2.LIZIZ.push(Integer.valueOf(hashCode()));
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZJ(hashCode(), null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        X3(z);
    }
}
