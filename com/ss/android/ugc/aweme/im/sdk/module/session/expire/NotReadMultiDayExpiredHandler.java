package com.ss.android.ugc.aweme.im.sdk.module.session.expire;

import X.C1858300yLh;
import X.InterfaceC1858370yLo;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.NotReadMultiDayExpiredHandler;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class NotReadMultiDayExpiredHandler implements InterfaceC1858370yLo {
    public static final C1858300yLh LIZ = new C1858300yLh();
    public static final Lazy<Map<String, Long>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(560));

    public NotReadMultiDayExpiredHandler() {
        ImTask.callInBackground("NotReadMultiDayExpiredHandler_ensureLoginRecord", new Callable() { // from class: X.0yLf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                NotReadMultiDayExpiredHandler.LIZ.LIZ();
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1858370yLo
    public final void LIZIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C1858300yLh c1858300yLh = LIZ;
        if (C1858300yLh.LIZIZ().isEmpty()) {
            c1858300yLh.LIZ();
        }
        String str = conversation.getLocalKV().get("conversation_visit_time_key");
        if (str == null || StringsKt__StringNumberConversionsKt.toLongOrNull(str) == null) {
            SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
            ConversationExtKt.LLLII(conversation, "conversation_visit_time_key", String.valueOf(SessionExpiredHelper.LIZLLL()), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    @Override // X.InterfaceC1858370yLo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.bytedance.im.core.model.Conversation r6) {
        /*
            r5 = this;
            java.lang.String r0 = "conversation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Map r1 = r6.getLocalKV()
            java.lang.String r0 = "conversation_visit_time_key"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L76
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L76
            long r3 = r0.longValue()
        L1d:
            boolean r0 = r6.isSingleChat()
            if (r0 == 0) goto L3b
            java.util.Map r1 = X.C1858300yLh.LIZIZ()
            java.lang.String r0 = "private"
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L73
            long r1 = r0.longValue()
        L35:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L7d
            r0 = 1
            return r0
        L3b:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLD(r6)
            if (r0 != 0) goto L60
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJIJIIJIL(r6)
            java.lang.String r0 = "13"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L60
            java.util.Map r1 = X.C1858300yLh.LIZIZ()
            java.lang.String r0 = "group"
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L73
            long r1 = r0.longValue()
            goto L35
        L60:
            java.util.Map r1 = X.C1858300yLh.LIZIZ()
            java.lang.String r0 = "fans"
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L73
            long r1 = r0.longValue()
            goto L35
        L73:
            r1 = 0
            goto L35
        L76:
            com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper r0 = com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper.a
            long r3 = com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper.LIZLLL()
            goto L1d
        L7d:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.expire.NotReadMultiDayExpiredHandler.LIZ(com.bytedance.im.core.model.Conversation):boolean");
    }
}
