package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import java.io.Serializable;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ComposerClipInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("anim_duration")
    public final Long animDuration;

    @SerializedName("duration")
    public final int duration;

    @SerializedName("end_scale")
    public final Float endScale;

    @SerializedName("end_tme")
    public final int endTime;

    @SerializedName("height")
    public final int height;

    @SerializedName("init_volume")
    public final float initVolume;

    @SerializedName("rotation")
    public final int rotation;

    @SerializedName("source")
    public final String source;

    @SerializedName("start_scale")
    public final Float startScale;

    @SerializedName("start_time")
    public final int startTime;

    @SerializedName("type")
    public final int type;

    @SerializedName("width")
    public final int width;

    public final ComposerClipInfo copy(int i, String source, int i2, int i3, int i4, int i5, int i6, int i7, Float f, Float f2, Long l, float f3) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new ComposerClipInfo(i, source, i2, i3, i4, i5, i6, i7, f, f2, l, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComposerClipInfo)) {
            return false;
        }
        ComposerClipInfo composerClipInfo = (ComposerClipInfo) obj;
        return this.type == composerClipInfo.type && Intrinsics.areEqual(this.source, composerClipInfo.source) && this.width == composerClipInfo.width && this.height == composerClipInfo.height && this.rotation == composerClipInfo.rotation && this.startTime == composerClipInfo.startTime && this.endTime == composerClipInfo.endTime && this.duration == composerClipInfo.duration && Intrinsics.areEqual((Object) this.startScale, (Object) composerClipInfo.startScale) && Intrinsics.areEqual((Object) this.endScale, (Object) composerClipInfo.endScale) && Intrinsics.areEqual(this.animDuration, composerClipInfo.animDuration) && Float.compare(this.initVolume, composerClipInfo.initVolume) == 0;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.type * 31) + this.source.hashCode()) * 31) + this.width) * 31) + this.height) * 31) + this.rotation) * 31) + this.startTime) * 31) + this.endTime) * 31) + this.duration) * 31;
        Float f = this.startScale;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.endScale;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Long l = this.animDuration;
        return ((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31) + Float.floatToIntBits(this.initVolume);
    }

    public String toString() {
        return "ComposerClipInfo(type=" + this.type + ", source=" + this.source + ", width=" + this.width + ", height=" + this.height + ", rotation=" + this.rotation + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", duration=" + this.duration + ", startScale=" + this.startScale + ", endScale=" + this.endScale + ", animDuration=" + this.animDuration + ", initVolume=" + this.initVolume + ')';
    }

    public final Long getAnimDuration() {
        return this.animDuration;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final Float getEndScale() {
        return this.endScale;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getHeight() {
        return this.height;
    }

    public final float getInitVolume() {
        return this.initVolume;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final String getSource() {
        return this.source;
    }

    public final Float getStartScale() {
        return this.startScale;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public static final class Companion {
        public final ComposerClipInfo toComposerClipInfo(ClipComposer clipComposer) {
            int i;
            Float first;
            Float second;
            Intrinsics.checkNotNullParameter(clipComposer, "<this>");
            if (clipComposer.getType() == InfiniResourceMode.IMAGE) {
                i = 0;
            } else {
                i = 1;
            }
            String fileUrl = clipComposer.getFileUrl();
            int originWidth = clipComposer.getOriginWidth();
            int originHeight = clipComposer.getOriginHeight();
            int originRotation = clipComposer.getOriginRotation();
            int startTime = clipComposer.getStartTime();
            int endTime = clipComposer.getEndTime();
            int duration = clipComposer.getDuration();
            Triple<Float, Float, Long> clipAnimationInfo = clipComposer.getClipAnimationInfo();
            Long third = null;
            if (clipAnimationInfo != null) {
                first = clipAnimationInfo.getFirst();
            } else {
                first = null;
            }
            Triple<Float, Float, Long> clipAnimationInfo2 = clipComposer.getClipAnimationInfo();
            if (clipAnimationInfo2 != null) {
                second = clipAnimationInfo2.getSecond();
            } else {
                second = null;
            }
            Triple<Float, Float, Long> clipAnimationInfo3 = clipComposer.getClipAnimationInfo();
            if (clipAnimationInfo3 != null) {
                third = clipAnimationInfo3.getThird();
            }
            return new ComposerClipInfo(i, fileUrl, originWidth, originHeight, originRotation, startTime, endTime, duration, first, second, third, clipComposer.getInitVolume());
        }

        public final ClipComposer toClipComposer(ComposerClipInfo composerClipInfo, int i) {
            Intrinsics.checkNotNullParameter(composerClipInfo, "<this>");
            ClipComposer clipComposer = new ClipComposer();
            if (composerClipInfo.getType() == 0) {
                clipComposer.setType(InfiniResourceMode.IMAGE);
            } else {
                clipComposer.setType(InfiniResourceMode.VIDEO);
            }
            clipComposer.setFileUrl(composerClipInfo.getSource());
            clipComposer.setFileUri(composerClipInfo.getSource());
            clipComposer.setOriginWidth(composerClipInfo.getWidth());
            clipComposer.setOriginHeight(composerClipInfo.getHeight());
            clipComposer.setOriginRotation(composerClipInfo.getRotation());
            clipComposer.setStartTime(composerClipInfo.getStartTime());
            clipComposer.setEndTime(composerClipInfo.getEndTime());
            clipComposer.setDuration(composerClipInfo.getDuration());
            if (composerClipInfo.getStartScale() != null && composerClipInfo.getEndScale() != null && composerClipInfo.getAnimDuration() != null) {
                clipComposer.setClipAnimationInfo(new Triple<>(composerClipInfo.getStartScale(), composerClipInfo.getEndScale(), composerClipInfo.getAnimDuration()));
                clipComposer.setClipAnimationStartEndTime(TuplesKt.to(Integer.valueOf(i), Integer.valueOf((int) (i + composerClipInfo.getAnimDuration().longValue()))));
            }
            clipComposer.setInitVolume(composerClipInfo.getInitVolume());
            clipComposer.setEndTimeInTrack(composerClipInfo.getEndTime() - composerClipInfo.getStartTime());
            return clipComposer;
        }
    }

    public ComposerClipInfo(int i, String source, int i2, int i3, int i4, int i5, int i6, int i7, Float f, Float f2, Long l, float f3) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.type = i;
        this.source = source;
        this.width = i2;
        this.height = i3;
        this.rotation = i4;
        this.startTime = i5;
        this.endTime = i6;
        this.duration = i7;
        this.startScale = f;
        this.endScale = f2;
        this.animDuration = l;
        this.initVolume = f3;
    }
}
