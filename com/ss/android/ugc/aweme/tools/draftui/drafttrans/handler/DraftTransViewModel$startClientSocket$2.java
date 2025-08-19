package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C765970TuS;
import android.net.TrafficStats;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.InetSocketAddress;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$startClientSocket$2", f = "DraftTransViewModel.kt", i = {}, l = {523}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftTransViewModel$startClientSocket$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $block;
    public final /* synthetic */ Cipher $decryptCipher;
    public final /* synthetic */ Cipher $encryptCipher;
    public final /* synthetic */ boolean $isRetry;
    public final /* synthetic */ DraftTransQrCodeContent $qrCodeContent;
    public final /* synthetic */ DraftTransStage $stage;
    public int label;
    public final /* synthetic */ DraftTransViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransViewModel$startClientSocket$2(DraftTransViewModel draftTransViewModel, boolean z, Cipher cipher, Cipher cipher2, DraftTransStage draftTransStage, Function0<Unit> function0, DraftTransQrCodeContent draftTransQrCodeContent, Continuation<? super DraftTransViewModel$startClientSocket$2> continuation) {
        super(2, continuation);
        this.this$0 = draftTransViewModel;
        this.$isRetry = z;
        this.$encryptCipher = cipher;
        this.$decryptCipher = cipher2;
        this.$stage = draftTransStage;
        this.$block = function0;
        this.$qrCodeContent = draftTransQrCodeContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransViewModel$startClientSocket$2(this.this$0, this.$isRetry, this.$encryptCipher, this.$decryptCipher, this.$stage, this.$block, this.$qrCodeContent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.sl1();
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        TrafficStats.setThreadStatsTag((int) ThreadMethodProxy.currentThread().getId());
        C765970TuS.LIZJ().i("startClientSocket, socket connect");
        Socket socket = new Socket();
        DraftTransQrCodeContent draftTransQrCodeContent = this.$qrCodeContent;
        socket.connect(new InetSocketAddress(draftTransQrCodeContent.LIZJ(), draftTransQrCodeContent.LJ()), 60000);
        if (!this.$isRetry) {
            DraftTransManager.LIZIZ().LIZJ(this.this$0.il1());
        }
        this.this$0.Al1(0);
        C765970TuS.LIZJ().i("startClientSocket, socket connect success");
        this.this$0.n.set(0);
        DraftTransViewModel draftTransViewModel = this.this$0;
        Cipher encryptCipher = this.$encryptCipher;
        Cipher decryptCipher = this.$decryptCipher;
        DraftTransStage stage = this.$stage;
        Function0<Unit> function0 = this.$block;
        synchronized (draftTransViewModel) {
            Intrinsics.checkNotNullParameter(encryptCipher, "encryptCipher");
            Intrinsics.checkNotNullParameter(decryptCipher, "decryptCipher");
            Intrinsics.checkNotNullParameter(stage, "stage");
            draftTransViewModel.F = new DraftReceiverTransDataHandler(draftTransViewModel, socket, encryptCipher, decryptCipher, stage);
        }
        if (function0 != null) {
            function0.invoke();
        }
        DraftReceiverTransDataHandler draftReceiverTransDataHandler = draftTransViewModel.F;
        if (draftReceiverTransDataHandler != null) {
            draftReceiverTransDataHandler.LJIIL();
        }
        return Unit.INSTANCE;
    }
}
