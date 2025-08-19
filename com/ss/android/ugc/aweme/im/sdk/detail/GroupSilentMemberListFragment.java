package com.ss.android.ugc.aweme.im.sdk.detail;

import X.AbstractC1754990vf4;
import X.C1703130uJQ;
import X.C1711230uWU;
import X.C1745330vPU;
import X.InterfaceC1710110uUg;
import Y.AComparatorS85S0000000_34;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.LongSparseArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupMemberVersionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupSilentMemberListFragment extends IMBaseFragment {
    public static final /* synthetic */ int o = 0;
    public Map<Integer, View> g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10677m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "GroupSilentMemberListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1822;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/GroupSilentMemberListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupSilentMemberListFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
    }

    public final AbstractC1754990vf4 getConversationModel() {
        return (AbstractC1754990vf4) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        getConversationModel().LJIIL();
        ((CountDownTimer) this.n.getValue()).cancel();
    }

    public GroupSilentMemberListFragment() {
        super(null, null);
        this.g = new LinkedHashMap();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 422));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 424));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 423));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 895));
        this.f10677m = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 241));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 896));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        if (((Boolean) this.k.getValue()).booleanValue()) {
            ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id._1kr_res_0x7f0ab370));
        }
        ((RecyclerView) _$_findCachedViewById(R.id.wlz)).setHasFixedSize(true);
        ((RecyclerView) _$_findCachedViewById(R.id.wlz)).setNestedScrollingEnabled(false);
        ((RecyclerView) _$_findCachedViewById(R.id.wlz)).setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.im.sdk.detail.GroupSilentMemberListFragment.initView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.wlz)).setAdapter((RecyclerView.Adapter) this.f10677m.getValue());
        IMViewExtKt.setTopMargin(_$_findCachedViewById(R.id.wlz), UExKt.LIZIZ(12));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void zV(List<? extends IMMember> list) {
        boolean z;
        long silentUtilTime;
        Member member;
        LongSparseArray<Long> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        Conversation conversationLIZIZ = getConversationModel().LIZIZ();
        if (conversationLIZIZ != null && (member = conversationLIZIZ.getMember()) != null && member.getRole() == GroupRole.MANAGER.getValue()) {
            z = true;
        } else {
            z = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + C1745330vPU.LIZ().LIZ();
        if (list != null) {
            for (IMMember iMMember : list) {
                Member member2 = iMMember.getMember();
                if (member2 == null || !C1711230uWU.LIZIZ(member2) || !z) {
                    long uid = iMMember.getUid();
                    if (uid > 0) {
                        Member member3 = iMMember.getMember();
                        if (member3 != null) {
                            silentUtilTime = member3.getSilentUtilTime();
                        } else {
                            silentUtilTime = 0;
                        }
                        long j = silentUtilTime - jCurrentTimeMillis;
                        Member member4 = iMMember.getMember();
                        if (member4 == null || member4.getSilent() != BlockStatus.UNBLOCK.getValue()) {
                            if (j > 0) {
                                longSparseArray.put(uid, Long.valueOf(j));
                                RipsDslKt.push(iMMember, arrayList);
                            }
                        }
                    }
                }
            }
        }
        C1703130uJQ c1703130uJQ = (C1703130uJQ) this.f10677m.getValue();
        c1703130uJQ.getClass();
        c1703130uJQ.d = arrayList;
        c1703130uJQ.e = longSparseArray;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS85S0000000_34(3));
        }
        c1703130uJQ.notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getConversationModel().LJFF(new InterfaceC1710110uUg() { // from class: com.ss.android.ugc.aweme.im.sdk.detail.GroupSilentMemberListFragment$initListener$1
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onLoadMember2(String str, List<Member> list) {
                if (!IMGroupMemberVersionExp.INSTANCE.isEnable()) {
                    GroupSilentMemberListFragment groupSilentMemberListFragment = this.a;
                    GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                    groupSilentMemberListFragment.zV(GroupMemberManager.LJIJ(list));
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) {
                if (IMGroupMemberVersionExp.INSTANCE.isEnable()) {
                    if (i != 1 && i != 5 && i != 7 && i != 8) {
                        return;
                    }
                    GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                    GroupMemberManager.LJIIJJI((String) this.a.h.getValue(), new ALambdaS918S0100000_34(this.a, 836), true);
                }
            }
        });
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJIIJJI((String) this.h.getValue(), new ALambdaS918S0100000_34(this, 835), true);
        CountDownTimer countDownTimer = (CountDownTimer) this.n.getValue();
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        countDownTimer.start();
    }
}
