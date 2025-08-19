package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class FakeHorizontalStruct implements Serializable {
    public Double Bottom;
    public Double Left;
    public Double Right;
    public Double Top;

    public FakeHorizontalStruct() {
        this(null, null, null, null);
    }

    public FakeHorizontalStruct(Double d, Double d2, Double d3, Double d4) {
        this.Top = d;
        this.Bottom = d2;
        this.Left = d3;
        this.Right = d4;
    }
}
