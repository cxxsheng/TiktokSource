package com.bytedance.ies.ugc.aweme.hunter;

import X.C1561810qdU;
import com.bytedance.ies.hunter.base.IHunterViewController;
import com.bytedance.ies.hunter.preload.PreActiveItem;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HunterViewControllerImpl implements IHunterViewController {
    public static volatile HunterViewControllerImpl LIZ;

    public static HunterViewControllerImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (HunterViewControllerImpl.class) {
                if (LIZ == null) {
                    LIZ = new HunterViewControllerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterViewController
    public final void LIZ(String positionIdStr, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(positionIdStr, "positionIdStr");
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() > 0) {
            if (str2 == null) {
                str2 = "download";
            }
            if (str3 == null) {
                str3 = "douyin";
            }
            arrayList.add(new PreActiveItem(positionIdStr, str, str2, str3));
        }
        IHunterPreActiveService.LIZ.getClass();
        C1561810qdU.LIZIZ.LIZ("hunter_page_load", positionIdStr, arrayList);
    }
}
