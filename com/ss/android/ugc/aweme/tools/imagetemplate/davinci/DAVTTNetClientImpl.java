package com.ss.android.ugc.aweme.tools.imagetemplate.davinci;

import Y.ACallableS0S2700100_50;
import bolts.Task;
import com.ss.ugc.android.davinciresource.jni.HTTP_TYPE;
import com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate;
import com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes47.dex */
public final class DAVTTNetClientImpl extends IDAVHTTPClientDelegateWrapper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(703));

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper
    public final long getContentLength(long j) {
        Long l = (Long) ((ConcurrentHashMap) this.LIZ.getValue()).get(Long.valueOf(j));
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper
    public final boolean requestNet(String str, HTTP_TYPE http_type, long j, MapStringString mapStringString, MapStringString mapStringString2, String str2, byte[] bArr, SWIGTYPE_p_void sWIGTYPE_p_void, HttpClientCallbackDelegate httpClientCallbackDelegate) {
        Task.call(new ACallableS0S2700100_50(this, str, http_type, mapStringString, mapStringString2, str2, j, bArr, sWIGTYPE_p_void, httpClientCallbackDelegate, 1), Task.BACKGROUND_EXECUTOR);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r18, com.ss.ugc.android.davinciresource.jni.HTTP_TYPE r19, long r20, com.ss.ugc.android.davinciresource.jni.MapStringString r22, com.ss.ugc.android.davinciresource.jni.MapStringString r23, java.lang.String r24, byte[] r25, com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void r26, com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate r27) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DAVTTNetClientImpl.LIZ(java.lang.String, com.ss.ugc.android.davinciresource.jni.HTTP_TYPE, long, com.ss.ugc.android.davinciresource.jni.MapStringString, com.ss.ugc.android.davinciresource.jni.MapStringString, java.lang.String, byte[], com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void, com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate):void");
    }
}
