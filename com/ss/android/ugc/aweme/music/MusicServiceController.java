package com.ss.android.ugc.aweme.music;

import X.C1216400heN;
import X.C18RH;
import X.C2191711AjO;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C890410Ypg;
import X.InterfaceC2191971Ajo;
import X.InterfaceC2192231AkE;
import X.InterfaceC2192601Akp;
import X.InterfaceC2194211AnQ;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195411ApM;
import X.InterfaceC2197421Asb;
import X.InterfaceC2197451Ase;
import X.InterfaceC2197461Asf;
import X.InterfaceC2199061AvF;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.ILunaExtService;
import com.ss.android.ugc.aweme.dsp.luna.event.LunaAfterVipStatusChangedEvent;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaSearchPlaylist;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.musiclist.PlaylistProvider;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerControllerProvider;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MusicServiceController {
    public static final /* synthetic */ int LJJI = 0;
    public final String LIZ;
    public final C890410Ypg LIZIZ;
    public boolean LIZJ;
    public C1216400heN LIZLLL;
    public C1216400heN LJ;
    public InterfaceC2191971Ajo LJFF;
    public InterfaceC2195411ApM LJI;
    public InterfaceC2197461Asf LJII;
    public InterfaceC2197421Asb LJIIIIZZ;
    public InterfaceC2197451Ase LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public PlayMode LJIILIIL;
    public InterfaceC2192231AkE LJIILJJIL;
    public InterfaceC2194211AnQ LJIILL;
    public InterfaceC2192601Akp LJIILLIIL;
    public AbsLunaMinibarView LJIIZILJ;
    public boolean LJIJ;
    public Boolean LJIJI;
    public PageContext LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final HashMap<String, String> LJJ;

    public MusicServiceController() {
        this(0);
    }

    public final C2194581Ao1 LIZJ() {
        InterfaceC2194801AoN interfaceC2194801AoNLJFF = LJFF();
        if (interfaceC2194801AoNLJFF != null) {
            return interfaceC2194801AoNLJFF.getCurrent();
        }
        return null;
    }

    public final InterfaceC2195411ApM LIZLLL() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.LIZ;
        serviceCenter.getClass();
        return (InterfaceC2195411ApM) ServiceCenter.LIZLLL(InterfaceC2195411ApM.class, str);
    }

    public final InterfaceC2194661Ao9 LJ() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.LIZ;
        serviceCenter.getClass();
        return (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
    }

    public final InterfaceC2194801AoN LJFF() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.LIZ;
        serviceCenter.getClass();
        return (InterfaceC2194801AoN) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
    }

    public final void LJIIIIZZ() {
        PlaybackState playbackStateLIZ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2 = LJ();
        if (interfaceC2194661Ao9LJ2 != null) {
            playbackStateLIZ = interfaceC2194661Ao9LJ2.LIZ();
        } else {
            playbackStateLIZ = null;
        }
        if (playbackStateLIZ != PlaybackState.PLAYBACK_STATE_STOPPED && (interfaceC2194661Ao9LJ = LJ()) != null) {
            interfaceC2194661Ao9LJ.pause(null);
        }
    }

    public final void LJIIL() {
        PlaybackState playbackStateLIZ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2 = LJ();
        if (interfaceC2194661Ao9LJ2 != null) {
            playbackStateLIZ = interfaceC2194661Ao9LJ2.LIZ();
        } else {
            playbackStateLIZ = null;
        }
        if (playbackStateLIZ != PlaybackState.PLAYBACK_STATE_STOPPED && (interfaceC2194661Ao9LJ = LJ()) != null) {
            interfaceC2194661Ao9LJ.stop(null);
        }
    }

    public final void LJIIJ() {
        this.LIZJ = true;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = LJ();
        if (interfaceC2194661Ao9LJ != null) {
            interfaceC2194661Ao9LJ.LJJJJZ((C2191711AjO) this.LJIJJLI.getValue());
        }
        String str = this.LIZ;
        ServiceCenter.LIZ.getClass();
        ServiceCenter.LJ(str);
        if (this.LIZIZ.LIZ) {
            IMusicPlayerControllerProvider iMusicPlayerControllerProvider = (IMusicPlayerControllerProvider) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IMusicPlayerControllerProvider.class));
            if (iMusicPlayerControllerProvider != null) {
                iMusicPlayerControllerProvider.removeMiniLunaPlayerTracker(this);
            }
            EventBusWrapper.unregister(this);
        }
    }

    public final void LJII() {
        this.LJIIL = true;
        String str = this.LIZ;
        ServiceCenter.LIZ.getClass();
        this.LJFF = (InterfaceC2191971Ajo) ServiceCenter.LJFF(InterfaceC2191971Ajo.class, str);
        this.LJI = (InterfaceC2195411ApM) ServiceCenter.LJFF(InterfaceC2195411ApM.class, str);
        this.LJII = (InterfaceC2197461Asf) ServiceCenter.LJFF(InterfaceC2197461Asf.class, str);
        this.LJIIIIZZ = (InterfaceC2197421Asb) ServiceCenter.LJFF(InterfaceC2197421Asb.class, str);
        this.LJIILLIIL = (InterfaceC2192601Akp) ServiceCenter.LJFF(InterfaceC2192601Akp.class, str);
        this.LJIIIZ = (InterfaceC2197451Ase) ServiceCenter.LJFF(InterfaceC2197451Ase.class, str);
        if (!this.LIZIZ.LIZ) {
            this.LJIILIIL = PlayMode.LIST_LOOP;
            InterfaceC2194801AoN interfaceC2194801AoNLJFF = LJFF();
            if (interfaceC2194801AoNLJFF != null) {
                interfaceC2194801AoNLJFF.LJJIZ(this.LJIILIIL);
            }
        }
    }

    public /* synthetic */ MusicServiceController(int i) {
        this("search", new C890410Ypg(false));
    }

    public final void LIZ(InterfaceC2199061AvF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = LJ();
        if (interfaceC2194661Ao9LJ != null) {
            interfaceC2194661Ao9LJ.LJJJJI(listener);
        }
    }

    public final void LJIIJJI(AbsLunaMinibarView absLunaMinibarView) {
        C2194521Anv c2194521Anv;
        this.LJIIZILJ = absLunaMinibarView;
        if (absLunaMinibarView != null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = LJ();
            if (interfaceC2194661Ao9LJ != null) {
                interfaceC2194661Ao9LJ.LJJJJI((C2191711AjO) this.LJIJJLI.getValue());
            }
            InterfaceC2194801AoN interfaceC2194801AoNLJFF = LJFF();
            if (interfaceC2194801AoNLJFF != null) {
                interfaceC2194801AoNLJFF.addMusicQueueListener((MusicServiceController$miniBarQueueListener$2$1) this.LJIL.getValue());
            }
            C2194581Ao1 c2194581Ao1LIZJ = LIZJ();
            if ((c2194581Ao1LIZJ instanceof MDLunaDataSource) && (c2194521Anv = (C2194521Anv) c2194581Ao1LIZJ) != null) {
                absLunaMinibarView.bind(c2194521Anv);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2 = LJ();
        if (interfaceC2194661Ao9LJ2 != null) {
            interfaceC2194661Ao9LJ2.LJJJJZ((C2191711AjO) this.LJIJJLI.getValue());
        }
        InterfaceC2194801AoN interfaceC2194801AoNLJFF2 = LJFF();
        if (interfaceC2194801AoNLJFF2 != null) {
            interfaceC2194801AoNLJFF2.removeMusicQueueListener((MusicServiceController$miniBarQueueListener$2$1) this.LJIL.getValue());
        }
    }

    public final void onLunaAfterVipStatusChangedEvent(LunaAfterVipStatusChangedEvent event) {
        C2194581Ao1 current;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC2194801AoN interfaceC2194801AoNLJFF = LJFF();
        PlaybackState playbackStateLIZ = null;
        if (interfaceC2194801AoNLJFF != null) {
            current = interfaceC2194801AoNLJFF.getCurrent();
        } else {
            current = null;
        }
        if (!(current instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) current) == null || (lunaOriginData = mDLunaDataSource.getLunaOriginData()) == null || lunaOriginData.getPlayerInfoVideoModelDelegate() == null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJ3 = LJ();
            if (interfaceC2194661Ao9LJ3 != null) {
                playbackStateLIZ = interfaceC2194661Ao9LJ3.LIZ();
            }
            boolean z = true;
            if (playbackStateLIZ != PlaybackState.PLAYBACK_STATE_PLAYING && ((interfaceC2194661Ao9LJ2 = LJ()) == null || !interfaceC2194661Ao9LJ2.LJIIJJI())) {
                z = false;
            }
            InterfaceC2194801AoN interfaceC2194801AoNLJFF2 = LJFF();
            if (interfaceC2194801AoNLJFF2 != null) {
                interfaceC2194801AoNLJFF2.LIZLLL(current, new C18RH("vip status change"));
            }
            if (z && (interfaceC2194661Ao9LJ = LJ()) != null) {
                interfaceC2194661Ao9LJ.play(new C18RH("vip status change"));
            }
        }
    }

    public final void LJI(List list) {
        String str;
        String str2;
        String str3;
        ILunaExtService iLunaExtService = (ILunaExtService) ServiceManagerExt.getOrNull(ILunaExtService.class);
        if (iLunaExtService != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Track track = (Track) it.next();
                track.setMediaType(NetMediaType.TRACK);
                MDLunaDataSource mDLunaDataSource = iLunaExtService.getMDLunaDataSource(track);
                if (mDLunaDataSource != null) {
                    arrayList.add(mDLunaDataSource);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                String str4 = null;
                if (!it2.hasNext()) {
                    break;
                }
                C2194521Anv c2194521Anv = (C2194521Anv) it2.next();
                c2194521Anv.setSourceQueue("single");
                try {
                    C1216400heN c1216400heN = this.LIZLLL;
                    if (c1216400heN != null) {
                        str = c1216400heN.LIZLLL;
                        str4 = c1216400heN.LJ;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str4)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("search_id", str);
                        jSONObject.put("search_result_id", str4);
                        C1216400heN c1216400heN2 = this.LIZLLL;
                        String str5 = "";
                        if (c1216400heN2 == null || (str2 = c1216400heN2.LJII) == null) {
                            str2 = "";
                        }
                        jSONObject.put("search_keyword", str2);
                        C1216400heN c1216400heN3 = this.LIZLLL;
                        if (c1216400heN3 != null && (str3 = c1216400heN3.LIZIZ) != null) {
                            str5 = str3;
                        }
                        jSONObject.put("enter_from", str5);
                        c2194521Anv.LJIJJLI.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.mus12", "innpl", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            InterfaceC2194801AoN interfaceC2194801AoNLJFF = LJFF();
            if (interfaceC2194801AoNLJFF != null) {
                LunaSearchPlaylist lunaSearchPlaylistLIZ = PlaylistProvider.LIZJ().LIZ(arrayList);
                if (arrayList.size() > 1) {
                    lunaSearchPlaylistLIZ.setHasMore(true);
                }
                interfaceC2194801AoNLJFF.LJJJJZI(lunaSearchPlaylistLIZ);
                PlayMode playMode = PlayMode.LIST_LOOP;
                this.LJIILIIL = playMode;
                interfaceC2194801AoNLJFF.LJJIZ(playMode);
            }
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = LJ();
            if (interfaceC2194661Ao9LJ != null) {
                interfaceC2194661Ao9LJ.play(null);
            }
            InterfaceC2195411ApM interfaceC2195411ApMLIZLLL = LIZLLL();
            if (interfaceC2195411ApMLIZLLL != null) {
                interfaceC2195411ApMLIZLLL.LJJIII(this.LJIIJJI);
                return;
            }
            return;
        }
        EnsureManager.ensureNotReachHere("get ILunaExtService failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1216400heN r18) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.MusicServiceController.LIZIZ(X.0heN):void");
    }

    public MusicServiceController(String nameSpace, C890410Ypg lunaConfig) {
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
        Intrinsics.checkNotNullParameter(lunaConfig, "lunaConfig");
        this.LIZ = nameSpace;
        this.LIZIZ = lunaConfig;
        this.LIZJ = true;
        this.LJIIJJI = true;
        this.LJIILIIL = PlayMode.SINGLE_LOOP;
        this.LJIJ = true;
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 921));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 920));
        this.LJJ = new HashMap<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(final com.ss.android.ugc.aweme.music.model.Music r6, com.ss.android.ugc.aweme.player.queue.PlayMode r7, boolean r8) {
        /*
            r5 = this;
            java.lang.String r0 = "music"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "playMode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.1Ao9 r0 = r5.LJ()
            r3 = 0
            if (r0 == 0) goto L14
            r0.stop(r3)
        L14:
            if (r8 == 0) goto L75
            X.0heN r0 = r5.LIZLLL
            if (r0 == 0) goto L73
            java.lang.String r1 = r0.LJI
        L1c:
            java.lang.String r0 = "search_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L32
            X.0heN r0 = r5.LIZLLL
            if (r0 == 0) goto L71
            java.lang.String r1 = r0.LJI
        L2a:
            java.lang.String r0 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L75
        L32:
            X.1AkE r4 = r5.LJIILJJIL
            if (r4 == 0) goto L3f
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter r2 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZ
            java.lang.String r1 = r5.LIZ
            java.lang.Class<X.1AkE> r0 = X.InterfaceC2192231AkE.class
            r2.LIZIZ(r1, r0, r4)
        L3f:
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter r2 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZ
            java.lang.String r1 = r5.LIZ
            java.lang.Class<X.1AnQ> r0 = X.InterfaceC2194211AnQ.class
            r2.getClass()
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LJFF(r0, r1)
            X.1AoN r1 = r5.LJFF()
            if (r1 == 0) goto L65
            X.1AoA r0 = new X.1AoA
            r0.<init>(r5, r6)
            r1.LJJJJZI(r0)
            r1.LJJIZ(r7)
            X.1Ao9 r0 = r5.LJ()
            if (r0 == 0) goto L65
            r0.play(r3)
        L65:
            X.1ApM r1 = r5.LIZLLL()
            if (r1 == 0) goto L70
            boolean r0 = r5.LJIIJJI
            r1.LJJIII(r0)
        L70:
            return
        L71:
            r1 = r3
            goto L2a
        L73:
            r1 = r3
            goto L1c
        L75:
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter r2 = com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LIZ
            java.lang.String r1 = r5.LIZ
            java.lang.Class<X.1AkE> r0 = X.InterfaceC2192231AkE.class
            r2.getClass()
            com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter.LJFF(r0, r1)
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.MusicServiceController.LJIIIZ(com.ss.android.ugc.aweme.music.model.Music, com.ss.android.ugc.aweme.player.queue.PlayMode, boolean):void");
    }
}
