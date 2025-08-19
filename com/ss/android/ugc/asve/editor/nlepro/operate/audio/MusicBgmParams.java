package com.ss.android.ugc.asve.editor.nlepro.operate.audio;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public final class MusicBgmParams extends AudioParams {
    public String LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public MVType LJIIZILJ;

    public MusicBgmParams() {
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

    @Override // com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicBgmParams(musicId=");
        sb.append(this.LJIILJJIL);
        sb.append(", musicName=");
        sb.append(this.LJIILL);
        sb.append(", isLoop=");
        sb.append(this.LJIILLIIL);
        sb.append(", mvType=");
        sb.append(this.LJIIZILJ);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
