package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import X.AbstractC374180Eez;
import X.C842160Wu3;
import X.InterfaceC843780Wwf;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.bean.AwemeLessonNoteInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceRange;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.OpenNotePage;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS133S0110000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class NoteOperationViewModel extends AbstractC374180Eez<NoteOperationState> {
    public final MutableSharedFlow<NoteOperationState> b;
    public final MutableSharedFlow<NoteOperationState> c;

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<NoteOperationState> Yk1() {
        return this.c;
    }

    public NoteOperationViewModel() {
        MutableSharedFlow<NoteOperationState> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
        this.b = MutableSharedFlow;
        this.c = MutableSharedFlow;
    }

    public final void gl1(OrientationType videoOrientation) {
        Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
        el1(new ALambdaS133S0110000_20(videoOrientation, false, 1));
    }

    public final void jl1(OrientationType videoOrientation) {
        Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
        el1(new ALambdaS851S0100000_20(videoOrientation, 107));
    }

    public final void ml1(OrientationType videoOrientation) {
        Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
        el1(new ALambdaS851S0100000_20(videoOrientation, 109));
    }

    public static LessonState hl1(OpenNotePage.OpenNoteListPage openNoteListPage) {
        double dIntValue;
        if (openNoteListPage != null) {
            String lessonId = openNoteListPage.getLessonId();
            if (lessonId == null) {
                lessonId = "";
            }
            AwemeLessonNoteInfo awemeLessonNoteInfo = new AwemeLessonNoteInfo(openNoteListPage.getVideoGroupId(), null, 0, 0);
            Integer videoDuration = openNoteListPage.getVideoDuration();
            if (videoDuration != null) {
                dIntValue = videoDuration.intValue();
            } else {
                dIntValue = 0.0d;
            }
            return new LessonState(lessonId, "", "", 0.0d, 0, 0, LessonVideoPlayState.NOT_PLAYED, null, new VideoInfo(null, null, null, dIntValue, 0L, 0L, null, null, null, null, 0), null, null, LessonStatus.VIDEO, null, null, awemeLessonNoteInfo, "", null);
        }
        return null;
    }

    public final void kl1(OrientationType videoOrientation, FragmentActivity activity) {
        long j;
        Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (videoOrientation.getInFullScreen()) {
            InterfaceC843780Wwf interfaceC843780WwfLIZ = C842160Wu3.LIZ(activity);
            if (interfaceC843780WwfLIZ != null) {
                interfaceC843780WwfLIZ.LJII(false);
            }
            if (videoOrientation.getInPortrait()) {
                j = 100;
            } else {
                j = 500;
            }
            TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Runnable() { // from class: X.0WxH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.jl1(OrientationType.HALF_SCREEN);
                }
            }, j);
            return;
        }
        jl1(OrientationType.HALF_SCREEN);
    }

    public final void il1(OrientationType videoOrientation, LessonState lessonState, String str) {
        Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
        ll1(NotePageType.AllNotePage, videoOrientation, true, lessonState, "0", str, new ServiceRange(0L, 0L), 1);
    }

    public final void ll1(NotePageType notePageType, OrientationType orientationType, boolean z, LessonState lessonState, String str, String str2, ServiceRange serviceRange, int i) {
        String videoGroupId;
        String uniqueId;
        AwemeLessonNoteInfo noteInfo;
        Integer numValueOf = null;
        if (lessonState != null && (noteInfo = lessonState.getNoteInfo()) != null) {
            videoGroupId = noteInfo.getVideoGroupId();
        } else {
            videoGroupId = null;
            if (lessonState == null) {
                uniqueId = null;
            }
            el1(new ALambdaS851S0100000_20(new OpenNotePage.OpenNoteListPage(notePageType, orientationType, z, videoGroupId, uniqueId, numValueOf, str, str2, serviceRange, i, false), 108));
        }
        uniqueId = lessonState.getUniqueId();
        VideoInfo video = lessonState.getVideo();
        if (video != null) {
            numValueOf = Integer.valueOf((int) video.getDuration());
        }
        el1(new ALambdaS851S0100000_20(new OpenNotePage.OpenNoteListPage(notePageType, orientationType, z, videoGroupId, uniqueId, numValueOf, str, str2, serviceRange, i, false), 108));
    }
}
