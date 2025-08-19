package com.ss.android.ugc.aweme.services.external;

import android.graphics.Bitmap;
import java.util.List;

/* loaded from: classes5.dex */
public interface IQrCodeService {
    String scanPicture(String str);

    List<String> scanPicture(Bitmap bitmap, boolean z, boolean z2, boolean z3);

    List<String> scanPicture(String str, boolean z, boolean z2);

    public static final class DefaultImpls {
        public static /* synthetic */ List scanPicture$default(IQrCodeService iQrCodeService, String str, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z2 = true;
                }
                return iQrCodeService.scanPicture(str, z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scanPicture");
        }
    }
}
