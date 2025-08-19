package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.SwitchLoadMoreFragmentPresenter$initComponent$1$2", f = "SwitchLoadMoreFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchLoadMoreFragmentPresenter$initComponent$1$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchLoadMoreFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchLoadMoreFragmentPresenter$initComponent$1$2(SwitchLoadMoreFragmentPresenter switchLoadMoreFragmentPresenter, Continuation<? super SwitchLoadMoreFragmentPresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = switchLoadMoreFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchLoadMoreFragmentPresenter$initComponent$1$2 switchLoadMoreFragmentPresenter$initComponent$1$2 = new SwitchLoadMoreFragmentPresenter$initComponent$1$2(this.this$0, continuation);
        switchLoadMoreFragmentPresenter$initComponent$1$2.L$0 = obj;
        return switchLoadMoreFragmentPresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long anchorCategoryId;
        int anchorType;
        long jLongValue;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SwitchLesson switchLesson = (SwitchLesson) this.L$0;
            if ((switchLesson.getSwitchType() == SwitchLessonType.CLICK_LESSON && switchLesson.getFromFilterCategory() && switchLesson.getFromFilterCategory()) || switchLesson.getSwitchType() == SwitchLessonType.INITIAL) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.this$0.b0().beginTransaction();
                Fragment fragment = this.this$0.f7628m.get();
                if (fragment != null) {
                    fragmentTransactionBeginTransaction.remove(fragment);
                }
                SwitchLoadMoreFragmentPresenter switchLoadMoreFragmentPresenter = this.this$0;
                AnchorInfo anchorInfoV0 = switchLoadMoreFragmentPresenter.v0();
                Long anchorLessonId = null;
                if (anchorInfoV0 != null) {
                    anchorCategoryId = anchorInfoV0.getAnchorCategoryId();
                    anchorLessonId = anchorInfoV0.getAnchorLessonId();
                    anchorType = anchorInfoV0.getAnchorType();
                } else {
                    anchorCategoryId = null;
                    anchorType = 2;
                }
                Bundle bundle = new Bundle();
                long jLongValue2 = -1;
                if (anchorLessonId != null) {
                    jLongValue = anchorLessonId.longValue();
                } else {
                    jLongValue = -1;
                }
                bundle.putLong("anchor_lesson_id", jLongValue);
                if (anchorCategoryId != null) {
                    jLongValue2 = anchorCategoryId.longValue();
                }
                bundle.putLong("anchor_category_id", jLongValue2);
                bundle.putInt("anchor_type", anchorType);
                ClassroomBaseFragment classroomBaseFragment = new ClassroomBaseFragment() { // from class: X.0Wxy
                    public static final /* synthetic */ int h = 0;
                    public final int g = R.layout.__res_0x7f0d0685;

                    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/bytedance/ies/ugc/aweme/classroom/lesson/InitiativeLoadMoreFragment";
                    }

                    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "InitiativeLoadMoreFragment";
                    }

                    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment
                    public final List<QUIModule> subModules() {
                        return null;
                    }

                    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment
                    public final int getLayoutId() {
                        return this.g;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
                    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.util.List<com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.InitiativeLoadMorePresenter> subPresenters() {
                        /*
                            r12 = this;
                            com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.InitiativeLoadMorePresenter r7 = new com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.InitiativeLoadMorePresenter
                            android.os.Bundle r1 = r12.getArguments()
                            r6 = 2
                            if (r1 == 0) goto Lf
                            java.lang.String r0 = "anchor_type"
                            int r6 = r1.getInt(r0, r6)
                        Lf:
                            android.os.Bundle r1 = r12.getArguments()
                            r10 = 0
                            r2 = -1
                            r5 = 0
                            if (r1 == 0) goto L4d
                            java.lang.String r0 = "anchor_category_id"
                            long r0 = r1.getLong(r0, r2)
                            java.lang.Long r4 = java.lang.Long.valueOf(r0)
                            long r8 = r4.longValue()
                            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                            if (r0 < 0) goto L4d
                        L2c:
                            android.os.Bundle r1 = r12.getArguments()
                            if (r1 == 0) goto L45
                            java.lang.String r0 = "anchor_lesson_id"
                            long r0 = r1.getLong(r0, r2)
                            java.lang.Long r3 = java.lang.Long.valueOf(r0)
                            long r1 = r3.longValue()
                            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                            if (r0 < 0) goto L45
                            r5 = r3
                        L45:
                            r7.<init>(r6, r4, r5)
                            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r7)
                            return r0
                        L4d:
                            r4 = r5
                            goto L2c
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C844590Wxy.subPresenters():java.util.List");
                    }
                };
                classroomBaseFragment.setArguments(bundle);
                switchLoadMoreFragmentPresenter.f7628m = new WeakReference<>(classroomBaseFragment);
                fragmentTransactionBeginTransaction.add(classroomBaseFragment, "SWITCH_LOAD_MORE_FRAGMENT");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
