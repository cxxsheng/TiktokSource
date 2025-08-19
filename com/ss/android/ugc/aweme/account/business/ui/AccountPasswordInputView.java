package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797690VAu;
import X.C0BJI;
import X.C0HHR;
import X.C0T9N;
import X.C0VEN;
import X.C0VGI;
import X.C0VJS;
import X.C0XNL;
import X.C1EHZ;
import X.C796060V4n;
import X.InterfaceC799830VJa;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxFormEditText;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes13.dex */
public final class AccountPasswordInputView extends ConstraintLayout implements InterfaceC799830VJa<C0VGI, AbstractC797690VAu> {
    public final DuxFormEditText a;
    public final C1EHZ<C0VGI> b;

    @Deprecated(message = "为了兼容历史逻辑，不建议使用，账号页面容器化以后删除掉")
    public static /* synthetic */ void getPasswordEditText$annotations() {
    }

    public final DuxFormEditText getPasswordEditText() {
        return this.a;
    }

    public final C1EHZ<C0VGI> getUiStateDiffer() {
        return this.b;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PasswordIconStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PasswordIconStyle[] $VALUES;
        public static final PasswordIconStyle LEFT;
        public static final PasswordIconStyle RIGHT;

        public static EnumEntries<PasswordIconStyle> getEntries() {
            return $ENTRIES;
        }

        public static PasswordIconStyle[] values() {
            return (PasswordIconStyle[]) $VALUES.clone();
        }

        static {
            PasswordIconStyle passwordIconStyle = new PasswordIconStyle("LEFT", 0);
            LEFT = passwordIconStyle;
            PasswordIconStyle passwordIconStyle2 = new PasswordIconStyle("RIGHT", 1);
            RIGHT = passwordIconStyle2;
            PasswordIconStyle[] passwordIconStyleArr = {passwordIconStyle, passwordIconStyle2};
            $VALUES = passwordIconStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(passwordIconStyleArr);
        }

        public static PasswordIconStyle valueOf(String str) {
            return (PasswordIconStyle) Enum.valueOf(PasswordIconStyle.class, str);
        }

        public PasswordIconStyle(String str, int i) {
        }
    }

    public final boolean E1() {
        DuxFormEditText duxFormEditText;
        DuxFormEditText duxFormEditText2 = this.a;
        if (duxFormEditText2 != null && duxFormEditText2.hasFocus() && (duxFormEditText = this.a) != null && C0VJS.LIZLLL(duxFormEditText)) {
            return true;
        }
        return false;
    }

    public final void H1(boolean z) {
        this.b.LIZLLL(new ALambdaS29S0010000_19(z, 8));
    }

    public final void I1(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.h5j);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountPasswordInputView", "com_ss_android_ugc_aweme_account_business_ui_AccountPasswordInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountPasswordInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPasswordInputView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        int i2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C1EHZ<>(new C0VGI(null, 31));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04017a, R.attr.__res_0x7f04034b, R.attr.__res_0x7f04098c}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        PasswordIconStyle passwordIconStyle = PasswordIconStyle.LEFT;
        int i3 = typedArrayObtainStyledAttributes.getInt(2, passwordIconStyle.ordinal());
        if (i3 != passwordIconStyle.ordinal() && i3 == PasswordIconStyle.RIGHT.ordinal()) {
            i2 = R.layout.__res_0x7f0d0365;
        } else {
            i2 = R.layout.__res_0x7f0d0364;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i2, this, true);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{typedArrayObtainStyledAttributes.getColor(0, 0), typedArrayObtainStyledAttributes.getColor(0, 0)});
        gradientDrawable.setCornerRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
        setBackground(gradientDrawable);
        typedArrayObtainStyledAttributes.recycle();
        DuxFormEditText duxFormEditText = (DuxFormEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4v);
        this.a = duxFormEditText;
        Integer num = C0VEN.LIZIZ.LJIIIIZZ(context).LIZIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            if (Build.VERSION.SDK_INT >= 29 && duxFormEditText != null) {
                duxFormEditText.setTextCursorDrawable(ContextCompat.getDrawable(context, iIntValue));
            }
        }
    }

    public final void D1(Fragment fragment, C0VGI uiState, final Function1<? super AbstractC797690VAu, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        DuxFormEditText duxFormEditText = this.a;
        if (duxFormEditText != null) {
            C796060V4n c796060V4n = new C796060V4n();
            c796060V4n.a = new ALambdaS242S0300000_19((Function1) intentHandler, (Function1<? super AbstractC797690VAu, Unit>) this, (AccountPasswordInputView) duxFormEditText, (DuxFormEditText) 14);
            duxFormEditText.addTextChangedListener(c796060V4n);
            duxFormEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$1$2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.a.getUiStateDiffer().LIZLLL(new ALambdaS29S0010000_19(z, 7));
                }
            });
            duxFormEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0VB2
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    intentHandler.invoke(C0VB1.LIZ);
                    return true;
                }
            });
            this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$1$4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C0VGI) obj).LIZ);
                }
            }).observe(fragment, new C0BJI(new ALambdaS886S0100000_2(duxFormEditText, 165)));
            this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$1$6
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0VGI) obj).LIZIZ;
                }
            }).observe(fragment, new C0BJI(new ALambdaS886S0100000_2(duxFormEditText, 166)));
            if (uiState.LIZLLL.length() > 0) {
                duxFormEditText.setHint(uiState.LIZLLL);
            }
            this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$1$8
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0VGI) obj).LJ;
                }
            }).observe(fragment, new C0BJI(new ALambdaS903S0100000_19(this, 354)));
        }
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kz8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$2$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AccountPasswordInputView$init$2$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AccountPasswordInputView$init$2$1 accountPasswordInputView$init$2$1, View view) {
                accountPasswordInputView$init$2$1.a.getUiStateDiffer().LIZLLL(AFLambdaS377S0000000_19.get$arr$(246));
                view.sendAccessibilityEvent(32768);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + accountPasswordInputView$init$2$1.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountPasswordInputView$init$2$1", "com_ss_android_ugc_aweme_account_business_ui_AccountPasswordInputView$init$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$2$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0VGI) obj).LIZ);
            }
        }).observe(fragment, new C0BJI(new ALambdaS903S0100000_19(duxImageView, 355)));
        C0HHR.LJ(duxImageView, new C0T9N() { // from class: X.1CVr
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.setClassName(Switch.class.getName());
                boolean z = true;
                accessibilityNodeInfoCompat.setClickable(true);
                accessibilityNodeInfoCompat.setCheckable(true);
                C0VGI c0vgi = (C0VGI) this.LIZ.getUiStateDiffer().LIZ();
                if (c0vgi == null || !c0vgi.LIZ) {
                    z = false;
                }
                accessibilityNodeInfoCompat.setChecked(z);
                accessibilityNodeInfoCompat.setContentDescription("展示密码");
                accessibilityNodeInfoCompat.setRoleDescription("按钮");
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kzq);
        this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VGI) obj).LIZIZ;
            }
        }).observe(fragment, new C0BJI(new ALambdaS885S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 52)));
        this.b.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$3$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0VGI) obj).LIZJ);
            }
        }).observe(fragment, new C0BJI(new ALambdaS492S0200000_19(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 65)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView$init$3$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AccountPasswordInputView$init$3$5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AccountPasswordInputView$init$3$5 accountPasswordInputView$init$3$5, View view) {
                String simpleName;
                accountPasswordInputView$init$3$5.a.getUiStateDiffer().LIZLLL(AFLambdaS377S0000000_19.get$arr$(247));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(accountPasswordInputView$init$3$5.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountPasswordInputView$init$3$5", "com_ss_android_ugc_aweme_account_business_ui_AccountPasswordInputView$init$3$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
