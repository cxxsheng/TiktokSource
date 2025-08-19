package com.ss.android.ugc.aweme.sticker.generic.view.api;

import X.C1825290xUS;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectDependency$Required {
    public final IGenericEffectDataManager LIZ;
    public final GenericEffectPanelActions LIZIZ;
    public final IStickerMob LIZJ;
    public final C1825290xUS LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GenericEffectDependency$Required) {
            return CheckNpe.checkEqual(((GenericEffectDependency$Required) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericEffectDependency$Required:%s,%s,%s,%s", LIZ());
    }

    public GenericEffectDependency$Required(IGenericEffectDataManager stickerDataManager, GenericEffectPanelActions uiAction, IStickerMob stickerMobHelper, C1825290xUS stickerViewConfigure) {
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        this.LIZ = stickerDataManager;
        this.LIZIZ = uiAction;
        this.LIZJ = stickerMobHelper;
        this.LIZLLL = stickerViewConfigure;
    }
}
