package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import X.C1602880rhj;
import X.C1693830u4Q;
import X.InterfaceC1694000u4h;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes28.dex */
public final class ServerPaidDataMessageChannel {
    public static final ServerPaidDataMessageChannel LIZ = new ServerPaidDataMessageChannel();
    public static C1602880rhj LIZIZ;
    public static final List<InterfaceC1694000u4h> LIZJ;
    public static final C1693830u4Q LIZLLL;

    static {
        IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = new IAccountService.ILoginOrLogoutListener() { // from class: X.0u49
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "ServerPaidDataMessageChannel";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                C1602880rhj c1602880rhj = ServerPaidDataMessageChannel.LIZIZ;
                if (c1602880rhj != null) {
                    ALog.i("ServerPaidDataMessageChannel", "release server message channel");
                    MessageType messageType = MessageType.ENTERTAINMENT_PAID_DATA_MESSAGE;
                    String wsMethod = messageType.getWsMethod();
                    C1693830u4Q c1693830u4Q = ServerPaidDataMessageChannel.LIZLLL;
                    c1602880rhj.removeMessageListener(wsMethod, c1693830u4Q);
                    c1602880rhj.stopMessage(true);
                    c1602880rhj.release();
                    ServerPaidDataMessageChannel.LIZIZ = null;
                    if (user == null) {
                        return;
                    }
                    ALog.i("ServerPaidDataMessageChannel", "start server message channel");
                    C1602880rhj c1602880rhjLIZIZ = MessagePlatform.LIZIZ(30000, "entertainment_paid_link", 7183984527846331419L, null, null, null, 1016);
                    ServerPaidDataMessageChannel.LIZIZ = c1602880rhjLIZIZ;
                    c1602880rhjLIZIZ.startMessage();
                    C1602880rhj c1602880rhj2 = ServerPaidDataMessageChannel.LIZIZ;
                    if (c1602880rhj2 != null) {
                        c1602880rhj2.addMessageListener(messageType.getWsMethod(), c1693830u4Q);
                    }
                }
            }
        };
        LIZJ = new ArrayList();
        LIZLLL = C1693830u4Q.a;
        ALog.i("ServerPaidDataMessageChannel", "register login listener");
        AccountProxyService.get().addLoginOrLogoutListener(iLoginOrLogoutListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.live.ILiveOuterService r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureLiveInit$1
            if (r0 == 0) goto Lce
            r5 = r12
            com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureLiveInit$1 r5 = (com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureLiveInit$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lce
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            java.lang.String r3 = "ServerPaidDataMessageChannel"
            r1 = 1
            if (r0 == 0) goto L2a
            if (r0 == r1) goto L96
            if (r0 != r6) goto Ld5
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            kotlin.ResultKt.throwOnFailure(r2)
            if (r11 != 0) goto L32
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L32:
            boolean r0 = r11.LIZIZ()
            if (r0 == 0) goto L3e
            boolean r0 = r11.LJLLLL()
            if (r0 == 0) goto L27
        L3e:
            java.lang.String r0 = "TTLiveSDK not init... wait"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            io.reactivex.subjects.BehaviorSubject r9 = r11.LLILLIZIL(r0)
            java.lang.String r0 = "getLiveInitObservable(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r5.L$0 = r11
            r5.label = r1
            kotlinx.coroutines.CancellableContinuationImpl r8 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r8.<init>(r0, r1)
            r8.initCancellability()
            com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$await$2$disposable$1 r1 = new com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$await$2$disposable$1
            r1.<init>(r8)
            Y.AConsumerS120S0100000_33 r7 = new Y.AConsumerS120S0100000_33
            r0 = 62
            r7.<init>(r1, r0)
            com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$await$2$disposable$2 r2 = new com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$await$2$disposable$2
            r2.<init>(r8)
            Y.AConsumerS120S0100000_33 r1 = new Y.AConsumerS120S0100000_33
            r0 = 62
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r2 = r9.subscribe(r7, r1)
            kotlin.jvm.internal.ALambdaS888S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS888S0100000_4
            r0 = 622(0x26e, float:8.72E-43)
            r1.<init>(r2, r0)
            r8.invokeOnCancellation(r1)
            java.lang.Object r1 = r8.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L93
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L93:
            if (r1 != r4) goto L9d
            return r4
        L96:
            java.lang.Object r11 = r5.L$0
            com.ss.android.ugc.aweme.live.ILiveOuterService r11 = (com.ss.android.ugc.aweme.live.ILiveOuterService) r11
            kotlin.ResultKt.throwOnFailure(r2)
        L9d:
            java.lang.String r0 = "TTLiveSDK init success..."
            com.ss.android.agilelogger.ALog.i(r3, r0)
            java.lang.String r0 = "TTLiveSDK already init, really?"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            com.ss.android.ugc.aweme.live.ILive r0 = r11.LLLFF()
            if (r0 == 0) goto L27
            com.bytedance.android.livesdkapi.depend.live.ILiveMessageBridge r0 = r0.getLiveMessageBridge()
            if (r0 == 0) goto L27
            X.1DGR r3 = r0.createLiveMessageDecoder()
            if (r3 == 0) goto L27
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureLiveInit$2$1 r1 = new com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureLiveInit$2$1
            r0 = 0
            r1.<init>(r3, r0)
            r5.L$0 = r0
            r5.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r0 != r4) goto L27
            return r4
        Lce:
            com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureLiveInit$1 r5 = new com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel$ensureLiveInit$1
            r5.<init>(r10, r12)
            goto L12
        Ld5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.ServerPaidDataMessageChannel.LIZ(com.ss.android.ugc.aweme.live.ILiveOuterService, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
