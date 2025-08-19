package com.ss.android.ugc.aweme.homepage.popview.registry;

import X.AbstractC2243391CkY;
import X.C0UXJ;
import X.C11EK;
import X.C192203101e;
import X.C2243311CkQ;
import X.C2243331CkS;
import X.C2243451Cke;
import X.C2243471Ckg;
import X.InterfaceC19822612aL;
import X.InterfaceC856540Xc9;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewCloseIconStyle;
import com.ss.android.ugc.aweme.homepage.popview.DynamicPopViewConfigManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ForceCommonPopViewRegistry implements InterfaceC19822612aL {
    public final String LIZ;
    public final CommonForceTrigger LIZIZ;

    @Override // X.InterfaceC19822612aL
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19822612aL
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19822612aL
    public final InterfaceC856540Xc9 getTask() {
        final C2243471Ckg c2243471Ckg;
        AbstractC2243391CkY abstractC2243391CkY;
        String componentId = this.LIZ;
        CommonForceTrigger trigger = this.LIZIZ;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        String tag = trigger.getTag();
        final C2243451Cke c2243451Cke = new C2243451Cke(componentId, componentId, tag, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append('_');
        sb.append(componentId);
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, AbstractC2243391CkY> concurrentHashMap = C0UXJ.LIZ;
        AbstractC2243391CkY abstractC2243391CkY2 = concurrentHashMap.get(strRelease);
        if (abstractC2243391CkY2 != null) {
            return abstractC2243391CkY2.LIZ(trigger.LIZIZ());
        }
        Map mapLIZ = DynamicPopViewConfigManager.LIZ();
        if (mapLIZ != null && (c2243471Ckg = (C2243471Ckg) mapLIZ.get(componentId)) != null) {
            C2243311CkQ c2243311CkQLIZJ = c2243471Ckg.LIZJ();
            if (c2243311CkQLIZJ != null && c2243311CkQLIZJ.LJIILIIL()) {
                abstractC2243391CkY = new AbstractC2243391CkY(c2243471Ckg, c2243451Cke) { // from class: X.1CkV
                    public final C2243471Ckg LIZ;
                    public final C2243451Cke LIZIZ;

                    @Override // X.AbstractC2243391CkY
                    public final InterfaceC856540Xc9 LIZ(AbstractC1279570jIG handler) {
                        Intrinsics.checkNotNullParameter(handler, "handler");
                        return new C2243401CkZ(this.LIZ, this.LIZIZ, handler);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c2243471Ckg, "config");
                        Intrinsics.checkNotNullParameter(c2243451Cke, "registryMsg");
                        this.LIZ = c2243471Ckg;
                        this.LIZIZ = c2243451Cke;
                    }
                };
            } else {
                C192203101e c192203101eLIZIZ = c2243471Ckg.LIZIZ();
                if (c192203101eLIZIZ != null && c192203101eLIZIZ.LIZLLL()) {
                    abstractC2243391CkY = new AbstractC2243391CkY(c2243471Ckg, c2243451Cke) { // from class: X.1CkU
                        public final C2243471Ckg LIZ;
                        public final C2243451Cke LIZIZ;

                        @Override // X.AbstractC2243391CkY
                        public final InterfaceC856540Xc9 LIZ(AbstractC1279570jIG handler) {
                            Intrinsics.checkNotNullParameter(handler, "handler");
                            return new C2243371CkW(this.LIZ, this.LIZIZ, handler);
                        }

                        {
                            Intrinsics.checkNotNullParameter(c2243471Ckg, "config");
                            Intrinsics.checkNotNullParameter(c2243451Cke, "registryMsg");
                            this.LIZ = c2243471Ckg;
                            this.LIZIZ = c2243451Cke;
                        }
                    };
                }
            }
            concurrentHashMap.put(strRelease, abstractC2243391CkY);
            return abstractC2243391CkY.LIZ(trigger.LIZIZ());
        }
        C2243331CkS customConfig = trigger.LIZIZ().LIZ();
        Intrinsics.checkNotNullParameter(customConfig, "customConfig");
        final C2243471Ckg c2243471Ckg2 = new C2243471Ckg(componentId, null, null, new C2243311CkQ(customConfig.LIZ.getValue(), customConfig.LIZIZ.getValue(), customConfig.LIZJ, customConfig.LJ, customConfig.LJFF, 0, 0, DynamicPopViewCloseIconStyle.LIGHT.getValue(), false, customConfig.LJI, customConfig.LIZLLL), null);
        return new AbstractC2243391CkY(c2243471Ckg2, c2243451Cke) { // from class: X.1CkV
            public final C2243471Ckg LIZ;
            public final C2243451Cke LIZIZ;

            @Override // X.AbstractC2243391CkY
            public final InterfaceC856540Xc9 LIZ(AbstractC1279570jIG handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                return new C2243401CkZ(this.LIZ, this.LIZIZ, handler);
            }

            {
                Intrinsics.checkNotNullParameter(c2243471Ckg2, "config");
                Intrinsics.checkNotNullParameter(c2243451Cke, "registryMsg");
                this.LIZ = c2243471Ckg2;
                this.LIZIZ = c2243451Cke;
            }
        }.LIZ(trigger.LIZIZ());
    }

    public ForceCommonPopViewRegistry(String componentId, CommonForceTrigger trigger) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = componentId;
        this.LIZIZ = trigger;
    }
}
