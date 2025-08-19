package com.bytedance.ug.sdk.luckycat.impl.lynx;

import X.C1157710g7i;
import X.C1554790qSA;
import X.C19843512di;
import X.C1CT6;
import X.C1CT8;
import X.C969180bDd;
import X.InterfaceC1154390g2M;
import X.InterfaceC1155450g44;
import X.InterfaceC969190bDe;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.model.SchemaUIConfig;
import com.bytedance.ug.sdk.tools.lifecycle.ILifeCyclePageView;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class LuckyCatLynxActivity extends AppCompatActivity implements InterfaceC969190bDe, ILifeCyclePageView, InterfaceC1154390g2M {
    public static final Map<String, Integer> h = MapsKt__MapsKt.mapOf(TuplesKt.to("state_unspecified", 0), TuplesKt.to("state_unchanged", 1), TuplesKt.to("state_hidden", 2), TuplesKt.to("state_always_hidden", 3), TuplesKt.to("state_visible", 4), TuplesKt.to("state_always_visible", 5), TuplesKt.to("adjust_unspecified", 0), TuplesKt.to("adjust_resize", 16), TuplesKt.to("adjust_pan", 32), TuplesKt.to("is_forward_navigation", 256), TuplesKt.to("adjust_nothing", 48));
    public String a = "";
    public SchemaUIConfig b;
    public LuckyCatLynxFragment c;
    public C1CT8 d;
    public C1CT6 e;
    public View f;
    public final Long g;

    @Override // X.InterfaceC969190bDe
    public final boolean LLLJIL() throws JSONException {
        LuckyCatLynxFragment luckyCatLynxFragment = this.c;
        if (luckyCatLynxFragment != null) {
            luckyCatLynxFragment.sendBackKeyPressedEvent();
            return true;
        }
        return false;
    }

    public final String getCurUrl() {
        LuckyCatLynxFragment luckyCatLynxFragment = this.c;
        if (luckyCatLynxFragment != null) {
            return luckyCatLynxFragment.n;
        }
        return "";
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LuckyCatLynxFragment luckyCatLynxFragment = this.c;
        if (luckyCatLynxFragment != null) {
            luckyCatLynxFragment.onPageVisible();
        }
    }

    public LuckyCatLynxActivity() {
        this.g = -1L;
        this.g = Long.valueOf(System.currentTimeMillis());
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        SchemaUIConfig schemaUIConfig = this.b;
        if (schemaUIConfig == null || !schemaUIConfig.isCancelAnimation()) {
            overridePendingTransition(R.anim.__res_0x7f010275, R.anim.__res_0x7f010274);
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.ILifeCyclePageView
    public final JSONObject getLifeCyclePageInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", getCurUrl());
        jSONObject.put("schema", this.a);
        jSONObject.put("page_type", "lifecycle");
        return jSONObject;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() throws JSONException {
        super.onPause();
        LuckyCatLynxFragment luckyCatLynxFragment = this.c;
        if (luckyCatLynxFragment != null) {
            luckyCatLynxFragment.c = false;
            InterfaceC1155450g44 interfaceC1155450g44 = luckyCatLynxFragment.g;
            if (interfaceC1155450g44 != null) {
                interfaceC1155450g44.onHide();
                luckyCatLynxFragment.sendPageVisibleEvent(false);
            }
            C1157710g7i c1157710g7i = luckyCatLynxFragment.r;
            if (c1157710g7i != null) {
                c1157710g7i.LJIIL();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.LuckyCatLynxActivity", "com_bytedance_ug_sdk_luckycat_impl_lynx_LuckyCatLynxActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Intent intentLIZJ;
        SchemaUIConfig schemaUIConfig = this.b;
        if (schemaUIConfig != null && schemaUIConfig.isBlockBackPress()) {
            LuckyCatLynxFragment luckyCatLynxFragment = this.c;
            if (luckyCatLynxFragment != null) {
                luckyCatLynxFragment.sendBackKeyPressedEvent();
                return;
            }
            return;
        }
        if ((!C969180bDd.LIZ(this) || !C969180bDd.LIZIZ(this)) && !isFinishing()) {
            if (isTaskRoot() && (intentLIZJ = C1554790qSA.LIZJ(this, getPackageName())) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentLIZJ);
            }
            finish();
        }
    }

    public final C19843512di W3() {
        C19843512di c19843512di = new C19843512di();
        SchemaUIConfig schemaUIConfig = this.b;
        if (schemaUIConfig != null) {
            Window window = getWindow();
            if (window != null && Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
            if (schemaUIConfig.isTransStatusBar()) {
                c19843512di.LIZIZ = true;
                c19843512di.LIZ(R.color.__res_0x7f0615d2);
            } else {
                String statusBarBgColor = schemaUIConfig.getStatusBarBgColor();
                if (statusBarBgColor != null && statusBarBgColor.length() != 0) {
                    try {
                        c19843512di.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(schemaUIConfig.getStatusBarBgColor());
                        Result.m1866constructorimpl(c19843512di);
                        return c19843512di;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ly.LuckyCatLynxActivity", "getImmersedStatusBarConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return c19843512di;
                    }
                }
                c19843512di.LIZ(R.color.__res_0x7f0615d3);
                return c19843512di;
            }
        }
        return c19843512di;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        String stringExtra;
        super.onSaveInstanceState(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("luckycat_init_data");
        } else {
            stringExtra = null;
        }
        bundle.putString("luckycat_init_data", stringExtra);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0296  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxActivity.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r12, java.lang.String[] r13, int[] r14) {
        /*
            r11 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            r3 = 102611(0x190d3, float:1.43789E-40)
            r7 = r11
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r1 = 1
            if (r0 != 0) goto L5a
            r0 = 3
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r2 = 0
            r8[r2] = r0
            r8[r1] = r13
            r0 = 2
            r8[r0] = r14
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L5a
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r10.<init>(r2, r0)
            r0 = -1053079814(0xffffffffc13b46fa, float:-11.704828)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r5 = "androidx/appcompat/app/AppCompatActivity"
            java.lang.String r6 = "onRequestPermissionsResult"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L5a
        L52:
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            r0.onRequestPermissionsResult(r7, r13, r14, r1)
            return
        L5a:
            super.onRequestPermissionsResult(r12, r13, r14)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxActivity.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
