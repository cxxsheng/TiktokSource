package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.systemshare;

import X.AbstractC1845090y0O;
import X.C1724620us5;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.model.LocalVideoSharePackage;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SystemShareMobSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile SystemShareMobSlice LIZIZ;

    public static SystemShareMobSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (SystemShareMobSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SystemShareMobSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        SharePackage sharePackage = shareContext.LIZJ;
        if (!(sharePackage instanceof ImageSharePackage) && !(sharePackage instanceof LocalVideoSharePackage)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        C1724620us5 c1724620us5 = shareContext.LIZ;
        SharePackage sharePackage = shareContext.LIZJ;
        Map map = c1724620us5.LJIJI;
        if (map == null) {
            map = new HashMap();
            c1724620us5.LJIJI = map;
            Intrinsics.checkNotNull(map);
        }
        String string = sharePackage.getExtras().getString("upload_method");
        if (string == null) {
            string = "";
        }
        map.put("upload_method", string);
    }
}
