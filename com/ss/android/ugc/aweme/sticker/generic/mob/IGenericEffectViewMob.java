package com.ss.android.ugc.aweme.sticker.generic.mob;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public interface IGenericEffectViewMob extends IStickerMob {
    void LJI(List<? extends GenericEffectPanelModel> list, List<String> list2, List<Integer> list3);

    void LJII(int i, Bundle bundle, String str, Function1 function1);

    void LJIIL();

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    /* synthetic */ void mobPropPanelShow(String str, String str2, Boolean bool);

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    /* synthetic */ void mobTabClick(String str, String str2);

    public static final class DefaultImpls {
        public static void mobEnterPropCarousel(IGenericEffectViewMob iGenericEffectViewMob, long j, int i, boolean z) {
        }

        public static void mobPropCancel(IGenericEffectViewMob iGenericEffectViewMob, String clickMethod, Effect effect, String str) {
            Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
            IStickerMob.DefaultImpls.mobPropCancel(iGenericEffectViewMob, clickMethod, effect, str);
        }

        public static void mobPropSkip(IGenericEffectViewMob iGenericEffectViewMob, List<? extends Effect> propList, List<String> tabNameList, List<Integer> imprPositionList, String tabType) {
            Intrinsics.checkNotNullParameter(propList, "propList");
            Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
            Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            IStickerMob.DefaultImpls.LIZ(propList, tabNameList, imprPositionList, tabType);
        }

        public static void mobEffectPanelPerformance(IGenericEffectViewMob iGenericEffectViewMob, String categoryId, String categoryKey, String categoryName, int i, int i2, LinearLayoutManager layoutManager) {
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        }
    }
}
