package kotlin.jvm.internal;

import X.AbstractC677400Qat;
import X.C0U63;
import X.C0UCH;
import X.C677380Qar;
import X.C677390Qas;
import X.C756170Tee;
import X.InterfaceC383470Ety;
import com.ss.android.ugc.aweme.album.settings.BugfixAlbumImportResourceFromModify;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.property.TemplateFollowSupportCropHighLightTime;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.adapt.EffectApplyFeatureAdaptComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS16S1110000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS16S1110000_18.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_id", str);
        creativeMobEvent.appendParam("duration", ((C0U63) aLambdaS16S1110000_18.l1).LIZIZ);
        creativeMobEvent.appendParam("success", aLambdaS16S1110000_18.z2 ? 1 : 0);
        creativeMobEvent.appendParam("is_pixel_template", ((C0U63) aLambdaS16S1110000_18.l1).LJIIL ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS16S1110000_18.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_id", str);
        creativeMobEvent.appendParam("duration", ((C0U63) aLambdaS16S1110000_18.l1).LJIIIIZZ);
        creativeMobEvent.appendParam("success", aLambdaS16S1110000_18.z2 ? 1 : 0);
        creativeMobEvent.appendParam("is_pixel_template", ((C0U63) aLambdaS16S1110000_18.l1).LJIIL ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS16S1110000_18.l1).getExtraData());
        creativeMobEvent.appendParam("tab_name", aLambdaS16S1110000_18.s0);
        boolean z = aLambdaS16S1110000_18.z2;
        int i = 1;
        if (!z) {
            if (!z) {
                i = 0;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        creativeMobEvent.appendParam("is_auto", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0UCH c0uchS0 = ((EffectApplyFeatureAdaptComponent) aLambdaS16S1110000_18.l1).s0();
        if (c0uchS0 != null) {
            c0uchS0.qs0(aLambdaS16S1110000_18.s0, aLambdaS16S1110000_18.z2);
        }
        C0UCH c0uchS02 = ((EffectApplyFeatureAdaptComponent) aLambdaS16S1110000_18.l1).s0();
        if (c0uchS02 != null) {
            c0uchS02.Qg1(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        UnifyEditorMobHelper.LJIILLIIL((CreationData) aLambdaS16S1110000_18.l1, creativeMobEvent);
        creativeMobEvent.appendParam("photo_ratio", aLambdaS16S1110000_18.s0);
        if (aLambdaS16S1110000_18.z2) {
            str = "zoom_in";
        } else {
            str = "zoom_out";
        }
        creativeMobEvent.appendParam("pinch_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS16S1110000_18.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("template_id", str);
        creativeMobEvent.appendParam("apply_duration", ((C0U63) aLambdaS16S1110000_18.l1).LJI);
        C0U63 c0u63 = (C0U63) aLambdaS16S1110000_18.l1;
        creativeMobEvent.appendParam("total_user_feel_duraion", c0u63.LIZLLL + c0u63.LJI + c0u63.LJIIIIZZ);
        creativeMobEvent.appendParam("success", aLambdaS16S1110000_18.z2 ? 1 : 0);
        creativeMobEvent.appendParam("is_pixel_template", ((C0U63) aLambdaS16S1110000_18.l1).LJIIL ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        Object templateID;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long applyEndTime = ((ImageEffect) aLambdaS16S1110000_18.l1).getApplyEndTime() - ((ImageEffect) aLambdaS16S1110000_18.l1).getApplyStartTime();
        TemplateItem templateItem = ((ImageEffect) aLambdaS16S1110000_18.l1).getTemplateItem();
        if (templateItem != null) {
            templateID = templateItem.getTemplateID();
        } else {
            templateID = null;
        }
        creativeMobEvent.appendParam("duration", applyEndTime);
        creativeMobEvent.appendParam("retouch_id", templateID);
        creativeMobEvent.appendParam("enter_from", aLambdaS16S1110000_18.s0);
        creativeMobEvent.appendParam("ve_build", aLambdaS16S1110000_18.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        Object templateID;
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long downLoadEndTime = ((ImageEffect) aLambdaS16S1110000_18.l1).getDownLoadEndTime() - ((ImageEffect) aLambdaS16S1110000_18.l1).getDownLoadStartTime();
        TemplateItem templateItem = ((ImageEffect) aLambdaS16S1110000_18.l1).getTemplateItem();
        if (templateItem != null) {
            templateID = templateItem.getTemplateID();
        } else {
            templateID = null;
        }
        ResourceInfo resourceInfo = ((ImageEffect) aLambdaS16S1110000_18.l1).getResourceInfo();
        creativeMobEvent.appendParam("duration", downLoadEndTime);
        creativeMobEvent.appendParam("retouch_id", templateID);
        creativeMobEvent.appendParam("enter_from", aLambdaS16S1110000_18.s0);
        creativeMobEvent.appendParam("download_status", aLambdaS16S1110000_18.z2 ? 1 : 0);
        int i2 = 1;
        if (resourceInfo != null && resourceInfo.getZipCache()) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("zip_cache", i);
        if (resourceInfo == null || !resourceInfo.getResCache()) {
            i2 = 0;
        }
        creativeMobEvent.appendParam("resource_cache", i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S1110000_18 aLambdaS16S1110000_18, Object obj) {
        int i;
        int i2;
        InfiniResourceMode infiniResourceMode;
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        if (BugfixAlbumImportResourceFromModify.LIZ()) {
            clip.setFrom(InfiniResourceFrom.UPLOAD);
        }
        clip.setFileUri(((C756170Tee) aLambdaS16S1110000_18.l1).LIZ);
        clip.setFileUrl(aLambdaS16S1110000_18.s0);
        if (TemplateFollowSupportCropHighLightTime.LIZ()) {
            clip.setFileAbsolutePath(((C756170Tee) aLambdaS16S1110000_18.l1).LJIIJJI);
        }
        if (aLambdaS16S1110000_18.z2) {
            i = ((C756170Tee) aLambdaS16S1110000_18.l1).LJFF;
        } else {
            i = ((C756170Tee) aLambdaS16S1110000_18.l1).LJ;
        }
        clip.setOriginWidth(i);
        if (aLambdaS16S1110000_18.z2) {
            i2 = ((C756170Tee) aLambdaS16S1110000_18.l1).LJ;
        } else {
            i2 = ((C756170Tee) aLambdaS16S1110000_18.l1).LJFF;
        }
        clip.setOriginHeight(i2);
        AbstractC677400Qat abstractC677400Qat = ((C756170Tee) aLambdaS16S1110000_18.l1).LJIIJ;
        Intrinsics.checkNotNullParameter(abstractC677400Qat, "<this>");
        if (abstractC677400Qat instanceof C677380Qar) {
            infiniResourceMode = InfiniResourceMode.IMAGE;
        } else if (abstractC677400Qat instanceof C677390Qas) {
            infiniResourceMode = InfiniResourceMode.VIDEO;
        } else {
            infiniResourceMode = InfiniResourceMode.NONE;
        }
        clip.setType(infiniResourceMode);
        clip.setDuration(((C756170Tee) aLambdaS16S1110000_18.l1).LJI);
        clip.setEndTime(((C756170Tee) aLambdaS16S1110000_18.l1).LJIIIIZZ);
        clip.setAssetId(((C756170Tee) aLambdaS16S1110000_18.l1).LJIIL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1110000_18(ImageEffect imageEffect, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageEffect;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1110000_18(C756170Tee c756170Tee, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c756170Tee;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1110000_18(String str, C0U63 c0u63, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0u63;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1110000_18(EffectApplyFeatureAdaptComponent effectApplyFeatureAdaptComponent, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = effectApplyFeatureAdaptComponent;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1110000_18(CreationData creationData, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1110000_18(ImageTemplateParams imageTemplateParams, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageTemplateParams;
        this.s0 = str;
        this.z2 = z;
    }
}
