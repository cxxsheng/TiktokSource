package com.google.archivepatcher.shared;

import X.C21714619rp;
import X.C21740719w2;
import X.C21745619wp;
import X.C21748319xG;
import X.C21749119xO;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes41.dex */
public final class PartiallyUncompressingPipe implements Closeable {
    public final C21748319xG a;
    public final C21740719w2 b;

    public enum Mode {
        COPY,
        UNCOMPRESS_WRAPPED,
        UNCOMPRESS_NOWRAP
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C21748319xG c21748319xG = this.a;
        C21749119xO c21749119xO = c21748319xG.LIZIZ;
        if (c21749119xO != null) {
            c21749119xO.LIZ();
            c21748319xG.LIZIZ = null;
        }
        this.b.close();
    }

    public PartiallyUncompressingPipe(C21714619rp c21714619rp) {
        this.b = new C21740719w2(c21714619rp);
        C21748319xG c21748319xG = new C21748319xG();
        this.a = c21748319xG;
        c21748319xG.LIZJ = true;
    }

    public final void LIZ(InputStream inputStream, Mode mode) throws IOException {
        boolean z;
        C21740719w2 c21740719w2 = this.b;
        if (mode == Mode.COPY) {
            C21745619wp.LIZ(inputStream, c21740719w2);
        } else {
            C21748319xG c21748319xG = this.a;
            if (mode == Mode.UNCOMPRESS_NOWRAP) {
                z = true;
            } else {
                z = false;
            }
            if (z != c21748319xG.LIZ) {
                C21749119xO c21749119xO = c21748319xG.LIZIZ;
                if (c21749119xO != null) {
                    c21749119xO.LIZ();
                    c21748319xG.LIZIZ = null;
                }
                c21748319xG.LIZ = z;
            }
            this.a.LIZ(inputStream, this.b);
        }
        this.b.flush();
    }
}
