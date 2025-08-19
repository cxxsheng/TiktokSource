package com.ss.android.ugc.aweme.interaction.digg;

import X.AnonymousClass1145;
import X.InterfaceC1248404nn;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.BottomSheetNestedLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LikeUsersBottomFragment extends DialogFragment implements SceneInterface {
    public static final AnonymousClass1145 Companion = new Object() { // from class: X.1145
    };
    public int mDialogHeight;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy mLikeUsersNestedLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 408));
    public boolean isShadow = true;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/interaction/digg/LikeUsersBottomFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LikeUsersBottomFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final BottomSheetNestedLayout getMLikeUsersNestedLayout() {
        return (BottomSheetNestedLayout) this.mLikeUsersNestedLayout$delegate.getValue();
    }

    private final void initParams() {
        boolean z;
        int i;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("isShadow");
        } else {
            z = true;
        }
        this.isShadow = z;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("dialogHeight");
        } else {
            i = 0;
        }
        this.mDialogHeight = i;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120925);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog;
        Window window2;
        WindowManager.LayoutParams attributes;
        Window window3;
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            window3.setWindowAnimations(R.style.__res_0x7f12091b);
        }
        if (!this.isShadow && (dialog = getDialog()) != null && (window2 = dialog.getWindow()) != null && (attributes = window2.getAttributes()) != null) {
            attributes.dimAmount = 0.0f;
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initParams();
        getMLikeUsersNestedLayout().setShowStateChangedListener(new ALambdaS922S0100000_38(this, 552));
        LikeUsersFragment likeUsersFragment = new LikeUsersFragment();
        likeUsersFragment.setArguments(getArguments());
        likeUsersFragment.d = new InterfaceC1248404nn() { // from class: X.1144
            @Override // X.InterfaceC1248404nn
            public final void onCloseClick() {
                this.LIZ.dismissAllowingStateLoss();
            }
        };
        if (this.mDialogHeight > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.odl).getLayoutParams().height = this.mDialogHeight;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.odl, likeUsersFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0454, viewGroup, false);
    }

    @JvmStatic
    public static final LikeUsersBottomFragment getInstance(String str, int i, String str2, boolean z, int i2, String previousPage, String enterFrom) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LikeUsersBottomFragment likeUsersBottomFragment = new LikeUsersBottomFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("awemeType", i);
        bundle.putString("awemeAid", str);
        bundle.putBoolean("isShadow", z);
        bundle.putString("enterFrom", enterFrom);
        bundle.putString("likeUsers", str2);
        bundle.putInt("dialogHeight", i2);
        bundle.putString("previousPage", previousPage);
        likeUsersBottomFragment.setArguments(bundle);
        return likeUsersBottomFragment;
    }
}
