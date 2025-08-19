package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.AbstractC1866010yY8;
import X.C1434705ck;
import X.C1437005d7;
import X.C1750380vXd;
import X.C1830460xcn;
import X.C1835730xlI;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1CW4;
import X.InterfaceC1512505pI;
import X.InterfaceC1834930xk0;
import X.InterfaceC1835720xlH;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.IBackPressOwner;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.IAction;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.utils.SelfFansGroupTitleBarAnimateHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SelfFansGroupListFragment extends AbstractC1866010yY8 implements InterfaceC1512505pI, InterfaceC1834930xk0, IAction {
    public DmtStatusView f;
    public SelfFansGroupViewModel g;
    public C1437005d7 h;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public ItemTouchHelper f10712m;
    public Map<Integer, View> e = new LinkedHashMap();
    public boolean j = true;
    public String l = "";

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "self_fans_group_list";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/fansgroup/SelfFansGroupListFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelfFansGroupListFragment";
    }

    @Override // X.InterfaceC1834930xk0
    public final boolean onBackPressed() {
        goBack();
        return true;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final SelfFansGroupViewModel IV() {
        SelfFansGroupViewModel selfFansGroupViewModel = this.g;
        if (selfFansGroupViewModel != null) {
            return selfFansGroupViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.k = false;
        MV("on_pause");
    }

    public final void KV() {
        _$_findCachedViewById(R.id.fd2).setVisibility(8);
        if (_$_findCachedViewById(R.id.a_t_res_0x7f0a0cd5).getVisibility() == 0) {
            _$_findCachedViewById(R.id.a_t_res_0x7f0a0cd5).setVisibility(8);
        }
        NV(false);
        ((TextView) _$_findCachedViewById(R.id.fd2)).setText(requireContext().getString(R.string.__res_0x7f113dc4));
    }

    public final void goBack() {
        if (Intrinsics.areEqual(IV().j.getValue(), Boolean.TRUE)) {
            if (IV().ll1()) {
                MV("back");
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            activity.finish();
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        Boolean value = IV().k.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            SelfFansGroupViewModel selfFansGroupViewModelIV = IV();
            selfFansGroupViewModelIV.getClass();
            IMLog.i("SelfFansGroupViewModel", "fetch more");
            Long l = selfFansGroupViewModelIV.z;
            long jLongValue = -1;
            if ((l == null || l.longValue() != -1) && Intrinsics.areEqual(selfFansGroupViewModelIV.l.getValue(), Boolean.FALSE)) {
                selfFansGroupViewModelIV.l.setValue(bool);
                selfFansGroupViewModelIV.c = System.currentTimeMillis();
                WeakHandler weakHandler = (WeakHandler) selfFansGroupViewModelIV.e.getValue();
                Long l2 = selfFansGroupViewModelIV.z;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                }
                C1750380vXd.LIZ(weakHandler, jLongValue, 3, selfFansGroupViewModelIV.I, selfFansGroupViewModelIV.A);
                return;
            }
            return;
        }
        C1437005d7 c1437005d7 = this.h;
        if (c1437005d7 == null) {
            return;
        }
        c1437005d7.LLLLL();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        String second;
        LinearLayoutManager linearLayoutManager2;
        super.onResume();
        if (!this.k && IV().Yk1() != null) {
            Pair<Integer, String> pairYk1 = IV().Yk1();
            Intrinsics.checkNotNull(pairYk1);
            int iIntValue = pairYk1.getFirst().intValue();
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) _$_findCachedViewById(R.id.q_1)).getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else {
                linearLayoutManager = null;
            }
            int iFindLastVisibleItemPosition = -1;
            if (linearLayoutManager != null) {
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = -1;
            }
            RecyclerView.LayoutManager layoutManager2 = ((RecyclerView) _$_findCachedViewById(R.id.q_1)).getLayoutManager();
            if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            }
            if (iFindFirstVisibleItemPosition <= iIntValue && iIntValue <= iFindLastVisibleItemPosition) {
                this.k = true;
                Pair<Integer, String> pairYk12 = IV().Yk1();
                if (pairYk12 == null || (second = pairYk12.getSecond()) == null) {
                    second = "";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("banner_id", second);
                C1866710yZG.LJFF("fan_group_banner_show", c1849320y7D.builder());
            }
        }
    }

    public final void JV(Function0 function0) {
        Context context = getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title(R.string.__res_0x7f11493f);
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f1148b8, new ALambdaS973S0100000_36(this, 24));
            duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f11455d, new ALambdaS940S0100000_3(function0, (Function0<Unit>) 31));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.LIZ());
        }
    }

    public final void NV(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.a_t_res_0x7f0a0cd5);
        ViewGroup.LayoutParams layoutParams = null;
        if (view_$_findCachedViewById != null) {
            layoutParams = view_$_findCachedViewById.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Context context = getContext();
            if (z) {
                f = 16.0f;
            } else {
                f = 28.0f;
            }
            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context, f);
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.a_t_res_0x7f0a0cd5);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, marginLayoutParams);
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        IBackPressOwner iBackPressOwner;
        super.onCreate(bundle);
        if (getActivity() instanceof IBackPressOwner) {
            KeyEventDispatcher.Component activity = getActivity();
            if ((activity instanceof IBackPressOwner) && (iBackPressOwner = (IBackPressOwner) activity) != null) {
                iBackPressOwner.addBackPressObserver(this);
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            SelfFansGroupViewModel selfFansGroupViewModel = (SelfFansGroupViewModel) ViewModelProviders.of(activity2).get(SelfFansGroupViewModel.class);
            Intrinsics.checkNotNullParameter(selfFansGroupViewModel, "<set-?>");
            this.g = selfFansGroupViewModel;
        }
        EventBusWrapper.register(this);
    }

    public final void MV(String str) {
        String string;
        MutableLiveData<Boolean> mutableLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerSaveShowState: ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        this.l = str;
        SelfFansGroupViewModel selfFansGroupViewModelIV = IV();
        if (selfFansGroupViewModelIV != null && (mutableLiveData = selfFansGroupViewModelIV.j) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            return;
        }
        if (IV().ll1()) {
            if (TextUtils.equals(str, "on_pause")) {
                return;
            }
            if (TextUtils.equals(str, "back")) {
                JV(new ALambdaS859S0100000_28(this, 355));
                return;
            }
        }
        List<Long> listSl1 = IV().sl1();
        Map mapMapOf = null;
        if (listSl1 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listSl1).iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                if (l != null && (string = l.toString()) != null) {
                    arrayList.add(string);
                }
            }
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show_group_list", arrayList));
        }
        EventBusWrapper.post(new C1830460xcn(RefreshFrom.MY_GROUP_LIST_SHOW_CHANGE.getValue(), "", mapMapOf));
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0xlG] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IV().i.observe(this, new AObjectS165S0100000_28(this, 82));
        C1437005d7 c1437005d7 = new C1437005d7((RecyclerView) _$_findCachedViewById(R.id.q_1), this);
        SelfFansGroupViewModel selfFansGroupViewModelIV = IV();
        selfFansGroupViewModelIV.getClass();
        selfFansGroupViewModelIV.x = c1437005d7;
        c1437005d7.x = this;
        c1437005d7.o = this;
        c1437005d7.setShowFooter(true);
        this.h = c1437005d7;
        final C1437005d7 c1437005d72 = this.h;
        Intrinsics.checkNotNull(c1437005d72);
        ItemTouchHelper.Callback callback = new ItemTouchHelper.Callback(c1437005d72, this) { // from class: X.0xlF
            public final InterfaceC1726530uvA LIZJ;
            public final SelfFansGroupListFragment LIZLLL;

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            {
                Intrinsics.checkNotNullParameter(c1437005d72, "adapter");
                Intrinsics.checkNotNullParameter(this, "fragment");
                this.LIZJ = c1437005d72;
                this.LIZLLL = this;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                int[] iArrDl1 = this.LIZLLL.IV().dl1();
                if (viewHolder.getAdapterPosition() >= iArrDl1[0] && viewHolder.getAdapterPosition() <= iArrDl1[1]) {
                    return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
                }
                return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                int i;
                List<SelfFansGroup> value;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                int[] iArrDl1 = this.LIZLLL.IV().dl1();
                int i2 = iArrDl1[0];
                if (adapterPosition < i2 || adapterPosition > (i = iArrDl1[1]) || adapterPosition2 < i2 || adapterPosition2 > i) {
                    return false;
                }
                SelfFansGroupViewModel selfFansGroupViewModelIV2 = this.LIZLLL.IV();
                MutableLiveData<List<SelfFansGroup>> mutableLiveData = selfFansGroupViewModelIV2.n;
                if (mutableLiveData != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                Collections.swap(value, adapterPosition, adapterPosition2);
                selfFansGroupViewModelIV2.xl1();
                selfFansGroupViewModelIV2.j.setValue(Boolean.valueOf(selfFansGroupViewModelIV2.Zk1()));
                selfFansGroupViewModelIV2.D = true;
                this.LIZJ.LJJIJIIJI(adapterPosition, adapterPosition2);
                return true;
            }
        };
        final RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.q_1);
        recyclerView.setAccessibilityDelegateCompat(new C1CW4(recyclerView) { // from class: X.0xlN
            @Override // X.C1CW4, androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCollectionInfo(null);
            }
        });
        recyclerView.addOnItemTouchListener(new C1835730xlI(recyclerView.getContext(), (RecyclerView) _$_findCachedViewById(R.id.q_1), new InterfaceC1835720xlH() { // from class: X.0xlG
            @Override // X.InterfaceC1835720xlH
            public final void LIZ(MotionEvent e) {
                C1435605ct c1435605ct;
                ItemTouchHelper itemTouchHelper;
                Intrinsics.checkNotNullParameter(e, "e");
                View viewFindChildViewUnder = ((RecyclerView) this.LIZ._$_findCachedViewById(R.id.q_1)).findChildViewUnder(e.getX(), e.getY());
                if (viewFindChildViewUnder != null) {
                    RecyclerView.ViewHolder viewHolderFindContainingViewHolder = ((RecyclerView) this.LIZ._$_findCachedViewById(R.id.q_1)).findContainingViewHolder(viewFindChildViewUnder);
                    if ((viewHolderFindContainingViewHolder instanceof C1435605ct) && (c1435605ct = (C1435605ct) viewHolderFindContainingViewHolder) != null && c1435605ct.m2() && (itemTouchHelper = this.LIZ.f10712m) != null) {
                        itemTouchHelper.startDrag(c1435605ct);
                    }
                }
            }
        }));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.h);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(callback);
        itemTouchHelper.attachToRecyclerView((RecyclerView) _$_findCachedViewById(R.id.q_1));
        this.f10712m = itemTouchHelper;
        IV().n.observe(this, new AObjectS173S0100000_36(this, 30));
        IV().o.observe(this, new AObjectS165S0100000_28(this, 83));
        IV().p.observe(this, new AObjectS173S0100000_36(this, 31));
        IV().k.observe(this, new AObjectS173S0100000_36(this, 32));
        IV().l.observe(this, new AObjectS173S0100000_36(this, 33));
        IV().h.observe(this, new AObjectS173S0100000_36(this, 29));
        IV().q.observe(getViewLifecycleOwner(), new C1434705ck(new ALambdaS920S0100000_36(this, 249)));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            dmtStatusView = (DmtStatusView) activity.findViewById(R.id.uje);
        } else {
            dmtStatusView = null;
        }
        this.f = dmtStatusView;
        KV();
        new SelfFansGroupTitleBarAnimateHelper().LLJJIJIL(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fd2), new ACListenerS40S0100000_2(this, 2759));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j9n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2760));
        if (bundle == null) {
            IV().tl1();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1846, viewGroup, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0357  */
    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.IAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IJ(int r92, int r93, java.lang.String r94, java.lang.Object r95) {
        /*
            Method dump skipped, instructions count: 1487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupListFragment.IJ(int, int, java.lang.String, java.lang.Object):void");
    }
}
