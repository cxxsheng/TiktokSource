package com.bytedance.ies.ugc.aweme.classroom.note;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C843980Wwz;
import X.C844180WxJ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationState;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class SwitchNotePageFragmentPresenter extends AbstractC843410Ww4 {
    public static final /* synthetic */ int p = 0;

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f7638m;
    public final ViewModelLazy n;
    public final C843980Wwz o;

    public SwitchNotePageFragmentPresenter() {
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(82);
        int i = 0;
        this.f7638m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.n = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C844180WxJ.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.o = new C843980Wwz();
    }

    public final NoteContainerDialogFragment w0(OrientationType orientationType) {
        NoteContainerDialogFragment noteContainerDialogFragment;
        Fragment fragmentFindFragmentByTag = b0().findFragmentByTag(this.o.LIZ(orientationType));
        if (!(fragmentFindFragmentByTag instanceof NoteContainerDialogFragment) || (noteContainerDialogFragment = (NoteContainerDialogFragment) fragmentFindFragmentByTag) == null || !noteContainerDialogFragment.isAdded()) {
            return null;
        }
        return noteContainerDialogFragment;
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        AbstractC374180Eez abstractC374180Eez = (AbstractC374180Eez) this.f7638m.getValue();
        AbstractC374180Eez.dl1(abstractC374180Eez, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((NoteOperationState) obj).getOpenNotePage();
            }
        }, false, false, null, new SwitchNotePageFragmentPresenter$initComponent$1$2(this, null), 56);
        AbstractC374180Eez.dl1(abstractC374180Eez, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$1$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((NoteOperationState) obj).getCloseNotePage();
            }
        }, false, false, null, new SwitchNotePageFragmentPresenter$initComponent$1$4(this, null), 56);
        AbstractC374180Eez.dl1(m0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getOrientationType();
            }
        }, true, true, null, new SwitchNotePageFragmentPresenter$initComponent$2$2(this, null), 56);
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new SwitchNotePageFragmentPresenter$initComponent$3$2(this, null), 62);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v0(boolean r9, com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType r10, boolean r11) {
        /*
            r8 = this;
            com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment r7 = r8.w0(r10)
            if (r7 != 0) goto L7
            return
        L7:
            r6 = 0
            r5 = 1
            if (r9 == 0) goto L36
            androidx.fragment.app.FragmentManager r0 = r7.getChildFragmentManager()
            java.lang.String r4 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            androidx.fragment.app.Fragment r1 = X.C844090WxA.LIZJ(r0)
            boolean r0 = r1 instanceof X.C844140WxF
            if (r0 == 0) goto L64
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType r3 = com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType.NoteEditPage
        L1e:
            if (r3 == 0) goto L6f
            androidx.fragment.app.FragmentManager r2 = r7.getChildFragmentManager()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            r0 = 2
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType[] r1 = new com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType[r0]
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType r0 = com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType.NoteEditPage
            r1[r6] = r0
            r1[r5] = r3
            boolean r0 = X.C844090WxA.LIZLLL(r2, r1)
        L34:
            if (r0 != 0) goto L58
        L36:
            if (r11 == 0) goto L60
            r7.dismissAllowingStateLoss()
        L3b:
            X.0Wwz r1 = r8.o
            r1.getClass()
            java.lang.String r0 = "videoOrientation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r10.getInFullScreen()
            if (r0 == 0) goto L59
            int r0 = r1.LIZIZ
            int r0 = r0 + 1
            r1.LIZIZ = r0
        L51:
            java.lang.String r1 = "classroom_note"
            java.lang.String r0 = "dismissNoteContainer"
            X.C844080Wx9.LIZ(r1, r0)
        L58:
            return
        L59:
            int r0 = r1.LIZ
            int r0 = r0 + 1
            r1.LIZ = r0
            goto L51
        L60:
            r7.dismissWithoutAnimation()
            goto L3b
        L64:
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment
            if (r0 == 0) goto L6f
            com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment r1 = (com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment) r1
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType r3 = r1.vV()
            goto L1e
        L6f:
            androidx.fragment.app.FragmentManager r2 = r7.getChildFragmentManager()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType[] r1 = new com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType[r5]
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType r0 = com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType.NoteEditPage
            r1[r6] = r0
            boolean r0 = X.C844090WxA.LIZLLL(r2, r1)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter.v0(boolean, com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType, boolean):void");
    }
}
