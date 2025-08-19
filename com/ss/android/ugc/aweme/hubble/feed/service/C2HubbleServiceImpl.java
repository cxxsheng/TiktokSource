package com.ss.android.ugc.aweme.hubble.feed.service;

import X.AbstractC1023460cdB;
import X.C1337190knC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.hubble.dynamic.doublelist.LynxHubbleDoubleList;
import com.ss.android.ugc.aweme.search.legacy.api.IC2HubbleService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class C2HubbleServiceImpl implements IC2HubbleService {
    public static volatile C2HubbleServiceImpl LIZIZ;

    public static C2HubbleServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C2HubbleServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2HubbleServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.legacy.api.IC2HubbleService
    public final List getBehaviors() {
        try {
            return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0hoZ
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxHubbleDoubleList(context);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.se.C2HubbleServiceImpl", "gbeh1", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.legacy.api.IC2HubbleService
    public final C1337190knC LIZ(AbstractC1023460cdB abstractC1023460cdB) {
        return new C1337190knC(abstractC1023460cdB);
    }
}
