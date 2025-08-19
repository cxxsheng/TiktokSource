package com.ss.android.ugc.aweme.profile.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC1508305oc;
import X.InterfaceC2351541Gub;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS531S0100000_2;
import Y.AContinuationS683S0100000_38;
import Y.AObjectS142S0100000_2;
import Y.ATListenerS613S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.profile.api.EnterpriseVerifyInfoApi;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity;
import com.ss.android.ugc.aweme.profile.viewmodel.EnterpriseSupplementaryViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.SCENE;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ProfileEditEnterpriseVerifyInfoActivity extends AmeSSActivity {
    public static final /* synthetic */ int e = 0;
    public String b;
    public boolean c;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 368));

    public static int Z3() {
        return SettingsManager.getInstance().getIntValue("enterprise_verify_info_word_number", 25);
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.c) {
            DmtDialog.Builder builder = new DmtDialog.Builder(this);
            builder.setPositiveButton(R.string.__res_0x7f11772f, new ACListenerS531S0100000_2(this, 31));
            builder.setNegativeButton(R.string.__res_0x7f113616, new ACListenerS531S0100000_2(this, 32));
            builder.setMessage(R.string.__res_0x7f117768);
            builder.create().showDefaultDialog();
            return;
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.ProfileEditEnterpriseVerifyInfoActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileEditEnterpriseVerifyInfoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.ProfileEditEnterpriseVerifyInfoActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileEditEnterpriseVerifyInfoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        boolean z;
        int i;
        boolean z2;
        String strValueOf = String.valueOf(((AppCompatEditText) _$_findCachedViewById(R.id.hyn)).getText());
        int length = strValueOf.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length) {
            if (!z3) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) strValueOf.charAt(i), 32) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z3) {
                if (!z2) {
                    z3 = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String string = strValueOf.subSequence(i2, length + 1).toString();
        boolean zIsEmpty = TextUtils.isEmpty(string);
        if (((NicknameSupplementaryView) _$_findCachedViewById(R.id.nm9)).getImageCount() <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!zIsEmpty && !z && !TextUtils.equals(string, this.b) && string.length() <= Z3()) {
            ((DmtTextView) _$_findCachedViewById(R.id._4gq_res_0x7f0ac5b9)).setAlpha(1.0f);
            this.c = true;
        } else {
            ((DmtTextView) _$_findCachedViewById(R.id._4gq_res_0x7f0ac5b9)).setAlpha(0.34f);
            this.c = false;
        }
    }

    public final void a4() {
        boolean z;
        int i;
        boolean z2;
        String strValueOf = String.valueOf(((AppCompatEditText) _$_findCachedViewById(R.id.hyn)).getText());
        int length = strValueOf.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length) {
            if (!z3) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) strValueOf.charAt(i), 32) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z3) {
                if (!z2) {
                    z3 = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        final String string = strValueOf.subSequence(i2, length + 1).toString();
        boolean zIsEmpty = TextUtils.isEmpty(string);
        if (((NicknameSupplementaryView) _$_findCachedViewById(R.id.nm9)).getImageCount() <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (!zIsEmpty && !z) {
            if (TextUtils.equals(string, this.b)) {
                DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f112bf7)).show();
                return;
            }
            if (string.length() > Z3()) {
                String string2 = getString(R.string.__res_0x7f112c0b);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(Z3())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                DmtToast.makeNeutralToast(this, str).show();
                return;
            }
            NicknameSupplementaryView nicknameSupplementaryView = (NicknameSupplementaryView) _$_findCachedViewById(R.id.nm9);
            if (nicknameSupplementaryView != null) {
                nicknameSupplementaryView.LIZJ(new InterfaceC1508305oc() { // from class: X.05oX
                    @Override // X.InterfaceC1508305oc
                    public final void LIZ(List<String> list) {
                        ProfileEditEnterpriseVerifyInfoActivity profileEditEnterpriseVerifyInfoActivity = this.LIZ;
                        String str2 = string;
                        profileEditEnterpriseVerifyInfoActivity.getClass();
                        EnterpriseVerifyInfoApi.LIZIZ(str2, list).continueWith(new AContinuationS683S0100000_38(profileEditEnterpriseVerifyInfoActivity, 11), Task.UI_THREAD_EXECUTOR);
                    }
                }, Boolean.TRUE);
                return;
            }
            return;
        }
        DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f112c09)).show();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String str;
        String name = ProfileEditEnterpriseVerifyInfoActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a16);
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("verify_info");
        } else {
            stringExtra = null;
        }
        this.b = stringExtra;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.lzn), new ATListenerS613S0100000_2(this, 9));
        StatusBarUtils.setTransparent(this);
        _$_findCachedViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_back), new ACListenerS40S0100000_2(this, 3575));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._4gq_res_0x7f0ac5b9), new ACListenerS40S0100000_2(this, 3576));
        ((DmtTextView) _$_findCachedViewById(R.id._4gq_res_0x7f0ac5b9)).setAlpha(0.34f);
        this.c = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.mqw), new ACListenerS40S0100000_2(this, 3574));
        String str2 = this.b;
        if (str2 != null && StringUtilsKt.isNonNullOrEmpty(str2)) {
            str = this.b;
            Intrinsics.checkNotNull(str);
        } else {
            str = "";
        }
        ((EnterpriseSupplementaryViewModel) this.d.getValue()).Yk1(SCENE.VERIFY.getValue()).observe(this, new AObjectS142S0100000_2(this, 97));
        final DmtEditText dmtEditText = (DmtEditText) _$_findCachedViewById(R.id.hyn);
        dmtEditText.setText(str);
        dmtEditText.setSelection(str.length());
        dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.05gY
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void afterTextChanged(android.text.Editable r4) {
                /*
                    r3 = this;
                    r2 = 0
                    if (r4 == 0) goto L2e
                    int r1 = r4.length()
                    r0 = 1
                    if (r1 <= 0) goto L2e
                La:
                    r1 = 2131383762(0x7f0a55d2, float:1.8387907E38)
                    if (r0 == 0) goto L20
                    com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity r0 = r3.a
                    android.view.View r0 = r0._$_findCachedViewById(r1)
                    android.widget.ImageView r0 = (android.widget.ImageView) r0
                    r0.setVisibility(r2)
                L1a:
                    com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity r0 = r3.a
                    r0.Y3()
                    return
                L20:
                    com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity r0 = r3.a
                    android.view.View r1 = r0._$_findCachedViewById(r1)
                    android.widget.ImageView r1 = (android.widget.ImageView) r1
                    r0 = 8
                    r1.setVisibility(r0)
                    goto L1a
                L2e:
                    r0 = 0
                    goto La
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1458305gY.afterTextChanged(android.text.Editable):void");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int length;
                ProfileEditEnterpriseVerifyInfoActivity profileEditEnterpriseVerifyInfoActivity = this.a;
                Editable text = ((AppCompatEditText) profileEditEnterpriseVerifyInfoActivity._$_findCachedViewById(R.id.hyn)).getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                if (length > ProfileEditEnterpriseVerifyInfoActivity.Z3()) {
                    profileEditEnterpriseVerifyInfoActivity._$_findCachedViewById(R.id.hyo).setVisibility(0);
                    profileEditEnterpriseVerifyInfoActivity._$_findCachedViewById(R.id.zpb).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(profileEditEnterpriseVerifyInfoActivity.getResources(), R.color.__res_0x7f0614dc));
                    ((TextView) profileEditEnterpriseVerifyInfoActivity._$_findCachedViewById(R.id.hyp)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(profileEditEnterpriseVerifyInfoActivity.getResources(), R.color.__res_0x7f0614dc));
                } else {
                    profileEditEnterpriseVerifyInfoActivity._$_findCachedViewById(R.id.hyo).setVisibility(8);
                    profileEditEnterpriseVerifyInfoActivity._$_findCachedViewById(R.id.zpb).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(profileEditEnterpriseVerifyInfoActivity.getResources(), R.color.__res_0x7f0600f2));
                    ((TextView) profileEditEnterpriseVerifyInfoActivity._$_findCachedViewById(R.id.hyp)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(profileEditEnterpriseVerifyInfoActivity.getResources(), R.color.__res_0x7f060198));
                }
                TextView textView = (TextView) this.a._$_findCachedViewById(R.id.hyp);
                ProfileEditEnterpriseVerifyInfoActivity profileEditEnterpriseVerifyInfoActivity2 = this.a;
                this.a.getClass();
                textView.setText(profileEditEnterpriseVerifyInfoActivity2.getString(R.string.__res_0x7f1111f4, Integer.valueOf(dmtEditText.length()), Integer.valueOf(ProfileEditEnterpriseVerifyInfoActivity.Z3())));
            }
        });
        dmtEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05oU
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (keyEvent == null || keyEvent.getKeyCode() != 66) {
                    return false;
                }
                return true;
            }
        });
        ((TextView) _$_findCachedViewById(R.id.hyp)).setText(getString(R.string.__res_0x7f1111f4, Integer.valueOf(str.length()), Integer.valueOf(Z3())));
        NicknameSupplementaryView nicknameSupplementaryView = (NicknameSupplementaryView) _$_findCachedViewById(R.id.nm9);
        nicknameSupplementaryView.setSelectImageSourceType(8);
        nicknameSupplementaryView.setMaxImageCount(10);
        nicknameSupplementaryView.setOnImageChangeListener(new InterfaceC2351541Gub() { // from class: X.05oV
            @Override // X.InterfaceC2351541Gub
            public final void LIZ() {
                this.LIZ.Y3();
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProfileEditEnterpriseVerifyInfoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ProfileEditEnterpriseVerifyInfoActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10016) {
            ((NicknameSupplementaryView) _$_findCachedViewById(R.id.nm9)).LIZIZ(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
