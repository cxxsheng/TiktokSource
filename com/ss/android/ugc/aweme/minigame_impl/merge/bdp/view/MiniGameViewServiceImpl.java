package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view;

import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.IMiniGameViewService;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.lynx.MiniGameViewLynxUI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MiniGameViewServiceImpl implements IMiniGameViewService {
    public static volatile MiniGameViewServiceImpl LIZ;

    public static MiniGameViewServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MiniGameViewServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiniGameViewServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.mgl.IMiniGameViewService
    public final List<Behavior> getLynxBehaviors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.0i2W
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
                return new MiniGameViewLynxUI(lynxContext);
            }
        });
        return arrayList;
    }
}
