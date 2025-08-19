package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.C845120Wyp;
import X.InterfaceC844280WxT;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ScrollTarget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListScrollPresenter$observerScrollTo$1$5", f = "LessonListScrollPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class LessonListScrollPresenter$observerScrollTo$1$5 extends SuspendLambda implements Function4<String, String, ScrollTarget, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public int label;
    public final /* synthetic */ C845120Wyp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListScrollPresenter$observerScrollTo$1$5(C845120Wyp c845120Wyp, Continuation<? super LessonListScrollPresenter$observerScrollTo$1$5> continuation) {
        super(4, continuation);
        this.this$0 = c845120Wyp;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(String str, String str2, ScrollTarget scrollTarget, Continuation<? super Unit> continuation) {
        LessonListScrollPresenter$observerScrollTo$1$5 lessonListScrollPresenter$observerScrollTo$1$5 = new LessonListScrollPresenter$observerScrollTo$1$5(this.this$0, continuation);
        lessonListScrollPresenter$observerScrollTo$1$5.L$0 = str;
        lessonListScrollPresenter$observerScrollTo$1$5.L$1 = str2;
        lessonListScrollPresenter$observerScrollTo$1$5.L$2 = scrollTarget;
        return lessonListScrollPresenter$observerScrollTo$1$5.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        final int itemCount;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            Object obj3 = this.L$1;
            final ScrollTarget scrollTarget = (ScrollTarget) this.L$2;
            if (Intrinsics.areEqual(obj3, this.this$0.o.getUniqueId())) {
                Iterator it = CollectionsKt___CollectionsKt.withIndex(v0().getData().getData()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        IndexedValue indexedValue = (IndexedValue) it.next();
                        int index = indexedValue.getIndex();
                        Object value = indexedValue.getValue();
                        if (Intrinsics.areEqual(((InterfaceC844280WxT) value).getUniqueId(), obj2)) {
                            pair = TuplesKt.to(Boxing.boxInt(index), value);
                            break;
                        }
                    } else {
                        pair = TuplesKt.to(Boxing.boxInt(-1), null);
                        break;
                    }
                }
                final int iIntValue = ((Number) pair.getFirst()).intValue();
                Object second = pair.getSecond();
                RecyclerView.Adapter adapter = w0().getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (iIntValue >= 0 && iIntValue < itemCount && second != null) {
                    RecyclerView recyclerViewW0 = w0();
                    final C845120Wyp c845120Wyp = this.this$0;
                    TimonTransmit.android_view_View_postOnAnimationDelayed(recyclerViewW0, new Runnable() { // from class: X.0Wys
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SnapHelper snapHelper;
                            C344410DVk c344410DVk;
                            int i = C845160Wyt.LIZ[scrollTarget.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        w0().scrollToPosition(iIntValue);
                                        return;
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                                int i2 = iIntValue;
                                if (i2 >= 0 && i2 < itemCount - 1) {
                                    i2++;
                                }
                                w0().scrollToPosition(i2);
                                return;
                            }
                            RecyclerView recyclerViewW02 = w0();
                            int i3 = iIntValue;
                            Intrinsics.checkNotNullParameter(recyclerViewW02, "<this>");
                            Object tag = recyclerViewW02.getTag(R.id.dt__res_0x7f0a1d04);
                            if (tag instanceof SnapHelper) {
                                snapHelper = (SnapHelper) tag;
                            } else {
                                snapHelper = null;
                            }
                            if ((snapHelper instanceof C344410DVk) && (c344410DVk = (C344410DVk) snapHelper) != null) {
                                c344410DVk.LIZLLL = i3;
                            }
                            recyclerViewW02.smoothScrollToPosition(i3);
                        }
                    }, 200L);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
