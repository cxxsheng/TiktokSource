package com.bytedance.kmp.shopping.live.pop_card.intent;

import X.C0FGF;
import com.bytedance.kmp.shopping.live.api.pop_card.model.MessageType;
import com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class IntentProcessor {
    public final List<C0FGF> LIZ;

    public IntentProcessor(final PopCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C0FGF[]{new LiveIntentHandler(viewModel), new SliceIntentHandler(viewModel), new AuctionIntentHandler(viewModel), new C0FGF(viewModel) { // from class: X.0FG8
            public final List<String> LIZIZ;

            @Override // X.C0FGF
            public final List<String> LIZ() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                this.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(MessageType.PRODUCT_REFRESH_MESSAGE.getValue());
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
            @Override // X.C0FGF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZIZ(java.lang.String r11, java.lang.String r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
                /*
                    r10 = this;
                    com.bytedance.kmp.shopping.live.api.pop_card.model.MessageType r0 = com.bytedance.kmp.shopping.live.api.pop_card.model.MessageType.PRODUCT_REFRESH_MESSAGE
                    java.lang.String r0 = r0.getValue()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
                    if (r0 == 0) goto Lb1
                    kotlinx.serialization.json.Json r0 = X.C0FGL.LIZ
                    r5 = 0
                    if (r12 == 0) goto L3f
                    kotlinx.serialization.json.Json r1 = X.C0FGL.LIZ     // Catch: java.lang.Exception -> L21
                    r1.getSerializersModule()     // Catch: java.lang.Exception -> L21
                    com.bytedance.kmp.shopping.live.model.KMPProductRefreshMessage$Companion r0 = com.bytedance.kmp.shopping.live.model.KMPProductRefreshMessage.Companion     // Catch: java.lang.Exception -> L21
                    kotlinx.serialization.KSerializer r0 = r0.serializer()     // Catch: java.lang.Exception -> L21
                    java.lang.Object r2 = r1.decodeFromString(r0, r12)     // Catch: java.lang.Exception -> L21
                    goto L40
                L21:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.km.sh.l.pop_card.int10.AuctionV2IntentHandler"
                    java.lang.String r2 = "hint2"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r3 = r4.getMessage()
                    if (r3 != 0) goto L35
                    java.lang.String r3 = ""
                L35:
                    java.lang.String r2 = kotlin.ExceptionsKt__ExceptionsKt.stackTraceToString(r4)
                    X.0FGP r1 = X.C0FGP.LIZ
                    r0 = 0
                    r1.LJIIIIZZ(r3, r0, r2)
                L3f:
                    r2 = r5
                L40:
                    com.bytedance.kmp.shopping.live.model.KMPProductRefreshMessage r2 = (com.bytedance.kmp.shopping.live.model.KMPProductRefreshMessage) r2
                    if (r2 == 0) goto L4a
                    int r0 = r2.LIZLLL
                    java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                L4a:
                    r8 = r13
                    if (r5 == 0) goto L7c
                    int r1 = r5.intValue()
                    r0 = 4
                    if (r1 != r0) goto L7c
                    com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel r0 = r10.LIZ
                    kotlinx.coroutines.flow.StateFlow<X.0FG4> r0 = r0.LIZLLL
                    java.lang.Object r0 = r0.getValue()
                    X.0FG4 r0 = (X.C0FG4) r0
                    X.0FGB r1 = r0.LIZ
                    if (r1 == 0) goto Lb1
                    com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel r3 = r10.LIZ
                    java.lang.String r4 = r1.LIZ
                    com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene r5 = com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene.MARKETING_MESSAGE
                    r6 = 0
                    Y.AObjectS176S0300000_8 r7 = new Y.AObjectS176S0300000_8
                    r0 = 4
                    r7.<init>(r1, r2, r10, r0)
                    r9 = 20
                    java.lang.Object r1 = com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel.LIZLLL(r3, r4, r5, r6, r7, r8, r9)
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    if (r1 != r0) goto Lb1
                    return r1
                L7c:
                    if (r5 == 0) goto Lb1
                    int r1 = r5.intValue()
                    r0 = 5
                    if (r1 != r0) goto Lb1
                    com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel r0 = r10.LIZ
                    kotlinx.coroutines.flow.StateFlow<X.0FG4> r0 = r0.LIZLLL
                    java.lang.Object r0 = r0.getValue()
                    X.0FG4 r0 = (X.C0FG4) r0
                    X.0FGB r0 = r0.LIZ
                    if (r0 == 0) goto Lb1
                    com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel r3 = r10.LIZ
                    long r0 = r2.LIZ
                    java.lang.String r4 = java.lang.String.valueOf(r0)
                    com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene r5 = com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene.REFRESH_MESSAGE
                    r6 = 0
                    Y.AObjectS185S0200000_8 r7 = new Y.AObjectS185S0200000_8
                    r0 = 3
                    r7.<init>(r10, r2, r0)
                    r9 = 20
                    java.lang.Object r1 = com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel.LIZLLL(r3, r4, r5, r6, r7, r8, r9)
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    if (r1 != r0) goto Lb1
                    return r1
                Lb1:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0FG8.LIZIZ(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }});
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor$handleRawIntent$1
            if (r0 == 0) goto L87
            r6 = r11
            com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor$handleRawIntent$1 r6 = (com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor$handleRawIntent$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L87
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 1
            if (r0 == 0) goto L49
            if (r0 != r5) goto L8d
            java.lang.Object r1 = r6.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r10 = r6.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r6.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r2)
        L2e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r1.next()
            X.0FGF r0 = (X.C0FGF) r0
            r6.L$0 = r9
            r6.L$1 = r10
            r6.L$2 = r1
            r6.label = r5
            java.lang.Object r0 = r0.LIZIZ(r9, r10, r6)
            if (r0 != r7) goto L2e
            return r7
        L49:
            kotlin.ResultKt.throwOnFailure(r2)
            java.util.List<X.0FGF> r0 = r8.LIZ
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L57:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r2 = r3.next()
            r1 = r2
            X.0FGF r1 = (X.C0FGF) r1
            r1.getClass()
            java.lang.String r0 = "intentType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.List r0 = r1.LIZ()
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto L57
            r4.add(r2)
            goto L57
        L7a:
            boolean r0 = r4.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L95
            java.util.Iterator r1 = r4.iterator()
            goto L2e
        L87:
            com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor$handleRawIntent$1 r6 = new com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor$handleRawIntent$1
            r6.<init>(r8, r11)
            goto L12
        L8d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L95:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unknown intent type: "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "handleRawIntent"
            X.C389030F7a.LIZIZ(r0, r1)
        Laa:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.intent.IntentProcessor.LIZ(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
