package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.filter;

import X.AbstractC1714170ubE;
import X.C1713660uaP;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;

/* loaded from: classes29.dex */
public final class FilterGroupChatFullyUpdateStep extends AbstractC1714170ubE<C1713660uaP> {
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 203));

    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        return LJIILL().isGroupChat();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    @Override // X.AbstractC1714550ubq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1713620uaL<X.C1713660uaP> LJIIJ() throws org.json.JSONException {
        /*
            r11 = this;
            X.0uc7 r0 = r11.LJII()
            X.0ucD r0 = (X.C1714780ucD) r0
            java.util.List<com.bytedance.im.core.model.Message> r7 = r0.LIZ
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r10 = r7.iterator()
            r5 = 0
            r2 = 0
        L13:
            boolean r0 = r10.hasNext()
            r3 = 0
            if (r0 == 0) goto Lc4
            java.lang.Object r8 = r10.next()
            int r9 = r2 + 1
            if (r2 >= 0) goto L25
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L25:
            com.bytedance.im.core.model.Message r8 = (com.bytedance.im.core.model.Message) r8
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r11.LJIILL()
            boolean r0 = X.C1736770vBg.LJIIZILJ(r8, r0)
            r3 = 1
            if (r0 != 0) goto L49
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r11.LJIILL()
            boolean r0 = r0.getLoadingByHalfScreen()
            if (r0 == 0) goto L4b
            int r1 = r8.getMsgType()
            r0 = 1002(0x3ea, float:1.404E-42)
            if (r1 != r0) goto L4b
        L49:
            r2 = r9
            goto L13
        L4b:
            boolean r0 = r6.contains(r8)
            if (r0 == 0) goto L63
            android.os.Message r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil.LIZ
            int r1 = r7.size()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r11.LJIILL()
            int r0 = r0.getChatType()
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil.LJIIIZ(r8, r2, r1, r0)
            goto L49
        L63:
            android.os.Message r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil.LIZ(r8)
            if (r0 != 0) goto L49
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r8.getConversationId()
            com.bytedance.im.core.model.Conversation r2 = r1.LJII(r0)
            if (r2 == 0) goto Lc0
            boolean r0 = r2.isGroupChat()
            if (r0 != r3) goto Lc0
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r2)
            java.lang.String r0 = "normal"
            if (r1 == r0) goto L8f
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r2)
            java.lang.String r0 = "face_to_face"
            if (r1 != r0) goto Lc0
        L8f:
            int r1 = r8.getMsgType()
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r1 != r0) goto Lc0
            java.lang.String r1 = r8.getContent()
            java.lang.String r0 = "getContent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> Lb4
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent) r0     // Catch: java.lang.Exception -> Lb4
            if (r0 == 0) goto Lc0
            int r1 = r0.getType()
            r0 = 100121(0x18719, float:1.403E-40)
            if (r1 != r0) goto Lc0
            goto L49
        Lb4:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.chatlist.ref.bu.ha.ste1"
            java.lang.String r2 = "gsutipagrnotcon2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lc0:
            r6.add(r8)
            goto L49
        Lc4:
            kotlin.Lazy r0 = r11.LJIIL
            java.lang.Object r2 = r0.getValue()
            X.0Mli r2 = (X.C582190Mli) r2
            if (r2 == 0) goto Ldf
            int r1 = r7.size()
            int r0 = r6.size()
            int r1 = r1 - r0
            monitor-enter(r2)
            r2.f = r1     // Catch: java.lang.Throwable -> Ldb
            goto Lde
        Ldb:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        Lde:
            monitor-exit(r2)
        Ldf:
            r7.clear()
            r7.addAll(r6)
            X.0uaL r1 = new X.0uaL
            r0 = 3
            r1.<init>(r3, r5, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.filter.FilterGroupChatFullyUpdateStep.LJIIJ():X.0uaL");
    }
}
