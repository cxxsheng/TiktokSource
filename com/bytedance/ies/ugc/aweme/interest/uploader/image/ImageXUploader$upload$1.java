package com.bytedance.ies.ugc.aweme.interest.uploader.image;

import X.C21424918mC;
import X.C746000T7z;
import X.InterfaceC21424818mB;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.interest.api.ImageXAuthData;
import com.bytedance.ies.ugc.aweme.interest.uploader.image.UploadException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import java.util.ArrayList;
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
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.uploader.image.ImageXUploader$upload$1", f = "ImageXUploader.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class ImageXUploader$upload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC21424818mB $listener;
    public int label;
    public final /* synthetic */ C746000T7z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageXUploader$upload$1(InterfaceC21424818mB interfaceC21424818mB, C746000T7z c746000T7z, Continuation<? super ImageXUploader$upload$1> continuation) {
        super(2, continuation);
        this.$listener = interfaceC21424818mB;
        this.this$0 = c746000T7z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageXUploader$upload$1(this.$listener, this.this$0, continuation);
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
            ImageXUploader$upload$1$response$1 imageXUploader$upload$1$response$1 = new ImageXUploader$upload$1$response$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, imageXUploader$upload$1$response$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            objM1875unboximpl = null;
        }
        ImageXAuthData imageXAuthData = (ImageXAuthData) objM1875unboximpl;
        if (imageXAuthData == null) {
            this.$listener.LJ(new UploadException(Boxing.boxInt(1), "getAuth error!", null));
            return Unit.INSTANCE;
        }
        final C746000T7z c746000T7z = this.this$0;
        BDImageXUploader bDImageXUploader = c746000T7z.LJ;
        if (bDImageXUploader != null) {
            final InterfaceC21424818mB interfaceC21424818mB = this.$listener;
            bDImageXUploader.setTopAccessKey(imageXAuthData.getAccessKey());
            bDImageXUploader.setTopSecretKey(imageXAuthData.getSecretKey());
            bDImageXUploader.setTopSessionToken(imageXAuthData.getSessionToken());
            bDImageXUploader.setServiceID(imageXAuthData.getServiceId());
            bDImageXUploader.setFilePath(c746000T7z.LIZJ.LIZ.size(), (String[]) c746000T7z.LIZJ.LIZ.toArray(new String[0]));
            bDImageXUploader.setEnableHttps(1);
            bDImageXUploader.setUploadDomain("imagex.bytedanceapi.com");
            C21424918mC c21424918mC = c746000T7z.LIZ;
            if (c21424918mC != null) {
                c21424918mC.LIZ.getClass();
                bDImageXUploader.setMaxConcurrentFileNum(1);
                c21424918mC.LIZ.getClass();
                bDImageXUploader.setFileRetryCount(1);
                c21424918mC.LIZ.getClass();
                bDImageXUploader.setNetworkType(403, 0);
                bDImageXUploader.setNetworkType(404, 1);
            }
            int size = c746000T7z.LIZJ.LIZ.size();
            final BDImageXInfo[] bDImageXInfoArr = new BDImageXInfo[size];
            for (int i2 = 0; i2 < size; i2++) {
                bDImageXInfoArr[i2] = null;
            }
            bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.18m9
                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final int imageXUploadCheckNetState(int i3, int i4) {
                    return 1;
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onLog(int i3, int i4, String str) {
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onNotify(int i3, long j, BDImageXInfo bDImageXInfo) {
                    String str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("what=");
                    sb.append(i3);
                    sb.append(", parameter=");
                    sb.append(j);
                    sb.append(", info=");
                    if (bDImageXInfo != null) {
                        str = bDImageXInfo.mImageTosKey;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    int i4 = 0;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 6) {
                                    if (i3 == 7) {
                                        interfaceC21424818mB.LIZLLL();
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
                                    interfaceC21424818mB.LJFF(bDImageXInfo.mFileIndex);
                                    bDImageXInfoArr[bDImageXInfo.mFileIndex] = bDImageXInfo;
                                    return;
                                }
                            }
                            C746000T7z c746000T7z2 = c746000T7z;
                            BDImageXUploader bDImageXUploader2 = c746000T7z2.LJ;
                            if (bDImageXUploader2 != null) {
                                bDImageXUploader2.close();
                            }
                            BDImageXUploader bDImageXUploader3 = c746000T7z2.LJ;
                            if (bDImageXUploader3 != null) {
                                bDImageXUploader3.setListener(null);
                            }
                            c746000T7z2.LJ = null;
                            if (bDImageXInfo != null) {
                                i4 = (int) bDImageXInfo.mErrorCode;
                            }
                            interfaceC21424818mB.LJ(new UploadException(Integer.valueOf(i4), "BDImageXUploader onfail is called!", null));
                            return;
                        }
                        interfaceC21424818mB.LIZ();
                        return;
                    }
                    C746000T7z c746000T7z3 = c746000T7z;
                    BDImageXUploader bDImageXUploader4 = c746000T7z3.LJ;
                    if (bDImageXUploader4 != null) {
                        bDImageXUploader4.close();
                    }
                    BDImageXUploader bDImageXUploader5 = c746000T7z3.LJ;
                    if (bDImageXUploader5 != null) {
                        bDImageXUploader5.setListener(null);
                    }
                    c746000T7z3.LJ = null;
                    BDImageXInfo[] bDImageXInfoArr2 = bDImageXInfoArr;
                    ArrayList arrayList = new ArrayList(bDImageXInfoArr2.length);
                    int length = bDImageXInfoArr2.length;
                    while (i4 < length) {
                        arrayList.add(new C0G9J(bDImageXInfoArr2[i4], null, 2));
                        i4++;
                    }
                    interfaceC21424818mB.LIZJ(arrayList);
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
