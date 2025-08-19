package com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.select;

import X.C05G2;
import X.C05G3;
import X.C05G4;
import X.C1365305Fw;
import X.C1365405Fx;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.android.ui.ec.widget.titlebar.ECTitleBar;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveFlashMultiSelectDialogFragment extends ECBaseDialogFragment<C05G2> {
    public static final C05G4 Companion = new Object() { // from class: X.05G4
    };
    public C1365405Fx adapter;
    public Function1<? super List<String>, Unit> callback;
    public C05G3 multiSelectRepository;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String title = "";

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getAnimationType() {
        return 3;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0dcd;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/broadcast/ui/flash/select/LiveFlashMultiSelectDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveFlashMultiSelectDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment
    public ViewGroup.MarginLayoutParams newContentLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (ECDisplayUtils.LIZ(getContext()) * getContentHeightRatio()));
        layoutParams.gravity = 80;
        return layoutParams;
    }

    private final void configTitleBar() {
        ECTitleBar eCTitleBar = (ECTitleBar) _$_findCachedViewById(R.id.title_bar);
        if (eCTitleBar != null) {
            eCTitleBar.setTitleText(this.title);
        }
        ECTitleBar eCTitleBar2 = (ECTitleBar) _$_findCachedViewById(R.id.title_bar);
        if (eCTitleBar2 != null) {
            eCTitleBar2.setLeftIconClickListener(new ACListenerS40S0100000_2(this, 810));
        }
    }

    private final void initObservers() {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        C05G2 viewModel = getViewModel();
        if (viewModel != null && (mutableLiveData3 = viewModel.n) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new AObjectS142S0100000_2(this, 51));
        }
        C05G2 viewModel2 = getViewModel();
        if (viewModel2 != null && (mutableLiveData2 = viewModel2.o) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new AObjectS142S0100000_2(this, 52));
        }
        C05G2 viewModel3 = getViewModel();
        if (viewModel3 != null && (mutableLiveData = viewModel3.l) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS142S0100000_2(this, 53));
        }
    }

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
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

    @Override // com.bytedance.android.livesdk.livecommerce.base.ECBaseDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        String string;
        List<String> listLIZIZ;
        List<String> listEmptyList;
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("title_bar_title")) == null) {
            string = "";
        }
        this.title = string;
        this.adapter = new C1365405Fx(new ALambdaS886S0100000_2(this, 144));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.spn);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        configTitleBar();
        C05G2 viewModel = getViewModel();
        if (viewModel != null) {
            C05G3 c05g3 = this.multiSelectRepository;
            viewModel.j = c05g3;
            if (c05g3 != null && (listLIZIZ = c05g3.LIZIZ()) != null) {
                C05G3 c05g32 = viewModel.j;
                if (c05g32 == null || (listEmptyList = c05g32.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                MutableLiveData<List<C1365305Fw>> mutableLiveData = viewModel.f1180m;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                for (String str : listLIZIZ) {
                    boolean zContains = listEmptyList.contains(str);
                    C1365305Fw c1365305Fw = new C1365305Fw(str, zContains);
                    if (zContains) {
                        arrayList.add(c1365305Fw);
                    }
                    arrayList2.add(c1365305Fw);
                }
                mutableLiveData.setValue(arrayList2);
                viewModel.k.setValue(arrayList);
            }
        }
        initObservers();
    }
}
