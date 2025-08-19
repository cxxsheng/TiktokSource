package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C1382410ly8;
import X.C1382550lyM;
import X.C1382560lyN;
import X.C421540GYb;
import X.C960860b0D;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* loaded from: classes24.dex */
public final class DraftSenderTransDataHandler extends C1382560lyN {
    public final DraftTransViewModel LJFF;
    public final Channel<Unit> LJI;
    public volatile DraftTransStage LJII;
    public volatile boolean LJIIIIZZ;

    public final void LJFF() throws IOException {
        ReceiveChannel.DefaultImpls.cancel$default(this.LJI, null, 1, null);
        LJIIIIZZ();
    }

    public final void LJII() {
        BuildersKt__Builders_commonKt.launch$default(this.LJFF.a, null, null, new DraftSenderTransDataHandler$readDataLoop$1(this, null), 3, null);
    }

    public final void LJIIIIZZ() throws IOException {
        ReceiveChannel.DefaultImpls.cancel$default(this.LJI, null, 1, null);
        this.LIZIZ.close();
        this.LIZJ.close();
        this.LIZ.close();
    }

    public final void LJIIJ(List<C421540GYb> draftIdentities) {
        Intrinsics.checkNotNullParameter(draftIdentities, "draftIdentities");
        BuildersKt__Builders_commonKt.launch$default(this.LJFF.a, null, null, new DraftSenderTransDataHandler$writeEnsureSendMsg$1(this, draftIdentities, null), 3, null);
    }

    public final void LJIIJJI(C1382410ly8 bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        BuildersKt__Builders_commonKt.launch$default(this.LJFF.a, null, null, new DraftSenderTransDataHandler$writeInitMsg$1(this, bundle, null), 3, null);
    }

    public final void LJIIL(C960860b0D info) {
        Intrinsics.checkNotNullParameter(info, "info");
        BuildersKt__Builders_commonKt.launch$default(this.LJFF.a, null, null, new DraftSenderTransDataHandler$writeRetryDraftMsg$1(this, info, null), 3, null);
    }

    public final void LJIIIZ(AwemeDraft awemeDraft, Function1<Object, Unit> function1) {
        BuildersKt__Builders_commonKt.launch$default(this.LJFF.a, null, null, new DraftSenderTransDataHandler$writeDraftData$1(awemeDraft, this, function1, null), 3, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0021  */
    @Override // X.C1382560lyN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1382590lyQ r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler.LIZ(X.0lyQ, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJI(DraftTransStage draftTransStage, Throwable th, Continuation<? super Unit> continuation) {
        if (this.LJIIIIZZ) {
            return Unit.INSTANCE;
        }
        this.LJIIIIZZ = true;
        switch (C1382550lyM.LIZ[draftTransStage.ordinal()]) {
            case 1:
                Object objLl1 = this.LJFF.ll1(th, continuation);
                if (objLl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Object objNl1 = this.LJFF.nl1(th, continuation);
                if (objNl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Object objFl1 = this.LJFF.fl1(th, continuation);
                if (objFl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                Object objDl1 = this.LJFF.Dl1(th, continuation);
                if (objDl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 5:
                Object objEl1 = this.LJFF.el1(th, continuation);
                if (objEl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 6:
                Object objVl1 = this.LJFF.vl1(th, continuation);
                if (objVl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ee A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILIIL(com.ss.android.ugc.aweme.draft.model.AwemeDraft r14, kotlin.jvm.functions.Function4<? super java.io.OutputStream, ? super java.lang.String, ? super X.C01GZ, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftSenderTransDataHandler.LJIILIIL(com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.jvm.functions.Function4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSenderTransDataHandler(DraftTransViewModel viewModel, Socket socket, Cipher encryptCipher, Cipher decryptCipher, DraftTransStage stage) {
        super(socket, encryptCipher, decryptCipher);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(encryptCipher, "encryptCipher");
        Intrinsics.checkNotNullParameter(decryptCipher, "decryptCipher");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LJFF = viewModel;
        this.LJI = ChannelKt.Channel$default(0, null, null, 7, null);
        this.LJII = stage;
    }
}
