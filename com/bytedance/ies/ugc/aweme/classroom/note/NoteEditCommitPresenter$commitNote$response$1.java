package com.bytedance.ies.ugc.aweme.classroom.note;

import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import com.bytedance.ies.ugc.aweme.classroom.api.CreateNoteRequestParams;
import com.bytedance.ies.ugc.aweme.classroom.bean.AwemeLessonNoteInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.CreateNoteResponse;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditPageState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewItem;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$commitNote$response$1", f = "NoteEditCommitPresenter.kt", i = {}, l = {BalanceExecutionNormalLow.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class NoteEditCommitPresenter$commitNote$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ClassroomApiResponse<CreateNoteResponse>>, Object> {
    public int label;
    public final /* synthetic */ NoteEditCommitPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteEditCommitPresenter$commitNote$response$1(NoteEditCommitPresenter noteEditCommitPresenter, Continuation<? super NoteEditCommitPresenter$commitNote$response$1> continuation) {
        super(2, continuation);
        this.this$0 = noteEditCommitPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoteEditCommitPresenter$commitNote$response$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ClassroomApiResponse<CreateNoteResponse>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String videoGroupId;
        AwemeLessonNoteInfo noteInfo;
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
            NoteEditPageState noteEditPageStateHl1 = this.this$0.x0().hl1();
            Lazy lazy = ClassroomApi.LIZ;
            CreateNoteRequestParams createNoteRequestParams = new CreateNoteRequestParams();
            NoteEditCommitPresenter noteEditCommitPresenter = this.this$0;
            LessonState currentLesson = noteEditCommitPresenter.m0().hl1().getCurrentLesson();
            if (currentLesson == null || (noteInfo = currentLesson.getNoteInfo()) == null || (videoGroupId = noteInfo.getVideoGroupId()) == null) {
                videoGroupId = "";
            }
            createNoteRequestParams.videoGroupId(videoGroupId);
            createNoteRequestParams.content(StringsKt__StringsKt.trimStart((CharSequence) StringsKt__StringsKt.trimEnd((CharSequence) noteEditPageStateHl1.getInputText().toString()).toString()).toString());
            List data = ((EzListViewModel) noteEditCommitPresenter.r.getValue()).getData().getData();
            ArrayList arrayList = new ArrayList();
            Iterator it = data.iterator();
            while (it.hasNext()) {
                String str = ((NoteImageViewItem) it.next()).LIZJ;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            createNoteRequestParams.imageUriList(arrayList);
            createNoteRequestParams.videoTimestamp(noteEditPageStateHl1.getVideoTimestamp() / 1000);
            createNoteRequestParams.isPublic(noteEditPageStateHl1.isPublic());
            this.label = 1;
            obj = ClassroomApi.LIZIZ().createNote(createNoteRequestParams, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
