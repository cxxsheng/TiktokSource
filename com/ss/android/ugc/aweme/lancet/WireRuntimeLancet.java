package com.ss.android.ugc.aweme.lancet;

import com.squareup.wire.ProtoWriter;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class WireRuntimeLancet {
    public int encodedSizeWithTag(int i, Object obj) {
        if (obj == null) {
            return 0;
        }
        return ((Integer) Origin.call()).intValue();
    }

    public void encodeWithTag(ProtoWriter protoWriter, int i, Object obj) {
        if (obj == null) {
            return;
        }
        Origin.callVoid();
    }
}
