package com.dragon.reader.lib.parserlevel.model.line;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.NotImplementedError;

/* loaded from: classes16.dex */
public final class TTDragonString extends DragonString {
    public String text;

    @Override // com.dragon.reader.lib.parserlevel.model.line.DragonString
    public String getText() {
        return this.text;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.DragonString
    public final List<Float> getCharWidthList() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.MutableString
    public final float delete(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.MutableString
    public final void append(DragonString dragonString) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.MutableString
    public void setText(String str, float f) {
        this.text = str;
        LIZLLL(f);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.MutableString
    public final void append(char c, float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    public TTDragonString(int i, String str, float f) {
        super(i);
        this.text = str;
        LIZLLL(f);
    }
}
