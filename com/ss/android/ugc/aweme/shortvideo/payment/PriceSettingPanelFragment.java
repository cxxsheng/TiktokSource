package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C05SK;
import X.C1275504sA;
import X.C1389190m94;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PriceSettingPanelFragment extends PaymentSettingKeyboardFragment {
    public String contentType = "customize";
    public C1275504sA suggestionAdapter;
    public RecyclerView suggestionPriceView;

    @Override // com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingKeyboardFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/payment/PriceSettingPanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingKeyboardFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PriceSettingPanelFragment";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingKeyboardFragment
    public void bindSubmitButton(View view) {
        boolean z;
        Editable text;
        Intrinsics.checkNotNullParameter(view, "view");
        setSubmitButton((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s75));
        DuxTextView submitButton = getSubmitButton();
        if (submitButton != null) {
            EditText editText = getEditText();
            if (editText != null && (text = editText.getText()) != null && text.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            submitButton.setEnabled(!z);
        }
        DuxTextView submitButton2 = getSubmitButton();
        if (submitButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(submitButton2, new ACListenerS16S0200000_2(submitButton2, this, 1058));
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingKeyboardFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        C1389190m94 viewModel;
        MutableLiveData<List<Long>> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s74);
        Context context = getContext();
        if (context != null && (activity = getActivity()) != null && (viewModel = getViewModel()) != null && (mutableLiveData = viewModel.i) != null) {
            mutableLiveData.observe(activity, new C05SK(new ALambdaS225S0300000_2(this, context, frameLayout, 14)));
        }
    }
}
