package com.ss.android.ugc.aweme.spi;

import X.AbstractC2255141D8j;
import X.C01MV;
import X.C0UV4;
import X.C1389520m9b;
import X.C1389560m9f;
import X.C2255351D9e;
import X.C2255361D9f;
import X.C777270UUg;
import X.InterfaceC2255321D9b;
import X.InterfaceC2255371D9g;
import X.InterfaceC2255471D9q;
import com.ss.android.ugc.aweme.permission.description.PermissionDescriptionItemConfigKt;
import com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextCodeRefactor;
import com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextMutualFollowUpdate;
import com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextShareSubTitleSelf;
import com.ss.android.ugc.aweme.privacy.config.PrivacyVisibilityConfig;
import com.ss.android.ugc.aweme.privacy.service.PermissionUsageScene;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PermissionDescriptionServiceImpl implements InterfaceC2255471D9q {
    public Integer getIconForPermission(C777270UUg c777270UUg) {
        return null;
    }

    @Override // X.InterfaceC2255471D9q
    public String getBarrageMutualFriendsText() {
        return C01MV.LIZIZ();
    }

    @Override // X.InterfaceC2255471D9q
    public String getPermissionDialogItemText() {
        return C01MV.LIZ();
    }

    @Override // X.InterfaceC2255471D9q
    public boolean needChangeMutualFollowText() {
        return PermissionTextMutualFollowUpdate.LIZ();
    }

    @Override // X.InterfaceC2255471D9q
    public String getSetSuccessMutualFriendsText(Integer num) {
        return C01MV.LIZJ(num);
    }

    @Override // X.InterfaceC2255471D9q
    public String getSharePanelFriendsText(boolean z) {
        return C01MV.LIZLLL(2, z);
    }

    @Override // X.InterfaceC2255471D9q
    public String getSharePanelMateText(boolean z) {
        return C01MV.LIZLLL(163, z);
    }

    @Override // X.InterfaceC2255471D9q
    public C1389520m9b getBarrageConfig(int i) {
        Map<String, C1389520m9b> mapLIZ = ((C1389560m9f) PrivacyVisibilityConfig.LIZJ.getValue()).LIZ();
        if (mapLIZ != null) {
            return mapLIZ.get(String.valueOf(i));
        }
        return null;
    }

    @Override // X.InterfaceC2255471D9q
    public C1389520m9b getPrivacyButtonConfig(int i) {
        Map<String, C1389520m9b> mapLIZJ = ((C1389560m9f) PrivacyVisibilityConfig.LIZJ.getValue()).LIZJ();
        if (mapLIZJ != null) {
            return mapLIZJ.get(String.valueOf(i));
        }
        return null;
    }

    @Override // X.InterfaceC2255471D9q
    public String getMobText(int i) {
        C0UV4 c0uv4;
        Map<String, C0UV4> mapLIZLLL = ((C1389560m9f) PrivacyVisibilityConfig.LIZJ.getValue()).LIZLLL();
        if (mapLIZLLL != null && (c0uv4 = mapLIZLLL.get(String.valueOf(i))) != null) {
            return c0uv4.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC2255471D9q
    public boolean needHideSharePanelSubTitle(boolean z, Integer num) {
        if (z && PermissionTextShareSubTitleSelf.LIZ(num)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2255471D9q
    public String getTextForScene(PermissionUsageScene scene, C777270UUg permissionSource, AbstractC2255141D8j abstractC2255141D8j) {
        Map<PermissionUsageScene, Function0<InterfaceC2255321D9b<AbstractC2255141D8j>>> map;
        InterfaceC2255321D9b<AbstractC2255141D8j> interfaceC2255321D9bInvoke;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(permissionSource, "permissionSource");
        InterfaceC2255371D9g.LIZ.getClass();
        C2255351D9e c2255351D9e = C2255361D9f.LIZIZ;
        c2255351D9e.getClass();
        if (((Boolean) PermissionTextCodeRefactor.LIZ.getValue()).booleanValue()) {
            if (!c2255351D9e.LIZIZ.isEmpty()) {
                map = c2255351D9e.LIZIZ;
            } else {
                for (Function0<InterfaceC2255321D9b<AbstractC2255141D8j>> function0 : PermissionDescriptionItemConfigKt.LIZ) {
                    c2255351D9e.LIZIZ.put(function0.invoke().LIZ(), function0);
                }
                map = c2255351D9e.LIZIZ;
            }
            Function0<InterfaceC2255321D9b<AbstractC2255141D8j>> function02 = map.get(scene);
            if (function02 != null && (interfaceC2255321D9bInvoke = function02.invoke()) != null) {
                return interfaceC2255321D9bInvoke.LIZIZ(permissionSource, abstractC2255141D8j);
            }
        }
        return null;
    }
}
