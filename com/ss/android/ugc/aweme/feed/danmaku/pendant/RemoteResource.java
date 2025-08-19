package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RemoteResource {
    public final String LIZ;
    public final String LIZIZ;
    public final Type LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteResource)) {
            return false;
        }
        RemoteResource remoteResource = (RemoteResource) obj;
        return Intrinsics.areEqual(this.LIZ, remoteResource.LIZ) && Intrinsics.areEqual(this.LIZIZ, remoteResource.LIZIZ) && this.LIZJ == remoteResource.LIZJ && Intrinsics.areEqual(this.LIZLLL, remoteResource.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteResource(url=");
        sb.append(this.LIZ);
        sb.append(", md5=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", trackId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ALPHA_VIDEO;
        public static final Type IMAGE;
        public static final Type LOTTIE;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("IMAGE", 0);
            IMAGE = type;
            Type type2 = new Type("LOTTIE", 1);
            LOTTIE = type2;
            Type type3 = new Type("ALPHA_VIDEO", 2);
            ALPHA_VIDEO = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public RemoteResource(String url, String str, Type type, String trackId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        this.LIZ = url;
        this.LIZIZ = str;
        this.LIZJ = type;
        this.LIZLLL = trackId;
    }
}
