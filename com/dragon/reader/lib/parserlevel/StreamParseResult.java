package com.dragon.reader.lib.parserlevel;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;

/* loaded from: classes43.dex */
public final class StreamParseResult {
    public final List<IDragonPage> LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public StreamParseResult(List<? extends IDragonPage> list, long j, long j2) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
