package com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect;

import X.C1454305fu;
import X.C1454705fy;
import X.C2282891EHc;
import X.InterfaceC1448105eu;
import X.RunnableC1446105ea;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPasswordV3Fragment;
import com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class TeenNewUserPasswordV3Fragment extends AmeBaseFragment {
    public C1454705fy c;
    public TeenRoundRectEditText d;
    public DuxButton e;
    public WeakReference<View> g;
    public String f = "";
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 205));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/teenintropage/guide/ageselect/TeenNewUserPasswordV3Fragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenNewUserPasswordV3Fragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        View editText;
        TeenRoundRectEditText teenRoundRectEditText = this.d;
        if (teenRoundRectEditText != null) {
            editText = teenRoundRectEditText.getEditText();
        } else {
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
        super.onDestroy();
    }

    public static void uV(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_parent_password_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPasswordV3Fragment", "com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPasswordV3Fragment", "mobConfirmClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View editText;
        CharSequence text;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        boolean z = true;
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
        view.setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        C1454705fy c1454705fyLIZ = C1454305fu.LIZ(getActivity());
        if (c1454705fyLIZ == null) {
            return;
        }
        this.c = c1454705fyLIZ;
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y2c);
        if (appCompatTextView != null) {
            Bundle arguments = getArguments();
            if (arguments == null || !arguments.getBoolean("from_reset", false)) {
                z = false;
            }
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            boolean zLJIIIIZZ = ComplianceManager.LJIIIIZZ();
            boolean zLJIIL = ComplianceManager.LJIIL();
            if (zLJIIL && zLJIIIIZZ) {
                text = "/1";
            } else if (!z && !zLJIIIIZZ && !zLJIIL) {
                text = appCompatTextView.getText();
            } else {
                text = "/2";
            }
            appCompatTextView.setText(text);
        }
        TeenRoundRectEditText teenRoundRectEditText = (TeenRoundRectEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yna);
        this.d = teenRoundRectEditText;
        if (teenRoundRectEditText != null) {
            teenRoundRectEditText.D1(this, new C2282891EHc(0), AFLambdaS354S0000000_2.get$arr$(115));
            teenRoundRectEditText.setOnTextWatcher(new InterfaceC1448105eu() { // from class: X.05g0
                @Override // X.InterfaceC1448105eu
                public final void LIZ(String str) {
                    View editText2;
                    if (str != null && str.length() == 4) {
                        TeenRoundRectEditText teenRoundRectEditText2 = this.LIZ.d;
                        if (teenRoundRectEditText2 != null) {
                            editText2 = teenRoundRectEditText2.getEditText();
                        } else {
                            editText2 = null;
                        }
                        KeyboardUtils.dismissKeyboard(editText2);
                        DuxButton duxButton = this.LIZ.e;
                        if (duxButton != null) {
                            duxButton.setEnabled(true);
                        }
                    } else {
                        DuxButton duxButton2 = this.LIZ.e;
                        if (duxButton2 != null) {
                            duxButton2.setEnabled(false);
                        }
                    }
                    TeenNewUserPasswordV3Fragment teenNewUserPasswordV3Fragment = this.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    teenNewUserPasswordV3Fragment.f = str;
                }
            });
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(teenRoundRectEditText, R.id.s4p);
            if (textView != null) {
                textView.setText((CharSequence) null);
            }
        }
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        this.e = duxButton;
        if (duxButton != null) {
            duxButton.setEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 1744));
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f081677);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(this, 1745));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_parent_password_page_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPasswordV3Fragment", "com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPasswordV3Fragment", "mobPageShow", "()V", "0");
        TeenRoundRectEditText teenRoundRectEditText2 = this.d;
        if (teenRoundRectEditText2 != null && (editText = teenRoundRectEditText2.getEditText()) != null) {
            editText.requestFocus();
            TimonTransmit.android_view_View_postDelayed(editText, new RunnableC1446105ea(editText), 200L);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a33, viewGroup, false);
    }
}
