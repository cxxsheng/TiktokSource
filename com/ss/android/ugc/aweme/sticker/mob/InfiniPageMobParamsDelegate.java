package com.ss.android.ugc.aweme.sticker.mob;

import X.C700330RSi;
import X.C711530Roq;
import X.InterfaceC1826950xX8;
import android.os.Bundle;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPageMobParamsDelegate implements InterfaceC1826950xX8 {
    public final CreationData LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC1826950xX8
    public final ShortVideoContext LIZ() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJI() {
        return "video_edit_page";
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJIIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIIJJI() {
        return "编辑页_prop_panel_";
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIILIIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return "";
    }

    @Override // X.InterfaceC1826950xX8
    public final Integer LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJJIIZ() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final void T3() {
    }

    @Override // X.InterfaceC1826950xX8
    public final BaseShortVideoContext LJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1826950xX8
    public final Boolean LJIILLIIL() {
        return Boolean.FALSE;
    }

    @Override // X.InterfaceC1826950xX8
    public final String scene() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LIZIZ() {
        return CreationReviewerExtKt.LJJIJLIJ(this.LIZ);
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJFF() {
        return CreationReviewerExtKt.S(this.LIZ);
    }

    @Override // X.InterfaceC1826950xX8
    public final MvMobModel LJIILL() {
        return CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(this.LIZ);
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIJJ() {
        return VideoPublishEditModelExtKt.LJJJJ(this.LIZ);
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJJ() {
        return CreationReviewerExtKt.h(this.LIZ);
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJJII() {
        return CreationReviewerExtKt.G(this.LIZ);
    }

    public final String LJJIIZI() {
        return CreationReviewerExtKt.LJJLIIJ(this.LIZ);
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean We() {
        return CreationReviewerExtKt.z(this.LIZ);
    }

    @Override // X.InterfaceC1826950xX8
    public final String contentType() {
        return CreationReviewerExtKt.LJJIL(this.LIZ);
    }

    @Override // X.InterfaceC1826950xX8
    public final String LIZLLL() {
        String creationId = this.LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            return "";
        }
        return creationId;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJII() {
        return this.LIZ.getEditReportModel().getEnterMethod();
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIIIIZZ() {
        return this.LIZ.getEditReportModel().getShootEnterFrom();
    }

    @Override // X.InterfaceC1826950xX8
    public final Boolean LJIIIZ() {
        return Boolean.valueOf(CreationReviewerExtKt.j0(this.LIZ));
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIILJJIL() {
        return this.LIZ.getRecordPropModel().getFromPropEffectId();
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJIIZILJ() {
        return ((Boolean) this.LIZJ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIL() {
        return String.valueOf(this.LIZ.getEditReportModel().getDraftId());
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJJIII() {
        return this.LIZ.getPassThroughData().getPlusIconType();
    }

    @Override // X.InterfaceC1826950xX8
    public final Map<String, Map<String, String>> LJLJLJ() {
        return this.LIZ.getEditReportModel().getPresetTrackParamsForEvents();
    }

    @Override // X.InterfaceC1826950xX8
    public final String shootWay() {
        String shootWay = this.LIZ.getEditReportModel().getShootWay();
        if (shootWay == null) {
            return "";
        }
        return shootWay;
    }

    @Override // X.InterfaceC1826950xX8
    public final Pair<Integer, Integer> LIZJ() {
        C711530Roq mediaCount = this.LIZ.getEditorData().getMediaCount();
        return new Pair<>(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJIIL() {
        if (!CreationReviewerExtKt.z(this.LIZ) && !CreationReviewerExtKt.G(this.LIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJJI() {
        BizData bizData;
        Map<String, String> coreTrackParams;
        Creation creation = this.LIZ.getCreation();
        if (creation != null && (bizData = creation.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null) {
            return coreTrackParams.get("mv_use_method");
        }
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final Triple<Integer, Integer, Integer> LJJIIJZLJL() {
        C711530Roq mediaCount = this.LIZ.getEditorData().getMediaCount();
        return new Triple<>(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ), Integer.valueOf(mediaCount.LIZLLL));
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIJ(C700330RSi c700330RSi) {
        boolean z;
        String string;
        String string2;
        String str = "";
        if (c700330RSi == null) {
            return "";
        }
        Bundle bundle = c700330RSi.LJ;
        boolean z2 = false;
        if (bundle != null) {
            z = bundle.getBoolean("is_edit_panel", false);
        } else {
            z = false;
        }
        Bundle bundle2 = c700330RSi.LJ;
        if (bundle2 == null || (string = bundle2.getString("prop_tab_name")) == null) {
            string = "";
        }
        Bundle bundle3 = c700330RSi.LJ;
        if (bundle3 != null && (string2 = bundle3.getString("search_method")) != null) {
            str = string2;
        }
        if (z) {
            if (str.length() > 0) {
                z2 = true;
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("编辑页_prop_panel_面板_");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("编辑页_prop_panel_面板_");
            sb2.append(string);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("编辑页_prop_panel_");
        sb3.append(string);
        return StringBuilderCache.release(sb3);
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJIJI(Effect effect) {
        String effectId;
        EditInsertPropParam editInsertPropParam;
        List<String> customPropIds;
        CKGenericTemplateModel genericTemplateModel;
        if (effect == null) {
            return false;
        }
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                effectId = "";
            }
        } else {
            effectId = effect.getEffectId();
        }
        CreationData creationData = this.LIZ;
        if ((!CreationReviewerExtKt.LLLLII(creationData) || effectId.length() <= 0 || (editInsertPropParam = creationData.getRecordPropModel().getEditInsertPropParam()) == null || (customPropIds = editInsertPropParam.getCustomPropIds()) == null || !customPropIds.contains(effectId)) && !LJJIFFI(effect)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJJIFFI(Effect effect) {
        String effectId;
        String propId;
        CKGenericTemplateModel genericTemplateModel;
        if (effect == null) {
            return false;
        }
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                effectId = "";
            }
        } else {
            effectId = effect.getEffectId();
        }
        CreationData creationData = this.LIZ;
        if (CreationReviewerExtKt.LLLL(creationData) && effectId.length() > 0) {
            EditInsertPropParam editInsertPropParam = creationData.getRecordPropModel().getEditInsertPropParam();
            if (editInsertPropParam != null) {
                propId = editInsertPropParam.getPropId();
            } else {
                propId = null;
            }
            if (Intrinsics.areEqual(propId, effectId)) {
                return true;
            }
        }
        return false;
    }

    public InfiniPageMobParamsDelegate(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = str;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 249));
    }

    @Override // X.InterfaceC1826950xX8
    public final Pair<String, String> LJJIIJ(C700330RSi session, String str) {
        String string;
        Intrinsics.checkNotNullParameter(session, "session");
        Bundle bundle = session.LJ;
        if (bundle != null) {
            string = bundle.getString("tab_type");
        } else {
            string = null;
        }
        return new Pair<>(null, string);
    }
}
