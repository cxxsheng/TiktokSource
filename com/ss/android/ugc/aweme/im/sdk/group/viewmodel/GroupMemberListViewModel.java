package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import X.AbstractC397190Fb0;
import X.C0FQE;
import X.C0K4F;
import X.C1723450uqC;
import X.C1749290vVs;
import X.C1750380vXd;
import X.C1831510xeU;
import X.C375840Ehf;
import X.InterfaceC375780EhZ;
import Y.ACallableS4S1100000_8;
import Y.AContinuationS660S0100000_8;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.model.FansGroupBadMemberResponse;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.sdk.group.utils.MemberListUtil;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public class GroupMemberListViewModel extends AbstractC397190Fb0<Object> {
    public int A;
    public Conversation B;
    public int C;
    public int D;

    /* renamed from: t, reason: collision with root package name */
    public String f10742t;
    public Long u;
    public BaseImComponent v;
    public int y;
    public int z;
    public List<? extends IMContact> w = CollectionsKt__CollectionsKt.emptyList();
    public List<? extends IMContact> x = CollectionsKt__CollectionsKt.emptyList();
    public final Set<String> E = new LinkedHashSet();
    public final Lazy F = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(227));

    public final void zl1() {
        String str = this.f10742t;
        if (str == null) {
            return;
        }
        if (ConversationExtKt.LLJLLIL(C1723450uqC.LIZ().LJII(str))) {
            Lazy lazy = GroupMemberTagManager.LIZ;
            C1749290vVs c1749290vVs = new C1749290vVs();
            c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.DB);
            c1749290vVs.LIZ(str);
            c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.MEMBER);
            c1749290vVs.LIZ.LJIILIIL = true;
            InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: X.0EhW
                @Override // X.InterfaceC375780EhZ
                public final void LIZ(C375840Ehf result) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(result, "result");
                    GroupMemberListViewModel groupMemberListViewModel = this.LIZ;
                    if (groupMemberListViewModel.f == 15) {
                        z = true;
                    } else {
                        z = false;
                    }
                    List listCl1 = GroupMemberListViewModel.Cl1(groupMemberListViewModel, result.LIZ, z);
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(listCl1);
                    GroupMemberListViewModel groupMemberListViewModel2 = this.LIZ;
                    if (groupMemberListViewModel2.f == 15) {
                        groupMemberListViewModel2.g.postValue(GroupMemberListViewModel.Bl1(arrayList));
                    } else {
                        groupMemberListViewModel2.g.postValue(arrayList);
                    }
                }
            };
            GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
            groupMemberTagRequestParams.LJIIIZ = interfaceC375780EhZ;
            GroupMemberTagManager.LIZ(groupMemberTagRequestParams);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupMemberListViewModel$initShowMemberList$2(this, str, null), 2, null);
    }

    @Override // X.AbstractC397190Fb0
    public void refresh() {
        Conversation conversationLJII;
        System.currentTimeMillis();
        int i = this.f;
        if (i != 9) {
            if (i != 10) {
                if (i != 18) {
                    if (i != 19) {
                        if (i != 26) {
                            if (i != 35) {
                                if (i != 44) {
                                    if (i != 58) {
                                        if (i != 60) {
                                            switch (i) {
                                                case 13:
                                                    String str = this.f10742t;
                                                    if (str != null) {
                                                        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                                                        GroupMemberManager.LJIILIIL(str, new ALambdaS892S0100000_8(this, 263), true);
                                                        break;
                                                    }
                                                    break;
                                                case 14:
                                                    if (ConversationExtKt.LIZLLL(this.B)) {
                                                        IMLog.i("GroupMemberListVM", "initShowMemberListWithActiveTag");
                                                        Al1(14);
                                                        break;
                                                    } else {
                                                        zl1();
                                                        break;
                                                    }
                                                case 15:
                                                    if (ConversationExtKt.LIZLLL(this.B)) {
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("prePageType ");
                                                        sb.append(this.D);
                                                        IMLog.i("GroupMemberListVM", StringBuilderCache.release(sb));
                                                        String str2 = this.f10742t;
                                                        if (str2 != null) {
                                                            GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                                                            GroupMemberManager.LJIILIIL(str2, new ALambdaS892S0100000_8(this, 266), true);
                                                            break;
                                                        }
                                                    } else {
                                                        zl1();
                                                        break;
                                                    }
                                                    break;
                                            }
                                            return;
                                        }
                                        IMLog.i("initTransferableMemberList");
                                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.f10742t);
                                        if (conversationLJII2 == null) {
                                            return;
                                        }
                                        this.B = conversationLJII2;
                                        GroupMemberManager groupMemberManager3 = GroupMemberManager.LIZ;
                                        String str3 = this.f10742t;
                                        if (str3 == null) {
                                            return;
                                        }
                                        GroupMemberManager.LJIILIIL(str3, new ALambdaS892S0100000_8(this, 270), true);
                                        return;
                                    }
                                    IMLog.i("initTransferableMemberList");
                                    String str4 = this.f10742t;
                                    if (str4 == null) {
                                        return;
                                    }
                                    GroupMemberManager groupMemberManager4 = GroupMemberManager.LIZ;
                                    GroupMemberManager.LJIILIIL(str4, new ALambdaS892S0100000_8(this, 271), true);
                                    return;
                                }
                                String str5 = this.f10742t;
                                if (str5 == null) {
                                    return;
                                }
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupMemberListViewModel$initShowMemberListSortWithRelation$1(this, str5, null), 2, null);
                                return;
                            }
                            IMLog.i("initDangerMemberList");
                            Long l = this.u;
                            if (l == null) {
                                return;
                            }
                            long jLongValue = l.longValue();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(2);
                            C1831510xeU.LIZJ(C1750380vXd.LIZ.getGroupBadMemberList(jLongValue, C0K4F.LIZJ(arrayList)), new ApiObserver<FansGroupBadMemberResponse>() { // from class: X.0FdY
                                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                                public final void onError(Throwable e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    super.onError(e);
                                }

                                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                                public final void LIZJ(FansGroupBadMemberResponse fansGroupBadMemberResponse) {
                                    FansGroupBadMemberResponse fansGroupBadMemberResponse2 = fansGroupBadMemberResponse;
                                    if (fansGroupBadMemberResponse2 != null && fansGroupBadMemberResponse2.status_code == 0) {
                                        ArrayList arrayList2 = new ArrayList();
                                        List<C20431414qL> listLJJLIIIJLLLLLLLZ = fansGroupBadMemberResponse2.LJJLIIIJLLLLLLLZ();
                                        if (listLJJLIIIJLLLLLLLZ != null) {
                                            Iterator<T> it = listLJJLIIIJLLLLLLLZ.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(((C20431414qL) it.next()).LIZ());
                                            }
                                        }
                                        this.d.g.postValue(arrayList2);
                                    }
                                }
                            }, null);
                            return;
                        }
                        IMLog.i("initSilentMemberList");
                        String str6 = this.f10742t;
                        if (str6 == null || (conversationLJII = C1723450uqC.LIZ().LJII(str6)) == null) {
                            return;
                        }
                        this.B = conversationLJII;
                        GroupMemberManager groupMemberManager5 = GroupMemberManager.LIZ;
                        GroupMemberManager.LJIILIIL(str6, new ALambdaS892S0100000_8(this, 269), true);
                        return;
                    }
                    IMLog.i("GroupMemberListVM", "initMemberInActive()");
                    yl1(14, new ALambdaS892S0100000_8(this, 264), true);
                    return;
                }
                IMLog.i("GroupMemberListVM", "initShowMemberListSortByActiveStatus()");
                if (this.f10742t == null) {
                    return;
                }
                yl1(14, new ALambdaS892S0100000_8(this, 267), true);
                return;
            }
            String str7 = this.f10742t;
            if (str7 == null) {
                return;
            }
            GroupMemberManager groupMemberManager6 = GroupMemberManager.LIZ;
            GroupMemberManager.LJFF(str7, new ALambdaS892S0100000_8(this, 265));
            return;
        }
        String str8 = this.f10742t;
        if (str8 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        GroupMemberManager groupMemberManager7 = GroupMemberManager.LIZ;
        GroupMemberManager.LJIILIIL(str8, new ALambdaS481S0200000_8(arrayList2, (ArrayList<IMMember>) this, (GroupMemberListViewModel) 90), true);
    }

    public final void Al1(int i) {
        if (this.f10742t != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initShowMemberListWithActiveTag currentType ");
            sb.append(this.f);
            IMLog.i("GroupMemberListVM", StringBuilderCache.release(sb));
            yl1(i, new ALambdaS892S0100000_8(this, 268), false);
        }
    }

    public static List Bl1(List list) {
        Object next;
        Member member;
        Member member2;
        Member member3;
        Member member4;
        IMUser iMUserFromUser = IMUser.Companion.fromUser(C0FQE.LIZIZ());
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(iMUserFromUser.getUid(), ((IMContact) next).getUidS())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IMMember iMMember = (IMMember) next;
        if (iMMember != null) {
            Member member5 = iMMember.getMember();
            if (member5 != null && member5.getRole() == GroupRole.OWNER.getValue()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    IMMember iMMember2 = (IMMember) obj;
                    if ((iMMember2.getMember() != null && ((member4 = iMMember2.getMember()) == null || member4.getRole() != GroupRole.OWNER.getValue())) || (iMMember2.getMember() == null && iMMember2.isAI())) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            Member member6 = iMMember.getMember();
            if ((member6 != null && member6.getRole() == GroupRole.MANAGER.getValue()) || ((member = iMMember.getMember()) != null && member.getRole() == GroupRole.ORDINARY.getValue())) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    IMMember iMMember3 = (IMMember) obj2;
                    if ((iMMember3.getMember() != null && (((member2 = iMMember3.getMember()) == null || member2.getRole() != GroupRole.OWNER.getValue()) && ((member3 = iMMember3.getMember()) == null || member3.getRole() != GroupRole.MANAGER.getValue()))) || (iMMember3.getMember() == null && iMMember3.isAI())) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            }
        }
        return list;
    }

    @Override // X.AbstractC397190Fb0
    public void search(String str) {
        IMContact iMContact;
        List<IMContact> value;
        if (str != null) {
            this.n.postValue(str);
            if (this.g.getValue() != null && (!r0.isEmpty())) {
                List<IMContact> value2 = this.g.getValue();
                IMContact iMContact2 = null;
                if (value2 != null) {
                    iMContact = value2.get(0);
                } else {
                    iMContact = null;
                }
                if (iMContact instanceof IMUser) {
                    List<IMContact> value3 = this.g.getValue();
                    if (value3 != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value3, 10));
                        for (IMContact iMContact3 : value3) {
                            Intrinsics.checkNotNull(iMContact3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                            arrayList.add(iMContact3);
                        }
                        ImTask.callInBackground("GroupMemberListViewModel_search", new ACallableS4S1100000_8(arrayList, str, 3)).continueWith(new AContinuationS660S0100000_8(this, 4));
                        return;
                    }
                    return;
                }
                List<IMContact> value4 = this.g.getValue();
                if (value4 != null) {
                    iMContact2 = value4.get(0);
                }
                if ((iMContact2 instanceof IMMember) && (value = this.g.getValue()) != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                    for (IMContact iMContact4 : value) {
                        Intrinsics.checkNotNull(iMContact4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                        IMMember iMMember = (IMMember) iMContact4;
                        iMMember.setRelationListItemTypeWhenSearch(0);
                        arrayList2.add(iMMember);
                    }
                    ImTask.callInBackground("GroupMemberListViewModel_search", new ACallableS4S1100000_8(arrayList2, str, 4)).continueWith(new AContinuationS660S0100000_8(this, 5));
                    return;
                }
                return;
            }
            return;
        }
        this.n.postValue("");
        this.i.postValue(CollectionsKt__CollectionsKt.emptyList());
    }

    public final Object xl1(String conversationId, Continuation<? super List<? extends IMMember>> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        ALambdaS481S0200000_8 aLambdaS481S0200000_8 = new ALambdaS481S0200000_8(this, (GroupMemberListViewModel) safeContinuation, (Continuation<? super List<? extends IMMember>>) 89);
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        GroupMemberManager.LJIILIIL(conversationId, aLambdaS481S0200000_8, true);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void yl1(final int i, final Function1 function1, final boolean z) {
        final String str = this.f10742t;
        if (str == null) {
            return;
        }
        if (ConversationExtKt.LLJLLIL(C1723450uqC.LIZ().LJII(this.f10742t))) {
            Lazy lazy = GroupMemberTagManager.LIZ;
            C1749290vVs c1749290vVs = new C1749290vVs();
            c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.DB);
            c1749290vVs.LIZ(str);
            c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.MEMBER);
            InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel$getGroupMemberListData$1
                @Override // X.InterfaceC375780EhZ
                public final void LIZ(C375840Ehf result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        MemberListUtil.LIZ(str, result.LIZ, new ALambdaS533S0200000_8((Function1) function1, (Function1<? super List<? extends IMMember>, Unit>) result, (C375840Ehf) 43));
                    } else {
                        function1.invoke(result.LIZ);
                    }
                }
            };
            GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
            groupMemberTagRequestParams.LJIIIZ = interfaceC375780EhZ;
            GroupMemberTagManager.LIZ(groupMemberTagRequestParams);
            return;
        }
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        GroupMemberManager.LJIILIIL(str, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel$getGroupMemberListData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list) {
                BaseImComponent baseImComponentLJIILJJIL;
                GroupMemberListViewModel groupMemberListViewModel = this.this$0;
                groupMemberListViewModel.getClass();
                BaseImComponent baseImComponent = groupMemberListViewModel.v;
                if (baseImComponent != null) {
                    baseImComponentLJIILJJIL = baseImComponent.LJIILJJIL(GroupMemberTagComponent2.class);
                } else {
                    baseImComponentLJIILJJIL = null;
                }
                GroupMemberTagComponent2 groupMemberTagComponent2 = (GroupMemberTagComponent2) baseImComponentLJIILJJIL;
                if (groupMemberTagComponent2 != null) {
                    String str2 = str;
                    int i2 = i;
                    final Function1<List<? extends IMMember>, Unit> function12 = function1;
                    groupMemberTagComponent2.LJJ(str2, false, i2, new Function2<List<? extends IMMember>, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel$getGroupMemberListData$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list2, String str3) {
                            function12.invoke(list2);
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }, true);
    }

    public static List Cl1(GroupMemberListViewModel groupMemberListViewModel, List list, boolean z) {
        LinkedHashMap linkedHashMap;
        Integer numValueOf;
        int i;
        groupMemberListViewModel.getClass();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((IMContact) it.next()).setType(-1);
            }
        }
        if (list != null) {
            linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                IMMember iMMember = (IMMember) obj;
                Member member = iMMember.getMember();
                if (member != null && member.getRole() == GroupRole.OWNER.getValue() && z) {
                    i = -1;
                } else {
                    Member member2 = iMMember.getMember();
                    if (member2 != null && member2.getRole() == GroupRole.ORDINARY.getValue()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                }
                Integer numValueOf2 = Integer.valueOf(i);
                Object arrayList = linkedHashMap.get(numValueOf2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(numValueOf2, arrayList);
                }
                ((List) arrayList).add(obj);
            }
        } else {
            linkedHashMap = null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (linkedHashMap != null) {
            List list2 = (List) linkedHashMap.get(0);
            if (list2 != null) {
                int size = list2.size();
                for (int i2 = 1; i2 < size; i2++) {
                    ((IMContact) list2.get(i2)).setType(-1);
                }
                MemberListUtil.LIZIZ(15, list2, arrayList2, false);
            }
            List list3 = (List) linkedHashMap.get(1);
            if (list3 != null) {
                MemberListUtil.LIZIZ(16, list3, arrayList2, false);
            }
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size2; i6++) {
            Member member3 = ((IMMember) arrayList2.get(i6)).getMember();
            if (member3 != null) {
                numValueOf = Integer.valueOf(member3.getRole());
            } else {
                numValueOf = null;
            }
            int value = GroupRole.OWNER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value) {
                i3++;
            } else {
                int value2 = GroupRole.MANAGER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value2) {
                    i4++;
                } else {
                    i5++;
                }
            }
        }
        groupMemberListViewModel.y = i3;
        groupMemberListViewModel.z = i4;
        groupMemberListViewModel.A = i5;
        return arrayList2;
    }
}
