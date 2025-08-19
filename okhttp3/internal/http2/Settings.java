package okhttp3.internal.http2;

import java.util.Arrays;

/* loaded from: classes46.dex */
public final class Settings {
    public int set;
    public final int[] values = new int[10];

    public int size() {
        return Integer.bitCount(this.set);
    }

    public void clear() {
        this.set = 0;
        Arrays.fill(this.values, 0);
    }

    public int getHeaderTableSize() {
        if ((this.set & 2) != 0) {
            return this.values[1];
        }
        return -1;
    }

    public int getInitialWindowSize() {
        if ((this.set & 128) != 0) {
            return this.values[7];
        }
        return 65535;
    }

    public int get(int i) {
        return this.values[i];
    }

    public int getMaxConcurrentStreams(int i) {
        if ((this.set & 16) != 0) {
            return this.values[4];
        }
        return i;
    }

    public int getMaxFrameSize(int i) {
        if ((this.set & 32) != 0) {
            return this.values[5];
        }
        return i;
    }

    public int getMaxHeaderListSize(int i) {
        if ((this.set & 64) != 0) {
            return this.values[6];
        }
        return i;
    }

    public boolean isSet(int i) {
        if (((1 << i) & this.set) != 0) {
            return true;
        }
        return false;
    }

    public boolean getEnablePush(boolean z) {
        if ((this.set & 4) != 0) {
            if (this.values[2] != 1) {
                return false;
            }
        } else if (!z) {
            return false;
        }
        return true;
    }

    public void merge(Settings settings) {
        int i = 0;
        do {
            if (settings.isSet(i)) {
                set(i, settings.get(i));
            }
            i++;
        } while (i < 10);
    }

    public Settings set(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.values;
            if (i < iArr.length) {
                this.set = (1 << i) | this.set;
                iArr[i] = i2;
            }
        }
        return this;
    }
}
