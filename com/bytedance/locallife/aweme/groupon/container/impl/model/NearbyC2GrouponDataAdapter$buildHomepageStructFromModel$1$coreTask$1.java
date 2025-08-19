package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C972460bIv;
import X.C973460bKX;
import X.C973690bKu;
import X.C975700bO9;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$coreTask$1", f = "NearbyC2GrouponDataAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$coreTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973690bKu $model;
    public final /* synthetic */ NearbyPageType $pageType;
    public final /* synthetic */ C975700bO9 $params;
    public final /* synthetic */ C973460bKX $struct;
    public final /* synthetic */ C972460bIv $trace;
    public int label;
    public final /* synthetic */ NearbyC2GrouponDataAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$coreTask$1(C972460bIv c972460bIv, NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter, C973460bKX c973460bKX, C973690bKu c973690bKu, C975700bO9 c975700bO9, NearbyPageType nearbyPageType, Continuation<? super NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$coreTask$1> continuation) {
        super(2, continuation);
        this.$trace = c972460bIv;
        this.this$0 = nearbyC2GrouponDataAdapter;
        this.$struct = c973460bKX;
        this.$model = c973690bKu;
        this.$params = c975700bO9;
        this.$pageType = nearbyPageType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$coreTask$1(this.$trace, this.this$0, this.$struct, this.$model, this.$params, this.$pageType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04d9 A[LOOP:5: B:283:0x04d3->B:285:0x04d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x057a A[Catch: all -> 0x062b, TryCatch #3 {all -> 0x062b, blocks: (B:301:0x0551, B:303:0x0558, B:305:0x0566, B:307:0x0570, B:308:0x0574, B:310:0x057a, B:311:0x057c, B:313:0x0580, B:336:0x05cf, B:338:0x05d7, B:340:0x05df, B:342:0x05e6, B:344:0x05ec, B:345:0x05f3, B:347:0x05ff, B:348:0x0603, B:350:0x060d, B:351:0x060f, B:353:0x061c, B:354:0x0620, B:317:0x058d, B:319:0x0593, B:320:0x0599, B:322:0x059d, B:323:0x059f, B:325:0x05af, B:327:0x05b7, B:329:0x05bd, B:330:0x05c2), top: B:440:0x0551 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0580 A[Catch: all -> 0x062b, TryCatch #3 {all -> 0x062b, blocks: (B:301:0x0551, B:303:0x0558, B:305:0x0566, B:307:0x0570, B:308:0x0574, B:310:0x057a, B:311:0x057c, B:313:0x0580, B:336:0x05cf, B:338:0x05d7, B:340:0x05df, B:342:0x05e6, B:344:0x05ec, B:345:0x05f3, B:347:0x05ff, B:348:0x0603, B:350:0x060d, B:351:0x060f, B:353:0x061c, B:354:0x0620, B:317:0x058d, B:319:0x0593, B:320:0x0599, B:322:0x059d, B:323:0x059f, B:325:0x05af, B:327:0x05b7, B:329:0x05bd, B:330:0x05c2), top: B:440:0x0551 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x05d7 A[Catch: all -> 0x062b, TryCatch #3 {all -> 0x062b, blocks: (B:301:0x0551, B:303:0x0558, B:305:0x0566, B:307:0x0570, B:308:0x0574, B:310:0x057a, B:311:0x057c, B:313:0x0580, B:336:0x05cf, B:338:0x05d7, B:340:0x05df, B:342:0x05e6, B:344:0x05ec, B:345:0x05f3, B:347:0x05ff, B:348:0x0603, B:350:0x060d, B:351:0x060f, B:353:0x061c, B:354:0x0620, B:317:0x058d, B:319:0x0593, B:320:0x0599, B:322:0x059d, B:323:0x059f, B:325:0x05af, B:327:0x05b7, B:329:0x05bd, B:330:0x05c2), top: B:440:0x0551 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x05ff A[Catch: all -> 0x062b, TryCatch #3 {all -> 0x062b, blocks: (B:301:0x0551, B:303:0x0558, B:305:0x0566, B:307:0x0570, B:308:0x0574, B:310:0x057a, B:311:0x057c, B:313:0x0580, B:336:0x05cf, B:338:0x05d7, B:340:0x05df, B:342:0x05e6, B:344:0x05ec, B:345:0x05f3, B:347:0x05ff, B:348:0x0603, B:350:0x060d, B:351:0x060f, B:353:0x061c, B:354:0x0620, B:317:0x058d, B:319:0x0593, B:320:0x0599, B:322:0x059d, B:323:0x059f, B:325:0x05af, B:327:0x05b7, B:329:0x05bd, B:330:0x05c2), top: B:440:0x0551 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x060d A[Catch: all -> 0x062b, TryCatch #3 {all -> 0x062b, blocks: (B:301:0x0551, B:303:0x0558, B:305:0x0566, B:307:0x0570, B:308:0x0574, B:310:0x057a, B:311:0x057c, B:313:0x0580, B:336:0x05cf, B:338:0x05d7, B:340:0x05df, B:342:0x05e6, B:344:0x05ec, B:345:0x05f3, B:347:0x05ff, B:348:0x0603, B:350:0x060d, B:351:0x060f, B:353:0x061c, B:354:0x0620, B:317:0x058d, B:319:0x0593, B:320:0x0599, B:322:0x059d, B:323:0x059f, B:325:0x05af, B:327:0x05b7, B:329:0x05bd, B:330:0x05c2), top: B:440:0x0551 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x061c A[Catch: all -> 0x062b, TryCatch #3 {all -> 0x062b, blocks: (B:301:0x0551, B:303:0x0558, B:305:0x0566, B:307:0x0570, B:308:0x0574, B:310:0x057a, B:311:0x057c, B:313:0x0580, B:336:0x05cf, B:338:0x05d7, B:340:0x05df, B:342:0x05e6, B:344:0x05ec, B:345:0x05f3, B:347:0x05ff, B:348:0x0603, B:350:0x060d, B:351:0x060f, B:353:0x061c, B:354:0x0620, B:317:0x058d, B:319:0x0593, B:320:0x0599, B:322:0x059d, B:323:0x059f, B:325:0x05af, B:327:0x05b7, B:329:0x05bd, B:330:0x05c2), top: B:440:0x0551 }] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0473 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0252 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 1921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$coreTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
