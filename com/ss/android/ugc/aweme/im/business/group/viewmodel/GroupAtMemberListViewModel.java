package com.ss.android.ugc.aweme.im.business.group.viewmodel;

import X.AbstractC375870Ehi;
import X.C387380F0r;
import X.InterfaceC371120Ea3;
import X.InterfaceC375860Ehh;
import Y.ACallableS106S0200000_8;
import Y.ACallableS4S1100000_8;
import Y.AComparatorS793S0100000_8;
import Y.AContinuationS660S0100000_8;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupEnableAssistantAI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupSupportAiSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class GroupAtMemberListViewModel extends AbstractC375870Ehi {
    public InterfaceC375860Ehh A;
    public long B;
    public long C;
    public final Lazy D = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS839S0100000_8(this, 167));
    public final AComparatorS793S0100000_8 E = new AComparatorS793S0100000_8(this, 14);
    public int v;
    public Boolean w;
    public String x;
    public List<Long> y;
    public int z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GroupAtType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GroupAtType[] $VALUES;
        public static final GroupAtType AI;
        public static final GroupAtType AI_DOUBLE;
        public static final GroupAtType AI_DOUBLE_MANGO;
        public static final GroupAtType AI_SATISFY_ROLE;
        public static final GroupAtType DEFAULT;
        public final int value;

        public static EnumEntries<GroupAtType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static GroupAtType[] values() {
            return (GroupAtType[]) $VALUES.clone();
        }

        static {
            GroupAtType groupAtType = new GroupAtType("DEFAULT", 0, 0);
            DEFAULT = groupAtType;
            GroupAtType groupAtType2 = new GroupAtType("AI", 1, 1);
            AI = groupAtType2;
            GroupAtType groupAtType3 = new GroupAtType("AI_DOUBLE", 2, 2);
            AI_DOUBLE = groupAtType3;
            GroupAtType groupAtType4 = new GroupAtType("AI_DOUBLE_MANGO", 3, 3);
            AI_DOUBLE_MANGO = groupAtType4;
            GroupAtType groupAtType5 = new GroupAtType("AI_SATISFY_ROLE", 4, 4);
            AI_SATISFY_ROLE = groupAtType5;
            GroupAtType[] groupAtTypeArr = {groupAtType, groupAtType2, groupAtType3, groupAtType4, groupAtType5};
            $VALUES = groupAtTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(groupAtTypeArr);
        }

        public static GroupAtType valueOf(String str) {
            return (GroupAtType) Enum.valueOf(GroupAtType.class, str);
        }

        public GroupAtType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.AbstractC375870Ehi
    public final void yl1() {
        InterfaceC375860Ehh interfaceC375860Ehh = this.A;
        if (interfaceC375860Ehh != null) {
            interfaceC375860Ehh.LIZIZ();
        }
    }

    @Override // X.AbstractC375870Ehi
    public final void zl1() {
        InterfaceC375860Ehh interfaceC375860Ehh = this.A;
        if (interfaceC375860Ehh != null) {
            interfaceC375860Ehh.LIZ();
        }
    }

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        this.B = System.currentTimeMillis();
        Al1(new ALambdaS892S0100000_8(this, 189));
    }

    public final Object Cl1(Continuation<? super List<? extends IMMember>> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ConversationExtKt.LJJII(xl1(), Boolean.FALSE, new ALambdaS892S0100000_8((Continuation) safeContinuation, 188));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
        List<IMContact> value = this.g.getValue();
        if (value != null && !value.isEmpty() && this.z == this.v) {
            Dl1(str, null);
        } else {
            if (xl1() == null) {
                return;
            }
            Al1(new ALambdaS134S1100000_8(this, str, 5));
        }
    }

    public final void Al1(Function1<? super List<? extends IMMember>, Unit> function1) {
        if (IMGroupEnableAssistantAI.LIZ() && this.v == GroupAtType.AI_SATISFY_ROLE.getValue()) {
            ConversationExtKt.LJJII(xl1(), Boolean.FALSE, new ALambdaS481S0200000_8((Function1) function1, (Function1<? super List<? extends IMMember>, Unit>) this, (GroupAtMemberListViewModel) 60));
            return;
        }
        ImGroupSupportAiSetting imGroupSupportAiSetting = ImGroupSupportAiSetting.INSTANCE;
        if (imGroupSupportAiSetting.isEnable() && this.v == GroupAtType.AI.getValue()) {
            ConversationExtKt.LJJII(xl1(), Boolean.FALSE, new ALambdaS892S0100000_8(function1, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 187));
        } else {
            if (imGroupSupportAiSetting.isEnable() && (this.v == GroupAtType.AI_DOUBLE.getValue() || this.v == GroupAtType.AI_DOUBLE_MANGO.getValue())) {
                ConversationExtKt.LJJII(xl1(), Boolean.FALSE, new ALambdaS481S0200000_8(this, (GroupAtMemberListViewModel) function1, (Function1<? super List<? extends IMMember>, Unit>) 59));
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupAtMemberListViewModel$getAllShowMemberListData$3(this, function1, null), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Bl1(long r7, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$getChatBotMember$1
            if (r0 == 0) goto L71
            r4 = r9
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$getChatBotMember$1 r4 = (com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$getChatBotMember$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L71
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L63
            if (r1 != r0) goto L79
            long r7 = r4.J$0
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            java.util.List r3 = (java.util.List) r3
            r5 = 0
            if (r3 == 0) goto L78
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L32:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r0 = (com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember) r0
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getImUser()
            if (r0 == 0) goto L61
            java.util.List r1 = r0.getRoleIds()
            if (r1 == 0) goto L61
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
            boolean r0 = r1.contains(r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L57:
            boolean r0 = X.C098S.LIZIZ(r0)
            if (r0 == 0) goto L32
            r4.add(r2)
            goto L32
        L61:
            r0 = r5
            goto L57
        L63:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.J$0 = r7
            r4.label = r0
            java.lang.Object r3 = r6.Cl1(r4)
            if (r3 != r2) goto L24
            return r2
        L71:
            com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$getChatBotMember$1 r4 = new com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel$getChatBotMember$1
            r4.<init>(r6, r9)
            goto L12
        L77:
            return r4
        L78:
            return r5
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel.Bl1(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Dl1(String str, List<? extends IMMember> list) {
        IMContact iMContact;
        List<IMContact> value;
        if (str != null) {
            this.n.setValue(str);
            if (list != null && (!list.isEmpty())) {
                ImTask.callInBackground("GroupAtType_searchMemberList", new ACallableS106S0200000_8(list, this, 1)).continueWith(new AContinuationS660S0100000_8(this, 2));
                return;
            }
            if (this.g.getValue() == null || !(!r0.isEmpty())) {
                return;
            }
            List<IMContact> value2 = this.g.getValue();
            IMContact iMContact2 = null;
            if (value2 != null) {
                iMContact = value2.get(0);
            } else {
                iMContact = null;
            }
            if (iMContact instanceof IMUser) {
                List<IMContact> value3 = this.g.getValue();
                if (value3 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value3, 10));
                for (IMContact iMContact3 : value3) {
                    Intrinsics.checkNotNull(iMContact3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                    arrayList.add(iMContact3);
                }
                ImTask.callInBackground("GroupAtType_realSearch", new ACallableS4S1100000_8(arrayList, str, 1)).continueWith(new AContinuationS660S0100000_8(this, 1));
                return;
            }
            List<IMContact> value4 = this.g.getValue();
            if (value4 != null) {
                iMContact2 = value4.get(0);
            }
            if (!(iMContact2 instanceof IMMember) || (value = this.g.getValue()) == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (IMContact iMContact4 : value) {
                Intrinsics.checkNotNull(iMContact4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                arrayList2.add(iMContact4);
            }
            ImTask.callInBackground("GroupAtType_searchMemberList", new ACallableS106S0200000_8(arrayList2, this, 1)).continueWith(new AContinuationS660S0100000_8(this, 2));
            return;
        }
        this.n.postValue("");
        this.i.postValue(CollectionsKt__CollectionsKt.emptyList());
    }
}
