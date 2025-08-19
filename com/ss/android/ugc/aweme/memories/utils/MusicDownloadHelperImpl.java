package com.ss.android.ugc.aweme.memories.utils;

import X.C1387700m6f;
import X.C2268221DjV;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes24.dex */
public final class MusicDownloadHelperImpl {
    public final Map<String, AVMusic> LIZ = Collections.synchronizedMap(new HashMap());
    public final Map<String, Mutex> LIZIZ = Collections.synchronizedMap(new HashMap());
    public final byte[] LIZJ = new byte[0];

    public final AVMusic LIZJ(String str) {
        if (str != null && str.length() != 0) {
            return this.LIZ.get(str);
        }
        return null;
    }

    public final IMusicDownloadHelper$MusicDownloadStatus LIZLLL(String str) {
        if (str != null && str.length() != 0) {
            if (this.LIZ.get(str) != null) {
                return IMusicDownloadHelper$MusicDownloadStatus.EXISTED;
            }
            Mutex mutex = this.LIZIZ.get(str);
            if (mutex != null && mutex.isLocked()) {
                return IMusicDownloadHelper$MusicDownloadStatus.DOWNING;
            }
            return IMusicDownloadHelper$MusicDownloadStatus.NONE;
        }
        return IMusicDownloadHelper$MusicDownloadStatus.NONE;
    }

    public static Object LIZIZ(String str, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        C1387700m6f.LJI("MemoriesThemeVideoServiceImpl start download music");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2268221DjV.LIZ().LJLJLLL().queryMusicById(str).take(1L).flatMap(new AFunctionS462S0100000_29((Function1) AFLambdaS362S0000000_9.get$arr$(154), 16)).map(new AFunctionS462S0100000_29((Function1) AFLambdaS371S0000000_16.get$arr$(115), 16)).timeout(PastMemoryThemeVideoConfig.LIZ().LJI(), TimeUnit.SECONDS, Observable.error((Callable<? extends Throwable>) new Callable() { // from class: X.0Gqq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new RuntimeException("load music time out");
            }
        })).subscribeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS40S0100100_12(jCurrentTimeMillis, (long) cancellableContinuationImpl, (CancellableContinuation<? super AVMusic>) 20), 98), new AConsumerS116S0100000_29((Function1) new ALambdaS40S0100100_12(jCurrentTimeMillis, (long) cancellableContinuationImpl, (CancellableContinuation<? super AVMusic>) 21), 98));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2 A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #0 {all -> 0x00f7, blocks: (B:45:0x00c6, B:46:0x00c9, B:48:0x00e2), top: B:61:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r14, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.shortvideo.AVMusic> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.utils.MusicDownloadHelperImpl.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
