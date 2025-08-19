package com.dragon.reader.lib.interfaces;

import com.dragon.reader.lib.datalevel.model.Book;
import com.dragon.reader.lib.datalevel.model.Result;
import com.dragon.reader.lib.model.ProgressData;
import com.dragon.reader.lib.support.framechange.IFrameChange;

/* loaded from: classes43.dex */
public interface IBookProvider {
    void callbackPrepareBookEnd(Book book, Result result);

    void callbackPrepareBookStart(String str);

    void callbackPrepareCatalogEnd(Book book, Result result);

    void callbackPrepareCatalogStart(String str);

    void callbackPrepareOriginalContentEnd(Book book, String str, Result result, boolean z);

    void callbackPrepareOriginalContentStart(String str);

    void callbackPrepareProgressEnd(String str, ProgressData progressData);

    void callbackPrepareProgressStart(String str);

    Result getOriginalContent(String str);

    void onBookDestroy();

    Result prepareBook(String str);

    Result prepareCatalog(String str);

    ProgressData prepareProgress(String str);

    void setProgress(ProgressData progressData, IFrameChange iFrameChange);
}
