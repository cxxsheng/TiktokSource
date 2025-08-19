package com.ss.android.ugc.aweme.music.core.player;

import X.AbstractC20284114Ii;
import X.C101L;
import X.C101M;
import X.C101N;
import X.C13HU;
import X.C14IP;
import X.C14IU;
import X.C14IW;
import X.C14J1;
import X.C14J3;
import X.C19902912nI;
import X.C19903012nJ;
import X.C1DQ2;
import X.C1DQS;
import X.C20144913lE;
import X.C20145613lL;
import X.C20148513lo;
import X.C20283714Ie;
import X.C20283914Ig;
import X.C20284014Ih;
import X.C20285214It;
import X.C960310azK;
import X.InterfaceC20283814If;
import X.InterfaceC20284914Iq;
import X.InterfaceC20285014Ir;
import X.InterfaceC20285614Ix;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.ab.ToolMusicPlayerAsync;
import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader;
import com.ss.android.ugc.aweme.music.expect.IMusicPlayerExternalSettings;
import com.ss.android.ugc.aweme.music.tracker.PlayerType;
import com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.UniMusicPlaySession;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class UniMusicPlayerBizScene implements C1DQ2 {
    public final C20283714Ie LIZ;
    public final C20148513lo LIZIZ;
    public InterfaceC20284914Iq LIZJ;
    public InterfaceC20285014Ir LIZLLL;
    public C14IU LJ;
    public long LJFF;
    public final Lazy LJI;

    @Override // X.C1DQ2
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.C1DQ2
    public final void LJIIIIZZ() {
    }

    @Override // X.C1DQ2
    public final void LIZIZ() {
        InterfaceC20283814If interfaceC20283814If = this.LIZ.LIZJ;
        if (interfaceC20283814If != null) {
            interfaceC20283814If.pause();
        }
    }

    @Override // X.C1DQ2
    public final int LJFF() {
        InterfaceC20283814If interfaceC20283814If = this.LIZ.LIZJ;
        if (interfaceC20283814If != null) {
            return interfaceC20283814If.LIZIZ();
        }
        return -1;
    }

    @Override // X.C1DQ2
    public final int duration() {
        InterfaceC20283814If interfaceC20283814If = this.LIZ.LIZJ;
        if (interfaceC20283814If != null) {
            return interfaceC20283814If.LJFF();
        }
        return 0;
    }

    @Override // X.C1DQ2
    public final boolean isPlaying() {
        InterfaceC20283814If interfaceC20283814If = this.LIZ.LIZJ;
        if (interfaceC20283814If != null && interfaceC20283814If.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // X.C1DQ2
    public final void pause() {
        InterfaceC20283814If interfaceC20283814If = this.LIZ.LIZJ;
        if (interfaceC20283814If != null) {
            interfaceC20283814If.stop();
        }
    }

    @Override // X.C1DQ2
    public final void resume() {
        InterfaceC20283814If interfaceC20283814If = this.LIZ.LIZJ;
        if (interfaceC20283814If != null) {
            interfaceC20283814If.play();
        }
    }

    public final void onRenderStartEvent() {
        InterfaceC20283814If interfaceC20283814If;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJFF;
        C1DQS c1dqs = C13HU.LIZ;
        C20283714Ie c20283714Ie = this.LIZ;
        String strLIZLLL = null;
        if (c20283714Ie != null && (interfaceC20283814If = c20283714Ie.LIZJ) != null) {
            strLIZLLL = interfaceC20283814If.LIZLLL();
        }
        C13HU.LIZIZ(new C19902912nI(strLIZLLL, PlayerType.MULTI_INSTANCE, Integer.valueOf((int) jElapsedRealtime)));
    }

    @Override // X.C1DQ2
    public final void release() {
        C20283714Ie c20283714Ie = this.LIZ;
        c20283714Ie.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[UniMusicPlayerManager] bizScene: ");
        sb.append(c20283714Ie.LIZ.LIZ);
        sb.append(" | releaseAllSession");
        C20285214It.LIZJ(StringBuilderCache.release(sb));
        Iterator<Map.Entry<String, InterfaceC20283814If>> it = c20283714Ie.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            c20283714Ie.LIZ(it.next().getKey());
        }
        c20283714Ie.LIZIZ.clear();
        c20283714Ie.LIZJ = null;
        c20283714Ie.LIZLLL = null;
        c20283714Ie.LJ = null;
        this.LJ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    @Override // X.C1DQ2
    public final void LIZ(InterfaceC20284914Iq interfaceC20284914Iq) {
        this.LIZJ = interfaceC20284914Iq;
    }

    @Override // X.C1DQ2
    public final void LIZLLL(InterfaceC20285014Ir interfaceC20285014Ir) {
        this.LIZLLL = interfaceC20285014Ir;
    }

    @Override // X.C1DQ2
    public final void LJII(C14IU c14iu) {
        this.LJ = c14iu;
    }

    public final void onBufferingUpdateEvent(int i) {
        if (i == 100) {
            this.LIZIZ.getClass();
            C20145613lL.LIZ.LIZIZ.set(0);
        }
    }

    public UniMusicPlayerBizScene(String bizScene) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        C20148513lo c20148513lo = new C20148513lo();
        this.LIZIZ = c20148513lo;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        C101M c101m = new C101M(c20148513lo);
        IMusicPlayerExternalSettings iMusicPlayerExternalSettings = (IMusicPlayerExternalSettings) ServiceManagerExt.getOrNull(IMusicPlayerExternalSettings.class);
        if (iMusicPlayerExternalSettings != null) {
            fValueOf = Float.valueOf(iMusicPlayerExternalSettings.LIZ());
        } else {
            fValueOf = null;
        }
        C101N c101n = new C101N(bizScene, applicationContext, c101m, new C101L(fValueOf, ((Boolean) ToolMusicPlayerAsync.LIZ.getValue()).booleanValue()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create scene: ");
        sb.append(c101n.LIZ);
        C20285214It.LIZJ(StringBuilderCache.release(sb));
        this.LIZ = new C20283714Ie(c101n);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 198));
    }

    @Override // X.C1DQ2
    public final void LJI(C14IP musicPlayModel, boolean z) {
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        LJIIJ(0, 0, musicPlayModel, z);
    }

    @Override // X.C1DQ2
    public final void LJIIIZ(int i, final C14IW c14iw) {
        C20283714Ie c20283714Ie = this.LIZ;
        InterfaceC20285614Ix interfaceC20285614Ix = new InterfaceC20285614Ix() { // from class: X.14Ik
            @Override // X.InterfaceC20285614Ix
            public final void onCompletion(boolean z) {
                C14IW c14iw2 = c14iw;
                if (c14iw2 != null) {
                    c14iw2.onCompletion(z);
                }
            }
        };
        InterfaceC20283814If interfaceC20283814If = c20283714Ie.LIZJ;
        if (interfaceC20283814If != null) {
            interfaceC20283814If.LIZJ(i, interfaceC20285614Ix);
        }
    }

    @Override // X.C1DQ2
    public final void setVolume(float f, float f2) {
        InterfaceC20283814If interfaceC20283814If = this.LIZ.LIZJ;
        if (interfaceC20283814If != null) {
            interfaceC20283814If.setVolume(f, f2);
        }
    }

    public final void onPlayFailedEvent(Integer num, String str) {
        InterfaceC20283814If interfaceC20283814If;
        C1DQS c1dqs = C13HU.LIZ;
        C20283714Ie c20283714Ie = this.LIZ;
        String strLIZLLL = null;
        if (c20283714Ie != null && (interfaceC20283814If = c20283714Ie.LIZJ) != null) {
            strLIZLLL = interfaceC20283814If.LIZLLL();
        }
        C13HU.LIZ(new C19903012nJ(strLIZLLL, str, num, PlayerType.MULTI_INSTANCE));
    }

    @Override // X.C1DQ2
    public final void LJ(int i, int i2, boolean z, final C14IW c14iw) {
        C20283714Ie c20283714Ie = this.LIZ;
        C960310azK c960310azK = new C960310azK(i, i2, z);
        InterfaceC20283814If interfaceC20283814If = c20283714Ie.LIZJ;
        if (interfaceC20283814If != null) {
            interfaceC20283814If.LJ(c960310azK);
        }
        C20283714Ie c20283714Ie2 = this.LIZ;
        InterfaceC20285614Ix interfaceC20285614Ix = new InterfaceC20285614Ix() { // from class: X.14Il
            @Override // X.InterfaceC20285614Ix
            public final void onCompletion(boolean z2) {
                C14IW c14iw2 = c14iw;
                if (c14iw2 != null) {
                    c14iw2.onCompletion(z2);
                }
            }
        };
        InterfaceC20283814If interfaceC20283814If2 = c20283714Ie2.LIZJ;
        if (interfaceC20283814If2 != null) {
            interfaceC20283814If2.LIZJ(i, interfaceC20285614Ix);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.14J0] */
    @Override // X.C1DQ2
    public final void LJIIJ(int i, int i2, C14IP musicPlayModel, boolean z) {
        String str;
        AbstractC20284114Ii c20284014Ih;
        AbstractC20284114Ii abstractC20284114Ii;
        String strRelease;
        String str2;
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        TTMusicFileLoader tTMusicFileLoader = this.LIZIZ.LIZ;
        if (tTMusicFileLoader != null) {
            tTMusicFileLoader.LIZIZ();
        }
        this.LIZIZ.getClass();
        C20144913lE c20144913lE = C20145613lL.LIZ;
        c20144913lE.LIZ.set(1);
        c20144913lE.LIZIZ.set(0);
        C960310azK c960310azK = new C960310azK(i, i2, z);
        this.LJFF = SystemClock.elapsedRealtime();
        final C20283714Ie c20283714Ie = this.LIZ;
        String str3 = musicPlayModel.LIZ;
        String strLIZ = null;
        if (str3 != null && str3.length() > 0) {
            List<String> list = musicPlayModel.LIZIZ;
            if (list != null && (true ^ list.isEmpty())) {
                List<String> list2 = musicPlayModel.LIZIZ;
                if (list2 != null) {
                    str2 = list2.get(0);
                } else {
                    str2 = null;
                }
                String str4 = musicPlayModel.LJII;
                Intrinsics.checkNotNullExpressionValue(str4, "getMusicId(...)");
                strRelease = C14J3.LIZ(str2, str4, musicPlayModel.LJIIIIZZ);
            } else {
                strRelease = musicPlayModel.LJII;
                if (strRelease == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("local_");
                    String str5 = musicPlayModel.LIZ;
                    if (str5 == null) {
                        str5 = "default";
                    }
                    sb.append(str5);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            c20284014Ih = new C20283914Ig(strRelease, musicPlayModel.LIZ);
        } else {
            List<String> list3 = musicPlayModel.LIZIZ;
            if (list3 != null) {
                str = list3.get(0);
            } else {
                str = null;
            }
            String str6 = musicPlayModel.LJII;
            Intrinsics.checkNotNullExpressionValue(str6, "getMusicId(...)");
            String strLIZ2 = C14J3.LIZ(str, str6, musicPlayModel.LJIIIIZZ);
            List<String> list4 = musicPlayModel.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(list4, "getUrlList(...)");
            c20284014Ih = new C20284014Ih(strLIZ2, list4, musicPlayModel.LJI);
        }
        c20283714Ie.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[UniMusicPlayerManager] bizScene: ");
        sb2.append(c20283714Ie.LIZ.LIZ);
        sb2.append(" | play: ");
        sb2.append(c20284014Ih.LIZ());
        C20285214It.LIZJ(StringBuilderCache.release(sb2));
        if (c20283714Ie.LIZLLL != null) {
            String strLIZ3 = c20284014Ih.LIZ();
            AbstractC20284114Ii abstractC20284114Ii2 = c20283714Ie.LIZLLL;
            if (abstractC20284114Ii2 != null) {
                strLIZ = abstractC20284114Ii2.LIZ();
            }
            if (!Intrinsics.areEqual(strLIZ3, strLIZ) && (abstractC20284114Ii = c20283714Ie.LIZLLL) != null) {
                c20283714Ie.LIZ(abstractC20284114Ii.LIZ());
            }
        }
        String strLIZ4 = c20284014Ih.LIZ();
        InterfaceC20283814If interfaceC20283814If = c20283714Ie.LIZIZ.get(strLIZ4);
        InterfaceC20283814If interfaceC20283814If2 = interfaceC20283814If;
        if (interfaceC20283814If == null) {
            C101N config = c20283714Ie.LIZ;
            Intrinsics.checkNotNullParameter(config, "config");
            UniMusicPlaySession uniMusicPlaySession = new UniMusicPlaySession(config);
            uniMusicPlaySession.LJI(new C14J1() { // from class: X.14J0
                @Override // X.C14J1
                public final void LIZ() {
                    C14J1 c14j1 = c20283714Ie.LJ;
                    if (c14j1 != null) {
                        c14j1.LIZ();
                    }
                }

                @Override // X.C14J1
                public final void LIZIZ() {
                    C14J1 c14j1 = c20283714Ie.LJ;
                    if (c14j1 != null) {
                        c14j1.LIZIZ();
                    }
                }

                @Override // X.C14J1
                public final void LIZJ() {
                    C14J1 c14j1 = c20283714Ie.LJ;
                    if (c14j1 != null) {
                        c14j1.LIZJ();
                    }
                }

                @Override // X.C14J1
                public final void LJ() {
                    C14J1 c14j1 = c20283714Ie.LJ;
                    if (c14j1 != null) {
                        c14j1.LJ();
                    }
                }

                @Override // X.C14J1
                public final void onPrepared() {
                    C14J1 c14j1 = c20283714Ie.LJ;
                    if (c14j1 != null) {
                        c14j1.onPrepared();
                    }
                }

                @Override // X.C14J1
                public final void LIZLLL(int i3) {
                    C14J1 c14j1 = c20283714Ie.LJ;
                    if (c14j1 != null) {
                        c14j1.LIZLLL(i3);
                    }
                }

                @Override // X.C14J1
                public final void LJFF(int i3) {
                    C14J1 c14j1 = c20283714Ie.LJ;
                    if (c14j1 != null) {
                        c14j1.LJFF(i3);
                    }
                }

                @Override // X.C14J1
                public final void onError(Integer num, String str7) {
                    int iIntValue;
                    C14J1 c14j1 = c20283714Ie.LJ;
                    if (c14j1 != null) {
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        if (str7 == null) {
                            str7 = "";
                        }
                        c14j1.onError(numValueOf, str7);
                    }
                }
            });
            c20283714Ie.LIZIZ.put(strLIZ4, uniMusicPlaySession);
            interfaceC20283814If2 = uniMusicPlaySession;
        }
        interfaceC20283814If2.LIZ(c20284014Ih);
        interfaceC20283814If2.LJ(c960310azK);
        interfaceC20283814If2.play();
        c20283714Ie.LIZLLL = c20284014Ih;
        c20283714Ie.LIZJ = interfaceC20283814If2;
        C20283714Ie c20283714Ie2 = this.LIZ;
        C14J1 listener = (C14J1) this.LJI.getValue();
        c20283714Ie2.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        c20283714Ie2.LJ = listener;
    }
}
