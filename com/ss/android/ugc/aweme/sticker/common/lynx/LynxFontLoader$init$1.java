package com.ss.android.ugc.aweme.sticker.common.lynx;

import android.content.Context;
import android.graphics.Typeface;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVTypeFaceService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.common.lynx.LynxFontLoader$init$1", f = "LynxFontLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LynxFontLoader$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxFontLoader$init$1(Context context, Continuation<? super LynxFontLoader$init$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LynxFontLoader$init$1 lynxFontLoader$init$1 = new LynxFontLoader$init$1(this.$context, continuation);
        lynxFontLoader$init$1.L$0 = obj;
        return lynxFontLoader$init$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            invokeSuspend$loadFont(coroutineScope, booleanRef, this.$context);
            final Context context = this.$context;
            TypefaceCache.addLazyProvider(new TypefaceCache.LazyProvider() { // from class: com.ss.android.ugc.aweme.sticker.common.lynx.LynxFontLoader$init$1.1

                @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.common.lynx.LynxFontLoader$init$1$1$1", f = "LynxFontLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.sticker.common.lynx.LynxFontLoader$init$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes45.dex */
                public static final class C03811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ CoroutineScope $$this$launch;
                    public final /* synthetic */ Context $context;
                    public final /* synthetic */ Ref.BooleanRef $isLoaded;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03811(Context context, CoroutineScope coroutineScope, Ref.BooleanRef booleanRef, Continuation<? super C03811> continuation) {
                        super(2, continuation);
                        this.$context = context;
                        this.$$this$launch = coroutineScope;
                        this.$isLoaded = booleanRef;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C03811(this.$context, this.$$this$launch, this.$isLoaded, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            LynxFontLoader$init$1.invokeSuspend$loadFont(this.$$this$launch, this.$isLoaded, this.$context);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
                public final Typeface getTypeface(String str, int i) {
                    IAVTypeFaceService iAVTypeFaceServiceTypeFaceService;
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (!booleanRef2.element) {
                        CoroutineScope coroutineScope2 = coroutineScope;
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new C03811(context, coroutineScope2, booleanRef2, null), 3, null);
                    }
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull == null || (iAVTypeFaceServiceTypeFaceService = orNull.typeFaceService()) == null) {
                        return null;
                    }
                    Intrinsics.checkNotNull(str);
                    return iAVTypeFaceServiceTypeFaceService.getTypefaceByFontName(str);
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final void invokeSuspend$loadFont(CoroutineScope coroutineScope, Ref.BooleanRef booleanRef, Context context) {
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS232S0300000_9(coroutineScope, context, booleanRef, 55));
    }
}
