package com.ss.android.ugc.aweme.commercialize.search;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;

/* loaded from: classes15.dex */
public interface ISearchAdGraphicsCommodityDelegate {
    void LIZIZ();

    void LIZJ();

    void LIZLLL(List<String> list);

    void LJ(AwemeRawAd awemeRawAd, String str);

    void LJFF(AwemeRawAd awemeRawAd, int i, boolean z);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logAdShow$default(ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate, List list, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    list = null;
                }
                iSearchAdGraphicsCommodityDelegate.LIZLLL(list);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAdShow");
        }
    }
}
