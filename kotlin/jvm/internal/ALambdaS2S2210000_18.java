package kotlin.jvm.internal;

import X.C0TMK;
import X.C0UCW;
import X.C1748690vUu;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS2S2210000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S2210000_18 aLambdaS2S2210000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericTemplateEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS2S2210000_18.l3, (Bundle) aLambdaS2S2210000_18.l2);
        if (aLambdaS2S2210000_18.z4) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_edit", str);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S2210000_18.s0);
        creativeMobEvent.appendParam("material_type", aLambdaS2S2210000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS2S2210000_18 aLambdaS2S2210000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        GenericTemplateEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS2S2210000_18.l3, (Bundle) aLambdaS2S2210000_18.l2);
        if (aLambdaS2S2210000_18.z4) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_edit", str);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S2210000_18.s0);
        creativeMobEvent.appendParam("material_type", aLambdaS2S2210000_18.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2210000_18 aLambdaS2S2210000_18, Object obj) {
        boolean z;
        String strRelease;
        String strRelease2;
        String effectId;
        String template_id;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String req_id;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS2S2210000_18.s1;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            strRelease = "";
        } else if (C0UCW.LIZJ(aLambdaS2S2210000_18.s0)) {
            strRelease = C0UCW.LIZIZ((CreationData) aLambdaS2S2210000_18.l3, aLambdaS2S2210000_18.s1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slide_bar_main_panel_");
            sb.append(aLambdaS2S2210000_18.s1);
            strRelease = StringBuilderCache.release(sb);
        }
        String str3 = aLambdaS2S2210000_18.s1;
        if (str3 == null || str3.length() == 0) {
            strRelease2 = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("编辑页_prop_panel_面板_");
            sb2.append(aLambdaS2S2210000_18.s1);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        GenericEffectPanelMob.LIZ((CreationData) aLambdaS2S2210000_18.l3, creativeMobEvent);
        creativeMobEvent.appendParam("tab_type", "main_panel");
        if (aLambdaS2S2210000_18.z4) {
            Effect effect = (Effect) aLambdaS2S2210000_18.l2;
            if (effect == null || (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) == null || (template_id = genericTemplateModel2.getTemplate_id()) == null) {
                template_id = "";
            }
            creativeMobEvent.appendParam("mv_id", template_id);
            creativeMobEvent.appendParam("mv_source", strRelease);
            Effect effect2 = (Effect) aLambdaS2S2210000_18.l2;
            if (effect2 != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (req_id = genericTemplateModel.getReq_id()) != null) {
                str2 = req_id;
            }
            creativeMobEvent.appendParam("mv_request_id", str2);
            creativeMobEvent.appendParam("tab_type", "main_panel");
        } else {
            Effect effect3 = (Effect) aLambdaS2S2210000_18.l2;
            if (effect3 != null && (effectId = effect3.getEffectId()) != null) {
                str2 = effectId;
            }
            creativeMobEvent.appendParam("prop_id", str2);
            creativeMobEvent.appendParam("prop_selected_from", strRelease2);
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS2S2210000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S2210000_18 aLambdaS2S2210000_18, Object obj) {
        boolean z;
        String strRelease;
        String strRelease2;
        String effectId;
        String template_id;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String req_id;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS2S2210000_18.s1;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            strRelease = "";
        } else if (C0UCW.LIZJ(aLambdaS2S2210000_18.s0)) {
            strRelease = C0UCW.LIZIZ((CreationData) aLambdaS2S2210000_18.l3, aLambdaS2S2210000_18.s1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slide_bar_main_panel_");
            sb.append(aLambdaS2S2210000_18.s1);
            strRelease = StringBuilderCache.release(sb);
        }
        String str3 = aLambdaS2S2210000_18.s1;
        if (str3 == null || str3.length() == 0) {
            strRelease2 = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("编辑页_prop_panel_面板_");
            sb2.append(aLambdaS2S2210000_18.s1);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        GenericEffectPanelMob.LIZ((CreationData) aLambdaS2S2210000_18.l3, creativeMobEvent);
        creativeMobEvent.appendParam("tab_type", "main_panel");
        if (aLambdaS2S2210000_18.z4) {
            Effect effect = (Effect) aLambdaS2S2210000_18.l2;
            if (effect == null || (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) == null || (template_id = genericTemplateModel2.getTemplate_id()) == null) {
                template_id = "";
            }
            creativeMobEvent.appendParam("mv_id", template_id);
            creativeMobEvent.appendParam("mv_source", strRelease);
            Effect effect2 = (Effect) aLambdaS2S2210000_18.l2;
            if (effect2 != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (req_id = genericTemplateModel.getReq_id()) != null) {
                str2 = req_id;
            }
            creativeMobEvent.appendParam("mv_request_id", str2);
            creativeMobEvent.appendParam("tab_type", "main_panel");
        } else {
            Effect effect3 = (Effect) aLambdaS2S2210000_18.l2;
            if (effect3 != null && (effectId = effect3.getEffectId()) != null) {
                str2 = effectId;
            }
            creativeMobEvent.appendParam("prop_id", str2);
            creativeMobEvent.appendParam("prop_selected_from", strRelease2);
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS2S2210000_18.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2210000_18 aLambdaS2S2210000_18, Object obj) {
        int iAreEqual;
        BizData bizData;
        Map<String, String> coreTrackParams;
        String str;
        BizData bizData2;
        Map<String, String> coreTrackParams2;
        String str2;
        QuickStoryModel quickStoryModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS2S2210000_18.s1);
        creativeMobEvent.appendParam("action_type", aLambdaS2S2210000_18.s0);
        creativeMobEvent.appendParam("publish_preview", aLambdaS2S2210000_18.z4 ? 1 : 0);
        creativeMobEvent.appendParam("uploading_cnt", (Integer) aLambdaS2S2210000_18.l3);
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aLambdaS2S2210000_18.l2;
        if (baseShortVideoContext != null && (quickStoryModel = baseShortVideoContext.getQuickStoryModel()) != null) {
            iAreEqual = Intrinsics.areEqual(quickStoryModel.is24Story(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        creativeMobEvent.appendParam("is_new_story", iAreEqual);
        BaseShortVideoContext baseShortVideoContext2 = (BaseShortVideoContext) aLambdaS2S2210000_18.l2;
        if (baseShortVideoContext2 instanceof CreationData) {
            creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) baseShortVideoContext2));
            creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) ((BaseShortVideoContext) aLambdaS2S2210000_18.l2)));
            creativeMobEvent.appendParam("shoot_way", C0TMK.LIZIZ((CreationData) ((BaseShortVideoContext) aLambdaS2S2210000_18.l2)));
            creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIJ((CreationData) ((BaseShortVideoContext) aLambdaS2S2210000_18.l2)));
            Creation creation = ((CreationData) ((BaseShortVideoContext) aLambdaS2S2210000_18.l2)).getCreation();
            if (creation != null && (bizData2 = creation.getBizData()) != null && (coreTrackParams2 = bizData2.getCoreTrackParams()) != null && (str2 = coreTrackParams2.get("is_from_share")) != null && C1748690vUu.LIZ(str2)) {
                creativeMobEvent.appendParam("is_from_share", str2);
            }
        } else if (baseShortVideoContext2 instanceof VideoPublishEditModel) {
            creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) baseShortVideoContext2));
            creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) ((BaseShortVideoContext) aLambdaS2S2210000_18.l2)));
            creativeMobEvent.appendParam("shoot_way", ((BaseShortVideoContext) aLambdaS2S2210000_18.l2).getEditReportModel().getShootWay());
            creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIIZI((VideoPublishEditModel) ((BaseShortVideoContext) aLambdaS2S2210000_18.l2)));
            Creation creation2 = ((VideoPublishEditModel) ((BaseShortVideoContext) aLambdaS2S2210000_18.l2)).getCreation();
            if (creation2 != null && (bizData = creation2.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null && (str = coreTrackParams.get("is_from_share")) != null && C1748690vUu.LIZ(str)) {
                creativeMobEvent.appendParam("is_from_share", str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2210000_18(String str, String str2, boolean z, Integer num, BaseShortVideoContext baseShortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.z4 = z;
        this.l3 = num;
        this.l2 = baseShortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2210000_18(CreationData creationData, Bundle bundle, boolean z, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = creationData;
        this.l2 = bundle;
        this.z4 = z;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2210000_18(String str, String str2, CreationData creationData, boolean z, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = creationData;
        this.z4 = z;
        this.l2 = effect;
    }
}
