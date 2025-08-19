package com.dragon.reader.parser.normal.line;

import android.graphics.Bitmap;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;
import com.dragon.reader.lib.parserlevel.IChapterParser;
import com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine;
import com.dragon.reader.parser.normal.AbsChapterParser;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BackgroundLine extends AbsBackgroundLine {
    public final String w;

    public BackgroundLine(String str) {
        this.w = str;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine
    public final void prepareRender(IDragonRenderArgs iDragonRenderArgs) {
        String str = this.w;
        if (str == null) {
            str = "";
        }
        asyncLoadBitmap(iDragonRenderArgs, str);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine
    public final Single<Bitmap> loadBitmap(IDragonRenderArgs iDragonRenderArgs, String str) {
        IChapterParser chapterParser = iDragonRenderArgs.getReaderClient().getChapterParser();
        Intrinsics.checkExpressionValueIsNotNull(chapterParser, "args.readerClient.chapterParser");
        if (chapterParser instanceof AbsChapterParser) {
            return ((AbsChapterParser) chapterParser).getDrawLineHandler(iDragonRenderArgs.getReaderClient()).getBitmap(getParentPage().getChapterId(), str);
        }
        Single<Bitmap> singleError = Single.error(new IllegalArgumentException("parser"));
        Intrinsics.checkExpressionValueIsNotNull(singleError, "Single.error(IllegalArgumentException(\"parser\"))");
        return singleError;
    }
}
