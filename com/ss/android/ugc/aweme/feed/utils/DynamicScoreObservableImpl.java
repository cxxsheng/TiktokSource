package com.ss.android.ugc.aweme.feed.utils;

import X.AnonymousClass1373;
import X.C1017470cTW;
import X.C987680bhT;
import X.InterfaceC1013140cMX;
import X.InterfaceC1017490cTY;
import X.InterfaceC1279060jHR;
import X.InterfaceC791210Uu4;
import com.ss.android.ugc.playerkit.api.DynamicScoreObservable;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes36.dex */
public class DynamicScoreObservableImpl implements DynamicScoreObservable {
    public List<InterfaceC791210Uu4<Float>> consumers = new CopyOnWriteArrayList();
    public InterfaceC1017490cTY observer;

    public DynamicScoreObservableImpl() {
        InterfaceC1017490cTY interfaceC1017490cTY = new InterfaceC1017490cTY() { // from class: X.137R
            @Override // X.InterfaceC1017490cTY
            public final void onUpdate(float f) {
                this.LIZ.lambda$new$0(f);
            }
        };
        this.observer = interfaceC1017490cTY;
        AnonymousClass1373.LIZJ(C1017470cTW.LIZIZ);
        C1017470cTW.LIZ.add(interfaceC1017490cTY);
    }

    @Override // com.ss.android.ugc.playerkit.api.DynamicScoreObservable
    public void unregister(InterfaceC791210Uu4<Float> interfaceC791210Uu4) {
        this.consumers.remove(interfaceC791210Uu4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(float f) {
        Iterator<InterfaceC791210Uu4<Float>> it = this.consumers.iterator();
        while (it.hasNext()) {
            it.next().accept(Float.valueOf(f));
        }
    }

    @Override // com.ss.android.ugc.playerkit.api.DynamicScoreObservable
    public void register(InterfaceC791210Uu4<Float> interfaceC791210Uu4) {
        float fLIZIZ;
        InterfaceC1013140cMX interfaceC1013140cMX;
        if (interfaceC791210Uu4 != null && !this.consumers.contains(interfaceC791210Uu4)) {
            SimRadar.keyScan("TTPlayer", "enableDynamicScoreALog: register Score", new Object[0]);
            this.consumers.add(interfaceC791210Uu4);
            InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMX = ((C987680bhT) interfaceC1279060jHRLIZ).LIZ) != null) {
                fLIZIZ = interfaceC1013140cMX.LIZIZ();
            } else {
                fLIZIZ = -1.0f;
            }
            interfaceC791210Uu4.accept(Float.valueOf(fLIZIZ));
        }
    }
}
