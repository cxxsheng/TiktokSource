package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C0SH7;
import X.C680150QfK;
import X.C680170QfM;
import X.C723090SHw;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.loading.AIGCRenderStrategy;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraFixMusic;
import com.ss.android.ugc.aweme.property.AiCreationFixLoadMusicConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AIGCMusicDurationComponentNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJIIIIZZ;
    public final List<AigcMedia> LIZLLL;
    public final AIGCRenderStrategy LJ;
    public final C680150QfK LJFF;
    public final C680150QfK LJI;
    public final C680150QfK LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.COMPONENT;
    }

    public final CreationData LJ() {
        return (CreationData) this.LJII.getValue(this, LJIIIIZZ[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCMusicDurationComponentNode.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCMusicDurationComponentNode.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCMusicDurationComponentNode.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        LJIIIIZZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        boolean z;
        int i;
        AVMusic aVMusic;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnumLJIIJ = UnifyAIGCEffectConfig.LJIIJ(LJ());
        AIGCRenderStrategy aIGCRenderStrategy = this.LJ;
        AIGCRenderStrategy aIGCRenderStrategy2 = AIGCRenderStrategy.CLIENT_RENDER;
        if (aIGCRenderStrategy == aIGCRenderStrategy2 && aiGenerationTaskMediaEnumLJIIJ != AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto) {
            z = true;
        } else {
            z = false;
        }
        List<AigcMedia> list = this.LIZLLL;
        if ((!AICreationUgcLoraFixMusic.LIZ() || z) && aIGCRenderStrategy == aIGCRenderStrategy2) {
            if (list.size() == 1 && Intrinsics.areEqual(list.get(0).getType(), UGCMonitor.TYPE_VIDEO)) {
                C680150QfK c680150QfK = this.LJI;
                KProperty<?>[] kPropertyArr = LJIIIIZZ;
                long jLJJIL = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[1])).r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIL();
                ((InfiniWindowsPreviewApi) this.LJI.getValue(this, kPropertyArr[1])).r5().getEditor().LJIIJ().LJJLIIIIJ().LJIIJJI(1.0f, 0L, jLJJIL, 0L, jLJJIL, "AICreationProcessMusicDuration");
                LJ().getPublishModel().setCoverTsp(jLJJIL / 1000.0f);
            } else if (list.size() == 1) {
                C680150QfK c680150QfK2 = this.LJFF;
                KProperty<?>[] kPropertyArr2 = LJIIIIZZ;
                C723090SHw c723090SHw = (C723090SHw) ((C0SH7) c680150QfK2.getValue(this, kPropertyArr2[0])).dg0().getValue();
                if (c723090SHw != null && (aVMusic = c723090SHw.LIZ) != null) {
                    i = aVMusic.duration;
                } else {
                    i = 30000;
                }
                int iMin = Math.min(i / 1000, 30);
                long j = iMin * 1000;
                ((InfiniWindowsPreviewApi) this.LJI.getValue(this, kPropertyArr2[1])).r5().getEditor().LJIIJ().LJJLIIIIJ().LJIIJJI(1.0f, 0L, j, 0L, j, "AICreationProcessMusicDuration");
                LJ().getPublishModel().setCoverTsp(iMin);
            }
        }
        if (AiCreationFixLoadMusicConfig.LIZ()) {
            CreationReviewerExtKt.Y(LJ());
            ((C0SH7) this.LJFF.getValue(this, LJIIIIZZ[0])).X3();
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCMusicDurationComponentNode(ModeChangeChain chain, List<AigcMedia> resultMedias, AIGCRenderStrategy renderType) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(resultMedias, "resultMedias");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        this.LIZLLL = resultMedias;
        this.LJ = renderType;
        this.LJFF = C680170QfM.LIZ(chain.LIZIZ, C0SH7.class);
        this.LJI = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        this.LJII = C680170QfM.LIZ(chain.LIZIZ, CreationData.class);
    }
}
