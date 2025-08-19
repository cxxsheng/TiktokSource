package com.ss.android.ugc.gamora.editor.effectsticker.mob;

import X.C01ZR;
import X.C0U81;
import X.C0U82;
import X.C0UB7;
import X.C1269660j2H;
import X.C1776250wDM;
import X.C1875830yny;
import X.C1876050yoK;
import X.C1877020ypt;
import X.C1G59;
import X.C1G5C;
import X.C2268221DjV;
import X.C707340Ri5;
import X.InterfaceC1826950xX8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.mob.InfiniPageMobParamsDelegate;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.util.NoteTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.pixelplastic.GenericFeatureMobParams;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS30S0200100_16;
import kotlin.jvm.internal.ALambdaS48S1300000_16;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS6S1101100_16;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS8S1500000_16;
import kotlin.jvm.internal.ALambdaS8S2400000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class EditEffectPanelPerfMonitor {
    public final InterfaceC1826950xX8 LIZ;
    public final boolean LIZIZ;
    public final ConcurrentHashMap<String, C1877020ypt> LIZJ;
    public C1876050yoK LIZLLL;
    public Effect LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final Map<String, String> LJII;
    public final String LJIIIIZZ;
    public NLEModel LJIIIZ;
    public Long LJIIJ;
    public String LJIIJJI;
    public Boolean LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public GenericFeatureMobParams LJIILL;
    public final Lazy LJIILLIIL;

    public void LIZ(EventMapBuilder param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public final void LJIILIIL() {
        if (this.LIZLLL == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("slide_slip_first_icon_show", new ALambdaS921S0100000_37(this, 597));
    }

    public final EventMapBuilder LJFF() {
        String str;
        String str2;
        String strScene;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strLIZLLL = this.LIZ.LIZLLL();
        String str3 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", strLIZLLL);
        String strShootWay = this.LIZ.shootWay();
        if (strShootWay != null) {
            str3 = strShootWay;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", str3);
        C1876050yoK c1876050yoK = this.LIZLLL;
        String str4 = null;
        if (c1876050yoK != null) {
            str = c1876050yoK.LIZIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        C1876050yoK c1876050yoK2 = this.LIZLLL;
        if (c1876050yoK2 != null) {
            str2 = c1876050yoK2.LIZLLL;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (this.LIZ.LJJII()) {
            String strScene2 = this.LIZ.scene();
            if (strScene2 != null && strScene2.length() != 0) {
                strScene = this.LIZ.scene();
            } else {
                strScene = "pixel_mix_image_template";
            }
        } else if (this.LIZIZ) {
            boolean zLJFF = this.LIZ.LJFF();
            boolean zLJJ = this.LIZ.LJJ();
            if (zLJFF) {
                strScene = "single_image_preset";
            } else if (zLJJ) {
                strScene = "multi_materials_preset";
            } else {
                strScene = "mix_sort_twice_recommend_mix_sort";
            }
        } else {
            strScene = "effect_nle";
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, strScene);
        eventMapBuilderNewBuilder.appendParam("extract_frame_strategy", C1875830yny.LJII(this.LIZ.LJFF(), this.LIZ.LJJ()));
        eventMapBuilderNewBuilder.appendParam("extract_frame_count", C1875830yny.LJFF(this.LIZ.LJFF(), this.LIZ.LJJ()));
        eventMapBuilderNewBuilder.appendParam("content_type", this.LIZ.contentType());
        C1876050yoK c1876050yoK3 = this.LIZLLL;
        if (c1876050yoK3 != null) {
            str4 = c1876050yoK3.LJIIIIZZ;
        }
        eventMapBuilderNewBuilder.appendParam("action_id", str4);
        eventMapBuilderNewBuilder.appendParam("is_image_template", Boolean.valueOf(this.LIZ.LJIIL()));
        eventMapBuilderNewBuilder.appendParam("video_cnt", ((Number) ((Pair) this.LJI.getValue()).getFirst()).intValue());
        eventMapBuilderNewBuilder.appendParam("pic_cnt", ((Number) ((Pair) this.LJI.getValue()).getSecond()).intValue());
        eventMapBuilderNewBuilder.appendParam("origin_content_type", this.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("content_source", this.LIZ.LIZIZ());
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public static String LJIIIZ(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
            return effect.getEffectId();
        }
        return template_id;
    }

    public final boolean LJJIJIIJIL(GenericTemplate genericTemplate) {
        String strLJIIIZ;
        if (genericTemplate != null && (strLJIIIZ = LJIIIZ(genericTemplate)) != null) {
            return this.LIZJ.containsKey(strLJIIIZ);
        }
        return false;
    }

    public final void LJII(Effect effect) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZJ.remove(LJIIIZ(effect));
        String strLJIIIZ2 = LJIIIZ(effect);
        Effect effect2 = this.LJ;
        if (effect2 != null) {
            strLJIIIZ = LJIIIZ(effect2);
        } else {
            strLJIIIZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIZ2, strLJIIIZ)) {
            this.LJ = null;
        }
    }

    public final void LJJI(Effect effect, long j) {
        C1877020ypt c1877020ypt;
        if (effect != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(effect))) != null) {
            c1877020ypt.LJIIJ = j;
        }
    }

    public final void LJJIFFI(Effect effect, long j) {
        C1877020ypt c1877020ypt;
        if (effect != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(effect))) != null) {
            c1877020ypt.LJFF = j;
        }
    }

    public final void LJJII(Effect effect, long j) {
        C1877020ypt c1877020ypt;
        if (effect != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(effect))) != null) {
            c1877020ypt.LJ = j;
        }
    }

    public final void LJJIII(Effect effect, long j) {
        C1877020ypt c1877020ypt;
        if (effect != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(effect))) != null) {
            c1877020ypt.LJIIIIZZ = j;
        }
    }

    public final void LJJIIJ(Effect effect, long j) {
        C1877020ypt c1877020ypt;
        if (effect != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(effect))) != null) {
            c1877020ypt.LJII = j;
        }
    }

    public final void LJJIIJZLJL(GenericTemplate genericTemplate, long j) {
        C1877020ypt c1877020ypt;
        if (genericTemplate != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(genericTemplate))) != null) {
            c1877020ypt.LJJIIZ = j;
        }
    }

    public final void LJJIIZ(GenericTemplate genericTemplate, boolean z) {
        C1877020ypt c1877020ypt;
        if (genericTemplate != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(genericTemplate))) != null) {
            c1877020ypt.LJJIJ = z;
        }
    }

    public final void LJJIJ(Effect effect, long j) {
        C1877020ypt c1877020ypt;
        if (effect != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(effect))) != null) {
            c1877020ypt.LJIIIZ = j;
        }
    }

    public final void LJJIJIIJI(Effect effect, String veParams) {
        Intrinsics.checkNotNullParameter(veParams, "veParams");
        if (effect == null) {
            return;
        }
        HashMap<String, String> mapLIZIZ = C01ZR.LIZIZ(veParams);
        C1877020ypt c1877020ypt = this.LIZJ.get(LJIIIZ(effect));
        if (c1877020ypt != null) {
            c1877020ypt.LJJIJIL = mapLIZIZ;
        }
    }

    public EditEffectPanelPerfMonitor(InfiniPageMobParamsDelegate baseMobParams, boolean z) {
        Intrinsics.checkNotNullParameter(baseMobParams, "baseMobParams");
        this.LIZ = baseMobParams;
        this.LIZIZ = z;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LJFF = true;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 948));
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = baseMobParams.LJJIIZI();
        this.LJIILIIL = -1;
        this.LJIILJJIL = -1;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(824));
    }

    public final void LJIILJJIL(long j, Map<String, String> bindHolderParams) {
        Intrinsics.checkNotNullParameter(bindHolderParams, "bindHolderParams");
        C1876050yoK c1876050yoK = this.LIZLLL;
        if (c1876050yoK != null && c1876050yoK.LIZ != 0 && c1876050yoK.LJFF.length() <= 0) {
            String value = OptionEventType.SUCCESS.getValue();
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            c1876050yoK.LIZIZ = value;
            String value2 = PanelEndStage.SUCCESS.getValue();
            Intrinsics.checkNotNullParameter(value2, "<set-?>");
            c1876050yoK.LJFF = value2;
            c1876050yoK.LJI = j;
            CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_panel", new ALambdaS30S0200100_16(this, (EditEffectPanelPerfMonitor) j, (long) bindHolderParams, (Map<String, String>) 5));
        }
    }

    public final void LJJ(GenericTemplate genericTemplate, List list) {
        C1877020ypt c1877020ypt;
        if (genericTemplate != null && list != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(genericTemplate))) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0U82 c0u82 = (C0U82) it.next();
                HashMap map = new HashMap();
                map.put("high_light_result", String.valueOf(c0u82.LIZ));
                arrayList.add(map);
                if (c0u82.LIZ) {
                    arrayList2.add(1);
                } else {
                    arrayList2.add(0);
                }
            }
            HashMap map2 = new HashMap();
            map2.put("follow_params", FormatExtensionKtKt.toJSONString(arrayList));
            map2.put("has_edit", FormatExtensionKtKt.toJSONString(arrayList2));
            c1877020ypt.LJJIJL = map2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EventMapBuilder LIZJ(Effect effect, C1877020ypt c1877020ypt) {
        String string;
        String str;
        int iBooleanValue;
        CKGenericTemplateModel genericTemplateModel;
        Boolean contain_common_res;
        CKGenericTemplateModel genericTemplateModel2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strLIZLLL = this.LIZ.LIZLLL();
        String str2 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", strLIZLLL);
        String strShootWay = this.LIZ.shootWay();
        if (strShootWay != null) {
            str2 = strShootWay;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", str2);
        eventMapBuilderNewBuilder.appendParam("event_type", c1877020ypt.LIZ);
        eventMapBuilderNewBuilder.appendParam("invoke_type", c1877020ypt.LIZIZ);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, c1877020ypt.LJJI);
        eventMapBuilderNewBuilder.appendParam("effect_id", LJIIIZ(effect));
        eventMapBuilderNewBuilder.appendParam("prop_id", LJIIIZ(effect));
        eventMapBuilderNewBuilder.appendParam("md5", EffectKt.expectedMd5(effect));
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate == null || (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) == null || (string = Long.valueOf(genericTemplateModel2.getType()).toString()) == null) {
            string = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("template_type", string);
        eventMapBuilderNewBuilder.appendParam("last_template_id", c1877020ypt.LJIIL);
        eventMapBuilderNewBuilder.appendParam("last_effect_id", c1877020ypt.LJIIL);
        eventMapBuilderNewBuilder.appendParam("last_template_type", c1877020ypt.LJIILIIL);
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            str = "preset";
        } else {
            str = "nle";
        }
        eventMapBuilderNewBuilder.appendParam("apply_type", str);
        eventMapBuilderNewBuilder.appendParam("position", c1877020ypt.LJIJJ);
        eventMapBuilderNewBuilder.appendParam("is_image_template", Boolean.valueOf(NoteTemplateExtKt.isNoteTemplate(effect)));
        eventMapBuilderNewBuilder.appendParam("origin_content_type", this.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("video_cnt", ((Number) ((Pair) this.LJI.getValue()).getFirst()).intValue());
        eventMapBuilderNewBuilder.appendParam("pic_cnt", ((Number) ((Pair) this.LJI.getValue()).getSecond()).intValue());
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZIZ(eventMapBuilderNewBuilder, "mv_ability", c1877020ypt.LJJIIJ, new ALambdaS868S0100000_37(c1877020ypt, 519));
        String str3 = c1877020ypt.LJJIFFI;
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("panel_type", str3);
        }
        eventMapBuilderNewBuilder.appendParam("content_source", this.LIZ.LIZIZ());
        GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null && (contain_common_res = genericTemplateModel.getContain_common_res()) != null) {
            iBooleanValue = contain_common_res.booleanValue();
        } else {
            iBooleanValue = -1;
        }
        eventMapBuilderNewBuilder.appendParam("contain_common_res", iBooleanValue);
        eventMapBuilderNewBuilder.appendParam("is_multi_slot_template", c1877020ypt.LJJIJIIJI ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_cutout_template", c1877020ypt.LJJIJIIJIL ? 1 : 0);
        Float f = c1877020ypt.LJJIZ;
        if (f != null) {
            eventMapBuilderNewBuilder.appendParam("fps", Float.valueOf(f.floatValue()));
        }
        eventMapBuilderNewBuilder.appendParam("template_resource_size", c1877020ypt.LJJJIL);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public final void LJIIIIZZ(long j, Map<String, String> bindHolderParams) {
        Intrinsics.checkNotNullParameter(bindHolderParams, "bindHolderParams");
        if (this.LIZLLL == null) {
            return;
        }
        if (this.LIZ.LJ() instanceof CreationData) {
            BaseShortVideoContext baseShortVideoContextLJ = this.LIZ.LJ();
            Intrinsics.checkNotNull(baseShortVideoContextLJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
            if (!CreationReviewerExtKt.z((CreationData) baseShortVideoContextLJ)) {
                return;
            }
        }
        C1876050yoK c1876050yoK = this.LIZLLL;
        if (c1876050yoK != null) {
            c1876050yoK.LJI = j;
        }
        String str = (String) ((LinkedHashMap) this.LJII).get("time_stamp_fetch_recommend_list_data_end");
        String str2 = "0";
        if (str == null) {
            str = "0";
        }
        String str3 = bindHolderParams.get("first_screen_count");
        if (str3 == null) {
            str3 = "0";
        }
        BaseShortVideoContext baseShortVideoContextLJ2 = this.LIZ.LJ();
        if (baseShortVideoContextLJ2 instanceof CreationData) {
            CreationData creationData = (CreationData) baseShortVideoContextLJ2;
            if (CreationReviewerExtKt.z(creationData)) {
                LJIILJJIL(j, bindHolderParams);
                return;
            }
            int iLIZIZ = C0UB7.LIZLLL(creationData).LIZIZ();
            if (C0UB7.LIZIZ(creationData)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("time_stamp_icon_render_position_");
                sb.append(iLIZIZ);
                String strRelease = StringBuilderCache.release(sb);
                Map<String, String> map = this.LJII;
                String str4 = bindHolderParams.get(strRelease);
                if (str4 != null) {
                    str2 = str4;
                }
                map.put("time_stamp_default_list_real_render_end", str2);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("firstRenderCount = ");
                sb2.append(iLIZIZ);
                ToolsLogUtil.i(c1776250wDM, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("defaultListRealRenderEnd = ");
                sb3.append((String) ((LinkedHashMap) this.LJII).get("time_stamp_default_list_real_render_end"));
                ToolsLogUtil.i(c1776250wDM, StringBuilderCache.release(sb3));
                if (!C0UB7.LIZJ(creationData)) {
                    C1876050yoK c1876050yoK2 = this.LIZLLL;
                    if (c1876050yoK2 != null) {
                        String value = GenericTemplateDataSource.Default.getValue();
                        Intrinsics.checkNotNullParameter(value, "<set-?>");
                        c1876050yoK2.LJIIIZ = value;
                    }
                    LJIILJJIL(j, bindHolderParams);
                    return;
                }
            }
            if (C0UB7.LIZJ(creationData)) {
                long j2 = iLIZIZ + 1;
                if (j2 <= Long.parseLong(str3) && Long.parseLong(str) > 0) {
                    C1876050yoK c1876050yoK3 = this.LIZLLL;
                    if (c1876050yoK3 != null) {
                        String value2 = GenericTemplateDataSource.Recommend.getValue();
                        Intrinsics.checkNotNullParameter(value2, "<set-?>");
                        c1876050yoK3.LJIIIZ = value2;
                    }
                    LJIILJJIL(j, bindHolderParams);
                    return;
                }
                if (j2 <= Long.parseLong(str3)) {
                    return;
                }
                C1876050yoK c1876050yoK4 = this.LIZLLL;
                if (c1876050yoK4 != null) {
                    String value3 = GenericTemplateDataSource.Default.getValue();
                    Intrinsics.checkNotNullParameter(value3, "<set-?>");
                    c1876050yoK4.LJIIIZ = value3;
                }
                if (Long.parseLong(str) > 0) {
                    LJIILJJIL(j, bindHolderParams);
                } else {
                    ThreadExtensionKt.postOnUIThread(((long) C0UB7.LIZLLL(creationData).LIZJ()) + 2, new ALambdaS562S0200000_37(this, (EditEffectPanelPerfMonitor) bindHolderParams, (Map<String, String>) NitaOptAB.OPEN_ALL));
                }
            }
        }
    }

    public final void LJIIJ(long j, String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (!z) {
            return;
        }
        C707340Ri5.LJ = j;
        C1876050yoK c1876050yoK = new C1876050yoK(0);
        this.LIZLLL = c1876050yoK;
        String value = OptionEventType.START.getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        c1876050yoK.LIZIZ = value;
        c1876050yoK.LIZLLL = enterMethod;
        c1876050yoK.LIZ = j;
        CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_panel", new ALambdaS900S0100000_16(this, 1188));
    }

    public final void LJJIIZI(long j, Effect effect, boolean z) {
        C1877020ypt c1877020ypt;
        if (effect != null && (c1877020ypt = this.LIZJ.get(LJIIIZ(effect))) != null) {
            c1877020ypt.LJIIJJI = j;
            if (z && c1877020ypt.LJJIJLIJ == -1) {
                Pair pairLIZIZ = C1269660j2H.LIZIZ();
                int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
                int iIntValue2 = ((Number) pairLIZIZ.getSecond()).intValue();
                c1877020ypt.LJJIJLIJ = iIntValue;
                c1877020ypt.LJJIL = iIntValue2;
                c1877020ypt.LJJJ = C1269660j2H.LIZ();
            }
        }
    }

    public final void LJIJ(Effect effect, String str, Map map) {
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        if (effect == null) {
            return;
        }
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        String title = null;
        if (genericTemplate != null) {
            genericTemplateModel = genericTemplate.getGenericTemplateModel();
        } else {
            genericTemplateModel = null;
        }
        long jLJIIL = appGenericTemplateService.LJIIL(genericTemplateModel);
        C1877020ypt c1877020ypt = this.LIZJ.get(LJIIIZ(effect));
        if (c1877020ypt != null) {
            c1877020ypt.LIZ(OptionEventType.SUCCESS.getValue());
            String value = ApplyEndStage.SUCCESS.getValue();
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            c1877020ypt.LIZJ = value;
            c1877020ypt.LJJIFFI = str;
            c1877020ypt.LJJJIL = Long.valueOf(jLJIIL);
            CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_apply", new ALambdaS94S0400000_16(this, (EditEffectPanelPerfMonitor) effect, (Effect) c1877020ypt, (C1877020ypt) map, (Map<String, String>) 51));
            ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("template_id: ");
            sb.append(LJIIIZ(effect));
            sb.append(", template_name: ");
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate2 != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
                title = genericTemplateModel2.getTitle();
            }
            sb.append(title);
            sb.append(", dur_ms = ");
            sb.append(c1877020ypt.LJIIJJI - c1877020ypt.LIZLLL);
            sb.append(", dur_resource_download = ");
            sb.append(c1877020ypt.LJFF - c1877020ypt.LJ);
            sb.append(", dur_before_apply = ");
            sb.append(c1877020ypt.LJII - c1877020ypt.LJFF);
            sb.append(", dur_apply = ");
            sb.append(c1877020ypt.LJIIJJI - c1877020ypt.LJII);
            sb.append(" dur_packs_convert_to_clips = ");
            sb.append(c1877020ypt.LJJIII - c1877020ypt.LJJII);
            ToolsLogUtil.i(genericTemplatePerfOpt, StringBuilderCache.release(sb));
            int i = C1G59.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("模版应用");
            sb2.append(effect.getName());
            sb2.append('_');
            sb2.append(effect.getEffectId());
            C1G5C c1g5cLIZ = C1G59.LIZ(Long.valueOf(c1877020ypt.LIZLLL), "Template", StringBuilderCache.release(sb2));
            if (c1g5cLIZ != null) {
                HashMap map2 = new HashMap();
                map2.put(Scene.SCENE_SERVICE, c1877020ypt.LJJI);
                map2.put("event_type", c1877020ypt.LIZ);
                C1G59.LJIILLIIL(c1g5cLIZ, map2);
                if (c1877020ypt.LJ > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("下载前耗时");
                    sb3.append(effect.getName());
                    sb3.append('_');
                    sb3.append(effect.getName());
                    C1G5C c1g5cLIZIZ = C1G59.LIZIZ("Template", StringBuilderCache.release(sb3), c1g5cLIZ, c1877020ypt.LIZLLL);
                    if (c1g5cLIZIZ != null) {
                        C1G59.LJIIJ(c1g5cLIZIZ, Long.valueOf(c1877020ypt.LJ));
                    }
                }
                if (c1877020ypt.LJFF > 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("下载资源包耗时");
                    sb4.append(effect.getName());
                    sb4.append('_');
                    sb4.append(effect.getName());
                    C1G5C c1g5cLIZIZ2 = C1G59.LIZIZ("Template", StringBuilderCache.release(sb4), c1g5cLIZ, c1877020ypt.LJ);
                    if (c1g5cLIZIZ2 != null) {
                        C1G59.LJIIJ(c1g5cLIZIZ2, Long.valueOf(c1877020ypt.LJFF));
                    }
                }
                if (c1877020ypt.LJII > 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("应用前耗时");
                    sb5.append(effect.getName());
                    sb5.append('_');
                    sb5.append(effect.getName());
                    C1G5C c1g5cLIZIZ3 = C1G59.LIZIZ("Template", StringBuilderCache.release(sb5), c1g5cLIZ, c1877020ypt.LJFF);
                    if (c1g5cLIZIZ3 != null) {
                        C1G59.LJIIJ(c1g5cLIZIZ3, Long.valueOf(c1877020ypt.LJII));
                    }
                }
                if (c1877020ypt.LJIIIIZZ > 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("preset应用耗时");
                    sb6.append(effect.getName());
                    sb6.append('_');
                    sb6.append(effect.getName());
                    C1G5C c1g5cLIZIZ4 = C1G59.LIZIZ("Template", StringBuilderCache.release(sb6), c1g5cLIZ, c1877020ypt.LJII);
                    if (c1g5cLIZIZ4 != null) {
                        C1G59.LJIIJ(c1g5cLIZIZ4, Long.valueOf(c1877020ypt.LJIIIIZZ));
                    }
                }
                if (c1877020ypt.LJIIJ > 0) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("commit耗时");
                    sb7.append(effect.getName());
                    sb7.append('_');
                    sb7.append(effect.getName());
                    C1G5C c1g5cLIZIZ5 = C1G59.LIZIZ("Template", StringBuilderCache.release(sb7), c1g5cLIZ, c1877020ypt.LJIIJ);
                    if (c1g5cLIZIZ5 != null) {
                        C1G59.LJIIJ(c1g5cLIZIZ5, Long.valueOf(c1877020ypt.LJIIJJI));
                    }
                }
                C1G59.LJIIJ(c1g5cLIZ, Long.valueOf(c1877020ypt.LJIIJJI));
            }
        }
        LJII(effect);
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, String str, Object obj, Function0 function0) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            eventMapBuilder.appendParam(str, obj);
        }
    }

    public final void LJIIJJI(int i, long j, String endStage, String str) {
        Intrinsics.checkNotNullParameter(endStage, "endStage");
        C1876050yoK c1876050yoK = this.LIZLLL;
        if (c1876050yoK == null || c1876050yoK.LJFF.length() > 0) {
            return;
        }
        String value = OptionEventType.CANCEL.getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        c1876050yoK.LIZIZ = value;
        c1876050yoK.LJFF = endStage;
        CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_panel", new ALambdaS6S1101100_16(this, j, i, str, 1));
    }

    public final void LJIIL(int i, long j, String endStage, String str) {
        Intrinsics.checkNotNullParameter(endStage, "endStage");
        C1876050yoK c1876050yoK = this.LIZLLL;
        if (c1876050yoK == null || c1876050yoK.LJFF.length() > 0) {
            return;
        }
        if (c1876050yoK.LJI > 0) {
            String value = GenericTemplateDataSource.Default.getValue();
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            c1876050yoK.LJIIIZ = value;
        } else {
            String value2 = OptionEventType.FAILED.getValue();
            Intrinsics.checkNotNullParameter(value2, "<set-?>");
            c1876050yoK.LIZIZ = value2;
            c1876050yoK.LJFF = endStage;
            CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_panel", new ALambdaS6S1101100_16(this, j, i, str, 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.app.event.EventMapBuilder LJI(com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor r29, java.lang.Integer r30, java.lang.String r31, int r32) {
        /*
            Method dump skipped, instructions count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor.LJI(com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor, java.lang.Integer, java.lang.String, int):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0314  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.app.event.EventMapBuilder LIZLLL(com.ss.android.ugc.effectmanager.effect.model.Effect r13, X.C1877020ypt r14, java.lang.Integer r15, java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor.LIZLLL(com.ss.android.ugc.effectmanager.effect.model.Effect, X.0ypt, java.lang.Integer, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    public final void LJIJJ(Effect effect, long j, Integer num, String str, String str2, boolean z) {
        String str3;
        if (effect == null) {
            return;
        }
        C1877020ypt c1877020ypt = this.LIZJ.get(LJIIIZ(effect));
        if (c1877020ypt != null) {
            c1877020ypt.LJFF = j;
            c1877020ypt.LIZ(OptionEventType.CANCEL.getValue());
            String value = ApplyEndStage.DOWNLOAD.getValue();
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            c1877020ypt.LIZJ = value;
            if (z) {
                str3 = "main_panel";
            } else {
                str3 = "slide_bar";
            }
            c1877020ypt.LJJIFFI = str3;
            CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_apply", new ALambdaS8S2400000_16(this, effect, c1877020ypt, num, str, str2, 3));
            int i = C1G59.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("模版应用");
            sb.append(effect.getName());
            sb.append('_');
            sb.append(effect.getEffectId());
            C1G5C c1g5cLIZ = C1G59.LIZ(Long.valueOf(c1877020ypt.LIZLLL), "Template", StringBuilderCache.release(sb));
            if (c1g5cLIZ != null) {
                HashMap map = new HashMap();
                map.put("dur_ms", String.valueOf(c1877020ypt.LJIIJJI - c1877020ypt.LIZLLL));
                map.put("dur_resource_download", String.valueOf(c1877020ypt.LJFF - c1877020ypt.LJ));
                map.put("dur_before_apply", String.valueOf(c1877020ypt.LJII - c1877020ypt.LJFF));
                map.put("dur_apply", String.valueOf(c1877020ypt.LJIIJJI - c1877020ypt.LJII));
                map.put(Scene.SCENE_SERVICE, c1877020ypt.LJJI);
                map.put("event_type", c1877020ypt.LIZ);
                C1G59.LJIILLIIL(c1g5cLIZ, map);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("下载资源包");
                sb2.append(effect.getName());
                sb2.append('_');
                sb2.append(effect.getName());
                C1G5C c1g5cLIZIZ = C1G59.LIZIZ("Template", StringBuilderCache.release(sb2), c1g5cLIZ, c1877020ypt.LJ);
                if (c1g5cLIZIZ != null) {
                    C1G59.LJIIJ(c1g5cLIZIZ, Long.valueOf(c1877020ypt.LJFF));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("应用前耗时");
                sb3.append(effect.getName());
                sb3.append('_');
                sb3.append(effect.getName());
                C1G5C c1g5cLIZIZ2 = C1G59.LIZIZ("Template", StringBuilderCache.release(sb3), c1g5cLIZ, c1877020ypt.LJFF);
                if (c1g5cLIZIZ2 != null) {
                    C1G59.LJIIJ(c1g5cLIZIZ2, Long.valueOf(c1877020ypt.LJII));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("应用耗时");
                sb4.append(effect.getName());
                sb4.append('_');
                sb4.append(effect.getName());
                C1G5C c1g5cLIZIZ3 = C1G59.LIZIZ("Template", StringBuilderCache.release(sb4), c1g5cLIZ, c1877020ypt.LJII);
                if (c1g5cLIZIZ3 != null) {
                    C1G59.LJIIJ(c1g5cLIZIZ3, Long.valueOf(c1877020ypt.LJIIJJI));
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("error_code: ");
                sb5.append(num);
                sb5.append(" , error_msg: ");
                sb5.append(str);
                C1G59.LJIIJJI(c1g5cLIZ, StringBuilderCache.release(sb5), null);
            }
        }
        LJII(effect);
    }

    public static void LJIILL(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, Effect effect, long j, Integer num, String str, String str2, int i) {
        String str3;
        String str4 = str2;
        if ((i & 16) != 0) {
            str4 = null;
        }
        if (effect == null) {
            editEffectPanelPerfMonitor.getClass();
            return;
        }
        C1877020ypt c1877020ypt = editEffectPanelPerfMonitor.LIZJ.get(LJIIIZ(effect));
        if (c1877020ypt != null) {
            c1877020ypt.LJIIIIZZ = j;
            c1877020ypt.LIZ(OptionEventType.FAILED.getValue());
            String value = ApplyEndStage.APPLY.getValue();
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            c1877020ypt.LIZJ = value;
            c1877020ypt.LJJIFFI = null;
            CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_apply", new ALambdaS8S2400000_16(editEffectPanelPerfMonitor, effect, c1877020ypt, num, str, str4, 2));
            int i2 = C1G59.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("模版应用");
            sb.append(effect.getName());
            sb.append('_');
            sb.append(effect.getEffectId());
            C1G5C c1g5cLIZ = C1G59.LIZ(Long.valueOf(c1877020ypt.LIZLLL), "Template", StringBuilderCache.release(sb));
            if (c1g5cLIZ != null) {
                HashMap map = new HashMap();
                map.put("dur_ms", String.valueOf(c1877020ypt.LJIIJJI - c1877020ypt.LIZLLL));
                map.put("dur_resource_download", String.valueOf(c1877020ypt.LJFF - c1877020ypt.LJ));
                map.put("dur_before_apply", String.valueOf(c1877020ypt.LJII - c1877020ypt.LJFF));
                map.put("dur_apply", String.valueOf(c1877020ypt.LJIIJJI - c1877020ypt.LJII));
                map.put(Scene.SCENE_SERVICE, c1877020ypt.LJJI);
                map.put("event_type", c1877020ypt.LIZ);
                map.put("error_code", String.valueOf(num));
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                map.put("error_msg", str3);
                C1G59.LJIILLIIL(c1g5cLIZ, map);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("下载资源包");
                sb2.append(effect.getName());
                sb2.append('_');
                sb2.append(effect.getName());
                C1G5C c1g5cLIZIZ = C1G59.LIZIZ("Template", StringBuilderCache.release(sb2), c1g5cLIZ, c1877020ypt.LJ);
                if (c1g5cLIZIZ != null) {
                    C1G59.LJIIJ(c1g5cLIZIZ, Long.valueOf(c1877020ypt.LJFF));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("应用前耗时");
                sb3.append(effect.getName());
                sb3.append('_');
                sb3.append(effect.getName());
                C1G5C c1g5cLIZIZ2 = C1G59.LIZIZ("Template", StringBuilderCache.release(sb3), c1g5cLIZ, c1877020ypt.LJFF);
                if (c1g5cLIZIZ2 != null) {
                    C1G59.LJIIJ(c1g5cLIZIZ2, Long.valueOf(c1877020ypt.LJII));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("应用耗时");
                sb4.append(effect.getName());
                sb4.append('_');
                sb4.append(effect.getName());
                C1G5C c1g5cLIZIZ3 = C1G59.LIZIZ("Template", StringBuilderCache.release(sb4), c1g5cLIZ, c1877020ypt.LJII);
                if (c1g5cLIZIZ3 != null) {
                    C1G59.LJIIJ(c1g5cLIZIZ3, Long.valueOf(c1877020ypt.LJIIJJI));
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("error_code: ");
                sb5.append(num);
                sb5.append(" , error_msg: ");
                sb5.append(str);
                C1G59.LJIIJJI(c1g5cLIZ, StringBuilderCache.release(sb5), null);
            }
        }
        editEffectPanelPerfMonitor.LJII(effect);
    }

    public static void LJIL(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, Effect effect, long j, Integer num, String str, Boolean bool, Map map, int i) {
        String str2;
        String str3;
        Map map2 = map;
        Boolean bool2 = bool;
        if ((i & 16) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i & 32) != 0) {
            map2 = null;
        }
        if (effect == null) {
            editEffectPanelPerfMonitor.getClass();
            return;
        }
        C1877020ypt c1877020ypt = editEffectPanelPerfMonitor.LIZJ.get(LJIIIZ(effect));
        if (c1877020ypt != null) {
            c1877020ypt.LJFF = j;
            c1877020ypt.LIZ(OptionEventType.FAILED.getValue());
            String value = ApplyEndStage.DOWNLOAD.getValue();
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            c1877020ypt.LIZJ = value;
            if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                str2 = "main_panel";
            } else {
                str2 = "slide_bar";
            }
            c1877020ypt.LJJIFFI = str2;
            CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_apply", new ALambdaS8S1500000_16(editEffectPanelPerfMonitor, (EditEffectPanelPerfMonitor) effect, (Effect) c1877020ypt, (C1877020ypt) num, (Integer) str, (String) map2, (Map<String, String>) 3));
            int i2 = C1G59.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("模版应用");
            sb.append(effect.getName());
            sb.append('_');
            sb.append(effect.getEffectId());
            C1G5C c1g5cLIZ = C1G59.LIZ(Long.valueOf(c1877020ypt.LIZLLL), "Template", StringBuilderCache.release(sb));
            if (c1g5cLIZ != null) {
                HashMap map3 = new HashMap();
                map3.put("dur_ms", String.valueOf(c1877020ypt.LJIIJJI - c1877020ypt.LIZLLL));
                map3.put("dur_resource_download", String.valueOf(c1877020ypt.LJFF - c1877020ypt.LJ));
                map3.put("dur_before_apply", String.valueOf(c1877020ypt.LJII - c1877020ypt.LJFF));
                map3.put("dur_apply", String.valueOf(c1877020ypt.LJIIJJI - c1877020ypt.LJII));
                map3.put(Scene.SCENE_SERVICE, c1877020ypt.LJJI);
                map3.put("event_type", c1877020ypt.LIZ);
                map3.put("error_code", String.valueOf(num));
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                map3.put("error_msg", str3);
                C1G59.LJIILLIIL(c1g5cLIZ, map3);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("下载资源包");
                sb2.append(effect.getName());
                sb2.append('_');
                sb2.append(effect.getName());
                C1G5C c1g5cLIZIZ = C1G59.LIZIZ("Template", StringBuilderCache.release(sb2), c1g5cLIZ, c1877020ypt.LJ);
                if (c1g5cLIZIZ != null) {
                    C1G59.LJIIJ(c1g5cLIZIZ, Long.valueOf(c1877020ypt.LJFF));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("error_code: ");
                sb3.append(num);
                sb3.append(" , error_msg: ");
                sb3.append(str);
                C1G59.LJIIJJI(c1g5cLIZ, StringBuilderCache.release(sb3), null);
            }
        }
        editEffectPanelPerfMonitor.LJII(effect);
    }

    public final void LJIILLIIL(Effect effect, long j, ApplyEffectConfig config, Effect effect2, boolean z, String str, String str2, Float f, String str3) {
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        List<PixelRequireMaterial> listLJIILL;
        String effectId;
        String string;
        CKGenericTemplateModel genericTemplateModel2;
        CKGenericTemplateModel genericTemplateModel3;
        String str4 = str;
        Float f2 = f;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(config, "config");
        String strLJIIIZ = LJIIIZ(effect);
        Effect effect3 = this.LJ;
        if (effect3 != null && this.LIZJ.get(LJIIIZ(effect3)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String tabType = config.getTabType();
            C1877020ypt c1877020ypt = this.LIZJ.get(LJIIIZ(effect3));
            if (c1877020ypt != null) {
                c1877020ypt.LJIIIIZZ = jCurrentTimeMillis;
                c1877020ypt.LIZ(OptionEventType.CANCEL.getValue());
                String value = ApplyEndStage.APPLY.getValue();
                Intrinsics.checkNotNullParameter(value, "<set-?>");
                c1877020ypt.LIZJ = value;
                c1877020ypt.LJJIFFI = tabType;
                c1877020ypt.LJJIZ = null;
                c1877020ypt.LJIIJJI = jCurrentTimeMillis;
                CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_apply", new ALambdaS48S1300000_16(this, effect3, c1877020ypt, "click_next", 6));
            }
            LJII(effect3);
            f2 = null;
        }
        boolean z2 = false;
        if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
            this.LJ = effect;
            if (this.LIZJ.get(strLJIIIZ) != null) {
                this.LIZJ.remove(strLJIIIZ);
            }
            ConcurrentHashMap<String, C1877020ypt> concurrentHashMap = this.LIZJ;
            C1877020ypt c1877020ypt2 = new C1877020ypt(null);
            OptionEventType optionEventType = OptionEventType.START;
            c1877020ypt2.LIZ(optionEventType.getValue());
            concurrentHashMap.put(strLJIIIZ, c1877020ypt2);
            if (effect2 != null) {
                GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect2);
                if (genericTemplate2 == null || (genericTemplateModel3 = genericTemplate2.getGenericTemplateModel()) == null || (effectId = genericTemplateModel3.getTemplate_id()) == null) {
                    effectId = effect2.getEffectId();
                }
                GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect2);
                if (genericTemplate3 == null || (genericTemplateModel2 = genericTemplate3.getGenericTemplateModel()) == null || (string = Long.valueOf(genericTemplateModel2.getType()).toString()) == null) {
                    string = null;
                }
                C1877020ypt c1877020ypt3 = this.LIZJ.get(strLJIIIZ);
                if (c1877020ypt3 != null) {
                    c1877020ypt3.LJIIL = effectId;
                }
                C1877020ypt c1877020ypt4 = this.LIZJ.get(strLJIIIZ);
                if (c1877020ypt4 != null) {
                    c1877020ypt4.LJIILIIL = string;
                }
            }
            C1877020ypt c1877020ypt5 = this.LIZJ.get(strLJIIIZ);
            if (c1877020ypt5 != null) {
                c1877020ypt5.LIZ(optionEventType.getValue());
                String str5 = config.LIZIZ;
                if (((List) this.LJIILLIIL.getValue()).contains(str5)) {
                    str5 = "auto_open_apply";
                }
                Intrinsics.checkNotNullParameter(str5, "<set-?>");
                c1877020ypt5.LIZIZ = str5;
                c1877020ypt5.LJIJJLI = config.getScrollDuration();
                c1877020ypt5.LJIL = config.getContinuousApplyCount();
                c1877020ypt5.LJIJJ = config.getPosition();
                c1877020ypt5.LJIJI = z ? 1 : 0;
                c1877020ypt5.LIZLLL = j;
                if (str4 == null) {
                    if (this.LIZIZ) {
                        boolean zLJFF = this.LIZ.LJFF();
                        boolean zLJJ = this.LIZ.LJJ();
                        if (zLJFF) {
                            str4 = "single_image_preset";
                        } else if (zLJJ) {
                            str4 = "multi_materials_preset";
                        } else {
                            str4 = "mix_sort_twice_recommend_mix_sort";
                        }
                    } else {
                        str4 = "effect_nle";
                    }
                }
                c1877020ypt5.LJJI = str4;
                if (StringExtKt.isNotNullOrEmpty(str2)) {
                    c1877020ypt5.LJJIIJ = str2;
                }
                c1877020ypt5.LJJIFFI = config.getTabType();
                c1877020ypt5.LJJIJIIJI = C0U81.LIZLLL(effect);
                GenericTemplate genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect);
                if (genericTemplate4 != null && GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate4) && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(genericTemplate4)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (listLJIILL = ExtensionKt.LJIILL(genericTemplateModel)) != null && !listLJIILL.isEmpty() && (!(listLJIILL instanceof Collection) || !listLJIILL.isEmpty())) {
                    Iterator<PixelRequireMaterial> it = listLJIILL.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        PixelRequireMaterial next = it.next();
                        if (next.getPrepare() && next.isKoutu()) {
                            z2 = true;
                            break;
                        }
                    }
                }
                c1877020ypt5.LJJIJIIJIL = z2;
                c1877020ypt5.LJJIZ = f2;
                CreativeMonitorExperiment.LJII("tools_perf_edit_generic_template_apply", new ALambdaS48S1300000_16(this, effect, c1877020ypt5, str3, 7));
            }
        }
    }
}
