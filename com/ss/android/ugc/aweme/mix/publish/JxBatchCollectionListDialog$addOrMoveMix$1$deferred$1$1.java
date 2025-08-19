package com.ss.android.ugc.aweme.mix.publish;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Triple;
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
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.JxBatchCollectionListDialog$addOrMoveMix$1$deferred$1$1", f = "JxBatchCollectionListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class JxBatchCollectionListDialog$addOrMoveMix$1$deferred$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Triple<Aweme, String, Boolean>> $validAwemes;
    public int label;
    public final /* synthetic */ JxBatchCollectionListDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public JxBatchCollectionListDialog$addOrMoveMix$1$deferred$1$1(JxBatchCollectionListDialog jxBatchCollectionListDialog, List<? extends Triple<? extends Aweme, String, Boolean>> list, Continuation<? super JxBatchCollectionListDialog$addOrMoveMix$1$deferred$1$1> continuation) {
        super(2, continuation);
        this.this$0 = jxBatchCollectionListDialog;
        this.$validAwemes = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JxBatchCollectionListDialog$addOrMoveMix$1$deferred$1$1(this.this$0, this.$validAwemes, continuation);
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
            Function4<? super List<String>, ? super List<String>, ? super MixStruct, ? super Boolean, Unit> function4 = this.this$0.addCompilationCallback;
            if (function4 == null) {
                return null;
            }
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            List<Triple<Aweme, String, Boolean>> list = this.$validAwemes;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Triple) it.next()).getSecond());
            }
            function4.invoke(listEmptyList, arrayList, null, Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
