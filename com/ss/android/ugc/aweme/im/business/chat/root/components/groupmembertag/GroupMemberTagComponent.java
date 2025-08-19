package com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag;

import X.C01G3;
import X.C0FQE;
import X.C1717480ugZ;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1831510xeU;
import X.C514840K0x;
import X.InterfaceC1703250uJc;
import X.InterfaceC1710110uUg;
import X.InterfaceC1753080vbz;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatPanelApiAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.GroupMemberTagPageModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api.ImFansGroupActiveApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.manager.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLiveSubscriptionModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.TagType;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.ALambdaS0S1321000_34;
import kotlin.jvm.internal.ALambdaS1019S0100000_34;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class GroupMemberTagComponent extends BaseImComponent implements InterfaceC1753080vbz {
    public static final /* synthetic */ int y = 0;
    public final String g;
    public final GroupChatPanelApiAdapter h;
    public Conversation i;
    public ConversationModelImpl j;
    public final Set<String> k;
    public final List<IMMember> l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<String> f10514m;
    public long n;
    public long o;
    public long p;
    public long q;
    public final HashMap<String, Map<Integer, BaseMemberTagModel>> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10515t;
    public boolean u;
    public boolean v;
    public final HashSet<String> w;
    public final List<InterfaceC1703250uJc> x;

    @Override // X.InterfaceC1753080vbz
    public final boolean LJIIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        this.k.clear();
        ((ArrayList) this.l).clear();
        this.f10514m.clear();
        ConversationModelImpl conversationModelImpl = this.j;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJJIIZI(this.g, this);
        ((ArrayList) this.x).clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        GroupChatBusinessServiceLogic groupChatBusinessServiceLogic;
        MutableLiveData<InfoOtherResponse> mutableLiveData;
        super.onCreate();
        this.j = C1754620veT.LIZ(this.g);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g);
        this.i = conversationLJII;
        this.f10515t = ConversationExtKt.LIZLLL(conversationLJII);
        ConversationModelImpl conversationModelImpl = this.j;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJFF(new InterfaceC1710110uUg() { // from class: X.0uUi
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
                public final /* synthetic */ void onLoadMember2(String str, List list) {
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
                public final void onUpdateConversation(Conversation conversation, int i) {
                    if (this.a.f10515t != ConversationExtKt.LIZLLL(conversation)) {
                        Iterator it = ((ArrayList) this.a.x).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1703250uJc) it.next()).onDataReady();
                        }
                        this.a.f10515t = ConversationExtKt.LIZLLL(conversation);
                    }
                    if (GroupMemberTagComponent.LJIJI(this.a.g, ConversationExtKt.LJJJJZ(conversation))) {
                        this.a.LJIJJ(true);
                    }
                }
            });
        }
        if (ConversationExtKt.LJ(this.i)) {
            this.n = System.currentTimeMillis();
            this.s = C1717480ugZ.LIZ(this.g);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            String str = this.g;
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_member_active_tag_last_update_time_2_");
            sb.append(str);
            this.o = keva.getLong(StringBuilderCache.release(sb), 0L);
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            String str2 = this.g;
            Keva keva2 = c1754050vdYLJ2.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_member_club_tag_last_update_time_");
            sb2.append(str2);
            this.p = keva2.getLong(StringBuilderCache.release(sb2), 0L);
            C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
            String str3 = this.g;
            Keva keva3 = c1754050vdYLJ3.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("key_member_fans_value_tag_last_update_time_");
            sb3.append(str3);
            this.q = keva3.getLong(StringBuilderCache.release(sb3), 0L);
            GroupChatPanelApiAdapter groupChatPanelApiAdapter = this.h;
            if (groupChatPanelApiAdapter != null && (groupChatBusinessServiceLogic = groupChatPanelApiAdapter.LIZIZ) != null && (mutableLiveData = groupChatBusinessServiceLogic.c) != null) {
                mutableLiveData.observe(this, new C514840K0x(new ALambdaS918S0100000_34(this, 661)));
            }
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJJI(this.g, this);
        }
    }

    public final void LJIJJ(boolean z) {
        boolean z2;
        boolean z3;
        if (this.v && !z) {
            return;
        }
        String conversationId = this.g;
        final AFLambdaS381S0000000_23 aFLambdaS381S0000000_23 = AFLambdaS381S0000000_23.get$arr$(230);
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        Function1<List<? extends IMMember>, Unit> function1 = new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent$getGroupMembersFromGroupManager$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                List<? extends IMMember> listEmptyList = list;
                Function1<List<? extends IMMember>, Unit> function12 = aFLambdaS381S0000000_23;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                function12.invoke(listEmptyList);
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        List listLJIILIIL = GroupMemberManager.LJIILIIL(conversationId, function1, false);
        if (listLJIILIIL == null) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g);
        this.i = conversationLJII;
        if (conversationLJII != null && conversationLJII.getMemberCount() == listLJIILIIL.size()) {
            Iterator it = listLJIILIIL.iterator();
            boolean z4 = false;
            while (it.hasNext()) {
                String secUid = ((IMContact) it.next()).getSecUid();
                if (secUid != null && this.w.add(secUid)) {
                    z4 = true;
                }
            }
            if (ConversationExtKt.LJLLLL(this.i) || z4) {
                this.v = true;
                String conversationId2 = this.g;
                ALambdaS1019S0100000_34 aLambdaS1019S0100000_34 = new ALambdaS1019S0100000_34(this, 4);
                IMLog.i("updateMemberTagInfoNew ");
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (this.n - this.o <= 86400000 && !z) {
                    z2 = false;
                } else {
                    z2 = true;
                    if (z) {
                        z3 = true;
                    }
                    final ALambdaS0S1321000_34 aLambdaS0S1321000_34 = new ALambdaS0S1321000_34(booleanRef, (Ref.BooleanRef) conversationId2, (String) this, (GroupMemberTagComponent) z2, false, (int) z3, (boolean) aLambdaS1019S0100000_34, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 0);
                    GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                    Function1<List<? extends IMMember>, Unit> function12 = new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent$getGroupMembersFromGroupManager$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                            List<? extends IMMember> listEmptyList = list;
                            Function1<List<? extends IMMember>, Unit> function122 = aLambdaS0S1321000_34;
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            function122.invoke(listEmptyList);
                            return Unit.INSTANCE;
                        }
                    };
                    Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                    GroupMemberManager.LJIILIIL(conversationId2, function12, false);
                }
                z3 = false;
                final Function1<? super List<? extends IMMember>, Unit> aLambdaS0S1321000_342 = new ALambdaS0S1321000_34(booleanRef, (Ref.BooleanRef) conversationId2, (String) this, (GroupMemberTagComponent) z2, false, (int) z3, (boolean) aLambdaS1019S0100000_34, (Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit>) 0);
                GroupMemberManager groupMemberManager22 = GroupMemberManager.LIZ;
                Function1<List<? extends IMMember>, Unit> function122 = new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent$getGroupMembersFromGroupManager$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                        List<? extends IMMember> listEmptyList = list;
                        Function1<List<? extends IMMember>, Unit> function1222 = aLambdaS0S1321000_342;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        function1222.invoke(listEmptyList);
                        return Unit.INSTANCE;
                    }
                };
                Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                GroupMemberManager.LJIILIIL(conversationId2, function122, false);
            }
        }
    }

    public final void LJJII(List<? extends IMMember> list, boolean z) {
        IMLog.i("updateGroupMembersNew");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            LJJIII((IMMember) it.next(), jCurrentTimeMillis, z);
        }
    }

    public GroupMemberTagComponent(String conversationId, GroupChatPanelApiAdapter groupChatPanelApiAdapter) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.g = conversationId;
        this.h = groupChatPanelApiAdapter;
        this.k = new LinkedHashSet();
        this.l = new ArrayList();
        this.f10514m = new LinkedHashSet();
        this.r = new HashMap<>();
        this.f10515t = true;
        this.w = new HashSet<>();
        this.x = new ArrayList();
    }

    public static boolean LJIJI(String str, String str2) {
        boolean z;
        IMKevaConfig.Companion.getClass();
        String ownerId4TagRefresh = C1750190vXK.LIZ().getOwnerId4TagRefresh(str);
        if (Intrinsics.areEqual(ownerId4TagRefresh, str2)) {
            return false;
        }
        C1750190vXK.LIZ().saveOwnerId4TagRefresh(str, str2);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transfer_owner: lastOwnerId: ");
        sb.append(ownerId4TagRefresh);
        sb.append("  curOwnerId: ");
        sb.append(str2);
        sb.append(" checkOwnerChange ==> ");
        if (ownerId4TagRefresh.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (ownerId4TagRefresh.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1753080vbz
    public final void LJFF(String conversationId, String str, List list) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (this.h != null && !this.v) {
            if (TextUtils.equals(str, "onLoadMember") || TextUtils.equals(str, "addMemberToCache") || TextUtils.equals(str, "onLoadMember2") || TextUtils.equals(str, "queryMemberList_success")) {
                LJIJJ(false);
            }
        }
    }

    public final List<BaseMemberTagModel> LJJIFFI(List<? extends BaseMemberTagModel> list, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12((List) list, (List<? extends BaseMemberTagModel>) this, (GroupMemberTagComponent) 122);
        if (z2) {
            aLambdaS485S0200000_12.invoke(new ALambdaS971S0100000_34(arrayList, (List<BaseMemberTagModel>) 37));
        }
        if (z) {
            this.r.clear();
        }
        aLambdaS485S0200000_12.invoke(AFLambdaS447S0000000_34.get$arr$(4));
        return arrayList;
    }

    public final void LJJIII(IMMember iMMember, long j, boolean z) {
        GroupMemberLiveSubscriptionModel groupMemberLiveSubscriptionModel;
        GroupMemberActiveTagModel groupMemberActiveTagModel;
        GroupMemberFansValueTagModel groupMemberFansValueTagModel;
        GroupMemberClubTagModel groupMemberClubTagModel;
        String secUid = C0FQE.LIZIZ().getSecUid();
        if (iMMember.getSecUid() != null) {
            HashMap<String, Map<Integer, BaseMemberTagModel>> map = this.r;
            String secUid2 = iMMember.getSecUid();
            Intrinsics.checkNotNull(secUid2);
            Map<Integer, BaseMemberTagModel> linkedHashMap = map.get(secUid2);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
                HashMap<String, Map<Integer, BaseMemberTagModel>> map2 = this.r;
                String secUid3 = iMMember.getSecUid();
                Intrinsics.checkNotNull(secUid3);
                map2.put(secUid3, linkedHashMap);
            }
            BaseMemberTagModel baseMemberTagModel = linkedHashMap.get(Integer.valueOf(TagType.Subscription.getValue()));
            if (baseMemberTagModel instanceof GroupMemberLiveSubscriptionModel) {
                groupMemberLiveSubscriptionModel = (GroupMemberLiveSubscriptionModel) baseMemberTagModel;
            } else {
                groupMemberLiveSubscriptionModel = null;
            }
            iMMember.setLiveSubscriptionInfo(groupMemberLiveSubscriptionModel);
            BaseMemberTagModel baseMemberTagModel2 = linkedHashMap.get(Integer.valueOf(TagType.Active.getValue()));
            if ((baseMemberTagModel2 instanceof GroupMemberActiveTagModel) && (groupMemberActiveTagModel = (GroupMemberActiveTagModel) baseMemberTagModel2) != null) {
                iMMember.setActiveInfo(groupMemberActiveTagModel);
                if (this.s) {
                    if (!iMMember.clubInfoValid() || TextUtils.equals(iMMember.getSecUid(), secUid) || z) {
                        BaseMemberTagModel baseMemberTagModel3 = linkedHashMap.get(Integer.valueOf(TagType.Club.getValue()));
                        if ((baseMemberTagModel3 instanceof GroupMemberClubTagModel) && (groupMemberClubTagModel = (GroupMemberClubTagModel) baseMemberTagModel3) != null) {
                            iMMember.setClubInfo(groupMemberClubTagModel);
                        } else {
                            iMMember.setClubInfo(new GroupMemberClubTagModel());
                            GroupMemberClubTagModel clubInfo = iMMember.getClubInfo();
                            if (clubInfo != null) {
                                clubInfo.setUpdateTime(Long.valueOf(this.p));
                            }
                        }
                    }
                } else {
                    iMMember.setClubInfo(new GroupMemberClubTagModel());
                    GroupMemberClubTagModel clubInfo2 = iMMember.getClubInfo();
                    if (clubInfo2 != null) {
                        clubInfo2.setUpdateTime(Long.valueOf(j));
                    }
                }
                if (!iMMember.fansValueInfoValid() || TextUtils.equals(iMMember.getSecUid(), secUid) || z) {
                    BaseMemberTagModel baseMemberTagModel4 = linkedHashMap.get(Integer.valueOf(TagType.FansValue.getValue()));
                    if ((baseMemberTagModel4 instanceof GroupMemberFansValueTagModel) && (groupMemberFansValueTagModel = (GroupMemberFansValueTagModel) baseMemberTagModel4) != null) {
                        iMMember.setFansValueInfo(groupMemberFansValueTagModel);
                        return;
                    }
                    iMMember.setFansValueInfo(new GroupMemberFansValueTagModel());
                    GroupMemberFansValueTagModel fansValueInfo = iMMember.getFansValueInfo();
                    if (fansValueInfo == null) {
                        return;
                    }
                    fansValueInfo.setUpdateTime(Long.valueOf(this.q));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[PHI: r8
      0x0021: PHI (r8v1 com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember) = 
      (r8v0 com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember)
      (r8v2 com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember)
     binds: [B:7:0x0015, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember LJIJJLI(java.lang.String r4, long r5, java.lang.String r7, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r8) {
        /*
            r3 = this;
            java.lang.String r0 = "groupId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "secUid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.length()
            r2 = 0
            if (r0 != 0) goto L33
            r0 = 1
        L12:
            r1 = 0
            if (r0 != 0) goto L35
            if (r8 != 0) goto L21
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LIZ
            java.lang.String r0 = "getGroupMemberWithLatestTagInfo2"
            com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r8 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJI(r5, r4, r0)
            if (r8 == 0) goto L35
        L21:
            com.bytedance.im.core.model.Member r0 = r8.getMember()
            if (r0 == 0) goto L35
            boolean r0 = r3.u
            if (r0 == 0) goto L32
            long r0 = java.lang.System.currentTimeMillis()
            r3.LJJIII(r8, r0, r2)
        L32:
            return r8
        L33:
            r0 = 0
            goto L12
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.components.groupmembertag.GroupMemberTagComponent.LJIJJLI(java.lang.String, long, java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember):com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
    }

    public final void LJIJ(boolean z, boolean z2, boolean z3, List<? extends IMMember> list, String str, Function3<? super List<? extends IMMember>, ? super String, ? super Boolean, Unit> function3) throws NumberFormatException {
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCallBackNew, additionFinish: ");
        sb.append(z);
        sb.append(", fullFinish: ");
        sb.append(z2);
        IMLog.i(StringBuilderCache.release(sb));
        if (z && z2) {
            if (z3) {
                LJJII(list, true);
            }
            function3.invoke(list, str, Boolean.TRUE);
            Conversation conversation = this.i;
            if (conversation != null && ConversationExtKt.LJLLLL(conversation)) {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String str2 = this.g;
                String uid = C0FQE.LIZIZ().getUid();
                if (uid != null) {
                    j = Long.parseLong(uid);
                } else {
                    j = 0;
                }
                C0FQE.LIZIZ().getSecUid();
                IMMember iMMemberLJI = GroupMemberManager.LJI(j, str2, "GroupMemberTagComponent");
                if (iMMemberLJI != null) {
                    LJJII(CollectionsKt__CollectionsJVMKt.listOf(iMMemberLJI), false);
                }
            }
        }
    }

    public final void LJJ(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, List list, Function1 function1) {
        IMLog iMLog = IMLog.LIZ;
        LJJI(str, str2, 0L, z, z2, z3, z4, true, true, list, new ArrayList(), function1);
    }

    public final void LJJI(final String str, final String str2, final long j, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final List<BaseMemberTagModel> list, final List<BaseMemberTagModel> list2, final Function1<? super List<? extends BaseMemberTagModel>, Unit> function1) {
        final LifecycleOwner activity;
        int i;
        if (!C01G3.LIZ(8) || (activity = getLifeCycleOwner()) == null) {
            activity = getActivity();
        }
        ImFansGroupActiveApi.LIZ.getClass();
        ImFansGroupActiveApi imFansGroupActiveApiLIZ = ImFansGroupActiveApi.Companion.LIZ();
        Long lValueOf = Long.valueOf(j);
        Integer numValueOf = Integer.valueOf(z ? 1 : 0);
        Integer numValueOf2 = Integer.valueOf(z2 ? 1 : 0);
        int i2 = 0;
        if (j == 0 && z5) {
            i = 1;
        } else {
            i = 0;
        }
        Integer numValueOf3 = Integer.valueOf(i);
        if (j == 0 && z6) {
            i2 = 1;
        }
        C1831510xeU.LIZJ(imFansGroupActiveApiLIZ.getFansGroupActiveInfoPage(str, lValueOf, numValueOf, numValueOf2, 0, numValueOf3, Integer.valueOf(i2), Boolean.valueOf(z3), Boolean.valueOf(z4), null, null, null), new ApiObserver<GroupMemberTagPageModel>(activity) { // from class: X.0v1I
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError ");
                sb.append(e);
                IMLog.i(StringBuilderCache.release(sb));
                super.onError(e);
                function1.invoke(null);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(GroupMemberTagPageModel groupMemberTagPageModel) {
                Integer numValueOf4;
                Integer numValueOf5;
                GroupMemberTagPageModel groupMemberTagPageModel2 = groupMemberTagPageModel;
                if (groupMemberTagPageModel2 != null && (numValueOf5 = Integer.valueOf(groupMemberTagPageModel2.status_code)) != null && numValueOf5.intValue() == 0) {
                    ArrayList arrayList = new ArrayList();
                    List<GroupMemberActiveTagModel> listLJJLIIIJLJLI = groupMemberTagPageModel2.LJJLIIIJLJLI();
                    if (listLJJLIIIJLJLI != null) {
                        arrayList.addAll(listLJJLIIIJLJLI);
                    }
                    List<GroupMemberClubTagModel> listLJJZZI = groupMemberTagPageModel2.LJJZZI();
                    if (listLJJZZI != null) {
                        arrayList.addAll(listLJJZZI);
                    }
                    List<GroupMemberLiveSubscriptionModel> listLJJZZIII = groupMemberTagPageModel2.LJJZZIII();
                    if (listLJJZZIII != null) {
                        arrayList.addAll(listLJJZZIII);
                    }
                    List<GroupMemberFansValueTagModel> listLJJLJLI = groupMemberTagPageModel2.LJJLJLI();
                    if (listLJJLJLI != null) {
                        arrayList.addAll(listLJJLJLI);
                    }
                    list2.addAll(arrayList);
                    if (j == 0) {
                        this.getClass();
                        if (groupMemberTagPageModel2.LJJLIIIJLLLLLLLZ() != null) {
                            C375730EhU c375730EhU = new C375730EhU();
                            c375730EhU.LIZJ(groupMemberTagPageModel2.LJJLIIIJLLLLLLLZ());
                            c375730EhU.LIZLLL(groupMemberTagPageModel2.LJJLL());
                            C1730320v1H.LIZJ(c375730EhU);
                        }
                        if (groupMemberTagPageModel2.LJJZ() != null) {
                            C1730350v1K c1730350v1K = new C1730350v1K();
                            c1730350v1K.LIZLLL(groupMemberTagPageModel2.LJJZ());
                            c1730350v1K.LIZJ(groupMemberTagPageModel2.LJJLIIJ());
                            C1730320v1H.LIZIZ = c1730350v1K;
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            c1754050vdYLJ.getClass();
                            c1754050vdYLJ.LIZIZ.storeString("group_club_setting_json", GsonUtil.LJIIJJI(c1730350v1K));
                        }
                        if (groupMemberTagPageModel2.LJJLJ() != null) {
                            C1730360v1L c1730360v1L = new C1730360v1L();
                            c1730360v1L.LIZIZ(groupMemberTagPageModel2.LJJLJ());
                            C1730320v1H.LIZJ = c1730360v1L;
                            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                            c1754050vdYLJ2.getClass();
                            c1754050vdYLJ2.LIZIZ.storeString("group_fans_value_setting_json", GsonUtil.LJIIJJI(c1730360v1L));
                        }
                        if (groupMemberTagPageModel2.LJLI() != null) {
                            C1730380v1N c1730380v1N = new C1730380v1N();
                            c1730380v1N.LIZIZ(groupMemberTagPageModel2.LJLI());
                            C1730320v1H.LIZLLL = c1730380v1N;
                            C1754050vdY c1754050vdYLJ3 = C1754050vdY.LJ();
                            c1754050vdYLJ3.getClass();
                            c1754050vdYLJ3.LIZIZ.storeString("purchase_res_setting_json", GsonUtil.LJIIJJI(c1730380v1N));
                        }
                    }
                    Integer hasMore = groupMemberTagPageModel2.getHasMore();
                    if (hasMore != null && hasMore.intValue() == 1) {
                        Long nextCursor = groupMemberTagPageModel2.getNextCursor();
                        if (nextCursor == null) {
                            function1.invoke(null);
                            return;
                        } else {
                            this.LJJI(str, str2, nextCursor.longValue(), z, z2, z3, z4, z5, z6, list, list2, function1);
                            return;
                        }
                    }
                    IMLog iMLog = IMLog.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        ((BaseMemberTagModel) it.next()).setUpdateTime(Long.valueOf(jCurrentTimeMillis2));
                    }
                    List<BaseMemberTagModel> listLJJIFFI = this.LJJIFFI(list2, true, true);
                    GroupMemberTagManager groupMemberTagManager = GroupMemberTagManager.LIZ;
                    String str3 = str;
                    String str4 = str2;
                    boolean z7 = z;
                    List<BaseMemberTagModel> list3 = list;
                    List<BaseMemberTagModel> list4 = list2;
                    groupMemberTagManager.getClass();
                    GroupMemberTagManager.LIZIZ(str3, str4, listLJJIFFI, list3, list4, z7);
                    if (z) {
                        GroupMemberTagComponent groupMemberTagComponent = this;
                        String str5 = groupMemberTagComponent.g;
                        groupMemberTagComponent.o = jCurrentTimeMillis2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setLastActiveTagUpdateTime(");
                        sb.append(str5);
                        sb.append("): ");
                        sb.append(jCurrentTimeMillis2);
                        IMLog.i(StringBuilderCache.release(sb));
                        Keva keva = C1754050vdY.LJ().LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("key_member_active_tag_last_update_time_2_");
                        sb2.append(str5);
                        keva.storeLong(StringBuilderCache.release(sb2), jCurrentTimeMillis2);
                    }
                    if (z2) {
                        GroupMemberTagComponent groupMemberTagComponent2 = this;
                        String str6 = groupMemberTagComponent2.g;
                        groupMemberTagComponent2.p = jCurrentTimeMillis2;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("setLastClubTagUpdateTime(");
                        sb3.append(str6);
                        sb3.append("): ");
                        sb3.append(jCurrentTimeMillis2);
                        IMLog.i(StringBuilderCache.release(sb3));
                        Keva keva2 = C1754050vdY.LJ().LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("key_member_club_tag_last_update_time_");
                        sb4.append(str6);
                        keva2.storeLong(StringBuilderCache.release(sb4), jCurrentTimeMillis2);
                    }
                    if (z4) {
                        GroupMemberTagComponent groupMemberTagComponent3 = this;
                        String str7 = groupMemberTagComponent3.g;
                        groupMemberTagComponent3.q = jCurrentTimeMillis2;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("updateFansValueTagTime(");
                        sb5.append(str7);
                        sb5.append("): ");
                        sb5.append(jCurrentTimeMillis2);
                        IMLog.i(StringBuilderCache.release(sb5));
                        Keva keva3 = C1754050vdY.LJ().LIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("key_member_fans_value_tag_last_update_time_");
                        sb6.append(str7);
                        keva3.storeLong(StringBuilderCache.release(sb6), jCurrentTimeMillis2);
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("costTime: ");
                    sb7.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
                    IMLog.LIZ(StringBuilderCache.release(sb7));
                    function1.invoke(list2);
                    return;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("process ");
                if (groupMemberTagPageModel2 != null) {
                    numValueOf4 = Integer.valueOf(groupMemberTagPageModel2.status_code);
                } else {
                    numValueOf4 = null;
                }
                sb8.append(numValueOf4);
                IMLog.i(StringBuilderCache.release(sb8));
                function1.invoke(null);
            }
        }, null);
    }
}
