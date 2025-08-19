package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C1719980ukb;
import X.C1723450uqC;
import X.C1730100v0v;
import com.ss.android.ugc.aweme.im.abtest.ABServiceAcbSceneUnify;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReceiveTextListener {
    public static final /* synthetic */ int LJI = 0;
    public final SessionInfo LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public long LJFF;

    public ReceiveTextListener(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 166));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 162));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 161));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 167));
    }

    public final List<StrategyNode> LIZ(String str) {
        C1730100v0v c1730100v0v = new C1730100v0v(C1723450uqC.LIZ().LJII(this.LIZ.getConversationId()), null, null, C1719980ukb.LIZLLL(this.LIZ.getConversationId()).LIZLLL, null, "", null, null, null, null, this.LIZ, null, null, null, false, 63414);
        ArrayList arrayList = new ArrayList();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"group_chat_type", "single_follow_status", "libra_key_client", "hit_node"});
        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
        arrayList.addAll(StrategyConfigManager.LJI("actionbar", c1730100v0v, str, listListOf));
        arrayList.addAll(StrategyConfigManager.LJI("actionbar_diff", c1730100v0v, str, listListOf));
        if (ABServiceAcbSceneUnify.LIZ()) {
            arrayList.addAll(StrategyConfigManager.LJI("service_im_action_bar", c1730100v0v, str, listListOf));
            arrayList.addAll(StrategyConfigManager.LJI("service_im_action_bar_diff", c1730100v0v, str, listListOf));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041 A[PHI: r0 r3
      0x0041: PHI (r0v11 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode) = 
      (r0v5 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
      (r0v14 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
     binds: [B:19:0x003f, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r3v5 java.lang.String) = (r3v0 java.lang.String), (r3v6 java.lang.String) binds: [B:19:0x003f, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[PHI: r0 r3
      0x0047: PHI (r0v10 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode) = 
      (r0v5 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
      (r0v11 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
     binds: [B:19:0x003f, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:19:0x003f, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d A[PHI: r0 r2 r3
      0x004d: PHI (r0v6 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode) = 
      (r0v10 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
      (r0v11 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
     binds: [B:23:0x004b, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r2v0 java.lang.String) = (r2v3 java.lang.String), (r2v4 java.lang.String) binds: [B:23:0x004b, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r3v1 java.lang.String) = (r3v4 java.lang.String), (r3v5 java.lang.String) binds: [B:23:0x004b, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053 A[PHI: r2 r3
      0x0053: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:25:0x0051, B:23:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:25:0x0051, B:23:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.lang.String r10, java.util.List r11) {
        /*
            r9 = 1
            r8 = 0
            if (r10 == 0) goto L72
            int r0 = r10.length()
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager r0 = com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.a
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyConfigData r0 = com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.LJIILIIL()
            r7 = 0
            if (r0 == 0) goto L6f
            java.util.Map r6 = r0.LJLLLL()
        L17:
            java.util.Iterator r5 = r11.iterator()
        L1b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode r4 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode) r4
            if (r6 == 0) goto L6d
            java.lang.Integer r0 = r4.LIZJ()
            java.lang.Object r0 = r6.get(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode r0 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode) r0
            if (r0 == 0) goto L3b
            java.lang.String r3 = r0.getType()
            if (r3 != 0) goto L41
        L3b:
            java.lang.String r3 = r4.getType()
            if (r0 == 0) goto L47
        L41:
            java.lang.String r2 = r0.LIZIZ()
            if (r2 != 0) goto L4d
        L47:
            java.lang.String r2 = r4.LJ()
            if (r0 == 0) goto L53
        L4d:
            java.lang.String r1 = r0.LIZJ()
            if (r1 != 0) goto L57
        L53:
            java.lang.String r1 = r4.LJFF()
        L57:
            if (r3 == 0) goto L1b
            if (r2 == 0) goto L1b
            if (r1 == 0) goto L1b
            X.14V6 r0 = X.InterfaceC1729880v0Z.LIZ
            r0.getClass()
            X.0v0Z r0 = X.C14V6.LIZ(r3)
            boolean r0 = r0.LIZ(r10, r1, r2)
            if (r0 == 0) goto L1b
            return r9
        L6d:
            r0 = r7
            goto L3b
        L6f:
            r6 = r7
            goto L17
        L71:
            return r8
        L72:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ReceiveTextListener.LIZJ(java.lang.String, java.util.List):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c A[PHI: r0 r1
      0x008c: PHI (r0v31 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode) = 
      (r0v24 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
      (r0v35 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
     binds: [B:25:0x008a, B:23:0x0084] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r1v5 java.lang.String) = (r1v2 java.lang.String), (r1v6 java.lang.String) binds: [B:25:0x008a, B:23:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092 A[PHI: r1
      0x0092: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String) binds: [B:25:0x008a, B:27:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.im.core.model.Conversation r10, java.lang.String r11, kotlin.jvm.functions.Function0 r12, kotlin.jvm.functions.Function1 r13) {
        /*
            r9 = this;
            com.bytedance.im.core.model.Message r3 = r10.getLastMessage()
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = r9.LJFF
            long r4 = r4 - r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImTriggerActionbarRefreshTimeIntervalExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            long r1 = (long) r0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            r8 = 0
            java.lang.String r2 = "getConversationId(...)"
            if (r0 <= 0) goto Lb4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Object r0 = r13.invoke(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc5
            com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager r0 = com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.a
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyConfigData r0 = com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager.LJIILIIL()
            r7 = 0
            if (r0 == 0) goto Lb2
            java.util.Map r6 = r0.LJLLLL()
        L3b:
            java.lang.String r1 = r10.getConversationId()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.util.Map<java.lang.String, X.0ukz> r0 = X.C1719980ukb.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            X.0ukz r0 = (X.C1720220ukz) r0
            if (r0 == 0) goto Lc5
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig r0 = r0.LIZ
            if (r0 == 0) goto Lc5
            kotlin.Lazy r0 = r0.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarNetConfig r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarNetConfig) r0
            java.util.List r0 = r0.LJI()
            r5 = 1
            if (r0 == 0) goto Lc5
            java.util.Iterator r4 = r0.iterator()
        L65:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lc5
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode r2 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode) r2
            if (r6 == 0) goto Lb0
            java.lang.Integer r0 = r2.LIZJ()
            java.lang.Object r0 = r6.get(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode r0 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode) r0
            if (r0 == 0) goto L86
            java.lang.String r1 = r0.getType()
            if (r1 != 0) goto L8c
        L86:
            java.lang.String r1 = r2.getType()
            if (r0 == 0) goto L92
        L8c:
            java.lang.String r0 = r0.LIZ()
            if (r0 != 0) goto L96
        L92:
            java.lang.String r0 = r2.LIZ()
        L96:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r0 == 0) goto L65
            java.lang.String r0 = "hit_node"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L65
            if (r3 == 0) goto Lc5
            long r0 = java.lang.System.currentTimeMillis()
            r9.LJFF = r0
            r12.invoke()
            return r5
        Lb0:
            r0 = r7
            goto L86
        Lb2:
            r6 = r7
            goto L3b
        Lb4:
            java.lang.String r0 = r10.getConversationId()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.0ukz r2 = X.C1719980ukb.LIZLLL(r0)
            long r0 = r3.getIndex()
            r2.LJ = r0
        Lc5:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ReceiveTextListener.LIZIZ(com.bytedance.im.core.model.Conversation, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):boolean");
    }
}
