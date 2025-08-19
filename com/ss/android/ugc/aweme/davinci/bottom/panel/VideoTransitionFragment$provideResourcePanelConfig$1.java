package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.C0SV0;
import X.C723060SHt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListAdapter;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class VideoTransitionFragment$provideResourcePanelConfig$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public VideoTransitionFragment$provideResourcePanelConfig$1(Object obj) {
        super(0, obj, VideoTransitionFragment.class, "onNullBtnClick", "onNullBtnClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ArrayList<C0SV0> arrayList;
        DouyinMultiTabPanelFragment douyinMultiTabPanelFragment = (DouyinMultiTabPanelFragment) this.receiver;
        douyinMultiTabPanelFragment.XV(!douyinMultiTabPanelFragment.y);
        Fragment fragment = (Fragment) CollectionsKt___CollectionsKt.getOrNull(douyinMultiTabPanelFragment.s, douyinMultiTabPanelFragment.z);
        if (fragment != null && (fragment instanceof TransitionTabItemFragment)) {
            TransitionTabItemFragment transitionTabItemFragment = (TransitionTabItemFragment) fragment;
            ResourceListView resourceListView = transitionTabItemFragment.j;
            ResourceListView resourceListView2 = null;
            if (resourceListView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listView");
                resourceListView = null;
            }
            ResourceListAdapter resourceListAdapter = resourceListView.getResourceListAdapter();
            if (resourceListAdapter != null && (arrayList = resourceListAdapter.e) != null) {
                Iterator<C0SV0> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ = false;
                }
                ResourceListView resourceListView3 = transitionTabItemFragment.j;
                if (resourceListView3 != null) {
                    resourceListView2 = resourceListView3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("listView");
                }
                ResourceListAdapter resourceListAdapter2 = resourceListView2.getResourceListAdapter();
                if (resourceListAdapter2 != null) {
                    resourceListAdapter2.notifyDataSetChanged();
                }
            }
            C723060SHt c723060SHt = TransitionViewModel.Companion;
            FragmentActivity fragmentActivityRequireActivity = douyinMultiTabPanelFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            c723060SHt.getClass();
            TransitionViewModel transitionViewModelLIZ = C723060SHt.LIZ(fragmentActivityRequireActivity);
            transitionViewModelLIZ.getSeekBarVisibilityChangeEvent().setValue(Boolean.FALSE);
            transitionViewModelLIZ.setTransition("", -1, "", 0L, true, "", "");
        }
    }
}
