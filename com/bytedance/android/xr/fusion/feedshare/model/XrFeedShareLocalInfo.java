package com.bytedance.android.xr.fusion.feedshare.model;

import X.C1815190xEA;
import X.C1815710xF0;
import X.InterfaceC1815200xEB;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class XrFeedShareLocalInfo {
    public ItemSharingParam LIZ;
    public final ServerRoom LIZIZ;
    public FeedShareRoomABInfo LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public volatile boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public String LJIIIIZZ = "";
    public final Lazy LJIIIZ;
    public final InterfaceC1815200xEB LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public String LJIIZILJ;
    public final C1815190xEA LJIJ;
    public String LJIJI;

    public final void LIZ() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        if (this.LJIILLIIL) {
            this.LJIIJ.LIZ(Integer.valueOf(this.LJIIJJI), "FEED_SHARE_MIC_VOLUME");
        }
        if (this.LJIILJJIL) {
            this.LJIIJ.LIZ(Integer.valueOf(this.LJIIL), "VIDEO_VOLUME");
        }
        this.LJIJ.LIZIZ(this.LIZIZ);
        C1815190xEA c1815190xEA = this.LJIJ;
        c1815190xEA.LIZ = 0L;
        c1815190xEA.LIZIZ = 0L;
        c1815190xEA.LJIIIIZZ = 0L;
        c1815190xEA.LJIIIZ = 0L;
        c1815190xEA.LJIIJ = 0L;
        c1815190xEA.LJI = 0L;
        c1815190xEA.LIZJ = 0L;
        c1815190xEA.LIZLLL = 0;
        c1815190xEA.LJ = 0;
        c1815190xEA.LJFF = 0;
    }

    public XrFeedShareLocalInfo(ItemSharingParam itemSharingParam, ServerRoom serverRoom) {
        this.LIZ = itemSharingParam;
        this.LIZIZ = serverRoom;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(137));
        this.LJIIIZ = lazy;
        InterfaceC1815200xEB interfaceC1815200xEBLJ = C1815710xF0.LIZJ.LJ();
        this.LJIIJ = interfaceC1815200xEBLJ;
        this.LJIIJJI = interfaceC1815200xEBLJ.getInt("FEED_SHARE_MIC_VOLUME", ((IXrConfigFetchApi) lazy.getValue()).LJJIJIL());
        this.LJIIL = interfaceC1815200xEBLJ.getInt("VIDEO_VOLUME", 60);
        this.LJIILIIL = -1;
        this.LJIILJJIL = interfaceC1815200xEBLJ.LIZIZ();
        this.LJIJ = new C1815190xEA();
    }
}
