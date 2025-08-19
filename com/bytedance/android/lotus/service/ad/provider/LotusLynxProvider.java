package com.bytedance.android.lotus.service.ad.provider;

import com.bytedance.android.lotus.ILotusLynxProvider;
import com.bytedance.android.lotus.service.ad.shadownode.PangleAdFeedShadowNode;
import com.bytedance.android.lotus.service.ad.view.LynxPangleAdFeedView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LotusLynxProvider implements ILotusLynxProvider {
    public static volatile LotusLynxProvider LIZ;

    public static LotusLynxProvider LIZ() {
        if (LIZ == null) {
            synchronized (LotusLynxProvider.class) {
                if (LIZ == null) {
                    LIZ = new LotusLynxProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.lotus.ILotusLynxProvider
    public final List<Behavior> getBehaviors() {
        try {
            return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.1BoZ
                @Override // com.lynx.tasm.behavior.Behavior
                public final ShadowNode createShadowNode() {
                    return new PangleAdFeedShadowNode();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return new LynxPangleAdFeedView(context);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.lot3.se.ad.pro4.lot19", "gbeh1", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
