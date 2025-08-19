package com.dragon.reader.parser.normal.delegate;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.view.View;
import com.dragon.reader.lib.drawlevel.span.ImageSpan;
import com.dragon.reader.lib.parserlevel.model.line.AbsKeywordAdLine;
import com.dragon.reader.lib.parserlevel.model.line.LineType;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes43.dex */
public interface IDrawLineHandler {
    Single<Bitmap> getBitmap(String str, String str2);

    int getColor(String str, int i);

    int[] getDisplaySize(String str, ImageSpan imageSpan, int i, int i2);

    AbsKeywordAdLine getKeywordAdLine(String str, String str2, Map<String, String> map);

    int[] getOriginalSize(String str, ImageSpan imageSpan);

    Typeface getTypeFace(String str, LineType lineType);

    View getView(String str, ImageSpan imageSpan, int i, int i2);
}
