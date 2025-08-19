package com.ss.android.ugc.aweme.account.business.twostep;

import X.C0QTH;
import X.C0VN5;
import X.C0VN6;
import X.C0VN8;
import X.C0VN9;
import X.C0VNF;
import X.C0VNG;
import X.C0VNJ;
import X.C0VNK;
import X.C0VNL;
import X.C0VO4;
import X.C0VO8;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C800460VLl;
import X.C800970VNk;
import X.InterfaceC800920VNf;
import X.InterfaceC817150Vuo;
import Y.ACListenerS56S0100000_19;
import Y.ACallableS406S0100000_19;
import Y.AContinuationS305S0200000_19;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class TwoStepAuthActivity extends AmeSSActivity implements InterfaceC800920VNf, C0VN9 {
    public ImageView a;
    public NormalTitleBar b;
    public ViewStub c;
    public TextView d;
    public C0VNG e;
    public int f = -1;
    public C0VN8 g;
    public String h;
    public String i;
    public String j;
    public boolean k;

    @Override // X.InterfaceC800920VNf
    public final void onError(Integer num, String str) {
    }

    @Override // X.InterfaceC800920VNf
    public final void onTerminate() {
        onBackPressed();
    }

    public final ViewStub X3() {
        ViewStub viewStub = this.c;
        if (viewStub != null) {
            return viewStub;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentStub");
        return null;
    }

    public final TextView Y3() {
        TextView textView = this.d;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("instructionText");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0VNG c0vng = this.e;
        if (c0vng != null) {
            c0vng.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C0VNG c0vng = this.e;
        if (c0vng != null) {
            c0vng.LJ();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C0VN8 c0vn8 = this.g;
        if (c0vn8 != null) {
            Intrinsics.checkNotNull(c0vn8);
            if (c0vn8.onBackPressed()) {
                return;
            }
        }
        this.k = true;
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.k) {
            C0VO8.LIZ().LIZIZ(new C0VO4((String) null, (String) null, (Integer) 0, "User left TwoStepAuthActivity before completing auth process", (String) null, 48));
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.tw.TwoStepAuthActivity", "com_ss_android_ugc_aweme_account_business_twostep_TwoStepAuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.tw.TwoStepAuthActivity", "com_ss_android_ugc_aweme_account_business_twostep_TwoStepAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0VN9
    public final void h1(C0VN8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    @Override // X.InterfaceC800920VNf
    public final void onSuccess(String str) {
        C0VO8.LIZ().LIZIZ(new C0VO4(str, this.j, (Integer) 0, (String) null, (String) null, 48));
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String strLIZIZ;
        String name = TwoStepAuthActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d035a);
        getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary));
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if (!TiktokSkinHelper.isNightMode()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
        }
        View viewFindViewById = findViewById(R.id._3ng_res_0x7f0ac07b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        NormalTitleBar normalTitleBar = (NormalTitleBar) viewFindViewById;
        Intrinsics.checkNotNullParameter(normalTitleBar, "<set-?>");
        this.b = normalTitleBar;
        View viewFindViewById2 = findViewById(R.id._3mu_res_0x7f0ac061);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ViewStub viewStub = (ViewStub) viewFindViewById2;
        Intrinsics.checkNotNullParameter(viewStub, "<set-?>");
        this.c = viewStub;
        View viewFindViewById3 = findViewById(R.id._3mw_res_0x7f0ac063);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.d = textView;
        View viewFindViewById4 = findViewById(R.id._3m__res_0x7f0ac074);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.a = (ImageView) viewFindViewById4;
        NormalTitleBar normalTitleBar2 = this.b;
        ImageView imageView = null;
        NormalTitleBar normalTitleBar3 = null;
        NormalTitleBar normalTitleBar4 = null;
        if (normalTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            normalTitleBar2 = null;
        }
        ImageView startBtn = normalTitleBar2.getStartBtn();
        if (startBtn != null) {
            startBtn.setImageResource(R.drawable.__res_0x7f080776);
        }
        NormalTitleBar normalTitleBar5 = this.b;
        if (normalTitleBar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            normalTitleBar5 = null;
        }
        normalTitleBar5.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0VN7
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
        this.f = getIntent().getIntExtra("auth_type", -1);
        this.i = getIntent().getStringExtra("auth_data");
        this.h = getIntent().getStringExtra("url_path");
        if (this.f == -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown TwoStepAuthType: ");
            sb.append(this.f);
            StringBuilderCache.release(sb);
            finish();
            return;
        }
        if (TextUtils.isEmpty(this.i)) {
            finish();
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        int i = this.f;
        String str = "";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 7) {
                                objectRef.element = "qa_verify";
                                this.e = new C800970VNk(this, X3(), this);
                            }
                        } else {
                            objectRef.element = "sms_verify";
                            Y3().setText(R.string.__res_0x7f11b444);
                            C0VNK c0vnk = new C0VNK(this, X3(), this, "");
                            this.e = c0vnk;
                            c0vnk.c = true;
                        }
                    } else {
                        objectRef.element = "sms_code_verify";
                        NormalTitleBar normalTitleBar6 = this.b;
                        if (normalTitleBar6 != null) {
                            normalTitleBar3 = normalTitleBar6;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                        }
                        normalTitleBar3.setTitle(R.string.__res_0x7f11b446);
                        String bindPhone = C800460VLl.LIZJ().getBindPhone();
                        if (bindPhone != null) {
                            str = bindPhone;
                        }
                        String string = getString(R.string.__res_0x7f11b453);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        Y3().setText(C0QTH.LIZ(StringsKt__StringsKt.indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null), str.length(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextSecondary), str2));
                        this.e = new C0VNL(this, X3(), this, true);
                    }
                } else {
                    objectRef.element = "third_party_verify";
                    Y3().setText(R.string.__res_0x7f11b445);
                    this.e = new C0VNF(this, X3(), this);
                }
            } else {
                objectRef.element = "code_verify";
                NormalTitleBar normalTitleBar7 = this.b;
                if (normalTitleBar7 != null) {
                    normalTitleBar4 = normalTitleBar7;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                }
                normalTitleBar4.setTitle(R.string.__res_0x7f11b452);
                Y3().setText(R.string.__res_0x7f11b443);
                this.e = new C0VNJ(this, X3(), this, "");
            }
        } else {
            objectRef.element = "sms_verify";
            C0VN5 c0vn5LIZ = ((C0VN6) GsonProtectorUtils.fromJson(new Gson(), getIntent().getStringExtra("auth_data"), C0VN6.class)).LIZ();
            if (c0vn5LIZ == null || (strLIZIZ = c0vn5LIZ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            String string2 = getString(R.string.__res_0x7f11b459, strLIZIZ);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Y3().setText(C0QTH.LIZ(StringsKt__StringsKt.indexOf$default((CharSequence) string2, strLIZIZ, 0, false, 6, (Object) null), strLIZIZ.length(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextSecondary), string2));
            this.e = new C0VNK(this, X3(), this, "");
            ImageView imageView2 = this.a;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authSmsHelpBtn");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS56S0100000_19(this, 32));
        }
        Task.callInBackground(new ACallableS406S0100000_19(this, 9)).continueWith(new AContinuationS305S0200000_19(objectRef, this, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TwoStepAuthActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
