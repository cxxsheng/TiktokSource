package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.AbstractC374180Eez;
import X.C374190Ef0;
import X.C844730WyC;
import X.InterfaceC844280WxT;
import X.InterfaceC845230Wz0;
import androidx.lifecycle.ViewModelLazy;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.utils.ItemImpressionHelper;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class LessonListViewInitPresenter extends AbsLessonListPresenter implements InterfaceC845230Wz0 {
    public static final /* synthetic */ int C = 0;
    public final ItemImpressionHelper A;
    public boolean B;
    public final ViewModelLazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC845230Wz0
    public final OrientationType LLLFF() {
        return y0();
    }

    @Override // X.InterfaceC845230Wz0
    public final LessonListSourceType LLLLLLLZIL() {
        return z0();
    }

    @Override // X.InterfaceC845230Wz0
    public final Long a() {
        return this.o.getAnchorCategoryId();
    }

    @Override // X.InterfaceC845230Wz0
    public final List<InterfaceC844280WxT> LLZZLLIL() {
        return v0().getData().getData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListViewInitPresenter(LessonListPresenterParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = false;
        z = false;
        this.v = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C374190Ef0.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), z ? 1 : 0);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS545S0200000_20(this, params, 24));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(64));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 146));
        this.A = new ItemImpressionHelper();
        if (params.getFromFilterCategory() && z0() != LessonListSourceType.ONLY_CATEGORY) {
            z = true;
        }
        this.B = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B0(com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState r4) {
        /*
            r3 = this;
            boolean r0 = r3.B
            if (r0 == 0) goto L5
            return
        L5:
            if (r4 != 0) goto L39
            kotlin.Lazy r0 = r3.x
            java.lang.Object r0 = r0.getValue()
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r1 = r0.findFirstVisibleItemPosition()
            if (r1 < 0) goto L82
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel r0 = r3.v0()
            java.lang.Object r4 = r0.get(r1)
            X.0WxT r4 = (X.InterfaceC844280WxT) r4
            boolean r0 = r4 instanceof com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState
            if (r0 == 0) goto L77
            X.0Wyv r0 = r3.m0()
            java.lang.Object r0 = r0.hl1()
            com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState r0 = (com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState) r0
            java.util.List r0 = r0.getCategories()
            int r2 = r0.indexOf(r4)
            if (r2 > 0) goto L5c
            com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState r4 = (com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState) r4
        L39:
            X.0Wyv r0 = r3.m0()
            java.lang.Object r0 = r0.hl1()
            com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState r0 = (com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState) r0
            com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState r0 = r0.getCurrentCategory()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L5b
            X.0Wyv r2 = r3.m0()
            kotlin.jvm.internal.ALambdaS904S0100000_20 r1 = new kotlin.jvm.internal.ALambdaS904S0100000_20
            r0 = 67
            r1.<init>(r4, r0)
            r2.il1(r1)
        L5b:
            return
        L5c:
            X.0Wyv r0 = r3.m0()
            java.lang.Object r0 = r0.hl1()
            com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState r0 = (com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState) r0
            java.util.List r1 = r0.getCategories()
            int r0 = r2 + (-1)
            java.lang.Object r4 = r1.get(r0)
            boolean r0 = r4 instanceof com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState
            if (r0 == 0) goto L82
            com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState r4 = (com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState) r4
            goto L39
        L77:
            boolean r0 = r4 instanceof com.bytedance.ies.ugc.aweme.classroom.model.LessonState
            if (r0 == 0) goto L82
            com.bytedance.ies.ugc.aweme.classroom.model.LessonState r4 = (com.bytedance.ies.ugc.aweme.classroom.model.LessonState) r4
            com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState r4 = r4.getParentCategory()
            goto L39
        L82:
            r4 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter.B0(com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003a  */
    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.AbsLessonListPresenter, X.C843420Ww5, X.AbstractC843410Ww4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(com.ss.android.ugc.aweme.kiwi.model.QModel r14) {
        /*
            Method dump skipped, instructions count: 971
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter.s0(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    @Override // X.InterfaceC845230Wz0
    public final void LJJLIIIJJI(final boolean z, final LessonState lessonState) {
        Intrinsics.checkNotNullParameter(lessonState, "lessonState");
        ((AbstractC374180Eez) this.v.getValue()).el1(new Function0<C844730WyC>() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter$switchLesson$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C844730WyC invoke() {
                return new C844730WyC(this.this$0.y0(), SwitchLessonType.CLICK_LESSON, z, lessonState);
            }
        });
    }
}
