package com.bytedance.android.shopping.anchorv3.commentv2;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper$preloadUIV2$1", f = "CommentPreloadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CommentPreloadHelper$preloadUIV2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentPreloadHelper$preloadUIV2$1(Context context, Continuation<? super CommentPreloadHelper$preloadUIV2$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommentPreloadHelper$preloadUIV2$1 commentPreloadHelper$preloadUIV2$1 = new CommentPreloadHelper$preloadUIV2$1(this.$context, continuation);
        commentPreloadHelper$preloadUIV2$1.L$0 = obj;
        return commentPreloadHelper$preloadUIV2$1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Boxing.boxInt(R.layout.__res_0x7f0d0c73), Boxing.boxInt(R.layout.__res_0x7f0d0c75), Boxing.boxInt(R.layout.__res_0x7f0d0c8f), Boxing.boxInt(R.layout.__res_0x7f0d0c8b), Boxing.boxInt(R.layout.__res_0x7f0d0c8d));
            Context context = this.$context;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMutableListOf, 10));
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CommentPreloadHelper$preloadUIV2$1$1$1(context, ((Number) it.next()).intValue(), null), 3, null));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
