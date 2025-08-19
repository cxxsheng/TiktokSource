package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation;

import X.AbstractC1859050yMu;
import X.C0BM3;
import X.C1297304vg;
import X.C1321404zZ;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1835510xkw;
import X.C1835520xkx;
import X.C1835940xld;
import X.C1835990xli;
import X.C1836190xm2;
import X.C1842280xvr;
import X.C1846880y3H;
import X.C530250Kk8;
import X.InterfaceC1834930xk0;
import X.InterfaceC1840010xsC;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import Y.ADListenerS718S0100000_36;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.sdk.chat.IBackPressOwner;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.JoinGroupGiftBottomDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfPublicGroupSelectData;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.BatchInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.GroupInfoStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.BatchSendComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansGroupBatchSendDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansGroupPreviewCardView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting.BatchOperationType;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting.SelfFansBatchOperationDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.FansGroupBannerRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.RecyclerPagerIndicator;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class SelfFansBatchFragment extends AmeBaseFragment implements InterfaceC1834930xk0 {
    public static final /* synthetic */ int l = 0;
    public AbsChoosableBottomSheetDialog d;
    public C1835510xkw e;
    public BatchSendComponent f;
    public String k;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 497));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 498));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 496));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/fansgroup/batchoperation/SelfFansBatchFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelfFansBatchFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // X.InterfaceC1834930xk0
    public final boolean onBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog;
        IBackPressOwner iBackPressOwner;
        if (getActivity() instanceof IBackPressOwner) {
            KeyEventDispatcher.Component activity = getActivity();
            if ((activity instanceof IBackPressOwner) && (iBackPressOwner = (IBackPressOwner) activity) != null) {
                iBackPressOwner.removeBackPressObserver(this);
            }
        }
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog2 = this.d;
        if (absChoosableBottomSheetDialog2 != null && absChoosableBottomSheetDialog2.isShowing() && (absChoosableBottomSheetDialog = this.d) != null) {
            absChoosableBottomSheetDialog.dismiss();
        }
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        IBackPressOwner iBackPressOwner;
        super.onCreate(bundle);
        if (getActivity() instanceof IBackPressOwner) {
            KeyEventDispatcher.Component activity = getActivity();
            if ((activity instanceof IBackPressOwner) && (iBackPressOwner = (IBackPressOwner) activity) != null) {
                iBackPressOwner.addBackPressObserver(this);
            }
        }
        EventBusWrapper.register(this);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe
    public final void onEvent(ChatRoomEvent event) {
        BaseAdapter<Object> baseAdapter;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getEvent(), "event_closed") && (baseAdapter = ((SelfFansGroupPreviewCardView) _$_findCachedViewById(R.id.xqp)).b) != null) {
            baseAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        List<GroupInfoStruct> listEmptyList;
        super.onViewStateRestored(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewStateRestored: ");
        sb.append(bundle);
        IMLog.i(StringBuilderCache.release(sb));
        if (bundle == null) {
            return;
        }
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog = this.d;
        if (absChoosableBottomSheetDialog != null && absChoosableBottomSheetDialog.isShowing()) {
            return;
        }
        String string = bundle.getString("saved_input_content");
        Object serializable = bundle.getSerializable("saved_selected_list");
        if (!(serializable instanceof List) || serializable == null) {
            serializable = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = bundle.getInt("saved_is_all_or_none_selected", -1);
        int i2 = bundle.getInt("saved_showing_dialog", 0);
        int i3 = bundle.getInt("saved_batch_operate_type", 0);
        if (i2 == 0) {
            return;
        }
        Serializable serializable2 = bundle.getSerializable("saved_total_list");
        if (!(serializable2 instanceof List) || (listEmptyList = (List) serializable2) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Triple<? extends List<? extends IMConversation>, Integer, String> triple = new Triple<>(serializable, Integer.valueOf(i), string);
        if (i2 == 1 && i3 != 0) {
            uV(listEmptyList, BatchOperationType.Announcement, triple);
        } else {
            vV(listEmptyList, triple);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        List<GroupInfoStruct> listEmptyList;
        int i;
        List<IMConversation> selectedGroup;
        int isAllOrNoneSelected;
        C1835520xkx c1835520xkx;
        MutableLiveData<BatchInfoResponse> mutableLiveData;
        BatchInfoResponse value;
        Intrinsics.checkNotNullParameter(outState, "outState");
        IMLog.i("onSaveInstanceState");
        super.onSaveInstanceState(outState);
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog = this.d;
        if (absChoosableBottomSheetDialog == null) {
            return;
        }
        Intrinsics.checkNotNull(absChoosableBottomSheetDialog);
        outState.putString("saved_input_content", absChoosableBottomSheetDialog.getInputContent());
        C1835510xkw c1835510xkw = this.e;
        if (c1835510xkw == null || (c1835520xkx = (C1835520xkx) c1835510xkw.LJIJ()) == null || (mutableLiveData = c1835520xkx.LIZ) == null || (value = mutableLiveData.getValue()) == null || (listEmptyList = value.LJJLJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        outState.putSerializable("saved_total_list", new LinkedList(listEmptyList));
        if (this.d instanceof SelfFansBatchOperationDialog) {
            i = 1;
        } else {
            i = 2;
        }
        outState.putInt("saved_showing_dialog", i);
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog2 = this.d;
        if (absChoosableBottomSheetDialog2 != null) {
            selectedGroup = absChoosableBottomSheetDialog2.getSelectedGroup();
        } else {
            selectedGroup = null;
        }
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog3 = this.d;
        if (absChoosableBottomSheetDialog3 != null) {
            isAllOrNoneSelected = absChoosableBottomSheetDialog3.getIsAllOrNoneSelected();
        } else {
            isAllOrNoneSelected = -1;
        }
        if (selectedGroup != null) {
            outState.putSerializable("saved_selected_list", new LinkedList(selectedGroup));
        }
        outState.putInt("saved_is_all_or_none_selected", isAllOrNoneSelected);
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog4 = this.d;
        if (absChoosableBottomSheetDialog4 instanceof SelfFansBatchOperationDialog) {
            Intrinsics.checkNotNull(absChoosableBottomSheetDialog4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting.SelfFansBatchOperationDialog");
            outState.putInt("saved_batch_operate_type", ((SelfFansBatchOperationDialog) absChoosableBottomSheetDialog4).getBatchOperateType().getValue());
        }
    }

    public final void vV(List<GroupInfoStruct> fansGroupList, Triple<? extends List<? extends IMConversation>, Integer, String> triple) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1835990xli c1835990xli = SelfFansGroupBatchSendDialog.Companion;
            if (fansGroupList == null) {
                fansGroupList = CollectionsKt__CollectionsKt.emptyList();
            }
            SelfFansBatchFragment$showBatchSendDialog$1$1 selfFansBatchFragment$showBatchSendDialog$1$1 = new SelfFansBatchFragment$showBatchSendDialog$1$1(this);
            c1835990xli.getClass();
            Intrinsics.checkNotNullParameter(fansGroupList, "fansGroupList");
            SelfFansGroupBatchSendDialog selfFansGroupBatchSendDialog = new SelfFansGroupBatchSendDialog(activity, fansGroupList);
            selfFansGroupBatchSendDialog.setStateForRecover(triple);
            selfFansGroupBatchSendDialog.setGotoSelectActivityListener(selfFansBatchFragment$showBatchSendDialog$1$1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(selfFansGroupBatchSendDialog);
            this.d = selfFansGroupBatchSendDialog;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(selfFansGroupBatchSendDialog, new ADListenerS718S0100000_36(this, 8));
        }
    }

    public final void wV(List list, List list2) {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(29, null);
            builderLIZ.LIZ.v = new LinkedHashSet<>(CollectionsKt___CollectionsKt.toSet(list));
            LinkedHashSet<IMContact> linkedHashSet = new LinkedHashSet<>(CollectionsKt___CollectionsKt.toSet(list2));
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.x = linkedHashSet;
            enterRelationParams.D = 236;
            RelationSelectActivity.Y3(enterRelationParams);
            Intent intent = new Intent(activity, (Class<?>) RelationSelectActivity.class);
            if (enterRelationParams.d == 24) {
                enterRelationParams.f10894Y = 1;
            }
            Callback<RelationPanelData> callback = enterRelationParams.U;
            if (callback != null) {
                RelationSelectActivity.h = callback;
            }
            Callback<C1842280xvr> callback2 = enterRelationParams.V;
            if (callback2 != null) {
                RelationSelectActivity.i = callback2;
            }
            InterfaceC1840010xsC interfaceC1840010xsC = enterRelationParams.H1;
            if (interfaceC1840010xsC != null) {
                RelationSelectActivity.j = interfaceC1840010xsC;
            }
            IImShareCallback iImShareCallback = enterRelationParams.c;
            if (iImShareCallback != null) {
                RelationSelectActivity.k = iImShareCallback;
            }
            RelationSelectActivity.l = enterRelationParams.W;
            intent.putExtra("key_enter_relation_select_params", enterRelationParams);
            int i = enterRelationParams.D;
            if (i != 0) {
                startActivityForResult(intent, i);
                return;
            }
            if (enterRelationParams.d == 38 && enterRelationParams.H0.getBoolean("flower")) {
                intent.addFlags(268435456);
            }
            startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        BatchSendComponent batchSendComponent;
        FansGroupOperationBannerConf fansGroupOperationBannerConf;
        FragmentManager supportFragmentManager;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<List<AbstractC1859050yMu>> mutableLiveData2;
        C1835520xkx c1835520xkx;
        MutableLiveData<BatchInfoResponse> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        List<FansGroupOperationBannerInfo> listLIZ = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        this.k = string;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1835510xkw c1835510xkw = (C1835510xkw) C530250Kk8.LIZIZ(activity, C1835510xkw.class).getValue();
        this.e = c1835510xkw;
        if (c1835510xkw != null) {
            batchSendComponent = (BatchSendComponent) c1835510xkw.LJIILJJIL(BatchSendComponent.class);
        } else {
            batchSendComponent = null;
        }
        this.f = batchSendComponent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rootComponent is :");
        sb.append(this.e);
        sb.append(", batchComponent is : ");
        sb.append(this.f);
        IMLog.i(StringBuilderCache.release(sb));
        SelfFansGroupPreviewCardView selfFansGroupPreviewCardView = (SelfFansGroupPreviewCardView) _$_findCachedViewById(R.id.xqp);
        selfFansGroupPreviewCardView.getClass();
        int size = 0;
        ((RecyclerView) selfFansGroupPreviewCardView.LIZ(R.id.xqq)).addItemDecoration(new C0BM3(0, (int) UIUtils.dip2Px(selfFansGroupPreviewCardView.getContext(), 16.0f)));
        ((RecyclerView) selfFansGroupPreviewCardView.LIZ(R.id.xqq)).setLayoutManager(new LinearLayoutManager(selfFansGroupPreviewCardView.getContext()));
        if (selfFansGroupPreviewCardView.b == null) {
            C1836190xm2 c1836190xm2LJIILIIL = C1754270vdu.LJI().LJIILIIL(this, "card");
            c1836190xm2LJIILIIL.getClass();
            selfFansGroupPreviewCardView.b = c1836190xm2LJIILIIL;
            c1836190xm2LJIILIIL.LLLLZLLIL((RecyclerView) selfFansGroupPreviewCardView.LIZ(R.id.xqq));
            c1836190xm2LJIILIIL.LLLLL();
            ((RecyclerView) selfFansGroupPreviewCardView.LIZ(R.id.xqq)).setAdapter(selfFansGroupPreviewCardView.b);
        }
        selfFansGroupPreviewCardView.setGotoTotalFansGroupSessionList(new SelfFansBatchFragment$onViewCreated$1$1(this));
        selfFansGroupPreviewCardView.setBatchSendClick(new SelfFansBatchFragment$onViewCreated$1$2(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.a0h), new ACListenerS73S0100000_36(this, 41));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.j9i), new ACListenerS73S0100000_36(this, 42));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nu3), new ACListenerS40S0100000_2(this, 2745));
        final LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.x_8_res_0x7f0a9ea4);
        C1835510xkw c1835510xkw2 = this.e;
        if (c1835510xkw2 != null && (c1835520xkx = (C1835520xkx) c1835510xkw2.LJIJ()) != null && (mutableLiveData3 = c1835520xkx.LIZ) != null) {
            mutableLiveData3.observe(this, new C1321404zZ(new Function1<BatchInfoResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.SelfFansBatchFragment$onViewCreated$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:102:0x02fd A[PHI: r6
                  0x02fd: PHI (r6v1 int) = (r6v0 int), (r6v8 int) binds: [B:100:0x02f9, B:62:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:105:0x0302 A[PHI: r6 r7
                  0x0302: PHI (r6v2 int) = (r6v1 int), (r6v7 int) binds: [B:103:0x02fe, B:65:0x01dd] A[DONT_GENERATE, DONT_INLINE]
                  0x0302: PHI (r7v1 int) = (r7v0 int), (r7v5 int) binds: [B:103:0x02fe, B:65:0x01dd] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:108:0x0307 A[PHI: r2 r6 r7
                  0x0307: PHI (r2v2 int) = (r2v1 int), (r2v11 int) binds: [B:106:0x0303, B:68:0x01e7] A[DONT_GENERATE, DONT_INLINE]
                  0x0307: PHI (r6v3 int) = (r6v2 int), (r6v6 int) binds: [B:106:0x0303, B:68:0x01e7] A[DONT_GENERATE, DONT_INLINE]
                  0x0307: PHI (r7v2 int) = (r7v1 int), (r7v4 int) binds: [B:106:0x0303, B:68:0x01e7] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:66:0x01df  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x01e9  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x01f3  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x0203  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x0239  */
                /* JADX WARN: Removed duplicated region for block: B:83:0x024c  */
                /* JADX WARN: Removed duplicated region for block: B:91:0x0282  */
                /* JADX WARN: Removed duplicated region for block: B:94:0x02c6  */
                /* JADX WARN: Removed duplicated region for block: B:95:0x02d7  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x02d9  */
                /* JADX WARN: Removed duplicated region for block: B:97:0x02ef  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x02f2  */
                /* JADX WARN: Type inference failed for: r2v13, types: [X.03wd, android.view.View] */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.BatchInfoResponse r28) {
                    /*
                        Method dump skipped, instructions count: 778
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.SelfFansBatchFragment$onViewCreated$5$1.invoke(java.lang.Object):java.lang.Object");
                }
            }));
        }
        BatchSendComponent batchSendComponent2 = this.f;
        if (batchSendComponent2 != null && (mutableLiveData2 = batchSendComponent2.i) != null) {
            mutableLiveData2.observe(this, new C1321404zZ(new ALambdaS886S0100000_2(this, 259)));
        }
        BatchSendComponent batchSendComponent3 = this.f;
        if (batchSendComponent3 != null && (mutableLiveData = batchSendComponent3.j) != null) {
            mutableLiveData.observe(this, new C1321404zZ(new ALambdaS886S0100000_2(this, 260)));
        }
        if (TextUtils.equals(this.k, "JoinGroupGiftBarViewStub")) {
            C1297304vg c1297304vg = JoinGroupGiftBottomDialog.Companion;
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                supportFragmentManager = activity2.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
            c1297304vg.getClass();
            C1297304vg.LIZ(supportFragmentManager, "chat_notice");
        }
        IBusinessData iBusinessDataLJLIIL = C1754270vdu.LIZIZ().LJLIIL(null, "fans_group_operation_config");
        if (iBusinessDataLJLIIL instanceof FansGroupOperationBannerConf) {
            fansGroupOperationBannerConf = (FansGroupOperationBannerConf) iBusinessDataLJLIIL;
            if (fansGroupOperationBannerConf != null) {
                listLIZ = fansGroupOperationBannerConf.LIZ();
            }
        } else {
            fansGroupOperationBannerConf = null;
        }
        if (C1748690vUu.LIZIZ(listLIZ)) {
            ((View) this.j.getValue()).setVisibility(0);
            FansGroupBannerRecyclerView fansGroupBannerRecyclerView = (FansGroupBannerRecyclerView) this.g.getValue();
            Intrinsics.checkNotNull(fansGroupOperationBannerConf);
            fansGroupBannerRecyclerView.LJIJJLI(fansGroupOperationBannerConf, "fans_group_helper");
            ((FansGroupBannerRecyclerView) this.g.getValue()).setAutoPlay(true);
            RecyclerPagerIndicator recyclerPagerIndicator = (RecyclerPagerIndicator) this.h.getValue();
            List<FansGroupOperationBannerInfo> listLIZ2 = fansGroupOperationBannerConf.LIZ();
            if (listLIZ2 != null) {
                size = listLIZ2.size();
            }
            recyclerPagerIndicator.LIZ(size, (FansGroupBannerRecyclerView) this.g.getValue());
            return;
        }
        ((View) this.j.getValue()).setVisibility(8);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846880y3H.LIZ)), R.layout.__res_0x7f0d1844, viewGroup, false);
    }

    public final void uV(List<GroupInfoStruct> fansGroupList, BatchOperationType type, Triple<? extends List<? extends IMConversation>, Integer, String> triple) {
        if (getActivity() != null) {
            C1835940xld c1835940xld = SelfFansBatchOperationDialog.Companion;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            SelfFansBatchFragment$openBatchOperationDialog$1$1 selfFansBatchFragment$openBatchOperationDialog$1$1 = new SelfFansBatchFragment$openBatchOperationDialog$1$1(this);
            c1835940xld.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(fansGroupList, "fansGroupList");
            Intrinsics.checkNotNullParameter(type, "type");
            SelfFansBatchOperationDialog selfFansBatchOperationDialog = new SelfFansBatchOperationDialog(activity, fansGroupList, type);
            selfFansBatchOperationDialog.setStateForRecover(triple);
            selfFansBatchOperationDialog.setGotoSelectActivityListener(selfFansBatchFragment$openBatchOperationDialog$1$1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(selfFansBatchOperationDialog);
            this.d = selfFansBatchOperationDialog;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(selfFansBatchOperationDialog, new ADListenerS718S0100000_36(this, 7));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        Boolean boolValueOf;
        List<SelfPublicGroupSelectData> listEmptyList;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult: showingDialog:");
        sb.append(this.d);
        sb.append(", isShowing?: ");
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog = this.d;
        Serializable serializableExtra = null;
        if (absChoosableBottomSheetDialog != null) {
            boolValueOf = Boolean.valueOf(absChoosableBottomSheetDialog.isShowing());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        super.onActivityResult(i, i2, intent);
        AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog2 = this.d;
        if (absChoosableBottomSheetDialog2 != null && absChoosableBottomSheetDialog2.isShowing()) {
            int intExtra = -1;
            if (i2 == -1) {
                if (intent != null) {
                    serializableExtra = intent.getSerializableExtra("key_selected_contact_uid");
                }
                if (!(serializableExtra instanceof List) || (listEmptyList = (List) serializableExtra) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (intent != null) {
                    intExtra = intent.getIntExtra("key_selected_all_or_none", -1);
                }
                AbsChoosableBottomSheetDialog absChoosableBottomSheetDialog3 = this.d;
                if (absChoosableBottomSheetDialog3 != null) {
                    absChoosableBottomSheetDialog3.updateSelectedGroup(listEmptyList, intExtra);
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
