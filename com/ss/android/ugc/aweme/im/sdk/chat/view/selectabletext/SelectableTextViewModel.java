package com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext;

import X.C1754270vdu;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SelectableTextViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public boolean c;

    @JvmStatic
    public static final SelectableTextViewModel getFromView(View view) {
        return Companion.getFromView(view);
    }

    public final MutableLiveData<Boolean> getHideSelectionLiveData() {
        return this.a;
    }

    public final void hideSelection() {
        this.c = false;
        this.a.setValue(Boolean.TRUE);
    }

    public SelectableTextViewModel() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SelectableTextViewModel_<init>_handler");
    }

    public static final class Companion {
        @JvmStatic
        public final SelectableTextViewModel getFromView(View view) {
            FragmentActivity fragmentActivity;
            Intrinsics.checkNotNullParameter(view, "view");
            Activity activity = ViewUtils.getActivity(view);
            if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
                return null;
            }
            return get(fragmentActivity);
        }

        @JvmStatic
        public final SelectableTextViewModel get(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (ImEnterChatFragmentExp.LIZIZ()) {
                return (SelectableTextViewModel) C1754270vdu.LIZIZ().LJJJLZIJ(activity, SelectableTextViewModel.class);
            }
            return (SelectableTextViewModel) ViewModelProviders.of(activity).get(SelectableTextViewModel.class);
        }
    }
}
