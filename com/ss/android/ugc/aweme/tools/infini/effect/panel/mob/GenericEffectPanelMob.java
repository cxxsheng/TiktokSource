package com.ss.android.ugc.aweme.tools.infini.effect.panel.mob;

import X.C0T61;
import X.C0UCW;
import X.C1825410xUe;
import X.C1825780xVF;
import X.C1825810xVI;
import X.C1825820xVJ;
import X.C1825970xVY;
import X.C1826940xX7;
import X.C1827010xXE;
import X.C1827200xXX;
import X.C500380Jd3;
import X.C711530Roq;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config.OneClickFilmPanelCategoryId;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelCategoryId;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS0S4310100_9;
import kotlin.jvm.internal.ALambdaS13S3100000_36;
import kotlin.jvm.internal.ALambdaS2S2210000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS53S0500000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class GenericEffectPanelMob {
    public static boolean LIZ;

    public static void LJIIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("show_prop_slide_bar_more", new ALambdaS893S0100000_9(creationData, 918));
    }

    public static void LIZLLL(CreationData model, Effect effect) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_prop_slide_bar_more", new ALambdaS491S0200000_18(model, effect, 205));
    }

    public static void LIZ(CreationData model, EventMapBuilder eventMapBuilder) {
        String plusIconType;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        String creationId = model.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        eventMapBuilder.appendParam("creation_id", creationId);
        eventMapBuilder.appendParam("shoot_way", model.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
        String strLJJJJ = VideoPublishEditModelExtKt.LJJJJ(model);
        if ((!StringsKt__StringsKt.isBlank(strLJJJJ)) && strLJJJJ != null) {
            eventMapBuilder.appendParam("is_posterior_upload_type", strLJJJJ);
        }
        MvMobModel mvMobModelLJJLIIIJLLLLLLLZ = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(model);
        if (mvMobModelLJJLIIIJLLLLLLLZ != null && (plusIconType = mvMobModelLJJLIIIJLLLLLLLZ.getPlusIconType()) != null) {
            eventMapBuilder.appendParam("plus_icon_type", plusIconType);
        }
    }

    public static void LJII(SearchPropMobEvent event, CreationData creationData) {
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (event instanceof C1825780xVF) {
            LJIIIIZZ(creationData, "prop_search_button_show", new ALambdaS867S0100000_36(event, 919));
            return;
        }
        if (event instanceof C1825410xUe) {
            LJIIIIZZ(creationData, "click_prop_search_icon", new ALambdaS867S0100000_36(event, 920));
            return;
        }
        if (event instanceof SearchPropMobEvent.GuessTagTrendingWordsShow) {
            LJIIIIZZ(creationData, "prop_trending_words_show", new ALambdaS867S0100000_36(event, 921));
            return;
        }
        if (event instanceof SearchPropMobEvent.GuessTagTrendingWordsClick) {
            LJIIIIZZ(creationData, "prop_trending_words_click", new ALambdaS867S0100000_36(event, 922));
            return;
        }
        if (event instanceof C1826940xX7) {
            LJIIIIZZ(creationData, "prop_search", new ALambdaS867S0100000_36(event, 923));
            return;
        }
        if (event instanceof SearchPropMobEvent.GenericEffectShow) {
            Effect effect = GenericEffectPanelModelKt.getEffect(((SearchPropMobEvent.GenericEffectShow) event).getEffect());
            if (effect == null) {
                return;
            }
            C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
            if (GenericTemplateExtKt.isTemplateTypeOfGeneric(effect)) {
                GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
                if (genericTemplate != null) {
                    genericTemplateModel = genericTemplate.getGenericTemplateModel();
                } else {
                    genericTemplateModel = null;
                }
                LJIIIIZZ(creationData, "show_mv_template", new ALambdaS53S0500000_18(event, genericTemplateModel, effect, mediaCount, creationData, 2));
                return;
            }
            LJIIIIZZ(creationData, "prop_show", new ALambdaS543S0200000_18(event, creationData, 57));
            return;
        }
        if (event instanceof C1825810xVI) {
            LJIIIIZZ(creationData, "clear_prop_search_text", new ALambdaS867S0100000_36(event, 924));
            return;
        }
        if (event instanceof C1825820xVJ) {
            LJIIIIZZ(creationData, "prop_search_cancel", new ALambdaS867S0100000_36(event, 925));
            return;
        }
        if (event instanceof C1825970xVY) {
            LJIIIIZZ(creationData, "click_prop_search_button", new ALambdaS867S0100000_36(event, 916));
        } else if (event instanceof C1827200xXX) {
            LJIIIIZZ(creationData, "tools_perf_api_edit_generic_effect_search", new ALambdaS867S0100000_36(event, 917));
        } else {
            if (!(event instanceof C1827010xXE)) {
                return;
            }
            LJIIIIZZ(creationData, "tools_perf_api_edit_generic_effect_recommend_words", new ALambdaS867S0100000_36(event, 918));
        }
    }

    public static void LJIIIIZZ(CreationData creationData, String eventName, Function0 function0) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJFF(eventName, C0T61.LIZJ(creationData), new ALambdaS491S0200000_18(creationData, (CreationData) function0, (Function0<? extends HashMap<String, String>>) 206));
    }

    public static void LIZIZ(Effect effect, CreationData model, String str, String scene) {
        boolean zIsTemplateTypeOfGeneric;
        String str2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (effect != null) {
            zIsTemplateTypeOfGeneric = GenericTemplateExtKt.isTemplateTypeOfGeneric(effect);
        } else {
            zIsTemplateTypeOfGeneric = false;
        }
        if (zIsTemplateTypeOfGeneric) {
            str2 = "cancel_mv_edit";
        } else {
            str2 = "cancel_prop_edit";
        }
        CreativeMonitorExperiment.LJII(str2, new ALambdaS2S2210000_18(str, scene, model, zIsTemplateTypeOfGeneric, effect, 1));
    }

    public static void LIZJ(Effect effect, CreationData model, String str, String scene) {
        boolean zIsTemplateTypeOfGeneric;
        String str2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (effect != null) {
            zIsTemplateTypeOfGeneric = GenericTemplateExtKt.isTemplateTypeOfGeneric(effect);
        } else {
            zIsTemplateTypeOfGeneric = false;
        }
        if (zIsTemplateTypeOfGeneric) {
            str2 = "save_mv_edit";
        } else {
            str2 = "save_prop_edit";
        }
        CreativeMonitorExperiment.LJII(str2, new ALambdaS2S2210000_18(str, scene, model, zIsTemplateTypeOfGeneric, effect, 2));
    }

    public static void LJIIIZ(CreationData creationData, String enterMethod, String panelType, String tabName) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("ai_upload_panel_show", new ALambdaS13S3100000_36(creationData, enterMethod, panelType, tabName, 2));
    }

    public static void LJ(final boolean z, GenericEffectPanelInfoData genericEffectPanelInfoData, Integer num, String str, String str2, Function1 function1, int i) {
        final long jCurrentTimeMillis;
        Long categoryInfoFetchTime;
        final AFLambdaS386S0000000_28 appendExtra = function1;
        final String scene = str2;
        final Integer num2 = num;
        final String str3 = null;
        if ((i & 2) != 0) {
            genericEffectPanelInfoData = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) == 0) {
            str3 = str;
        }
        if ((i & 16) != 0) {
            scene = "";
        }
        if ((i & 32) != 0) {
            appendExtra = AFLambdaS386S0000000_28.get$arr$(203);
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(appendExtra, "appendExtra");
        if (genericEffectPanelInfoData != null && (categoryInfoFetchTime = genericEffectPanelInfoData.getCategoryInfoFetchTime()) != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - categoryInfoFetchTime.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        CreativeMonitorExperiment.LJII("tools_perf_api_edit_generic_effect_category", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob$mobFetchCategoryList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                long jLIZ;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                if (C0UCW.LIZJ(scene)) {
                    jLIZ = ((Number) OneClickFilmPanelCategoryId.LIZ.getValue()).longValue();
                } else {
                    jLIZ = EditGenericEffectPanelCategoryId.LIZ();
                }
                creativeMobEvent.appendParam("category_id", jLIZ);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                Integer num3 = num2;
                if (num3 != null) {
                    creativeMobEvent.appendParam("error_code", num3.intValue());
                }
                String str4 = str3;
                if (str4 != null) {
                    creativeMobEvent.appendParam("error_msg", str4);
                }
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                appendExtra.invoke(creativeMobEvent);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJI(boolean z, String str, String key, GenericEffectPanelInfoData panelMonitorData, Integer num, String str2, String str3, Function1 function1, int i) {
        long jCurrentTimeMillis;
        Integer num2 = num;
        String scene = str3;
        AFLambdaS386S0000000_28 appendExtra = function1;
        String str4 = null;
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) == 0) {
            str4 = str2;
        }
        if ((i & 64) != 0) {
            scene = "";
        }
        if ((i & 128) != 0) {
            appendExtra = AFLambdaS386S0000000_28.get$arr$(205);
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(panelMonitorData, "panelMonitorData");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(appendExtra, "appendExtra");
        Long l = panelMonitorData.getCategoryClickTime().get(key);
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        CreativeMonitorExperiment.LJII("tools_perf_panel_edit_generic_effect_list", new ALambdaS0S4310100_9(z, (boolean) key, str, (String) jCurrentTimeMillis, (long) panelMonitorData, (GenericEffectPanelInfoData) num2, (Integer) str4, scene, (String) appendExtra, (Function1<? super EventMapBuilder, Unit>) 1));
    }

    public static void LJFF(final boolean z, final String str, final String key, GenericEffectPanelInfoData panelMonitorData, final Integer num, Integer num2, String str2, String str3, Function1 function1, int i) {
        final long jCurrentTimeMillis;
        final Integer num3 = num2;
        final String scene = str3;
        final AFLambdaS386S0000000_28 appendExtra = function1;
        final String str4 = null;
        if ((i & 32) != 0) {
            num3 = null;
        }
        if ((i & 64) == 0) {
            str4 = str2;
        }
        if ((i & 128) != 0) {
            scene = "";
        }
        if ((i & 256) != 0) {
            appendExtra = AFLambdaS386S0000000_28.get$arr$(204);
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(panelMonitorData, "panelMonitorData");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(appendExtra, "appendExtra");
        Long l = panelMonitorData.getPanelListFetchTime().get(key);
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        CreativeMonitorExperiment.LJII("tools_perf_api_edit_generic_effect_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob$mobFetchPanelList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("category_id", key);
                creativeMobEvent.appendParam("category_name", str);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                Integer num4 = num;
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = 0;
                }
                creativeMobEvent.appendParam("count", iIntValue);
                Integer num5 = num3;
                if (num5 != null) {
                    creativeMobEvent.appendParam("error_code", num5.intValue());
                }
                String str5 = str4;
                if (str5 != null) {
                    creativeMobEvent.appendParam("error_msg", str5);
                }
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                appendExtra.invoke(creativeMobEvent);
                return Unit.INSTANCE;
            }
        });
    }
}
