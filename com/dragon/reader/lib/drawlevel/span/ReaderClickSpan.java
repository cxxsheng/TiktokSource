package com.dragon.reader.lib.drawlevel.span;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import com.dragon.reader.lib.marking.SelectPointInfo;

/* loaded from: classes43.dex */
public class ReaderClickSpan extends ReaderCharacterStyle {
    public boolean a;
    public SpanConfig config;

    public static class SpanConfig {
        public boolean LIZ;
        public int eventLevel;
        public boolean isHighlighting;
        public boolean isTextColorEnabled;
        public int spanType;

        public int getUnderlineStrokeWidth() {
            return 0;
        }

        public int getEventLevel() {
            return this.eventLevel;
        }

        public int getSpanType() {
            return this.spanType;
        }

        public boolean isUnderlineEnabled() {
            throw null;
        }

        public void setHighlight(boolean z) {
            this.isHighlighting = z;
        }
    }

    public SpanConfig getSpanConfig() {
        return this.config;
    }

    public int getTextColor() {
        SpanConfig spanConfig = this.config;
        boolean z = spanConfig.isHighlighting;
        spanConfig.getClass();
        if (z) {
            return -65536;
        }
        return -16776961;
    }

    public int getUnderlineColor() {
        SpanConfig spanConfig = this.config;
        boolean z = spanConfig.isHighlighting;
        spanConfig.getClass();
        if (z) {
            return -65536;
        }
        return -16776961;
    }

    @Override // com.dragon.reader.lib.interfaces.IViewVisibility
    public final void onInvisible() {
        if (this.a) {
            this.a = false;
            this.config.getClass();
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IViewVisibility
    public final void onVisible() {
        if (!this.a) {
            this.a = true;
            this.config.getClass();
        }
    }

    public boolean isContains(PointF pointF) {
        throw null;
    }

    @Override // com.dragon.reader.lib.drawlevel.span.ReaderCharacterStyle
    public final void LIZ(boolean z) {
        SpanConfig spanConfig = this.config;
        if (spanConfig.LIZ ^ z) {
            spanConfig.LIZ = z;
        }
    }

    public void onClick(View view, SelectPointInfo selectPointInfo) {
        this.config.getClass();
    }

    public void addRectF(float f, float f2, float f3, float f4) {
        new RectF(f, f2, f3, f4);
        throw null;
    }
}
