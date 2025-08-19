package com.bytedance.ies.bullet.service.base;

import com.bytedance.ies.bullet.service.base.api.IBulletUIService;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "use InitializeConfig.setPopupConfig(config: IPopupConfig)")
/* loaded from: classes26.dex */
public interface IPopUpService extends IBulletUIService {

    public static final class DefaultImpls {
        public static boolean adjustHeight(IPopUpService iPopUpService, int i, boolean z, boolean z2) {
            return false;
        }
    }

    boolean adjustHeight(int i, boolean z, boolean z2);

    boolean dismiss(String str);

    IPopupConfig getPopupConfig();

    List<IRouterAbilityProvider> getPopupStack();
}
