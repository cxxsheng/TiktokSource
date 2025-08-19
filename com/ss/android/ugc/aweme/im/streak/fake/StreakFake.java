package com.ss.android.ugc.aweme.im.streak.fake;

import X.C15NO;
import X.C1737530vCu;
import X.C1749990vX0;
import X.C395560FWd;
import X.C792960Uwt;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.core.model.datasource.StreakFakeNewDataSource;
import com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord;
import com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeControl;
import com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS148S1200000_19;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class StreakFake implements CoroutineScope {
    public final /* synthetic */ CoroutineScope a = C395560FWd.LIZ;
    public final FakeProcessor b;
    public final ChatRecord c;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    public final void LIZ() {
        ThreadExtensionKt.LIZ(new ALambdaS873S0100000_42(this, 395));
    }

    public StreakFake() {
        FakeProcessor fakeProcessor = new FakeProcessor();
        this.b = fakeProcessor;
        this.c = new ChatRecord(fakeProcessor);
    }

    public final void LIZLLL(StreakFakeNewDataSource.AnonymousClass1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadExtensionKt.LIZ(new ALambdaS148S1200000_19(this, (StreakFake) "", (String) new StreakFake$registerFakeDataUpdateListener$1(this, listener, null), (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) 7));
    }

    public final void LIZIZ(String cid, Function1<? super List<C15NO>, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        ThreadExtensionKt.LIZ(new ALambdaS148S1200000_19(this, (StreakFake) cid, (String) new StreakFake$fetchStreakFakeData$1(this, cid, resultCallback, null), (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) 7));
    }

    public final void LIZJ(String source, List messages) {
        String conversationId;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!((C792960Uwt) ConsecutiveChatFakeControl.LIZIZ.getValue()).LIZIZ()) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
        StringBuilder sb = new StringBuilder("Streak_Fake start: ");
        sb.append(source);
        sb.append(", message:");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(messages, 10));
        Iterator it = messages.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Message) it.next()).getMsgId()));
        }
        sb.append(arrayList);
        C1749990vX0.LIZ(iMModuleTag, sb.toString(), null, Long.valueOf(C1737530vCu.LIZIZ()), 20);
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull(messages);
        if (message != null && (conversationId = message.getConversationId()) != null) {
            ThreadExtensionKt.LIZ(new ALambdaS148S1200000_19(this, (StreakFake) conversationId, (String) new StreakFake$newMessages$2(conversationId, this, messages, source, null), (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) 7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.util.List<com.bytedance.im.core.model.Message> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.streak.fake.StreakFake$startFakeProcessor$1
            if (r0 == 0) goto L7a
            r6 = r10
            com.ss.android.ugc.aweme.im.streak.fake.StreakFake$startFakeProcessor$1 r6 = (com.ss.android.ugc.aweme.im.streak.fake.StreakFake$startFakeProcessor$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7a
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r7 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L34
            if (r0 == r3) goto L28
            if (r0 != r4) goto L80
            kotlin.ResultKt.throwOnFailure(r7)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r9 = r6.L$1
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.im.streak.fake.StreakFake r2 = (com.ss.android.ugc.aweme.im.streak.fake.StreakFake) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r9)
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            if (r0 == 0) goto L88
            java.lang.String r1 = r0.getConversationId()
            if (r1 == 0) goto L88
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor r0 = r8.b
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler r0 = r0.LIZ
            r6.L$0 = r8
            r6.L$1 = r9
            r6.label = r3
            java.lang.Object r7 = r0.LIZJ(r1, r6)
            if (r7 != r5) goto L56
            return r5
        L56:
            r2 = r8
        L57:
            java.util.List r7 = (java.util.List) r7
            r1 = 0
            if (r7 == 0) goto L66
            X.15Zb r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZJ(r7)
            if (r0 == 0) goto L69
            boolean r0 = r0.c
            if (r0 != r3) goto L69
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L69:
            if (r7 == 0) goto L66
            com.ss.android.ugc.aweme.im.streak.fake.chat.ChatRecord r0 = r2.c
            r6.L$0 = r1
            r6.L$1 = r1
            r6.label = r4
            java.lang.Object r0 = r0.LIZLLL(r9, r6)
            if (r0 != r5) goto L25
            return r5
        L7a:
            com.ss.android.ugc.aweme.im.streak.fake.StreakFake$startFakeProcessor$1 r6 = new com.ss.android.ugc.aweme.im.streak.fake.StreakFake$startFakeProcessor$1
            r6.<init>(r8, r10)
            goto L12
        L80:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L88:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.StreakFake.LJ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
