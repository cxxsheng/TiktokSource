package com.ss.android.ugc.aweme.player.sdk.psmv3.recycler;

import X.C20108113fI;
import X.C20108813fP;
import X.InterfaceC20110713fi;
import X.InterfaceC20110813fj;
import X.InterfaceC20110913fk;
import X.InterfaceC20111013fl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.psmv3.DynamicConfig;
import com.ss.android.ugc.aweme.player.sdk.psmv3.arch.DefaultSessionProvider;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS117S0400000_40;
import kotlin.jvm.internal.ALambdaS150S0110000_39;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public final class MultipleSessionRecycler implements InterfaceC20110913fk {
    public final PlaySessionConfig LIZ;
    public final InterfaceC20110713fi LIZIZ;
    public final C20108813fP LIZJ;
    public final Function1<PlaySessionV3, Unit> LIZLLL;
    public final Function1<PlaySessionV3, Unit> LJ;
    public final ArrayList<InterfaceC20110813fj> LJFF;

    @Override // X.InterfaceC20110913fk
    public final int type() {
        return 4;
    }

    @Override // X.InterfaceC20110713fi
    public final void release() {
        this.LIZJ.LIZ(AFLambdaS398S0000000_40.get$arr$(109));
        ((LinkedList) this.LIZJ.LIZJ).clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20110713fi
    public final PlaySessionV3 LIZIZ(PrepareData prepareData) {
        PlaySessionV3 playSessionV3LIZIZ;
        if (prepareData != null) {
            Iterator<InterfaceC20110813fj> it = this.LJFF.iterator();
            while (true) {
                if (it.hasNext()) {
                    InterfaceC20110813fj next = it.next();
                    if (!next.LIZIZ(prepareData)) {
                        String simpleName = next.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        C20108113fI.LIZIZ(simpleName, "should not take");
                        break;
                    }
                } else {
                    PlaySessionConfig playSessionConfig = this.LIZ;
                    if (playSessionConfig.LJIIIZ && prepareData.LJIIJJI) {
                        playSessionV3LIZIZ = (PlaySessionV3) this.LIZJ.LIZLLL();
                    } else if (!playSessionConfig.LIZJ) {
                        playSessionV3LIZIZ = (PlaySessionV3) this.LIZJ.LJ(AFLambdaS398S0000000_40.get$arr$(108));
                    } else {
                        Object objLJ = this.LIZJ.LJ(new ALambdaS924S0100000_40(prepareData, 208));
                        this.LJ.invoke(objLJ);
                        playSessionV3LIZIZ = (PlaySessionV3) objLJ;
                    }
                    if (playSessionV3LIZIZ == null) {
                        break;
                    }
                }
            }
            playSessionV3LIZIZ = this.LIZIZ.LIZIZ(prepareData);
        } else {
            playSessionV3LIZIZ = this.LIZIZ.LIZIZ(prepareData);
        }
        this.LIZLLL.invoke(playSessionV3LIZIZ);
        return playSessionV3LIZIZ;
    }

    @Override // X.InterfaceC20110913fk
    public final boolean LIZ(PlaySessionV3 playSessionV3) {
        boolean zOffer = false;
        if (playSessionV3 == null) {
            return false;
        }
        playSessionV3.LJIILLIIL();
        Iterator<InterfaceC20110813fj> it = this.LJFF.iterator();
        while (true) {
            if (it.hasNext()) {
                InterfaceC20110813fj next = it.next();
                if (!next.LIZ(playSessionV3)) {
                    String simpleName = next.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    C20108113fI.LIZIZ(simpleName, "should not put");
                    break;
                }
            } else {
                C20108813fP c20108813fP = this.LIZJ;
                if (!((LinkedList) c20108813fP.LIZJ).contains(playSessionV3)) {
                    if (((LinkedList) c20108813fP.LIZJ).size() >= c20108813fP.LIZ) {
                        C20108113fI.LIZIZ("CachePoolImpl", "try trim");
                        c20108813fP.LIZIZ.LIZ(c20108813fP, playSessionV3);
                    }
                    if (((LinkedList) c20108813fP.LIZJ).size() >= c20108813fP.LIZ) {
                        C20108113fI.LIZIZ("CachePoolImpl", "put failed because filled");
                    } else {
                        zOffer = ((LinkedList) c20108813fP.LIZJ).offer(playSessionV3);
                    }
                }
            }
        }
        C20108113fI.LIZ("MultipleSessionRecycler", new ALambdaS150S0110000_39(zOffer, playSessionV3, 5));
        C20108113fI.LIZ("MultipleSessionRecycler", new ALambdaS871S0100000_40(this, 230));
        if (!zOffer) {
            playSessionV3.LJIILL();
            playSessionV3.LJIILIIL();
        }
        return zOffer;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.13fQ] */
    public MultipleSessionRecycler(PlaySessionConfig playSessionConfig, DefaultSessionProvider sessionProvider) {
        Intrinsics.checkNotNullParameter(playSessionConfig, "playSessionConfig");
        Intrinsics.checkNotNullParameter(sessionProvider, "sessionProvider");
        this.LIZ = playSessionConfig;
        this.LIZIZ = sessionProvider;
        this.LIZJ = new C20108813fP(playSessionConfig.LJFF, new InterfaceC20111013fl<PlaySessionV3>() { // from class: X.13fQ
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20111013fl
            public final void LIZ(C20108813fP pool, Object obj) {
                C20072813Zb c20072813Zb;
                PlaySessionV3 put = (PlaySessionV3) obj;
                Intrinsics.checkNotNullParameter(pool, "pool");
                Intrinsics.checkNotNullParameter(put, "put");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start pool trim | pool : \n");
                sb.append(pool);
                C20108113fI.LIZIZ("MultipleSessionRecycler", StringBuilderCache.release(sb));
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                pool.LIZ(new ALambdaS117S0400000_40(put, (PlaySessionV3) booleanRef, (Ref.BooleanRef) new ArrayList(3), (ArrayList<Integer>) objectRef, (Ref.ObjectRef<PlaySessionV3>) 5));
                if (!booleanRef.element) {
                    T t2 = objectRef.element;
                    if (t2 != 0) {
                        pool.LIZIZ(t2);
                        C20072813Zb c20072813Zb2 = (C20072813Zb) objectRef.element;
                        if (c20072813Zb2 != null) {
                            c20072813Zb2.LJIILIIL();
                        }
                    }
                    if (pool.LIZJ() == 1 && (c20072813Zb = (C20072813Zb) pool.LIZLLL()) != null) {
                        c20072813Zb.LJIILIIL();
                    }
                }
            }
        });
        this.LIZLLL = AFLambdaS398S0000000_40.get$arr$(107);
        this.LJ = new ALambdaS924S0100000_40(this, 207);
        ArrayList<InterfaceC20110813fj> arrayList = new ArrayList<>();
        this.LJFF = arrayList;
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        DynamicConfig player_session_manager_v3_config = playerSettingCenter.getPLAYER_SESSION_MANAGER_V3_CONFIG();
        if (player_session_manager_v3_config.getDisableAudioRecycle()) {
            arrayList.add(new InterfaceC20110813fj() { // from class: X.13fe
                @Override // X.InterfaceC20110813fj
                public final boolean LIZ(PlaySessionV3 playSessionV3) {
                    if (playSessionV3 == null || playSessionV3.LJJI) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC20110813fj
                public final boolean LIZIZ(PrepareData prepareData) {
                    if (prepareData == null || prepareData.LJIIJJI) {
                        return false;
                    }
                    return true;
                }
            });
        }
        if (player_session_manager_v3_config.getDisable264Recycle()) {
            arrayList.add(new InterfaceC20110813fj() { // from class: X.13fa
                @Override // X.InterfaceC20110813fj
                public final boolean LIZ(PlaySessionV3 playSessionV3) {
                    if (playSessionV3 == null || playSessionV3.LJIILIIL != 1) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC20110813fj
                public final boolean LIZIZ(PrepareData prepareData) {
                    if (prepareData == null || prepareData.LJIIJ != 1) {
                        return false;
                    }
                    return true;
                }
            });
        }
        if (player_session_manager_v3_config.getDisable266Recycle()) {
            arrayList.add(new InterfaceC20110813fj() { // from class: X.13fZ
                @Override // X.InterfaceC20110813fj
                public final boolean LIZ(PlaySessionV3 playSessionV3) {
                    boolean z = false;
                    if (playSessionV3 != null && playSessionV3.LJIILIIL == 2) {
                        z = true;
                    }
                    return !z;
                }

                @Override // X.InterfaceC20110813fj
                public final boolean LIZIZ(PrepareData prepareData) {
                    boolean z = false;
                    if (prepareData != null && prepareData.LJIIJ == 2) {
                        z = true;
                    }
                    return !z;
                }
            });
        }
        if (player_session_manager_v3_config.getDisableSoftwareDecodeRecycle()) {
            arrayList.add(new InterfaceC20110813fj() { // from class: X.13fd
                @Override // X.InterfaceC20110813fj
                public final boolean LIZIZ(PrepareData prepareData) {
                    return true;
                }

                @Override // X.InterfaceC20110813fj
                public final boolean LIZ(PlaySessionV3 playSessionV3) {
                    if (playSessionV3 != null) {
                        return playSessionV3.LJIILJJIL;
                    }
                    return false;
                }
            });
        }
        if (player_session_manager_v3_config.getDisableSRRecycle()) {
            arrayList.add(new InterfaceC20110813fj() { // from class: X.13fR
                @Override // X.InterfaceC20110813fj
                public final boolean LIZIZ(PrepareData prepareData) {
                    return true;
                }

                @Override // X.InterfaceC20110813fj
                public final boolean LIZ(PlaySessionV3 playSessionV3) {
                    boolean z;
                    if (playSessionV3 != null && !playSessionV3.LJIIIIZZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sr : ");
                    sb.append(!z);
                    C20108113fI.LIZIZ("SRRule", StringBuilderCache.release(sb));
                    return z;
                }
            });
        }
        if (playerSettingCenter.getEnableForceNotReusePlayerSession()) {
            arrayList.add(new InterfaceC20110813fj() { // from class: X.13fS
                @Override // X.InterfaceC20110813fj
                public final boolean LIZIZ(PrepareData prepareData) {
                    return true;
                }

                @Override // X.InterfaceC20110813fj
                public final boolean LIZ(PlaySessionV3 playSessionV3) {
                    boolean z;
                    if (playSessionV3 != null && !playSessionV3.LJIJ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isForceNotReuse : ");
                    sb.append(!z);
                    C20108113fI.LIZIZ("ForceNotReuseRule", StringBuilderCache.release(sb));
                    return z;
                }
            });
        }
    }
}
