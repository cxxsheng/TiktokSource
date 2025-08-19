package com.ss.android.ugc.aweme.im.sdk.group.xr;

import X.C1030090cns;
import X.C1724860usT;
import X.InterfaceC1854380yFN;
import Y.ACListenerS45S0100000_8;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class CallingInviteFiendPureFragment extends BaseSelectFragment<CallingInviteFriendViewModelV2> {
    public static final int y = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f);
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f10746t;
    public SearchHeadListView u;
    public DmtTextView v;
    public boolean w = true;
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 286));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "calling_pure_fragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean JV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean KV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean VV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d17f6;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/xr/CallingInviteFiendPureFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CallingInviteFiendPureFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.x.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final SearchHeadListView WV() {
        SearchHeadListView searchHeadListView = this.u;
        if (searchHeadListView == null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            SearchHeadListView searchHeadListView2 = new SearchHeadListView(context, null, 6);
            this.u = searchHeadListView2;
            return searchHeadListView2;
        }
        return searchHeadListView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.s = enterRelationParams.H0.getString("click_from");
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            enterRelationParams2.getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.w = true;
        if (UV().sl1()) {
            WV().LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d18e1, null);
        this.u = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w98);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w42);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fev).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.l7__res_0x7f0a5237).setVisibility(8);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f10746t = viewGroup;
        SearchHeadListView searchHeadListView = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w98);
        if (searchHeadListView != null) {
            searchHeadListView.setSoftInputMode(32);
        }
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ka__res_0x7f0a4648).getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            int i = y;
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i);
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.rightMargin = i;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c1r).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fev).setVisibility(8);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w8m)).setHint(R.string.__res_0x7f113aed);
        Intrinsics.checkNotNull(viewInflate);
        if (Intrinsics.areEqual(this.s, "long_video") && PlatformAbility.LIZIZ.getPad().isPad()) {
            TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.03Ob
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
                    layoutParams2.width = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams2);
                }
            });
        }
        viewInflate.setBackground(C1030090cns.LIZ(getContext()));
        if (PlatformAbility.LIZIZ.getPad().isPad()) {
            ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
            }
            layoutParams2.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams2);
        }
        addHeaderView(viewInflate);
        super.initViews();
        getMAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Fbq
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.WV(), R.id.w8m);
                if (editText == null) {
                    return;
                }
                final boolean zIsFocused = editText.isFocused();
                TimonTransmit.android_view_View_postDelayed(this.LIZ.WV(), new Runnable() { // from class: X.0Fbr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (zIsFocused) {
                            editText.requestFocus();
                        }
                    }
                }, 100L);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        int iQl1 = UV().ql1();
        if (iQl1 == 0) {
            DmtTextView dmtTextView = this.v;
            if (dmtTextView != null) {
                dmtTextView.setText(ApplicationHolder.getApplication().getString(R.string.__res_0x7f11433b));
            }
            Context context = getContext();
            if (context != null) {
                DmtTextView dmtTextView2 = this.v;
                if (dmtTextView2 != null) {
                    dmtTextView2.setBackground(ContextCompat.getDrawable(context, R.drawable.im_shape_bg_place_holder_corner_8dp));
                }
                DmtTextView dmtTextView3 = this.v;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
                }
            }
            DmtTextView dmtTextView4 = this.v;
            if (dmtTextView4 != null) {
                dmtTextView4.setEnabled(false);
                return;
            }
            return;
        }
        DmtTextView dmtTextView5 = this.v;
        if (dmtTextView5 != null) {
            dmtTextView5.setText(ApplicationHolder.getApplication().getString(R.string.__res_0x7f114360, String.valueOf(iQl1)));
        }
        Context context2 = getContext();
        if (context2 != null) {
            DmtTextView dmtTextView6 = this.v;
            if (dmtTextView6 != null) {
                dmtTextView6.setBackground(ContextCompat.getDrawable(context2, R.drawable.im_shape_primary_corner_8dp));
            }
            DmtTextView dmtTextView7 = this.v;
            if (dmtTextView7 != null) {
                dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.ConstTextInverse));
            }
        }
        DmtTextView dmtTextView8 = this.v;
        if (dmtTextView8 == null) {
            return;
        }
        dmtTextView8.setEnabled(true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.setVisibility(8);
            }
        } else {
            showEmptyView();
        }
        getMAdapter().LLLLZLL(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC397190Fb0 IV(androidx.fragment.app.FragmentActivity r4) {
        /*
            r3 = this;
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2 r2 = X.C397740Fbt.LIZ(r3, r4)
            int r0 = r3.p
            r2.f = r0
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r3.k
            if (r0 == 0) goto L21
            android.os.Bundle r1 = r0.H0
            if (r1 == 0) goto L21
            java.lang.String r0 = "auto_select_online_member"
            boolean r1 = r1.getBoolean(r0)
            r0 = 1
            if (r1 != r0) goto L21
        L1e:
            r2.L = r0
            return r2
        L21:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.xr.CallingInviteFiendPureFragment.IV(androidx.fragment.app.FragmentActivity):X.0Fb0");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        super.onMemberLoaded(list);
        if (list != null && !list.isEmpty()) {
            DmtTextView dmtTextView = this.v;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            if (this.w) {
                this.w = false;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IMContact) it.next()).getSecUid());
                }
                final ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(this, 287);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getGroupMemberActiveStatus secUidList: ");
                sb.append(arrayList.size());
                IMLog.i(StringBuilderCache.release(sb));
                if (!UserActiveStatusManager.LJIL()) {
                    IMLog.i("getGroupMemberActiveStatus() config disabled");
                    return;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (str != null) {
                        linkedHashSet.add(C1724860usT.LIZIZ(str));
                    }
                }
                UserActiveStatusManager.LJII(UserActiveFetchScene.VOIP, linkedHashSet, new InterfaceC1854380yFN() { // from class: X.0FZ3
                    @Override // X.InterfaceC1854380yFN
                    public final void ML(Throwable th) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("GroupMemberVideoChatViewModel onUserActiveStatusFetchError: ");
                        sb2.append(th.getMessage());
                        IMLog.LIZJ(StringBuilderCache.release(sb2));
                        aLambdaS839S0100000_8.invoke();
                    }

                    @Override // X.InterfaceC1854380yFN
                    public final void bF(C1733480v6N fetchedResult) {
                        Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                        GroupMemberManager.LJ.clear();
                        for (Map.Entry<String, Long> entry : fetchedResult.LIZ.entrySet()) {
                            if (UserActiveStatusManager.LJJIFFI(entry.getValue().longValue()).getFirst().booleanValue()) {
                                GroupMemberManager.LJ.add(entry.getKey());
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onUserActiveStatusFetched: [");
                        sb2.append(fetchedResult.LIZ.size());
                        sb2.append("], activeMember: ");
                        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                        sb2.append(GroupMemberManager.LJ.size());
                        IMLog.i(StringBuilderCache.release(sb2));
                        ConcurrentHashMap<String, Long> concurrentHashMap = fetchedResult.LIZ;
                        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
                        GroupMemberManager.LJFF = concurrentHashMap;
                        aLambdaS839S0100000_8.invoke();
                    }
                }, false);
                return;
            }
            return;
        }
        getMAdapter().LLLZIIL();
        DmtTextView dmtTextView2 = this.v;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        Integer numValueOf;
        IMContact iMContact;
        if (list != null) {
            if (list.size() + ((ArrayList) UV().A).size() >= 5) {
                ((ArrayList) UV().z).clear();
                Iterator it = ((ArrayList) UV().I).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!list.contains(next)) {
                        ((ArrayList) UV().z).add(next);
                    }
                }
            } else if (!list.isEmpty()) {
                ((ArrayList) UV().z).clear();
                ((ArrayList) UV().z).addAll(UV().A);
            }
        }
        Integer value = UV().l.getValue();
        if (value != null && value.intValue() == 1 && list != null && (iMContact = (IMContact) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
            UV().xl1(iMContact);
            WV().LIZ();
            WV().LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMemberSelected selectList=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", mode=");
        sb.append(UV().l.getValue());
        IMLog.i(StringBuilderCache.release(sb));
        if (list != null) {
            for (IMContact iMContact2 : list) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onMemberSelected selectL=");
                sb2.append(iMContact2.getDisplayName());
                IMLog.i(StringBuilderCache.release(sb2));
            }
        }
        super.onMemberSelected(list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_d);
        this.v = dmtTextView;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS45S0100000_8(this, 60));
        }
        DmtTextView dmtTextView2 = this.v;
        if (dmtTextView2 != null) {
            dmtTextView2.setEnabled(false);
        }
        UV().fy(true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
