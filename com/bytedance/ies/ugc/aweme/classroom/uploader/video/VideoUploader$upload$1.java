package com.bytedance.ies.ugc.aweme.classroom.uploader.video;

import X.C0X0O;
import X.C21328218Rx;
import X.C21425418mH;
import X.InterfaceC21425518mI;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.uploader.image.UploadException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.uploader.video.VideoUploader$upload$1", f = "VideoUploader.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"fileSize"}, s = {"L$0"})
/* loaded from: classes40.dex */
public final class VideoUploader$upload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC21425518mI $listener;
    public Object L$0;
    public int label;
    public final /* synthetic */ VideoUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoUploader$upload$1(VideoUploader videoUploader, InterfaceC21425518mI interfaceC21425518mI, Continuation<? super VideoUploader$upload$1> continuation) {
        super(2, continuation);
        this.this$0 = videoUploader;
        this.$listener = interfaceC21425518mI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoUploader$upload$1(this.this$0, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.LongRef longRef;
        boolean zIsBoe;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i != 0) {
            if (i == 1) {
                longRef = (Ref.LongRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            longRef = new Ref.LongRef();
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            VideoUploader$upload$1$uploadAuth$1 videoUploader$upload$1$uploadAuth$1 = new VideoUploader$upload$1$uploadAuth$1(longRef, this.this$0, null);
            this.L$0 = longRef;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, videoUploader$upload$1$uploadAuth$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (!Result.m1872isFailureimpl(objM1875unboximpl)) {
            obj2 = objM1875unboximpl;
        }
        C21328218Rx c21328218Rx = (C21328218Rx) obj2;
        if (c21328218Rx == null) {
            this.this$0.LIZLLL();
            this.$listener.LIZJ(new UploadException(Boxing.boxInt(1), "getAuth error!", null));
            return Unit.INSTANCE;
        }
        this.this$0.getClass();
        IBaseHostApp iBaseHostApp = (IBaseHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
        if (iBaseHostApp != null) {
            zIsBoe = iBaseHostApp.isBoe();
        } else {
            zIsBoe = 0;
        }
        final VideoUploader videoUploader = this.this$0;
        BDVideoUploader bDVideoUploader = videoUploader.LJ;
        if (bDVideoUploader != null) {
            final InterfaceC21425518mI interfaceC21425518mI = this.$listener;
            bDVideoUploader.setTopAccessKey(c21328218Rx.LIZ());
            bDVideoUploader.setTopSecretKey(c21328218Rx.LIZJ());
            bDVideoUploader.setTopSessionToken(c21328218Rx.LIZLLL());
            IBaseHostApp iBaseHostApp2 = (IBaseHostApp) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostApp.class));
            if (iBaseHostApp2 != null) {
                iBaseHostApp2.isBoe();
            }
            bDVideoUploader.setSpaceName("ep-works");
            bDVideoUploader.setUploadDomain("vas-lf-x.snssdk.com");
            bDVideoUploader.setOpenBoe(zIsBoe);
            bDVideoUploader.setEnableHttps(!zIsBoe);
            bDVideoUploader.setEnableLogCallBack(true);
            C21425418mH c21425418mH = videoUploader.LIZ;
            if (c21425418mH != null) {
                bDVideoUploader.setServerParameter("");
                c21425418mH.LIZIZ.getClass();
                bDVideoUploader.setSliceSize(524288);
                c21425418mH.LIZIZ.getClass();
                bDVideoUploader.setFileRetryCount(1);
                c21425418mH.LIZIZ.getClass();
                bDVideoUploader.setSocketNum(1);
                if (zIsBoe == 0) {
                    c21425418mH.LIZIZ.getClass();
                    bDVideoUploader.setNetworkType(403, 0);
                    bDVideoUploader.setNetworkType(404, 1);
                } else {
                    bDVideoUploader.setNetworkType(403, 1);
                    bDVideoUploader.setNetworkType(404, 0);
                }
                long j = longRef.element;
                c21425418mH.LIZIZ.getClass();
                if (j > 80) {
                    bDVideoUploader.setEnableBigFile(1);
                }
            }
            bDVideoUploader.setPathName(videoUploader.LIZJ.LIZ);
            bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.18mG
                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final String getStringFromExtern(int i2) {
                    return "";
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final int videoUploadCheckNetState(int i2, int i3) {
                    C21425418mH c21425418mH2 = videoUploader.LIZ;
                    if (c21425418mH2 != null && c21425418mH2.LIZ()) {
                        return 1;
                    }
                    return 0;
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onUploadVideoStage(int i2, long j2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stage=");
                    sb.append(i2);
                    sb.append(", timestamp=");
                    sb.append(j2);
                    C844080Wx9.LIZ("VideoUploader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onLog(int i2, int i3, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("what=");
                    sb.append(i2);
                    sb.append(", code=");
                    sb.append(i3);
                    sb.append(", info=");
                    sb.append(str);
                    C844080Wx9.LIZ("VideoUploader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.bduploader.BDVideoUploaderListener
                public final void onNotify(int i2, long j2, BDVideoInfo bDVideoInfo) {
                    String str;
                    String str2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("what=");
                    sb.append(i2);
                    sb.append(", parameter=");
                    sb.append(j2);
                    sb.append(", tosKey=");
                    String str3 = null;
                    if (bDVideoInfo != null) {
                        str = bDVideoInfo.mTosKey;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(", videoId=");
                    if (bDVideoInfo != null) {
                        str3 = bDVideoInfo.mVideoId;
                    }
                    sb.append(str3);
                    C844080Wx9.LIZ("VideoUploader", StringBuilderCache.release(sb));
                    int i3 = 0;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    videoUploader.LIZLLL();
                                    interfaceC21425518mI.LIZJ(new UploadException(0, "cancel upload!", null));
                                    return;
                                }
                                return;
                            }
                            videoUploader.LIZLLL();
                            if (bDVideoInfo != null) {
                                i3 = (int) bDVideoInfo.mErrorCode;
                            }
                            interfaceC21425518mI.LIZJ(new UploadException(Integer.valueOf(i3), "BDImageXUploader onfail is called!", null));
                            videoUploader.getClass();
                            return;
                        }
                        interfaceC21425518mI.LIZ();
                        return;
                    }
                    videoUploader.LIZLLL();
                    if (bDVideoInfo != null && (str2 = bDVideoInfo.mVideoId) != null && !StringsKt__StringsKt.isBlank(str2)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("vid", bDVideoInfo.mVideoId);
                            Result.m1866constructorimpl(jSONObject.put("image_cover_uri", bDVideoInfo.mCoverUri));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.vi.VideoUploader$upload$1$1$2", "ono", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        InterfaceC21425518mI interfaceC21425518mI2 = interfaceC21425518mI;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        interfaceC21425518mI2.onUploadSuccess(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    } else {
                        interfaceC21425518mI.LIZJ(new UploadException(0, "vid is null", null));
                    }
                    videoUploader.getClass();
                }
            });
            BDVideoUploader bDVideoUploader2 = videoUploader.LJ;
            if (bDVideoUploader2 != null) {
                bDVideoUploader2.start();
            }
        }
        return Unit.INSTANCE;
    }
}
