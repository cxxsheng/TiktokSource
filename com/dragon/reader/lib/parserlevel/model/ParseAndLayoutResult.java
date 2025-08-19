package com.dragon.reader.lib.parserlevel.model;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes43.dex */
public final class ParseAndLayoutResult {
    public static final Companion Companion = new Companion();
    public final List<IDragonPage> LIZ;
    public final boolean LIZIZ;

    public ParseAndLayoutResult() {
        throw null;
    }

    public static final class Companion {
        public final ParseAndLayoutResult fail(int i) {
            return new ParseAndLayoutResult(CollectionsKt__CollectionsKt.emptyList(), false);
        }

        public final ParseAndLayoutResult success(List<? extends IDragonPage> list, boolean z) {
            return new ParseAndLayoutResult(list, z);
        }
    }

    public ParseAndLayoutResult(List list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
