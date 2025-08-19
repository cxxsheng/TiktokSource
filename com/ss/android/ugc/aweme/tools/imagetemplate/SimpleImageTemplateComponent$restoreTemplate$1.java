package com.ss.android.ugc.aweme.tools.imagetemplate;

import X.C0MDO;
import X.C0SD9;
import X.C0UBK;
import X.C0UC5;
import X.C719870S5m;
import android.os.Handler;
import com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.EditDataHolder;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.FileReader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$restoreTemplate$1", f = "SimpleImageTemplateComponent.kt", i = {}, l = {305, 306}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SimpleImageTemplateComponent$restoreTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0UC5 $callback;
    public final /* synthetic */ EditDataHolder $editDataHolder;
    public int label;
    public final /* synthetic */ SimpleImageTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleImageTemplateComponent$restoreTemplate$1(SimpleImageTemplateComponent simpleImageTemplateComponent, EditDataHolder editDataHolder, C0UC5 c0uc5, Continuation<? super SimpleImageTemplateComponent$restoreTemplate$1> continuation) {
        super(2, continuation);
        this.this$0 = simpleImageTemplateComponent;
        this.$editDataHolder = editDataHolder;
        this.$callback = c0uc5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleImageTemplateComponent$restoreTemplate$1(this.this$0, this.$editDataHolder, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLJIIJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLJIIJ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLJIIJ);
        } else {
            ResultKt.throwOnFailure(objLJIIJ);
            ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
            ResourceManager resourceManagerU0 = this.this$0.u0();
            String mediaId = this.$editDataHolder.getTemplate().getMediaId();
            this.label = 1;
            imageTemplateUtils.getClass();
            objLJIIJ = ImageTemplateUtils.LJIIJ(resourceManagerU0, mediaId, 8000L, this);
            if (objLJIIJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$editDataHolder, (C0UBK) objLJIIJ, this.$callback, null);
        this.label = 2;
        if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$restoreTemplate$1$1", f = "SimpleImageTemplateComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent$restoreTemplate$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0UC5 $callback;
        public final /* synthetic */ EditDataHolder $editDataHolder;
        public final /* synthetic */ C0UBK $result;
        public int label;
        public final /* synthetic */ SimpleImageTemplateComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SimpleImageTemplateComponent simpleImageTemplateComponent, EditDataHolder editDataHolder, C0UBK c0ubk, C0UC5 c0uc5, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = simpleImageTemplateComponent;
            this.$editDataHolder = editDataHolder;
            this.$result = c0ubk;
            this.$callback = c0uc5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$editDataHolder, this.$result, this.$callback, continuation);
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
                final SimpleImageTemplateComponent simpleImageTemplateComponent = this.this$0;
                EditDataHolder editDataHolder = this.$editDataHolder;
                C0UBK c0ubk = this.$result;
                final C0UC5 c0uc5 = this.$callback;
                final C0SD9 c0sd9Invoke = simpleImageTemplateComponent.d.LIZJ().invoke();
                if (c0sd9Invoke != null) {
                    if (c0ubk != null && c0sd9Invoke.LJIIIIZZ()) {
                        String str = simpleImageTemplateComponent.u0().LIZIZ;
                        simpleImageTemplateComponent.u0().LIZIZ = c0ubk.LIZIZ;
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(editDataHolder.getEditDataPath()));
                        Throwable th = null;
                        try {
                            String text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            if (c0sd9Invoke.LJIIJJI(text)) {
                                ((Handler) simpleImageTemplateComponent.g.getValue()).post(new Runnable() { // from class: X.0UC0
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c0uc5.LIZ(false);
                                        c0uc5.LIZIZ(true);
                                        SimpleImageTemplateComponent simpleImageTemplateComponent2 = simpleImageTemplateComponent;
                                        String strSave = c0sd9Invoke.save();
                                        if (strSave == null) {
                                            strSave = "";
                                        }
                                        simpleImageTemplateComponent2.j = strSave;
                                    }
                                });
                                editDataHolder.getOriginImgPath();
                                simpleImageTemplateComponent.l = editDataHolder.getTemplate();
                            } else {
                                C719870S5m.LIZJ.LJIIJ("restore ImageTemplate failed, due to imageEditor restoreTemplate failed.");
                                simpleImageTemplateComponent.u0().LIZIZ = str;
                                c0uc5.LIZ(true);
                                c0uc5.LIZIZ(false);
                            }
                        } finally {
                        }
                    } else {
                        c0uc5.LIZIZ(false);
                        c0uc5.LIZ(true);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
