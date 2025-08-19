package com.ss.android.ugc.aweme.discover.commodity.util;

/* loaded from: classes20.dex */
public interface ICommodityTabScrollListener {
    void LIZ(int i, int[] iArr);

    int LIZIZ();

    void LIZJ(int i, int[] iArr);

    int LIZLLL();

    boolean LJ();

    boolean LJFF();

    void resetTabLayout(Boolean bool);

    Integer tabShowStatus();

    /* loaded from: classes15.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void resetTabLayout$default(ICommodityTabScrollListener iCommodityTabScrollListener, Boolean bool, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    bool = Boolean.FALSE;
                }
                iCommodityTabScrollListener.resetTabLayout(bool);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resetTabLayout");
        }
    }
}
