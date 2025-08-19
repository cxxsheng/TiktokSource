package com.bytedance.bdp.app.miniapp.se.security.image;

import X.C475630IeE;
import com.bytedance.bdp.app.miniapp.business.security.ImageDetectionService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsImageVerifyRequester;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ImageDetectionServiceImpl extends ImageDetectionService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDetectionServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.ImageDetectionService
    public void uploadImageInfo(String name, String md5) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(md5, "md5");
        HashMap map = new HashMap();
        map.put("md5", md5);
        map.put("name", name);
        new AbsImageVerifyRequester(getAppContext()).LIZ(new C475630IeE(map)).start();
    }
}
