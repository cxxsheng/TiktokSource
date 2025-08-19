package com.ss.android.ugc.aweme.aigc.net;

import X.C1382910lyw;
import X.C1G59;
import X.C2268221DjV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.ab.AigcCoreAuthKeyOptimize;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class AigcCoreUpload {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(String str, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C1382910lyw.LJI(new ALambdaS135S1100000_9(str, (String) safeContinuation, (Continuation<? super UploadAIGCConfig>) 5), new ALambdaS130S1100000_4(str, (String) safeContinuation, (Continuation<? super UploadAIGCConfig>) 1), !((Boolean) AigcCoreAuthKeyOptimize.LIZ.getValue()).booleanValue());
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public static Object LIZJ(String str, List list, UploadAIGCConfig uploadAIGCConfig, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AigcCoreUpload$uploadFilesInGroups$2$1(list, cancellableContinuationImpl, str, uploadAIGCConfig, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Object LIZIZ(final String str, List list, UploadAIGCConfig uploadAIGCConfig, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcCoreUpload uploadFileToServer ");
        sb.append(str);
        sb.append(' ');
        sb.append(list);
        sb.append(' ');
        sb.append(uploadAIGCConfig);
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
        try {
            BDImageXUploader bDImageXUploader = new BDImageXUploader();
            bDImageXUploader.setUploadDomain(uploadAIGCConfig.getImageHostName());
            STSAuthConfig authorization2 = uploadAIGCConfig.getAuthorization2();
            Intrinsics.checkNotNull(authorization2);
            bDImageXUploader.setTopAccessKey(authorization2.getAccessKeyId());
            STSAuthConfig authorization22 = uploadAIGCConfig.getAuthorization2();
            Intrinsics.checkNotNull(authorization22);
            bDImageXUploader.setTopSecretKey(authorization22.getSecretAccessKey());
            STSAuthConfig authorization23 = uploadAIGCConfig.getAuthorization2();
            Intrinsics.checkNotNull(authorization23);
            bDImageXUploader.setTopSessionToken(authorization23.getSessionToken());
            bDImageXUploader.setServiceID("hv477ye453");
            bDImageXUploader.setFilePath(list.size(), (String[]) list.toArray(new String[0]));
            bDImageXUploader.setOpenBoe(C2268221DjV.LIZ().LJLI().isBOEEnable());
            bDImageXUploader.setMaxConcurrentFileNum(3);
            bDImageXUploader.setFileRetryCount(1);
            int size = list.size();
            final String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = "";
            }
            bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.0Kn2
                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final int imageXUploadCheckNetState(int i2, int i3) {
                    return 1;
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onLog(int i2, int i3, String str2) {
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onNotify(int i2, long j, BDImageXInfo bDImageXInfo) {
                    Long lValueOf;
                    String str2;
                    Long lValueOf2;
                    Long lValueOf3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            String str3 = null;
                            if (i2 != 2) {
                                if (i2 != 6) {
                                    if (i2 == 7) {
                                        ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("uploadFileToServer ");
                                        sb2.append(str);
                                        sb2.append(" MsgIsSingleImageFail ");
                                        sb2.append(j);
                                        sb2.append(' ');
                                        if (bDImageXInfo != null) {
                                            lValueOf3 = Long.valueOf(bDImageXInfo.mErrorCode);
                                        } else {
                                            lValueOf3 = null;
                                        }
                                        sb2.append(lValueOf3);
                                        sb2.append(' ');
                                        if (bDImageXInfo != null) {
                                            str3 = bDImageXInfo.mErrorMsg;
                                        }
                                        sb2.append(str3);
                                        C1G59.LJIILIIL(aigcCore2, StringBuilderCache.release(sb2));
                                        return;
                                    }
                                    return;
                                }
                                ToolsLogBusiness.AigcCore aigcCore3 = ToolsLogBusiness.AigcCore.INSTANCE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("uploadFileToServer ");
                                sb3.append(str);
                                sb3.append(" MsgIsSingleImageComplete");
                                C1G59.LJIILIIL(aigcCore3, StringBuilderCache.release(sb3));
                                if (bDImageXInfo == null || bDImageXInfo.mFileIndex <= -1) {
                                    return;
                                }
                                String mImageTosKey = bDImageXInfo.mImageTosKey;
                                Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
                                if (!(!StringsKt__StringsKt.isBlank(mImageTosKey))) {
                                    return;
                                }
                                String[] strArr2 = strArr;
                                int i3 = bDImageXInfo.mFileIndex;
                                String mImageTosKey2 = bDImageXInfo.mImageTosKey;
                                Intrinsics.checkNotNullExpressionValue(mImageTosKey2, "mImageTosKey");
                                strArr2[i3] = mImageTosKey2;
                                return;
                            }
                            ToolsLogBusiness.AigcCore aigcCore4 = ToolsLogBusiness.AigcCore.INSTANCE;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("uploadFileToServer ");
                            sb4.append(str);
                            sb4.append(" MsgIsFail ");
                            sb4.append(j);
                            sb4.append(' ');
                            if (bDImageXInfo != null) {
                                lValueOf = Long.valueOf(bDImageXInfo.mErrorCode);
                            } else {
                                lValueOf = null;
                            }
                            sb4.append(lValueOf);
                            sb4.append(' ');
                            if (bDImageXInfo != null) {
                                str2 = bDImageXInfo.mErrorMsg;
                            } else {
                                str2 = null;
                            }
                            sb4.append(str2);
                            C1G59.LJIILIIL(aigcCore4, StringBuilderCache.release(sb4));
                            Continuation<String[]> continuation2 = safeContinuation;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("MsgIsFail ");
                            sb5.append(str);
                            sb5.append(" errorCode=");
                            if (bDImageXInfo != null) {
                                lValueOf2 = Long.valueOf(bDImageXInfo.mErrorCode);
                            } else {
                                lValueOf2 = null;
                            }
                            sb5.append(lValueOf2);
                            sb5.append(' ');
                            if (bDImageXInfo != null) {
                                str3 = bDImageXInfo.mErrorMsg;
                            }
                            sb5.append(str3);
                            Object objCreateFailure = ResultKt.createFailure(new UploadTaskException.UploadImageException(StringBuilderCache.release(sb5)));
                            Result.m1866constructorimpl(objCreateFailure);
                            continuation2.resumeWith(objCreateFailure);
                            return;
                        }
                        ToolsLogBusiness.AigcCore aigcCore5 = ToolsLogBusiness.AigcCore.INSTANCE;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("uploadFileToServer ");
                        sb6.append(str);
                        sb6.append(" MsgIsUpdateProgress");
                        C1G59.LJIILIIL(aigcCore5, StringBuilderCache.release(sb6));
                        return;
                    }
                    ToolsLogBusiness.AigcCore aigcCore6 = ToolsLogBusiness.AigcCore.INSTANCE;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("uploadFileToServer ");
                    sb7.append(str);
                    sb7.append(" MsgIsComplete");
                    C1G59.LJIILIIL(aigcCore6, StringBuilderCache.release(sb7));
                    Continuation<String[]> continuation3 = safeContinuation;
                    String[] strArr3 = strArr;
                    Result.m1866constructorimpl(strArr3);
                    continuation3.resumeWith(strArr3);
                }
            });
            bDImageXUploader.start();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.ne.aig12", "upfitser1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error ");
            sb2.append(th.getMessage());
            Object objCreateFailure = ResultKt.createFailure(new IllegalStateException(StringBuilderCache.release(sb2)));
            Result.m1866constructorimpl(objCreateFailure);
            safeContinuation.resumeWith(objCreateFailure);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
