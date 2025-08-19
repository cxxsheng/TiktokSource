package com.ss.android.ugc.aweme.tools.infini.core.mode;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes10.dex */
public final class TestAwaitModeChangeNode extends ModeChangeNode {
    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final String LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.COMPONENT;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TestAwaitModeChangeNode_run");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0Seb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ModeChangeNode modeChangeNode = this.a.LIZJ;
                if (modeChangeNode != null) {
                    modeChangeNode.LIZIZ();
                }
            }
        }, 0L);
        return ModeChangeNode.ExecuteType.AWAIT;
    }
}
