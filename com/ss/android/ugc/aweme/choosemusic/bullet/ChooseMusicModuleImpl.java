package com.ss.android.ugc.aweme.choosemusic.bullet;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ChooseMusicModuleImpl implements IChooseMusicBulletService {
    public static volatile ChooseMusicModuleImpl LIZ;

    public static ChooseMusicModuleImpl LIZJ() {
        if (LIZ == null) {
            synchronized (ChooseMusicModuleImpl.class) {
                if (LIZ == null) {
                    LIZ = new ChooseMusicModuleImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.IChooseMusicBulletService
    public final List<Class<? extends IDLXBridgeMethod>> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.choosemusic.bullet.IChooseMusicBulletService
    public final List<IBridgeMethod> LIZ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
