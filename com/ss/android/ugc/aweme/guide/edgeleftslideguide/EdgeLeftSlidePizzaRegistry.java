package com.ss.android.ugc.aweme.guide.edgeleftslideguide;

import X.AbstractC19823412aT;
import X.AbstractC856610XcG;
import X.C11ED;
import X.C11EK;
import X.C21635319f2;
import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class EdgeLeftSlidePizzaRegistry implements IPizzaPopViewRegistry {
    public final String LIZ;

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final int getPriority() {
        return 100;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return EdgeLeftSlideTrigger.LIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C21635319f2();
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry
    public final String getComponentId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slide_profile_");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry, X.InterfaceC19821612aB
    public final String getId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgeLeftSlideRegistry");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public EdgeLeftSlidePizzaRegistry(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = tabId;
    }
}
