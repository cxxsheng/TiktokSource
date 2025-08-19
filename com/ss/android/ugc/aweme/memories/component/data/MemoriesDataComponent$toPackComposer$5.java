package com.ss.android.ugc.aweme.memories.component.data;

import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.component.data.MemoriesDataComponent$toPackComposer$5", f = "MemoriesDataComponent.kt", i = {}, l = {589, 590}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MemoriesDataComponent$toPackComposer$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<PackComposer> $imageComposers;
    public final /* synthetic */ List<ImageUrlStruct> $imageUrlStruct;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MemoriesDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesDataComponent$toPackComposer$5(List<ImageUrlStruct> list, MemoriesDataComponent memoriesDataComponent, List<PackComposer> list2, Continuation<? super MemoriesDataComponent$toPackComposer$5> continuation) {
        super(2, continuation);
        this.$imageUrlStruct = list;
        this.this$0 = memoriesDataComponent;
        this.$imageComposers = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MemoriesDataComponent$toPackComposer$5 memoriesDataComponent$toPackComposer$5 = new MemoriesDataComponent$toPackComposer$5(this.$imageUrlStruct, this.this$0, this.$imageComposers, continuation);
        memoriesDataComponent$toPackComposer$5.L$0 = obj;
        return memoriesDataComponent$toPackComposer$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.component.data.MemoriesDataComponent$toPackComposer$5$2", f = "MemoriesDataComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.component.data.MemoriesDataComponent$toPackComposer$5$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Pair<String, ImageUrlStruct>> $downloadResult;
        public final /* synthetic */ List<PackComposer> $imageComposers;
        public int label;
        public final /* synthetic */ MemoriesDataComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MemoriesDataComponent memoriesDataComponent, List<PackComposer> list, List<Pair<String, ImageUrlStruct>> list2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = memoriesDataComponent;
            this.$imageComposers = list;
            this.$downloadResult = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$imageComposers, this.$downloadResult, continuation);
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
                if (this.this$0.t0().getPacks().indexOf(CollectionsKt___CollectionsKt.first((List) this.$imageComposers)) < 0) {
                    return Unit.INSTANCE;
                }
                List<Pair<String, ImageUrlStruct>> list = this.$downloadResult;
                List<PackComposer> list2 = this.$imageComposers;
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Pair pair = (Pair) obj2;
                    PackComposer packComposer = list2.get(i);
                    packComposer.getClips().clear();
                    packComposer.clip(new ALambdaS135S1100000_9((String) pair.getFirst(), (ImageUrlStruct) pair.getSecond(), 8));
                    i = i2;
                }
                this.this$0.I0();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objAwaitAll);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitAll);
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList();
            for (ImageUrlStruct imageUrlStruct : this.$imageUrlStruct) {
                Iterator it = MemoriesDataCenter.LIZLLL(null).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        Memento memento = (Memento) next;
                        if (memento.getItemType() == 2 && Intrinsics.areEqual(memento.getImageUrlStruct(), imageUrlStruct)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Memento memento2 = (Memento) next;
                if (memento2 != null) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new MemoriesDataComponent$toPackComposer$5$1$2$job$1(memento2, imageUrlStruct, null), 3, null));
                }
            }
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$imageComposers, (List) objAwaitAll, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
