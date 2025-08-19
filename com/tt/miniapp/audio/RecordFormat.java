package com.tt.miniapp.audio;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 com.tt.miniapp.audio.RecordFormat, still in use, count: 1, list:
  (r8v0 com.tt.miniapp.audio.RecordFormat) from 0x0042: IGET (r8v0 com.tt.miniapp.audio.RecordFormat) A[WRAPPED] (LINE:327746) com.tt.miniapp.audio.RecordFormat.format java.lang.String
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes30.dex */
public final class RecordFormat {
    AAC("aac", "m4a"),
    MP3("mp3", "mp3"),
    PCM("pcm", "pcm"),
    WAV("wav", "wav");

    public static final List<String> validFormat = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{new RecordFormat("aac", "m4a").format, new RecordFormat("pcm", "pcm").format, new RecordFormat("wav", "wav").format});
    public final String format;
    public final String suffix;
    public static final Companion Companion = new Companion();

    public static RecordFormat valueOf(String str) {
        return (RecordFormat) Enum.valueOf(RecordFormat.class, str);
    }

    public static RecordFormat[] values() {
        return (RecordFormat[]) $VALUES.clone();
    }

    public static final class Companion {
        public final List<String> getValidFormat() {
            return RecordFormat.validFormat;
        }

        public final RecordFormat create(String format) {
            Intrinsics.checkNotNullParameter(format, "format");
            RecordFormat recordFormat = RecordFormat.AAC;
            if (!Intrinsics.areEqual(format, recordFormat.getFormat())) {
                RecordFormat recordFormat2 = RecordFormat.MP3;
                if (!Intrinsics.areEqual(format, recordFormat2.getFormat())) {
                    RecordFormat recordFormat3 = RecordFormat.PCM;
                    if (!Intrinsics.areEqual(format, recordFormat3.getFormat())) {
                        RecordFormat recordFormat4 = RecordFormat.WAV;
                        if (!Intrinsics.areEqual(format, recordFormat4.getFormat())) {
                            return null;
                        }
                        return recordFormat4;
                    }
                    return recordFormat3;
                }
                return recordFormat2;
            }
            return recordFormat;
        }
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    static {
    }

    public RecordFormat(String str, String str2) {
        this.format = str;
        this.suffix = str2;
    }
}
