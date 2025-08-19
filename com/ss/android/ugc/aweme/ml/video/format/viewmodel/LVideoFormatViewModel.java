package com.ss.android.ugc.aweme.ml.video.format.viewmodel;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class LVideoFormatViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public Map<String, String> a;
    public boolean c;
    public final QLiveData<Boolean> b = new QLiveData<>();
    public final QLiveData<Boolean> d = new QLiveData<>();

    public static final class Companion {
        public static LVideoFormatViewModel LIZ(Fragment fragment) {
            if (fragment == null || fragment.getActivity() == null) {
                return null;
            }
            return (LVideoFormatViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVideoFormatViewModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 583), (Function0<Unit>) 967), null).getValue();
        }
    }
}
