package com.ss.android.ugc.aweme.sticker.handler;

import X.C0GE0;
import X.C1G59;
import X.C540660L2f;
import X.C743850Szs;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.handler.EffectPicTaskHandler$handlePhotoCaptured$1", f = "EffectPicTaskHandler.kt", i = {0}, l = {105}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class EffectPicTaskHandler$handlePhotoCaptured$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $key;
    public final /* synthetic */ String $photoPath;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EffectPicTaskHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectPicTaskHandler$handlePhotoCaptured$1(EffectPicTaskHandler effectPicTaskHandler, String str, String str2, Continuation<? super EffectPicTaskHandler$handlePhotoCaptured$1> continuation) {
        super(2, continuation);
        this.this$0 = effectPicTaskHandler;
        this.$key = str;
        this.$photoPath = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EffectPicTaskHandler$handlePhotoCaptured$1 effectPicTaskHandler$handlePhotoCaptured$1 = new EffectPicTaskHandler$handlePhotoCaptured$1(this.this$0, this.$key, this.$photoPath, continuation);
        effectPicTaskHandler$handlePhotoCaptured$1.L$0 = obj;
        return effectPicTaskHandler$handlePhotoCaptured$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = this.L$0;
            IEffectController iEffectController = this.this$0.d;
            String str = this.$key;
            this.L$0 = obj2;
            this.label = 1;
            obj = iEffectController.getFrameByConfig(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        VEFrame vEFrame = (VEFrame) obj;
        if (vEFrame != null) {
            bitmap = vEFrame.toBitmap();
        } else {
            bitmap = null;
        }
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveCapturedPhoto path:");
        sb.append(this.$photoPath);
        sb.append(" bitmap:");
        sb.append(bitmap);
        C1G59.LJIILIIL(c0ge0, StringBuilderCache.release(sb));
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(new File(AsyncAIEffectUtils.LJFF));
        if (bitmap != null) {
            C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, bitmap, new File(this.$photoPath));
            String str2 = this.$photoPath;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            AsyncAIEffectUtils.LJFF = str2;
            String str3 = this.$photoPath;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            AsyncAIEffectUtils.LIZJ = str3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onMessageReceived cacheTaskId: ");
            sb2.append(AsyncAIEffectUtils.LIZIZ);
            sb2.append(", imagePath：");
            sb2.append(AsyncAIEffectUtils.LJFF);
            sb2.append(", cacheImagePath: ");
            sb2.append(AsyncAIEffectUtils.LIZJ);
            C1G59.LJIILIIL(c0ge0, StringBuilderCache.release(sb2));
            if (AsyncAIEffectUtils.LIZIZ.length() > 0 && FileUtils.LIZ(this.$photoPath)) {
                MapModeKtxKt.runOnUiThread(obj2, 0L, new ALambdaS843S0100000_12(this.this$0, 322));
                this.this$0.LJIIIIZZ();
                EffectPicTaskHandler effectPicTaskHandler = this.this$0;
                AsyncAIEffectUtils.LIZLLL(effectPicTaskHandler.c, effectPicTaskHandler.h, AsyncAIEffectUtils.LJ);
                C1G59.LIZJ(c0ge0, "saveCapturedPhoto jump loading");
            } else if (AsyncAIEffectUtils.LJ.length() > 0) {
                this.this$0.LJIIIIZZ();
                EffectPicTaskHandler effectPicTaskHandler2 = this.this$0;
                AsyncAIEffectUtils.LIZLLL(effectPicTaskHandler2.c, effectPicTaskHandler2.h, AsyncAIEffectUtils.LJ);
                C1G59.LIZJ(c0ge0, "saveCapturedPhoto jump loading");
                AsyncAIEffectUtils.LIZIZ = "";
                AsyncAIEffectUtils.LIZJ = "";
            }
        } else if (AsyncAIEffectUtils.LIZIZ.length() > 0 || AsyncAIEffectUtils.LJ.length() > 0) {
            this.this$0.LJIIIIZZ();
            EffectPicTaskHandler effectPicTaskHandler3 = this.this$0;
            AsyncAIEffectUtils.LIZLLL(effectPicTaskHandler3.c, effectPicTaskHandler3.h, "network_failed");
            C743850Szs.LIZJ.LIZIZ("async_ai", "saveCapturedPhoto jump loading");
            AsyncAIEffectUtils.LIZIZ = "";
            AsyncAIEffectUtils.LIZJ = "";
        }
        this.this$0.j = false;
        return Unit.INSTANCE;
    }
}
