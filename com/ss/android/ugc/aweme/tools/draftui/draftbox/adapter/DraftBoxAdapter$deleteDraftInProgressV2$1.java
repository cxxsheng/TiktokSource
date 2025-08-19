package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter;

import X.C425840Gg7;
import X.C425890GgC;
import X.InterfaceC679930Qey;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.DraftBoxAdapter$deleteDraftInProgressV2$1", f = "DraftBoxAdapter.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftBoxAdapter$deleteDraftInProgressV2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC679930Qey $dialog;
    public final /* synthetic */ ArrayList<AwemeDraft> $draftDeleted;
    public final /* synthetic */ List<BriefAwemeDraft> $shouldDeleteList;
    public int label;
    public final /* synthetic */ C425840Gg7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftBoxAdapter$deleteDraftInProgressV2$1(List<? extends BriefAwemeDraft> list, C425840Gg7 c425840Gg7, InterfaceC679930Qey interfaceC679930Qey, ArrayList<AwemeDraft> arrayList, Continuation<? super DraftBoxAdapter$deleteDraftInProgressV2$1> continuation) {
        super(2, continuation);
        this.$shouldDeleteList = list;
        this.this$0 = c425840Gg7;
        this.$dialog = interfaceC679930Qey;
        this.$draftDeleted = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftBoxAdapter$deleteDraftInProgressV2$1(this.$shouldDeleteList, this.this$0, this.$dialog, this.$draftDeleted, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.DraftBoxAdapter$deleteDraftInProgressV2$1$2", f = "DraftBoxAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.DraftBoxAdapter$deleteDraftInProgressV2$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ArrayList<AwemeDraft> $draftDeleted;
        public int label;
        public final /* synthetic */ C425840Gg7 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ArrayList<AwemeDraft> arrayList, C425840Gg7 c425840Gg7, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$draftDeleted = arrayList;
            this.this$0 = c425840Gg7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$draftDeleted, this.this$0, continuation);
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
                Iterator<AwemeDraft> it = this.$draftDeleted.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    AwemeDraft next = it.next();
                    List<T> list = this.this$0.f3277m;
                    Intrinsics.checkNotNullExpressionValue(list, "access$getMItems$p$s1877470053(...)");
                    Iterator it2 = list.iterator();
                    int i = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(((BriefAwemeDraft) it2.next()).LIZIZ(), next.LIZIZ())) {
                            if (i >= 0) {
                                this.this$0.f3277m.remove(i);
                                this.this$0.notifyItemRemoved(i);
                            }
                        } else {
                            i++;
                        }
                    }
                    this.this$0.q.aQ(null, next);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<BriefAwemeDraft> list = this.$shouldDeleteList;
            Intrinsics.checkNotNullParameter(list, "<this>");
            ArrayList arrayList = new ArrayList();
            for (BriefAwemeDraft briefAwemeDraftQueryDraft : list) {
                if (!(briefAwemeDraftQueryDraft instanceof AwemeDraft)) {
                    briefAwemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(briefAwemeDraftQueryDraft.LIZIZ());
                }
                if (briefAwemeDraftQueryDraft != null) {
                    arrayList.add(briefAwemeDraftQueryDraft);
                }
            }
            List<BriefAwemeDraft> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
            C425840Gg7 c425840Gg7 = this.this$0;
            ArrayList<AwemeDraft> arrayList2 = this.$draftDeleted;
            for (BriefAwemeDraft briefAwemeDraft : list2) {
                c425840Gg7.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[deleteDraft]: creation id = ");
                C425890GgC c425890GgCLIZ = briefAwemeDraft.LIZ();
                if (c425890GgCLIZ != null) {
                    strLIZIZ = c425890GgCLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                sb.append(strLIZIZ);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                DraftServiceOld.LIZ.LIZJ(briefAwemeDraft, "user_click", false, false);
                c425840Gg7.x.add(briefAwemeDraft.LIZIZ());
                arrayList2.add(briefAwemeDraft);
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$draftDeleted, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C425840Gg7 c425840Gg72 = this.this$0;
        InterfaceC679930Qey interfaceC679930Qey = this.$dialog;
        ArrayList<AwemeDraft> arrayList3 = this.$draftDeleted;
        Lifecycle lifecycle = c425840Gg72.o.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getMain(), null, new DraftBoxAdapter$notifyDelete$1(interfaceC679930Qey, c425840Gg72, arrayList3, null), 2, null);
        return Unit.INSTANCE;
    }
}
