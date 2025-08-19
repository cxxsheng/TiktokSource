package com.ss.android.ugc.aweme.live;

import X.C07PV;
import X.C909310Zf4;
import X.InterfaceC941490aUy;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class OLivePlayHelperServiceImpl implements OILivePlayHelperService {
    public static volatile OLivePlayHelperServiceImpl LIZ;

    public static OLivePlayHelperServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (OLivePlayHelperServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new OLivePlayHelperServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Zf4] */
    @Override // com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService
    public final C909310Zf4 LIZIZ() {
        return new InterfaceC941490aUy() { // from class: X.0Zf4
            public final InterfaceC909240Zex LIZ = LiveOuterService.LLLLLLIL().LJZI(null);

            @Override // X.InterfaceC941490aUy
            public final InterfaceC669630Q8g LJJIIJZLJL() {
                return this.LIZ.LJJIIJZLJL();
            }

            @Override // X.InterfaceC941490aUy
            public final void destroy() {
                this.LIZ.destroy();
            }

            @Override // X.InterfaceC941490aUy
            public final LivePlayerView getPlayerView() {
                return this.LIZ.getPlayerView();
            }

            @Override // X.InterfaceC941490aUy
            public final void stop() {
                this.LIZ.stop();
            }

            @Override // X.InterfaceC941490aUy
            public final void setMute(boolean z) {
                this.LIZ.setMute(z);
            }

            @Override // X.InterfaceC941490aUy
            public final void LIZ(boolean z, Room room, FrameLayout frameLayout, C0ZP5 scene, Function1 function1) {
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(scene, "scene");
                this.LIZ.LJJIJ(z, room, frameLayout, scene, function1);
            }

            @Override // X.InterfaceC941490aUy
            public final void LJJIIZ(boolean z, C0ZP4 scene, Room room, FrameLayout frameLayout, String reason, Function1<? super LifecycleOwner, Unit> function1) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.LJJIIZ(z, scene, room, frameLayout, reason, function1);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService
    public final int LIZJ(Room room) {
        return C07PV.LIZIZ(room);
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService
    public final IReplayPlayerHelper LIZ(FrameLayout frameLayout) {
        return LiveOuterService.LLLLLLIL().LIZ(frameLayout);
    }
}
