package com.ss.android.ugc.aweme.tools.infini.core.audio;

import X.C0SIA;
import X.C0SIQ;
import X.C0SIR;
import X.C709960RmJ;
import X.InterfaceC741680SwN;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GenericTemplatePlayStrategy extends PackMusicPlayStrategy {
    public final Lazy LJIIJ;
    public final C0SIR LJIIJJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.audio.PackMusicPlayStrategy, X.InterfaceC725630SRq
    public final C0SIQ getType() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.audio.PackMusicPlayStrategy
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GenericTemplatePlayStrategy.class.getSimpleName());
        sb.append('(');
        sb.append(hashCode());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.audio.PackMusicPlayStrategy, X.InterfaceC725630SRq
    public final void LJ(C0SIA op) {
        Intrinsics.checkNotNullParameter(op, "op");
        super.LJ(op);
        if (VolumeAdjustmentOpt.LIZ()) {
            ((LegacyWindowPreviewApi) this.LJIIJ.getValue()).r5().getEditor().LJI().l5(op.LIZIZ, C709960RmJ.LIZJ());
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.audio.PackMusicPlayStrategy, X.InterfaceC725630SRq
    public final void LJFF(C0SIA op) {
        SlotVolumeChangeType slotVolumeChangeType;
        Intrinsics.checkNotNullParameter(op, "op");
        VolumeChangeType volumeChangeType = op.LIZ;
        String str = null;
        if ((volumeChangeType instanceof SlotVolumeChangeType) && (slotVolumeChangeType = (SlotVolumeChangeType) volumeChangeType) != null) {
            str = slotVolumeChangeType.LIZ;
        }
        float f = op.LIZIZ;
        if (VolumeAdjustmentOpt.LIZ() && str != null && str.length() != 0) {
            ((LegacyWindowPreviewApi) this.LJIIJ.getValue()).r5().getEditor().LJI().o5(f, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.audio.PackMusicPlayStrategy, X.InterfaceC725630SRq
    public final void LJI(C0SIA op) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        TemplateMusicInfo templateMusicInfo;
        Intrinsics.checkNotNullParameter(op, "op");
        if (op.LIZJ.LIZIZ) {
            if (!VolumeAdjustmentOpt.LIZ()) {
                super.LJI(op);
                return;
            }
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = ((LegacyWindowPreviewApi) this.LJIIJ.getValue()).r5();
        interfaceC741680SwNR5.getEditor().LJI().f5(op.LIZIZ);
        if (!VolumeAdjustmentOpt.LIZ() || (editPageEffectData = interfaceC741680SwNR5.getData().getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || (templateMusicInfo = slideGenericTemplateModel.getTemplateMusicInfo()) == null) {
            return;
        }
        templateMusicInfo.setOriginVoice(op.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTemplatePlayStrategy(ObjectContainer diContainer, Function0<Boolean> needUpdateDuration, Function0<Boolean> needUpdateResourcePlayTime) {
        super(diContainer, needUpdateDuration, needUpdateResourcePlayTime);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(needUpdateDuration, "needUpdateDuration");
        Intrinsics.checkNotNullParameter(needUpdateResourcePlayTime, "needUpdateResourcePlayTime");
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(diContainer, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.LJIIJJI = C0SIR.LIZ;
    }
}
