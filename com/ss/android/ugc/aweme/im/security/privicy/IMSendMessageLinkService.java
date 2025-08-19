package com.ss.android.ugc.aweme.im.security.privicy;

import X.C1744080vNT;
import X.C1754620veT;
import android.view.View;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.IIMSendMessageLinkService;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMSendMessageLinkService implements IIMSendMessageLinkService {
    public static volatile IMSendMessageLinkService LIZ;

    public static IMSendMessageLinkService LJ() {
        if (LIZ == null) {
            synchronized (IMSendMessageLinkService.class) {
                if (LIZ == null) {
                    LIZ = new IMSendMessageLinkService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSendMessageLinkService
    public final void LIZJ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1744080vNT.LIZJ(view, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSendMessageLinkService
    public final void LIZLLL(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1744080vNT.LIZLLL(view, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSendMessageLinkService
    public final void LIZ(IMUser iMUser, String str, LinkScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String strLIZJ = C1754620veT.LIZJ(str);
        if (iMUser != null) {
            C1744080vNT.LIZ(iMUser, strLIZJ, scene);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.security.IIMSendMessageLinkService
    public final void LIZIZ(Object obj, Object obj2, LinkScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (obj != null) {
            C1744080vNT.LJI(obj, obj2, scene);
        }
    }
}
