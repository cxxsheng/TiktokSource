package com.ss.android.ugc.aweme.sticker.mob;

import X.InterfaceC703200RbP;
import android.os.Bundle;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public interface IStickerMob {
    void LIZ(boolean z, Pair<String, String>... pairArr);

    void LIZIZ(int i, long j);

    void LIZJ(Effect effect, String str, String str2, int i, String str3, Bundle bundle);

    InterfaceC703200RbP LIZLLL();

    void LJ(long j, String str);

    void LJFF(Effect effect, boolean z, boolean z2, String str, Pair<String, String>... pairArr);

    void LJIIIIZZ(String str, List list, List list2, List list3);

    void LJIIIZ(Effect effect, String str, String str2);

    void LJIIJ(Effect effect, boolean z, String str, String str2, int i, boolean z2, Bundle bundle);

    void LJIIJJI(int i, int i2, String str, List list);

    void mobPropPanelShow(String str, String str2, Boolean bool);

    void mobTabClick(String str, String str2);

    public static final class DefaultImpls {
        public static void LIZ(List propList, List tabNameList, List imprPositionList, String tabType) {
            Intrinsics.checkNotNullParameter(propList, "propList");
            Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
            Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
            Intrinsics.checkNotNullParameter(tabType, "tabType");
        }

        public static void mobPropCancel(IStickerMob iStickerMob, String clickMethod, Effect effect, String str) {
            Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        }

        public static /* synthetic */ void mobPropCancel$default(IStickerMob iStickerMob, String str, Effect effect, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "";
                }
                if ((i & 2) != 0) {
                    effect = null;
                }
                if ((i & 4) != 0) {
                    str2 = null;
                }
                iStickerMob.LJIIIZ(effect, str, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobPropCancel");
        }

        public static /* synthetic */ void mobPropPanelShow$default(IStickerMob iStickerMob, String str, String str2, Boolean bool, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    bool = null;
                }
                iStickerMob.mobPropPanelShow(str, str2, bool);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mobPropPanelShow");
        }
    }
}
