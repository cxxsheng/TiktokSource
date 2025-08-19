package com.ss.android.ugc.aweme.ml.api;

import X.C199852131j;
import X.C199863131u;
import X.InterfaceC19961212wh;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class SmartTriggerService implements ISmartTriggerService {
    public static final C199863131u Companion = new Object() { // from class: X.131u
    };

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartTriggerService
    public abstract /* synthetic */ void addTrigger(TriggerConfig triggerConfig, InterfaceC19961212wh interfaceC19961212wh);

    public abstract /* synthetic */ void removeTrigger(TriggerConfig triggerConfig);

    @JvmStatic
    public static final ISmartTriggerService instance() {
        Companion.getClass();
        return C199852131j.LIZ;
    }
}
