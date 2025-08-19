package com.bytedance.ies.ugc.aweme.interest.uploader.video;

import X.C0T80;
import X.C21328118Rw;
import X.C21424918mC;
import X.InterfaceC21424818mB;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.interest.uploader.image.UploadException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.uploader.video.VideoUploader$upload$1", f = "VideoUploader.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class VideoUploader$upload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC21424818mB $listener;
    public int label;
    public final /* synthetic */ C0T80 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoUploader$upload$1(C0T80 c0t80, InterfaceC21424818mB interfaceC21424818mB, Continuation<? super VideoUploader$upload$1> continuation) {
        super(2, continuation);
        this.this$0 = c0t80;
        this.$listener = interfaceC21424818mB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoUploader$upload$1(this.this$0, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            VideoUploader$upload$1$uploadAuth$1 videoUploader$upload$1$uploadAuth$1 = new VideoUploader$upload$1$uploadAuth$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, videoUploader$upload$1$uploadAuth$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            objM1875unboximpl = null;
        }
        C21328118Rw c21328118Rw = (C21328118Rw) objM1875unboximpl;
        if (c21328118Rw == null) {
            this.this$0.LIZIZ();
            this.$listener.LJ(new UploadException(Boxing.boxInt(1), "getAuth error!", null));
            return Unit.INSTANCE;
        }
        final C0T80 c0t80 = this.this$0;
        BDVideoUploader bDVideoUploader = c0t80.LJ;
        if (bDVideoUploader != null) {
            final InterfaceC21424818mB interfaceC21424818mB = this.$listener;
            bDVideoUploader.setTopAccessKey(c21328118Rw.LIZ());
            bDVideoUploader.setTopSecretKey(c21328118Rw.LIZIZ());
            bDVideoUploader.setTopSessionToken(c21328118Rw.LIZJ());
            bDVideoUploader.setSpaceName("douyin-interest");
            bDVideoUploader.setUploadDomain("vas-lf-x.snssdk.com");
            bDVideoUploader.setEnableHttps(1);
            bDVideoUploader.setEnableLogCallBack(true);
            C21424918mC c21424918mC = c0t80.LIZ;
            if (c21424918mC != null) {
                c21424918mC.LIZIZ.getClass();
                bDVideoUploader.setSliceSize(524288);
                c21424918mC.LIZIZ.getClass();
                bDVideoUploader.setFileRetryCount(1);
                c21424918mC.LIZIZ.getClass();
                bDVideoUploader.setSocketNum(1);
                c21424918mC.LIZIZ.getClass();
                bDVideoUploader.setNetworkType(403, 0);
                bDVideoUploader.setNetworkType(404, 1);
            }
            c0t80.LIZJ.getClass();
            bDVideoUploader.setPathName(null);
            bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.18mA
                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final String getStringFromExtern(int i2) {
                    return "";
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onLog(int i2, int i3, String str) {
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onUploadVideoStage(int i2, long j) {
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final int videoUploadCheckNetState(int i2, int i3) {
                    return 1;
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onNotify(int i2, long j, BDVideoInfo bDVideoInfo) {
                    String str;
                    String str2;
                    String str3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("what=");
                    sb.append(i2);
                    sb.append(", parameter=");
                    sb.append(j);
                    sb.append(", tosKey=");
                    if (bDVideoInfo != null) {
                        str = bDVideoInfo.mTosKey;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(", videoId=");
                    if (bDVideoInfo != null) {
                        str2 = bDVideoInfo.mVideoId;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    StringBuilderCache.release(sb);
                    int i3 = 0;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    c0t80.LIZIZ();
                                    interfaceC21424818mB.LJ(new UploadException(0, "cancel upload!", null));
                                    return;
                                }
                                return;
                            }
                            c0t80.LIZIZ();
                            if (bDVideoInfo != null) {
                                i3 = (int) bDVideoInfo.mErrorCode;
                            }
                            interfaceC21424818mB.LJ(new UploadException(Integer.valueOf(i3), "BDImageXUploader onfail is called!", null));
                            c0t80.getClass();
                            return;
                        }
                        interfaceC21424818mB.LIZ();
                        return;
                    }
                    c0t80.LIZIZ();
                    if (bDVideoInfo != null && (str3 = bDVideoInfo.mVideoId) != null && !StringsKt__StringsKt.isBlank(str3)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("vid", bDVideoInfo.mVideoId);
                            Result.m1866constructorimpl(jSONObject.put("image_cover_uri", bDVideoInfo.mCoverUri));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.int27.upl.vi.VideoUploader$upload$1$1$2", "ono", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        interfaceC21424818mB.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(new C0G9J(null, bDVideoInfo, 1)));
                    } else {
                        interfaceC21424818mB.LJ(new UploadException(0, "vid is null", null));
                    }
                    c0t80.getClass();
                }
            });
            bDVideoUploader.start();
        }
        return Unit.INSTANCE;
    }
}
