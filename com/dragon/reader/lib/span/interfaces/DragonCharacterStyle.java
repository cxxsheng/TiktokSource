package com.dragon.reader.lib.span.interfaces;

import android.text.TextPaint;
import com.dragon.reader.lib.span.interfaces.DragonCharacterStyle;

/* loaded from: classes50.dex */
public abstract class DragonCharacterStyle {
    public DragonCharacterStyle getUnderlying() {
        return this;
    }

    public abstract void updateDrawState(TextPaint textPaint);

    public static DragonCharacterStyle wrap(final DragonCharacterStyle dragonCharacterStyle) {
        return new DragonCharacterStyle(dragonCharacterStyle) { // from class: X.1Imr
            public final DragonCharacterStyle LIZ;

            @Override // com.dragon.reader.lib.span.interfaces.DragonCharacterStyle
            public final DragonCharacterStyle getUnderlying() {
                return this.LIZ.getUnderlying();
            }

            {
                this.LIZ = dragonCharacterStyle;
            }

            @Override // com.dragon.reader.lib.span.interfaces.DragonCharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                this.LIZ.updateDrawState(textPaint);
            }
        };
    }
}
