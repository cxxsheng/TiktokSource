package com.ss.android.ugc.aweme.search.dynamic.business.mix;

import X.AbstractC892220Ysb;
import X.AbstractC892640YtH;
import X.C0YYD;
import X.C1181120gjT;
import X.C1185220gq5;
import X.C1211300hW9;
import X.C407190Fr8;
import X.C407200Fr9;
import X.C490201on;
import X.C889660YoT;
import X.C889670YoU;
import X.C892310Ysk;
import X.C892940Ytl;
import X.C893230YuE;
import X.C893960YvP;
import X.InterfaceC861170Xjc;
import X.InterfaceC889010YnQ;
import android.content.Context;
import android.content.res.Configuration;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.discover.absettings.FoldP0BugFixAB;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.abtest.pad.SearchPadMultiOptV3fixWidth;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class MixCardLayoutProvider extends GenericCardLayoutProvider {
    public final boolean h;
    public final Lazy i;
    public final Lazy j;

    public boolean LJIILJJIL() {
        if (((Boolean) this.j.getValue()).booleanValue() && SearchAutoMultiColumnExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.C892360Ysp, X.InterfaceC893320YuN
    public final InterfaceC889010YnQ LIZ(DynamicCardContext cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        return new MixViewHierarchy(cardContext);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider
    public final boolean LJIIIZ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        if (!super.LJIIIZ(cardData) && !this.h) {
            return false;
        }
        return true;
    }

    public boolean LJIILIIL(DynamicCardEngine engine) {
        DynamicPatch dynamicPatch;
        String schema;
        Intrinsics.checkNotNullParameter(engine, "engine");
        C893960YvP c893960YvP = engine.c;
        if (c893960YvP == null || (dynamicPatch = (DynamicPatch) C889670YoU.LIZ(c893960YvP)) == null || (schema = dynamicPatch.getSchema()) == null || !StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "need_containerwidth_update", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider, X.C892360Ysp, X.InterfaceC893320YuN
    public final int LIZIZ(DynamicCardContext cardContext) {
        AbstractC892220Ysb abstractC892220YsbLIZ;
        float fLJII;
        Float fValueOf;
        float fLJII2;
        AbstractC892220Ysb abstractC892220YsbLIZ2;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        if (C490201on.LIZ() || (C1211300hW9.LIZLLL() && (!SearchIterationCodeSettings.LIZIZ("fix_pad_1")))) {
            InterfaceC861170Xjc interfaceC861170XjcLIZ = C892310Ysk.LIZ(cardContext);
            if (interfaceC861170XjcLIZ != null) {
                abstractC892220YsbLIZ = interfaceC861170XjcLIZ.LIZ();
            } else {
                abstractC892220YsbLIZ = null;
            }
            int iLJII = LJII(cardContext, null);
            if (abstractC892220YsbLIZ != null && (fValueOf = Float.valueOf(abstractC892220YsbLIZ.LIZIZ(iLJII, cardContext.a, null))) != null) {
                fLJII = fValueOf.floatValue();
            } else {
                fLJII = LJII(cardContext, null);
            }
            return SearchTools.LJJ(fLJII);
        }
        if ((!((Boolean) this.i.getValue()).booleanValue() || !FoldP0BugFixAB.LIZ()) && !LJIILJJIL()) {
            return super.LIZIZ(cardContext);
        }
        InterfaceC861170Xjc interfaceC861170XjcLIZ2 = C892310Ysk.LIZ(cardContext);
        if (interfaceC861170XjcLIZ2 != null && (abstractC892220YsbLIZ2 = interfaceC861170XjcLIZ2.LIZ()) != null) {
            fLJII2 = abstractC892220YsbLIZ2.LIZIZ(LJII(cardContext, null), cardContext.a, null);
        } else {
            fLJII2 = LJII(cardContext, null);
        }
        return SearchTools.LJJ(fLJII2);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider
    public final int LJII(DynamicCardContext cardContext, Integer num) {
        Integer numValueOf;
        AbstractC892220Ysb abstractC892220YsbLIZ;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        InterfaceC861170Xjc interfaceC861170XjcLIZ = C892310Ysk.LIZ(cardContext);
        if (interfaceC861170XjcLIZ != null && (abstractC892220YsbLIZ = interfaceC861170XjcLIZ.LIZ()) != null) {
            numValueOf = Integer.valueOf(abstractC892220YsbLIZ.LIZIZ);
        } else {
            numValueOf = null;
        }
        if (LJIILJJIL() && numValueOf != null && numValueOf.intValue() == 12) {
            return C1211300hW9.LIZ(cardContext.a, num);
        }
        return super.LJII(cardContext, num);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider
    public final void LIZLLL(Object obj, Configuration newConfig) {
        DynamicCardEngine dynamicCardEngine;
        final DynamicCardEngine dynamicCardEngine2;
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        String schema;
        TemplateData templateDataDeepClone;
        TemplateData templateDataDeepClone2;
        SearchDynamicPatch searchDynamicPatchLIZIZ2;
        String schema2;
        Object next;
        AnnieXLynxModel annieXLynxModelCopy$default;
        AnnieXLynxModel annieXLynxModel;
        TemplateData globalProps;
        AnnieXLynxModel annieXLynxModel2;
        TemplateData templateData;
        SearchDynamicPatch searchDynamicPatchLIZIZ3;
        String schema3;
        int i;
        SearchDynamicPatch searchDynamicPatchLIZIZ4;
        String schema4;
        boolean z;
        float fMin;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        boolean z2 = obj instanceof DynamicCardEngine;
        if (z2) {
            dynamicCardEngine = (DynamicCardEngine) obj;
        } else {
            dynamicCardEngine = null;
        }
        if (!LJIIJJI(dynamicCardEngine)) {
            if ((!((Boolean) this.i.getValue()).booleanValue() || !FoldP0BugFixAB.LIZ()) && !C490201on.LIZ()) {
                super.LIZLLL(obj, newConfig);
                return;
            }
            if (!z2 || (dynamicCardEngine2 = (DynamicCardEngine) obj) == null) {
                return;
            }
            int iRoundToInt = newConfig.screenWidthDp;
            if (SearchPadMultiOptV3fixWidth.LIZ()) {
                if (newConfig.screenWidthDp - newConfig.screenHeightDp > 0) {
                    z = true;
                } else {
                    z = false;
                }
                DuxWindowAdaptManager.INSTANCE.getClass();
                float width = DuxWindowAdaptManager.LJI(null).getWidth();
                float height = DuxWindowAdaptManager.LJI(null).getHeight();
                if (z) {
                    fMin = Math.max(width, height);
                } else {
                    fMin = Math.min(width, height);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CYPCYP [adjustWhenConfigurationChanged] result:");
                sb.append(fMin);
                sb.append(" newConfigScreenWidthDp:");
                sb.append(iRoundToInt);
                sb.append(" landscape:");
                sb.append(z);
                sb.append(" duxWidth:");
                sb.append(width);
                sb.append(" duxHeight:");
                sb.append(height);
                C1181120gjT.LIZ("MixCardLayoutProvider", StringBuilderCache.release(sb));
                iRoundToInt = MathKt__MathJVMKt.roundToInt(fMin);
            }
            int iPx2dip = UIUtils.px2dip(this.a.a, LJ(dynamicCardEngine2, iRoundToInt));
            C407200Fr9 c407200Fr9LIZ = C407190Fr8.LIZ();
            List<String> listLIZIZ = c407200Fr9LIZ.LIZIZ();
            if (listLIZIZ != null) {
                for (String str : listLIZIZ) {
                    C893960YvP c893960YvP = dynamicCardEngine2.c;
                    if (c893960YvP != null && (searchDynamicPatchLIZIZ3 = C889660YoT.LIZIZ(c893960YvP)) != null && (schema3 = searchDynamicPatchLIZIZ3.getSchema()) != null && StringsKt__StringsKt.contains$default((CharSequence) schema3, (CharSequence) str, false, 2, (Object) null)) {
                        AnnieXLynxView annieXLynxView = dynamicCardEngine2.e;
                        if (annieXLynxView != null) {
                            i = 1;
                            annieXLynxView.updateGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("contentWidth", Integer.valueOf(iPx2dip)), TuplesKt.to("screenWidth", Integer.valueOf(iPx2dip))));
                        } else {
                            i = 1;
                        }
                        AnnieXLynxView annieXLynxView2 = dynamicCardEngine2.e;
                        if (annieXLynxView2 != null) {
                            Pair[] pairArr = new Pair[i];
                            pairArr[0] = TuplesKt.to("containerWidth", Integer.valueOf(iPx2dip));
                            annieXLynxView2.updateData(MapsKt__MapsKt.mutableMapOf(pairArr));
                        }
                        C893960YvP c893960YvP2 = dynamicCardEngine2.c;
                        if (c893960YvP2 != null) {
                            searchDynamicPatchLIZIZ4 = C889660YoT.LIZIZ(c893960YvP2);
                        } else {
                            searchDynamicPatchLIZIZ4 = null;
                        }
                        String strLIZ = C0YYD.LIZ(searchDynamicPatchLIZIZ4);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[updateData] containerWidth:");
                        sb2.append(iPx2dip);
                        sb2.append(' ');
                        sb2.append(strLIZ);
                        sb2.append(" \nschema:");
                        if (searchDynamicPatchLIZIZ4 != null) {
                            schema4 = searchDynamicPatchLIZIZ4.getSchema();
                        } else {
                            schema4 = null;
                        }
                        sb2.append(schema4);
                        C1181120gjT.LIZ("MixCardLayoutProvider", StringBuilderCache.release(sb2));
                        return;
                    }
                }
            }
            List<String> listLIZ = c407200Fr9LIZ.LIZ();
            if (listLIZ != null) {
                for (String str2 : listLIZ) {
                    C893960YvP c893960YvP3 = dynamicCardEngine2.c;
                    if (c893960YvP3 != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP3)) != null && (schema = searchDynamicPatchLIZIZ.getSchema()) != null) {
                        Object obj2 = null;
                        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) str2, false, 2, (Object) null)) {
                            int iLJIILLIIL = dynamicCardEngine2.LJIILLIIL();
                            HashMap<Integer, C1185220gq5> map = C893230YuE.LIZ;
                            C1185220gq5 c1185220gq5 = map.get(Integer.valueOf(iLJIILLIIL));
                            if (c1185220gq5 != null) {
                                c1185220gq5.LIZJ = true;
                                map.put(Integer.valueOf(iLJIILLIIL), c1185220gq5);
                            }
                            C893960YvP c893960YvP4 = dynamicCardEngine2.c;
                            if (c893960YvP4 != null && (annieXLynxModel2 = c893960YvP4.LIZ) != null && (templateData = annieXLynxModel2.getTemplateData()) != null) {
                                templateDataDeepClone = templateData.deepClone();
                            } else {
                                templateDataDeepClone = null;
                            }
                            C893960YvP c893960YvP5 = dynamicCardEngine2.c;
                            if (c893960YvP5 != null && (annieXLynxModel = c893960YvP5.LIZ) != null && (globalProps = annieXLynxModel.getGlobalProps()) != null) {
                                templateDataDeepClone2 = globalProps.deepClone();
                            } else {
                                templateDataDeepClone2 = null;
                            }
                            if (templateDataDeepClone != null) {
                                templateDataDeepClone.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("containerWidth", Integer.valueOf(iPx2dip))));
                            }
                            C893960YvP c893960YvP6 = dynamicCardEngine2.c;
                            if (c893960YvP6 != null) {
                                searchDynamicPatchLIZIZ2 = C889660YoT.LIZIZ(c893960YvP6);
                            } else {
                                searchDynamicPatchLIZIZ2 = null;
                            }
                            String strLIZ2 = C0YYD.LIZ(searchDynamicPatchLIZIZ2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[reloadData] containerWidth:");
                            sb3.append(iPx2dip);
                            sb3.append(' ');
                            sb3.append(strLIZ2);
                            sb3.append(" \nschema:");
                            if (searchDynamicPatchLIZIZ2 != null) {
                                schema2 = searchDynamicPatchLIZIZ2.getSchema();
                            } else {
                                schema2 = null;
                            }
                            sb3.append(schema2);
                            C1181120gjT.LIZ("MixCardLayoutProvider", StringBuilderCache.release(sb3));
                            if (templateDataDeepClone2 != null) {
                                templateDataDeepClone2.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("contentWidth", Integer.valueOf(iPx2dip)), TuplesKt.to("screenWidth", Integer.valueOf(iPx2dip))));
                            }
                            dynamicCardEngine2.onViewDetachedFromWindow(dynamicCardEngine2.LJII());
                            C893960YvP c893960YvP7 = dynamicCardEngine2.c;
                            if (c893960YvP7 != null) {
                                AnnieXLynxModel annieXLynxModel3 = c893960YvP7.LIZ;
                                if (annieXLynxModel3 != null) {
                                    annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(annieXLynxModel3, null, null, null, templateDataDeepClone2, null, null, null, templateDataDeepClone, null, false, false, null, null, false, null, 32631, null);
                                } else {
                                    annieXLynxModelCopy$default = null;
                                }
                                c893960YvP7.LIZ = annieXLynxModelCopy$default;
                            }
                            C893960YvP c893960YvP8 = dynamicCardEngine2.c;
                            if (c893960YvP8 != null) {
                                Iterator<T> it = dynamicCardEngine2.a.f12103m.LJI().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (next instanceof C892940Ytl) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                if (next instanceof C892940Ytl) {
                                    obj2 = next;
                                }
                                AbstractC892640YtH abstractC892640YtH = (AbstractC892640YtH) obj2;
                                if (abstractC892640YtH != null) {
                                    abstractC892640YtH.LJ(c893960YvP8);
                                }
                            }
                            AnnieXLynxView annieXLynxView3 = dynamicCardEngine2.e;
                            if (annieXLynxView3 != null) {
                                annieXLynxView3.reloadTemplate(templateDataDeepClone, templateDataDeepClone2);
                            }
                            TimonTransmit.android_view_View_post(dynamicCardEngine2.LJII(), new Runnable() { // from class: X.0YuD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DynamicCardEngine dynamicCardEngine3 = dynamicCardEngine2;
                                    dynamicCardEngine3.onViewAttachedToWindow(dynamicCardEngine3.LJII());
                                }
                            });
                            return;
                        }
                    }
                }
            }
            super.LIZLLL(obj, newConfig);
        }
    }

    public void LJIILL(DynamicCardEngine it, AnnieXLynxModel model, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(model, "model");
        AnnieXLynxView annieXLynxView = it.e;
        if ((annieXLynxView instanceof AnnieXLynxView) && annieXLynxView != null) {
            int i2 = AnnieXLynxView.w;
            annieXLynxView.LJJIIJ(model, null, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixCardLayoutProvider(Context context, DynamicDocument document, boolean z) {
        super(context, document);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(document, "document");
        this.h = z;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericCardLayoutProvider
    public final void LJIIJ(DynamicCardEngine cardEngine, int i, int i2) {
        AnnieXLynxModel annieXLynxModel;
        TemplateData globalProps;
        Intrinsics.checkNotNullParameter(cardEngine, "cardEngine");
        if (!LJIIJJI(cardEngine) || i == i2) {
            return;
        }
        int iPx2dip = UIUtils.px2dip(this.a.a, i);
        int iPx2dip2 = UIUtils.px2dip(this.a.a, LJ(cardEngine, iPx2dip));
        C893960YvP c893960YvP = cardEngine.c;
        if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
            TemplateData templateData = annieXLynxModel.getTemplateData();
            if (templateData != null) {
                templateData.put("update_from", "container_size_change");
            }
            TemplateData templateData2 = annieXLynxModel.getTemplateData();
            if (templateData2 != null) {
                templateData2.put("clear_trigger_update", 0);
            }
            TemplateData templateData3 = annieXLynxModel.getTemplateData();
            if (templateData3 != null) {
                templateData3.put("containerWidth", Integer.valueOf(iPx2dip2));
            }
            boolean zLJIIJJI = LJIIJJI(cardEngine);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[updateMeta] containerWidth:");
            sb.append(iPx2dip2);
            sb.append(" pad1fix:");
            sb.append(zLJIIJJI);
            C1181120gjT.LIZ("MixCardLayoutProvider", StringBuilderCache.release(sb));
            TemplateData globalProps2 = annieXLynxModel.getGlobalProps();
            if (globalProps2 != null) {
                globalProps2.put("screenWidth", Integer.valueOf(iPx2dip));
            }
            if (zLJIIJJI && (globalProps = annieXLynxModel.getGlobalProps()) != null) {
                globalProps.put("contentWidth", Integer.valueOf(iPx2dip));
            }
            if (LJIILIIL(cardEngine) || zLJIIJJI) {
                LJIILL(cardEngine, annieXLynxModel, iPx2dip);
            }
        }
    }
}
