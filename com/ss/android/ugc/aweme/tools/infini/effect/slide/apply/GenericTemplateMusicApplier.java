package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C08DZ;
import X.C098S;
import X.C0GYI;
import X.C0SG2;
import X.C0SGY;
import X.C0SIA;
import X.C0U83;
import X.C1895730zK4;
import X.C2268221DjV;
import X.InterfaceC432190GqM;
import X.InterfaceC725620SRp;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateImageToVideoMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.audio.VoiceVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.GenericTemplateMusicFetcher;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes10.dex */
public final class GenericTemplateMusicApplier {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InfiniMusicPanelComponentApi infiniMusicPanelComponentApi, InterfaceC725620SRp interfaceC725620SRp) {
        if (!VolumeAdjustmentOpt.LIZ()) {
            return;
        }
        if (EnableEditKitAudio.LIZ()) {
            if (interfaceC725620SRp != null) {
                interfaceC725620SRp.Ox0(false, false);
            }
        } else {
            if (infiniMusicPanelComponentApi == null) {
                return;
            }
            infiniMusicPanelComponentApi.Mn(false, false);
        }
    }

    public static void LJ(InfiniMusicPanelComponentApi infiniMusicPanelComponentApi, CKGenericTemplateModel cKGenericTemplateModel) {
        Boolean boolValueOf;
        AVMusic aVMusicLIZIZ;
        if (VolumeAdjustmentOpt.LIZ()) {
            if (infiniMusicPanelComponentApi != null) {
                if (cKGenericTemplateModel != null) {
                    aVMusicLIZIZ = C1895730zK4.LIZIZ(cKGenericTemplateModel);
                } else {
                    aVMusicLIZIZ = null;
                }
                infiniMusicPanelComponentApi.xV(aVMusicLIZIZ, C0GYI.LIZ, null);
                return;
            }
            return;
        }
        if (cKGenericTemplateModel != null) {
            boolValueOf = Boolean.valueOf(ExtensionKt.LIZIZ(cKGenericTemplateModel));
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZ(boolValueOf) || infiniMusicPanelComponentApi == null) {
            return;
        }
        infiniMusicPanelComponentApi.xV(null, C0SG2.LIZ, null);
    }

    public static void LJFF(InfiniPackData packData, float f) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        TemplateMusicInfo templateMusicInfo;
        Intrinsics.checkNotNullParameter(packData, "packData");
        if (VolumeAdjustmentOpt.LIZ() && (editPageEffectData = packData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (templateMusicInfo = slideGenericTemplateModel.getTemplateMusicInfo()) != null) {
            templateMusicInfo.setOriginVoice(f);
        }
    }

    public static void LIZJ(InterfaceC432190GqM interfaceC432190GqM, CKGenericTemplateModel cKGenericTemplateModel) {
        String str;
        AVMusic aVMusicLIZIZ = C1895730zK4.LIZIZ(cKGenericTemplateModel);
        boolean z = false;
        if (StringExtKt.isNotNullOrEmpty(C08DZ.LIZ(cKGenericTemplateModel)) && (aVMusicLIZIZ == null || (str = aVMusicLIZIZ.path) == null || str.length() == 0)) {
            z = true;
        } else if (EnableGenericTemplateImageToVideoMusic.LIZ() && C0U83.LJ(cKGenericTemplateModel)) {
            return;
        }
        interfaceC432190GqM.Z4();
        C2268221DjV.LIZ().LJJJLZIJ();
        NPPreset nPPresetLJJIIZI = AppGenericTemplateService.LIZ.LJJIIZI(new GenericTemplate(cKGenericTemplateModel));
        interfaceC432190GqM.LIZ(aVMusicLIZIZ, nPPresetLJJIIZI);
        GenericTemplateMusicFetcher.LIZ.getClass();
        GenericTemplateMusicFetcher.LJ(cKGenericTemplateModel);
        if (z) {
            interfaceC432190GqM.LIZIZ(new GenericTemplateMusicApplier$executeInner$1(cKGenericTemplateModel, interfaceC432190GqM, nPPresetLJJIIZI, null));
        }
    }

    public static void LIZLLL(PackEditorRuntime editor, CKGenericTemplateModel cKGenericTemplateModel, LifecycleCoroutineScope lifecycleScope) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        if (!VolumeAdjustmentOpt.LIZ() || cKGenericTemplateModel == null) {
            return;
        }
        LIZJ(new PackEditorStrategy(lifecycleScope, editor), cKGenericTemplateModel);
    }

    public static void LIZ(InterfaceC741680SwN pack, CKGenericTemplateModel model, long j) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(model, "model");
        if (!ExtensionKt.LJI(model) && !ExtensionKt.LJ(model)) {
            List<InterfaceC732090Sgu> listLLJ = pack.getEditor().LJIIJ().LLJ();
            if (listLLJ.size() == 1) {
                InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) listLLJ);
                if (interfaceC732090Sgu.getResourceInfo().getSecond().intValue() == 3) {
                    interfaceC732090Sgu.LJIIJJI(1.0f, 0L, interfaceC732090Sgu.LJJIL(), 0L, interfaceC732090Sgu.LJJIL(), "GenericTemplateMusicApplier");
                } else {
                    long jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(j, 30000L);
                    interfaceC732090Sgu.LJIIJJI(1.0f, 0L, jCoerceAtMost, 0L, jCoerceAtMost, "GenericTemplateMusicApplier");
                }
            }
            pack.getEditor().LJI().F5();
        }
    }

    public static void LJI(InfiniMusicPanelComponentApi infiniMusicPanelComponentApi, float f, InterfaceC725620SRp interfaceC725620SRp, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (VolumeAdjustmentOpt.LIZ()) {
            if (EnableEditKitAudio.LIZ()) {
                if (interfaceC725620SRp != null) {
                    interfaceC725620SRp.X3();
                }
                double voiceVolume = creationData.getEditorData().getAudioData().getMusicModel().getVoiceVolume();
                if (interfaceC725620SRp != null) {
                    interfaceC725620SRp.dr(new C0SIA(VoiceVolumeChangeType.LIZ, f, new C0SGY(false, false, true, 3)));
                }
                creationData.getEditorData().getAudioData().getMusicModel().setVoiceVolume(voiceVolume);
                return;
            }
            if (infiniMusicPanelComponentApi == null) {
                return;
            }
            infiniMusicPanelComponentApi.c01(f, true, true);
            return;
        }
        if (EnableEditKitAudio.LIZ()) {
            if (interfaceC725620SRp == null) {
                return;
            }
            interfaceC725620SRp.X3();
            interfaceC725620SRp.dr(new C0SIA(VoiceVolumeChangeType.LIZ, f));
            return;
        }
        if (infiniMusicPanelComponentApi == null) {
            return;
        }
        infiniMusicPanelComponentApi.c01(f, true, false);
    }
}
