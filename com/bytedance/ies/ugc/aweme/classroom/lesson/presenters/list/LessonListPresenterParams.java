package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LessonListPresenterParams implements Serializable {
    public final Long anchorCategoryId;
    public final Long anchorLessonId;
    public final int anchorType;
    public final boolean fromFilterCategory;
    public final Boolean horizontalStyle;
    public final OrientationType orientationType;
    public final LessonListSourceType sourceType;
    public final String uniqueId;

    public final LessonListPresenterParams copy(String uniqueId, LessonListSourceType sourceType, boolean z, OrientationType orientationType, int i, Long l, Long l2, Boolean bool) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        return new LessonListPresenterParams(uniqueId, sourceType, z, orientationType, i, l, l2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LessonListPresenterParams)) {
            return false;
        }
        LessonListPresenterParams lessonListPresenterParams = (LessonListPresenterParams) obj;
        return Intrinsics.areEqual(this.uniqueId, lessonListPresenterParams.uniqueId) && this.sourceType == lessonListPresenterParams.sourceType && this.fromFilterCategory == lessonListPresenterParams.fromFilterCategory && this.orientationType == lessonListPresenterParams.orientationType && this.anchorType == lessonListPresenterParams.anchorType && Intrinsics.areEqual(this.anchorCategoryId, lessonListPresenterParams.anchorCategoryId) && Intrinsics.areEqual(this.anchorLessonId, lessonListPresenterParams.anchorLessonId) && Intrinsics.areEqual(this.horizontalStyle, lessonListPresenterParams.horizontalStyle);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.uniqueId.hashCode() * 31) + this.sourceType.hashCode()) * 31) + (this.fromFilterCategory ? 1231 : 1237)) * 31) + this.orientationType.hashCode()) * 31) + this.anchorType) * 31;
        Long l = this.anchorCategoryId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.anchorLessonId;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.horizontalStyle;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LessonListPresenterParams(uniqueId=");
        sb.append(this.uniqueId);
        sb.append(", sourceType=");
        sb.append(this.sourceType);
        sb.append(", fromFilterCategory=");
        sb.append(this.fromFilterCategory);
        sb.append(", orientationType=");
        sb.append(this.orientationType);
        sb.append(", anchorType=");
        sb.append(this.anchorType);
        sb.append(", anchorCategoryId=");
        sb.append(this.anchorCategoryId);
        sb.append(", anchorLessonId=");
        sb.append(this.anchorLessonId);
        sb.append(", horizontalStyle=");
        sb.append(this.horizontalStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getAnchorCategoryId() {
        return this.anchorCategoryId;
    }

    public final Long getAnchorLessonId() {
        return this.anchorLessonId;
    }

    public final int getAnchorType() {
        return this.anchorType;
    }

    public final boolean getFromFilterCategory() {
        return this.fromFilterCategory;
    }

    public final Boolean getHorizontalStyle() {
        return this.horizontalStyle;
    }

    public final OrientationType getOrientationType() {
        return this.orientationType;
    }

    public final LessonListSourceType getSourceType() {
        return this.sourceType;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public LessonListPresenterParams(String uniqueId, LessonListSourceType sourceType, boolean z, OrientationType orientationType, int i, Long l, Long l2, Boolean bool) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        this.uniqueId = uniqueId;
        this.sourceType = sourceType;
        this.fromFilterCategory = z;
        this.orientationType = orientationType;
        this.anchorType = i;
        this.anchorCategoryId = l;
        this.anchorLessonId = l2;
        this.horizontalStyle = bool;
    }
}
