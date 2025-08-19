package com.google.zxing.oned.rss.expanded.decoders;

/* loaded from: classes30.dex */
public final class CurrentParsingState {
    public int LIZ;
    public State LIZIZ = State.NUMERIC;

    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }
}
