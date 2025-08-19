package com.bytedance.android.shopping.store.tabkit.container;

import X.AbstractC603220NeX;
import X.C599950NYg;
import X.C603250Nea;
import X.C603260Neb;
import X.C603700NfJ;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class TabKitBottomSheetFragment extends ABSTabkitBottomSheetFragment {
    public static final C599950NYg Companion = new C599950NYg();
    public ViewGroup container;
    public final C603700NfJ fragmentLifeCallBack = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0NfJ
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDestroyed(fm, f);
            if (Intrinsics.areEqual(this.a.getTabKitFragment(), f)) {
                this.a.dismissAllowingStateLoss();
            }
        }
    };
    public AbstractC603220NeX tabKitFragment;

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public int getDialogLayoutId() {
        return R.layout.__res_0x7f0d0ed7;
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0ed8;
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/container/TabKitBottomSheetFragment";
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TabKitBottomSheetFragment";
    }

    public final AbstractC603220NeX getTabKitFragment() {
        return this.tabKitFragment;
    }

    public final void setTabKitFragment(AbstractC603220NeX abstractC603220NeX) {
        this.tabKitFragment = abstractC603220NeX;
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public void onClickBlank(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC603220NeX abstractC603220NeX = this.tabKitFragment;
        if (abstractC603220NeX != null) {
            abstractC603220NeX.e.LLJJJ(4L);
        }
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public void onExpandStateChanged(boolean z) {
        C603250Nea c603250Nea;
        MutableLiveData<Integer> mutableLiveData;
        super.onExpandStateChanged(z);
        AbstractC603220NeX abstractC603220NeX = this.tabKitFragment;
        if (abstractC603220NeX != null && (c603250Nea = abstractC603220NeX.c) != null && (mutableLiveData = c603250Nea.a) != null) {
            mutableLiveData.setValue(Integer.valueOf(!z ? 1 : 0));
        }
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iIntValue;
        TabKitRouterParams tabKitRouterParams;
        Integer initScreenStatus;
        Bundle bundle2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null && (bundle2 = arguments.getBundle("biz_arguments")) != null) {
            obj = bundle2.get("tabkit_router_params");
        }
        if ((obj instanceof TabKitRouterParams) && (tabKitRouterParams = (TabKitRouterParams) obj) != null && (initScreenStatus = tabKitRouterParams.getInitScreenStatus()) != null) {
            iIntValue = initScreenStatus.intValue();
        } else {
            iIntValue = 1;
        }
        setScreenStatus(iIntValue);
    }

    @Override // com.bytedance.android.shopping.store.tabkit.container.ABSTabkitBottomSheetFragment
    public void onOffset(float f) throws JSONException {
        Integer numValueOf;
        MutableLiveData<Pair<Float, Float>> mutableLiveData;
        C603260Neb c603260Neb;
        C603250Nea c603250Nea;
        MutableLiveData<Float> mutableLiveData2;
        super.onOffset(f);
        AbstractC603220NeX abstractC603220NeX = this.tabKitFragment;
        if (abstractC603220NeX != null && (c603250Nea = abstractC603220NeX.c) != null && (mutableLiveData2 = c603250Nea.f) != null) {
            mutableLiveData2.setValue(Float.valueOf(f));
        }
        ViewGroup viewGroup = this.container;
        if (viewGroup != null && (numValueOf = Integer.valueOf(viewGroup.getHeight())) != null && numValueOf.intValue() > getPeekHeight()) {
            int iIntValue = numValueOf.intValue() - getPeekHeight();
            AbstractC603220NeX abstractC603220NeX2 = this.tabKitFragment;
            if (abstractC603220NeX2 != null) {
                float f2 = iIntValue;
                float f3 = f * f2;
                C603250Nea c603250Nea2 = abstractC603220NeX2.c;
                if (c603250Nea2 != null && (c603260Neb = c603250Nea2.q) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("offset", Float.valueOf(f3));
                    jSONObject.put("max_offset", Float.valueOf(f2));
                    c603260Neb.LIZ("ecTabKit.splitModalDidScroll", jSONObject);
                }
                C603250Nea c603250Nea3 = abstractC603220NeX2.c;
                if (c603250Nea3 != null && (mutableLiveData = c603250Nea3.g) != null) {
                    mutableLiveData.setValue(new Pair<>(Float.valueOf(f3), Float.valueOf(f2)));
                }
            }
        }
    }

    private final void initContentFragment(Bundle bundle) {
        ViewGroup viewGroup;
        AbstractC603220NeX abstractC603220NeX;
        Serializable serializable;
        Bundle bundle2;
        Dialog dialog = getDialog();
        Window window = null;
        if (dialog != null) {
            viewGroup = (ViewGroup) dialog.findViewById(R.id.g_7_res_0x7f0a3320);
        } else {
            viewGroup = null;
        }
        this.container = viewGroup;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("tabkit_fragment");
        if (fragmentFindFragmentByTag instanceof AbstractC603220NeX) {
            abstractC603220NeX = (AbstractC603220NeX) fragmentFindFragmentByTag;
        } else {
            abstractC603220NeX = null;
        }
        this.tabKitFragment = abstractC603220NeX;
        if (abstractC603220NeX == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                serializable = arguments.getSerializable("tabkit_fragment_clazz");
            } else {
                serializable = null;
            }
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.lang.Class<com.bytedance.android.shopping.store.tabkit.TabKitFragment>");
            AbstractC603220NeX abstractC603220NeX2 = (AbstractC603220NeX) ((Class) serializable).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            this.tabKitFragment = abstractC603220NeX2;
            if (abstractC603220NeX2 != null) {
                Bundle bundle3 = new Bundle();
                Bundle arguments2 = getArguments();
                if (arguments2 != null) {
                    bundle2 = arguments2.getBundle("biz_arguments");
                } else {
                    bundle2 = null;
                }
                bundle3.putAll(bundle2);
                abstractC603220NeX2.setArguments(bundle3);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            AbstractC603220NeX abstractC603220NeX3 = this.tabKitFragment;
            if (abstractC603220NeX3 != null) {
                fragmentTransactionBeginTransaction.add(R.id.g_7_res_0x7f0a3320, abstractC603220NeX3, "tabkit_fragment");
                fragmentTransactionBeginTransaction.commit();
            }
        }
        AbstractC603220NeX abstractC603220NeX4 = this.tabKitFragment;
        if (abstractC603220NeX4 != null) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                window = dialog2.getWindow();
            }
            abstractC603220NeX4.d = window;
        }
        getChildFragmentManager().registerFragmentLifecycleCallbacks(this.fragmentLifeCallBack, false);
        setOnBackClickListener(new ALambdaS845S0100000_14(this, 536));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initContentFragment(bundle);
    }
}
