package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C16Z7;
import X.C20837016Yz;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;

/* loaded from: classes38.dex */
public class PublishExtensionServiceImpl implements IPublishExtensionService {
    public static volatile PublishExtensionServiceImpl LIZ;

    public static PublishExtensionServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (PublishExtensionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PublishExtensionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPublishExtensionService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishExtensionService.class, false);
        if (serviceFromMap != null) {
            return (IPublishExtensionService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService
    public final void LJ(ExtensionMisc extensionMisc) {
        C20837016Yz.LIZ(extensionMisc);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService
    public final C16Z7 LIZ(Context context) {
        return new C16Z7(context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService
    public final boolean LIZIZ(ExtensionMisc extensionMisc) {
        return C20837016Yz.LIZLLL(extensionMisc);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService
    public final boolean LIZJ(ExtensionMisc extensionMisc) {
        return C20837016Yz.LJ(extensionMisc);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.ui.IPublishExtensionService
    public final boolean LIZLLL(ExtensionMisc extensionMisc) {
        return C20837016Yz.LIZJ(extensionMisc);
    }
}
