package com.ss.android.ugc.aweme.davinci;

import X.C721250SAu;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.ugc.android.editor.core.vm.BaseViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AdvancedEditorViewModel extends BaseViewModel {
    public static final C721250SAu Companion = new C721250SAu();
    public final MutableLiveData<Boolean> showStateLiveData;

    @JvmStatic
    public static final AdvancedEditorViewModel get(FragmentActivity fragmentActivity) {
        Companion.getClass();
        return C721250SAu.LIZ(fragmentActivity);
    }

    @Override // com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isShowState() {
        Boolean value = this.showStateLiveData.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedEditorViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.showStateLiveData = new MutableLiveData<>();
    }

    public final void setShownState(boolean z) {
        this.showStateLiveData.setValue(Boolean.valueOf(z));
    }
}
