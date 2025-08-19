package com.dragon.reader.lib.parserlevel.processor;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.parserlevel.model.line.AbsParagraphBindLine;
import com.dragon.reader.lib.parserlevel.model.line.LineType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;

/* loaded from: classes43.dex */
public interface IParagraphLayoutProcessor {

    /* loaded from: classes32.dex */
    public enum Position {
        TAIL,
        HEAD
    }

    void LIZ();

    void process();

    public static final class Attachment {
        public final AbsParagraphBindLine line;
        public final boolean withSpace;

        public final AbsParagraphBindLine getLine() {
            return this.line;
        }

        public final boolean getWithSpace() {
            return this.withSpace;
        }
    }

    public static final class Source {
        public final ReaderClient LIZ;
        public final ChapterInfo LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;
        public final LineType LJ;
        public final LineType LJFF;
        public final LineType LJI;
        public final boolean LJII;
        public final List<Pair<Position, Attachment>> LJIIIIZZ;
        public final Map<String, Object> LJIIIZ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, Boolean.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Source) {
                return CheckNpe.checkEqual(((Source) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("IParagraphLayoutProcessor$Source:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        public Source(ReaderClient readerClient, ChapterInfo chapterInfo, int i, int i2, LineType lineType, LineType lineType2, LineType lineType3, boolean z, List<Pair<Position, Attachment>> list, Map<String, Object> map) {
            this.LIZ = readerClient;
            this.LIZIZ = chapterInfo;
            this.LIZJ = i;
            this.LIZLLL = i2;
            this.LJ = lineType;
            this.LJFF = lineType2;
            this.LJI = lineType3;
            this.LJII = z;
            this.LJIIIIZZ = list;
            this.LJIIIZ = map;
            chapterInfo.getChapterId();
        }
    }
}
