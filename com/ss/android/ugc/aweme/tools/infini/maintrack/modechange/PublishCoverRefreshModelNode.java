package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC756950Tfu;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class PublishCoverRefreshModelNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJFF;
    public final C680150QfK LIZLLL;
    public final C680150QfK LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.MODEL;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishCoverRefreshModelNode.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PublishCoverRefreshModelNode.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        C680150QfK c680150QfK = this.LIZLLL;
        KProperty<?>[] kPropertyArr = LJFF;
        ((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0])).getPublishModel().setCoverPublishModel(new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false));
        ((BaseShortVideoContext) this.LIZLLL.getValue(this, kPropertyArr[0])).getPublishModel().setCoverImagePath(((InterfaceC756950Tfu) this.LJ.getValue(this, kPropertyArr[1])).LJJIJLIJ().get(0).getData().getCoverUrl());
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishCoverRefreshModelNode(ModeChangeChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZLLL = C680170QfM.LIZ(chain.LIZIZ, CreationData.class);
        this.LJ = C680170QfM.LIZ(chain.LIZIZ, InterfaceC756950Tfu.class);
    }
}
