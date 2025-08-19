package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceRange;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class OpenNotePage implements Serializable {
    public final boolean allowClearBackStack;
    public final NotePageType notePageType;
    public final OrientationType videoOrientation;

    public static final class OpenNoteListPage extends OpenNotePage {
        public final String curUserId;
        public final ServiceRange forecastSegment;
        public boolean isFirstCard;
        public final String lessonId;
        public final int orderType;
        public final String userId;
        public final Integer videoDuration;
        public final String videoGroupId;

        public final String getCurUserId() {
            return this.curUserId;
        }

        public final ServiceRange getForecastSegment() {
            return this.forecastSegment;
        }

        public final String getLessonId() {
            return this.lessonId;
        }

        public final int getOrderType() {
            return this.orderType;
        }

        public final String getUserId() {
            return this.userId;
        }

        public final Integer getVideoDuration() {
            return this.videoDuration;
        }

        public final String getVideoGroupId() {
            return this.videoGroupId;
        }

        public final boolean isFirstCard() {
            return this.isFirstCard;
        }

        public final void setFirstCard(boolean z) {
            this.isFirstCard = z;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenNoteListPage(NotePageType notePageType, OrientationType videoOrientation, boolean z, String str, String str2, Integer num, String str3, String str4, ServiceRange serviceRange, int i, boolean z2) {
            super(notePageType, videoOrientation, z, null);
            Intrinsics.checkNotNullParameter(notePageType, "notePageType");
            Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
            this.videoGroupId = str;
            this.lessonId = str2;
            this.videoDuration = num;
            this.userId = str3;
            this.curUserId = str4;
            this.forecastSegment = serviceRange;
            this.orderType = i;
            this.isFirstCard = z2;
        }
    }

    public final boolean getAllowClearBackStack() {
        return this.allowClearBackStack;
    }

    public final NotePageType getNotePageType() {
        return this.notePageType;
    }

    public final OrientationType getVideoOrientation() {
        return this.videoOrientation;
    }

    public static final class OpenNoteEditPage extends OpenNotePage {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenNoteEditPage(NotePageType notePageType, OrientationType videoOrientation, boolean z) {
            super(notePageType, videoOrientation, z, null);
            Intrinsics.checkNotNullParameter(notePageType, "notePageType");
            Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
        }
    }

    public OpenNotePage(NotePageType notePageType, OrientationType orientationType, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this.notePageType = notePageType;
        this.videoOrientation = orientationType;
        this.allowClearBackStack = z;
    }
}
