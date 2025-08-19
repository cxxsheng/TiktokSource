package com.bytedance.sdk.bdlynx.container;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1299920jp5;
import X.C19835012cL;
import X.InterfaceC1299910jp4;
import X.InterfaceC19835312cO;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bdlynx.container.BDLynxActivity;
import com.bytedance.sdk.bdlynx.template.LynxTemplateManager;
import com.bytedance.sdk.bdlynx.view.BDLynxView;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.lynx.devtoolwrapper.LynxDevtoolGlobalHelper;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public class BDLynxActivity extends Activity {
    public static final Map<String, BDLynxActivity> f = new LinkedHashMap();
    public String a;
    public Uri b;
    public boolean c;
    public String d;
    public final Map<Integer, View> e = new LinkedHashMap();

    public final View LIZ(int i) {
        Map<Integer, View> map = this.e;
        Integer numValueOf = Integer.valueOf(R.id.brf);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = (View) linkedHashMap.get(numValueOf);
        if (viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.brf);
            if (viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById == null) {
                return null;
            }
            linkedHashMap.put(numValueOf, viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById;
    }

    public final BDLynxView LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.brf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById, "findViewById(R.id.bdlynx_view)");
        return (BDLynxView) viewCom_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById;
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        String str;
        super.onDestroy();
        BDLynxView bDLynxView = (BDLynxView) LIZ(R.id.brf);
        bDLynxView.getClass();
        bDLynxView.a.getClass();
        bDLynxView.getLynxView().destroy();
        if (this.c && (str = this.a) != null) {
            Map<String, BDLynxActivity> map = f;
            Intrinsics.checkNotNull(str);
            map.remove(str);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.bdl1.con.BDLynxActivity", "com_bytedance_sdk_bdlynx_container_BDLynxActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.bdl1.con.BDLynxActivity", "com_bytedance_sdk_bdlynx_container_BDLynxActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String str;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.bdl1.con.BDLynxActivity", "INVOKESPECIAL_com_bytedance_sdk_bdlynx_container_BDLynxActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0564);
        getWindow().setSoftInputMode(48);
        this.a = getIntent().getStringExtra("url");
        String stringExtra = getIntent().getStringExtra("scope");
        if (stringExtra == null) {
            stringExtra = "default";
        }
        this.d = stringExtra;
        this.b = getIntent().getData();
        boolean zIsRemoteDebugAvailable = LynxDevtoolGlobalHelper.getInstance().isRemoteDebugAvailable();
        this.c = zIsRemoteDebugAvailable;
        if (zIsRemoteDebugAvailable && (str = this.a) != null) {
            Map<String, BDLynxActivity> map = f;
            Intrinsics.checkNotNull(str);
            map.put(str, this);
        }
        String str2 = this.a;
        Uri uri = this.b;
        if (str2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LIZIZ().getLynxView());
            LIZIZ().LIZIZ(str2, "");
        } else {
            if (uri == null) {
                return;
            }
            C19835012cL.LIZ(uri, new InterfaceC19835312cO() { // from class: X.12cK
                @Override // X.InterfaceC19835312cO
                public final void LIZ(String query) throws JSONException {
                    Intrinsics.checkNotNullParameter(query, "query");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ.LIZIZ().getLynxView());
                    this.LIZ.LIZIZ().LIZIZ(query, "");
                }

                @Override // X.InterfaceC19835312cO
                public final void LIZIZ(String url) throws JSONException {
                    Intrinsics.checkNotNullParameter(url, "url");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ.LIZIZ().getLynxView());
                    this.LIZ.LIZIZ().LIZIZ(url, "");
                }

                @Override // X.InterfaceC19835312cO
                public final void LIZJ(C19835212cN bdLynxEntity) {
                    Intrinsics.checkNotNullParameter(bdLynxEntity, "bdLynxEntity");
                    final BDLynxActivity bDLynxActivity = this.LIZ;
                    bDLynxActivity.getClass();
                    ConcurrentHashMap<String, InterfaceC19834712cI> concurrentHashMap = C19834212cD.LIZ;
                    String name = bDLynxActivity.d;
                    if (name == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scope");
                        name = null;
                    }
                    Intrinsics.checkNotNullParameter(name, "name");
                    ConcurrentHashMap<String, InterfaceC19834712cI> concurrentHashMap2 = C19834212cD.LIZ;
                    InterfaceC19834712cI lynxTemplateManager = concurrentHashMap2.get(name);
                    if (lynxTemplateManager == null) {
                        lynxTemplateManager = new LynxTemplateManager();
                        concurrentHashMap2.put(name, lynxTemplateManager);
                    }
                    lynxTemplateManager.LIZ(bdLynxEntity.LIZ, bdLynxEntity.LIZIZ, bdLynxEntity.LIZJ, new AbstractC19835712cS(bDLynxActivity) { // from class: X.12cP
                        @Override // X.InterfaceC19836012cV
                        public final void onFail(int i) {
                        }
                    });
                }
            });
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Intrinsics.checkNotNullParameter(this, "activity");
        InterfaceC1299910jp4 interfaceC1299910jp4 = (InterfaceC1299910jp4) C1299920jp5.LIZ.LIZ(InterfaceC1299910jp4.class);
        if (interfaceC1299910jp4 != null) {
            interfaceC1299910jp4.LIZ();
        }
    }
}
