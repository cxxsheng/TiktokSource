package kotlin.jvm.internal;

import X.C0GYI;
import X.C0SH7;
import X.C0TQG;
import X.C0TQH;
import X.C0U83;
import X.C1373170ljE;
import X.C1895730zK4;
import X.C2274291DtI;
import X.C426320Ggt;
import X.C680160QfL;
import X.C699860RQn;
import X.C723090SHw;
import X.C745140T4r;
import X.C745640T6p;
import X.C745650T6q;
import X.C745660T6r;
import X.C745670T6s;
import X.C745730T6y;
import X.InterfaceC771000U6d;
import X.InterfaceC771550U8g;
import Y.AConsumerS105S0100000_18;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateImageToVideoMusic;
import com.ss.android.ugc.aweme.property.FixEditFakeFrameGoneTimeDelay;
import com.ss.android.ugc.aweme.property.TemplateFollowupInheritMusic;
import com.ss.android.ugc.aweme.setting.EffectRigConfigKt;
import com.ss.android.ugc.aweme.setting.ToolsLokiRigEffectConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.InfiniMobUtils;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.draft.repository.task.SaveDraftTask;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent$PlayProgressListener$onFirstFrameRender$5$drawListener$1;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.GenericTemplateMusicApplier;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.GenericTemplateCoreComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.wavepublish.normal.CreationXBizMixedMaterialsMonitor;
import com.ss.android.ugc.aweme.wavepublish.normal.CreationXBizSingleVideoMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public class ALambdaS137S0400000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(((View) aLambdaS137S0400000_18.l0).getViewTreeObserver(), (InfiniWindowsPreviewComponent$PlayProgressListener$onFirstFrameRender$5$drawListener$1) aLambdaS137S0400000_18.l1);
        if (((InfiniWindowsPreviewComponent) aLambdaS137S0400000_18.l2).getCreationData().getEditorData().getTimeStamp().isUsedFirstFrameUltraBmp()) {
            InfiniMobUtils.Companion.EventBuilder eventBuilderLIZ = InfiniMobUtils.Companion.LIZ(((InfiniWindowsPreviewComponent) aLambdaS137S0400000_18.l2).getCreationData());
            InfiniMobUtils.Companion.EventBuilder.LIZLLL(eventBuilderLIZ);
            eventBuilderLIZ.LIZ();
            eventBuilderLIZ.LIZIZ();
            eventBuilderLIZ.LJ();
            InfiniMobUtils.Companion.EventBuilder.LJIIIZ(eventBuilderLIZ);
            eventBuilderLIZ.LJIIIIZZ();
            eventBuilderLIZ.LJI(Long.valueOf(((InfiniWindowsPreviewComponent) aLambdaS137S0400000_18.l2).getCreationData().getEditorData().getTimeStamp().getChoreographerFirstDoFrameDuration()), "duration");
            eventBuilderLIZ.LJFF("edit_first_frame_first_draw_done_duration");
        }
        if (((Boolean) FixEditFakeFrameGoneTimeDelay.LIZ.getValue()).booleanValue()) {
            ((InfiniWindowsPreviewComponent.PlayProgressListener) aLambdaS137S0400000_18.l3).LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS137S0400000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS137S0400000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizSingleVideoMonitor) aLambdaS137S0400000_18.l3).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        return new C745730T6y(creationId, C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS137S0400000_18.l2, ((PublishModel) aLambdaS137S0400000_18.l1).getPrePublishType(), "single_video"), C0TQG.LJFF((CreationData) aLambdaS137S0400000_18.l0, false, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS137S0400000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS137S0400000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizSingleVideoMonitor) aLambdaS137S0400000_18.l3).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        return new C745660T6r(creationId, C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS137S0400000_18.l2, ((PublishModel) aLambdaS137S0400000_18.l1).getPrePublishType(), "single_video"), C0TQG.LJIIJ((CreationData) aLambdaS137S0400000_18.l0), C0TQG.LJFF((CreationData) aLambdaS137S0400000_18.l0, true, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        Integer numValueOf;
        ((PackEditorRuntime) aLambdaS137S0400000_18.l2).LJIJI();
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aLambdaS137S0400000_18.l3;
        ArrayList<TrackChangeInfo> arrayList = infiniSlideSlipBottomStickerComponent.x4;
        String msg = null;
        if (arrayList != null) {
            PackEditorRuntime packEditorRuntime = (PackEditorRuntime) aLambdaS137S0400000_18.l2;
            infiniSlideSlipBottomStickerComponent.W1(null);
            infiniSlideSlipBottomStickerComponent.R1(arrayList);
            packEditorRuntime.LIZLLL().LJJIJIIJI(infiniSlideSlipBottomStickerComponent.A4);
        }
        ((PackEditorRuntime) aLambdaS137S0400000_18.l2).LIZ.LIZJ();
        GenericTemplate genericTemplate = (GenericTemplate) aLambdaS137S0400000_18.l1;
        NPError nPError = (NPError) aLambdaS137S0400000_18.l0;
        if (nPError != null) {
            numValueOf = Integer.valueOf(nPError.getCode());
        } else {
            numValueOf = null;
        }
        NPError nPError2 = (NPError) aLambdaS137S0400000_18.l0;
        if (nPError2 != null) {
            msg = nPError2.getMsg();
        }
        EditSlideGenericPerfMonitor.LIZIZ(genericTemplate, numValueOf, msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS137S0400000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS137S0400000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizMixedMaterialsMonitor) aLambdaS137S0400000_18.l3).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        return new C745670T6s(creationId, C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS137S0400000_18.l2, ((PublishModel) aLambdaS137S0400000_18.l1).getPrePublishType(), "mixed_materials"), C0TQG.LJIIJ((CreationData) aLambdaS137S0400000_18.l0), C0TQG.LJFF((CreationData) aLambdaS137S0400000_18.l0, false, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS137S0400000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS137S0400000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizMixedMaterialsMonitor) aLambdaS137S0400000_18.l3).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        return new C745650T6q(creationId, C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS137S0400000_18.l2, ((PublishModel) aLambdaS137S0400000_18.l1).getPrePublishType(), "mixed_materials"), C0TQG.LJIIJ((CreationData) aLambdaS137S0400000_18.l0), C0TQG.LJFF((CreationData) aLambdaS137S0400000_18.l0, true, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS137S0400000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS137S0400000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizMixedMaterialsMonitor) aLambdaS137S0400000_18.l3).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        return new C745660T6r(creationId, C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS137S0400000_18.l2, ((PublishModel) aLambdaS137S0400000_18.l1).getPrePublishType(), "mixed_materials"), C0TQG.LJIIJ((CreationData) aLambdaS137S0400000_18.l0), C0TQG.LJFF((CreationData) aLambdaS137S0400000_18.l0, true, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS137S0400000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS137S0400000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizSingleVideoMonitor) aLambdaS137S0400000_18.l3).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        return new C745670T6s(creationId, C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS137S0400000_18.l2, ((PublishModel) aLambdaS137S0400000_18.l1).getPrePublishType(), "single_video"), C0TQG.LJIIJ((CreationData) aLambdaS137S0400000_18.l0), C0TQG.LJFF((CreationData) aLambdaS137S0400000_18.l0, false, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS137S0400000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS137S0400000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizSingleVideoMonitor) aLambdaS137S0400000_18.l3).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        return new C745650T6q(creationId, C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS137S0400000_18.l2, ((PublishModel) aLambdaS137S0400000_18.l1).getPrePublishType(), "single_video"), C0TQG.LJIIJ((CreationData) aLambdaS137S0400000_18.l0), C0TQG.LJFF((CreationData) aLambdaS137S0400000_18.l0, true, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS137S0400000_18.l0).getEditContextModel().getCreationId();
        String str2 = "error";
        if (creationId == null) {
            creationId = "error";
        }
        CreationData creationData = (CreationData) aLambdaS137S0400000_18.l0;
        C745140T4r c745140T4r = ((CreationXBizSingleVideoMonitor) aLambdaS137S0400000_18.l3).LJFF;
        if (c745140T4r != null && (str = c745140T4r.LIZ) != null) {
            str2 = str;
        }
        return new C745640T6p(creationId, C0TQG.LJIILL(creationData, str2, (C0TQH) aLambdaS137S0400000_18.l2, ((PublishModel) aLambdaS137S0400000_18.l1).getPrePublishType(), "single_video"), C0TQG.LJFF((CreationData) aLambdaS137S0400000_18.l0, true, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x02b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS137S0400000_18 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS137S0400000_18.invoke$0(kotlin.jvm.internal.ALambdaS137S0400000_18):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS137S0400000_18 aLambdaS137S0400000_18) {
        float f;
        C723090SHw c723090SHw;
        CKGenericTemplateModel genericTemplateModel;
        Observable<AVMusic> observableQp0;
        AVMusic aVMusicLIZ;
        String template_id;
        String string;
        SlideGenericTemplateModel slideGenericTemplateModel;
        MvMobModel mvMobModel;
        Map<String, Object> business_data;
        Object obj;
        C0SH7 c0sh7F0;
        CKGenericTemplateModel genericTemplateModel2;
        MutableLiveData mutableLiveDataDg0;
        ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).D0().rW(C1373170ljE.LIZIZ);
        ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).O0((ArrayList) aLambdaS137S0400000_18.l2);
        GenericTemplateCoreComponent genericTemplateCoreComponent = (GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3;
        AudioParams audioParamsLLILII = ((PackEditorRuntime) aLambdaS137S0400000_18.l0).LJIIJJI().LLILII(AudioParams.Type.ORIGIN_VOICE_CONVERSION);
        if (audioParamsLLILII != null) {
            f = audioParamsLLILII.LJIIIZ;
        } else {
            f = 1.0f;
        }
        genericTemplateCoreComponent.w = f;
        ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).v = ((PackEditorRuntime) aLambdaS137S0400000_18.l0).LJI().m5();
        GenericTemplateCoreComponent genericTemplateCoreComponent2 = (GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3;
        C680160QfL c680160QfL = genericTemplateCoreComponent2.g;
        KProperty<?>[] kPropertyArr = GenericTemplateCoreComponent.A;
        InterfaceC771550U8g interfaceC771550U8g = (InterfaceC771550U8g) c680160QfL.getValue(genericTemplateCoreComponent2, kPropertyArr[2]);
        if (interfaceC771550U8g != null) {
            interfaceC771550U8g.Tf1("generic_template_panel");
        }
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApiE0 = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).E0();
        GenericTemplateCoreComponent genericTemplateCoreComponent3 = (GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3;
        GenericTemplateMusicApplier.LJI(infiniMusicPanelComponentApiE0, genericTemplateCoreComponent3.v, genericTemplateCoreComponent3.z0(), ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).p);
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApiE02 = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).E0();
        if (infiniMusicPanelComponentApiE02 != null) {
            infiniMusicPanelComponentApiE02.XQ0();
        }
        C0SH7 c0sh7F02 = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).F0();
        String fromMVId = null;
        if (c0sh7F02 != null && (mutableLiveDataDg0 = c0sh7F02.dg0()) != null) {
            c723090SHw = (C723090SHw) mutableLiveDataDg0.getValue();
        } else {
            c723090SHw = null;
        }
        if (c723090SHw != null) {
            if (EnableGenericTemplateImageToVideoMusic.LIZ() && (genericTemplateModel2 = ((GenericTemplate) aLambdaS137S0400000_18.l1).getGenericTemplateModel()) != null && C0U83.LJ(genericTemplateModel2)) {
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiE03 = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).E0();
                if (infiniMusicPanelComponentApiE03 != null) {
                    infiniMusicPanelComponentApiE03.xV(null, C0GYI.LIZ, null);
                }
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiE04 = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).E0();
                if (infiniMusicPanelComponentApiE04 != null) {
                    infiniMusicPanelComponentApiE04.xV(c723090SHw.LIZ, C0GYI.LIZ, c723090SHw.LIZJ);
                }
            } else if (!CreationReviewerExtKt.LJLZ(((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).p) && (!TemplateFollowupInheritMusic.LIZ() || !CreationReviewerExtKt.u(((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).p))) {
                GenericTemplateMusicApplier.LJ(((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).E0(), ((GenericTemplate) aLambdaS137S0400000_18.l1).getGenericTemplateModel());
                if (((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).E0() == null && (c0sh7F0 = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).F0()) != null) {
                    c0sh7F0.Rq0(null, true);
                }
            }
        } else if (EnableGenericTemplateImageToVideoMusic.LIZ() && (genericTemplateModel = ((GenericTemplate) aLambdaS137S0400000_18.l1).getGenericTemplateModel()) != null && C0U83.LJ(genericTemplateModel)) {
            CKGenericTemplateModel genericTemplateModel3 = ((GenericTemplate) aLambdaS137S0400000_18.l1).getGenericTemplateModel();
            if (genericTemplateModel3 != null && (aVMusicLIZ = C1895730zK4.LIZ(genericTemplateModel3)) != null) {
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiE05 = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).E0();
                if (infiniMusicPanelComponentApiE05 != null) {
                    infiniMusicPanelComponentApiE05.xV(aVMusicLIZ, C0GYI.LIZ, null);
                }
            } else {
                GenericTemplateCoreComponent genericTemplateCoreComponent4 = (GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3;
                InfiniMusicPreloadApi infiniMusicPreloadApi = (InfiniMusicPreloadApi) genericTemplateCoreComponent4.o.getValue(genericTemplateCoreComponent4, kPropertyArr[14]);
                if (infiniMusicPreloadApi != null && (observableQp0 = infiniMusicPreloadApi.Qp0("AUTO_LOAD_FIRST", null)) != null) {
                    observableQp0.subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3, (GenericTemplate) aLambdaS137S0400000_18.l1, 223), 60));
                }
            }
        }
        ((PackEditorRuntime) aLambdaS137S0400000_18.l0).LIZLLL().LJJIJIIJI(0.0f);
        InterfaceC771000U6d interfaceC771000U6d = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).x;
        if (interfaceC771000U6d != null) {
            interfaceC771000U6d.LIZ((GenericTemplate) aLambdaS137S0400000_18.l1);
        }
        if (ToolsLokiRigEffectConfig.getEnable()) {
            Context applicationContext = C2274291DtI.LJ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String str = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).x0().LIZ;
            CKGenericTemplateModel genericTemplateModel4 = ((GenericTemplate) aLambdaS137S0400000_18.l1).getGenericTemplateModel();
            if (genericTemplateModel4 != null) {
                template_id = genericTemplateModel4.getTemplate_id();
            } else {
                template_id = null;
            }
            CKGenericTemplateModel genericTemplateModel5 = ((GenericTemplate) aLambdaS137S0400000_18.l1).getGenericTemplateModel();
            if (genericTemplateModel5 != null && (business_data = genericTemplateModel5.getBusiness_data()) != null && (obj = business_data.get(MiPushMessage.KEY_EXTRA)) != null) {
                string = obj.toString();
            } else {
                string = null;
            }
            String strLJII = C699860RQn.LJII(string, "client_simulation_drill_configuration");
            if (strLJII == null) {
                strLJII = "";
            }
            InfiniEditEffectData editPageEffectData = ((GenericTemplateCoreComponent) aLambdaS137S0400000_18.l3).D0().r5().getData().getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (mvMobModel = slideGenericTemplateModel.getMvMobModel()) != null) {
                fromMVId = mvMobModel.getFromMVId();
            }
            EffectRigConfigKt.useRigForEffect(applicationContext, template_id, strLJII, fromMVId, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0400000_18(PackEditorRuntime packEditorRuntime, InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, GenericTemplate genericTemplate, NPError nPError, int i) {
        super(0);
        this.$t = i;
        this.l2 = packEditorRuntime;
        this.l3 = infiniSlideSlipBottomStickerComponent;
        this.l1 = genericTemplate;
        this.l0 = nPError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S0400000_18(GenericTemplateCoreComponent genericTemplateCoreComponent, GenericTemplateCoreComponent genericTemplateCoreComponent2, ArrayList<TrackChangeInfo> arrayList, PackEditorRuntime packEditorRuntime, GenericTemplate genericTemplate) {
        super(0);
        this.$t = genericTemplate;
        this.l3 = genericTemplateCoreComponent;
        this.l2 = genericTemplateCoreComponent2;
        this.l0 = arrayList;
        this.l1 = packEditorRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0400000_18(CreationData creationData, CreationXBizMixedMaterialsMonitor creationXBizMixedMaterialsMonitor, C0TQH c0tqh, PublishModel publishModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l3 = creationXBizMixedMaterialsMonitor;
        this.l2 = c0tqh;
        this.l1 = publishModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0400000_18(View view, InfiniWindowsPreviewComponent$PlayProgressListener$onFirstFrameRender$5$drawListener$1 infiniWindowsPreviewComponent$PlayProgressListener$onFirstFrameRender$5$drawListener$1, InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InfiniWindowsPreviewComponent.PlayProgressListener playProgressListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = infiniWindowsPreviewComponent$PlayProgressListener$onFirstFrameRender$5$drawListener$1;
        this.l2 = infiniWindowsPreviewComponent;
        this.l3 = playProgressListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS137S0400000_18(SaveDraftTask saveDraftTask, SaveDraftTask saveDraftTask2, C426320Ggt<VideoPublishEditModel> c426320Ggt, HashMap<String, String> map, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = saveDraftTask;
        this.l2 = saveDraftTask2;
        this.l1 = c426320Ggt;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS137S0400000_18(CreationData creationData, CreationXBizSingleVideoMonitor creationXBizSingleVideoMonitor, C0TQH c0tqh, PublishModel publishModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l3 = creationXBizSingleVideoMonitor;
        this.l2 = c0tqh;
        this.l1 = publishModel;
    }
}
