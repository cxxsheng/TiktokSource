package com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states;

import X.C04T2;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FeedPhotosPageResumeState implements C04T2 {
    public final Type LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type PhotosPageResume;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type();
            PhotosPageResume = type;
            Type[] typeArr = {type};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedPhotosPageResumeState:%s", this.LIZ);
    }

    public FeedPhotosPageResumeState(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedPhotosPageResumeState)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((FeedPhotosPageResumeState) obj).LIZ}, new Object[]{this.LIZ});
    }
}
