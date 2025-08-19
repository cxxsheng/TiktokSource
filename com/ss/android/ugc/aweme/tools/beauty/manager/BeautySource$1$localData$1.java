package com.ss.android.ugc.aweme.tools.beauty.manager;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$1$localData$1", f = "BeautySource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class BeautySource$1$localData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<BeautyCategory>>, Object> {
    public int label;
    public final /* synthetic */ BeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautySource$1$localData$1(BeautySource beautySource, Continuation<? super BeautySource$1$localData$1> continuation) {
        super(2, continuation);
        this.this$0 = beautySource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BeautySource$1$localData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<BeautyCategory>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<BeautyCategory> panelDataFromLocal = this.this$0.LIZ.getPanelDataFromLocal();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            if (panelDataFromLocal != null) {
                for (BeautyCategory beautyCategory : panelDataFromLocal) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) objectRef.element);
                    sb.append(beautyCategory.getCategoryResponse().getName());
                    objectRef.element = StringBuilderCache.release(sb);
                }
            }
            BeautyLog beautyLog = BeautyLog.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LJT getPanelDataFromLocal: ");
            sb2.append((String) objectRef.element);
            String strRelease = StringBuilderCache.release(sb2);
            beautyLog.getClass();
            BeautyLog.LIZIZ(strRelease);
            if (panelDataFromLocal != null) {
                BeautySource beautySource = this.this$0;
                if (!beautySource.LJIJ.LIZJ(beautySource.LIZIZ, panelDataFromLocal)) {
                    BeautyLog.LIZIZ("LJT getPanelDataFromLocal: panel not valid, local is null");
                    return null;
                }
                return panelDataFromLocal;
            }
            return panelDataFromLocal;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
