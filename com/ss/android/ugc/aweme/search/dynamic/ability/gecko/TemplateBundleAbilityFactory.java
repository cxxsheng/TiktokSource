package com.ss.android.ugc.aweme.search.dynamic.ability.gecko;

import X.AbstractC892640YtH;
import android.net.Uri;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.dynamic.core.monitor.DefaultPerformanceMonitor;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TemplateBundleAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile TemplateBundleAbilityFactory LIZ;

    public static TemplateBundleAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (TemplateBundleAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new TemplateBundleAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "TemplateBundleAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AbstractC892640YtH() { // from class: X.0Yw8
            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return "TemplateBundleAbility";
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
                ContextProviderFactory contextProviderFactoryLIZJ;
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null && (contextProviderFactoryLIZJ = dynamicCardContextLJIIJJI.LIZJ()) != null) {
                    contextProviderFactoryLIZJ.removeProvider(TemplateBundle.class);
                }
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void LJ(C893960YvP cardData) {
                Uri originalUri;
                TemplateBundle templateBundle;
                AnnieXLynxModel annieXLynxModel;
                Uri originalUri2;
                String queryParameter;
                String string;
                String imprId;
                Uri originalUri3;
                DefaultPerformanceMonitor defaultPerformanceMonitor;
                AbstractC894190Yvm abstractC894190YvmLIZIZ;
                ContextProviderFactory contextProviderFactoryLIZJ;
                ContextProviderFactory contextProviderFactoryLIZJ2;
                TemplateBundle templateBundle2;
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                this.b = cardData;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onBindStart: ");
                AnnieXLynxModel annieXLynxModel2 = cardData.LIZ;
                String string2 = null;
                if (annieXLynxModel2 != null) {
                    originalUri = annieXLynxModel2.getOriginalUri();
                } else {
                    originalUri = null;
                }
                sb.append(originalUri);
                StringBuilderCache.release(sb);
                DynamicCardData dynamicCardDataLIZ = C889660YoT.LIZ(cardData);
                if (dynamicCardDataLIZ == null || dynamicCardDataLIZ.geckoTemplateSource == null) {
                    return;
                }
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if ((dynamicCardContextLJIIJJI == null || (contextProviderFactoryLIZJ2 = dynamicCardContextLJIIJJI.LIZJ()) == null || (templateBundle2 = (TemplateBundle) contextProviderFactoryLIZJ2.provideInstance(TemplateBundle.class)) == null || !templateBundle2.isValid()) && (templateBundle = dynamicCardDataLIZ.templateBundle) != null && (annieXLynxModel = cardData.LIZ) != null && (originalUri2 = annieXLynxModel.getOriginalUri()) != null && (queryParameter = originalUri2.getQueryParameter("channel")) != null) {
                    int[] iArr = C895420Yxl.LIZ;
                    if (!GeckoUtils.checkIsExists(queryParameter)) {
                        if (templateBundle.isValid()) {
                            DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
                            if (dynamicCardContextLJIIJJI2 != null && (contextProviderFactoryLIZJ = dynamicCardContextLJIIJJI2.LIZJ()) != null) {
                                contextProviderFactoryLIZJ.registerHolder(TemplateBundle.class, templateBundle);
                            }
                            DynamicCardContext dynamicCardContextLJIIJJI3 = LJIIJJI();
                            if (dynamicCardContextLJIIJJI3 != null && (defaultPerformanceMonitor = dynamicCardContextLJIIJJI3.g) != null && (abstractC894190YvmLIZIZ = defaultPerformanceMonitor.LIZIZ()) != null) {
                                abstractC894190YvmLIZIZ.LJJIJ("server");
                                return;
                            }
                            return;
                        }
                        Pair[] pairArr = new Pair[3];
                        AnnieXLynxModel annieXLynxModel3 = cardData.LIZ;
                        if (annieXLynxModel3 != null && (originalUri3 = annieXLynxModel3.getOriginalUri()) != null) {
                            string = originalUri3.toString();
                        } else {
                            string = null;
                        }
                        pairArr[0] = TuplesKt.to("schema", string);
                        LogPbBean logPbBean = dynamicCardDataLIZ.getLogPbBean();
                        if (logPbBean != null) {
                            imprId = logPbBean.getImprId();
                        } else {
                            imprId = null;
                        }
                        pairArr[1] = TuplesKt.to("searchId", imprId);
                        DynamicCardContext dynamicCardContextLJIIJJI4 = LJIIJJI();
                        if (dynamicCardContextLJIIJJI4 != null) {
                            string2 = Integer.valueOf(dynamicCardContextLJIIJJI4.LIZLLL()).toString();
                        }
                        pairArr[2] = TuplesKt.to("sessionId", string2);
                        Ensure.ensureNotReachHere("templateBundle is invalid", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr));
                        SearchTool.LJIILL("templateBundle is invalid");
                        return;
                    }
                    C895420Yxl.LIZIZ.remove(Integer.valueOf(dynamicCardDataLIZ.geckoTemplateSource.hashCode()));
                    dynamicCardDataLIZ.geckoTemplateSource = null;
                    dynamicCardDataLIZ.templateBundle = null;
                }
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                ContextProviderFactory contextProviderFactoryLIZJ;
                SearchDynamicPatch searchDynamicPatchLIZIZ;
                C893960YvP c893960YvP = this.b;
                if (c893960YvP != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) != null) {
                    searchDynamicPatchLIZIZ.templateBundle = null;
                }
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null && (contextProviderFactoryLIZJ = dynamicCardContextLJIIJJI.LIZJ()) != null) {
                    contextProviderFactoryLIZJ.removeProvider(TemplateBundle.class);
                }
            }
        };
    }
}
