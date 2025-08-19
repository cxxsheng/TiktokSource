package com.ss.android.ugc.aweme.musiclist.player.def;

import X.AbstractC2194491Ans;
import X.C1337660knx;
import X.C18RH;
import X.C2189241AfP;
import X.C2194521Anv;
import X.C2194541Anx;
import X.C2194581Ao1;
import X.C2195481ApT;
import X.InterfaceC2191971Ajo;
import X.InterfaceC2192231AkE;
import X.InterfaceC2192601Akp;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195411ApM;
import X.InterfaceC2195421ApN;
import X.InterfaceC2197451Ase;
import X.InterfaceC2197461Asf;
import X.InterfaceC2199161AvP;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musiclist.player.SingleSongPlayList;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DefaultMusicPlayerController extends AbstractC2194491Ans implements ActivityStack.OnAppBackGroundListener {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 934));

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJFF(Collection<? extends Object> dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJJIFFI(Collection<? extends Object> dataSet, C2189241AfP c2189241AfP, C2194581Ao1 c2194581Ao1, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final C2194581Ao1 getCurrent() {
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194801AoNLJJIJIIJIL != null) {
            return interfaceC2194801AoNLJJIJIIJIL.getCurrent();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final long getCurrentPlaybackTime() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJI = LJJIJIIJI();
        if (interfaceC2194661Ao9LJJIJIIJI != null) {
            return interfaceC2194661Ao9LJJIJIIJI.getCurrentPlaybackTime();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final String getNameSpace() {
        C1337660knx c1337660knx = this.a;
        if (c1337660knx != null) {
            return c1337660knx.LIZIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void pause() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJI = LJJIJIIJI();
        if (interfaceC2194661Ao9LJJIJIIJI != null) {
            interfaceC2194661Ao9LJJIJIIJI.stop(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void resume() {
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194801AoNLJJIJIIJIL != null) {
            interfaceC2194801AoNLJJIJIIJIL.LJIIIZ(interfaceC2194801AoNLJJIJIIJIL.getCurrent(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final boolean LJIILLIIL() {
        PlaybackState playbackStateLIZ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJI = LJJIJIIJI();
        if (interfaceC2194661Ao9LJJIJIIJI == null || (playbackStateLIZ = interfaceC2194661Ao9LJJIJIIJI.LIZ()) == null || !playbackStateLIZ.isPlayingState()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJJIIJZLJL() {
        String nameSpace = getNameSpace();
        if (nameSpace != null) {
            ServiceCenter.LIZ.getClass();
            InterfaceC2192601Akp interfaceC2192601Akp = (InterfaceC2192601Akp) ServiceCenter.LIZLLL(InterfaceC2192601Akp.class, nameSpace);
            if (interfaceC2192601Akp != null) {
                interfaceC2192601Akp.LJJJ(System.currentTimeMillis() + 1000);
            }
        }
    }

    public final InterfaceC2194661Ao9 LJJIJIIJI() {
        String str;
        C1337660knx c1337660knx = this.a;
        if (c1337660knx != null && (str = c1337660knx.LIZIZ) != null) {
            ServiceCenter.LIZ.getClass();
            return (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
        }
        return null;
    }

    public final InterfaceC2194801AoN LJJIJIIJIL() {
        String str;
        C1337660knx c1337660knx = this.a;
        if (c1337660knx != null && (str = c1337660knx.LIZIZ) != null) {
            ServiceCenter.LIZ.getClass();
            return (InterfaceC2194801AoN) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void detach() {
        String nameSpace = getNameSpace();
        if (nameSpace != null) {
            ServiceCenter.LIZ.getClass();
            ServiceCenter.LJ(nameSpace);
        }
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJI = LJJIJIIJI();
        if (interfaceC2194661Ao9LJJIJIIJI != null) {
            interfaceC2194661Ao9LJJIJIIJI.stop(new C18RH("STOP_FROM_BACKGROUND_CHANGED"));
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void stop() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJI = LJJIJIIJI();
        if (interfaceC2194661Ao9LJJIJIIJI != null) {
            interfaceC2194661Ao9LJJIJIIJI.stop(new C18RH("STOP_FROM_PAGE_EXIT"));
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJJII(boolean z) {
        String str;
        C1337660knx c1337660knx = this.a;
        if (c1337660knx != null && (str = c1337660knx.LIZIZ) != null) {
            ServiceCenter.LIZ.getClass();
            InterfaceC2195411ApM interfaceC2195411ApM = (InterfaceC2195411ApM) ServiceCenter.LIZLLL(InterfaceC2195411ApM.class, str);
            if (interfaceC2195411ApM != null) {
                interfaceC2195411ApM.LJJIII(z);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a A[PHI: r1
      0x001a: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:9:0x0018, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.music.model.Music r6) {
        /*
            r5 = this;
            java.lang.String r0 = "music"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.1AoN r4 = r5.LJJIJIIJIL()
            if (r4 == 0) goto L29
            com.ss.android.ugc.aweme.musiclist.player.SingleSongPlayList r3 = new com.ss.android.ugc.aweme.musiclist.player.SingleSongPlayList
            X.0knx r0 = r5.a
            java.lang.String r2 = ""
            if (r0 == 0) goto L17
            java.lang.String r1 = r0.LIZIZ
            if (r1 != 0) goto L1a
        L17:
            r1 = r2
            if (r0 == 0) goto L1f
        L1a:
            java.lang.String r0 = r0.LIZJ
            if (r0 == 0) goto L1f
            r2 = r0
        L1f:
            X.1Ao8 r0 = X.C2194591Ao2.LIZ(r1, r2, r6)
            r3.<init>(r0)
            r4.LJJJJZI(r3)
        L29:
            X.1Ao9 r1 = r5.LJJIJIIJI()
            if (r1 == 0) goto L33
            r0 = 0
            r1.play(r0)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiclist.player.def.DefaultMusicPlayerController.LIZJ(com.ss.android.ugc.aweme.music.model.Music):void");
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIILJJIL(MDMediaStruct mediaStruct) {
        SingleSongPlayList singleSongPlayList;
        Intrinsics.checkNotNullParameter(mediaStruct, "mediaStruct");
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194801AoNLJJIJIIJIL != null) {
            C2194521Anv c2194521AnvLIZ = C2194541Anx.LIZ(mediaStruct, C2189241AfP.LJIIIIZZ);
            if (c2194521AnvLIZ != null) {
                singleSongPlayList = new SingleSongPlayList(c2194521AnvLIZ);
            } else {
                singleSongPlayList = null;
            }
            interfaceC2194801AoNLJJIJIIJIL.LJJJJZI(singleSongPlayList);
        }
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJI = LJJIJIIJI();
        if (interfaceC2194661Ao9LJJIJIIJI != null) {
            interfaceC2194661Ao9LJJIJIIJI.play(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIIIIZZ(C1337660knx context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        ActivityStack.addAppBackGroundListener(this);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = context.LIZIZ;
        MusicPlayerService musicPlayerServiceLJ = iMusicPlayerServiceProviderLJIIZILJ.LJ(applicationContext);
        musicPlayerServiceLJ.LJJJJI((C2195481ApT) this.e.getValue());
        serviceCenter.LIZIZ(str, InterfaceC2194661Ao9.class, musicPlayerServiceLJ);
        serviceCenter.LIZ(context.LIZIZ, InterfaceC2194801AoN.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJ(), new ALambdaS930S0100000_46(this, 689));
        serviceCenter.LIZIZ(context.LIZIZ, InterfaceC2195421ApN.class, iMusicPlayerServiceProviderLJIIZILJ.LIZIZ(false));
        serviceCenter.LIZIZ(context.LIZIZ, InterfaceC2197461Asf.class, iMusicPlayerServiceProviderLJIIZILJ.LJFF());
        serviceCenter.LIZIZ(context.LIZIZ, InterfaceC2192231AkE.class, LJJIJ(false, null));
        serviceCenter.LIZIZ(context.LIZIZ, InterfaceC2191971Ajo.class, iMusicPlayerServiceProviderLJIIZILJ.LJII());
        serviceCenter.LIZIZ(context.LIZIZ, InterfaceC2197451Ase.class, iMusicPlayerServiceProviderLJIIZILJ.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LIZIZ(long j, InterfaceC2199161AvP interfaceC2199161AvP) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJI = LJJIJIIJI();
        if (interfaceC2194661Ao9LJJIJIIJI != null) {
            interfaceC2194661Ao9LJJIJIIJI.LIZIZ(j, null);
        }
    }
}
