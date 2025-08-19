package com.ss.android.ugc.aweme.hamlet.impl.test;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C12QW;
import X.C12QX;
import X.C12R7;
import X.C12R9;
import X.C19797912Ri;
import X.C444950HQc;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS51S0100000_14;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaResponse;
import com.ss.android.ugc.aweme.hamlet.impl.net.HamletApi;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class WorldTestActivity extends AmeActivity {
    public static final /* synthetic */ int A = 0;
    public EditText a;
    public EditText b;
    public EditText c;
    public EditText d;
    public EditText e;
    public EditText f;
    public EditText g;
    public EditText h;
    public EditText i;
    public CheckBox j;
    public CheckBox k;
    public CheckBox l;

    /* renamed from: m, reason: collision with root package name */
    public CheckBox f10327m;
    public CheckBox n;
    public CheckBox o;
    public CheckBox p;
    public CheckBox q;
    public CheckBox r;
    public CheckBox s;

    /* renamed from: t, reason: collision with root package name */
    public CheckBox f10328t;
    public RadioButton u;
    public RadioButton v;
    public RadioButton w;
    public CheckBox x;
    public CheckBox y;
    public Integer z;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        boolean z;
        boolean z2;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        boolean z3 = false;
        if (!DebugHelper.LIZ() || !DebugHelper.LJIIJJI) {
            DebugHelper.LJIIL = C12QX.LIZ().LIZ();
        }
        RadioButton radioButton = this.u;
        RadioButton radioButton2 = null;
        if (radioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rbDeviceLevel0");
            radioButton = null;
        }
        if (DebugHelper.LIZIZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        radioButton.setChecked(z);
        RadioButton radioButton3 = this.v;
        if (radioButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rbDeviceLevel1");
            radioButton3 = null;
        }
        if (DebugHelper.LIZIZ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        radioButton3.setChecked(z2);
        RadioButton radioButton4 = this.w;
        if (radioButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rbDeviceLevel2");
        } else {
            radioButton2 = radioButton4;
        }
        if (DebugHelper.LIZIZ() == 2) {
            z3 = true;
        }
        radioButton2.setChecked(z3);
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
        String string9;
        super.onStop();
        Keva kevaLIZLLL = C12QW.LIZLLL();
        EditText editText = this.a;
        CheckBox checkBox = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etWorldId");
            editText = null;
        }
        Editable text = editText.getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        kevaLIZLLL.storeString("world_id", string);
        Keva kevaLIZLLL2 = C12QW.LIZLLL();
        EditText editText2 = this.b;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etEnterType");
            editText2 = null;
        }
        Editable text2 = editText2.getText();
        if (text2 != null) {
            string2 = text2.toString();
        } else {
            string2 = null;
        }
        kevaLIZLLL2.storeString("enter_type", string2);
        Keva kevaLIZLLL3 = C12QW.LIZLLL();
        EditText editText3 = this.c;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSecUid");
            editText3 = null;
        }
        Editable text3 = editText3.getText();
        if (text3 != null) {
            string3 = text3.toString();
        } else {
            string3 = null;
        }
        kevaLIZLLL3.storeString("sec_uid", string3);
        Keva kevaLIZLLL4 = C12QW.LIZLLL();
        EditText editText4 = this.d;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etConvUid");
            editText4 = null;
        }
        Editable text4 = editText4.getText();
        if (text4 != null) {
            string4 = text4.toString();
        } else {
            string4 = null;
        }
        kevaLIZLLL4.storeString("conv_uid", string4);
        Keva kevaLIZLLL5 = C12QW.LIZLLL();
        EditText editText5 = this.h;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etRoomId");
            editText5 = null;
        }
        Editable text5 = editText5.getText();
        if (text5 != null) {
            string5 = text5.toString();
        } else {
            string5 = null;
        }
        kevaLIZLLL5.storeString("room_id", string5);
        Keva kevaLIZLLL6 = C12QW.LIZLLL();
        EditText editText6 = this.i;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxSource");
            editText6 = null;
        }
        Editable text6 = editText6.getText();
        if (text6 != null) {
            string6 = text6.toString();
        } else {
            string6 = null;
        }
        kevaLIZLLL6.storeString("lynx_source", string6);
        Keva kevaLIZLLL7 = C12QW.LIZLLL();
        EditText editText7 = this.e;
        if (editText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudChannel");
            editText7 = null;
        }
        Editable text7 = editText7.getText();
        if (text7 != null) {
            string7 = text7.toString();
        } else {
            string7 = null;
        }
        kevaLIZLLL7.storeString("cloud_channel", string7);
        Keva kevaLIZLLL8 = C12QW.LIZLLL();
        EditText editText8 = this.f;
        if (editText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudCore");
            editText8 = null;
        }
        Editable text8 = editText8.getText();
        if (text8 != null) {
            string8 = text8.toString();
        } else {
            string8 = null;
        }
        kevaLIZLLL8.storeString("cloud_core", string8);
        Keva kevaLIZLLL9 = C12QW.LIZLLL();
        EditText editText9 = this.g;
        if (editText9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGameCluster");
            editText9 = null;
        }
        Editable text9 = editText9.getText();
        if (text9 != null) {
            string9 = text9.toString();
        } else {
            string9 = null;
        }
        kevaLIZLLL9.storeString("game_cluster", string9);
        Keva kevaLIZLLL10 = C12QW.LIZLLL();
        CheckBox checkBox2 = this.o;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbRawLog");
            checkBox2 = null;
        }
        kevaLIZLLL10.storeBoolean("raw_log", checkBox2.isChecked());
        Keva kevaLIZLLL11 = C12QW.LIZLLL();
        CheckBox checkBox3 = this.r;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbUseInternalLynx");
        } else {
            checkBox = checkBox3;
        }
        kevaLIZLLL11.storeBoolean("use_internal_lynx", checkBox.isChecked());
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.tes.WorldTestActivity", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.tes.WorldTestActivity", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = WorldTestActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        LogUtil.LIZ("WorldTestActivity", "onCreate");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1502);
        View viewFindViewById = findViewById(R.id.hyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        EditText editText = (EditText) viewFindViewById;
        this.a = editText;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etWorldId");
            editText = null;
        }
        editText.setText("100001");
        View viewFindViewById2 = findViewById(R.id.hw8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (EditText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.hx__res_0x7f0a371a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.c = (EditText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.hw4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.d = (EditText) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.hwz);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.e = (EditText) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.hw0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.f = (EditText) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.hxb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.g = (EditText) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.hx__res_0x7f0a3716);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.h = (EditText) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.c8x);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.j = (CheckBox) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.c8_);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.k = (CheckBox) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.c9g);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.l = (CheckBox) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.hxq);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.i = (EditText) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.c87);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.f10327m = (CheckBox) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.c9b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.n = (CheckBox) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.c9i);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.o = (CheckBox) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.c9k);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.p = (CheckBox) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.c86);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.q = (CheckBox) viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.c9t);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.r = (CheckBox) viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.c9s);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.s = (CheckBox) viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.c8__res_0x7f0a1918);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.f10328t = (CheckBox) viewFindViewById20;
        View viewFindViewById21 = findViewById(R.id.frq);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.u = (RadioButton) viewFindViewById21;
        View viewFindViewById22 = findViewById(R.id.frr);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.v = (RadioButton) viewFindViewById22;
        View viewFindViewById23 = findViewById(R.id.frs);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.w = (RadioButton) viewFindViewById23;
        View viewFindViewById24 = findViewById(R.id.c9a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.x = (CheckBox) viewFindViewById24;
        View viewFindViewById25 = findViewById(R.id.c9l);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.y = (CheckBox) viewFindViewById25;
        CheckBox checkBox = this.j;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbCreateRoom");
            checkBox = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.12R2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rbCreateRoom onCheckedChanged:");
                sb.append(z);
                LogUtil.LIZ("WorldTestActivity", StringBuilderCache.release(sb));
                if (!z) {
                    EditText editText3 = this.a.h;
                    if (editText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etRoomId");
                        editText3 = null;
                    }
                    editText3.setText("");
                }
            }
        });
        CheckBox checkBox2 = this.l;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbQAApk");
            checkBox2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox2, new CompoundButton.OnCheckedChangeListener() { // from class: X.12R3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cbQAApk onCheckedChanged:");
                sb.append(z);
                LogUtil.LIZ("WorldTestActivity", StringBuilderCache.release(sb));
                C12QW.LJ().storeBoolean("use_qa_apk", z);
            }
        });
        CheckBox checkBox3 = this.l;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbQAApk");
            checkBox3 = null;
        }
        checkBox3.setChecked(C12QW.LIZIZ("use_qa_apk"));
        CheckBox checkBox4 = this.o;
        if (checkBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbRawLog");
            checkBox4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox4, new CompoundButton.OnCheckedChangeListener() { // from class: X.12R6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cbRawLog onCheckedChanged:");
                sb.append(z);
                LogUtil.LIZ("WorldTestActivity", StringBuilderCache.release(sb));
                LogUtil.LIZIZ = z;
            }
        });
        CheckBox checkBox5 = this.r;
        if (checkBox5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbUseInternalLynx");
            checkBox5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox5, new CompoundButton.OnCheckedChangeListener() { // from class: X.12R4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cbUseInternalLynx onCheckedChanged:");
                sb.append(z);
                LogUtil.LIZ("WorldTestActivity", StringBuilderCache.release(sb));
                DebugHelper.LJIILL = z;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cnk), new ACListenerS40S0100000_2(this, 2303));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cnl), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.hamlet.impl.test.WorldTestActivity.onCreate.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass6.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass6 anonymousClass6, View view) {
                anonymousClass6.getClass();
                AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(216);
                String simpleName = null;
                Call<WorldMetaResponse> apkMeta = ((HamletApi) C19797912Ri.LIZIZ.create(HamletApi.class)).getApkMeta(null, null);
                WorldTechMonitor.netApiRequest(apkMeta);
                apkMeta.enqueue(new C12R9(aFLambdaS397S0000000_39));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass6.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.tes.WorldTestActivity$onCreate$6", "com_ss_android_ugc_aweme_hamlet_impl_test_WorldTestActivity$onCreate$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cnh), new ACListenerS51S0100000_14(this, 44));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cnj), new ACListenerS40S0100000_2(this, 2304));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cqs), new ACListenerS40S0100000_2(this, 2305));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cqr), new ACListenerS40S0100000_2(this, 2299));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.clz), new ACListenerS40S0100000_2(this, 2300));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.coh), new ACListenerS40S0100000_2(this, 2301));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.chk), new ACListenerS51S0100000_14(this, 41));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.chl), new ACListenerS51S0100000_14(this, 42));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cni), new ACListenerS51S0100000_14(this, 43));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cfz), new ACListenerS43S0100000_6(this, 477));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ck1), new View.OnClickListener() { // from class: X.04o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    throw new RuntimeException("mock crash");
                }
                OperateMonitor.onClick(view, ViewOnClickListenerC1249804o1.class.getName());
                throw new RuntimeException("mock crash");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cjp), new ACListenerS40S0100000_2(this, 2302));
        String string = C12QW.LIZLLL().getString("world_id", null);
        if (string != null) {
            EditText editText3 = this.a;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etWorldId");
                editText3 = null;
            }
            editText3.setText(string);
        }
        String string2 = C12QW.LIZLLL().getString("enter_type", null);
        if (string2 != null) {
            EditText editText4 = this.b;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etEnterType");
                editText4 = null;
            }
            editText4.setText(string2);
        }
        String string3 = C12QW.LIZLLL().getString("sec_uid", null);
        if (string3 != null) {
            EditText editText5 = this.c;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSecUid");
                editText5 = null;
            }
            editText5.setText(string3);
        }
        String string4 = C12QW.LIZLLL().getString("conv_uid", null);
        if (string4 != null) {
            EditText editText6 = this.d;
            if (editText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etConvUid");
                editText6 = null;
            }
            editText6.setText(string4);
        }
        String string5 = C12QW.LIZLLL().getString("room_id", null);
        if (string5 != null) {
            EditText editText7 = this.h;
            if (editText7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etRoomId");
                editText7 = null;
            }
            editText7.setText(string5);
        }
        String string6 = C12QW.LIZLLL().getString("lynx_source", null);
        if (string6 != null) {
            EditText editText8 = this.i;
            if (editText8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxSource");
                editText8 = null;
            }
            editText8.setText(string6);
        }
        String string7 = C12QW.LIZLLL().getString("cloud_channel", null);
        if (string7 != null) {
            EditText editText9 = this.e;
            if (editText9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etCloudChannel");
                editText9 = null;
            }
            editText9.setText(string7);
        }
        String string8 = C12QW.LIZLLL().getString("cloud_core", null);
        if (string8 != null) {
            EditText editText10 = this.f;
            if (editText10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etCloudCore");
                editText10 = null;
            }
            editText10.setText(string8);
        }
        String string9 = C12QW.LIZLLL().getString("game_cluster", null);
        if (string9 != null) {
            EditText editText11 = this.g;
            if (editText11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGameCluster");
                editText11 = null;
            }
            editText11.setText(string9);
        }
        boolean z = C12QW.LIZLLL().getBoolean("raw_log", false);
        CheckBox checkBox6 = this.o;
        if (checkBox6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbRawLog");
            checkBox6 = null;
        }
        checkBox6.setChecked(z);
        boolean z2 = C12QW.LIZLLL().getBoolean("use_internal_lynx", false);
        CheckBox checkBox7 = this.r;
        if (checkBox7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbUseInternalLynx");
            checkBox7 = null;
        }
        checkBox7.setChecked(z2);
        CheckBox checkBox8 = this.o;
        if (checkBox8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbRawLog");
            checkBox8 = null;
        }
        LogUtil.LIZIZ = checkBox8.isChecked();
        Lazy lazy = DebugHelper.LIZ;
        CheckBox checkBox9 = this.r;
        if (checkBox9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbUseInternalLynx");
            checkBox9 = null;
        }
        DebugHelper.LJIILL = checkBox9.isChecked();
        this.z = Integer.valueOf(getIntent().getIntExtra("enter_type", 1));
        EditText editText12 = this.b;
        if (editText12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etEnterType");
            editText12 = null;
        }
        editText12.setText(String.valueOf(this.z));
        String stringExtra = getIntent().getStringExtra("sec_uid");
        if (stringExtra != null) {
            EditText editText13 = this.c;
            if (editText13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSecUid");
                editText13 = null;
            }
            editText13.setText(stringExtra);
        }
        String stringExtra2 = getIntent().getStringExtra("conversation_id");
        if (stringExtra2 != null) {
            EditText editText14 = this.d;
            if (editText14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etConvUid");
            } else {
                editText2 = editText14;
            }
            editText2.setText(stringExtra2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WorldTestActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(Boolean bool, boolean z) {
        String string;
        String string2;
        String str;
        String string3;
        String string4;
        String string5;
        String string6;
        Integer intOrNull;
        String string7;
        String string8;
        String string9;
        Long lValueOf;
        String string10;
        DebugHelper.LJIILJJIL = false;
        CheckBox checkBox = this.j;
        String string11 = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbCreateRoom");
            checkBox = null;
        }
        DebugHelper.LIZIZ = checkBox.isChecked();
        try {
            EditText editText = this.h;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etRoomId");
                editText = null;
            }
            Editable text = editText.getText();
            if (text != null) {
                string9 = text.toString();
            } else {
                string9 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(string9)) {
                EditText editText2 = this.h;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etRoomId");
                    editText2 = null;
                }
                Editable text2 = editText2.getText();
                if (text2 != null && (string10 = text2.toString()) != null) {
                    lValueOf = Long.valueOf(Long.parseLong(string10));
                } else {
                    lValueOf = null;
                }
                DebugHelper.LIZJ = lValueOf;
            } else {
                DebugHelper.LIZJ = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.tes.WorldTestActivity", "collectDebugInfo", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("WorldTestActivity", "collectDebugInfo", th);
        }
        Lazy lazy = DebugHelper.LIZ;
        CheckBox checkBox2 = this.k;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbLocalApk");
            checkBox2 = null;
        }
        DebugHelper.LJ = checkBox2.isChecked();
        CheckBox checkBox3 = this.n;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mockIMOnCall");
            checkBox3 = null;
        }
        DebugHelper.LJFF = checkBox3.isChecked();
        CheckBox checkBox4 = this.f10327m;
        if (checkBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbIMOnCall");
            checkBox4 = null;
        }
        DebugHelper.LJI = checkBox4.isChecked();
        CheckBox checkBox5 = this.p;
        if (checkBox5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbSCRealtimeFps");
            checkBox5 = null;
        }
        DebugHelper.LJII = checkBox5.isChecked();
        CheckBox checkBox6 = this.q;
        if (checkBox6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbHqLogEnable");
            checkBox6 = null;
        }
        DebugHelper.LJIIIIZZ = checkBox6.isChecked();
        CheckBox checkBox7 = this.s;
        if (checkBox7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbUnityLogEnable");
            checkBox7 = null;
        }
        DebugHelper.LJIIIZ = checkBox7.isChecked();
        CheckBox checkBox8 = this.f10328t;
        if (checkBox8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbUnityLogAgentEnable");
            checkBox8 = null;
        }
        DebugHelper.LJIIJ = checkBox8.isChecked();
        CheckBox checkBox9 = this.x;
        if (checkBox9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enableMockDeviceLevel");
            checkBox9 = null;
        }
        DebugHelper.LJIIJJI = checkBox9.isChecked();
        CheckBox checkBox10 = this.y;
        if (checkBox10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("landscapeEnable");
            checkBox10 = null;
        }
        DebugHelper.LJIIZILJ = checkBox10.isChecked();
        RadioButton radioButton = this.u;
        if (radioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rbDeviceLevel0");
            radioButton = null;
        }
        int iIntValue = 1;
        if (radioButton.isChecked()) {
            DebugHelper.LJIIL = 0;
        } else {
            RadioButton radioButton2 = this.v;
            if (radioButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rbDeviceLevel1");
                radioButton2 = null;
            }
            if (radioButton2.isChecked()) {
                DebugHelper.LJIIL = 1;
            } else {
                RadioButton radioButton3 = this.w;
                if (radioButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rbDeviceLevel2");
                    radioButton3 = null;
                }
                if (radioButton3.isChecked()) {
                    DebugHelper.LJIIL = 2;
                }
            }
        }
        EditText editText3 = this.d;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etConvUid");
            editText3 = null;
        }
        Editable text3 = editText3.getText();
        if (text3 != null && (string8 = text3.toString()) != null) {
            DebugHelper.LJIILIIL = string8;
        }
        EditText editText4 = this.g;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGameCluster");
            editText4 = null;
        }
        Editable text4 = editText4.getText();
        if (text4 != null && (string7 = text4.toString()) != null && string7.length() != 0) {
            C444950HQc.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("X-Hamlet-Game-Cluster", string7)));
        } else {
            C444950HQc.LIZIZ(null);
        }
        EditText editText5 = this.b;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etEnterType");
            editText5 = null;
        }
        Editable text5 = editText5.getText();
        if (text5 != null && (string6 = text5.toString()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string6)) != null) {
            iIntValue = intOrNull.intValue();
        }
        EditText editText6 = this.a;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etWorldId");
            editText6 = null;
        }
        Editable text6 = editText6.getText();
        if (text6 != null) {
            string = text6.toString();
        } else {
            string = null;
        }
        EditText editText7 = this.c;
        if (editText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSecUid");
            editText7 = null;
        }
        Editable text7 = editText7.getText();
        if (text7 != null) {
            string2 = text7.toString();
        } else {
            string2 = null;
        }
        if (DebugHelper.LIZ()) {
            str = DebugHelper.LJIILIIL;
        } else {
            str = null;
        }
        EditText editText8 = this.e;
        if (editText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudChannel");
            editText8 = null;
        }
        Editable text8 = editText8.getText();
        if (text8 != null) {
            string3 = text8.toString();
        } else {
            string3 = null;
        }
        EditText editText9 = this.f;
        if (editText9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etCloudCore");
            editText9 = null;
        }
        Editable text9 = editText9.getText();
        if (text9 != null) {
            string4 = text9.toString();
        } else {
            string4 = null;
        }
        EditText editText10 = this.i;
        if (editText10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxSource");
            editText10 = null;
        }
        Editable text10 = editText10.getText();
        if (text10 != null && (string5 = text10.toString()) != null) {
            string11 = StringsKt__StringsKt.trim((CharSequence) string5).toString();
        }
        SmartRouter.buildRoute(this, C12R7.LIZIZ(bool, string, "test", iIntValue, string2, str, string3, string4, string11, z)).open();
    }
}
