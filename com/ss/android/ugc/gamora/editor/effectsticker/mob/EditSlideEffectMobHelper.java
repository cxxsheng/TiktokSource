package com.ss.android.ugc.gamora.editor.effectsticker.mob;

import X.C0RYS;
import X.C699770RQe;
import X.C757910ThS;
import X.C765280TtL;
import X.C771660U8r;
import X.InterfaceC1826950xX8;
import X.InterfaceC703200RbP;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS117S1200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EditSlideEffectMobHelper implements IStickerMob {
    public final InterfaceC1826950xX8 a;
    public C0RYS b;
    public String c;

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZ(boolean z, Pair<String, String>... extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZIZ(int i, long j) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJ(long j, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJFF(Effect effect, boolean z, boolean z2, String enterMethod, Pair<String, String>... extras) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIJJI(int i, int i2, String categoryKey, List list) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void mobTabClick(String categoryKey, String str) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final InterfaceC703200RbP LIZLLL() {
        return C699770RQe.LIZ;
    }

    public EditSlideEffectMobHelper(InterfaceC1826950xX8 baseMobParams) {
        Intrinsics.checkNotNullParameter(baseMobParams, "baseMobParams");
        this.a = baseMobParams;
        this.c = "";
    }

    public final void LJIILIIL(Effect effect, Map<String, String> map) {
        String effectId;
        CKGenericTemplateModel genericTemplateModel;
        C0RYS c0rys = this.b;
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

    public final Map<String, String> LJIILJJIL(Effect effect, String str) {
        Object obj;
        String effectId;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        Map<String, Object> business_data;
        Object obj2;
        Boolean boolIsPortrait;
        String string;
        TemplateItem templateItem;
        Long lLIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "video_edit_page");
        String strLIZLLL = this.a.LIZLLL();
        String str2 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("creation_id", strLIZLLL);
        String strShootWay = this.a.shootWay();
        if (strShootWay == null) {
            strShootWay = "";
        }
        linkedHashMap.put("shoot_way", strShootWay);
        String strLJIL = this.a.LJIL();
        if (strLJIL == null) {
            strLJIL = "";
        }
        linkedHashMap.put("draft_id", strLJIL);
        String strContentType = this.a.contentType();
        if (strContentType == null) {
            strContentType = "";
        }
        linkedHashMap.put("content_type", strContentType);
        String strLIZIZ = this.a.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        linkedHashMap.put("content_source", strLIZIZ);
        linkedHashMap.put("enter_method", str);
        boolean zLJIIZILJ = this.a.LJIIZILJ();
        String str3 = ProfileManager.VERSION;
        if (!zLJIIZILJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_aigc_edit", obj);
        if (effect instanceof ImageEffect) {
            ImageEffect imageEffectLIZ = C771660U8r.LIZ(effect);
            if (imageEffectLIZ == null || (templateItem = imageEffectLIZ.getTemplateItem()) == null || (lLIZJ = templateItem.LIZJ()) == null || (string = lLIZJ.toString()) == null) {
                string = "";
            }
            linkedHashMap.put("retouch_id", string);
        } else {
            if (GenericTemplateExtKt.isGenericTemplate(effect)) {
                GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
                if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                    effectId = "";
                }
            } else {
                effectId = effect.getEffectId();
            }
            linkedHashMap.put("prop_id", effectId);
        }
        String parentId = effect.getParentId();
        if (parentId == null) {
            parentId = "";
        }
        linkedHashMap.put("parent_pop_id", parentId);
        TuplesKt.to("prop_index", effect.getGradeKey());
        String effect_source_id = effect.getEffect_source_id();
        if (effect_source_id != null) {
            str2 = effect_source_id;
        }
        linkedHashMap.put("template_prop_id", str2);
        MvMobModel mvMobModelLJIILL = this.a.LJIILL();
        if (mvMobModelLJIILL != null && (boolIsPortrait = mvMobModelLJIILL.isPortrait()) != null) {
            if (boolIsPortrait.booleanValue()) {
                str3 = "0";
            }
            linkedHashMap.put("is_non_portrait", str3);
        }
        if (effect instanceof GenericTemplate) {
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate2 != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null && (business_data = genericTemplateModel2.getBusiness_data()) != null && (obj2 = business_data.get("provider")) != null) {
                if (GenericTemplateExtKt.isEffectTypeOfGenericTemplate(effect)) {
                    linkedHashMap.put("effect_provider", obj2.toString());
                } else {
                    linkedHashMap.put("mv_provider", obj2.toString());
                }
            }
        } else {
            linkedHashMap.put("effect_provider", String.valueOf(effect.getProvider()));
        }
        BaseShortVideoContext baseShortVideoContextLJ = this.a.LJ();
        if (baseShortVideoContextLJ != null) {
            linkedHashMap.put("is_multi_content", String.valueOf(MobUtilsKt.LJJJJLI(baseShortVideoContextLJ)));
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void mobPropPanelShow(String panelType, String enterMethod, Boolean bool) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (this.a.We()) {
            return;
        }
        CreativeMonitorExperiment.LJII("prop_panel_show", new ALambdaS117S1200000_36(this, enterMethod, bool, 12));
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIIZ(Effect effect, String clickMethod, String str) {
        String strRelease;
        Object obj;
        String effectId;
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        if (this.a.We()) {
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "video_edit_page");
        String strLIZLLL = this.a.LIZLLL();
        String str2 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("creation_id", strLIZLLL);
        String strShootWay = this.a.shootWay();
        if (strShootWay == null) {
            strShootWay = "";
        }
        linkedHashMap.put("shoot_way", strShootWay);
        String strLJIL = this.a.LJIL();
        if (strLJIL == null) {
            strLJIL = "";
        }
        linkedHashMap.put("draft_id", strLJIL);
        String strContentType = this.a.contentType();
        if (strContentType == null) {
            strContentType = "";
        }
        linkedHashMap.put("content_type", strContentType);
        String strLIZIZ = this.a.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        linkedHashMap.put("content_source", strLIZIZ);
        linkedHashMap.put("click_method", clickMethod);
        boolean zLJJIFFI = this.a.LJJIFFI(effect);
        boolean zLJIJI = this.a.LJIJI(effect);
        String strShootWay2 = this.a.shootWay();
        if (strShootWay2 == null) {
            strShootWay2 = "";
        }
        if (zLJIJI) {
            if (TextUtils.equals(strShootWay2, "direct_shoot") && !TextUtils.isEmpty(this.a.LJJIII())) {
                strRelease = "编辑页_prop_plus_icon";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("编辑页_");
                sb.append(strShootWay2);
                strRelease = StringBuilderCache.release(sb);
            }
            if (!zLJJIFFI) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("_user_select");
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.a.LJIIJJI());
            if (str == null) {
                str = this.c;
            }
            sb3.append(str);
            strRelease = StringBuilderCache.release(sb3);
        }
        linkedHashMap.put("prop_selected_from", strRelease);
        String str3 = ProfileManager.VERSION;
        if (!zLJIJI) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_self_sufficient", obj);
        if (!zLJJIFFI) {
            str3 = "0";
        }
        linkedHashMap.put("is_default_prop", str3);
        if (effect != null && (effectId = effect.getEffectId()) != null) {
            str2 = effectId;
        }
        linkedHashMap.put("prop_id", str2);
        CreativeMonitorExperiment.LJII("prop_cancel", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper$mobPropCancel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(linkedHashMap);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIILL(Boolean bool, String clickMethod, String tabName, String propId) {
        String str;
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(propId, "propId");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "video_edit_page");
        String strLIZLLL = this.a.LIZLLL();
        String str2 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("creation_id", strLIZLLL);
        String strShootWay = this.a.shootWay();
        if (strShootWay == null) {
            strShootWay = "";
        }
        linkedHashMap.put("shoot_way", strShootWay);
        String strLJIL = this.a.LJIL();
        if (strLJIL == null) {
            strLJIL = "";
        }
        linkedHashMap.put("draft_id", strLJIL);
        String strContentType = this.a.contentType();
        if (strContentType == null) {
            strContentType = "";
        }
        linkedHashMap.put("content_type", strContentType);
        linkedHashMap.put("click_method", clickMethod);
        linkedHashMap.put("tab_name", tabName);
        linkedHashMap.put("prop_id", propId);
        String strLIZIZ = this.a.LIZIZ();
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        linkedHashMap.put("content_source", str2);
        if (bool != null) {
            if (bool.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_show_chosen", str);
        }
        CreativeMonitorExperiment.LJII("close_prop_slide_bar", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper$mobClosePropSlideBar$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(linkedHashMap);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1  */
    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r40, java.util.List r41, java.util.List r42, java.util.List r43) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper.LJIIIIZZ(java.lang.String, java.util.List, java.util.List, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(java.lang.String r7, com.ss.android.ugc.effectmanager.effect.model.Effect r8, int r9, java.util.Map<java.lang.String, java.lang.String> r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper.LJIILLIIL(java.lang.String, com.ss.android.ugc.effectmanager.effect.model.Effect, int, java.util.Map, android.os.Bundle):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f4, code lost:
    
        r1 = "0";
     */
    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.effectmanager.effect.model.Effect r15, java.lang.String r16, java.lang.String r17, int r18, java.lang.String r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper.LIZJ(com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String, java.lang.String, int, java.lang.String, android.os.Bundle):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x011b, code lost:
    
        r1 = "0";
     */
    /* JADX WARN: Type inference failed for: r0v108, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.ugc.effectmanager.effect.model.Effect r20, boolean r21, java.lang.String r22, java.lang.String r23, int r24, boolean r25, android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideEffectMobHelper.LJIIJ(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, java.lang.String, java.lang.String, int, boolean, android.os.Bundle):void");
    }
}
