package com.ss.android.ugc.aweme.sticker.types.upload_image;

import X.C0JX1;
import X.C1382910lyw;
import X.C21442218oz;
import X.InterfaceC500160Jch;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl$uploadImageZip$1", f = "StickerUploadImageProcessorImpl.kt", i = {0}, l = {301, 310}, m = "invokeSuspend", n = {"uploadConfig"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class StickerUploadImageProcessorImpl$uploadImageZip$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $arg1;
    public final /* synthetic */ String $imageKey;
    public final /* synthetic */ int $taskId;
    public Object L$0;
    public int label;
    public final /* synthetic */ StickerUploadImageProcessorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerUploadImageProcessorImpl$uploadImageZip$1(StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl, int i, String str, int i2, Continuation<? super StickerUploadImageProcessorImpl$uploadImageZip$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerUploadImageProcessorImpl;
        this.$taskId = i;
        this.$imageKey = str;
        this.$arg1 = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerUploadImageProcessorImpl$uploadImageZip$1(this.this$0, this.$taskId, this.$imageKey, this.$arg1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Ref.ObjectRef objectRef;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = new Ref.ObjectRef();
            C0JX1 c0jx1RecommendFrameService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService();
            this.L$0 = objectRef;
            this.label = 1;
            obj = c0jx1RecommendFrameService.updateKey(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            objectRef.element = GsonProtectorUtils.fromJson(new GsonBuilder().create(), str, UploadAuthKeyConfig.class);
        } else {
            C1382910lyw.LJI(new ALambdaS896S0100000_12(objectRef, (Ref.ObjectRef<InterfaceC500160Jch>) 936), AFLambdaS365S0000000_12.get$arr$(695), false);
        }
        final StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl = this.this$0;
        final int i2 = this.$taskId;
        String str2 = this.$imageKey;
        final int i3 = this.$arg1;
        Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl$uploadImageZip$1.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str3) throws Exception {
                String path = str3;
                Intrinsics.checkNotNullParameter(path, "path");
                final UploadAuthKeyConfig uploadAuthKeyConfig = objectRef.element;
                if (uploadAuthKeyConfig != null) {
                    final StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl2 = stickerUploadImageProcessorImpl;
                    final int i4 = i3;
                    final int i5 = i2;
                    UploadImageConfig frameUploadConfig = uploadAuthKeyConfig.d;
                    Intrinsics.checkNotNullExpressionValue(frameUploadConfig, "frameUploadConfig");
                    UploadSettingConfig uploadSettingConfig = uploadAuthKeyConfig.b;
                    Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
                    final BDImageUploader bDImageUploaderLJ = C21442218oz.LJ(frameUploadConfig, uploadSettingConfig, "UploadCapturedPhotoForUri");
                    try {
                        bDImageUploaderLJ.setFilePath(1, new String[]{path});
                        bDImageUploaderLJ.setListener(new BDImageUploaderListener() { // from class: X.0KoE
                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final int imageUploadCheckNetState(int i6, int i7) {
                                return C532740Ko9.LIZIZ("HashtagStickerCapturePhotoUploader");
                            }

                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final void onLog(int i6, int i7, String str4) {
                                C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "HashtagEffectProp", str4);
                            }

                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final void onNotify(int i6, long j, BDImageInfo bDImageInfo) {
                                Long lValueOf;
                                if (i6 != 6) {
                                    if (i6 == 7) {
                                        bDImageUploaderLJ.close();
                                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("uploadFail: ");
                                        if (bDImageInfo != null) {
                                            lValueOf = Long.valueOf(bDImageInfo.mErrorCode);
                                        } else {
                                            lValueOf = null;
                                        }
                                        sb.append(lValueOf);
                                        C1G59.LJIILJJIL(c1339120kqJ, "HashtagEffectProp", StringBuilderCache.release(sb));
                                        return;
                                    }
                                    return;
                                }
                                bDImageUploaderLJ.close();
                                if (bDImageInfo == null) {
                                    return;
                                }
                                StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl3 = stickerUploadImageProcessorImpl2;
                                int i7 = i4;
                                int i8 = i5;
                                String str4 = bDImageInfo.mImageTosKey;
                                stickerUploadImageProcessorImpl3.getClass();
                                if (TextUtils.isEmpty(str4)) {
                                    return;
                                }
                                Intrinsics.checkNotNull(str4);
                                stickerUploadImageProcessorImpl3.b.l0().getEffectController().LIZJ(69, i7, i8, str4);
                                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("sendUriToEffect: message = 69, arg1 = ");
                                sb2.append(i7);
                                sb2.append(", taskId = ");
                                sb2.append(i8);
                                sb2.append(", uri = ");
                                sb2.append(str4);
                                C1G59.LIZLLL(c1339120kqJ2, "HashtagEffectProp", StringBuilderCache.release(sb2));
                            }
                        });
                        bDImageUploaderLJ.start();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.upl19.StickerUploadImageProcessorImpl$uploadImageZip$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        bDImageUploaderLJ.close();
                        throw e;
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.L$0 = null;
        this.label = 2;
        if (stickerUploadImageProcessorImpl.LIZJ(i2, str2, function1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
