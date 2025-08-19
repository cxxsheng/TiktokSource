package com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data;

import X.AbstractC892640YtH;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.discover.absettings.SearchEnablePreserveData;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data.BulletContainerWithDataCompat;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public class PreserveDataAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile PreserveDataAbilityFactory LIZ;

    public static PreserveDataAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (PreserveDataAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new PreserveDataAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "PreserveDataAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AbstractC892640YtH() { // from class: X.0Ytl
            public SearchDynamicPatch c;

            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return "PreserveDataAbility";
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJ(C893960YvP cardData) {
                String str;
                String schema;
                BulletContainerWithDataCompat bulletContainerWithDataCompat;
                DynamicPatch.IBulletContainerWithData bulletContainerWithData;
                BulletContainerWithDataCompat bulletContainerWithDataCompat2;
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                this.b = cardData;
                InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                TemplateData templateData = null;
                if (interfaceC889820YojLJIIJ != null) {
                    SearchDynamicPatch searchDynamicPatch = this.c;
                    if (searchDynamicPatch != null) {
                        bulletContainerWithData = searchDynamicPatch.getBulletContainerWithData();
                    } else {
                        bulletContainerWithData = null;
                    }
                    if ((bulletContainerWithData instanceof BulletContainerWithDataCompat) && (bulletContainerWithDataCompat2 = (BulletContainerWithDataCompat) bulletContainerWithData) != null) {
                        bulletContainerWithDataCompat2.LIZIZ(interfaceC889820YojLJIIJ);
                    }
                }
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null) {
                    str = dynamicCardContextLJIIJJI.d;
                } else {
                    str = null;
                }
                SearchDynamicPatch searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(cardData);
                this.c = searchDynamicPatchLIZIZ;
                if (SearchEnablePreserveData.LIZ()) {
                    if ((!Intrinsics.areEqual(str, "general") && !Intrinsics.areEqual(str, "general_search") && !C1IUN.LIZJ.d(str)) || (searchDynamicPatchLIZIZ != null && (schema = searchDynamicPatchLIZIZ.getSchema()) != null && StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "fe_enable_preserve_data", false, 2, (Object) null))) {
                        AnnieXLynxModel annieXLynxModel = cardData.LIZ;
                        if (annieXLynxModel != null) {
                            templateData = annieXLynxModel.getTemplateData();
                        }
                        if (searchDynamicPatchLIZIZ != null && searchDynamicPatchLIZIZ.getBulletContainerWithData() != null) {
                            DynamicPatch.IBulletContainerWithData bulletContainerWithData2 = searchDynamicPatchLIZIZ.getBulletContainerWithData();
                            if ((bulletContainerWithData2 instanceof BulletContainerWithDataCompat) && (bulletContainerWithDataCompat = (BulletContainerWithDataCompat) bulletContainerWithData2) != null) {
                                InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
                                Intrinsics.checkNotNull(interfaceC889820YojLJIIJ2);
                                bulletContainerWithDataCompat.LIZ(interfaceC889820YojLJIIJ2, templateData);
                                return;
                            }
                            return;
                        }
                        BulletContainerWithDataCompat bulletContainerWithDataCompat3 = new BulletContainerWithDataCompat();
                        InterfaceC889820Yoj interfaceC889820YojLJIIJ3 = LJIIJ();
                        Intrinsics.checkNotNull(interfaceC889820YojLJIIJ3);
                        bulletContainerWithDataCompat3.LIZ(interfaceC889820YojLJIIJ3, templateData);
                        if (searchDynamicPatchLIZIZ == null) {
                            return;
                        }
                        searchDynamicPatchLIZIZ.setBulletContainerWithData(bulletContainerWithDataCompat3);
                    }
                }
            }
        };
    }
}
