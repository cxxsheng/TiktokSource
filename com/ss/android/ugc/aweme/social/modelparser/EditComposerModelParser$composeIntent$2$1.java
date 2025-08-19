package com.ss.android.ugc.aweme.social.modelparser;

import android.content.Intent;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeIntent$2$1", f = "EditComposerModelParser.kt", i = {0, 0, 1, 2, 3, 4, 5, 6, 7}, l = {150, 155, BalanceExecutionNormalLow.ID, 161, 166, 168, 170, 173}, m = "invokeSuspend", n = {"$this$launch", "intent", "intent", "intent", "intent", "intent", "intent", "intent", "intent"}, s = {"L$0", "L$1", "L$0", "L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes5.dex */
public final class EditComposerModelParser$composeIntent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Intent> $continuation;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ EditComposerModelParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerModelParser$composeIntent$2$1(EditComposerModelParser editComposerModelParser, CancellableContinuation<? super Intent> cancellableContinuation, Continuation<? super EditComposerModelParser$composeIntent$2$1> continuation) {
        super(2, continuation);
        this.this$0 = editComposerModelParser;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EditComposerModelParser$composeIntent$2$1 editComposerModelParser$composeIntent$2$1 = new EditComposerModelParser$composeIntent$2$1(this.this$0, this.$continuation, continuation);
        editComposerModelParser$composeIntent$2$1.L$0 = obj;
        return editComposerModelParser$composeIntent$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011d A[LOOP:1: B:27:0x0117->B:29:0x011d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0807  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x081c  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0145 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0847 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0955 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0977 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x09a6  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x09e1  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0a72  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0b4b  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0b9e  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0bb8  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0bbe  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0bc2  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0bc5  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0bc9  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0bcc  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0bcf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0369  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r89) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 3048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser$composeIntent$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
