package com.dragon.reader.parser.normal.line;

import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes43.dex */
public final class LineParserResult {
    public final String LIZ;
    public final List<IDragonLine> LIZIZ;

    public LineParserResult(String str) {
        this(str, CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LineParserResult(String str, List<? extends IDragonLine> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
