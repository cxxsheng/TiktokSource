package com.dragon.reader.parser.normal.delegate;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.view.View;
import com.dragon.reader.lib.drawlevel.span.ImageSpan;
import com.dragon.reader.lib.monitor.BaseInvokeProxy;
import com.dragon.reader.lib.monitor.TimeAccumulator;
import com.dragon.reader.lib.parserlevel.model.line.AbsKeywordAdLine;
import com.dragon.reader.lib.parserlevel.model.line.LineType;
import io.reactivex.Single;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS171S1200000_47;
import kotlin.jvm.internal.ALambdaS43S1101000_47;
import kotlin.jvm.internal.ALambdaS48S2200000_47;
import kotlin.jvm.internal.ALambdaS4S1202000_47;
import kotlin.jvm.internal.ALambdaS81S2100000_47;

/* loaded from: classes43.dex */
public final class DrawLineInvokeProxy extends BaseInvokeProxy<IDrawLineHandler> implements IDrawLineHandler {
    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final Single<Bitmap> getBitmap(String str, String str2) {
        return (Single) LIZ(new ALambdaS81S2100000_47(this, str, str2, 1));
    }

    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final int[] getOriginalSize(String str, ImageSpan imageSpan) {
        return (int[]) LIZ(new ALambdaS171S1200000_47(this, str, imageSpan, 5));
    }

    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final Typeface getTypeFace(String str, LineType lineType) {
        return (Typeface) LIZ(new ALambdaS171S1200000_47(this, str, lineType, 6));
    }

    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final int getColor(String str, int i) {
        return ((Number) LIZ(new ALambdaS43S1101000_47(this, str, i, 0))).intValue();
    }

    public DrawLineInvokeProxy(IDrawLineHandler iDrawLineHandler, TimeAccumulator.KEY key, TimeAccumulator timeAccumulator) {
        super(iDrawLineHandler, key, timeAccumulator);
    }

    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final AbsKeywordAdLine getKeywordAdLine(String str, String str2, Map<String, String> map) {
        return (AbsKeywordAdLine) LIZ(new ALambdaS48S2200000_47(this, str, str2, map, 3));
    }

    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final int[] getDisplaySize(String str, ImageSpan imageSpan, int i, int i2) {
        return (int[]) LIZ(new ALambdaS4S1202000_47(this, str, imageSpan, i, i2, 0));
    }

    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final View getView(String str, ImageSpan imageSpan, int i, int i2) {
        return (View) LIZ(new ALambdaS4S1202000_47(this, str, imageSpan, i, i2, 1));
    }
}
