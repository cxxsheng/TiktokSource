package com.ss.android.ugc.aweme.tools.infini.effect.panel.mob;

import X.C0RYS;
import X.C0T61;
import X.C0UCW;
import X.C432840GrP;
import X.C526220Kdd;
import X.C692320Qyx;
import X.C699770RQe;
import X.C757910ThS;
import X.C759160TjT;
import X.C765280TtL;
import X.InterfaceC703200RbP;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.mob.InfiniPageMobParamsDelegate;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS27S2200000_36;
import kotlin.jvm.internal.ALambdaS29S1400000_36;
import kotlin.jvm.internal.ALambdaS60S0210000_36;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public class GenericEffectPanelMobHelper implements IGenericEffectViewMob {
    public final CreationData a;
    public final IGenericEffectDataManager b;
    public final C0RYS c;
    public final String d;
    public final InfiniPageMobParamsDelegate e;
    public final Map<String, HashSet<String>> f;
    public final ExecutorService g;
    public final boolean h;

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZIZ(int i, long j) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJ(long j, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIJJI(int i, int i2, String categoryKey, List list) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob
    public final void LJIIL() {
    }

    public void LJIILJJIL(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final InterfaceC703200RbP LIZLLL() {
        return C699770RQe.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob, com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public void mobTabClick(String categoryKey, String str) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        CreativeMonitorExperiment.LJII("click_prop_tab", new ALambdaS161S1100000_36(this, str, 23));
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZ(boolean z, Pair<String, String>... extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair<String, String> pair : extras) {
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        CreativeMonitorExperiment.LJII("tools_perf_panel_edit_generic_first_screen", new ALambdaS60S0210000_36((Map) linkedHashMap, (Map<String, String>) this, (GenericEffectPanelMobHelper) z, true));
    }

    public final void LJIILIIL(Effect effect, Map<String, String> map) {
        String effectId;
        CKGenericTemplateModel genericTemplateModel;
        C0RYS c0rys = this.c;
        if (c0rys != null) {
            if (GenericTemplateExtKt.isGenericTemplate(effect)) {
                GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
                if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                    effectId = "";
                }
            } else {
                effectId = effect.getEffectId();
            }
            map.put("prop_type", C757910ThS.LIZ(c0rys, effectId, C765280TtL.LIZIZ(effect), null));
        }
    }

    public final Map<String, String> LJIILL(Effect effect, String enterMethod) {
        Object obj;
        String effectId;
        Boolean boolIsPortrait;
        CKGenericTemplateModel genericTemplateModel;
        Map<String, Object> business_data;
        Object obj2;
        CKGenericTemplateModel genericTemplateModel2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "video_edit_page");
        linkedHashMap.put("creation_id", this.e.LIZLLL());
        linkedHashMap.put("shoot_way", this.e.shootWay());
        String strLJIL = this.e.LJIL();
        String str = "";
        if (strLJIL == null) {
            strLJIL = "";
        }
        linkedHashMap.put("draft_id", strLJIL);
        String strContentType = this.e.contentType();
        if (strContentType == null) {
            strContentType = "";
        }
        linkedHashMap.put("content_type", strContentType);
        linkedHashMap.put("content_source", this.e.LIZIZ());
        linkedHashMap.put("enter_method", enterMethod);
        boolean zLJIIZILJ = this.e.LJIIZILJ();
        String str2 = ProfileManager.VERSION;
        if (!zLJIIZILJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_aigc_edit", obj);
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate == null || (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel2.getTemplate_id()) == null) {
                effectId = "";
            }
        } else {
            effectId = effect.getEffectId();
        }
        linkedHashMap.put("prop_id", effectId);
        String parentId = effect.getParentId();
        if (parentId != null) {
            linkedHashMap.put("parent_pop_id", parentId);
        }
        TuplesKt.to("prop_index", effect.getGradeKey());
        String effect_source_id = effect.getEffect_source_id();
        if (effect_source_id == null) {
            effect_source_id = "";
        }
        linkedHashMap.put("template_prop_id", effect_source_id);
        CreationData creationData = this.e.LIZ;
        if (creationData != null) {
            linkedHashMap.put("is_multi_content", String.valueOf(MobUtilsKt.LJJJJLI(creationData)));
        }
        String strLJIIIIZZ = this.e.LJIIIIZZ();
        if (strLJIIIIZZ != null) {
            str = strLJIIIIZZ;
        }
        linkedHashMap.put("shoot_enter_from", str);
        if (effect instanceof GenericTemplate) {
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null && (business_data = genericTemplateModel.getBusiness_data()) != null && (obj2 = business_data.get("provider")) != null) {
                linkedHashMap.put("effect_provider", obj2.toString());
            }
        } else {
            linkedHashMap.put("effect_provider", String.valueOf(effect.getProvider()));
        }
        MvMobModel mvMobModelLJIILL = this.e.LJIILL();
        if (mvMobModelLJIILL != null && (boolIsPortrait = mvMobModelLJIILL.isPortrait()) != null) {
            if (boolIsPortrait.booleanValue()) {
                str2 = "0";
            }
            linkedHashMap.put("is_non_portrait", str2);
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIIZ(Effect effect, String str, String str2) {
        IGenericEffectViewMob.DefaultImpls.mobPropCancel(this, str, effect, str2);
    }

    public /* synthetic */ GenericEffectPanelMobHelper(CreationData creationData, IGenericEffectDataManager iGenericEffectDataManager, C0RYS c0rys) {
        this(creationData, iGenericEffectDataManager, c0rys, "");
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob, com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void mobPropPanelShow(String panelType, String enterMethod, Boolean bool) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("prop_panel_show", new ALambdaS27S2200000_36(this, panelType, enterMethod, bool, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4  */
    @Override // com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.util.List<? extends com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel> r27, java.util.List<java.lang.String> r28, java.util.List<java.lang.Integer> r29) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper.LJI(java.util.List, java.util.List, java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIIIZZ(String str, List list, List list2, List list3) {
        IGenericEffectViewMob.DefaultImpls.mobPropSkip(this, list, list2, list3, str);
    }

    public GenericEffectPanelMobHelper(CreationData model, IGenericEffectDataManager genericEffectDataManager, C0RYS c0rys, String scene) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(genericEffectDataManager, "genericEffectDataManager");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = model;
        this.b = genericEffectDataManager;
        this.c = c0rys;
        this.d = scene;
        this.e = new InfiniPageMobParamsDelegate(model, null);
        this.f = new LinkedHashMap();
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "generic_effect_panel_mob";
        this.g = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        this.h = C0UCW.LIZJ(scene);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    @Override // com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final int r11, final android.os.Bundle r12, final java.lang.String r13, kotlin.jvm.functions.Function1 r14) {
        /*
            r10 = this;
            java.lang.String r0 = "effectProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r4 = r10
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r0 = r4.f
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r6 = r13
            java.lang.Object r2 = r0.get(r6)
            java.util.HashSet r2 = (java.util.HashSet) r2
            if (r2 != 0) goto L1d
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.Map<java.lang.String, java.util.HashSet<java.lang.String>> r0 = r4.f
            r0.put(r6, r2)
        L1d:
            r7 = r11
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.lang.Object r0 = r14.invoke(r0)
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = (com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel) r0
            if (r0 == 0) goto L8c
            com.ss.android.ugc.effectmanager.effect.model.Effect r5 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getEffect(r0)
            if (r5 == 0) goto L8c
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r4.b
            java.util.Map r0 = r0.getSubTitleIndexList()
            java.lang.Object r1 = r0.get(r6)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L8f
            int r0 = r1.size()
            java.util.ListIterator r3 = r1.listIterator(r0)
        L46:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L8d
            java.lang.Object r1 = r3.previous()
            r0 = r1
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r7 <= r0) goto L46
        L59:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L8f
            int r8 = r1.intValue()
        L61:
            java.lang.String r0 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getModelId(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8c
            java.lang.String r0 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getModelId(r5)
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L8c
            com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper$mobPositionedShow$mobPropShow$1 r3 = new com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper$mobPositionedShow$mobPropShow$1
            r9 = r12
            r3.<init>()
            java.util.concurrent.ExecutorService r1 = r4.g
            X.0JcA r0 = new X.0JcA
            r0.<init>()
            r1.submit(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getModelId(r5)
            r2.add(r0)
        L8c:
            return
        L8d:
            r1 = 0
            goto L59
        L8f:
            r8 = 0
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper.LJII(int, android.os.Bundle, java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.effectmanager.effect.model.Effect r9, boolean r10, boolean r11, java.lang.String r12, kotlin.Pair<java.lang.String, java.lang.String>... r13) {
        /*
            r8 = this;
            java.lang.String r0 = "effect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.isGenericTemplate(r9)
            r4 = 0
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r9)
            r3 = 1
            if (r0 == 0) goto L31
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto L31
            long r0 = r0.getType()
            int r2 = (int) r0
            com.ss.android.ugc.aweme.sticker.util.GenericTemplateType r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateType.LokiEffect
            int r0 = r0.getIndex()
            if (r2 != r0) goto L31
        L30:
            r3 = 0
        L31:
            if (r10 == 0) goto Lbd
            if (r3 == 0) goto Lb9
            java.lang.String r3 = "favourite_mv"
        L37:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "video_edit_page"
            r2.put(r1, r0)
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r1 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r9)
            java.lang.String r7 = "prop_id"
            if (r1 == 0) goto Lb1
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r1.getGenericTemplateModel()
            if (r0 == 0) goto L57
            java.lang.String r6 = r0.getTemplate_id()
            if (r6 != 0) goto L59
        L57:
            java.lang.String r6 = ""
        L59:
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r1.getGenericTemplateModel()
            if (r0 == 0) goto Laf
            long r0 = r0.getType()
            int r5 = (int) r0
        L64:
            com.ss.android.ugc.aweme.sticker.util.GenericTemplateType r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateType.LokiEffect
            int r0 = r0.getIndex()
            if (r5 != r0) goto L89
            r2.put(r7, r6)
        L6f:
            java.lang.String r1 = "tab_type"
            java.lang.String r0 = "main_panel"
            r2.put(r1, r0)
            int r5 = r13.length
        L77:
            if (r4 >= r5) goto Lc7
            r0 = r13[r4]
            java.lang.Object r1 = r0.getFirst()
            java.lang.Object r0 = r0.getSecond()
            r2.put(r1, r0)
            int r4 = r4 + 1
            goto L77
        L89:
            java.lang.String r0 = "mv_id"
            r2.put(r0, r6)
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r9)
            if (r0 == 0) goto Lac
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto Lac
            long r0 = r0.getSub_type()
        L9e:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.LIZJ(r5, r0)
            java.lang.String r0 = "mv_type"
            r2.put(r0, r1)
            goto L6f
        Lac:
            r0 = 0
            goto L9e
        Laf:
            r5 = -1
            goto L64
        Lb1:
            java.lang.String r0 = r9.getEffectId()
            r2.put(r7, r0)
            goto L6f
        Lb9:
            java.lang.String r3 = "prop_save"
            goto L37
        Lbd:
            if (r3 == 0) goto Lc3
            java.lang.String r3 = "cancel_favourite_mv"
            goto L37
        Lc3:
            java.lang.String r3 = "cancel_prop_save"
            goto L37
        Lc7:
            kotlin.jvm.internal.ALambdaS509S0200000_36 r1 = new kotlin.jvm.internal.ALambdaS509S0200000_36
            r0 = 96
            r1.<init>(r2, r8, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper.LJFF(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, boolean, java.lang.String, kotlin.Pair[]):void");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZJ(Effect effect, String str, String enterMethod, int i, String tabType, Bundle bundle) {
        String str2;
        String string;
        boolean z;
        String strRelease;
        String str3;
        String str4;
        String recId;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Map<String, String> mapLJIILL = LJIILL(effect, enterMethod);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        mapLJIILL.put("tab_name", str2);
        if (GenericTemplateExtKt.isTemplateTypeOfGeneric(effect)) {
            LJIILLIIL("show_mv_template", effect, i, str, mapLJIILL, bundle);
            return;
        }
        boolean zLJJIFFI = this.e.LJJIFFI(effect);
        boolean zLJIJI = this.e.LJIJI(effect);
        String strShootWay = this.e.shootWay();
        if (bundle != null) {
            string = bundle.getString("search_method");
        } else {
            string = null;
        }
        if (zLJIJI) {
            if (TextUtils.equals(strShootWay, "direct_shoot") && !TextUtils.isEmpty(this.e.LJJIII())) {
                strRelease = "编辑页_prop_plus_icon";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("编辑页_");
                sb.append(strShootWay);
                strRelease = StringBuilderCache.release(sb);
            }
            if (!zLJJIFFI) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("_user_select");
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            if (string != null && string.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("编辑页_prop_panel_面板_");
                sb3.append(string);
                strRelease = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("编辑页_prop_panel_面板_");
                sb4.append(str);
                strRelease = StringBuilderCache.release(sb4);
            }
        }
        mapLJIILL.put("prop_selected_from", strRelease);
        String str5 = "0";
        if (!zLJIJI) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        mapLJIILL.put("is_self_sufficient", str3);
        if (!zLJJIFFI) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        mapLJIILL.put("is_default_prop", str4);
        mapLJIILL.put("prop_content_type", "prop");
        mapLJIILL.put("panel_type", "main_panel");
        this.e.getClass();
        if (C759160TjT.LIZLLL(Boolean.FALSE)) {
            mapLJIILL.put("after_search", ProfileManager.VERSION);
        }
        mapLJIILL.put("impr_position", String.valueOf(i));
        mapLJIILL.put("prop_rec_id", "0");
        if (!(effect instanceof ImageEffect)) {
            if (GenericTemplateExtKt.isGenericTemplate(effect)) {
                str5 = recId;
                mapLJIILL.put("prop_req_id", str5);
            } else {
                str5 = recId;
                mapLJIILL.put("prop_req_id", str5);
            }
        }
        mapLJIILL.put("tab_type", tabType);
        if (C692320Qyx.LIZ()) {
            mapLJIILL.put("is_teen_mode", ProfileManager.VERSION);
        }
        LJIILIIL(effect, mapLJIILL);
        CreativeMonitorExperiment.LJFF("prop_show", C0T61.LIZLLL(this.e), new ALambdaS259S0300000_36((Map) mapLJIILL, (Map<String, String>) this, (GenericEffectPanelMobHelper) effect, (Effect) 22));
    }

    public final void LJIILLIIL(String str, Effect effect, int i, String str2, Map<String, String> map, Bundle bundle) {
        String string;
        String template_id;
        String loki_id;
        String strRelease;
        String req_id;
        String strLIZJ;
        CKGenericTemplateModel genericTemplateModel;
        String string2;
        String strValueOf;
        CKGenericTemplateModel genericTemplateModel2;
        long sub_type;
        CKGenericTemplateModel genericTemplateModel3;
        CKGenericTemplateModel genericTemplateModel4;
        CKGenericTemplateModel genericTemplateModel5;
        CKGenericTemplateModel genericTemplateModel6;
        String template_id2 = null;
        if (bundle != null) {
            string = bundle.getString("search_method");
        } else {
            string = null;
        }
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        String str3 = "";
        if (genericTemplate == null || (genericTemplateModel6 = genericTemplate.getGenericTemplateModel()) == null || (template_id = genericTemplateModel6.getTemplate_id()) == null) {
            template_id = "";
        }
        map.put("mv_id", template_id);
        GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate2 == null || (genericTemplateModel5 = genericTemplate2.getGenericTemplateModel()) == null || (loki_id = genericTemplateModel5.getLoki_id()) == null) {
            loki_id = "";
        }
        map.put("mv_loki_id", loki_id);
        map.put("mv_index", String.valueOf(i));
        MvMobModel mvMobModelLJIILL = this.e.LJIILL();
        if (mvMobModelLJIILL != null && mvMobModelLJIILL.isInsertMV((String) ((LinkedHashMap) map).get("mv_id"))) {
            MvMobModel mvMobModelLJIILL2 = this.e.LJIILL();
            if (mvMobModelLJIILL2 == null || (strRelease = mvMobModelLJIILL2.getFromMvSource()) == null) {
                strRelease = "";
            }
        } else if (string != null && string.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slide_bar_mv_");
            sb.append(string);
            strRelease = StringBuilderCache.release(sb);
        } else if (str2 != null && str2.length() != 0) {
            if (this.h) {
                strRelease = C0UCW.LIZIZ(this.a, str2);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("slide_bar_main_panel_");
                sb2.append(str2);
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            strRelease = "main_panel";
        }
        map.put("mv_source", strRelease);
        GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate3 == null || (genericTemplateModel4 = genericTemplate3.getGenericTemplateModel()) == null || (req_id = genericTemplateModel4.getReq_id()) == null) {
            req_id = "0";
        }
        map.put("mv_request_id", req_id);
        CreationData creationData = this.e.LIZ;
        if (creationData != null) {
            map.put("is_multi_content", String.valueOf(MobUtilsKt.LJJJJLI(creationData)));
        }
        map.put("content_source", this.e.LIZIZ());
        GenericTemplate genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate4 == null || (genericTemplateModel2 = genericTemplate4.getGenericTemplateModel()) == null) {
            strLIZJ = "";
        } else {
            int type = (int) genericTemplateModel2.getType();
            GenericTemplate genericTemplate5 = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate5 != null && (genericTemplateModel3 = genericTemplate5.getGenericTemplateModel()) != null) {
                sub_type = genericTemplateModel3.getSub_type();
            } else {
                sub_type = 0;
            }
            strLIZJ = GenericTemplateExtKt.LIZJ(type, Long.valueOf(sub_type));
        }
        map.put("mv_type", strLIZJ);
        CreationData creationData2 = this.e.LIZ;
        if (creationData2 != null && (strValueOf = String.valueOf(MobUtilsKt.LJJJJLI(creationData2))) != null) {
            str3 = strValueOf;
        }
        map.put("is_multi_content", str3);
        map.put("pic_cnt", String.valueOf(this.e.LIZJ().getSecond()));
        map.put("video_cnt", String.valueOf(this.e.LIZJ().getFirst()));
        if (bundle != null && (string2 = bundle.getString("from_mv_id")) != null) {
            C432840GrP.LIZIZ(string2, new ALambdaS900S0100000_16(map, (Map<String, C526220Kdd>) 1014));
        }
        MvMobModel mvMobModelLJIILL3 = this.e.LJIILL();
        GenericTemplate genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate6 != null && (genericTemplateModel = genericTemplate6.getGenericTemplateModel()) != null) {
            template_id2 = genericTemplateModel.getTemplate_id();
        }
        C757910ThS.LIZLLL(map, mvMobModelLJIILL3, template_id2);
        String strLJIJJ = this.e.LJIJJ();
        if (strLJIJJ != null && (!StringsKt__StringsKt.isBlank(strLJIJJ))) {
            map.put("is_posterior_upload_type", strLJIJJ);
        }
        String strLJJIII = this.e.LJJIII();
        if (strLJJIII != null) {
            map.put("plus_icon_type", strLJJIII);
        }
        CreativeMonitorExperiment.LJII(str, new ALambdaS29S1400000_36(bundle, (Bundle) map, (Map<String, String>) this, (GenericEffectPanelMobHelper) str, (String) effect, (Effect) 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c2, code lost:
    
        r10 = "0";
     */
    /* JADX WARN: Type inference failed for: r0v86, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIJ(com.ss.android.ugc.effectmanager.effect.model.Effect r18, boolean r19, java.lang.String r20, java.lang.String r21, int r22, boolean r23, android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMobHelper.LJIIJ(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, java.lang.String, java.lang.String, int, boolean, android.os.Bundle):void");
    }
}
