package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline;

import X.C842420WuT;
import X.C844380Wxd;
import X.C845180Wyv;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.modules.HorizontalLessonListUIModule;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class LessonListContainerViewHolder extends C842420WuT<C844380Wxd> {
    public final Lazy c;
    public boolean d;
    public boolean e;

    public final class ClassroomViewHolderRootUIModule extends QUIModule {
        public final Fragment a;
        public final View b;
        public final /* synthetic */ LessonListContainerViewHolder c;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "LessonListContainerViewHolder$ClassroomViewHolderRootUIModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final /* bridge */ /* synthetic */ QIPresenter presenter() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final List<HorizontalLessonListUIModule> subModules() {
            return CollectionsKt__CollectionsJVMKt.listOf(new HorizontalLessonListUIModule(this.a, this.c.itemView.getId()));
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.b;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClassroomViewHolderRootUIModule(LessonListContainerViewHolder lessonListContainerViewHolder, ClassroomOutlineFragment attachFragment, View container) {
            super(-1, null);
            Intrinsics.checkNotNullParameter(attachFragment, "attachFragment");
            Intrinsics.checkNotNullParameter(container, "container");
            this.c = lessonListContainerViewHolder;
            this.a = attachFragment;
            this.b = container;
        }
    }

    public LessonListContainerViewHolder() {
        super(R.layout.__res_0x7f0d06a8);
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(65));
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(83);
        int i = 0;
        new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomCourseInfoViewModel.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomLessonOperationViewModel.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
        new ViewModelLazy(Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096 A[EDGE_INSN: B:49:0x0096->B:30:0x0096 BREAK  A[LOOP:1: B:26:0x006c->B:36:0x00ae], SYNTHETIC] */
    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow() {
        /*
            r8 = this;
            super.onViewAttachedToWindow()
            android.view.View r0 = r8.itemView
            android.content.Context r0 = r0.getContext()
            java.lang.String r5 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            androidx.fragment.app.FragmentActivity r0 = X.C842540Wuf.LIZ(r0)
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L96
            androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
            java.util.List r7 = r0.getFragments()
            java.lang.String r0 = "getFragments(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto Ld2
            java.lang.Class<com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment> r6 = com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment.class
            java.util.Iterator r2 = r7.iterator()
        L2f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcf
            java.lang.Object r1 = r2.next()
            java.lang.Class r0 = r1.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L4d
            java.lang.Class r0 = r1.getClass()
            boolean r0 = r6.isAssignableFrom(r0)
            if (r0 == 0) goto L2f
        L4d:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto Lb3
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment
            if (r0 != 0) goto L56
            r1 = r3
        L56:
            com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment r1 = (com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment) r1
        L58:
            com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment r1 = (com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment) r1
            if (r1 == 0) goto L96
            boolean r0 = r8.d
            if (r0 != 0) goto L96
            android.view.View r6 = r1.getView()
            if (r6 == 0) goto L96
            android.view.View r0 = r8.itemView
            android.view.ViewParent r2 = r0.getParent()
        L6c:
            if (r2 == 0) goto L96
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r0 == 0) goto Lae
            kotlin.Lazy r0 = r8.c
            java.lang.Object r7 = r0.getValue()
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r7 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r7
            com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.LessonListContainerViewHolder$ClassroomViewHolderRootUIModule r6 = new com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.LessonListContainerViewHolder$ClassroomViewHolderRootUIModule
            android.view.View r2 = r8.itemView
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r6.<init>(r8, r1, r2)
            android.view.View r0 = r8.itemView
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            r7.init(r6, r0, r1)
            r8.d = r4
        L96:
            boolean r0 = r8.d
            if (r0 == 0) goto Lad
            boolean r0 = r8.e
            if (r0 != 0) goto Lad
            kotlin.Lazy r0 = r8.c
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r1
            java.lang.Class<com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.LessonListContainerViewHolder$ClassroomViewHolderRootUIModule> r0 = com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.LessonListContainerViewHolder.ClassroomViewHolderRootUIModule.class
            r1.bind(r0, r3)
            r8.e = r4
        Lad:
            return
        Lae:
            android.view.ViewParent r2 = r2.getParent()
            goto L6c
        Lb3:
            java.util.Iterator r2 = r7.iterator()
        Lb7:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld2
            java.lang.Object r1 = r2.next()
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Class<com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment> r0 = com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment.class
            androidx.fragment.app.Fragment r1 = X.C842540Wuf.LIZJ(r0, r1)
            if (r1 == 0) goto Lb7
            goto L58
        Lcf:
            r1 = r3
            goto L4d
        Ld2:
            r1 = r3
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.LessonListContainerViewHolder.onViewAttachedToWindow():void");
    }
}
