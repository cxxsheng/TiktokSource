package com.ss.android.ugc.gamora.editor.effectsticker.davinci;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.davinciresource.jni.HTTP_TYPE;
import com.ss.ugc.android.davinciresource.jni.HttpClientCallbackAction;
import com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate;
import com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MsgExtParam;
import com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes47.dex */
public final class DAVTTNetClientImpl extends IDAVHTTPClientDelegateWrapper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(819));

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper
    public final long getContentLength(long j) {
        Long l = (Long) ((ConcurrentHashMap) this.LIZ.getValue()).get(Long.valueOf(j));
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r17, com.ss.ugc.android.davinciresource.jni.HTTP_TYPE r18, long r19, com.ss.ugc.android.davinciresource.jni.MapStringString r21, java.lang.String r22, byte[] r23, com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void r24, com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate r25) throws android.accounts.NetworkErrorException {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.davinci.DAVTTNetClientImpl.LIZ(java.lang.String, com.ss.ugc.android.davinciresource.jni.HTTP_TYPE, long, com.ss.ugc.android.davinciresource.jni.MapStringString, java.lang.String, byte[], com.ss.ugc.android.davinciresource.jni.SWIGTYPE_p_void, com.ss.ugc.android.davinciresource.jni.HttpClientCallbackDelegate):void");
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper
    public final boolean requestNet(final String str, final HTTP_TYPE http_type, final long j, final MapStringString mapStringString, MapStringString mapStringString2, final String str2, final byte[] bArr, final SWIGTYPE_p_void sWIGTYPE_p_void, final HttpClientCallbackDelegate httpClientCallbackDelegate) {
        Task.call(new Callable() { // from class: X.1Fir
            @Override // java.util.concurrent.Callable
            public final Object call() {
                byte[] bytes;
                try {
                    this.a.LIZ(str, http_type, j, mapStringString, str2, bArr, sWIGTYPE_p_void, httpClientCallbackDelegate);
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.dav.DAVTTNetClientImpl$requestNet$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    C0S5E c0s5e = C0S5E.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("template url：");
                    sb.append(str);
                    sb.append(" error : ");
                    sb.append(e.getMessage());
                    c0s5e.LJ(StringBuilderCache.release(sb));
                    MsgExtParam msgExtParam = new MsgExtParam();
                    HTTP_TYPE http_type2 = http_type;
                    if (http_type2 == null) {
                        http_type2 = HTTP_TYPE.HTTP_GET;
                    }
                    msgExtParam.setEHttpType(http_type2);
                    msgExtParam.setUiReqId(j);
                    msgExtParam.setErrorCode(-1);
                    String message = e.getMessage();
                    if (message != null) {
                        bytes = message.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    } else {
                        bytes = "Network Failed".getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    }
                    HttpClientCallbackDelegate httpClientCallbackDelegate2 = httpClientCallbackDelegate;
                    if (httpClientCallbackDelegate2 != null) {
                        httpClientCallbackDelegate2.onCallback(sWIGTYPE_p_void, HttpClientCallbackAction.FAIL, bytes, bytes.length, msgExtParam);
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            }
        }, Task.BACKGROUND_EXECUTOR);
        return true;
    }
}
