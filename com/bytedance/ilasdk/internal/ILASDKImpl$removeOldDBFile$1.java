package com.bytedance.ilasdk.internal;

import X.C1775490wC8;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ilasdk.internal.ILASDKImpl$removeOldDBFile$1", f = "ILASDKImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class ILASDKImpl$removeOldDBFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ILASDKImpl$removeOldDBFile$1(Continuation<? super ILASDKImpl$removeOldDBFile$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILASDKImpl$removeOldDBFile$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        String canonicalPath;
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ILASDKImpl.LIZIZ.getClass();
                File parentFile = ILASDKImpl.LJI().getDatabasePath("foo").getParentFile();
                objCreateFailure = null;
                if (parentFile == null) {
                    canonicalPath = null;
                } else {
                    canonicalPath = parentFile.getCanonicalPath();
                }
                File file = new File(Intrinsics.stringPlus(Intrinsics.stringPlus(canonicalPath, File.separator), "scan.db"));
                if (file.exists()) {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
                    if (c1775490wC8 != null) {
                        int iSwigValue = LogSeverity.kLogInfo.swigValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delete db file status: ");
                        if (zCom_ss_android_ugc_aweme_lancet_FileLancet_delete) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        sb.append(", path: ");
                        sb.append((Object) file.getAbsolutePath());
                        c1775490wC8.Log(iSwigValue, "ILASDK", StringBuilderCache.release(sb));
                        objCreateFailure = Unit.INSTANCE;
                    }
                } else {
                    C1775490wC8 c1775490wC82 = ILASDKImpl.LJIIJJI;
                    if (c1775490wC82 != null) {
                        int iSwigValue2 = LogSeverity.kLogWarn.swigValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("path: ");
                        sb2.append((Object) file.getAbsolutePath());
                        sb2.append(" not exists");
                        c1775490wC82.Log(iSwigValue2, "ILASDK", StringBuilderCache.release(sb2));
                        objCreateFailure = Unit.INSTANCE;
                    }
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ila.in.ILASDKImpl$removeOldDBFile$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ILASDKImpl.LIZIZ.getClass();
                C1775490wC8 c1775490wC83 = ILASDKImpl.LJIIJJI;
                if (c1775490wC83 != null) {
                    c1775490wC83.Log(LogSeverity.kLogError.swigValue(), "ILASDK", Intrinsics.stringPlus("removeOldDBFile failed!!!, message: ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
