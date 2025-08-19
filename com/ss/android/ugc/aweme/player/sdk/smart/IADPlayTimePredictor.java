package com.ss.android.ugc.aweme.player.sdk.smart;

import com.ss.android.ugc.aweme.player.sdk.smart.IADPlayTimePredictor;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* loaded from: classes36.dex */
public interface IADPlayTimePredictor {
    public static final IADPlayTimePredictor DEF = new IADPlayTimePredictor() { // from class: X.13R7
        @Override // com.ss.android.ugc.aweme.player.sdk.smart.IADPlayTimePredictor
        public final void triggerPredict(SimVideoUrlModel simVideoUrlModel, IADPlayTimePredictor.TriggerType triggerType) {
            IADPlayTimePredictor.CC.lambda$static$0(simVideoUrlModel, triggerType);
        }
    };

    public enum TriggerType {
        Preload,
        Play
    }

    void triggerPredict(SimVideoUrlModel simVideoUrlModel, TriggerType triggerType);

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.smart.IADPlayTimePredictor$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void lambda$static$0(SimVideoUrlModel simVideoUrlModel, TriggerType triggerType) {
        }

        public static IADPlayTimePredictor get() {
            IADPlayTimePredictor iADPlayTimePredictor = (IADPlayTimePredictor) InjectedConfigManager.getConfig(IADPlayTimePredictor.class);
            if (iADPlayTimePredictor == null) {
                return IADPlayTimePredictor.DEF;
            }
            return iADPlayTimePredictor;
        }
    }
}
