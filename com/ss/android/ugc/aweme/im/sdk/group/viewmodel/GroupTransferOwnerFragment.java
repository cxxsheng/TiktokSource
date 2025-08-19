package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import X.AbstractC397190Fb0;
import X.C0FDZ;
import X.C0XKR;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1750380vXd;
import X.C1838840xqJ;
import X.C1866710yZG;
import X.C522410KUa;
import Y.AConsumerS96S0100000_8;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerAddContainerFragment;
import com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.IndexView;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupTransferOwnerFragment extends BaseSelectFragment<GroupMemberListViewModel> {
    public boolean B;

    /* renamed from: t, reason: collision with root package name */
    public String f10744t;
    public Long u;
    public boolean v;
    public List<Long> w;
    public String x;
    public List<? extends IMContact> y;
    public boolean z;
    public Map<Integer, View> s = new LinkedHashMap();
    public String A = "";
    public final String C = "transfer_group_owner";

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean JV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean VV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/viewmodel/GroupTransferOwnerFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupTransferOwnerFragment";
    }

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        kW();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11421c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void hW() {
        String str = this.x;
        if (str != null && str.length() != 0) {
            DuxTextView duxTextViewXV = XV();
            if (duxTextViewXV != null) {
                duxTextViewXV.setVisibility(0);
            }
            DuxTextView duxTextViewXV2 = XV();
            if (duxTextViewXV2 != null) {
                duxTextViewXV2.setText(this.x);
            }
            DuxTextView duxTextViewXV3 = XV();
            if (duxTextViewXV3 != null) {
                duxTextViewXV3.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f082d3d, 0, 0, 0);
            }
            RecyclerView memberListView = getMemberListView();
            if (memberListView != null) {
                IMViewExtKt.LJ(memberListView, DuxUnitExtensionKt.dp2px(55));
                return;
            }
            return;
        }
        DuxTextView duxTextViewXV4 = XV();
        if (duxTextViewXV4 != null) {
            duxTextViewXV4.setVisibility(8);
        }
        RecyclerView memberListView2 = getMemberListView();
        if (memberListView2 == null) {
            return;
        }
        IMViewExtKt.LJ(memberListView2, DuxUnitExtensionKt.dp2px(0));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        String string;
        super.initParams();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("enter_from", "")) != null) {
            str = string;
        }
        this.A = str;
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.p = enterRelationParams.d;
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            this.f10744t = enterRelationParams2.A;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.u = enterRelationParams3.B;
            EnterRelationParams enterRelationParams4 = this.k;
            Intrinsics.checkNotNull(enterRelationParams4);
            this.v = enterRelationParams4.R;
            return;
        }
        kW();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        String str;
        if (getActivity() != null && C1838840xqJ.LIZIZ.LJFF().LJIIIZ(getActivity())) {
            C0XKR.LIZ(this);
        }
        TV().LIZ(CollectionsKt__CollectionsKt.mutableListOf("live_admin"));
        super.initViews();
        _$_findCachedViewById(R.id.bqj).setBackgroundResource(R.drawable.im_group_manager_container_fragment_bg);
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            str = enterRelationParams.L;
        } else {
            str = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            _$_findCachedViewById(R.id.bqj).setPadding(0, 0, 0, 0);
        }
        IndexView indexViewPV = PV();
        if (indexViewPV != null) {
            indexViewPV.setVisibility(8);
        }
        UV().p.setValue(Boolean.TRUE);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.bqi), new View.OnTouchListener() { // from class: X.0Fal
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
    }

    public final void kW() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        FragmentManager childFragmentManager;
        if (this.v) {
            Fragment parentFragment = getParentFragment();
            if ((parentFragment != null && !parentFragment.isAdded()) || !isAdded()) {
                return;
            }
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 != null && (childFragmentManager = parentFragment2.getChildFragmentManager()) != null) {
                childFragmentManager.popBackStack();
            }
            if (getParentFragment() instanceof GroupManagerAddContainerFragment) {
                Fragment parentFragment3 = getParentFragment();
                Intrinsics.checkNotNull(parentFragment3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerAddContainerFragment");
                ((DialogFragment) parentFragment3).dismiss();
                return;
            } else {
                if (!(getParentFragment() instanceof GroupManagerContainerFragment)) {
                    return;
                }
                Fragment parentFragment4 = getParentFragment();
                Intrinsics.checkNotNull(parentFragment4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.detail.GroupManagerContainerFragment");
                Dialog dialog = ((DialogFragment) parentFragment4).getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                }
                KeyboardUtils.dismissKeyboard(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                return;
            }
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.popBackStack();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void YV() {
        ViewGroup rightView;
        super.YV();
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null && (rightView = titleBar.getRightView()) != null) {
            rightView.setVisibility(8);
        }
        getMAdapter().A = new ALambdaS892S0100000_8(this, 273);
        Long l = this.u;
        if (l != null) {
            l.longValue();
            showRequestLoading();
            SearchHeadListView searchHeadListViewWV = WV();
            if (searchHeadListViewWV != null) {
                searchHeadListViewWV.setVisibility(8);
            }
            this.z = true;
            try {
                Long l2 = this.u;
                Intrinsics.checkNotNull(l2);
                C1750380vXd.LIZ.getGroupTransferableMembers(Long.valueOf(l2.longValue())).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this, 274), 21), new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this, 275), 21));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.vie1.gro18", "retra35mem4", "java/lang/Exception", ProfileManager.VERSION);
                hideRequestLoading();
                this.z = false;
                this.B = true;
                jW(true);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestTransferableMembers fatal: ");
                sb.append(e.getMessage());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        }
    }

    public final void mW() {
        SearchHeadListView searchHeadListViewWV = WV();
        if (searchHeadListViewWV != null) {
            searchHeadListViewWV.setVisibility(8);
        }
        RecyclerView memberListView = getMemberListView();
        if (memberListView != null) {
            memberListView.setVisibility(8);
        }
        DuxTextView duxTextViewXV = XV();
        if (duxTextViewXV != null) {
            duxTextViewXV.setVisibility(8);
        }
        if (getContext() == null) {
            return;
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f114187);
        builder.LIZLLL(R.drawable.__res_0x7f083487);
        builder.LJ(C0FDZ.LIZ(90), C0FDZ.LIZ(90));
        dmtDefaultView.setStatus(builder.build());
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getContext());
            builder2.setEmptyView(dmtDefaultView);
            statusView.setBuilder(builder2);
        }
        DmtStatusView statusView2 = getStatusView();
        if (statusView2 != null) {
            statusView2.reset();
        }
        DmtStatusView statusView3 = getStatusView();
        if (statusView3 != null) {
            statusView3.showEmpty();
        }
        DmtStatusView statusView4 = getStatusView();
        if (statusView4 != null) {
            statusView4.setVisibility(0);
        }
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 272);
        ViewModel viewModel = ViewModelProviders.of(this, this.f10833m).get(GroupMemberListViewModel.class.getName(), (Class<ViewModel>) GroupMemberListViewModel.class);
        aLambdaS892S0100000_8.invoke(viewModel);
        return (AbstractC397190Fb0) viewModel;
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

    public final void jW(boolean z) {
        SearchHeadListView searchHeadListViewWV;
        String str;
        ArrayList arrayList = null;
        if (z) {
            List<? extends IMContact> list = this.y;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(C522410KUa.LJ(((IMContact) it.next()).getUidS())));
                }
            }
            this.w = arrayList;
        }
        List<Long> list2 = this.w;
        if (list2 != null && !list2.isEmpty()) {
            List<? extends IMContact> list3 = this.y;
            if (list3 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list3) {
                    IMContact iMContact = (IMContact) obj;
                    List<Long> list4 = this.w;
                    Intrinsics.checkNotNull(list4);
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(String.valueOf(((Number) it2.next()).longValue()));
                    }
                    if (arrayList3.contains(iMContact.getUidS())) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    EnterRelationParams enterRelationParams = this.k;
                    if ((enterRelationParams == null || (str = enterRelationParams.L) == null || str.length() == 0) && (searchHeadListViewWV = WV()) != null) {
                        searchHeadListViewWV.setVisibility(0);
                    }
                    DmtStatusView statusView = getStatusView();
                    if (statusView != null) {
                        statusView.setVisibility(8);
                    }
                    RecyclerView memberListView = getMemberListView();
                    if (memberListView != null) {
                        memberListView.setVisibility(0);
                    }
                    hW();
                    getMAdapter().LLLLZLL(arrayList2);
                    return;
                }
            }
            mW();
            return;
        }
        mW();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        ArrayList arrayList;
        List<Long> list2 = this.w;
        if (list2 != null && !list2.isEmpty()) {
            if (this.g != null) {
                getMAdapter().LLLZIIL();
            }
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    IMContact iMContact = (IMContact) obj;
                    List<Long> list3 = this.w;
                    Intrinsics.checkNotNull(list3);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(String.valueOf(((Number) it.next()).longValue()));
                    }
                    if (arrayList2.contains(iMContact.getUidS())) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    DmtStatusView statusView = getStatusView();
                    if (statusView != null) {
                        statusView.setVisibility(8);
                    }
                }
                getMAdapter().LLLLZLL(arrayList);
                return;
            }
            arrayList = null;
            showEmptyView();
            getMAdapter().LLLLZLL(arrayList);
            return;
        }
        super.onMemberSearched(list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        List<Long> list2;
        SearchHeadListView searchHeadListViewWV;
        String str;
        DmtStatusView statusView;
        this.y = list;
        super.onMemberLoaded(list);
        if (this.z) {
            showRequestLoading();
            SearchHeadListView searchHeadListViewWV2 = WV();
            if (searchHeadListViewWV2 != null) {
                searchHeadListViewWV2.setVisibility(8);
            }
            RecyclerView memberListView = getMemberListView();
            if (memberListView != null) {
                memberListView.setVisibility(8);
            }
            DuxTextView duxTextViewXV = XV();
            if (duxTextViewXV != null) {
                duxTextViewXV.setVisibility(8);
                return;
            }
            return;
        }
        DmtStatusView statusView2 = getStatusView();
        if (statusView2 != null && statusView2.isLoading() && (statusView = getStatusView()) != null && statusView.getVisibility() == 0) {
            hideRequestLoading();
        }
        ArrayList arrayList = null;
        if (this.B) {
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(C522410KUa.LJ(((IMContact) it.next()).getUidS())));
                }
            }
            this.w = arrayList;
        }
        if (list != null && !list.isEmpty() && (list2 = this.w) != null && !list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                List<Long> list3 = this.w;
                Intrinsics.checkNotNull(list3);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(String.valueOf(((Number) it2.next()).longValue()));
                }
                if (arrayList3.contains(iMContact.getUidS())) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                mW();
                return;
            }
            EnterRelationParams enterRelationParams = this.k;
            if ((enterRelationParams == null || (str = enterRelationParams.L) == null || str.length() == 0) && (searchHeadListViewWV = WV()) != null) {
                searchHeadListViewWV.setVisibility(0);
            }
            DmtStatusView statusView3 = getStatusView();
            if (statusView3 != null) {
                statusView3.setVisibility(8);
            }
            RecyclerView memberListView2 = getMemberListView();
            if (memberListView2 != null) {
                memberListView2.setVisibility(0);
            }
            hW();
            getMAdapter().LLLLZLL(arrayList2);
            return;
        }
        mW();
    }

    public final void lW(String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        map.put("enter_from", this.A);
        String str3 = this.f10744t;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        map.put("conversation_id", str3);
        map.put("to_user_id", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_success", str2);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f10744t);
        if (conversationLJII != null) {
            String strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
            String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            if (strLJJJI == null) {
                strLJJJI = "";
            }
            map.put("group_category", strLJJJI);
            map.put("group_create_type", strLJJJJ);
            if (strLJJLIIIJLLLLLLLZ != null) {
                str4 = strLJJLIIIJLLLLLLLZ;
            }
            map.put("group_create_type_new", str4);
        }
        C1866710yZG.LJFF("confirm_transfer_group_owner", map);
    }
}
