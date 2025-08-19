package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C765970TuS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import javax.crypto.Cipher;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.ReceiveChannel;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$senderDataTransStart$1", f = "DraftTransViewModel.kt", i = {0}, l = {432}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class DraftTransViewModel$senderDataTransStart$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $block;
    public final /* synthetic */ Cipher $decryptCipher;
    public final /* synthetic */ Cipher $encryptCipher;
    public final /* synthetic */ boolean $isRetry;
    public final /* synthetic */ ServerSocket $server;
    public final /* synthetic */ DraftTransStage $stage;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DraftTransViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransViewModel$senderDataTransStart$1(DraftTransViewModel draftTransViewModel, ServerSocket serverSocket, boolean z, Function0<Unit> function0, DraftTransStage draftTransStage, Cipher cipher, Cipher cipher2, Continuation<? super DraftTransViewModel$senderDataTransStart$1> continuation) {
        super(2, continuation);
        this.this$0 = draftTransViewModel;
        this.$server = serverSocket;
        this.$isRetry = z;
        this.$block = function0;
        this.$stage = draftTransStage;
        this.$encryptCipher = cipher;
        this.$decryptCipher = cipher2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraftTransViewModel$senderDataTransStart$1 draftTransViewModel$senderDataTransStart$1 = new DraftTransViewModel$senderDataTransStart$1(this.this$0, this.$server, this.$isRetry, this.$block, this.$stage, this.$encryptCipher, this.$decryptCipher, continuation);
        draftTransViewModel$senderDataTransStart$1.L$0 = obj;
        return draftTransViewModel$senderDataTransStart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                obj2 = this.L$0;
                this.this$0.sl1();
                this.L$0 = obj2;
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C765970TuS.LIZJ().i("senderDataTransStart , socket accept");
            Socket socket = this.$server.accept();
            try {
                ReceiveChannel<Unit> receiveChannel = this.this$0.y;
                if (receiveChannel != null) {
                    ReceiveChannel.DefaultImpls.cancel$default(receiveChannel, null, 1, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.DraftTransViewModel$senderDataTransStart$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            }
            C765970TuS.LIZJ().i("senderDataTransStart , socket accept success");
            this.this$0.n.set(0);
            if (this.$isRetry) {
                this.this$0.Al1(0);
            } else {
                DraftTransManager.LIZIZ().LIZJ(this.this$0.il1());
                DraftTransViewModel draftTransViewModel = this.this$0;
                draftTransViewModel.getClass();
                C765970TuS.LIZJ().d("gotoConnectPage");
                draftTransViewModel.setStateImmediate(AFLambdaS387S0000000_29.get$arr$(220));
            }
            DraftTransViewModel viewModel = this.this$0;
            Cipher encryptCipher = this.$encryptCipher;
            Cipher decryptCipher = this.$decryptCipher;
            DraftTransStage stage = this.$stage;
            synchronized (obj2) {
                Intrinsics.checkNotNull(socket);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(socket, "socket");
                Intrinsics.checkNotNullParameter(encryptCipher, "encryptCipher");
                Intrinsics.checkNotNullParameter(decryptCipher, "decryptCipher");
                Intrinsics.checkNotNullParameter(stage, "stage");
                viewModel.x = new DraftSenderTransDataHandler(viewModel, socket, encryptCipher, decryptCipher, stage);
            }
            Function0<Unit> function0 = this.$block;
            if (function0 != null) {
                function0.invoke();
            }
            DraftSenderTransDataHandler draftSenderTransDataHandler = this.this$0.x;
            if (draftSenderTransDataHandler != null) {
                draftSenderTransDataHandler.LJII();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dra.dra2.ha.DraftTransViewModel$senderDataTransStart$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C765970TuS.LIZJ().LIZ(e2);
            if (!this.$isRetry) {
                DraftTransViewModel draftTransViewModel2 = this.this$0;
                draftTransViewModel2.getClass();
                draftTransViewModel2.setState(AFLambdaS387S0000000_29.get$arr$(230));
            } else {
                this.this$0.dl1(this.$stage, e2);
            }
        }
        return Unit.INSTANCE;
    }
}
