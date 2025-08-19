package com.dragon.reader.lib.parserlevel;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;

/* loaded from: classes43.dex */
public interface StreamParseCallback {
    boolean LIZ(IDragonPage iDragonPage);

    boolean LIZIZ();

    void onPageParsed(List<? extends IDragonPage> list);

    void onParseFinished(StreamParseResult streamParseResult);
}
