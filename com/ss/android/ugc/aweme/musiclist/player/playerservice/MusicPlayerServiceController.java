package com.ss.android.ugc.aweme.musiclist.player.playerservice;

import X.AbstractC2194491Ans;
import X.C1337660knx;
import X.C18RH;
import X.C1920200zxX;
import X.C2189241AfP;
import X.C2192491Ake;
import X.C2194441Ann;
import X.C2194581Ao1;
import X.C2194591Ao2;
import X.C2194651Ao8;
import X.C2195471ApS;
import X.C746110T8k;
import X.InterfaceC2188361Adz;
import X.InterfaceC2191971Ajo;
import X.InterfaceC2192231AkE;
import X.InterfaceC2192601Akp;
import X.InterfaceC2194211AnQ;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195411ApM;
import X.InterfaceC2195421ApN;
import X.InterfaceC2197421Asb;
import X.InterfaceC2197451Ase;
import X.InterfaceC2197461Asf;
import X.InterfaceC2197641Asx;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199161AvP;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.plugin.AudioFocusControllerService;
import com.ss.android.ugc.aweme.player.plugin.ICheckService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import com.ss.android.ugc.aweme.player.plugin.mediasession.MusicMediaSessionService;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class MusicPlayerServiceController extends AbstractC2194491Ans implements InterfaceC2197641Asx {
    public static final /* synthetic */ int o = 0;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(499));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 936));
    public InterfaceC2195411ApM j;
    public InterfaceC2192601Akp k;
    public InterfaceC2191971Ajo l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2197421Asb f11421m;
    public InterfaceC2188361Adz n;

    @Override // X.InterfaceC2197641Asx
    public final PlaybackState LIZ() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            return interfaceC2194661Ao9LJJIJIIJIL.LIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIIJ() {
        LJJIJIIJI().setHasMore(false);
    }

    public final C2192491Ake LJJIJIIJI() {
        return (C2192491Ake) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final C2194581Ao1 getCurrent() {
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            return interfaceC2194801AoNLJJIJIL.getCurrent();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final long getCurrentPlaybackTime() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            return interfaceC2194661Ao9LJJIJIIJIL.getCurrentPlaybackTime();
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

    @Override // X.InterfaceC2197641Asx
    public final C2194581Ao1 getNext() {
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            return interfaceC2194801AoNLJJIJIL.LJJIIJ(-1);
        }
        return null;
    }

    @Override // X.InterfaceC2197641Asx
    public final PlayMode getPlayMode() {
        PlayMode playMode;
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL == null || (playMode = interfaceC2194801AoNLJJIJIL.getPlayMode()) == null) {
            return PlayMode.LIST_LOOP;
        }
        return playMode;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void pause() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.pause(null);
        }
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void play() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.play(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void resume() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.resume(null);
        }
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJ() {
        String nameSpace = getNameSpace();
        if (nameSpace != null) {
            ServiceCenter.LIZ.getClass();
            this.j = (InterfaceC2195411ApM) ServiceCenter.LJFF(InterfaceC2195411ApM.class, nameSpace);
            this.f11421m = (InterfaceC2197421Asb) ServiceCenter.LJFF(InterfaceC2197421Asb.class, nameSpace);
        }
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIIL() {
        String nameSpace = getNameSpace();
        if (nameSpace != null) {
            ServiceCenter.LIZ.getClass();
            InterfaceC2195411ApM interfaceC2195411ApM = (InterfaceC2195411ApM) ServiceCenter.LIZLLL(InterfaceC2195411ApM.class, nameSpace);
            if (interfaceC2195411ApM != null) {
                interfaceC2195411ApM.LJJIII(false);
            }
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final InterfaceC2195061Aon LJIILIIL() {
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJJIJIL.LJIILIIL();
        } else {
            interfaceC2195061AonLJIILIIL = null;
        }
        if (!(interfaceC2195061AonLJIILIIL instanceof DspPlaylist)) {
            return null;
        }
        return interfaceC2195061AonLJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final boolean LJIILLIIL() {
        PlaybackState playbackStateLIZ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL == null || (playbackStateLIZ = interfaceC2194661Ao9LJJIJIIJIL.LIZ()) == null || !playbackStateLIZ.isPlayingState()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIJJLI() {
        LJJIJIIJI().LJIILIIL = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(0, 0), LJJIJIIJI().LIZIZ().size());
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJJ() {
        String nameSpace = getNameSpace();
        if (nameSpace != null) {
            ServiceCenter.LIZ.getClass();
            InterfaceC2192231AkE interfaceC2192231AkE = (InterfaceC2192231AkE) ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, nameSpace);
            if (interfaceC2192231AkE != null) {
                interfaceC2192231AkE.onHide();
            }
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final PageContext LJJIIJ() {
        String str;
        C1337660knx c1337660knx = this.a;
        if (c1337660knx != null) {
            str = c1337660knx.LIZIZ;
        } else {
            str = null;
        }
        return new PageContext(new MDPageKey("origin_music"), str);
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

    public final InterfaceC2194661Ao9 LJJIJIIJIL() {
        String str;
        C1337660knx c1337660knx = this.a;
        if (c1337660knx != null && (str = c1337660knx.LIZIZ) != null) {
            ServiceCenter.LIZ.getClass();
            return (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
        }
        return null;
    }

    public final InterfaceC2194801AoN LJJIJIL() {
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
            this.k = null;
            this.j = null;
            this.l = null;
            this.f11421m = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void stop() {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.stop(new C18RH("STOP_FROM_PAGE_EXIT"));
        }
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIIZILJ() {
        String nameSpace = getNameSpace();
        if (nameSpace != null) {
            ServiceCenter.LIZ.getClass();
            this.k = (InterfaceC2192601Akp) ServiceCenter.LJFF(InterfaceC2192601Akp.class, nameSpace);
            this.l = (InterfaceC2191971Ajo) ServiceCenter.LJFF(InterfaceC2191971Ajo.class, nameSpace);
            this.j = (InterfaceC2195411ApM) ServiceCenter.LJFF(InterfaceC2195411ApM.class, nameSpace);
            this.f11421m = (InterfaceC2197421Asb) ServiceCenter.LJFF(InterfaceC2197421Asb.class, nameSpace);
        }
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIJI() {
        MusicMediaSessionService musicMediaSessionService;
        C2194581Ao1 current;
        String nameSpace = getNameSpace();
        if (nameSpace != null) {
            InterfaceC2192601Akp interfaceC2192601Akp = this.k;
            if (interfaceC2192601Akp != null) {
                ServiceCenter.LIZ.LIZIZ(nameSpace, InterfaceC2192601Akp.class, interfaceC2192601Akp);
            }
            InterfaceC2191971Ajo interfaceC2191971Ajo = this.l;
            if (interfaceC2191971Ajo != null) {
                ServiceCenter.LIZ.LIZIZ(nameSpace, InterfaceC2191971Ajo.class, interfaceC2191971Ajo);
            }
            InterfaceC2195411ApM interfaceC2195411ApM = this.j;
            if (interfaceC2195411ApM != null) {
                ServiceCenter.LIZ.LIZIZ(nameSpace, InterfaceC2195411ApM.class, interfaceC2195411ApM);
            }
            InterfaceC2195411ApM interfaceC2195411ApM2 = this.j;
            if ((interfaceC2195411ApM2 instanceof MusicMediaSessionService) && (musicMediaSessionService = (MusicMediaSessionService) interfaceC2195411ApM2) != null) {
                InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
                if (interfaceC2194801AoNLJJIJIL != null) {
                    current = interfaceC2194801AoNLJJIJIL.getCurrent();
                } else {
                    current = null;
                }
                musicMediaSessionService.onCurrentDataSourceChanged(current, null);
            }
            InterfaceC2195411ApM interfaceC2195411ApM3 = this.j;
            if (interfaceC2195411ApM3 != null) {
                interfaceC2195411ApM3.LJJIII(true);
            }
            InterfaceC2197421Asb interfaceC2197421Asb = this.f11421m;
            if (interfaceC2197421Asb != null) {
                ServiceCenter.LIZ.LIZIZ(nameSpace, InterfaceC2197421Asb.class, interfaceC2197421Asb);
            }
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final boolean LJI(int i) {
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            return interfaceC2194801AoNLJJIJIL.LJI(i);
        }
        return false;
    }

    @Override // X.InterfaceC2197641Asx
    public final void LJII(InterfaceC2199061AvF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.LJJJJZ(listener);
        }
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIIJJI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LJJIJIIJI().LJIJ(id);
    }

    @Override // X.InterfaceC2197641Asx
    public final void LJIJ(InterfaceC2199061AvF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.LJJJJI(listener);
        }
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIJJ(InterfaceC2188361Adz interfaceC2188361Adz) {
        this.n = interfaceC2188361Adz;
        LJJIJIIJI().LJI = interfaceC2188361Adz;
    }

    @Override // X.InterfaceC2197641Asx
    public final void addMusicQueueListener(IMusicQueueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            interfaceC2194801AoNLJJIJIL.addMusicQueueListener(listener);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void removeMusicQueueListener(IMusicQueueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            interfaceC2194801AoNLJJIJIL.removeMusicQueueListener(listener);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void stop(C18RH c18rh) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.stop(c18rh);
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJFF(Collection<? extends Object> dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        IMusicListPlayerController.DefaultImpls.updatePlaylist$default(this, dataSet, null, null, null, null, 24, null);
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

    @Override // X.InterfaceC2197641Asx
    public final void pause(C18RH c18rh) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.pause(c18rh);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void play(C18RH c18rh) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.play(c18rh);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.ugc.aweme.music.model.Music r8) {
        /*
            r7 = this;
            java.lang.String r0 = "music"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.1AoN r6 = r7.LJJIJIL()
            r5 = 0
            if (r6 == 0) goto L67
            X.0knx r0 = r7.a
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.LIZIZ
        L12:
            java.lang.String r2 = X.C746110T8k.LIZ(r0)
            java.lang.String r1 = ""
            if (r2 != 0) goto L1b
            r2 = r1
        L1b:
            X.0knx r0 = r7.a
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.LIZJ
            if (r0 == 0) goto L24
            r1 = r0
        L24:
            X.1Ao8 r4 = X.C2194591Ao2.LIZ(r2, r1, r8)
            X.1AoN r0 = r7.LJJIJIL()
            if (r0 == 0) goto L73
            X.1Aon r0 = r0.LJIILIIL()
            if (r0 == 0) goto L73
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L73
            java.util.Iterator r3 = r0.iterator()
        L3e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.1Ao1 r0 = (X.C2194581Ao1) r0
            java.lang.String r1 = r0.getId()
            java.lang.String r0 = r8.getMid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3e
        L59:
            X.1Ao1 r2 = (X.C2194581Ao1) r2
            if (r2 == 0) goto L73
            X.0zxX r0 = r2.getRiskInfo()
        L61:
            r4.setRiskInfo(r0)
            r6.LJJIJ(r4)
        L67:
            X.1Ao9 r0 = r7.LJJIJIIJIL()
            if (r0 == 0) goto L70
            r0.play(r5)
        L70:
            return
        L71:
            r2 = r5
            goto L59
        L73:
            r0 = r5
            goto L61
        L75:
            r0 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController.LIZJ(com.ss.android.ugc.aweme.music.model.Music):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r9) {
        /*
            r8 = this;
            java.lang.String r0 = "mediaStruct"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.1AoN r6 = r8.LJJIJIL()
            r5 = 0
            if (r6 == 0) goto L8f
            X.1AfP r0 = X.C2189241AfP.LJIIIIZZ
            X.1Anv r4 = X.C2194541Anx.LIZ(r9, r0)
            if (r4 == 0) goto La3
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r4.LJIJJLI
            com.ss.android.ugc.aweme.musicdsp.FoldMusicInfo r0 = r9.getFoldMusicInfo()
            if (r0 == 0) goto La1
            boolean r1 = r0.isMainData()
            r0 = 1
            if (r1 != r0) goto La1
        L23:
            java.lang.String r7 = "0"
            java.lang.String r3 = "1"
            if (r0 == 0) goto L9f
            r1 = r7
        L2a:
            java.lang.String r0 = "isfolded"
            r2.put(r0, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r2 = r4.LJIJJLI
            com.ss.android.ugc.aweme.musicdsp.FoldMusicInfo r0 = r9.getFoldMusicInfo()
            if (r0 == 0) goto L9d
            java.lang.String r1 = r0.getFoldMusicType()
        L3b:
            java.lang.String r0 = "合作"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L44
            r7 = r3
        L44:
            java.lang.String r0 = "is_co-creator"
            r2.put(r0, r7)
            X.1AoN r0 = r8.LJJIJIL()
            if (r0 == 0) goto L9b
            X.1Aon r0 = r0.LJIILIIL()
            if (r0 == 0) goto L9b
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L9b
            java.util.Iterator r3 = r0.iterator()
        L5f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.1Ao1 r0 = (X.C2194581Ao1) r0
            java.lang.String r1 = r0.getId()
            java.lang.String r0 = r9.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5f
        L7a:
            X.1Ao1 r2 = (X.C2194581Ao1) r2
            if (r2 == 0) goto L9b
            X.0zxX r0 = r2.getRiskInfo()
        L82:
            r4.setRiskInfo(r0)
        L85:
            X.18RH r1 = new X.18RH
            java.lang.String r0 = "FROM_CLICK_QUEUE"
            r1.<init>(r0)
            r6.LIZLLL(r4, r1)
        L8f:
            X.1Ao9 r0 = r8.LJJIJIIJIL()
            if (r0 == 0) goto L98
            r0.play(r5)
        L98:
            return
        L99:
            r2 = r5
            goto L7a
        L9b:
            r0 = r5
            goto L82
        L9d:
            r1 = r5
            goto L3b
        L9f:
            r1 = r3
            goto L2a
        La1:
            r0 = 0
            goto L23
        La3:
            r4 = r5
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController.LJIILJJIL(com.ss.android.ugc.aweme.musicdsp.MDMediaStruct):void");
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIIIIZZ(C1337660knx context) {
        PageContext pageContextLJJIIJ;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str4 = context.LIZIZ;
        MusicPlayerService musicPlayerServiceLJ = iMusicPlayerServiceProviderLJIIZILJ.LJ(applicationContext);
        musicPlayerServiceLJ.LJJJJI((C2195471ApS) this.i.getValue());
        serviceCenter.LIZIZ(str4, InterfaceC2194661Ao9.class, musicPlayerServiceLJ);
        serviceCenter.LIZ(context.LIZIZ, InterfaceC2194801AoN.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJ(), new ALambdaS930S0100000_46(this, 690));
        serviceCenter.LIZIZ(context.LIZIZ, InterfaceC2195421ApN.class, iMusicPlayerServiceProviderLJIIZILJ.LIZIZ(this.f));
        serviceCenter.LIZIZ(context.LIZIZ, InterfaceC2197461Asf.class, iMusicPlayerServiceProviderLJIIZILJ.LJFF());
        if (this.f) {
            serviceCenter.LIZIZ(context.LIZIZ, ILunaPreloadService.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIIIZZ());
            serviceCenter.LIZIZ(context.LIZIZ, ICheckService.class, iMusicPlayerServiceProviderLJIIZILJ.LIZJ());
        }
        String str5 = context.LIZIZ;
        MusicMediaSessionService musicMediaSessionServiceLJIIL = iMusicPlayerServiceProviderLJIIZILJ.LJIIL(applicationContext);
        this.j = musicMediaSessionServiceLJIIL;
        serviceCenter.LIZIZ(str5, InterfaceC2195411ApM.class, musicMediaSessionServiceLJIIL);
        String str6 = context.LIZIZ;
        MusicListBackgroundPlayableControllerService musicListBackgroundPlayableControllerService = new MusicListBackgroundPlayableControllerService();
        this.f11421m = musicListBackgroundPlayableControllerService;
        serviceCenter.LIZIZ(str6, InterfaceC2197421Asb.class, musicListBackgroundPlayableControllerService);
        String str7 = context.LIZIZ;
        AudioFocusControllerService audioFocusControllerServiceLJIILLIIL = iMusicPlayerServiceProviderLJIIZILJ.LJIILLIIL(applicationContext, this.e);
        this.k = audioFocusControllerServiceLJIILLIIL;
        serviceCenter.LIZIZ(str7, InterfaceC2192601Akp.class, audioFocusControllerServiceLJIILLIIL);
        String str8 = context.LIZIZ;
        boolean z = this.f;
        if (z) {
            pageContextLJJIIJ = LJJIIJ();
        } else {
            pageContextLJJIIJ = null;
        }
        serviceCenter.LIZIZ(str8, InterfaceC2192231AkE.class, LJJIJ(z, pageContextLJJIIJ));
        String str9 = context.LIZIZ;
        HashMap map = new HashMap();
        C1337660knx c1337660knx = this.a;
        if (c1337660knx != null) {
            str = c1337660knx.LIZIZ;
        } else {
            str = null;
        }
        String strLIZ = C746110T8k.LIZ(str);
        String str10 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        map.put("page", strLIZ);
        C1337660knx c1337660knx2 = this.a;
        if (c1337660knx2 == null || (str2 = c1337660knx2.LIZJ) == null) {
            str2 = "";
        }
        map.put("queue_name", str2);
        C1337660knx c1337660knx3 = this.a;
        if (c1337660knx3 != null && (str3 = c1337660knx3.LIZLLL) != null) {
            str10 = str3;
        }
        map.put("enter_from", str10);
        if (this.f) {
            map.put("dsp_type", DspType.MINI.getType());
        }
        serviceCenter.LIZIZ(str9, InterfaceC2194211AnQ.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJJI(map, null));
        if (this.g) {
            String str11 = context.LIZIZ;
            C2194441Ann c2194441AnnLJII = iMusicPlayerServiceProviderLJIIZILJ.LJII();
            this.l = c2194441AnnLJII;
            serviceCenter.LIZIZ(str11, InterfaceC2191971Ajo.class, c2194441AnnLJII);
        }
        serviceCenter.LIZIZ(context.LIZIZ, InterfaceC2197451Ase.class, iMusicPlayerServiceProviderLJIIZILJ.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LIZIZ(long j, InterfaceC2199161AvP interfaceC2199161AvP) {
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJJIJIIJIL = LJJIJIIJIL();
        if (interfaceC2194661Ao9LJJIJIIJIL != null) {
            interfaceC2194661Ao9LJJIJIIJIL.LIZIZ(j, null);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void LIZLLL(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            interfaceC2194801AoNLJJIJIL.LIZLLL(c2194581Ao1, c18rh);
        }
    }

    @Override // X.InterfaceC2197641Asx
    public final void LJIIIZ(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            interfaceC2194801AoNLJJIJIL.LJIIIZ(c2194581Ao1, c18rh);
        }
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJIL(PlayMode playMode, boolean z) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        LJJI(playMode, z);
    }

    @Override // X.InterfaceC2197641Asx
    public final void LJJI(PlayMode mode, boolean z) {
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        DspPlaylist dspPlaylist;
        C2189241AfP c2189241AfPLJIIJJI;
        DspPlaylist dspPlaylist2;
        Intrinsics.checkNotNullParameter(mode, "mode");
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL2 = null;
        if (interfaceC2194801AoNLJJIJIL != null) {
            interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJJIJIL.LJIILIIL();
        } else {
            interfaceC2195061AonLJIILIIL = null;
        }
        if ((interfaceC2195061AonLJIILIIL instanceof DspPlaylist) && (dspPlaylist2 = (DspPlaylist) interfaceC2195061AonLJIILIIL) != null) {
            dspPlaylist2.LJIILL(mode);
        }
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL2 = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL2 == null || interfaceC2194801AoNLJJIJIL2.getPlayMode() != mode) {
            InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL3 = LJJIJIL();
            if (interfaceC2194801AoNLJJIJIL3 != null) {
                interfaceC2194801AoNLJJIJIL3.LJJIZ(mode);
            }
            InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL4 = LJJIJIL();
            if (interfaceC2194801AoNLJJIJIL4 != null) {
                interfaceC2195061AonLJIILIIL2 = interfaceC2194801AoNLJJIJIL4.LJIILIIL();
            }
            if ((interfaceC2195061AonLJIILIIL2 instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061AonLJIILIIL2) != null && (c2189241AfPLJIIJJI = dspPlaylist.LJIIJJI()) != null && c2189241AfPLJIIJJI.LIZ() && z) {
                Lazy lazy = MusicKVUtils.LIZ;
                MusicKVUtils.LJI(Integer.valueOf(mode.ordinal()), "KEY_MODE");
            }
        }
    }

    public MusicPlayerServiceController(boolean z, boolean z2, boolean z3) {
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    @Override // X.AbstractC2194491Ans, com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJJIIZ(Music music, HashMap<String, String> map, Function1<? super C2194581Ao1, Unit> function1) {
        String str;
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        List<C2194581Ao1> listLIZIZ;
        Object next;
        String str2;
        Intrinsics.checkNotNullParameter(music, "music");
        InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL = LJJIJIL();
        if (interfaceC2194801AoNLJJIJIL != null) {
            C1337660knx c1337660knx = this.a;
            C1920200zxX riskInfo = null;
            if (c1337660knx != null) {
                str = c1337660knx.LIZIZ;
            } else {
                str = null;
            }
            String strLIZ = C746110T8k.LIZ(str);
            String str3 = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            C1337660knx c1337660knx2 = this.a;
            if (c1337660knx2 != null && (str2 = c1337660knx2.LIZJ) != null) {
                str3 = str2;
            }
            C2194651Ao8 c2194651Ao8LIZ = C2194591Ao2.LIZ(strLIZ, str3, music);
            InterfaceC2194801AoN interfaceC2194801AoNLJJIJIL2 = LJJIJIL();
            if (interfaceC2194801AoNLJJIJIL2 != null && (interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJJIJIL2.LJIILIIL()) != null && (listLIZIZ = interfaceC2195061AonLJIILIIL.LIZIZ()) != null) {
                Iterator<T> it = listLIZIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C2194581Ao1) next).getId(), music.getMid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C2194581Ao1 c2194581Ao1 = (C2194581Ao1) next;
                if (c2194581Ao1 != null) {
                    riskInfo = c2194581Ao1.getRiskInfo();
                }
            }
            c2194651Ao8LIZ.setRiskInfo(riskInfo);
            if (map != null) {
                c2194651Ao8LIZ.LJIIIZ.putAll(map);
            }
            if (function1 != null) {
                function1.invoke(c2194651Ao8LIZ);
            }
            interfaceC2194801AoNLJJIJIL.LJJIJ(c2194651Ao8LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(java.util.Collection<? extends java.lang.Object> r14, X.C2189241AfP r15, X.C2194581Ao1 r16, java.lang.String r17, java.lang.Boolean r18) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController.LJJIFFI(java.util.Collection, X.1AfP, X.1Ao1, java.lang.String, java.lang.Boolean):void");
    }
}
