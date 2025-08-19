package com.ss.android.ugc.aweme.port.internal;

import X.InterfaceC755910TeE;
import android.os.Bundle;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShareMsgParam implements InterfaceC755910TeE {
    public final VideoPublishEditModel LIZ;
    public final String LIZIZ;
    public final Bundle LIZJ;
    public final long LIZLLL;
    public final CompileType LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareMsgParam) {
            return CheckNpe.checkEqual(((ShareMsgParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareMsgParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // X.InterfaceC755910TeE
    public final long getStartTime() {
        return this.LIZLLL;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CompileType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CompileType[] $VALUES;
        public static final CompileType TYPE_IMAGE_COLLECTION_TO_VIDEO;
        public static final CompileType TYPE_SINGLE_IMAGE;
        public static final CompileType TYPE_SINGLE_VIDEO;

        public static EnumEntries<CompileType> getEntries() {
            return $ENTRIES;
        }

        public static CompileType[] values() {
            return (CompileType[]) $VALUES.clone();
        }

        static {
            CompileType compileType = new CompileType("TYPE_SINGLE_VIDEO", 0);
            TYPE_SINGLE_VIDEO = compileType;
            CompileType compileType2 = new CompileType("TYPE_SINGLE_IMAGE", 1);
            TYPE_SINGLE_IMAGE = compileType2;
            CompileType compileType3 = new CompileType("TYPE_IMAGE_COLLECTION_TO_VIDEO", 2);
            TYPE_IMAGE_COLLECTION_TO_VIDEO = compileType3;
            CompileType[] compileTypeArr = {compileType, compileType2, compileType3};
            $VALUES = compileTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(compileTypeArr);
        }

        public static CompileType valueOf(String str) {
            return (CompileType) Enum.valueOf(CompileType.class, str);
        }

        public CompileType(String str, int i) {
        }
    }

    public ShareMsgParam(VideoPublishEditModel data, String compileKey, Bundle extraData, long j, CompileType compileType, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(compileKey, "compileKey");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(compileType, "compileType");
        this.LIZ = data;
        this.LIZIZ = compileKey;
        this.LIZJ = extraData;
        this.LIZLLL = j;
        this.LJ = compileType;
        this.LJFF = z;
    }
}
