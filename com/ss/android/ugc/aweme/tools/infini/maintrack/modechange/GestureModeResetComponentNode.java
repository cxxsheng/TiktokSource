package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C680160QfL;
import X.C680170QfM;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class GestureModeResetComponentNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public final C680160QfL LIZLLL;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.COMPONENT;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GestureModeResetComponentNode.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl);
        LJ = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        InfiniGesturesApi infiniGesturesApi = (InfiniGesturesApi) this.LIZLLL.getValue(this, LJ[0]);
        if (infiniGesturesApi != null) {
            infiniGesturesApi.Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureModeResetComponentNode(ModeChangeChain chain) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZLLL = C680170QfM.LIZIZ(chain.LIZIZ, InfiniGesturesApi.class);
    }
}
