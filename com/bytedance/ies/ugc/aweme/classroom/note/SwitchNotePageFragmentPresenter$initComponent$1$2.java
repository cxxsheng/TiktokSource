package com.bytedance.ies.ugc.aweme.classroom.note;

import com.bytedance.ies.ugc.aweme.classroom.course.video.note.OpenNotePage;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$1$2", f = "SwitchNotePageFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchNotePageFragmentPresenter$initComponent$1$2 extends SuspendLambda implements Function2<OpenNotePage, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchNotePageFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchNotePageFragmentPresenter$initComponent$1$2(SwitchNotePageFragmentPresenter switchNotePageFragmentPresenter, Continuation<? super SwitchNotePageFragmentPresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = switchNotePageFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchNotePageFragmentPresenter$initComponent$1$2 switchNotePageFragmentPresenter$initComponent$1$2 = new SwitchNotePageFragmentPresenter$initComponent$1$2(this.this$0, continuation);
        switchNotePageFragmentPresenter$initComponent$1$2.L$0 = obj;
        return switchNotePageFragmentPresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OpenNotePage openNotePage, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(openNotePage, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto Ld4
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r4 = r6.L$0
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.OpenNotePage r4 = (com.bytedance.ies.ugc.aweme.classroom.course.video.note.OpenNotePage) r4
            com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter r1 = r6.this$0
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType r0 = r4.getVideoOrientation()
            com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment r0 = r1.w0(r0)
            java.lang.String r3 = "classroom_note"
            if (r0 != 0) goto L7a
            com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter r0 = r6.this$0
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel r2 = r0.i0()
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType r1 = r4.getVideoOrientation()
            r0 = 0
            r2.jl1(r1, r0)
            X.0Wx0 r0 = com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment.Companion
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType r2 = r4.getVideoOrientation()
            r0.getClass()
            java.lang.String r0 = "videoOrientation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment r5 = new com.bytedance.ies.ugc.aweme.classroom.note.NoteContainerDialogFragment
            r5.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r0 = "start_note_page"
            r1.putSerializable(r0, r4)
            java.lang.String r0 = "video_orientation"
            r1.putSerializable(r0, r2)
            r5.setArguments(r1)
            com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter r0 = r6.this$0
            androidx.fragment.app.FragmentManager r2 = r0.b0()
            com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter r0 = r6.this$0
            X.0Wwz r1 = r0.o
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType r0 = r4.getVideoOrientation()
            java.lang.String r0 = r1.LIZ(r0)
            r5.show(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "newNoteContainer, openNotePage="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C844080Wx9.LIZ(r3, r0)
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            androidx.fragment.app.FragmentManager r2 = r0.getChildFragmentManager()
            java.lang.String r0 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            androidx.fragment.app.Fragment r1 = X.C844090WxA.LIZJ(r2)
            if (r1 == 0) goto Lbb
            com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter r0 = r6.this$0
            r0.getClass()
            boolean r0 = r1 instanceof X.C844140WxF
            if (r0 == 0) goto Lb0
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType r1 = com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType.NoteEditPage
        L94:
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType r0 = r4.getNotePageType()
            if (r0 != r1) goto Lbd
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "openNotePageType=topFragmentPageType, openNotePage="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C844080Wx9.LIZ(r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb0:
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment
            if (r0 == 0) goto Lbb
            com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment r1 = (com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment) r1
            com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType r1 = r1.vV()
            goto L94
        Lbb:
            r1 = 0
            goto L94
        Lbd:
            X.C844090WxA.LIZ(r2, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "addNoteChildToContainer, openNotePage="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C844080Wx9.LIZ(r3, r0)
            goto L77
        Ld4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter$initComponent$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
