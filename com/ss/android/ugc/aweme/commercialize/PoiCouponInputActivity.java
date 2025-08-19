package com.ss.android.ugc.aweme.commercialize;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1321520kNv;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.commercialize.PoiCouponInputActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;

/* loaded from: classes22.dex */
public class PoiCouponInputActivity extends AmeActivity {
    public static final int[] l = {4, 9, 14, 19};
    public TextTitleBar a;
    public EditText b;
    public View c;
    public ImageView d;
    public boolean g;
    public int h;
    public boolean i;
    public final int e = R.drawable.__res_0x7f080c18;
    public final int f = R.drawable.__res_0x7f083431;
    public final C1321520kNv j = new C1321520kNv();
    public ObjectAnimator k = null;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final boolean X3() {
        Editable text = this.b.getText();
        int length = text.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (Character.isDigit(text.charAt(i2))) {
                i++;
            }
        }
        if (i < 12 || i > 16) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.b, 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.poi109", "com_ss_android_ugc_aweme_commercialize_PoiCouponInputActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.poi109", "com_ss_android_ugc_aweme_commercialize_PoiCouponInputActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d013d);
        this.a = (TextTitleBar) findViewById(R.id.title_bar);
        this.b = (EditText) findViewById(R.id.jcf);
        this.c = findViewById(R.id.dur);
        this.d = (ImageView) findViewById(R.id.d5y);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS40S0100000_2(this, 1682));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS65S0100000_28(this, 14));
        this.b.addTextChangedListener(new TextWatcher() { // from class: X.0kNu
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                int i;
                boolean z2;
                int length;
                boolean z3;
                PoiCouponInputActivity poiCouponInputActivity = this.a;
                View view = poiCouponInputActivity.c;
                if (poiCouponInputActivity.b.getText().length() > 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
                ImageView imageView = poiCouponInputActivity.d;
                if (poiCouponInputActivity.k == null && poiCouponInputActivity.X3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                imageView.setEnabled(z2);
                if (!poiCouponInputActivity.g) {
                    C1321520kNv c1321520kNv = poiCouponInputActivity.j;
                    EditText editText = poiCouponInputActivity.b;
                    c1321520kNv.getClass();
                    c1321520kNv.LIZ = editText.getText();
                    c1321520kNv.LIZIZ = null;
                    c1321520kNv.LIZJ = editText.getSelectionStart();
                    c1321520kNv.LIZLLL = editText.getSelectionEnd();
                    CharSequence charSequence = c1321520kNv.LIZ;
                    if (charSequence != null) {
                        length = charSequence.length();
                    } else {
                        length = 0;
                    }
                    c1321520kNv.LJ = length;
                    c1321520kNv.LJFF = 0;
                    c1321520kNv.LJI = 0;
                    if (length >= 19) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c1321520kNv.LJII = z3;
                    C1321520kNv c1321520kNv2 = poiCouponInputActivity.j;
                    while (true) {
                        int i2 = c1321520kNv2.LJFF;
                        if (i2 >= c1321520kNv2.LJ || c1321520kNv2.LJI >= 19) {
                            break;
                        }
                        char cCharAt = c1321520kNv2.LIZ.charAt(i2);
                        int[] iArr = PoiCouponInputActivity.l;
                        int i3 = 0;
                        while (true) {
                            if (iArr[i3] == c1321520kNv2.LJI) {
                                if (cCharAt == ' ') {
                                    StringBuilder sb = c1321520kNv2.LIZIZ;
                                    if (sb != null) {
                                        sb.append(cCharAt);
                                    }
                                    c1321520kNv2.LJFF++;
                                    c1321520kNv2.LJI++;
                                } else {
                                    if (c1321520kNv2.LIZIZ == null) {
                                        StringBuilder sb2 = new StringBuilder();
                                        c1321520kNv2.LIZIZ = sb2;
                                        sb2.append(c1321520kNv2.LIZ.subSequence(0, c1321520kNv2.LJFF));
                                    }
                                    c1321520kNv2.LIZIZ.append(' ');
                                    int i4 = c1321520kNv2.LIZJ;
                                    int i5 = c1321520kNv2.LJI;
                                    if (i4 >= i5) {
                                        c1321520kNv2.LIZJ = i4 + 1;
                                    }
                                    int i6 = c1321520kNv2.LIZLLL;
                                    if (i6 >= i5) {
                                        c1321520kNv2.LIZLLL = i6 + 1;
                                    }
                                    c1321520kNv2.LJI = i5 + 1;
                                }
                            } else {
                                i3++;
                                if (i3 >= 4) {
                                    if (Character.isDigit(cCharAt)) {
                                        StringBuilder sb3 = c1321520kNv2.LIZIZ;
                                        if (sb3 != null) {
                                            sb3.append(cCharAt);
                                        }
                                        c1321520kNv2.LJFF++;
                                        c1321520kNv2.LJI++;
                                    } else {
                                        if (c1321520kNv2.LIZIZ == null) {
                                            StringBuilder sb4 = new StringBuilder();
                                            c1321520kNv2.LIZIZ = sb4;
                                            sb4.append(c1321520kNv2.LIZ.subSequence(0, c1321520kNv2.LJFF));
                                        }
                                        c1321520kNv2.LJFF++;
                                        int i7 = c1321520kNv2.LIZJ;
                                        int i8 = c1321520kNv2.LJI;
                                        if (i7 >= i8) {
                                            c1321520kNv2.LIZJ = i7 - 1;
                                        }
                                        int i9 = c1321520kNv2.LIZLLL;
                                        if (i9 >= i8) {
                                            c1321520kNv2.LIZLLL = i9 - 1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C1321520kNv c1321520kNv3 = poiCouponInputActivity.j;
                    StringBuilder sb5 = c1321520kNv3.LIZIZ;
                    if (sb5 != null) {
                        int iMin = Math.min(c1321520kNv3.LIZJ, 19);
                        int iMin2 = Math.min(c1321520kNv3.LIZLLL, 19);
                        poiCouponInputActivity.g = true;
                        try {
                            poiCouponInputActivity.b.setText(sb5);
                            poiCouponInputActivity.b.setSelection(iMin, iMin2);
                        } finally {
                        }
                    } else if (c1321520kNv3.LJII) {
                        CharSequence charSequenceSubSequence = c1321520kNv3.LIZ.subSequence(0, 19);
                        int iMin3 = Math.min(c1321520kNv3.LIZJ, 19);
                        int iMin4 = Math.min(c1321520kNv3.LIZLLL, 19);
                        poiCouponInputActivity.g = true;
                        try {
                            poiCouponInputActivity.b.setText(charSequenceSubSequence);
                            poiCouponInputActivity.b.setSelection(iMin3, iMin4);
                            poiCouponInputActivity.g = false;
                        } finally {
                        }
                    }
                    c1321520kNv3.LIZ = null;
                    c1321520kNv3.LIZIZ = null;
                }
            }
        });
        this.h = getIntent().getIntExtra("from_page", 0);
        if (getIntent().getIntExtra("is_groupon_coupon", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        this.d.setEnabled(false);
        this.a.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0kNx
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        if (this.h == 1 || this.i) {
            this.a.setTitle(R.string.__res_0x7f114e95);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
