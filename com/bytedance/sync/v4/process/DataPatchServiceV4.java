package com.bytedance.sync.v4.process;

import X.C14U4;
import X.C20332614aP;
import X.C20333714aa;
import X.C20334514ai;
import X.InterfaceC20333014aT;
import X.InterfaceC20333514aY;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.model.DataType;
import com.bytedance.sync.v4.notify.MsgNotifierV4;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes37.dex */
public final class DataPatchServiceV4 implements C14U4 {
    public final Context a;
    public final MsgNotifierV4 b;
    public final String c;
    public final Lazy d;
    public final Lazy e;
    public InterfaceC20333014aT f;

    @Override // X.C14U4
    public final void LJJLIIIJ(final Set<Long> syncIds) {
        Intrinsics.checkNotNullParameter(syncIds, "syncIds");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append("notify patch ");
        sb.append(syncIds);
        C20332614aP.LIZJ(StringBuilderCache.release(sb));
        ((Handler) this.d.getValue()).post(new Runnable() { // from class: X.14at
            /* JADX WARN: Code restructure failed: missing block: B:241:0x0670, code lost:
            
                if (r1 == '@') goto L613;
             */
            /* JADX WARN: Code restructure failed: missing block: B:245:0x0676, code lost:
            
                r5 = com.bytedance.memoryx.StringBuilderCache.get();
                r5.append("Invalid patch mode '");
                r5.append(r1);
                r5.append("' in: ");
                r5.append(r14);
             */
            /* JADX WARN: Code restructure failed: missing block: B:246:0x0693, code lost:
            
                throw new java.lang.IllegalArgumentException(com.bytedance.memoryx.StringBuilderCache.release(r5));
             */
            /* JADX WARN: Code restructure failed: missing block: B:493:0x0ddf, code lost:
            
                if (r18 == false) goto L584;
             */
            /* JADX WARN: Removed duplicated region for block: B:103:0x0388 A[Catch: UnsupportedEncodingException -> 0x041e, TRY_ENTER, TRY_LEAVE, TryCatch #42 {UnsupportedEncodingException -> 0x041e, blocks: (B:97:0x033e, B:103:0x0388), top: B:573:0x033e }] */
            /* JADX WARN: Removed duplicated region for block: B:118:0x03e0  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:276:0x06fe  */
            /* JADX WARN: Removed duplicated region for block: B:278:0x070b A[Catch: all -> 0x0cd7, TRY_ENTER, TryCatch #30 {all -> 0x0cd7, blocks: (B:274:0x06f8, B:278:0x070b, B:279:0x0714, B:286:0x075a, B:289:0x0778, B:290:0x077c, B:293:0x0793, B:301:0x0818, B:309:0x0883, B:313:0x08a8, B:318:0x08bb, B:308:0x086f, B:300:0x07fa), top: B:550:0x06f8 }] */
            /* JADX WARN: Removed duplicated region for block: B:329:0x0905 A[Catch: all -> 0x0aa6, TRY_LEAVE, TryCatch #2 {all -> 0x0aa6, blocks: (B:327:0x08fd, B:329:0x0905), top: B:499:0x08fd }] */
            /* JADX WARN: Removed duplicated region for block: B:356:0x0a1d A[Catch: all -> 0x0cd5, TryCatch #27 {all -> 0x0cd5, blocks: (B:446:0x0c97, B:448:0x0c9b, B:450:0x0ca0, B:452:0x0ca5, B:455:0x0cae, B:462:0x0cbd, B:463:0x0cc8, B:333:0x0921, B:335:0x0925, B:336:0x093f, B:338:0x0943, B:340:0x094c, B:342:0x095a, B:344:0x0962, B:346:0x0983, B:348:0x09a9, B:349:0x09b7, B:351:0x09d1, B:353:0x09db, B:354:0x09f9, B:356:0x0a1d, B:357:0x0a2a, B:359:0x0a30, B:361:0x0a4a, B:363:0x0a58, B:365:0x0a7a, B:367:0x0a88, B:364:0x0a73, B:368:0x0a8f, B:370:0x0a95, B:385:0x0ab2, B:386:0x0ac0, B:388:0x0ac6, B:390:0x0ade, B:392:0x0aec, B:399:0x0b16, B:401:0x0b1d, B:403:0x0b42, B:405:0x0b48, B:444:0x0c77, B:406:0x0b73, B:410:0x0b8b, B:412:0x0b97, B:414:0x0b9e, B:416:0x0ba4, B:425:0x0bce, B:423:0x0bbe, B:424:0x0bc6, B:426:0x0bd4, B:428:0x0be6, B:429:0x0beb, B:430:0x0bf5, B:432:0x0bfb, B:434:0x0c07, B:436:0x0c11, B:440:0x0c40, B:442:0x0c44, B:437:0x0c32, B:439:0x0c38, B:409:0x0b80, B:402:0x0b31, B:443:0x0c6d, B:396:0x0b0c, B:445:0x0c7b), top: B:546:0x0c9b }] */
            /* JADX WARN: Removed duplicated region for block: B:359:0x0a30 A[Catch: all -> 0x0cd5, TryCatch #27 {all -> 0x0cd5, blocks: (B:446:0x0c97, B:448:0x0c9b, B:450:0x0ca0, B:452:0x0ca5, B:455:0x0cae, B:462:0x0cbd, B:463:0x0cc8, B:333:0x0921, B:335:0x0925, B:336:0x093f, B:338:0x0943, B:340:0x094c, B:342:0x095a, B:344:0x0962, B:346:0x0983, B:348:0x09a9, B:349:0x09b7, B:351:0x09d1, B:353:0x09db, B:354:0x09f9, B:356:0x0a1d, B:357:0x0a2a, B:359:0x0a30, B:361:0x0a4a, B:363:0x0a58, B:365:0x0a7a, B:367:0x0a88, B:364:0x0a73, B:368:0x0a8f, B:370:0x0a95, B:385:0x0ab2, B:386:0x0ac0, B:388:0x0ac6, B:390:0x0ade, B:392:0x0aec, B:399:0x0b16, B:401:0x0b1d, B:403:0x0b42, B:405:0x0b48, B:444:0x0c77, B:406:0x0b73, B:410:0x0b8b, B:412:0x0b97, B:414:0x0b9e, B:416:0x0ba4, B:425:0x0bce, B:423:0x0bbe, B:424:0x0bc6, B:426:0x0bd4, B:428:0x0be6, B:429:0x0beb, B:430:0x0bf5, B:432:0x0bfb, B:434:0x0c07, B:436:0x0c11, B:440:0x0c40, B:442:0x0c44, B:437:0x0c32, B:439:0x0c38, B:409:0x0b80, B:402:0x0b31, B:443:0x0c6d, B:396:0x0b0c, B:445:0x0c7b), top: B:546:0x0c9b }] */
            /* JADX WARN: Removed duplicated region for block: B:364:0x0a73 A[Catch: all -> 0x0cd5, TryCatch #27 {all -> 0x0cd5, blocks: (B:446:0x0c97, B:448:0x0c9b, B:450:0x0ca0, B:452:0x0ca5, B:455:0x0cae, B:462:0x0cbd, B:463:0x0cc8, B:333:0x0921, B:335:0x0925, B:336:0x093f, B:338:0x0943, B:340:0x094c, B:342:0x095a, B:344:0x0962, B:346:0x0983, B:348:0x09a9, B:349:0x09b7, B:351:0x09d1, B:353:0x09db, B:354:0x09f9, B:356:0x0a1d, B:357:0x0a2a, B:359:0x0a30, B:361:0x0a4a, B:363:0x0a58, B:365:0x0a7a, B:367:0x0a88, B:364:0x0a73, B:368:0x0a8f, B:370:0x0a95, B:385:0x0ab2, B:386:0x0ac0, B:388:0x0ac6, B:390:0x0ade, B:392:0x0aec, B:399:0x0b16, B:401:0x0b1d, B:403:0x0b42, B:405:0x0b48, B:444:0x0c77, B:406:0x0b73, B:410:0x0b8b, B:412:0x0b97, B:414:0x0b9e, B:416:0x0ba4, B:425:0x0bce, B:423:0x0bbe, B:424:0x0bc6, B:426:0x0bd4, B:428:0x0be6, B:429:0x0beb, B:430:0x0bf5, B:432:0x0bfb, B:434:0x0c07, B:436:0x0c11, B:440:0x0c40, B:442:0x0c44, B:437:0x0c32, B:439:0x0c38, B:409:0x0b80, B:402:0x0b31, B:443:0x0c6d, B:396:0x0b0c, B:445:0x0c7b), top: B:546:0x0c9b }] */
            /* JADX WARN: Removed duplicated region for block: B:429:0x0beb A[Catch: all -> 0x0cd5, TryCatch #27 {all -> 0x0cd5, blocks: (B:446:0x0c97, B:448:0x0c9b, B:450:0x0ca0, B:452:0x0ca5, B:455:0x0cae, B:462:0x0cbd, B:463:0x0cc8, B:333:0x0921, B:335:0x0925, B:336:0x093f, B:338:0x0943, B:340:0x094c, B:342:0x095a, B:344:0x0962, B:346:0x0983, B:348:0x09a9, B:349:0x09b7, B:351:0x09d1, B:353:0x09db, B:354:0x09f9, B:356:0x0a1d, B:357:0x0a2a, B:359:0x0a30, B:361:0x0a4a, B:363:0x0a58, B:365:0x0a7a, B:367:0x0a88, B:364:0x0a73, B:368:0x0a8f, B:370:0x0a95, B:385:0x0ab2, B:386:0x0ac0, B:388:0x0ac6, B:390:0x0ade, B:392:0x0aec, B:399:0x0b16, B:401:0x0b1d, B:403:0x0b42, B:405:0x0b48, B:444:0x0c77, B:406:0x0b73, B:410:0x0b8b, B:412:0x0b97, B:414:0x0b9e, B:416:0x0ba4, B:425:0x0bce, B:423:0x0bbe, B:424:0x0bc6, B:426:0x0bd4, B:428:0x0be6, B:429:0x0beb, B:430:0x0bf5, B:432:0x0bfb, B:434:0x0c07, B:436:0x0c11, B:440:0x0c40, B:442:0x0c44, B:437:0x0c32, B:439:0x0c38, B:409:0x0b80, B:402:0x0b31, B:443:0x0c6d, B:396:0x0b0c, B:445:0x0c7b), top: B:546:0x0c9b }] */
            /* JADX WARN: Removed duplicated region for block: B:443:0x0c6d A[Catch: all -> 0x0cd5, TryCatch #27 {all -> 0x0cd5, blocks: (B:446:0x0c97, B:448:0x0c9b, B:450:0x0ca0, B:452:0x0ca5, B:455:0x0cae, B:462:0x0cbd, B:463:0x0cc8, B:333:0x0921, B:335:0x0925, B:336:0x093f, B:338:0x0943, B:340:0x094c, B:342:0x095a, B:344:0x0962, B:346:0x0983, B:348:0x09a9, B:349:0x09b7, B:351:0x09d1, B:353:0x09db, B:354:0x09f9, B:356:0x0a1d, B:357:0x0a2a, B:359:0x0a30, B:361:0x0a4a, B:363:0x0a58, B:365:0x0a7a, B:367:0x0a88, B:364:0x0a73, B:368:0x0a8f, B:370:0x0a95, B:385:0x0ab2, B:386:0x0ac0, B:388:0x0ac6, B:390:0x0ade, B:392:0x0aec, B:399:0x0b16, B:401:0x0b1d, B:403:0x0b42, B:405:0x0b48, B:444:0x0c77, B:406:0x0b73, B:410:0x0b8b, B:412:0x0b97, B:414:0x0b9e, B:416:0x0ba4, B:425:0x0bce, B:423:0x0bbe, B:424:0x0bc6, B:426:0x0bd4, B:428:0x0be6, B:429:0x0beb, B:430:0x0bf5, B:432:0x0bfb, B:434:0x0c07, B:436:0x0c11, B:440:0x0c40, B:442:0x0c44, B:437:0x0c32, B:439:0x0c38, B:409:0x0b80, B:402:0x0b31, B:443:0x0c6d, B:396:0x0b0c, B:445:0x0c7b), top: B:546:0x0c9b }] */
            /* JADX WARN: Removed duplicated region for block: B:463:0x0cc8 A[Catch: all -> 0x0cd5, TRY_LEAVE, TryCatch #27 {all -> 0x0cd5, blocks: (B:446:0x0c97, B:448:0x0c9b, B:450:0x0ca0, B:452:0x0ca5, B:455:0x0cae, B:462:0x0cbd, B:463:0x0cc8, B:333:0x0921, B:335:0x0925, B:336:0x093f, B:338:0x0943, B:340:0x094c, B:342:0x095a, B:344:0x0962, B:346:0x0983, B:348:0x09a9, B:349:0x09b7, B:351:0x09d1, B:353:0x09db, B:354:0x09f9, B:356:0x0a1d, B:357:0x0a2a, B:359:0x0a30, B:361:0x0a4a, B:363:0x0a58, B:365:0x0a7a, B:367:0x0a88, B:364:0x0a73, B:368:0x0a8f, B:370:0x0a95, B:385:0x0ab2, B:386:0x0ac0, B:388:0x0ac6, B:390:0x0ade, B:392:0x0aec, B:399:0x0b16, B:401:0x0b1d, B:403:0x0b42, B:405:0x0b48, B:444:0x0c77, B:406:0x0b73, B:410:0x0b8b, B:412:0x0b97, B:414:0x0b9e, B:416:0x0ba4, B:425:0x0bce, B:423:0x0bbe, B:424:0x0bc6, B:426:0x0bd4, B:428:0x0be6, B:429:0x0beb, B:430:0x0bf5, B:432:0x0bfb, B:434:0x0c07, B:436:0x0c11, B:440:0x0c40, B:442:0x0c44, B:437:0x0c32, B:439:0x0c38, B:409:0x0b80, B:402:0x0b31, B:443:0x0c6d, B:396:0x0b0c, B:445:0x0c7b), top: B:546:0x0c9b }] */
            /* JADX WARN: Removed duplicated region for block: B:492:0x0daf A[LOOP:4: B:42:0x011e->B:492:0x0daf, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:536:0x038f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:546:0x0c9b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:565:0x0351 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:571:0x039e A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:596:0x0d48 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:635:0x0a88 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:637:0x08c4 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:672:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:94:0x0315  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0317 A[Catch: UnsupportedEncodingException -> 0x0d0b, TRY_ENTER, TryCatch #19 {UnsupportedEncodingException -> 0x0d0b, blocks: (B:91:0x030f, B:96:0x0320, B:95:0x0317), top: B:530:0x030f }] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException, java.security.NoSuchAlgorithmException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 3555
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20335614at.run():void");
            }
        });
    }

    public DataPatchServiceV4(Context context, MsgNotifierV4 notifier) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        this.a = context;
        this.b = notifier;
        this.c = "[DataPatchServiceV4] ";
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(78));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(77));
    }

    public final void LJJIIZI(List<C20334514ai> list, C20333714aa c20333714aa, C20333714aa c20333714aa2) {
        String str;
        for (C20334514ai c20334514ai : list) {
            if (c20334514ai.LJIIIIZZ == DataType.FILE_PATH) {
                try {
                    InterfaceC20333514aY interfaceC20333514aY = (InterfaceC20333514aY) this.e.getValue();
                    byte[] bArr = c20334514ai.LJ;
                    Intrinsics.checkNotNullExpressionValue(bArr, "it.data");
                    interfaceC20333514aY.deleteFile(new String(bArr, Charsets.UTF_8));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.DataPatchServiceV4", "tryDeleteFiles", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        if (c20333714aa != null) {
            DataType dataType = c20333714aa.LJIIIIZZ;
            DataType dataType2 = DataType.FILE_PATH;
            if (dataType == dataType2) {
                try {
                    byte[] bArr2 = c20333714aa.LJFF;
                    Intrinsics.checkNotNullExpressionValue(bArr2, "originalSnapshot.data");
                    Charset charset = Charsets.UTF_8;
                    String str2 = new String(bArr2, charset);
                    if (c20333714aa2.LJIIIIZZ == dataType2) {
                        byte[] bArr3 = c20333714aa2.LJFF;
                        Intrinsics.checkNotNullExpressionValue(bArr3, "snapshot.data");
                        str = new String(bArr3, charset);
                    } else {
                        str = null;
                    }
                    if (!TextUtils.equals(str, str2)) {
                        ((InterfaceC20333514aY) this.e.getValue()).deleteFile(str2);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sy.v4.pro3.DataPatchServiceV4", "tryDeleteFiles", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
        }
        ((ArrayList) list).clear();
    }
}
