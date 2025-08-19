package com.ss.android.ugc.aweme.setting.utils;

import X.C0W02;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS39S0301000_19;

/* loaded from: classes13.dex */
public final class RecommendStatusHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, FragmentActivity fragmentActivity, Function1 function1) {
        FragmentActivity fragmentActivity2 = fragmentActivity;
        if (fragmentActivity2 == null) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof FragmentActivity) || (fragmentActivity2 = (FragmentActivity) currentActivity) == null) {
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
        }
        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
        PrivacySettingViewModel privacySettingViewModelLIZ = C0W02.LIZ(fragmentActivity2);
        privacySettingViewModelLIZ.al1(i, "recommend_visibility", new ALambdaS39S0301000_19(privacySettingViewModelLIZ, (PrivacySettingViewModel) i, (int) fragmentActivity2, (FragmentActivity) function1, (Function1<? super Boolean, Unit>) 3));
    }
}
