package com.bytedance.bdp.app.miniapp.bdpservice;

/* loaded from: classes30.dex */
public class BdpResult<DataType> {
    public final int LIZ;
    public final DataType LIZIZ;

    public BdpResult() {
    }

    public final boolean LIZ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BdpResult(int i, Object obj) {
        this.LIZ = i;
        this.LIZIZ = obj;
    }

    public static <T> BdpResult<T> fail(int i, String str) {
        return new BdpResult<>(i, null);
    }
}
