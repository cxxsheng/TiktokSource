package com.bytedance.locallife.aweme.groupon.guesslike.vm;

import X.C976470bPO;
import X.C979760bUh;
import X.C991430bnW;
import X.C993780brJ;
import X.C997770bxk;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeFeedRequestVM extends C979760bUh {
    public static final /* synthetic */ int d = 0;
    public C991430bnW b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 166));

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Zk1(X.C976470bPO r13, kotlin.coroutines.Continuation<? super io.reactivex.Observable<com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$loadMore$1
            if (r0 == 0) goto La3
            r4 = r14
            com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$loadMore$1 r4 = (com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$loadMore$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La3
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L50
            if (r0 != r3) goto Laa
            kotlin.ResultKt.throwOnFailure(r6)
        L22:
            io.reactivex.Observable r6 = (io.reactivex.Observable) r6
            r0 = 101(0x65, float:1.42E-43)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r2
            Y.AConsumerS110S0100000_23 r1 = new Y.AConsumerS110S0100000_23
            r0 = 22
            r1.<init>(r2, r0)
            io.reactivex.Observable r3 = r6.doOnNext(r1)
            r0 = 102(0x66, float:1.43E-43)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r2
            Y.AConsumerS110S0100000_23 r1 = new Y.AConsumerS110S0100000_23
            r0 = 22
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.doOnError(r1)
            java.lang.String r0 = "doOnError(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L50:
            kotlin.ResultKt.throwOnFailure(r6)
            io.reactivex.functions.Consumer r0 = io.reactivex.plugins.RxJavaPlugins.LIZIZ()
            if (r0 != 0) goto L6b
            r0 = 100
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r2
            Y.AConsumerS110S0100000_23 r1 = new Y.AConsumerS110S0100000_23
            r0 = 22
            r1.<init>(r2, r0)
            io.reactivex.plugins.RxJavaPlugins.LIZLLL(r1)
        L6b:
            long r0 = java.lang.System.currentTimeMillis()
            r13.LJII = r0
            X.0bOF r6 = new X.0bOF
            X.0bnW r0 = r12.b
            r10 = 0
            if (r0 == 0) goto La1
            java.lang.String r7 = r0.n
        L7a:
            r8 = 2
            if (r0 == 0) goto L9e
            java.lang.String r9 = r0.l
            java.lang.String r10 = r0.f2771m
            int r11 = r0.s
        L83:
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.String r1 = "type"
            java.lang.String r0 = "3"
            r13.LJFF(r1, r0)
            kotlin.Lazy r0 = r12.c
            java.lang.Object r0 = r0.getValue()
            com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository r0 = (com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository) r0
            r4.label = r3
            java.lang.Object r6 = r0.LIZ(r6, r13, r4)
            if (r6 != r5) goto L22
            return r5
        L9e:
            r9 = r10
            r11 = 1
            goto L83
        La1:
            r7 = r10
            goto L7a
        La3:
            com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$loadMore$1 r4 = new com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$loadMore$1
            r4.<init>(r12, r14)
            goto L12
        Laa:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM.Zk1(X.0bPO, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(X.C976470bPO r13, kotlin.coroutines.Continuation<? super io.reactivex.Observable<com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$update$1
            if (r0 == 0) goto La1
            r4 = r14
            com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$update$1 r4 = (com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$update$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La1
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L50
            if (r0 != r3) goto La8
            kotlin.ResultKt.throwOnFailure(r6)
        L22:
            io.reactivex.Observable r6 = (io.reactivex.Observable) r6
            r0 = 104(0x68, float:1.46E-43)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r2
            Y.AConsumerS110S0100000_23 r1 = new Y.AConsumerS110S0100000_23
            r0 = 22
            r1.<init>(r2, r0)
            io.reactivex.Observable r3 = r6.doOnNext(r1)
            r0 = 105(0x69, float:1.47E-43)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r2
            Y.AConsumerS110S0100000_23 r1 = new Y.AConsumerS110S0100000_23
            r0 = 22
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.doOnError(r1)
            java.lang.String r0 = "doOnError(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L50:
            kotlin.ResultKt.throwOnFailure(r6)
            io.reactivex.functions.Consumer r0 = io.reactivex.plugins.RxJavaPlugins.LIZIZ()
            if (r0 != 0) goto L6b
            r0 = 103(0x67, float:1.44E-43)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r2 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r2
            Y.AConsumerS110S0100000_23 r1 = new Y.AConsumerS110S0100000_23
            r0 = 22
            r1.<init>(r2, r0)
            io.reactivex.plugins.RxJavaPlugins.LIZLLL(r1)
        L6b:
            long r0 = java.lang.System.currentTimeMillis()
            r13.LJII = r0
            X.0bOF r6 = new X.0bOF
            X.0bnW r0 = r12.b
            r9 = 0
            if (r0 == 0) goto L9f
            java.lang.String r7 = r0.n
        L7a:
            r8 = 0
            if (r0 == 0) goto L9d
            java.lang.String r9 = r0.l
            java.lang.String r10 = r0.f2771m
        L81:
            r11 = r8
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.String r1 = "type"
            java.lang.String r0 = "1"
            r13.LJFF(r1, r0)
            kotlin.Lazy r0 = r12.c
            java.lang.Object r0 = r0.getValue()
            com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository r0 = (com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository) r0
            r4.label = r3
            java.lang.Object r6 = r0.LIZ(r6, r13, r4)
            if (r6 != r5) goto L22
            return r5
        L9d:
            r10 = r9
            goto L81
        L9f:
            r7 = r9
            goto L7a
        La1:
            com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$update$1 r4 = new com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM$update$1
            r4.<init>(r12, r14)
            goto L12
        La8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM.al1(X.0bPO, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void Yk1(C976470bPO event, boolean z, boolean z2, Throwable th) {
        C993780brJ c993780brJLIZJ;
        String message;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (z) {
            if (z2) {
                event.LJFF("result", "2");
            } else {
                event.LJFF("result", ProfileManager.VERSION);
            }
        } else {
            String str2 = null;
            if (th != null) {
                c993780brJLIZJ = C997770bxk.LIZJ(th);
                message = th.getMessage();
            } else {
                c993780brJLIZJ = null;
                message = null;
            }
            event.LJFF("error_msg", message);
            if (c993780brJLIZJ != null) {
                str = c993780brJLIZJ.LIZ;
            } else {
                str = null;
            }
            event.LJFF("error_message_simple", str);
            if (c993780brJLIZJ != null) {
                str2 = c993780brJLIZJ.LIZIZ;
            }
            event.LJFF("error_code", str2);
            event.LJFF("result", "0");
        }
        event.LJ();
    }
}
