package com.ss.android.ugc.aweme.school.detail.tabs;

import X.AbstractC858890Xfw;
import X.C858810Xfo;
import X.C858850Xfs;
import X.C858860Xft;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.school.detail.tabs.SchoolDetailContentFragment$initViewModel$1", f = "SchoolDetailContentFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SchoolDetailContentFragment$initViewModel$1 extends SuspendLambda implements Function2<EzPagingEvent.Success<C858850Xfs>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SchoolDetailContentFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchoolDetailContentFragment$initViewModel$1(SchoolDetailContentFragment schoolDetailContentFragment, Continuation<? super SchoolDetailContentFragment$initViewModel$1> continuation) {
        super(2, continuation);
        this.this$0 = schoolDetailContentFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SchoolDetailContentFragment$initViewModel$1 schoolDetailContentFragment$initViewModel$1 = new SchoolDetailContentFragment$initViewModel$1(this.this$0, continuation);
        schoolDetailContentFragment$initViewModel$1.L$0 = obj;
        return schoolDetailContentFragment$initViewModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<C858850Xfs> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinearLayoutManager linearLayoutManager;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            this.this$0.getClass();
            if (obj2 instanceof EzPagingEvent.Success.Refresh) {
                C858860Xft c858860Xft = this.this$0.e;
                if (c858860Xft != null && !CollectionUtils.isEmpty(c858860Xft.LIZLLL)) {
                    Iterator<AbstractC858890Xfw> it = c858860Xft.LIZLLL.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        AbstractC858890Xfw next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        AbstractC858890Xfw abstractC858890Xfw = next;
                        if (abstractC858890Xfw.LIZ == 1) {
                            abstractC858890Xfw.LIZ = 0;
                        }
                    }
                }
                C858860Xft c858860Xft2 = this.this$0.e;
                if (c858860Xft2 != null) {
                    CommentService.LIZ.getClass();
                    if (!CommentServiceImpl.LLLL().LLIIIZ(c858860Xft2.LIZ.getContext())) {
                        c858860Xft2.LIZ();
                    }
                }
                RecyclerView recyclerView = this.this$0.d;
                RecyclerView.LayoutManager layoutManager = null;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(0, 0);
                }
            }
            if (this.this$0.wV().size() == 0) {
                C858810Xfo c858810Xfo = this.this$0.j;
                if (c858810Xfo != null) {
                    c858810Xfo.LLLLLL(false, false);
                }
                this.this$0.vV(1);
            } else {
                C858810Xfo c858810Xfo2 = this.this$0.j;
                if (c858810Xfo2 != null) {
                    c858810Xfo2.LLLLLL(true, false);
                }
                this.this$0.vV(4);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
