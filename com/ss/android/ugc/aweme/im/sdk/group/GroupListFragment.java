package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.C0M19;
import X.C1842280xvr;
import X.C1845760y1T;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.GroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GroupListFragment extends BaseSelectFragment<GroupListViewModel> implements InterfaceC1512505pI {
    public boolean B;
    public Callback<C1842280xvr> C;
    public SharePackage u;
    public BaseContent v;
    public LinkedHashSet<IMContact> w;
    public LinkedHashSet<IMContact> x;
    public Callback<RelationPanelData> z;
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public int f10699t = -1;
    public int y = 10;
    public String A = "";

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_list";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean JV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.B = false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean KV() {
        if (this.p == 3 && this.f10699t == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f114925);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        UV().loadMore();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        getMAdapter().resetLoadMoreState();
        getMAdapter().clearData();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean MV() {
        int i = this.p;
        if (i != 2 && i != 49) {
            if (i == 3 && this.f10699t == 2) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f1140ff);
        builder.desc(R.string.__res_0x7f1140dc);
        int i = this.p;
        if (i == 2 || i == 49) {
            builder.button(ButtonStyle.SOLID, R.string.__res_0x7f113fd8, new ACListenerS40S0100000_2(this, 2736));
        }
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        super.initViews();
        _$_findCachedViewById(R.id.w98).setVisibility(8);
        getMAdapter().o = this;
        getMAdapter().D = new ALambdaS867S0100000_36(this, 465);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.oyx);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        ViewGroup rightView;
        super.updateTitleBar();
        int i = this.p;
        if ((i == 2 || i == 49) && (rightView = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView()) != null) {
            rightView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        gW();
        if (UV().rl1() && this.p == 3) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_selected_contact", new LinkedHashSet(UV().pl1()));
            intent.putExtras(bundle);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(224, intent);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        int i;
        Serializable serializable;
        EnterRelationParams enterRelationParams;
        Bundle extras;
        super.initParams();
        EnterRelationParams enterRelationParams2 = this.k;
        if (enterRelationParams2 != null) {
            Intrinsics.checkNotNull(enterRelationParams2);
            this.f10699t = enterRelationParams2.z;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.w = enterRelationParams3.x;
            EnterRelationParams enterRelationParams4 = this.k;
            Intrinsics.checkNotNull(enterRelationParams4);
            this.x = enterRelationParams4.w;
            EnterRelationParams enterRelationParams5 = this.k;
            Intrinsics.checkNotNull(enterRelationParams5);
            if (enterRelationParams5.f10892O == 0) {
                EnterRelationParams enterRelationParams6 = this.k;
                Intrinsics.checkNotNull(enterRelationParams6);
                i = enterRelationParams6.f10892O;
            } else {
                i = 10;
            }
            this.y = i;
            EnterRelationParams enterRelationParams7 = this.k;
            Intrinsics.checkNotNull(enterRelationParams7);
            SharePackage sharePackage = enterRelationParams7.b;
            this.u = sharePackage;
            BaseContent baseContent = null;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                serializable = extras.getSerializable("share_cur_content");
            } else {
                serializable = null;
            }
            if (serializable instanceof BaseContent) {
                baseContent = (BaseContent) serializable;
            }
            this.v = baseContent;
            EnterRelationParams enterRelationParams8 = this.k;
            Intrinsics.checkNotNull(enterRelationParams8);
            BaseContent.wrapForward(baseContent, enterRelationParams8.H);
            EnterRelationParams enterRelationParams9 = this.k;
            Intrinsics.checkNotNull(enterRelationParams9);
            String str = enterRelationParams9.E;
            if (str == null) {
                str = "";
            }
            this.A = str;
            Callback<C1842280xvr> callback = this.C;
            if (callback != null && (enterRelationParams = this.k) != null) {
                enterRelationParams.V = callback;
            }
            EnterRelationParams enterRelationParams10 = this.k;
            if (enterRelationParams10 != null) {
                enterRelationParams10.T2 = true;
                return;
            }
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        if (this.f10699t != -1) {
            UV().vl1(this.f10699t);
        }
        LinkedHashSet<IMContact> linkedHashSet = this.w;
        if (linkedHashSet != null) {
            UV().Ol1(CollectionsKt___CollectionsKt.toList(linkedHashSet), true);
        }
        LinkedHashSet<IMContact> linkedHashSet2 = this.x;
        if (linkedHashSet2 != null) {
            GroupListViewModel groupListViewModelUV = UV();
            List<? extends IMContact> list = CollectionsKt___CollectionsKt.toList(linkedHashSet2);
            groupListViewModelUV.getClass();
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            groupListViewModelUV.H = list;
        }
        UV().cl1(this, C0M19.LIZ(new ALambdaS867S0100000_36(this, 463), new ALambdaS920S0100000_36(this, ReportExperiment.MASK_REPORT), new ALambdaS945S0100000_8(this, 48)), C0M19.LIZ(new ALambdaS867S0100000_36(this, 464), new ALambdaS920S0100000_36(this, 241), new ALambdaS945S0100000_8(this, 49)), null);
        GroupListViewModel groupListViewModelUV2 = UV();
        groupListViewModelUV2.getClass();
        groupListViewModelUV2.F = "full_screen";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        if (!UV().rl1()) {
            if (list != null) {
                for (Object obj : list) {
                    C1845760y1T.LJII(getContext(), Collections.singletonList(obj), UV().w, UV().x, new Callback() { // from class: X.0xwQ
                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj2) {
                            int i;
                            Boolean bool = (Boolean) obj2;
                            GroupListFragment groupListFragment = this.LIZ;
                            if (groupListFragment.p == 3) {
                                Callback<RelationPanelData> callback = groupListFragment.z;
                                if (callback != null) {
                                    RelationPanelData relationPanelData = new RelationPanelData();
                                    if (bool.booleanValue()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    relationPanelData.setShareStatus(i);
                                    callback.run(relationPanelData);
                                }
                                this.LIZ.UV().f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
                                if (bool.booleanValue()) {
                                    if (this.LIZ.UV().x != null) {
                                        GroupListFragment groupListFragment2 = this.LIZ;
                                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                                        Context contextRequireContext = groupListFragment2.requireContext();
                                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                        iChatRoomServiceLIZIZ.LLJIJIL(contextRequireContext);
                                        return;
                                    }
                                    PlatformAbility.LIZIZ.getLegacy().LJIIL("aweme://main");
                                }
                            }
                        }
                    });
                }
                return;
            }
            return;
        }
        super.onMemberSelected(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 239);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(GroupListViewModel.class.getName(), (Class<ViewModel>) GroupListViewModel.class);
            aLambdaS920S0100000_36.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(GroupListViewModel.class.getName(), (Class<ViewModel>) GroupListViewModel.class);
            aLambdaS920S0100000_36.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list;
        SharePackage sharePackage = this.u;
        if (sharePackage != null && sharePackage.getExtras().getBoolean("isShieldSelf") && list != 0) {
            ?? arrayList = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                if (!(iMContact instanceof IMConversation) || ((IMConversation) iMContact).getConversationMemberCount() != 1) {
                    arrayList.add(obj);
                }
            }
            objectRef.element = arrayList;
        }
        super.onMemberLoaded((List) objectRef.element);
        _$_findCachedViewById(R.id.w98).setVisibility(8);
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0xwV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String itemType;
                    String string;
                    String string2;
                    RecyclerView.LayoutManager layoutManager;
                    String strJoinToString$default;
                    LinearLayoutManager linearLayoutManager;
                    String conversationId;
                    IMConversation iMConversation;
                    Bundle extras;
                    Bundle extras2;
                    SharePackage sharePackage2 = this.a.u;
                    if (sharePackage2 != null) {
                        itemType = sharePackage2.getItemType();
                    } else {
                        itemType = null;
                    }
                    if (Intrinsics.areEqual(itemType, "game_share_invite")) {
                        GroupListFragment groupListFragment = this.a;
                        if (!groupListFragment.B) {
                            groupListFragment.B = true;
                            SharePackage sharePackage3 = groupListFragment.u;
                            if (sharePackage3 == null || (extras2 = sharePackage3.getExtras()) == null || (string = Integer.valueOf(extras2.getInt("game_id")).toString()) == null) {
                                string = "";
                            }
                            SharePackage sharePackage4 = groupListFragment.u;
                            if (sharePackage4 == null || (extras = sharePackage4.getExtras()) == null || (string2 = extras.getString("link_id", "")) == null) {
                                string2 = "";
                            }
                            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                            List<IMContact> currentList = groupListFragment.getMAdapter().getCurrentList();
                            RecyclerView memberListView = groupListFragment.getMemberListView();
                            if (memberListView != null) {
                                layoutManager = memberListView.getLayoutManager();
                            } else {
                                layoutManager = null;
                            }
                            if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
                                strJoinToString$default = "";
                            } else {
                                List<IMContact> listSubList = currentList.subList(Math.max(linearLayoutManager.findFirstVisibleItemPosition(), 0), Math.max(0, linearLayoutManager.findLastVisibleItemPosition()));
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                                for (IMContact iMContact2 : listSubList) {
                                    if ((iMContact2 instanceof IMConversation) && (iMConversation = (IMConversation) iMContact2) != null) {
                                        conversationId = iMConversation.getConversationId();
                                    } else {
                                        conversationId = null;
                                    }
                                    arrayList2.add(conversationId);
                                }
                                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.filterNotNull(arrayList2), "_", null, null, 0, null, null, 62, null);
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                            c1849320y7D.LJJIFFI("to_group_id", strJoinToString$default);
                            c1849320y7D.LJJIFFI("event_type", "show");
                            c1849320y7D.LJJIFFI("game_app_id", string);
                            c1849320y7D.LJJIFFI("chat_type", "group");
                            c1849320y7D.LJJIFFI("link_id", string2);
                            c1849320y7D.LJJIFFI("params_for_special", "game_invite");
                            c1849320y7D.LJJIFFI("friend_cnt", "");
                            C1866710yZG.LJFF("game_invite_list", c1849320y7D.builder());
                        }
                    }
                }
            });
        }
    }
}
