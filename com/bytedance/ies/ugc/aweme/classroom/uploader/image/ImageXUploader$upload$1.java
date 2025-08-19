package com.bytedance.ies.ugc.aweme.classroom.uploader.image;

import X.C21425418mH;
import X.InterfaceC21425518mI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.uploader.api.GetImageXUploadTokenResponse;
import com.bytedance.ies.ugc.aweme.classroom.uploader.image.ImageXUploader;
import com.bytedance.ies.ugc.aweme.classroom.uploader.image.UploadException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.uploader.image.ImageXUploader$upload$1", f = "ImageXUploader.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class ImageXUploader$upload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isBoeEnable;
    public final /* synthetic */ InterfaceC21425518mI $listener;
    public int label;
    public final /* synthetic */ ImageXUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageXUploader$upload$1(InterfaceC21425518mI interfaceC21425518mI, ImageXUploader imageXUploader, boolean z, Continuation<? super ImageXUploader$upload$1> continuation) {
        super(2, continuation);
        this.$listener = interfaceC21425518mI;
        this.this$0 = imageXUploader;
        this.$isBoeEnable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageXUploader$upload$1(this.$listener, this.this$0, this.$isBoeEnable, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            ImageXUploader$upload$1$uploadAuth$1 imageXUploader$upload$1$uploadAuth$1 = new ImageXUploader$upload$1$uploadAuth$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, imageXUploader$upload$1$uploadAuth$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (!Result.m1872isFailureimpl(objM1875unboximpl)) {
            obj2 = objM1875unboximpl;
        }
        GetImageXUploadTokenResponse getImageXUploadTokenResponse = (GetImageXUploadTokenResponse) obj2;
        if (getImageXUploadTokenResponse == null) {
            this.$listener.LIZJ(new UploadException(Boxing.boxInt(1), "getAuth error!", null));
            return Unit.INSTANCE;
        }
        final ImageXUploader imageXUploader = this.this$0;
        BDImageXUploader bDImageXUploader = imageXUploader.LJ;
        if (bDImageXUploader != null) {
            boolean z = this.$isBoeEnable;
            final InterfaceC21425518mI interfaceC21425518mI = this.$listener;
            bDImageXUploader.setTopAccessKey(getImageXUploadTokenResponse.getAccessKey());
            bDImageXUploader.setTopSecretKey(getImageXUploadTokenResponse.getSecretKey());
            bDImageXUploader.setTopSessionToken(getImageXUploadTokenResponse.getSessionToken());
            if (z) {
                str = "4vmikqj5pb";
            } else {
                str = "rn64tuskym";
            }
            bDImageXUploader.setServiceID(str);
            bDImageXUploader.setFilePath(imageXUploader.LIZJ.LIZ.size(), (String[]) imageXUploader.LIZJ.LIZ.toArray(new String[0]));
            bDImageXUploader.setOpenBoe(z);
            bDImageXUploader.setEnableHttps(!z ? 1 : 0);
            if (z) {
                str2 = "staging-openapi-boe.byted.org";
            } else {
                str2 = "imagex.bytedanceapi.com";
            }
            bDImageXUploader.setUploadDomain(str2);
            C21425418mH c21425418mH = imageXUploader.LIZ;
            if (c21425418mH != null) {
                bDImageXUploader.setServerParameter("");
                c21425418mH.LIZ.getClass();
                bDImageXUploader.setMaxConcurrentFileNum(1);
                c21425418mH.LIZ.getClass();
                bDImageXUploader.setFileRetryCount(1);
                if (!z) {
                    c21425418mH.LIZ.getClass();
                    bDImageXUploader.setNetworkType(403, 0);
                    bDImageXUploader.setNetworkType(404, 1);
                } else {
                    bDImageXUploader.setNetworkType(403, 1);
                    bDImageXUploader.setNetworkType(404, 0);
                }
            }
            int size = imageXUploader.LIZJ.LIZ.size();
            final String[] strArr = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                strArr[i2] = "";
            }
            bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.18mF
                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final int imageXUploadCheckNetState(int i3, int i4) {
                    C21425418mH c21425418mH2 = imageXUploader.LIZ;
                    if (c21425418mH2 != null && c21425418mH2.LIZ()) {
                        return 1;
                    }
                    return 0;
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onLog(int i3, int i4, String str3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("what=");
                    sb.append(i3);
                    sb.append(", code=");
                    sb.append(i4);
                    sb.append(", info=");
                    sb.append(str3);
                    C844080Wx9.LIZ("ClassroomUploader", StringBuilderCache.release(sb));
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onNotify(int i3, long j, BDImageXInfo bDImageXInfo) {
                    String str3;
                    int i4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("what=");
                    sb.append(i3);
                    sb.append(", parameter=");
                    sb.append(j);
                    sb.append(", info=");
                    if (bDImageXInfo != null) {
                        str3 = bDImageXInfo.mImageTosKey;
                    } else {
                        str3 = null;
                    }
                    sb.append(str3);
                    C844080Wx9.LIZ("ClassroomUploader", StringBuilderCache.release(sb));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 6) {
                                    if (i3 == 7) {
                                        interfaceC21425518mI.LIZLLL();
                                        return;
                                    }
                                    return;
                                } else {
                                    if (bDImageXInfo == null || bDImageXInfo.mFileIndex <= -1) {
                                        return;
                                    }
                                    String mImageTosKey = bDImageXInfo.mImageTosKey;
                                    Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
                                    if (!(!StringsKt__StringsKt.isBlank(mImageTosKey))) {
                                        return;
                                    }
                                    interfaceC21425518mI.LIZIZ(bDImageXInfo.mFileIndex, bDImageXInfo.mImageTosKey);
                                    String[] strArr2 = strArr;
                                    int i5 = bDImageXInfo.mFileIndex;
                                    String mImageTosKey2 = bDImageXInfo.mImageTosKey;
                                    Intrinsics.checkNotNullExpressionValue(mImageTosKey2, "mImageTosKey");
                                    strArr2[i5] = mImageTosKey2;
                                    return;
                                }
                            }
                            ImageXUploader imageXUploader2 = imageXUploader;
                            BDImageXUploader bDImageXUploader2 = imageXUploader2.LJ;
                            if (bDImageXUploader2 != null) {
                                bDImageXUploader2.close();
                            }
                            BDImageXUploader bDImageXUploader3 = imageXUploader2.LJ;
                            if (bDImageXUploader3 != null) {
                                bDImageXUploader3.setListener(null);
                            }
                            imageXUploader2.LJ = null;
                            if (bDImageXInfo != null) {
                                i4 = (int) bDImageXInfo.mErrorCode;
                            } else {
                                i4 = 0;
                            }
                            interfaceC21425518mI.LIZJ(new UploadException(Integer.valueOf(i4), "BDImageXUploader onfail is called!", null));
                            imageXUploader.getClass();
                            return;
                        }
                        interfaceC21425518mI.LIZ();
                        return;
                    }
                    ImageXUploader imageXUploader3 = imageXUploader;
                    BDImageXUploader bDImageXUploader4 = imageXUploader3.LJ;
                    if (bDImageXUploader4 != null) {
                        bDImageXUploader4.close();
                    }
                    BDImageXUploader bDImageXUploader5 = imageXUploader3.LJ;
                    if (bDImageXUploader5 != null) {
                        bDImageXUploader5.setListener(null);
                    }
                    imageXUploader3.LJ = null;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        Result.m1866constructorimpl(jSONObject.put("uris", ArraysKt___ArraysKt.joinToString$default(strArr, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.upl.ima.ImageXUploader$upload$1$1$2", "ono", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    InterfaceC21425518mI interfaceC21425518mI2 = interfaceC21425518mI;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    interfaceC21425518mI2.onUploadSuccess(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    imageXUploader.getClass();
                }
            });
        }
        BDImageXUploader bDImageXUploader2 = this.this$0.LJ;
        if (bDImageXUploader2 != null) {
            bDImageXUploader2.start();
        }
        return Unit.INSTANCE;
    }
}
