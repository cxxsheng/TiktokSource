package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class InternalJsonReaderCodePointImpl implements InternalJsonReader {
    public Character bufferedChar;

    public abstract boolean exhausted();

    public abstract int nextCodePoint();

    @Override // kotlinx.serialization.json.internal.InternalJsonReader
    public final int read(char[] buffer, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Character ch = this.bufferedChar;
        if (ch != null) {
            Intrinsics.checkNotNull(ch);
            buffer[i] = ch.charValue();
            this.bufferedChar = null;
            i3 = 1;
        } else {
            i3 = 0;
        }
        while (i3 < i2 && !exhausted()) {
            int iNextCodePoint = nextCodePoint();
            if (iNextCodePoint <= 65535) {
                buffer[i + i3] = (char) iNextCodePoint;
            } else {
                char c = (char) ((iNextCodePoint & 1023) + 56320);
                buffer[i + i3] = (char) ((iNextCodePoint >>> 10) + 55232);
                i3++;
                if (i3 < i2) {
                    buffer[i + i3] = c;
                } else {
                    this.bufferedChar = Character.valueOf(c);
                }
            }
            i3++;
        }
        if (i3 <= 0) {
            return -1;
        }
        return i3;
    }
}
