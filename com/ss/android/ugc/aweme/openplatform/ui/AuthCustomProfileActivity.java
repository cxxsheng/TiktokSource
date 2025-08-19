package com.ss.android.ugc.aweme.openplatform.ui;

import X.C0XDY;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS49S0100000_12;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.openplatform.helper.ImageXUploadHelper;
import com.ss.android.ugc.aweme.openplatform.utils.ChooseMediaHelper;
import com.ss.android.ugc.aweme.profile.service.ProfileDependentComponentImpl;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class AuthCustomProfileActivity extends AmeActivity {
    public boolean c;
    public EditText d;
    public CircleImageView e;
    public DmtButton f;
    public boolean g;
    public String i;
    public String j;
    public String k;
    public UploadImageConfig q;
    public Map<Integer, View> a = new LinkedHashMap();
    public final String b = "AUTH_AuthCustomProfileActivity";
    public String h = "default";
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 257));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11477m = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 258));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 259));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 263));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 261));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 262));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 260));

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        if (!this.c) {
            this.c = true;
            EditText editText = this.d;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nickNameET");
                editText = null;
            }
            KeyboardUtils.LIZ(this, editText, new C0XDY() { // from class: X.0LJ1
                @Override // X.C0XDY
                public final void onHide() {
                    EditText editText2 = this.LIZ.d;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nickNameET");
                        editText2 = null;
                    }
                    editText2.setCursorVisible(false);
                }

                @Override // X.C0XDY
                public final void onShow() {
                    EditText editText2 = this.LIZ.d;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nickNameET");
                        editText2 = null;
                    }
                    editText2.setCursorVisible(true);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.c = false;
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.ui.AuthCustomProfileActivity", "com_ss_android_ugc_aweme_openplatform_ui_AuthCustomProfileActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.o.ui.AuthCustomProfileActivity", "com_ss_android_ugc_aweme_openplatform_ui_AuthCustomProfileActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3(boolean z) {
        float f;
        this.g = z;
        DmtButton dmtButton = this.f;
        if (dmtButton != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            dmtButton.setAlpha(f);
        }
    }

    public final void a4(boolean z) {
        EditText editText = this.d;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nickNameET");
            editText = null;
        }
        editText.setFocusable(z);
        editText.setFocusableInTouchMode(z);
        if (z) {
            editText.setInputType(1);
        } else {
            editText.setInputType(0);
        }
    }

    public final void X3(boolean z) {
        if (z) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.uje);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
                return;
            }
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.uje);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(8);
        }
        DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        if (dmtStatusView2 == null) {
            return;
        }
        dmtStatusView2.setStatus(-1);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.uje));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.uje);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.uje), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void Z3(String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("click_type", str);
        eventJsonBuilderNewBuilder.addValuePair("client_key", (String) this.l.getValue());
        eventJsonBuilderNewBuilder.addValuePair("params_for_special", "uc_login");
        eventJsonBuilderNewBuilder.addValuePair("client_name", (String) this.f11477m.getValue());
        eventJsonBuilderNewBuilder.addValuePair("client_type", Integer.valueOf(((Number) this.n.getValue()).intValue()));
        eventJsonBuilderNewBuilder.addValuePair("panel_type", (String) this.o.getValue());
        eventJsonBuilderNewBuilder.addValuePair("enter_method", (String) this.p.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_auth_profile_edit_click", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.ui.AuthCustomProfileActivity", "com.ss.android.ugc.aweme.openplatform.ui.AuthCustomProfileActivity", "mobEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        String name = AuthCustomProfileActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00d8);
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ((DuxTextTitleBar) findViewById(R.id.u1i)).setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0LJ3
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onEndBtnClick(View view) {
            }

            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        DmtButton dmtButton = (DmtButton) findViewById(R.id.u0v);
        dmtButton.setAlpha(0.34f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, new ACListenerS49S0100000_12(this, 42));
        this.f = dmtButton;
        View viewFindViewById = findViewById(R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        CircleImageView circleImageView = (CircleImageView) viewFindViewById;
        this.e = circleImageView;
        EditText editText = null;
        if (circleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarCIV");
            circleImageView = null;
        }
        FrescoHelper.bindDrawableResource(circleImageView, R.drawable.__res_0x7f084ae3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.he5), new ACListenerS49S0100000_12(this, 43));
        View viewFindViewById2 = findViewById(R.id.hgn);
        final EditText editText2 = (EditText) viewFindViewById2;
        editText2.setFocusable(true);
        editText2.setFocusableInTouchMode(true);
        editText2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
        editText2.requestFocus();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editText2, new ACListenerS40S0100000_2(this, 3296));
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0LJ2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                editText2.setCursorVisible(z);
            }
        });
        editText2.addTextChangedListener(new TextWatcher() { // from class: X.0LJ0
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable != null) {
                    this.a.j = editable.toString();
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String string;
                String str = this.a.b;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                C535900KtF.LIZ(str, string);
                if (charSequence != null) {
                    this.a.Y3(!StringsKt__StringsKt.isBlank(charSequence));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.d = editText2;
        getWindow().setSoftInputMode(5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vck), new ACListenerS49S0100000_12(this, 44));
        String stringExtra = getIntent().getStringExtra("avatarUrl");
        if (stringExtra != null) {
            this.i = stringExtra;
            CircleImageView circleImageView2 = this.e;
            if (circleImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarCIV");
                circleImageView2 = null;
            }
            circleImageView2.setImageURI(stringExtra);
        }
        String stringExtra2 = getIntent().getStringExtra("nickName");
        if (stringExtra2 != null) {
            this.j = stringExtra2;
            EditText editText3 = this.d;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nickNameET");
                editText3 = null;
            }
            editText3.setText(stringExtra2);
            EditText editText4 = this.d;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nickNameET");
            } else {
                editText = editText4;
            }
            editText.setSelection(stringExtra2.length());
        }
        String stringExtra3 = getIntent().getStringExtra("avatarUri");
        if (stringExtra3 != null) {
            this.h = stringExtra3;
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        ImageXUploadHelper.LIZ(new ALambdaS896S0100000_12(this, 667), new ALambdaS949S0100000_12(this, 38));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AuthCustomProfileActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) throws IOException {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("AuthCustomProfileActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 20002) {
            ProfileDependentComponentImpl.LJIJ().LIZ().invoke(Boolean.FALSE);
        }
        if (i2 == 0) {
            if (intent != null && intent.getBooleanExtra("extra_restart_gallery", false)) {
                ChooseMediaHelper.LJ(this);
            }
        } else if (i2 == -1) {
            switch (i) {
                case 20001:
                    ChooseMediaHelper.LIZIZ(this, intent, (String) this.r.getValue());
                    break;
                case 20002:
                    ChooseMediaHelper.LIZ(this, (String) this.r.getValue());
                    break;
                case 20003:
                    ChooseMediaHelper.LIZJ(this, intent, new ALambdaS896S0100000_12(this, 668));
                    break;
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
