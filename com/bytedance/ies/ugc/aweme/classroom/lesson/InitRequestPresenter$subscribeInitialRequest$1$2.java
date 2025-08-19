package com.bytedance.ies.ugc.aweme.classroom.lesson;

import X.AbstractC844520Wxr;
import X.C373940Eeb;
import X.C844080Wx9;
import X.C844490Wxo;
import X.C844500Wxp;
import X.C844510Wxq;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.classroom.classroom_base.performance.ClassroomPageMonitorEvent;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import org.json.JSONException;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeInitialRequest$1$2", f = "InitRequestPresenter.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class InitRequestPresenter$subscribeInitialRequest$1$2 extends SuspendLambda implements Function2<AbstractC844520Wxr, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InitRequestPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitRequestPresenter$subscribeInitialRequest$1$2(InitRequestPresenter initRequestPresenter, Continuation<? super InitRequestPresenter$subscribeInitialRequest$1$2> continuation) {
        super(2, continuation);
        this.this$0 = initRequestPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InitRequestPresenter$subscribeInitialRequest$1$2 initRequestPresenter$subscribeInitialRequest$1$2 = new InitRequestPresenter$subscribeInitialRequest$1$2(this.this$0, continuation);
        initRequestPresenter$subscribeInitialRequest$1$2.L$0 = obj;
        return initRequestPresenter$subscribeInitialRequest$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC844520Wxr abstractC844520Wxr, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC844520Wxr, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Long anchorLessonId;
        Long anchorCategoryId;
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
            AbstractC844520Wxr abstractC844520Wxr = (AbstractC844520Wxr) this.L$0;
            if (abstractC844520Wxr.LIZIZ) {
                this.this$0.z0(true);
            }
            if (abstractC844520Wxr instanceof C844490Wxo) {
                InitRequestPresenter initRequestPresenter = this.this$0;
                this.label = 1;
                if (initRequestPresenter.v0(abstractC844520Wxr, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (abstractC844520Wxr instanceof C844510Wxq) {
                InitRequestPresenter initRequestPresenter2 = this.this$0;
                initRequestPresenter2.getClass();
                ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(QPresenterKt.getContext(initRequestPresenter2)).markCategoryNetStart();
                ClassroomEzLessonListViewModel classroomEzLessonListViewModelX0 = initRequestPresenter2.x0(initRequestPresenter2.Z(), abstractC844520Wxr.LIZ, 1, null, null, null, LessonListSourceType.ONLY_CATEGORY);
                initRequestPresenter2.p = classroomEzLessonListViewModelX0;
                C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(initRequestPresenter2.c0()), null, null, new InitRequestPresenter$subscribeListViewModelRefreshResult$1(classroomEzLessonListViewModelX0, new ALambdaS493S0200000_20(abstractC844520Wxr, initRequestPresenter2, 5), new ALambdaS493S0200000_20(initRequestPresenter2, abstractC844520Wxr, 6), null), 7);
                classroomEzLessonListViewModelX0.bl1();
            } else if (abstractC844520Wxr instanceof C844500Wxp) {
                InitRequestPresenter initRequestPresenter3 = this.this$0;
                AnchorInfo anchorInfo = ((C844500Wxp) abstractC844520Wxr).LIZJ;
                initRequestPresenter3.getClass();
                ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(QPresenterKt.getContext(initRequestPresenter3)).markLessonNetStart();
                int i2 = 4;
                if (anchorInfo == null || anchorInfo.getAnchorType() != 4) {
                    i2 = 2;
                }
                if (anchorInfo != null) {
                    if (anchorInfo.getAnchorType() == 1) {
                        anchorLessonId = anchorInfo.getAnchorCategoryId();
                    } else {
                        anchorLessonId = anchorInfo.getAnchorLessonId();
                    }
                } else {
                    anchorLessonId = null;
                }
                ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseTypeZ = initRequestPresenter3.Z();
                long j = abstractC844520Wxr.LIZ;
                Long lK0 = initRequestPresenter3.k0();
                if (anchorInfo != null) {
                    anchorCategoryId = anchorInfo.getAnchorCategoryId();
                } else {
                    anchorCategoryId = null;
                }
                ClassroomEzLessonListViewModel classroomEzLessonListViewModelX02 = initRequestPresenter3.x0(classroomMonitor$Value$CourseTypeZ, j, i2, anchorLessonId, lK0, anchorCategoryId, LessonListSourceType.MIXED);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("课时列表请求发起 接收的锚点信息为 ");
                sb.append(anchorInfo);
                sb.append(" 实际使用 anchorType : ");
                sb.append(i2);
                sb.append("  anchorId");
                sb.append(anchorLessonId);
                sb.append(' ');
                C844080Wx9.LIZ("Classroom_page_init_request", StringBuilderCache.release(sb));
                C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(initRequestPresenter3.c0()), null, null, new InitRequestPresenter$subscribeListViewModelRefreshResult$1(classroomEzLessonListViewModelX02, new ALambdaS493S0200000_20(initRequestPresenter3, abstractC844520Wxr, 8), new ALambdaS493S0200000_20(initRequestPresenter3, abstractC844520Wxr, 9), null), 7);
                classroomEzLessonListViewModelX02.bl1();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Unit.INSTANCE;
    }
}
