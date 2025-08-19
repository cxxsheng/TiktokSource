package com.ss.android.ugc.aweme.im.sdk.chat;

import X.AnonymousClass0206;
import X.C1363780lU5;
import X.C18RH;
import X.C2193291Alw;
import X.C2194581Ao1;
import X.C2195381ApJ;
import X.C2195391ApK;
import X.InterfaceC2194161AnL;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2195401ApL;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.PlayerParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerControllerProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerControllerProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspMusicLunaInstance extends DspMusicInstance {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 821));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 822));
    public InterfaceC2195401ApL LJ;
    public InterfaceC2195401ApL LJFF;
    public InterfaceC2195401ApL LJI;
    public boolean LJII;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final boolean LIZLLL() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LJ() {
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJI;
        if (interfaceC2195401ApL != null) {
            interfaceC2195401ApL.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LJFF() {
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJI;
        if (interfaceC2195401ApL != null) {
            interfaceC2195401ApL.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final C2194581Ao1 LIZIZ() {
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJI;
        if (interfaceC2195401ApL != null) {
            return interfaceC2195401ApL.getCurrent();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LJII() {
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJI;
        if (interfaceC2195401ApL != null) {
            interfaceC2195401ApL.pause(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LJIIJ() {
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJI;
        if (interfaceC2195401ApL != null) {
            interfaceC2195401ApL.resume(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LJIIJJI() {
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJI;
        if (interfaceC2195401ApL != null) {
            interfaceC2195401ApL.stop(new C18RH("STOP_FROM_EXTERNAL_PAGE_EXIT"));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LJIIIIZZ() {
        this.LJII = false;
        ServiceCenter.LIZ.getClass();
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, "main_im_player");
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJZ((C2195381ApJ) this.LIZJ.getValue());
        }
        InterfaceC2194161AnL interfaceC2194161AnL2 = (InterfaceC2194161AnL) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, "sub_im_player");
        if (interfaceC2194161AnL2 != null) {
            interfaceC2194161AnL2.LJJJJZ((C2195391ApK) this.LIZLLL.getValue());
        }
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJ;
        if (interfaceC2195401ApL != null) {
            interfaceC2195401ApL.detach();
        }
        InterfaceC2195401ApL interfaceC2195401ApL2 = this.LJFF;
        if (interfaceC2195401ApL2 != null) {
            interfaceC2195401ApL2.detach();
        }
    }

    public final void LJIILIIL(InterfaceC2195401ApL interfaceC2195401ApL) {
        String nameSpace;
        if (interfaceC2195401ApL == null) {
            interfaceC2195401ApL = this.LJ;
        }
        this.LJI = interfaceC2195401ApL;
        if (interfaceC2195401ApL != null && (nameSpace = interfaceC2195401ApL.getNameSpace()) != null) {
            DspMusicInstance.LIZIZ = nameSpace;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LIZ(C1363780lU5 listener) {
        String nameSpace;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJ;
        if (interfaceC2195401ApL != null && (nameSpace = interfaceC2195401ApL.getNameSpace()) != null) {
            ServiceCenter.LIZ.getClass();
            InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, nameSpace);
            if (interfaceC2194161AnL != null) {
                interfaceC2194161AnL.LJJJJI(listener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LJIIIZ(C1363780lU5 listener) {
        String nameSpace;
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJ;
        if (interfaceC2195401ApL != null && (nameSpace = interfaceC2195401ApL.getNameSpace()) != null) {
            ServiceCenter.LIZ.getClass();
            InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, nameSpace);
            if (interfaceC2194161AnL != null) {
                interfaceC2194161AnL.LJJJJZ(listener);
            }
        }
    }

    public static DspParam LJIIL(boolean z) {
        MobParam mobParam = new MobParam();
        mobParam.buildEnterFrom("mini_share_im");
        mobParam.buildPreviousPage("mini_share_im");
        PageParam pageParam = new PageParam();
        pageParam.buildPageTitle("音乐");
        pageParam.buildDisableDeleteBtnQueueName("im");
        pageParam.buildEnableShoot(false);
        pageParam.buildEnablePreload(true);
        pageParam.buildEnableDialogSplit(true);
        pageParam.buildStopWhenExit(z);
        PlayerParam playerParam = new PlayerParam("main_im_player", "sub_im_player");
        DspParam.CREATOR.getClass();
        C2193291Alw c2193291Alw = new C2193291Alw();
        c2193291Alw.LIZ(mobParam);
        c2193291Alw.LIZIZ(pageParam);
        c2193291Alw.LJ = playerParam;
        return new DspParam(c2193291Alw);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LIZJ(boolean z) {
        IMusicPlayerControllerProvider iMusicPlayerControllerProviderLIZIZ = MusicPlayerControllerProvider.LIZIZ();
        this.LJ = iMusicPlayerControllerProviderLIZIZ.LIZ("main_im_player", true, LJIIL(z));
        this.LJFF = iMusicPlayerControllerProviderLIZIZ.LIZ("sub_im_player", false, LJIIL(z));
        InterfaceC2195401ApL interfaceC2195401ApL = this.LJ;
        if (interfaceC2195401ApL != null) {
            interfaceC2195401ApL.LIZIZ();
        }
        InterfaceC2195401ApL interfaceC2195401ApL2 = this.LJFF;
        if (interfaceC2195401ApL2 != null) {
            interfaceC2195401ApL2.LIZIZ();
        }
        InterfaceC2195401ApL interfaceC2195401ApL3 = this.LJ;
        if (interfaceC2195401ApL3 != null) {
            interfaceC2195401ApL3.LIZJ();
        }
        ServiceCenter.LIZ.getClass();
        InterfaceC2194161AnL interfaceC2194161AnL = (InterfaceC2194161AnL) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, "main_im_player");
        if (interfaceC2194161AnL != null) {
            interfaceC2194161AnL.LJJJJI((C2195381ApJ) this.LIZJ.getValue());
        }
        InterfaceC2194161AnL interfaceC2194161AnL2 = (InterfaceC2194161AnL) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, "sub_im_player");
        if (interfaceC2194161AnL2 != null) {
            interfaceC2194161AnL2.LJJJJI((C2195391ApK) this.LIZLLL.getValue());
        }
        LJIILIIL(this.LJ);
        this.LJII = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.DspMusicInstance
    public final void LJI(int i, String mediaId, boolean z) {
        MediaResourceType mediaResourceType;
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        RequestParam requestParam = new RequestParam();
        requestParam.buildScene(2);
        requestParam.buildDspScene(DspScene.MUSIC_DETAIL_FULL_SONG);
        MobParam mobParam = new MobParam();
        mobParam.buildEnterFrom("mini_share_im");
        EnterMiniMethod.Companion.getClass();
        EnterMiniMethod enterMiniMethod = EnterMiniMethod.IM_CHAT;
        PageParam pageParam = new PageParam();
        pageParam.buildPageTitle("音乐");
        pageParam.buildDisableDeleteBtnQueueName("im");
        pageParam.buildEnableShoot(false);
        pageParam.buildEnablePreload(true);
        pageParam.buildEnableDialogSplit(true);
        pageParam.buildStopWhenExit(z);
        PlayerParam playerParam = new PlayerParam("main_im_player", "sub_im_player");
        if (i == 8701) {
            mobParam.buildMiniLunaEnterData(new MiniLunaEnterData("mini_share_im", enterMiniMethod, null, mediaId, 4));
        } else {
            mobParam.buildMiniLunaEnterData(new MiniLunaEnterData("mini_share_im", enterMiniMethod, mediaId, null, 8));
        }
        DspParam.CREATOR.getClass();
        C2193291Alw c2193291Alw = new C2193291Alw();
        c2193291Alw.LIZ(mobParam);
        c2193291Alw.LIZJ(requestParam);
        c2193291Alw.LIZIZ(pageParam);
        c2193291Alw.LJ = playerParam;
        if (i == 8700) {
            Object[] objArr = 0 == true ? 1 : 0;
            DiversionEntranceParam diversionEntranceParam = new DiversionEntranceParam(mediaId, null, objArr, "im_share", false, AnonymousClass0206.LIZ(enterMiniMethod), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 3950);
            diversionEntranceParam.LIZIZ("from_music_id", mediaId);
            diversionEntranceParam.LIZIZ("from_scene_name", "mini_share_im");
            c2193291Alw.LIZJ = diversionEntranceParam;
        }
        DspParam dspParam = new DspParam(c2193291Alw);
        IDspHelper iDspHelper = (IDspHelper) this.LIZ.getValue();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        TabInfo tabInfo = TabInfo.DSP_GUESS_LIKE;
        if (i == 8701) {
            mediaResourceType = MediaResourceType.VIDEO;
        } else {
            mediaResourceType = MediaResourceType.TRACK;
        }
        iDspHelper.LIZLLL(applicationContext, null, null, null, tabInfo, null, dspParam, true, mediaId, mediaResourceType, null);
    }
}
