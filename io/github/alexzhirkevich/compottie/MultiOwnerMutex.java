package io.github.alexzhirkevich.compottie;

import X.C547960LUh;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes6.dex */
public final class MultiOwnerMutex {
    public final Mutex LIZ = MutexKt.Mutex$default(false, 1, null);
    public final Map<Object, C547960LUh> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|2|(2:4|(1:6)(1:15))(0)|7|(1:80)|(1:(1:(1:(1:(1:(6:14|78|63|(1:65)|66|67)(2:16|17))(6:18|74|46|(1:48)|49|50))(5:19|20|41|42|(1:44)(6:45|74|46|(0)|49|50)))(8:21|76|22|38|(1:40)|41|42|(0)(0)))(1:25))(2:26|(1:28)(1:29))|82|30|(1:32)|33|34|84|35|(1:37)|38|(0)|41|42|(0)(0)|(2:(0)|(1:86))) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x013a, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127 A[Catch: all -> 0x0130, TRY_LEAVE, TryCatch #0 {all -> 0x0130, blocks: (B:46:0x011f, B:48:0x0127), top: B:74:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0151 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015a A[Catch: all -> 0x0163, TRY_LEAVE, TryCatch #2 {all -> 0x0163, blocks: (B:63:0x0152, B:65:0x015a), top: B:78:0x0152 }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v8, types: [io.github.alexzhirkevich.compottie.MultiOwnerMutex, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object LIZ(java.lang.Object r14, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r15, kotlin.coroutines.Continuation<? super T> r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.MultiOwnerMutex.LIZ(java.lang.Object, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
