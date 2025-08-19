package com.bytedance.ies.ugc.aweme.hunter.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLive;
import com.bytedance.ies.ugc.aweme.hunter.component.photo.HunterPhotoAlbum;
import com.bytedance.ies.ugc.aweme.hunter.component.video.HunterVideo;
import com.bytedance.ies.ugc.aweme.hunter.view.regionimg.LynxRegionImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes19.dex */
public final class HunterLynxElementService implements IHunterLynxElementsService {
    public static HunterLynxElementService LIZIZ() {
        return new HunterLynxElementService();
    }

    @Override // com.bytedance.ies.ugc.aweme.hunter.base.IHunterLynxElementsService
    public final List<Behavior> LIZ() {
        try {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Behavior[]{new Behavior() { // from class: X.0O5c
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new HunterLive(lynxContext);
                }
            }, new Behavior() { // from class: X.0tml
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new HunterVideo(lynxContext);
                }
            }, new Behavior() { // from class: X.0tmk
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new HunterPhotoAlbum(lynxContext);
                }
            }, new Behavior() { // from class: X.0wdO
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    return new LynxRegionImageView(lynxContext);
                }
            }});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.ba.hun15", "glyele", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
