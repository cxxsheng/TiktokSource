package com.ss.android.ugc.aweme.hamlet.impl.test;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C12QW;
import X.C12R7;
import X.C19787912Nm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS51S0100000_14;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class WorldTestPerfActivity extends AmeActivity {
    public final String a = "WorldTestPerfActivity";
    public EditText b;
    public EditText c;
    public EditText d;
    public EditText e;
    public EditText f;
    public EditText g;
    public EditText h;
    public EditText i;
    public CheckBox j;
    public EditText k;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        super.onStop();
        Keva kevaLIZLLL = C12QW.LIZLLL();
        EditText editText = this.b;
        String string9 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etUid");
            editText = null;
        }
        Editable text = editText.getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        kevaLIZLLL.storeString("perf_uid", string);
        Keva kevaLIZLLL2 = C12QW.LIZLLL();
        EditText editText2 = this.c;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etRoomId");
            editText2 = null;
        }
        Editable text2 = editText2.getText();
        if (text2 != null) {
            string2 = text2.toString();
        } else {
            string2 = null;
        }
        kevaLIZLLL2.storeString("perf_room_id", string2);
        Keva kevaLIZLLL3 = C12QW.LIZLLL();
        EditText editText3 = this.d;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etServerAddressEt");
            editText3 = null;
        }
        Editable text3 = editText3.getText();
        if (text3 != null) {
            string3 = text3.toString();
        } else {
            string3 = null;
        }
        kevaLIZLLL3.storeString("perf_server_address", string3);
        Keva kevaLIZLLL4 = C12QW.LIZLLL();
        EditText editText4 = this.e;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etServerId");
            editText4 = null;
        }
        Editable text4 = editText4.getText();
        if (text4 != null) {
            string4 = text4.toString();
        } else {
            string4 = null;
        }
        kevaLIZLLL4.storeString("perf_server_id", string4);
        Keva kevaLIZLLL5 = C12QW.LIZLLL();
        EditText editText5 = this.f;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etWorldId");
            editText5 = null;
        }
        Editable text5 = editText5.getText();
        if (text5 != null) {
            string5 = text5.toString();
        } else {
            string5 = null;
        }
        kevaLIZLLL5.storeString("perf_world_id", string5);
        Keva kevaLIZLLL6 = C12QW.LIZLLL();
        EditText editText6 = this.g;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etBundleUrl");
            editText6 = null;
        }
        Editable text6 = editText6.getText();
        if (text6 != null) {
            string6 = text6.toString();
        } else {
            string6 = null;
        }
        kevaLIZLLL6.storeString("perf_bundle_url", string6);
        Keva kevaLIZLLL7 = C12QW.LIZLLL();
        EditText editText7 = this.h;
        if (editText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etBundleName");
            editText7 = null;
        }
        Editable text7 = editText7.getText();
        if (text7 != null) {
            string7 = text7.toString();
        } else {
            string7 = null;
        }
        kevaLIZLLL7.storeString("perf_bundle_name", string7);
        Keva kevaLIZLLL8 = C12QW.LIZLLL();
        EditText editText8 = this.i;
        if (editText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etAssetName");
            editText8 = null;
        }
        Editable text8 = editText8.getText();
        if (text8 != null) {
            string8 = text8.toString();
        } else {
            string8 = null;
        }
        kevaLIZLLL8.storeString("perf_asset_name", string8);
        Keva kevaLIZLLL9 = C12QW.LIZLLL();
        CheckBox checkBox = this.j;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbLocalApk");
            checkBox = null;
        }
        kevaLIZLLL9.storeBoolean("perf_use_local_apk", checkBox.isChecked());
        Keva kevaLIZLLL10 = C12QW.LIZLLL();
        EditText editText9 = this.k;
        if (editText9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudChannel");
            editText9 = null;
        }
        Editable text9 = editText9.getText();
        if (text9 != null) {
            string9 = text9.toString();
        }
        kevaLIZLLL10.storeString("perf_cloud_channel", string9);
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.tes.WorldTestPerfActivity", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestPerfActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.tes.WorldTestPerfActivity", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestPerfActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(boolean z) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        Lazy lazy = DebugHelper.LIZ;
        C19787912Nm c19787912Nm = new C19787912Nm();
        EditText editText = this.b;
        String string17 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etUid");
            editText = null;
        }
        Editable text = editText.getText();
        if (text != null && (string16 = text.toString()) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) string16).toString();
        } else {
            string = null;
        }
        c19787912Nm.LIZ = string;
        EditText editText2 = this.c;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etRoomId");
            editText2 = null;
        }
        Editable text2 = editText2.getText();
        if (text2 != null && (string15 = text2.toString()) != null) {
            string2 = StringsKt__StringsKt.trim((CharSequence) string15).toString();
        } else {
            string2 = null;
        }
        c19787912Nm.LIZIZ = string2;
        EditText editText3 = this.d;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etServerAddressEt");
            editText3 = null;
        }
        Editable text3 = editText3.getText();
        if (text3 != null && (string14 = text3.toString()) != null) {
            string3 = StringsKt__StringsKt.trim((CharSequence) string14).toString();
        } else {
            string3 = null;
        }
        c19787912Nm.LIZJ = string3;
        EditText editText4 = this.e;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etServerId");
            editText4 = null;
        }
        Editable text4 = editText4.getText();
        if (text4 != null && (string13 = text4.toString()) != null) {
            string4 = StringsKt__StringsKt.trim((CharSequence) string13).toString();
        } else {
            string4 = null;
        }
        c19787912Nm.LIZLLL = string4;
        EditText editText5 = this.f;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etWorldId");
            editText5 = null;
        }
        Editable text5 = editText5.getText();
        if (text5 != null && (string12 = text5.toString()) != null) {
            string5 = StringsKt__StringsKt.trim((CharSequence) string12).toString();
        } else {
            string5 = null;
        }
        c19787912Nm.LJ = string5;
        EditText editText6 = this.g;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etBundleUrl");
            editText6 = null;
        }
        Editable text6 = editText6.getText();
        if (text6 != null && (string11 = text6.toString()) != null) {
            string6 = StringsKt__StringsKt.trim((CharSequence) string11).toString();
        } else {
            string6 = null;
        }
        c19787912Nm.LJFF = string6;
        EditText editText7 = this.h;
        if (editText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etBundleName");
            editText7 = null;
        }
        Editable text7 = editText7.getText();
        if (text7 != null && (string10 = text7.toString()) != null) {
            string7 = StringsKt__StringsKt.trim((CharSequence) string10).toString();
        } else {
            string7 = null;
        }
        c19787912Nm.LJII = string7;
        EditText editText8 = this.i;
        if (editText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etAssetName");
            editText8 = null;
        }
        Editable text8 = editText8.getText();
        if (text8 != null && (string9 = text8.toString()) != null) {
            string8 = StringsKt__StringsKt.trim((CharSequence) string9).toString();
        } else {
            string8 = null;
        }
        c19787912Nm.LJI = string8;
        DebugHelper.LJIILLIIL = c19787912Nm;
        CheckBox checkBox = this.j;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbLocalApk");
            checkBox = null;
        }
        DebugHelper.LJ = checkBox.isChecked();
        DebugHelper.LJIILJJIL = true;
        Boolean boolValueOf = Boolean.valueOf(z);
        EditText editText9 = this.k;
        if (editText9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudChannel");
            editText9 = null;
        }
        Editable text9 = editText9.getText();
        if (text9 != null) {
            string17 = text9.toString();
        }
        SmartRouter.buildRoute(this, C12R7.LIZIZ(boolValueOf, null, "test", 1, null, null, string17, null, null, true)).open();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = WorldTestPerfActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.a, "onCreate");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1503);
        View viewFindViewById = findViewById(R.id.hyk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.b = (EditText) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hx__res_0x7f0a3716);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = (EditText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.hya);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        EditText editText = (EditText) viewFindViewById3;
        this.d = editText;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etServerAddressEt");
            editText = null;
        }
        editText.setText("");
        View viewFindViewById4 = findViewById(R.id.hyb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        EditText editText3 = (EditText) viewFindViewById4;
        this.e = editText3;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etServerId");
            editText3 = null;
        }
        editText3.setText("");
        View viewFindViewById5 = findViewById(R.id.hyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        EditText editText4 = (EditText) viewFindViewById5;
        this.f = editText4;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etWorldId");
            editText4 = null;
        }
        editText4.setText("10");
        View viewFindViewById6 = findViewById(R.id.hwx);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        EditText editText5 = (EditText) viewFindViewById6;
        this.g = editText5;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etBundleUrl");
            editText5 = null;
        }
        editText5.setText("https://p26-avatar-webassets.byteimg.com/tos-cn-i-14ueo239jh/20250409/world_bundle_android_92806100-9wyq-PROD.unity3d");
        View viewFindViewById7 = findViewById(R.id.hww);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        EditText editText6 = (EditText) viewFindViewById7;
        this.h = editText6;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etBundleName");
            editText6 = null;
        }
        editText6.setText("world_bundle_android_92806100-9wyq-PROD.unity3d");
        View viewFindViewById8 = findViewById(R.id.hwu);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        EditText editText7 = (EditText) viewFindViewById8;
        this.i = editText7;
        if (editText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etAssetName");
            editText7 = null;
        }
        editText7.setText("Assets/DouyinWorld/World_720983075586.unity");
        View viewFindViewById9 = findViewById(R.id.c8_);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.j = (CheckBox) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.hwz);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        EditText editText8 = (EditText) viewFindViewById10;
        this.k = editText8;
        if (editText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudChannel");
            editText8 = null;
        }
        editText8.setText("104_test_2");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cnk), new ACListenerS40S0100000_2(this, 2306));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cnh), new ACListenerS51S0100000_14(this, 45));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cnj), new ACListenerS40S0100000_2(this, 2307));
        String string = C12QW.LIZLLL().getString("perf_uid", null);
        if (string != null) {
            EditText editText9 = this.b;
            if (editText9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etUid");
                editText9 = null;
            }
            editText9.setText(string);
        }
        String string2 = C12QW.LIZLLL().getString("perf_room_id", null);
        if (string2 != null) {
            EditText editText10 = this.c;
            if (editText10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etRoomId");
                editText10 = null;
            }
            editText10.setText(string2);
        }
        String string3 = C12QW.LIZLLL().getString("perf_server_address", null);
        if (string3 != null) {
            EditText editText11 = this.d;
            if (editText11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etServerAddressEt");
                editText11 = null;
            }
            editText11.setText(string3);
        }
        String string4 = C12QW.LIZLLL().getString("perf_server_id", null);
        if (string4 != null) {
            EditText editText12 = this.e;
            if (editText12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etServerId");
                editText12 = null;
            }
            editText12.setText(string4);
        }
        String string5 = C12QW.LIZLLL().getString("perf_world_id", null);
        if (string5 != null) {
            EditText editText13 = this.f;
            if (editText13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etWorldId");
                editText13 = null;
            }
            editText13.setText(string5);
        }
        String string6 = C12QW.LIZLLL().getString("perf_bundle_url", null);
        if (string6 != null) {
            EditText editText14 = this.g;
            if (editText14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etBundleUrl");
                editText14 = null;
            }
            editText14.setText(string6);
        }
        String string7 = C12QW.LIZLLL().getString("perf_bundle_name", null);
        if (string7 != null) {
            EditText editText15 = this.h;
            if (editText15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etBundleName");
                editText15 = null;
            }
            editText15.setText(string7);
        }
        String string8 = C12QW.LIZLLL().getString("perf_asset_name", null);
        if (string8 != null) {
            EditText editText16 = this.i;
            if (editText16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etAssetName");
                editText16 = null;
            }
            editText16.setText(string8);
        }
        boolean z = C12QW.LIZLLL().getBoolean("perf_use_local_apk", false);
        CheckBox checkBox = this.j;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbLocalApk");
            checkBox = null;
        }
        checkBox.setChecked(z);
        String string9 = C12QW.LIZLLL().getString("perf_cloud_channel", null);
        if (string9 != null) {
            EditText editText17 = this.k;
            if (editText17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etCloudChannel");
            } else {
                editText2 = editText17;
            }
            editText2.setText(string9);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WorldTestPerfActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
