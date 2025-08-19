package com.ss.android.ugc.aweme.account.business.ui;

import X.C0IED;
import X.C0VA9;
import X.C0VB6;
import X.C0VEN;
import X.C0VV5;
import X.C0XNL;
import X.C1453605fn;
import X.C1453705fo;
import X.C799130VGi;
import X.C799140VGj;
import X.C799180VGn;
import X.InterfaceC799170VGm;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.collect.ImmutableList;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.countrycode.ChooseCountryDialog;
import com.ss.android.ugc.aweme.account.experiment.AccountOverseaOtherLoginUIOptExp;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class AccountPhoneNumberInputView extends ConstraintLayout implements TextWatcher, C0VV5, InputFilter {
    public static final /* synthetic */ int k = 0;
    public Map<Integer, View> a;
    public PhoneNumberUtil.PhoneNumber b;
    public C0VB6 c;
    public View d;
    public View.OnClickListener e;
    public View.OnClickListener f;
    public InterfaceC799170VGm g;
    public TextWatcher h;
    public boolean i;
    public final Lazy j;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void clear() {
        getChooseCountryDialog().dismiss();
    }

    public final void E1() {
        ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).setText("");
    }

    public final ChooseCountryDialog getChooseCountryDialog() {
        return (ChooseCountryDialog) this.j.getValue();
    }

    public final DmtEditText getEditText() {
        return (DmtEditText) D1(R.id.s_j_res_0x7f0a7f0c);
    }

    public final void H1() {
        TextView textView = (TextView) D1(R.id.e_m_res_0x7f0a262b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(this.b.getCountryCode());
        textView.setText(StringBuilderCache.release(sb));
        if (D1(R.id.s_k_res_0x7f0a7f0d).getVisibility() == 0) {
            C0VA9.LIZIZ((TextView) D1(R.id.e_m_res_0x7f0a262b));
        }
        L1();
    }

    private final int getDefaultCountryCode() {
        String strLIZIZ;
        CountryCode countryCode;
        if (C799130VGi.LIZIZ() && AccountOverseaOtherLoginUIOptExp.LIZ()) {
            C799140VGj c799140VGj = C799130VGi.LIZ;
            if (c799140VGj == null || (strLIZIZ = c799140VGj.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            if (strLIZIZ.length() > 0) {
                CountryCode countryCode2 = CountryCode.LJ;
                ImmutableList immutableListLIZ = C799180VGn.LIZ();
                ArrayList arrayList = new ArrayList();
                Iterator it = immutableListLIZ.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (StringsKt__StringsJVMKt.equals(((CountryCode) next).LIZJ, strLIZIZ, true)) {
                        arrayList.add(next);
                    }
                }
                if (!arrayList.isEmpty() && (countryCode = (CountryCode) arrayList.get(0)) != null) {
                    return countryCode.LIZIZ();
                }
                return 86;
            }
            return 86;
        }
        return 86;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L1() {
        C1453605fn c1453605fn;
        if (this.h != null) {
            ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).removeTextChangedListener(this.h);
        }
        if (this.b.getCountryCode() == 86) {
            C1453705fo c1453705fo = new C1453705fo();
            boolean z = this.i;
            c1453705fo.b = z;
            c1453605fn = c1453705fo;
            if (z) {
                c1453705fo.c = 13;
                c1453605fn = c1453705fo;
            }
        } else {
            c1453605fn = new C1453605fn();
        }
        this.h = c1453605fn;
        ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).removeTextChangedListener(this);
        ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).addTextChangedListener(this.h);
        ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).addTextChangedListener(this);
    }

    public final List<String> getTopCountries() {
        List<String> listEmptyList;
        ArrayList arrayList = null;
        if (C799130VGi.LIZIZ() && AccountOverseaOtherLoginUIOptExp.LIZ()) {
            C799140VGj c799140VGj = C799130VGi.LIZ;
            if (c799140VGj == null || (listEmptyList = c799140VGj.LJFF()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                Iterator<T> it = listEmptyList.iterator();
                while (it.hasNext()) {
                    String upperCase = ((String) it.next()).toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    arrayList.add(upperCase);
                }
            }
        }
        return arrayList;
    }

    public final void setOnPhoneNumberChangedListener(InterfaceC799170VGm interfaceC799170VGm) {
        this.g = interfaceC799170VGm;
    }

    public final void setPhoneNumberWatcher(C0VB6 c0vb6) {
        this.c = c0vb6;
    }

    public final void setClearClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    public final void setCountryCodeClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.acc30", "com_ss_android_ugc_aweme_account_business_ui_AccountPhoneNumberInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setPhoneNumber(PhoneNumberUtil.PhoneNumber phoneNumber) {
        String strValueOf;
        int length;
        TextView textView = (TextView) D1(R.id.s_j_res_0x7f0a7f0c);
        if (this.i) {
            strValueOf = PhoneNumberUtil.LJFF(phoneNumber);
        } else {
            strValueOf = String.valueOf(phoneNumber.getNationalNumber());
        }
        textView.setText(PhoneNumberUtil.LIZ(new StringBuilder(strValueOf)));
        EditText editText = (EditText) D1(R.id.s_j_res_0x7f0a7f0c);
        Editable text = ((AppCompatEditText) D1(R.id.s_j_res_0x7f0a7f0c)).getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        editText.setSelection(length);
    }

    @Override // X.C0VV5
    public final void LJJLIIIJILLIZJL(CountryCode countryCode) {
        boolean z;
        C0VB6 c0vb6;
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        if (this.b.getCountryCode() != countryCode.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.b.setCountryCode(countryCode.LIZIZ());
        PhoneNumberUtil.PhoneNumber phoneNumber = this.b;
        phoneNumber.setCountryIso(phoneNumber.getCountryIso());
        ((TextView) D1(R.id.e_m_res_0x7f0a262b)).setText(countryCode.LIZLLL);
        TextView textView = (TextView) D1(R.id.e_m_res_0x7f0a262b);
        if (textView != null) {
            C0VA9.LIZIZ(textView);
        }
        L1();
        if (z && (c0vb6 = this.c) != null) {
            c0vb6.LIZ(this.b, 1);
        }
    }

    public final void setFixCountryCode(CountryCode countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        ((TextView) D1(R.id.e_m_res_0x7f0a262b)).setText(countryCode.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.e_m_res_0x7f0a262b), null);
        D1(R.id.e_m_res_0x7f0a262b).setContentDescription(((DmtTextView) D1(R.id.e_m_res_0x7f0a262b)).getText());
        ViewCompat.setAccessibilityDelegate(D1(R.id.e_m_res_0x7f0a262b), new AccessibilityDelegateCompat() { // from class: X.05AS
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                host.setClickable(false);
                if (Build.VERSION.SDK_INT >= 28) {
                    host.setScreenReaderFocusable(true);
                }
            }
        });
        ((ImageView) D1(R.id.s_k_res_0x7f0a7f0d)).setVisibility(8);
        int iLIZ = (int) C0IED.LIZ(getContext(), 12.0f);
        ((TextView) D1(R.id.e_m_res_0x7f0a262b)).setPadding(iLIZ, 0, iLIZ, 0);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i;
        String string;
        String strReplace$default;
        String string2;
        String str = "";
        try {
            if (this.i) {
                PhoneNumberUtil.PhoneNumber phoneNumber = this.b;
                phoneNumber.setRawInput(PhoneNumberUtil.LIZ(new StringBuilder(String.valueOf(phoneNumber.getNationalNumber()))));
                this.i = false;
            } else {
                PhoneNumberUtil.PhoneNumber phoneNumber2 = this.b;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                phoneNumber2.setRawInput(string);
                if (editable == null || (string2 = editable.toString()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(string2, " ", "", false, 4, (Object) null)) == null) {
                    strReplace$default = "";
                }
                if (strReplace$default.length() > 0) {
                    this.b.setNationalNumber(Long.parseLong(strReplace$default));
                } else {
                    this.b.setNationalNumber(0L);
                }
                str = strReplace$default;
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.acc30", "aftecha1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            this.b.setNationalNumber(0L);
        }
        View viewD1 = D1(R.id.s_d_res_0x7f0a7f06);
        if (str.length() > 0 && D1(R.id.s_j_res_0x7f0a7f0c).hasFocus()) {
            i = 0;
        } else {
            i = 8;
        }
        viewD1.setVisibility(i);
        C0VB6 c0vb6 = this.c;
        if (c0vb6 != null) {
            c0vb6.LIZ(this.b, 0);
        }
    }

    public final void I1(PhoneNumberUtil.PhoneNumber phoneNumber, boolean z) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.i = z;
        if (phoneNumber.getCountryCode() != this.b.getCountryCode() || phoneNumber.getNationalNumber() != this.b.getNationalNumber()) {
            this.b = phoneNumber;
            H1();
            if (phoneNumber.getNationalNumber() > 0) {
                setPhoneNumber(phoneNumber);
            } else {
                ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).setText("");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, kotlin.Unit] */
    public AccountPhoneNumberInputView(Context context, AttributeSet attributeSet) {
        Integer num;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = new LinkedHashMap();
        PhoneNumberUtil.PhoneNumber phoneNumber = new PhoneNumberUtil.PhoneNumber();
        phoneNumber.setCountryCode(getDefaultCountryCode());
        this.b = phoneNumber;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 366));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03d1, this);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_l_res_0x7f0a7f0e);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040180, R.attr.__res_0x7f0402a7, R.attr.__res_0x7f04099b, R.attr.__res_0x7f040da8});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            ViewExtensionFunctionsKt.setBold((TextView) D1(R.id.e_m_res_0x7f0a262b), true, false);
            ViewExtensionFunctionsKt.setBold((TextView) D1(R.id.s_j_res_0x7f0a7f0c), true, false);
            ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).getHint();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.s_d_res_0x7f0a7f06), new ACListenerS40S0100000_2(this, 1342));
        H1();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.e_m_res_0x7f0a262b), new ACListenerS40S0100000_2(this, 1343));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.s_k_res_0x7f0a7f0d), new ACListenerS40S0100000_2(this, 1344));
        D1(R.id.s_j_res_0x7f0a7f0c).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04sQ
            /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
            @Override // android.view.View.OnFocusChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFocusChange(android.view.View r4, boolean r5) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView r1 = r3.a
                    r0 = 2131394310(0x7f0a7f06, float:1.84093E38)
                    android.view.View r2 = r1.D1(r0)
                    if (r5 == 0) goto L27
                    com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView r1 = r3.a
                    r0 = 2131394316(0x7f0a7f0c, float:1.8409313E38)
                    android.view.View r0 = r1.D1(r0)
                    androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                    android.text.Editable r0 = r0.getText()
                    r1 = 0
                    if (r0 == 0) goto L27
                    int r0 = r0.length()
                    if (r0 <= 0) goto L27
                L23:
                    r2.setVisibility(r1)
                    return
                L27:
                    r1 = 8
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnFocusChangeListenerC1277104sQ.onFocusChange(android.view.View, boolean):void");
            }
        });
        ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).setFilters(new InputFilter[]{this});
        View viewD1 = D1(R.id.s_j_res_0x7f0a7f0c);
        if (viewD1 != null) {
            viewD1.setOnKeyListener(new View.OnKeyListener() { // from class: X.0VGh
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    AppCompatEditText appCompatEditText;
                    Editable text;
                    InterfaceC799170VGm interfaceC799170VGm;
                    if (i == 67 && keyEvent != null && keyEvent.getAction() == 0 && (appCompatEditText = (AppCompatEditText) this.a.D1(R.id.s_j_res_0x7f0a7f0c)) != null && (text = appCompatEditText.getText()) != null && text.length() != 0 && (interfaceC799170VGm = this.a.g) != null) {
                        interfaceC799170VGm.onDelete();
                    }
                    return false;
                }
            });
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize > 0) {
            float f = dimensionPixelSize;
            ((AppCompatTextView) D1(R.id.e_m_res_0x7f0a262b)).setTextSize(0, f);
            ((TextView) D1(R.id.s_j_res_0x7f0a7f0c)).setTextSize(0, f);
        }
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        if (numValueOf.intValue() > 0) {
            int iIntValue = numValueOf.intValue();
            View view = this.d;
            if (view != null) {
                view.setBackground(null);
            }
            View view2 = this.d;
            if (view2 != null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#07161823")), typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#07161823"))});
                gradientDrawable.setCornerRadius(iIntValue);
                view2.setBackground(gradientDrawable);
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
            CallResult callResult = callScope.getCallResult();
            if (Build.VERSION.SDK_INT >= 29 && (num = C0VEN.LIZIZ.LJIIIIZZ(context).LIZIZ) != null) {
                ((EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).setTextCursorDrawable(ContextCompat.getDrawable(context, num.intValue()));
            }
            callResult.value = Unit.INSTANCE;
            callScope.setHasMatched(true);
        }
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int length;
        if (spanned == null || charSequence == null) {
            return null;
        }
        if (this.b.getCountryCode() == 86) {
            length = 13;
            if (charSequence.length() > 13) {
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(charSequence.toString(), " ", "", false, 4, (Object) null);
                if (strReplace$default == null) {
                    strReplace$default = "";
                }
                if (strReplace$default.length() <= 11) {
                    length = charSequence.length();
                }
            }
        } else {
            length = 26;
            if (charSequence.length() >= 26) {
                String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(charSequence.toString(), " ", "", false, 4, (Object) null);
                if (strReplace$default2 == null) {
                    strReplace$default2 = "";
                }
                if (strReplace$default2.length() <= 20) {
                    length = charSequence.length();
                }
            }
        }
        int length2 = length - (spanned.length() - (i4 - i3));
        if (length2 <= 0) {
            return "";
        }
        if (length2 >= i2 - i) {
            return null;
        }
        int i5 = length2 + i;
        if (Character.isHighSurrogate(charSequence.charAt(i5 - 1)) && i5 - 1 == i) {
            return "";
        }
        return charSequence.subSequence(i, i5);
    }
}
