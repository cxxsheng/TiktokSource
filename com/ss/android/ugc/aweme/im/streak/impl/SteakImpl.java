package com.ss.android.ugc.aweme.im.streak.impl;

import X.C14R5;
import X.C15N6;
import X.C15NB;
import X.C15NF;
import X.C15NJ;
import X.C15NK;
import X.C15NL;
import X.C15NN;
import X.C15NR;
import X.C15NS;
import X.C1705700uNZ;
import X.C1723450uqC;
import X.C1737530vCu;
import X.C1747730vTM;
import X.C1747750vTO;
import X.C1747820vTV;
import X.C1748600vUl;
import X.C1754050vdY;
import X.C1849310y7C;
import X.C20430214q9;
import X.C20433414qf;
import X.C505240Jkt;
import X.C792960Uwt;
import X.C964840b6d;
import X.C967750bBK;
import X.InterfaceC1726040uuN;
import X.InterfaceC1730110v0w;
import X.InterfaceC1754980vf3;
import X.InterfaceC1755010vf6;
import X.InterfaceC1860930yPw;
import X.InterfaceC1861020yQ5;
import X.InterfaceC1862970yTE;
import X.InterfaceC555310LjS;
import X.InterfaceC581370MkO;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.collection.RenamedLruCache;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.fund.transfer.model.GroupSplitBillInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContinuesChatReportSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.api.StreakApi;
import com.ss.android.ugc.aweme.im.streak.chatsetting.ConsecutiveChatStreakIntroduceBlock;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.datasource.StreakFakeNewDataSource;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI;
import com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeControl;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakSceneRefreshEveryMoment;
import com.ss.android.ugc.aweme.im.streak.settings.StreakIconSetting;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS15S2300000_42;
import kotlin.jvm.internal.ALambdaS2S1600000_31;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes38.dex */
public final class SteakImpl implements StreakApi {
    public static volatile SteakImpl LIZ;

    public static SteakImpl LJJIZ() {
        if (LIZ == null) {
            synchronized (SteakImpl.class) {
                if (LIZ == null) {
                    LIZ = new SteakImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final LiveData<C1705700uNZ> LJJII() {
        return C1747730vTM.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1861020yQ5 LJIILLIIL() {
        return new StreakLabelUI();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1754980vf3 LJIL() {
        return new ConsecutiveChatStreakIntroduceBlock();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC581370MkO LJIIIZ() {
        return (InterfaceC581370MkO) StreakServiceProvider.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1860930yPw LJIIJJI() {
        Lazy lazy = StreakServiceProvider.LIZ;
        return (InterfaceC1860930yPw) StreakServiceProvider.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1730110v0w LJIILIIL() {
        Lazy lazy = StreakServiceProvider.LIZ;
        return (InterfaceC1730110v0w) StreakServiceProvider.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1726040uuN LJIJJLI() {
        Lazy lazy = StreakServiceProvider.LIZ;
        return (InterfaceC1726040uuN) StreakServiceProvider.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC555310LjS LJJIII() {
        Lazy lazy = StreakServiceProvider.LIZ;
        return (InterfaceC555310LjS) StreakServiceProvider.LJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1755010vf6 LJJIIJZLJL() {
        Lazy lazy = StreakServiceProvider.LIZ;
        return (InterfaceC1755010vf6) StreakServiceProvider.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final InterfaceC1862970yTE LJJIIZ() {
        Lazy lazy = StreakServiceProvider.LIZ;
        return (InterfaceC1862970yTE) StreakServiceProvider.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LIZIZ() {
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        C1748600vUl.LJFF(c1748600vUl, "StreakDataRepository subscribe", null, 6);
        C15NN c15nn = C15NN.LIZ;
        C1748600vUl.LJFF(c1748600vUl, "StreakExtDataSource subscribe", null, 6);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C20430214q9 c20430214q9 = C15NN.LIZLLL;
        c20433414qfLIZ.LJJI(c20430214q9);
        C1723450uqC.LIZ().LIZ(c20430214q9);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LIZ() {
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        C1748600vUl.LJFF(c1748600vUl, "StreakDataRepository unSubscribe", null, 6);
        StreakDataRepository.LIZ.clear();
        StreakDataRepository.LIZJ().evictAll();
        C15NN c15nn = C15NN.LIZ;
        C1748600vUl.LJFF(c1748600vUl, "StreakExtDataSource unSubscribe", null, 6);
        C1723450uqC.LIZ().LJJI(C15NN.LIZLLL);
        if (((C792960Uwt) ConsecutiveChatFakeControl.LIZIZ.getValue()).LIZIZ()) {
            StreakFakeNewDataSource.LIZ.getClass();
            C15NJ.LIZIZ.LIZ.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final List<Conversation> LJ() {
        StreakDataRepository.LJIIIZ();
        Map mapSnapshot = ((RenamedLruCache) StreakDataRepository.LIZJ.getValue()).snapshot();
        ArrayList arrayList = new ArrayList();
        Iterator it = mapSnapshot.entrySet().iterator();
        while (it.hasNext()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((C15N6) ((Map.Entry) it.next()).getValue()).LIZ.h);
            if (conversationLJII != null) {
                arrayList.add(conversationLJII);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final List<Conversation> LJJIJIIJIL() {
        StreakDataRepository.LJIIIZ();
        Map mapSnapshot = ((RenamedLruCache) StreakDataRepository.LIZLLL.getValue()).snapshot();
        ArrayList arrayList = new ArrayList();
        Iterator it = mapSnapshot.entrySet().iterator();
        while (it.hasNext()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((C15N6) ((Map.Entry) it.next()).getValue()).LIZ.h);
            if (conversationLJII != null) {
                arrayList.add(conversationLJII);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final StreakState LJIJJ(String str) {
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        if (str == null) {
            str = "";
        }
        StreakState streakStateLJI = StreakDataRepository.LJI(str);
        if (streakStateLJI == null) {
            return StreakState.LIGHT_DOWN;
        }
        return streakStateLJI;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIIZI(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        C1748600vUl.LJFF(C1748600vUl.LIZ, info, null, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJ(C15NS params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C15NR.LIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final String LIZJ(String str) {
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        if (str == null) {
            str = "";
        }
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL != null) {
            return c15nbLIZLLL.c;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final int LJIIIIZZ(String str) {
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        if (str == null) {
            str = "";
        }
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL != null) {
            return c15nbLIZLLL.b;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void preload(List<? extends Conversation> conversationList) {
        Intrinsics.checkNotNullParameter(conversationList, "conversationList");
        if (conversationList.isEmpty()) {
            return;
        }
        IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new AnonymousClass1(CollectionsKt___CollectionsKt.toList(conversationList), null));
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final boolean LJIILJJIL(String str) {
        long jLIZIZ;
        C15NK c15nk;
        C14R5 c14r5;
        C15NK c15nk2;
        C14R5 c14r52;
        long jLIZJ = C1737530vCu.LIZJ();
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL != null && (c15nk2 = c15nbLIZLLL.k) != null && (c14r52 = c15nk2.LIZ) != null) {
            jLIZIZ = c14r52.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        C15NB c15nbLIZLLL2 = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL2 == null || (c15nk = c15nbLIZLLL2.k) == null || (c14r5 = c15nk.LIZ) == null || c14r5.LIZJ() != 1 || jLIZJ >= jLIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final List<String> LJIIZILJ(String str) {
        C15NK c15nk;
        C14R5 c14r5;
        Map<String, C1747750vTO> mapLIZ;
        ArrayList arrayList = null;
        if (str == null) {
            return null;
        }
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL != null && (c15nk = c15nbLIZLLL.k) != null && (c14r5 = c15nk.LIZ) != null && (mapLIZ = c14r5.LIZ()) != null) {
            arrayList = new ArrayList(mapLIZ.size());
            Iterator<Map.Entry<String, C1747750vTO>> it = mapLIZ.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey());
            }
        }
        return arrayList;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.impl.SteakImpl$preload$1", f = "SteakImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.streak.impl.SteakImpl$preload$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Conversation> $copyConversations;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends Conversation> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$copyConversations = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$copyConversations, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                StringBuilder sb = new StringBuilder("preload: ");
                List<Conversation> list = this.$copyConversations;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Conversation) it.next()).getConversationId());
                }
                sb.append(arrayList);
                C1748600vUl.LJFF(c1748600vUl, sb.toString(), null, 6);
                for (Conversation conversation : this.$copyConversations) {
                    ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
                    String conversationId = conversation.getConversationId();
                    if (conversationId == null) {
                        conversationId = "";
                    }
                    StreakDataRepository.LJ(conversationId, AFLambdaS367S0000000_13.get$arr$(168));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final String LJI(Conversation conversation) {
        C967750bBK c967750bBKLIZJ;
        String strLIZ = null;
        if (conversation == null || (c967750bBKLIZJ = ImPetElfFireConfig.LIZ().LIZJ()) == null || c967750bBKLIZJ.LIZ() == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        C967750bBK c967750bBKLIZJ2 = ImPetElfFireConfig.LIZ().LIZJ();
        if (c967750bBKLIZJ2 != null) {
            strLIZ = c967750bBKLIZJ2.LIZ();
        }
        sb.append(strLIZ);
        sb.append("&conversation_short_id=");
        sb.append(Long.valueOf(conversation.getConversationShortId()));
        sb.append("&conversation_id=");
        String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        sb.append(conversationId);
        sb.append("&enter_method=");
        sb.append("ai_pet_elf_notice");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("&enter_from=");
        sb2.append("chat");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final Pair<Integer, Integer> LJIJI(String str) {
        int i;
        String strLIZ;
        int i2 = 0;
        if (str == null) {
            return new Pair<>(0, 0);
        }
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(str);
        if (c15nbLIZLLL == null) {
            return new Pair<>(0, 0);
        }
        StreakState streakState = c15nbLIZLLL.a;
        if (streakState == StreakState.LIGHT) {
            i = 1;
        } else if (streakState != StreakState.GRAY && streakState != StreakState.RECOVER) {
            i = 0;
        } else {
            i = 2;
        }
        C1747820vTV c1747820vTV = c15nbLIZLLL.i;
        if (c1747820vTV != null && (strLIZ = c1747820vTV.LIZ()) != null && !Intrinsics.areEqual(strLIZ, "0")) {
            i2 = 1;
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIIJ(String conversationId) {
        if (IMStreakSceneRefreshEveryMoment.LIZ("inner_push") && conversationId != null && conversationId.length() != 0) {
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            ConcurrentHashSet<C15NF> concurrentHashSet = StreakDataRepository.LIZ.get(conversationId);
            if (concurrentHashSet != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<C15NF> it = concurrentHashSet.iterator();
                while (it.hasNext()) {
                    C15NF next = it.next();
                    if (next instanceof C15NL) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    ConcurrentHashSet<C15NF> concurrentHashSet2 = StreakDataRepository.LIZ.get(conversationId);
                    if (concurrentHashSet2 != null) {
                        concurrentHashSet2.remove(next2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f A[PHI: r4
      0x004f: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:21:0x004d, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[PHI: r4
      0x0065: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:21:0x004d, B:23:0x0053, B:25:0x0059, B:27:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068 A[PHI: r3 r4
      0x0068: PHI (r3v5 java.lang.String) = (r3v3 java.lang.String), (r3v7 java.lang.String) binds: [B:29:0x0066, B:27:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:29:0x0066, B:27:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.15N1, X.15N2] */
    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIJ(com.bytedance.im.core.model.Conversation r8) {
        /*
            r7 = this;
            java.util.Map<java.lang.String, java.lang.Long> r0 = X.C505240Jkt.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImContinuesChatReportSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = 0
            if (r0 == 0) goto La4
            if (r8 == 0) goto La4
            java.lang.String r1 = r8.getConversationId()
            if (r1 == 0) goto La4
            java.util.Map<java.lang.String, java.lang.Long> r0 = X.C505240Jkt.LIZ
            java.lang.Object r0 = r0.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto La5
            long r3 = r0.longValue()
        L27:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r0
            long r1 = X.C1737530vCu.LIZIZ()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto La4
            java.lang.String r6 = ""
            if (r8 == 0) goto L4c
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r8.getCoreInfo()
            if (r0 == 0) goto L4c
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L4c
            java.lang.String r0 = "a:consecutive_chat"
            java.lang.Object r4 = r1.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L4f
        L4c:
            r4 = r6
            if (r8 == 0) goto L65
        L4f:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r8.getCoreInfo()
            if (r0 == 0) goto L65
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L65
            java.lang.String r0 = "a:consecutive_level"
            java.lang.Object r3 = r1.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L68
        L65:
            r3 = r6
            if (r8 == 0) goto L7f
        L68:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r8.getCoreInfo()
            if (r0 == 0) goto L7f
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L7f
            java.lang.String r0 = "a:consecutive_chat_data"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7f
            r6 = r0
        L7f:
            X.15N2 r2 = new X.15N2
            r2.<init>()
            r2.LIZJ(r4)
            r2.LIZIZ(r3)
            r2.LIZ(r6)
            if (r8 == 0) goto L9d
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r8.getCoreInfo()
            if (r0 == 0) goto L9d
            long r0 = r0.getVersion()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L9d:
            r2.LIZLLL(r5)
            java.lang.String r5 = r2.toString()
        La4:
            return r5
        La5:
            r3 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.impl.SteakImpl.LJIIJ(com.bytedance.im.core.model.Conversation):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final String LJJ(String level, StreakState state) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(state, "state");
        return StreakIconSetting.LIZ(level, state);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJIILL(String conversationId, Function1<? super C964840b6d, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(conversationId, new ALambdaS907S0100000_23(callback, (Function1<Object, ? extends Object>) 427));
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJIJ(String str, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            StreakDataRepository.LJ(str, new ALambdaS907S0100000_23(callback, (Function1<Object, ? extends Object>) 428));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJI(String conversationId, Function3<? super Boolean, ? super Integer, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(conversationId, new ALambdaS907S0100000_23(function3, (Function3<? super Boolean, ? super Integer, ? super String, Unit>) 429));
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJL(String conversationId, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(conversationId, new ALambdaS907S0100000_23(function1, (Function1<Object, ? extends Object>) 430));
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJLIJ(String str, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            StreakDataRepository.LJ(str, new ALambdaS918S0100000_34(callback, (Function1<? super List<? extends Emoji>, Unit>) 864));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIL(String source, List messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(source, "source");
        C15NJ c15nj = C15NJ.LIZIZ;
        c15nj.getClass();
        c15nj.LIZ.LIZJ(source, messages);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final Object LJJIFFI(String str, Continuation<? super Integer> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(str, new ALambdaS897S0100000_13(cancellableContinuationImpl, (CancellableContinuation<? super GroupSplitBillInfoResponse>) 545));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final StreakUIConfigParams LIZLLL(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        StreakUIConfigParams.Companion.getClass();
        C1849310y7C c1849310y7C = new C1849310y7C();
        c1849310y7C.LIZ.setIconWidth(14);
        c1849310y7C.LIZ.setIconHeight(18);
        c1849310y7C.LIZ.setIcon2TextMargin(2);
        c1849310y7C.LIZ.setTextSizeDp(14);
        c1849310y7C.LIZ.setGrayTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061adc));
        c1849310y7C.LIZ.setOnlyWhiteBg(true);
        c1849310y7C.LIZ.setRecoverTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061adc));
        return c1849310y7C.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJFF(Long l, String str) {
        Map<String, Long> map = C505240Jkt.LIZ;
        if (((Boolean) ImContinuesChatReportSetting.LIZ.getValue()).booleanValue() && str != null && l != null) {
            l.longValue();
            Map<String, Long> map2 = C505240Jkt.LIZ;
            map2.put(str, l);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.getClass();
            try {
                c1754050vdYLJ.LIZ.storeString("key_continues_chat_other_report_freq", GsonUtil.LJIIJJI(map2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "secon34cha3otrfre1ma", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e("setContinuesChatOtherReportFreqMap error:", e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJIIL(Activity activity, Conversation conversation, String str) {
        C1747730vTM.LJIIIZ(activity, conversation, str);
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJII(String str, final StreakUIConfigParams streakUIConfig, final Context context, final Function3<? super String, ? super SpannableStringBuilder, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(streakUIConfig, "streakUIConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!IMStreakSceneRefreshEveryMoment.LIZ("inner_push") || str == null) {
            return;
        }
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        C15NL c15nl = new C15NL() { // from class: X.15NI
            @Override // X.C15NF
            public final void LIZ(String conversationId, C15NB data) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.LJJIJIIJI(streakUIConfig, conversationId, context, function3);
            }
        };
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap2 = StreakDataRepository.LIZ;
        if (concurrentHashMap2.get(str) == null) {
            concurrentHashMap2.put(str, new ConcurrentHashSet<>());
        }
        ConcurrentHashSet<C15NF> concurrentHashSet = concurrentHashMap2.get(str);
        if (concurrentHashSet != null) {
            concurrentHashSet.add(c15nl);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJIIJI(StreakUIConfigParams streakUIConfig, String conversationId, Context context, Function3 function3) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(streakUIConfig, "streakUIConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(conversationId, new ALambdaS15S2300000_42(streakUIConfig, (StreakUIConfigParams) "inner_push", (String) context, (Context) conversationId, (String) function3, (Function3<? super String, ? super SpannableStringBuilder, ? super Integer, Unit>) 0));
    }

    @Override // com.ss.android.ugc.aweme.im.streak.api.StreakApi
    public final void LJJIJIL(Context context, Conversation conversation, IMUser iMUser, Message message, Boolean bool, Boolean bool2, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (conversation == null) {
            return;
        }
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String conversationId = conversation.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        ALambdaS2S1600000_31 aLambdaS2S1600000_31 = new ALambdaS2S1600000_31(context, (Context) conversation, (Conversation) message, (Message) bool, bool2, (Boolean) str, (String) map, (Map<String, ? extends Object>) 1);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS2S1600000_31, false);
    }
}
