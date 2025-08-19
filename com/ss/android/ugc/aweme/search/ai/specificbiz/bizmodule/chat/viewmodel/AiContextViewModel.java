package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel;

import X.C1200500hEj;
import X.C1210650hV6;
import X.C3183015e;
import X.C942103fU;
import X.InterfaceC1200260hEL;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiConversationTimeoutExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiContextViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public AiConversationInfo b;
    public AiConversationInfo c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(625));

    public final InterfaceC1200260hEL bl1() {
        return (InterfaceC1200260hEL) this.d.getValue();
    }

    public final void Zk1() {
        this.b = null;
        this.c = null;
        bl1().LIZJ(null);
        bl1().LIZIZ(-1L);
    }

    public final boolean cl1(Long l) {
        long jLIZ;
        if (l != null) {
            jLIZ = l.longValue();
        } else {
            jLIZ = C1210650hV6.LIZ();
        }
        if ((jLIZ - bl1().LJFF()) / 1000 > ((Number) SearchAiConversationTimeoutExperiment.LIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r0) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo al1(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel r3) {
        /*
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.b
            r2 = 0
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.c
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.getConversationId()
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.c
            if (r0 == 0) goto L41
            java.lang.String r1 = r0.getConversationId()
        L17:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.b
            if (r0 == 0) goto L3f
            java.lang.String r0 = r0.getConversationId()
        L1f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L43
        L25:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getContextInfo use memory "
            r1.append(r0)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.b
            if (r0 == 0) goto L36
            java.lang.String r2 = r0.getConversationId()
        L36:
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.b
            return r0
        L3f:
            r0 = r2
            goto L1f
        L41:
            r1 = r2
            goto L17
        L43:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.c
            if (r0 == 0) goto L61
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getContextInfo use page "
            r1.append(r0)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.c
            if (r0 == 0) goto L58
            java.lang.String r2 = r0.getConversationId()
        L58:
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.c
            return r0
        L61:
            X.0hEL r0 = r3.bl1()
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r1 = r0.LJ()
            if (r1 == 0) goto L71
            boolean r0 = r3.cl1(r2)
            if (r0 == 0) goto L72
        L71:
            r1 = r2
        L72:
            r3.b = r1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getContextInfo use keva "
            r1.append(r0)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.b
            if (r0 == 0) goto L85
            java.lang.String r2 = r0.getConversationId()
        L85:
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo r0 = r3.b
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel.al1(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel):com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo");
    }

    public final void dl1(boolean z, AiStreamCommandData streamData) {
        String conversationId;
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        AiConversationInfo aiConversationInfo = new AiConversationInfo();
        aiConversationInfo.setConversationId(streamData.getConversationId());
        aiConversationInfo.setConversationRank(streamData.getConversationRank());
        this.b = aiConversationInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateContextInfo latest conversation: ");
        AiConversationInfo aiConversationInfo2 = this.b;
        if (aiConversationInfo2 != null) {
            conversationId = aiConversationInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        StringBuilderCache.release(sb);
        if (z) {
            this.a = false;
        }
        bl1().LIZLLL();
    }

    public final Map Yk1(AiCardClientDataHolder dataHolder, boolean z) {
        String conversationId;
        String conversationId2;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        if (!z) {
            AiConversationInfo aiConversationInfo = dataHolder.q;
            if (aiConversationInfo == null || (conversationId2 = aiConversationInfo.getConversationId()) == null) {
                conversationId2 = "";
            }
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("conversation_id", conversationId2));
        }
        if (!C942103fU.LIZ && !C3183015e.LIZ()) {
            if (this.a) {
                return MapsKt__MapsKt.emptyMap();
            }
            Long l = dataHolder.b.LJI;
            if (l != null && cl1(Long.valueOf(l.longValue()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isLatestConversationTimeout, clear context, token: ");
                sb.append(dataHolder.a);
                C1200500hEj.LJI(StringBuilderCache.release(sb));
                return MapsKt__MapsKt.emptyMap();
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AiConversationInfo aiConversationInfoAl1 = al1(this);
        if (aiConversationInfoAl1 != null && (conversationId = aiConversationInfoAl1.getConversationId()) != null) {
            linkedHashMap.put("conversation_id", conversationId);
        }
        return linkedHashMap;
    }
}
