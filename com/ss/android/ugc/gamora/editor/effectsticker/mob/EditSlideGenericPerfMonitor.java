package com.ss.android.ugc.gamora.editor.effectsticker.mob;

import X.C0LCK;
import X.C1098190eZi;
import X.C1875580ynZ;
import X.C1876220yob;
import X.C1G59;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.pixelplastic.GenericFeatureMobParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S0110100_18;
import kotlin.jvm.internal.ALambdaS85S0201000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EditSlideGenericPerfMonitor {
    public static final ConcurrentHashMap<String, C1876220yob> LIZ = new ConcurrentHashMap<>();

    public static String LJFF(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(effect.getEffectId());
            sb.append("_effect");
            return StringBuilderCache.release(sb);
        }
        return template_id;
    }

    public static void LIZLLL(Effect effect, long j) {
        if (effect == null) {
            return;
        }
        C1876220yob c1876220yob = LIZ.get(LJFF(effect));
        if (c1876220yob != null) {
            c1876220yob.LJI = j;
        }
        LJIIJ(0, effect);
    }

    public static void LJIILIIL(Effect effect, long j) {
        C1876220yob c1876220yob;
        if (effect != null && (c1876220yob = LIZ.get(LJFF(effect))) != null) {
            c1876220yob.LJFF = j;
        }
    }

    public static void LJIILJJIL(Effect effect, long j) {
        C1876220yob c1876220yob;
        if (effect != null && (c1876220yob = LIZ.get(LJFF(effect))) != null) {
            c1876220yob.LJ = j;
        }
    }

    public static void LJIILL(Effect effect, long j) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C1876220yob c1876220yob = LIZ.get(LJFF(effect));
        if (c1876220yob != null) {
            c1876220yob.LIZJ = j;
        }
    }

    public static void LJIILLIIL(Effect effect, long j) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C1876220yob c1876220yob = LIZ.get(LJFF(effect));
        if (c1876220yob != null) {
            c1876220yob.LIZIZ = j;
        }
    }

    public static void LJIIJ(int i, Effect effect) {
        ConcurrentHashMap<String, C1876220yob> concurrentHashMap = LIZ;
        C1876220yob c1876220yob = concurrentHashMap.get(LJFF(effect));
        if (c1876220yob != null) {
            CreativeMonitorExperiment.LJII("tool_performance_edit_effect_apply", new ALambdaS85S0201000_37(c1876220yob, effect, i, 6));
        }
        concurrentHashMap.remove(LJFF(effect));
    }

    public static void LJI(long j, GenericTemplate genericTemplate, boolean z) {
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        CreativeMonitorExperiment.LJII("tools_edit_generic_template_check_ready_perf", new ALambdaS6S0110100_18(j, genericTemplate, z, 1));
    }

    public static void LIZIZ(GenericTemplate genericTemplate, Integer num, String str) {
        if (genericTemplate == null) {
            return;
        }
        String strLJFF = LJFF(genericTemplate);
        ConcurrentHashMap<String, C1876220yob> concurrentHashMap = LIZ;
        C1876220yob c1876220yob = concurrentHashMap.get(strLJFF);
        if (c1876220yob != null) {
            c1876220yob.LJIIJJI = num;
        }
        C1876220yob c1876220yob2 = concurrentHashMap.get(strLJFF);
        if (c1876220yob2 != null) {
            c1876220yob2.LJIIL = str;
        }
        LJIIJ(2, genericTemplate);
    }

    public static void LIZJ(GenericTemplate genericTemplate, Integer num, String str) {
        if (genericTemplate == null) {
            return;
        }
        String strLJFF = LJFF(genericTemplate);
        ConcurrentHashMap<String, C1876220yob> concurrentHashMap = LIZ;
        C1876220yob c1876220yob = concurrentHashMap.get(strLJFF);
        if (c1876220yob != null) {
            c1876220yob.LJIIIZ = num;
        }
        C1876220yob c1876220yob2 = concurrentHashMap.get(strLJFF);
        if (c1876220yob2 != null) {
            c1876220yob2.LJIIJ = str;
        }
        LJIIJ(1, genericTemplate);
    }

    public static void LJIJ(long j, Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        String strLJFF = LJFF(effect);
        ConcurrentHashMap<String, C1876220yob> concurrentHashMap = LIZ;
        if (concurrentHashMap.get(strLJFF) != null) {
            concurrentHashMap.remove(strLJFF);
        }
        concurrentHashMap.put(strLJFF, new C1876220yob(0));
        C1876220yob c1876220yob = concurrentHashMap.get(strLJFF);
        if (c1876220yob != null) {
            c1876220yob.LIZ = j;
        }
        C1876220yob c1876220yob2 = concurrentHashMap.get(strLJFF);
        if (c1876220yob2 != null) {
            c1876220yob2.LJIILJJIL = z ? 1 : 0;
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, String str, Object obj, Function0 function0) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            eventMapBuilder.appendParam(str, obj);
        }
    }

    public static void LJIIZILJ(Effect effect, long j, String str, Long l) {
        if (effect == null) {
            return;
        }
        String strLJFF = LJFF(effect);
        ConcurrentHashMap<String, C1876220yob> concurrentHashMap = LIZ;
        C1876220yob c1876220yob = concurrentHashMap.get(strLJFF);
        if (c1876220yob != null) {
            c1876220yob.LIZLLL = j;
        }
        C1876220yob c1876220yob2 = concurrentHashMap.get(strLJFF);
        if (c1876220yob2 != null) {
            c1876220yob2.LJII = str;
        }
        C1876220yob c1876220yob3 = concurrentHashMap.get(strLJFF);
        if (c1876220yob3 != null) {
            c1876220yob3.LJIIIIZZ = l;
        }
    }

    public static void LJIIL(final long j, final long j2, final long j3, final long j4, final String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        CreativeMonitorExperiment.LJII("tools_edit_generic_template_remove_apply_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor$mobRemoveGenericTemplatePerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("preset_duration", j);
                creativeMobEvent.appendParam("refresh_nle_model_duration", j2);
                creativeMobEvent.appendParam("pack_convert_duration", j3);
                creativeMobEvent.appendParam("total_duration", j4);
                creativeMobEvent.appendParam("template_id", templateId);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJII(final int i, final long j, final String category, final Integer num, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(category, "category");
        CreativeMonitorExperiment.LJII("tools_general_post_template_fetch_list_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor$mobGeneralPostCategoryListFetcherPerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("total_duration", j);
                creativeMobEvent.appendParam("success", !z ? 1 : 0);
                creativeMobEvent.appendParam("count", i);
                if (!z) {
                    Integer num2 = num;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -2;
                    }
                    creativeMobEvent.appendParam("error_code", iIntValue);
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "fetch list onError";
                    }
                    creativeMobEvent.appendParam("error_msg", str2);
                }
                creativeMobEvent.appendParam("child_category_id", category);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tools_general_post_template_fetch_list_perf: ");
                sb.append(creativeMobEvent.builder());
                C1G59.LIZJ(C0LCK.LIZIZ, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIJJI(final int i, final String str, final String scene, final String shootWay, final String creationId, final List list) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        CreativeMonitorExperiment.LJII("tools_edit_insert_template_monitor", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor$mobInsertTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String strJoinToString$default;
                int size;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                List<String> list2 = list;
                if (list2 != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                creativeMobEvent.appendParam("from_soft_mv_id", strJoinToString$default);
                creativeMobEvent.appendParam("from_soft_mv_source", str);
                List<String> list3 = list;
                if (list3 != null) {
                    size = list3.size();
                } else {
                    size = 0;
                }
                creativeMobEvent.appendParam("insert_mv_request_count", size);
                creativeMobEvent.appendParam("insert_mv_receive_count", i);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                creativeMobEvent.appendParam("shoot_way", shootWay);
                creativeMobEvent.appendParam("creation_id", creationId);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(final CKGenericTemplateModel template, final boolean z, final boolean z2, final long j, final String callFrom, NPError nPError, int i, boolean z3, int i2) {
        final NPError nPError2 = nPError;
        final boolean z4 = z3;
        final int i3 = i;
        if ((i2 & 32) != 0) {
            nPError2 = null;
        }
        if ((i2 & 64) != 0) {
            i3 = 0;
        }
        if ((i2 & 128) != 0) {
            z4 = false;
        }
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        CreativeMonitorExperiment.LJII("tools_edit_generic_template_download_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor$genericTemplateDownloadMob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Integer numValueOf;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("template_id", template.getTemplate_id());
                creativeMobEvent.appendParam("template_type", template.getType());
                creativeMobEvent.appendParam("template_name", template.getTitle());
                creativeMobEvent.appendParam("is_cache", Boolean.valueOf(z));
                long jCurrentTimeMillis = 0;
                if (j > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                }
                creativeMobEvent.appendParam("total", jCurrentTimeMillis);
                creativeMobEvent.appendParam("is_multi_content", i3);
                creativeMobEvent.appendParam("call_from", callFrom);
                creativeMobEvent.appendParam("success", z2 ? 1 : 0);
                creativeMobEvent.appendParam("from_prefetch", z4 ? 1 : 0);
                if (!z2) {
                    NPError nPError3 = nPError2;
                    String msg = null;
                    if (nPError3 != null) {
                        numValueOf = Integer.valueOf(nPError3.getCode());
                    } else {
                        numValueOf = null;
                    }
                    creativeMobEvent.appendParam("error_code", numValueOf);
                    NPError nPError4 = nPError2;
                    if (nPError4 != null) {
                        msg = nPError4.getMsg();
                    }
                    creativeMobEvent.appendParam("error_msg", msg);
                }
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GenericTemplate, callFrom: ");
                sb.append(callFrom);
                sb.append(", tools_edit_generic_template_download_perf: ");
                sb.append(creativeMobEvent.builder());
                ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIIZZ(final long j, final long j2, final String recommendKey, final boolean z, final int i, final GenericFeatureMobParams genericFeatureMobParams, final MaterialFeatureSource featureSource, final Integer num, final String str) {
        final int i2 = 1;
        Intrinsics.checkNotNullParameter(recommendKey, "recommendKey");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        CreativeMonitorExperiment.LJII("tools_edit_generic_template_fetch_list_perf", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor$mobGenericTemplateFetcherPerf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("materials_feature_duration", j);
                creativeMobEvent.appendParam("total_duration", j2);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, recommendKey);
                creativeMobEvent.appendParam("success", z ? 1 : 0);
                creativeMobEvent.appendParam("count", i);
                creativeMobEvent.appendParam("is_multi_content", i2);
                GenericFeatureMobParams genericFeatureMobParams2 = genericFeatureMobParams;
                if (genericFeatureMobParams2 != null) {
                    C1875580ynZ.LIZ(genericFeatureMobParams2, creativeMobEvent);
                }
                creativeMobEvent.appendParam("feature_source", featureSource.name());
                if (!z) {
                    Integer num2 = num;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = -2;
                    }
                    creativeMobEvent.appendParam("error_code", iIntValue);
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "fetch list onError";
                    }
                    creativeMobEvent.appendParam("error_msg", str2);
                }
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tools_edit_generic_template_fetch_list_perf: ");
                sb.append(creativeMobEvent.builder());
                ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
    }
}
