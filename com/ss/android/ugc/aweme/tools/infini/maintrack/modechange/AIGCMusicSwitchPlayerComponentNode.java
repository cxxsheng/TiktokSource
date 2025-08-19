package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C0SH7;
import X.C680150QfK;
import X.C680170QfM;
import com.ss.android.ugc.aweme.property.AiCreationFixLoadMusicConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AIGCMusicSwitchPlayerComponentNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJFF;
    public final C680150QfK LIZLLL;
    public final C680150QfK LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.COMPONENT;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCMusicSwitchPlayerComponentNode.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCMusicSwitchPlayerComponentNode.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCMusicSwitchPlayerComponentNode.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        if (AiCreationFixLoadMusicConfig.LIZ()) {
            C680150QfK c680150QfK = this.LJ;
            KProperty<?>[] kPropertyArr = LJFF;
            CreationReviewerExtKt.Y((CreationData) c680150QfK.getValue(this, kPropertyArr[2]));
            ((C0SH7) this.LIZLLL.getValue(this, kPropertyArr[0])).X3();
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCMusicSwitchPlayerComponentNode(ModeChangeChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZLLL = C680170QfM.LIZ(chain.LIZIZ, C0SH7.class);
        C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        this.LJ = C680170QfM.LIZ(chain.LIZIZ, CreationData.class);
    }
}
