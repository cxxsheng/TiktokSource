package com.ss.android.ugc.aweme.aicreation.utils;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.setting.AiPortraitSettings;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.utils.AICreationLoraJumpUtils$generateLoadingCover$1$downloadTask$1", f = "AICreationLoraJumpUtils.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraJumpUtils$generateLoadingCover$1$downloadTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $creationId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraJumpUtils$generateLoadingCover$1$downloadTask$1(String str, Continuation<? super AICreationLoraJumpUtils$generateLoadingCover$1$downloadTask$1> continuation) {
        super(2, continuation);
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationLoraJumpUtils$generateLoadingCover$1$downloadTask$1(this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        final boolean z = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            String aiProfilePortraitAvatarScanBg = AiPortraitSettings.getSettings().getAiProfilePortraitAvatarScanBg();
            final String str = this.$creationId;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            if (aiProfilePortraitAvatarScanBg != null && aiProfilePortraitAvatarScanBg.length() != 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(aiProfilePortraitAvatarScanBg);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0GYr
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCanceled() {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onProgress(float f) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        Unit unit;
                        C0GGY c0ggy = C0GGY.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("blur image fail, throwable: ");
                        if (th != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        sb.append(unit);
                        C1G59.LJIILJJIL(c0ggy, "AICreationLoraJumpUtils", StringBuilderCache.release(sb));
                        Continuation<String> continuation = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation.resumeWith(null);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        String str2;
                        C1275970jCS.LIZ(bitmap);
                        if (bitmap != null) {
                            boolean z2 = z;
                            String str3 = str;
                            Continuation<String> continuation = safeContinuation;
                            if (z2) {
                                bitmap = C2293811Ejg.LIZIZ(bitmap);
                                C0GGY c0ggy = C0GGY.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("blur image success, ");
                                sb.append(bitmap);
                                C1G59.LJIILJJIL(c0ggy, "AICreationLoraJumpUtils", StringBuilderCache.release(sb));
                            }
                            InterfaceC427040Gi3 interfaceC427040Gi3LJLL = C2268221DjV.LIZ().LJLL();
                            if (str3 == null) {
                                str2 = "";
                            } else {
                                str2 = str3;
                            }
                            DraftPathService draftPathServiceLJ = interfaceC427040Gi3LJLL.LJ(str2);
                            DraftResourceType draftResourceType = DraftResourceType.PROP_AIGC_LORA;
                            File fileLIZLLL = draftPathServiceLJ.LIZLLL(draftResourceType);
                            if (!fileLIZLLL.exists() && !fileLIZLLL.mkdirs()) {
                                Result.m1866constructorimpl(null);
                                continuation.resumeWith(null);
                                return;
                            }
                            InterfaceC427040Gi3 interfaceC427040Gi3LJLL2 = C2268221DjV.LIZ().LJLL();
                            if (str3 == null) {
                                str3 = "";
                            }
                            File fileLJII = interfaceC427040Gi3LJLL2.LJ(str3).LJII("lora.png", draftResourceType);
                            if (C1120920fAN.LIZLLL(80, Bitmap.CompressFormat.PNG, bitmap, fileLJII)) {
                                C0GGY c0ggy2 = C0GGY.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("save blur image success, path: ");
                                sb2.append(fileLJII.getAbsolutePath());
                                C1G59.LJIILJJIL(c0ggy2, "AICreationLoraJumpUtils", StringBuilderCache.release(sb2));
                                String absolutePath = fileLJII.getAbsolutePath();
                                Result.m1866constructorimpl(absolutePath);
                                continuation.resumeWith(absolutePath);
                                return;
                            }
                            C0GGY c0ggy3 = C0GGY.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("save blur image fail, path: ");
                            sb3.append(fileLJII.getAbsolutePath());
                            C1G59.LJIILJJIL(c0ggy3, "AICreationLoraJumpUtils", StringBuilderCache.release(sb3));
                            Result.m1866constructorimpl(null);
                            continuation.resumeWith(null);
                        }
                    }
                });
            } else {
                Result.m1866constructorimpl(null);
                safeContinuation.resumeWith(null);
            }
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
