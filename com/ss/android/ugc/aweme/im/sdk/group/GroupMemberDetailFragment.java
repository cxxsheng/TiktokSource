package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.C0XNL;
import X.C1723450uqC;
import X.C1835530xky;
import X.C1838840xqJ;
import X.C1839330xr6;
import X.C1866710yZG;
import X.C966320b91;
import X.InterfaceC1854380yFN;
import X.ViewOnClickListenerC397130Fau;
import Y.ACListenerS45S0100000_8;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.RemoveMemberDialogHelper;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public class GroupMemberDetailFragment extends BaseSelectFragment<GroupMemberListViewModel> implements View.OnClickListener {
    public long A;
    public C1835530xky C;

    /* renamed from: t, reason: collision with root package name */
    public String f10702t;
    public RelativeLayout v;
    public DmtTextView w;
    public int x;
    public ViewOnClickListenerC397130Fau y;
    public int z;
    public Map<Integer, View> s = new LinkedHashMap();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 275));
    public String B = "chat_setting";

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_member_detail";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupMemberDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupMemberDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleBackPressed() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean KV() {
        if (UV().f != 14) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        if (UV().sl1()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = UserActiveStatusManager.LJIIZILJ();
        Disposable disposable = userActiveStatusRepositoryLJIIZILJ.LJIIIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        userActiveStatusRepositoryLJIIZILJ.LJIIIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        if (UV().f == 14) {
            UV().vl1(-1);
        } else {
            UV().vl1(3);
        }
    }

    public final boolean jW() {
        int i = UV().f;
        if (i != 14 && i != 18) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        if (jW()) {
            String string = getString(R.string.__res_0x7f114bd6);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getString(R.string.__res_0x7f114150, Integer.valueOf(UV().ol1()));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        if (!jW()) {
            return super.createEmptyView();
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
        builder.title(R.string.__res_0x7f114546);
        float f = 80;
        builder.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.LIZLLL(R.drawable.__res_0x7f083487);
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            this.f10702t = enterRelationParams.A;
            this.x = enterRelationParams.C;
            this.z = enterRelationParams.Q;
            String str = enterRelationParams.F;
            if (str != null && str.length() != 0) {
                this.B = str;
            }
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(227);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
        String str2 = this.f10702t;
        if (str2 != null) {
            if (!UserActiveStatusManager.LJIL()) {
                CrashlyticsWrapper.log("GroupMemberDetailFragment getGroupMemberActiveStatus config disabled");
            } else {
                UserActiveStatusManager.LIZLLL(str2, new InterfaceC1854380yFN() { // from class: X.0FZ2
                    @Override // X.InterfaceC1854380yFN
                    public final void ML(Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GroupMemberDetailFragment onUserActiveStatusFetchError: ");
                        sb.append(th.getMessage());
                        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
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
                        this.a.getMAdapter().notifyDataSetChanged();
                    }
                }, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        int memberCount;
        String string;
        super.initViews();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f10702t);
        if (UV().f != 14 && UV().f != 18) {
            string = getString(R.string.__res_0x7f114bd6);
        } else {
            Object[] objArr = new Object[1];
            if (conversationLJII != null) {
                memberCount = conversationLJII.getMemberCount();
            } else {
                memberCount = 0;
            }
            objArr[0] = Integer.valueOf(memberCount);
            string = getString(R.string.__res_0x7f114150, objArr);
        }
        Intrinsics.checkNotNull(string);
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setTitle(string);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        Integer numValueOf;
        String str;
        Member member;
        Context context;
        if (getActivity() != null) {
            List<IMContact> value = UV().f1555m.getValue();
            if (value != null && (context = getContext()) != null) {
                RemoveMemberDialogHelper.Companion.LIZ(context, UV().B, new ALambdaS231S0300000_8(context, (Context) this, (GroupMemberDetailFragment) value, (List<? extends IMContact>) 28));
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f10702t);
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("enter_from", this.B);
            pairArr[1] = TuplesKt.to("conversation_id", this.f10702t);
            if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                numValueOf = Integer.valueOf(member.getRole());
            } else {
                numValueOf = null;
            }
            int value2 = GroupRole.OWNER.getValue();
            String str2 = "";
            if (numValueOf != null && numValueOf.intValue() == value2) {
                str = "owner";
            } else {
                int value3 = GroupRole.MANAGER.getValue();
                if (numValueOf == null || numValueOf.intValue() != value3) {
                    str = "";
                } else {
                    str = "admin";
                }
            }
            pairArr[2] = TuplesKt.to("user_role", str);
            pairArr[3] = TuplesKt.to("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
            if (ConversationExtKt.LLLIIIIL(conversationLJII)) {
                str2 = "group_management_page";
            }
            pairArr[4] = TuplesKt.to("previous_page", str2);
            C1866710yZG.LJFF("group_kick_click", MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        ViewGroup rightView;
        ViewGroup titleCollectionLayout;
        DmtTextView hintTextView;
        ViewGroup rightView2;
        ViewGroup rightView3;
        ViewGroup rightView4;
        ViewGroup rightView5;
        ViewGroup rightView6;
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setLeftIcon(R.drawable.__res_0x7f0873d2);
        }
        if (UV().f != 14 && UV().f != 18) {
            int iQl1 = UV().ql1();
            ImTextTitleBar titleBar2 = getTitleBar();
            if (titleBar2 != null && (rightView6 = titleBar2.getRightView()) != null) {
                rightView6.setVisibility(0);
            }
            if (iQl1 == 0) {
                ImTextTitleBar titleBar3 = getTitleBar();
                if (titleBar3 != null) {
                    titleBar3.setRightText(getString(R.string.__res_0x7f1141d8));
                }
                ImTextTitleBar titleBar4 = getTitleBar();
                if (titleBar4 != null && (rightView5 = titleBar4.getRightView()) != null) {
                    rightView5.setEnabled(false);
                }
                ImTextTitleBar titleBar5 = getTitleBar();
                if (titleBar5 != null) {
                    titleBar5.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060e9a));
                    return;
                }
                return;
            }
            ImTextTitleBar titleBar6 = getTitleBar();
            if (titleBar6 != null) {
                titleBar6.setRightText(getString(R.string.__res_0x7f1141d9, Integer.valueOf(iQl1)));
            }
            ImTextTitleBar titleBar7 = getTitleBar();
            if (titleBar7 != null && (rightView4 = titleBar7.getRightView()) != null) {
                rightView4.setEnabled(true);
            }
            ImTextTitleBar titleBar8 = getTitleBar();
            if (titleBar8 == null) {
                return;
            }
            titleBar8.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
            return;
        }
        ImTextTitleBar titleBar9 = getTitleBar();
        if (titleBar9 != null) {
            titleBar9.L.setVisibility(8);
            titleBar9.LIZLLL();
            titleBar9.setTitleLayoutContentCenter(true);
            titleBar9.Q = false;
        }
        ImTextTitleBar titleBar10 = getTitleBar();
        if (titleBar10 != null && (rightView3 = titleBar10.getRightView()) != null) {
            rightView3.setVisibility(8);
        }
        if (this.x == GroupRole.ORDINARY.getValue()) {
            ImTextTitleBar titleBar11 = getTitleBar();
            if (titleBar11 != null && (rightView2 = titleBar11.getRightView()) != null) {
                rightView2.setVisibility(8);
            }
        } else {
            ImTextTitleBar titleBar12 = getTitleBar();
            if (titleBar12 != null && (rightView = titleBar12.getRightView()) != null) {
                rightView.setVisibility(0);
            }
        }
        ImTextTitleBar titleBar13 = getTitleBar();
        if (titleBar13 != null) {
            titleBar13.setRightText("");
        }
        Conversation conversation = UV().B;
        if (conversation == null || C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
            return;
        }
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (!GroupConfigsManager.LJIL(conversation)) {
            return;
        }
        int i = this.p;
        if (i != 14 && i != 18) {
            return;
        }
        String string = null;
        if (i == 14) {
            if (C966320b91.LIZ(UV().B)) {
                ImTextTitleBar titleBar14 = getTitleBar();
                if (titleBar14 != null) {
                    Context context = getContext();
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f113f62);
                    }
                    titleBar14.setHint(string);
                }
            } else {
                ImTextTitleBar titleBar15 = getTitleBar();
                if (titleBar15 != null) {
                    Context context2 = getContext();
                    if (context2 != null) {
                        string = context2.getString(R.string.__res_0x7f113f61);
                    }
                    titleBar15.setHint(string);
                }
            }
        } else if (i == 18) {
            if (C966320b91.LIZ(UV().B)) {
                ImTextTitleBar titleBar16 = getTitleBar();
                if (titleBar16 != null) {
                    Context context3 = getContext();
                    if (context3 != null) {
                        string = context3.getString(R.string.__res_0x7f113f60);
                    }
                    titleBar16.setHint(string);
                }
            } else {
                ImTextTitleBar titleBar17 = getTitleBar();
                if (titleBar17 != null) {
                    Context context4 = getContext();
                    if (context4 != null) {
                        string = context4.getString(R.string.__res_0x7f113f5f);
                    }
                    titleBar17.setHint(string);
                }
            }
        }
        kW(false, false);
        ACListenerS45S0100000_8 aCListenerS45S0100000_8 = new ACListenerS45S0100000_8(this, 53);
        ImTextTitleBar titleBar18 = getTitleBar();
        if (titleBar18 != null && (hintTextView = titleBar18.getHintTextView()) != null) {
            hintTextView.setFocusableInTouchMode(false);
        }
        ImTextTitleBar titleBar19 = getTitleBar();
        if (titleBar19 == null || (titleCollectionLayout = titleBar19.getTitleCollectionLayout()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(titleCollectionLayout, aCListenerS45S0100000_8);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        if (activity instanceof FragmentActivity) {
            C1835530xky c1835530xky = new C1835530xky((FragmentActivity) activity);
            this.C = c1835530xky;
            c1835530xky.LJIILLIIL(c1835530xky);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            hW(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            hW(this, view);
        }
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
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        GroupMemberTagComponent2 groupMemberTagComponent2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 250);
        ViewModel viewModel = ViewModelProviders.of(this, this.f10833m).get(GroupMemberListViewModel.class.getName(), (Class<ViewModel>) GroupMemberListViewModel.class);
        aLambdaS892S0100000_8.invoke(viewModel);
        GroupMemberListViewModel groupMemberListViewModel = (GroupMemberListViewModel) viewModel;
        if (getActivity() != null && !ConversationExtKt.LLJLLIL(groupMemberListViewModel.B)) {
            String str = this.f10702t;
            if (str != null) {
                groupMemberTagComponent2 = new GroupMemberTagComponent2(str);
                C1835530xky c1835530xky = this.C;
                if (c1835530xky != null) {
                    c1835530xky.LJIIL(groupMemberTagComponent2);
                }
            } else {
                groupMemberTagComponent2 = null;
            }
            groupMemberListViewModel.v = groupMemberTagComponent2;
        }
        return groupMemberListViewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        RelativeLayout relativeLayout;
        View view = this.g;
        if (view != null) {
            getMAdapter().LLLLZLLIL(view);
        }
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setTitle(getTitle());
        }
        if (!jW()) {
            SearchHeadListView searchHeadListViewWV = WV();
            if (searchHeadListViewWV != null) {
                ViewExtensionsKt.LJIIIIZZ(searchHeadListViewWV);
            }
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                ViewExtensionsKt.makeGone(statusView);
            }
        } else if (list != null && !list.isEmpty()) {
            SearchHeadListView searchHeadListViewWV2 = WV();
            if (searchHeadListViewWV2 != null) {
                ViewExtensionsKt.LJIIIIZZ(searchHeadListViewWV2);
            }
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                ViewExtensionsKt.makeGone(statusView2);
            }
        } else {
            showEmptyView();
            SearchHeadListView searchHeadListViewWV3 = WV();
            if (searchHeadListViewWV3 != null) {
                ViewExtensionsKt.makeGone(searchHeadListViewWV3);
            }
        }
        getMAdapter().LLLLZLL(list);
        updateTitleBar();
        if (UV().f == 18) {
            if (this.x != GroupRole.ORDINARY.getValue() && UV().C != 0) {
                RelativeLayout relativeLayout2 = this.v;
                String string = null;
                if (relativeLayout2 != null && this.w != null) {
                    relativeLayout2.setVisibility(0);
                    DmtTextView dmtTextView = this.w;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(0);
                    }
                } else if (((View) this.u.getValue()).getParent() != null) {
                    View viewInflate = ((ViewStub) this.u.getValue()).inflate();
                    if (viewInflate instanceof RelativeLayout) {
                        relativeLayout = (RelativeLayout) viewInflate;
                    } else {
                        relativeLayout = null;
                    }
                    this.v = relativeLayout;
                    this.w = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2gv_res_0x7f0ab91c);
                    RelativeLayout relativeLayout3 = this.v;
                    if (relativeLayout3 != null) {
                        relativeLayout3.setVisibility(0);
                    }
                    DmtTextView dmtTextView2 = this.w;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(0);
                    }
                    RelativeLayout relativeLayout4 = this.v;
                    if (relativeLayout4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout4, this);
                    }
                }
                DmtTextView dmtTextView3 = this.w;
                if (dmtTextView3 != null) {
                    Context context = getContext();
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f113f48, Integer.valueOf(UV().C));
                    }
                    dmtTextView3.setText(string);
                    return;
                }
                return;
            }
            return;
        }
        if (UV().f != 14 || ((View) this.u.getValue()).getParent() != null) {
            return;
        }
        RelativeLayout relativeLayout5 = this.v;
        if (relativeLayout5 != null) {
            relativeLayout5.setVisibility(8);
        }
        DmtTextView dmtTextView4 = this.w;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setVisibility(8);
    }

    public final void kW(boolean z, boolean z2) {
        float f;
        ImageView hintRightImageView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        ViewPropertyAnimator duration;
        ImageView hintRightImageView2;
        Context context = getContext();
        if (context != null) {
            ImTextTitleBar titleBar = getTitleBar();
            Drawable drawable = null;
            if (titleBar == null || (hintRightImageView2 = titleBar.getHintRightImageView()) == null || hintRightImageView2.getDrawable() == null) {
                Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082f66);
                if (drawable2 != null) {
                    DrawableCompat.setTintList(drawable2, ContextCompat.getColorStateList(context, R.color.__res_0x7f060198));
                    drawable = drawable2;
                }
                ImTextTitleBar titleBar2 = getTitleBar();
                if (titleBar2 != null) {
                    titleBar2.setHintRightIvDrawable(drawable);
                }
            }
        }
        if (z) {
            if (z2) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            ImTextTitleBar titleBar3 = getTitleBar();
            if (titleBar3 != null && (hintRightImageView = titleBar3.getHintRightImageView()) != null && (viewPropertyAnimatorAnimate = hintRightImageView.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(f)) != null && (duration = viewPropertyAnimatorRotation.setDuration(200L)) != null) {
                duration.start();
            }
        }
    }

    public static void hW(GroupMemberDetailFragment groupMemberDetailFragment, View view) {
        String simpleName = null;
        if (Intrinsics.areEqual(view, groupMemberDetailFragment.v)) {
            FragmentActivity activity = groupMemberDetailFragment.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(19, null);
            String str = groupMemberDetailFragment.f10702t;
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.A = str;
            enterRelationParams.D = 232;
            C1839330xr6.LIZ(activity, enterRelationParams);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(groupMemberDetailFragment.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupMemberDetailFragment", "com_ss_android_ugc_aweme_im_sdk_group_GroupMemberDetailFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 230 || i == 230) {
            SearchHeadListView searchHeadListViewWV = WV();
            if (searchHeadListViewWV != null) {
                searchHeadListViewWV.LIZJ();
            }
            SearchHeadListView searchHeadListViewWV2 = WV();
            if (searchHeadListViewWV2 != null) {
                searchHeadListViewWV2.LIZ();
            }
            UV().refresh();
        }
        SceneContextTracker.pop(zPush);
    }
}
