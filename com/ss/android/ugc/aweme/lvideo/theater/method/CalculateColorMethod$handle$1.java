package com.ss.android.ugc.aweme.lvideo.theater.method;

import X.C2227308hI;
import X.C523320KXn;
import X.InterfaceC523330KXo;
import X.InterfaceC523340KXp;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Arrays;
import java.util.HashMap;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.method.CalculateColorMethod$handle$1", f = "CalculateColorMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CalculateColorMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<InterfaceC523340KXp> $callback;
    public final /* synthetic */ UrlModel $imageModel;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalculateColorMethod$handle$1(UrlModel urlModel, CompletionBlock<InterfaceC523340KXp> completionBlock, Continuation<? super CalculateColorMethod$handle$1> continuation) {
        super(2, continuation);
        this.$imageModel = urlModel;
        this.$callback = completionBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CalculateColorMethod$handle$1 calculateColorMethod$handle$1 = new CalculateColorMethod$handle$1(this.$imageModel, this.$callback, continuation);
        calculateColorMethod$handle$1.L$0 = obj;
        return calculateColorMethod$handle$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.method.CalculateColorMethod$handle$1$1", f = "CalculateColorMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.method.CalculateColorMethod$handle$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CompletionBlock<InterfaceC523340KXp> $callback;
        public final /* synthetic */ UrlModel $imageModel;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UrlModel urlModel, CompletionBlock<InterfaceC523340KXp> completionBlock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$imageModel = urlModel;
            this.$callback = completionBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$imageModel, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.lvideo.theater.method.CalculateColorMethod$handle$1$1$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                UrlModel urlModel = this.$imageModel;
                Intrinsics.checkNotNull(urlModel);
                final UrlModel urlModel2 = this.$imageModel;
                final CompletionBlock<InterfaceC523340KXp> completionBlock = this.$callback;
                final ?? r2 = new InterfaceC523330KXo() { // from class: com.ss.android.ugc.aweme.lvideo.theater.method.CalculateColorMethod.handle.1.1.1
                    @Override // X.InterfaceC523330KXo
                    public final void onFail(Exception exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        completionBlock.onFailure(-1, "算色失败", null);
                    }

                    @Override // X.InterfaceC523330KXo
                    public final void onSuccess(Bitmap bitmap) {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        BuildersKt__BuildersKt.runBlocking$default(null, new CalculateColorMethod$handle$1$1$1$onSuccess$1(bitmap, urlModel2, completionBlock, null), 1, null);
                    }
                };
                Lighten.load(C2227308hI.LIZ(urlModel)).loadBitmap(new DummyImageLoadListener() { // from class: X.0KXm
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap != null) {
                            r2.onSuccess(bitmap);
                        } else {
                            r2.onFail(new Exception("error"));
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message;
                        InterfaceC523330KXo interfaceC523330KXo = r2;
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        interfaceC523330KXo.onFail(new Exception(message));
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (!TextUtils.isEmpty(this.$imageModel.getUri())) {
                HashMap<String, Integer> map = C523320KXn.LIZ;
                if (map.containsKey(this.$imageModel.getUri())) {
                    InterfaceC523340KXp interfaceC523340KXp = (InterfaceC523340KXp) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC523340KXp.class));
                    Object[] objArr = new Object[1];
                    Integer num = map.get(this.$imageModel.getUri());
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    objArr[0] = Boxing.boxInt(iIntValue & ViewCompat.MEASURED_SIZE_MASK);
                    String str = String.format("#%06X", Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    interfaceC523340KXp.setColorStr(str);
                    CompletionBlock.DefaultImpls.onSuccess$default(this.$callback, interfaceC523340KXp, null, 2, null);
                    return Unit.INSTANCE;
                }
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this.$imageModel, this.$callback, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
