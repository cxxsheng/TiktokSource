package com.dragon.reader.lib.support;

import com.dragon.reader.lib.datalevel.model.OriginalContentResult;
import com.dragon.reader.lib.exception.ReaderException;

/* loaded from: classes43.dex */
public final class ChapterContentException extends ReaderException {
    public final OriginalContentResult originalContentResult;

    public final OriginalContentResult getOriginalContentResult() {
        return this.originalContentResult;
    }

    public ChapterContentException(int i, String str, OriginalContentResult originalContentResult) {
        super(i, str);
        this.originalContentResult = originalContentResult;
    }
}
