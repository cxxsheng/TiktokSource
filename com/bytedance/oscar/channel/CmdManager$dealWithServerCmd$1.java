package com.bytedance.oscar.channel;

import X.C823920WDr;
import com.bytedance.oscar.channel.model.ClientCmd;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes14.dex */
public final class CmdManager$dealWithServerCmd$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ClientCmd c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ CountDownLatch e;

    public CmdManager$dealWithServerCmd$1(boolean z, String str, ClientCmd clientCmd, boolean z2, CountDownLatch countDownLatch) {
        this.a = z;
        this.b = str;
        this.c = clientCmd;
        this.d = z2;
        this.e = countDownLatch;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05ec A[Catch: all -> 0x088e, TryCatch #3 {all -> 0x088e, blocks: (B:51:0x01d4, B:52:0x01d8, B:50:0x01ce, B:68:0x024b, B:70:0x0252, B:72:0x025e, B:74:0x0264, B:75:0x026b, B:77:0x0275, B:78:0x0281, B:80:0x02c9, B:82:0x02cf, B:84:0x02d5, B:85:0x02d9, B:87:0x02df, B:89:0x02e5, B:90:0x02e9, B:92:0x02ef, B:94:0x02f5, B:95:0x02f9, B:97:0x02ff, B:99:0x0305, B:135:0x03ae, B:136:0x03b3, B:137:0x03bc, B:102:0x030e, B:104:0x0319, B:106:0x0338, B:108:0x0346, B:109:0x034a, B:114:0x0352, B:116:0x0356, B:117:0x0379, B:128:0x0398, B:130:0x039f, B:138:0x03c5, B:140:0x03ce, B:142:0x03da, B:143:0x03de, B:148:0x03eb, B:149:0x03ef, B:151:0x03f3, B:153:0x0406, B:155:0x040c, B:157:0x0412, B:159:0x0418, B:160:0x041c, B:161:0x041e, B:162:0x0446, B:164:0x044e, B:166:0x0454, B:167:0x0457, B:168:0x0467, B:170:0x046f, B:171:0x0489, B:173:0x0491, B:175:0x04a5, B:177:0x04ac, B:179:0x04b2, B:181:0x04bc, B:182:0x04bf, B:184:0x04f3, B:186:0x04fd, B:188:0x050f, B:226:0x05bd, B:228:0x05d0, B:230:0x05d6, B:232:0x05dd, B:234:0x05ec, B:236:0x05f7, B:237:0x0604, B:239:0x060e, B:241:0x0614, B:242:0x0618, B:244:0x061e, B:246:0x0624, B:247:0x0628, B:249:0x062f, B:250:0x064a, B:219:0x059d, B:221:0x05aa, B:223:0x05b0, B:225:0x05b6, B:251:0x0652, B:253:0x065a, B:255:0x0679, B:256:0x0694, B:258:0x069c, B:261:0x06a7, B:263:0x06ad, B:265:0x06b3, B:267:0x06b9, B:269:0x06d4, B:271:0x06db, B:273:0x06e1, B:275:0x06ef, B:277:0x06fb, B:278:0x06fe, B:279:0x0707, B:281:0x070d, B:283:0x0713, B:285:0x071a, B:287:0x072b, B:289:0x0732, B:291:0x0738, B:293:0x0742, B:294:0x0745, B:296:0x0779, B:316:0x07f6, B:318:0x080d, B:319:0x0815, B:321:0x081d, B:323:0x0823, B:325:0x0829, B:326:0x0830, B:328:0x083e, B:330:0x0844, B:332:0x084b, B:334:0x0851, B:336:0x0866, B:338:0x086f, B:339:0x0872, B:341:0x0876, B:342:0x0880, B:38:0x01ae, B:40:0x01bc, B:41:0x01c0, B:46:0x01c8, B:298:0x0783, B:300:0x079f, B:301:0x07a4, B:303:0x07be, B:304:0x07c1, B:306:0x07d3, B:307:0x07db, B:309:0x07e3, B:311:0x07e9, B:313:0x07ef, B:118:0x037a, B:120:0x0388, B:121:0x038c, B:126:0x0394), top: B:492:0x013f, inners: #2, #5, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x064a A[Catch: all -> 0x088e, TryCatch #3 {all -> 0x088e, blocks: (B:51:0x01d4, B:52:0x01d8, B:50:0x01ce, B:68:0x024b, B:70:0x0252, B:72:0x025e, B:74:0x0264, B:75:0x026b, B:77:0x0275, B:78:0x0281, B:80:0x02c9, B:82:0x02cf, B:84:0x02d5, B:85:0x02d9, B:87:0x02df, B:89:0x02e5, B:90:0x02e9, B:92:0x02ef, B:94:0x02f5, B:95:0x02f9, B:97:0x02ff, B:99:0x0305, B:135:0x03ae, B:136:0x03b3, B:137:0x03bc, B:102:0x030e, B:104:0x0319, B:106:0x0338, B:108:0x0346, B:109:0x034a, B:114:0x0352, B:116:0x0356, B:117:0x0379, B:128:0x0398, B:130:0x039f, B:138:0x03c5, B:140:0x03ce, B:142:0x03da, B:143:0x03de, B:148:0x03eb, B:149:0x03ef, B:151:0x03f3, B:153:0x0406, B:155:0x040c, B:157:0x0412, B:159:0x0418, B:160:0x041c, B:161:0x041e, B:162:0x0446, B:164:0x044e, B:166:0x0454, B:167:0x0457, B:168:0x0467, B:170:0x046f, B:171:0x0489, B:173:0x0491, B:175:0x04a5, B:177:0x04ac, B:179:0x04b2, B:181:0x04bc, B:182:0x04bf, B:184:0x04f3, B:186:0x04fd, B:188:0x050f, B:226:0x05bd, B:228:0x05d0, B:230:0x05d6, B:232:0x05dd, B:234:0x05ec, B:236:0x05f7, B:237:0x0604, B:239:0x060e, B:241:0x0614, B:242:0x0618, B:244:0x061e, B:246:0x0624, B:247:0x0628, B:249:0x062f, B:250:0x064a, B:219:0x059d, B:221:0x05aa, B:223:0x05b0, B:225:0x05b6, B:251:0x0652, B:253:0x065a, B:255:0x0679, B:256:0x0694, B:258:0x069c, B:261:0x06a7, B:263:0x06ad, B:265:0x06b3, B:267:0x06b9, B:269:0x06d4, B:271:0x06db, B:273:0x06e1, B:275:0x06ef, B:277:0x06fb, B:278:0x06fe, B:279:0x0707, B:281:0x070d, B:283:0x0713, B:285:0x071a, B:287:0x072b, B:289:0x0732, B:291:0x0738, B:293:0x0742, B:294:0x0745, B:296:0x0779, B:316:0x07f6, B:318:0x080d, B:319:0x0815, B:321:0x081d, B:323:0x0823, B:325:0x0829, B:326:0x0830, B:328:0x083e, B:330:0x0844, B:332:0x084b, B:334:0x0851, B:336:0x0866, B:338:0x086f, B:339:0x0872, B:341:0x0876, B:342:0x0880, B:38:0x01ae, B:40:0x01bc, B:41:0x01c0, B:46:0x01c8, B:298:0x0783, B:300:0x079f, B:301:0x07a4, B:303:0x07be, B:304:0x07c1, B:306:0x07d3, B:307:0x07db, B:309:0x07e3, B:311:0x07e9, B:313:0x07ef, B:118:0x037a, B:120:0x0388, B:121:0x038c, B:126:0x0394), top: B:492:0x013f, inners: #2, #5, #12 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 3588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.channel.CmdManager$dealWithServerCmd$1.run():void");
    }

    @DebugMetadata(c = "com.bytedance.oscar.channel.CmdManager$dealWithServerCmd$1$11", f = "CmdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.oscar.channel.CmdManager$dealWithServerCmd$1$11, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public CoroutineScope p$;

        public AnonymousClass11(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(continuation);
            anonymousClass11.p$ = (CoroutineScope) obj;
            return anonymousClass11;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C823920WDr.LIZ("结束回放");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
