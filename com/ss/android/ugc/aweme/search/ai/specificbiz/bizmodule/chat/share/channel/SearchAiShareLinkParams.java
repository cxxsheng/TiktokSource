package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import X.C1211450hWO;
import X.C601602Gd;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiShareLinkParams extends ShareLinkParams {
    public C1211450hWO LIZ;

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final DuxToastLocation LJIIZILJ() {
        return new DuxToastCenterLocation(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final String LJIIJJI(SharePackage sharePackage) {
        String strLJIIJ;
        String strLJIIJ2;
        String strLIZIZ;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1211450hWO c1211450hWO = this.LIZ;
        if (c1211450hWO == null || (strLJIIIZ = c1211450hWO.LJIIIZ()) == null) {
            C1211450hWO c1211450hWO2 = this.LIZ;
            if (c1211450hWO2 != null && (strLJIIJ = c1211450hWO2.LJIIJ()) != null && C601602Gd.LIZJ(strLJIIJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 12304);
                C1211450hWO c1211450hWO3 = this.LIZ;
                if (c1211450hWO3 != null) {
                    strLJIIJ2 = c1211450hWO3.LJIIJ();
                } else {
                    strLJIIJ2 = null;
                }
                sb.append(strLJIIJ2);
                sb.append((char) 12305);
                C1211450hWO c1211450hWO4 = this.LIZ;
                if (c1211450hWO4 == null || (strLIZIZ = c1211450hWO4.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                sb.append(strLIZIZ);
                return StringBuilderCache.release(sb);
            }
            return sharePackage.getDescription();
        }
        return strLJIIIZ;
    }
}
