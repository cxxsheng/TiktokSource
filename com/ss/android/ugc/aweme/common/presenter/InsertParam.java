package com.ss.android.ugc.aweme.common.presenter;

import java.util.List;

/* loaded from: classes45.dex */
public class InsertParam<T> {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int position;
    public final List<T> toInsertList;

    public InsertParam(List<T> list, int i, boolean z, int i2) {
        this.toInsertList = list;
        this.position = i;
        this.LIZIZ = z;
        this.LIZ = i2;
    }
}
