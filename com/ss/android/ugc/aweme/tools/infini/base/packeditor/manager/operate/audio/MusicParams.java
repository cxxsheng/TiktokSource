package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public final class MusicParams extends AudioParams {
    public static final /* synthetic */ int LJJI = 0;
    public String LJIJJLI;
    public boolean LJIL;
    public MVType LJJ;

    public MusicParams() {
        super(AudioParams.Type.BGM);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MVType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MVType[] $VALUES;
        public static final MVType MV_ALGORITHM;
        public static final MVType MV_MUSIC;
        public static final MVType MV_NORMAL;

        public static EnumEntries<MVType> getEntries() {
            return $ENTRIES;
        }

        public static MVType[] values() {
            return (MVType[]) $VALUES.clone();
        }

        static {
            MVType mVType = new MVType("MV_NORMAL", 0);
            MV_NORMAL = mVType;
            MVType mVType2 = new MVType("MV_ALGORITHM", 1);
            MV_ALGORITHM = mVType2;
            MVType mVType3 = new MVType("MV_MUSIC", 2);
            MV_MUSIC = mVType3;
            MVType[] mVTypeArr = {mVType, mVType2, mVType3};
            $VALUES = mVTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mVTypeArr);
        }

        public static MVType valueOf(String str) {
            return (MVType) Enum.valueOf(MVType.class, str);
        }

        public MVType(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicBgmParams(musicId=");
        sb.append(this.LJIJJLI);
        sb.append(", isLoop=");
        sb.append(this.LJIL);
        sb.append(", mvType=");
        sb.append(this.LJJ);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
