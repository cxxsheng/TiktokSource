package com.ss.android.ugc.aweme.base.module.player;

import X.C012O;
import X.C0LOC;
import X.C0Y1C;
import X.C0Y5E;
import X.C0YVD;
import X.C0YWY;
import X.C0YYD;
import X.C1181120gjT;
import X.C888870YnC;
import X.InterfaceC20176913qO;
import X.InterfaceC872300Y3t;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.adapter.FlowFeedPlayerHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoPlayer {
    public final Context LIZ;
    public final InterfaceC872300Y3t LIZIZ;
    public final KeepSurfaceTextureView LIZJ;
    public Aweme LIZLLL;
    public boolean LJ;
    public final C0Y5E LJFF;
    public final C0YWY LJI;
    public final PlayStatusHelper LJII;
    public IPlayerManager LJIIIIZZ;
    public p LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final VideoSurfaceHolderImpl LJIIL;

    public final Aweme LIZJ() {
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    public final boolean LIZLLL() {
        return ((Boolean) this.LJIIJ.getValue()).booleanValue();
    }

    public final void LJFF() {
        Integer numValueOf;
        if (LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[pause] playVideoHelper:");
            C0YWY c0ywy = this.LJI;
            if (c0ywy != null) {
                numValueOf = Integer.valueOf(c0ywy.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(' ');
            sb.append(C0YYD.LIZ(LIZJ()));
            sb.append(' ');
            C888870YnC.LIZ(1);
            sb.append("notDebug");
            C1181120gjT.LIZ("SearchVideoPlayer", StringBuilderCache.release(sb));
        }
        C0YWY c0ywy2 = this.LJI;
        if (c0ywy2 != null) {
            c0ywy2.LJIIIIZZ();
        }
    }

    public final void LJIIIIZZ() {
        Integer numValueOf;
        if (LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[resume] playVideoHelper:");
            C0YWY c0ywy = this.LJI;
            if (c0ywy != null) {
                numValueOf = Integer.valueOf(c0ywy.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(' ');
            sb.append(C0YYD.LIZ(LIZJ()));
            sb.append(' ');
            C888870YnC.LIZ(1);
            sb.append("notDebug");
            C1181120gjT.LIZ("SearchVideoPlayer", StringBuilderCache.release(sb));
        }
        C0YWY c0ywy2 = this.LJI;
        if (c0ywy2 != null) {
            c0ywy2.LJIIJ();
        }
    }

    public final IPlayerManager LJ() {
        Integer numValueOf;
        String strRelease;
        Integer numValueOf2;
        Integer numValueOf3;
        IPlayerManager iPlayerManagerLIZ;
        IPlayerManager iPlayerManager;
        String aid;
        IPlayerManager iPlayerManager2;
        IPlayerManager iPlayerManager3 = this.LJIIIIZZ;
        Integer numValueOf4 = null;
        if (iPlayerManager3 != null) {
            numValueOf = Integer.valueOf(iPlayerManager3.hashCode());
        } else {
            numValueOf = null;
        }
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            this.LJIIIIZZ = FlowFeedPlayerHolder.instance.getFlowFeedPlayer(this.LIZ);
            strRelease = "搜索页播放是否使用单例播放器";
        } else if (this.LJIIIIZZ == null) {
            p pVar = this.LJIIIZ;
            if (pVar != null && (iPlayerManagerLIZ = pVar.LJI) != null && !this.LJ) {
                strRelease = "from shareInfo";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("allocPlayer shareInfo:");
                if (pVar != null) {
                    numValueOf2 = Integer.valueOf(pVar.hashCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" shareInfo.player:");
                if (pVar != null && (iPlayerManager2 = pVar.LJI) != null) {
                    numValueOf3 = Integer.valueOf(iPlayerManager2.hashCode());
                } else {
                    numValueOf3 = null;
                }
                sb.append(numValueOf3);
                strRelease = StringBuilderCache.release(sb);
                if (pVar != null && (iPlayerManager = pVar.LJI) != null && this.LJ) {
                    int i = C0YVD.LIZJ;
                    C0LOC.LIZ.LIZIZ(iPlayerManager);
                    q qVar = q.a.LIZ;
                    String identifier = this.LIZIZ.getIdentifier();
                    Aweme awemeLIZJ = LIZJ();
                    if (awemeLIZJ != null) {
                        aid = awemeLIZJ.getAid();
                    } else {
                        aid = null;
                    }
                    qVar.LJ(p.LIZ(identifier, aid));
                }
                int i2 = C0YVD.LIZJ;
                iPlayerManagerLIZ = C0LOC.LIZ.LIZ();
            }
            this.LJIIIIZZ = iPlayerManagerLIZ;
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[obtainPlayer] currentPlayer:");
        sb2.append(numValueOf);
        sb2.append(" player:");
        IPlayerManager iPlayerManager4 = this.LJIIIIZZ;
        if (iPlayerManager4 != null) {
            numValueOf4 = Integer.valueOf(iPlayerManager4.hashCode());
        }
        sb2.append(numValueOf4);
        sb2.append(' ');
        sb2.append(strRelease);
        C1181120gjT.LIZ("SearchVideoPlayer", StringBuilderCache.release(sb2));
        return this.LJIIIIZZ;
    }

    public final void LIZ(OnUIPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0Y5E c0y5e = this.LJFF;
        c0y5e.getClass();
        if (!c0y5e.a.contains(listener)) {
            c0y5e.a.add(listener);
        }
    }

    public final void LJI(Aweme aweme) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[play] playVideoHelper:");
            C0YWY c0ywy = this.LJI;
            if (c0ywy != null) {
                numValueOf = Integer.valueOf(c0ywy.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(' ');
            sb.append(C0YYD.LIZ(aweme));
            sb.append(' ');
            C888870YnC.LIZ(1);
            sb.append("notDebug");
            C1181120gjT.LIZ("SearchVideoPlayer", StringBuilderCache.release(sb));
        }
        C0YWY c0ywy2 = this.LJI;
        if (c0ywy2 != null) {
            c0ywy2.LJIILJJIL(LJ());
        }
        C0YWY c0ywy3 = this.LJI;
        if (c0ywy3 != null) {
            c0ywy3.LJIIJ();
        }
    }

    public final void LJII(boolean z) {
        IPlayerManager iPlayerManager;
        Integer numValueOf;
        if (LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[release] deepRelease:");
            sb.append(z);
            sb.append(" playVideoHelper:");
            C0YWY c0ywy = this.LJI;
            if (c0ywy != null) {
                numValueOf = Integer.valueOf(c0ywy.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(' ');
            sb.append(C0YYD.LIZ(LIZJ()));
            sb.append(' ');
            C888870YnC.LIZ(1);
            sb.append("notDebug");
            C1181120gjT.LIZ("SearchVideoPlayer", StringBuilderCache.release(sb));
        }
        if (C012O.LIZ && z && !FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            int i = C0YVD.LIZJ;
            C0YVD c0yvd = C0LOC.LIZ;
            C0YWY c0ywy2 = this.LJI;
            if (c0ywy2 != null) {
                iPlayerManager = c0ywy2.LJI;
            } else {
                iPlayerManager = null;
            }
            c0yvd.LIZIZ(iPlayerManager);
        }
        C0YWY c0ywy3 = this.LJI;
        if (c0ywy3 != null) {
            c0ywy3.LIZJ();
        }
        C0YWY c0ywy4 = this.LJI;
        if (c0ywy4 != null) {
            c0ywy4.LJIILJJIL(null);
        }
        this.LJIIIIZZ = null;
    }

    public final void LIZIZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZLLL = aweme;
        C0YWY c0ywy = this.LJI;
        if (c0ywy != null) {
            c0ywy.LJIILIIL(aweme);
        }
        C0YWY c0ywy2 = this.LJI;
        if (c0ywy2 != null) {
            c0ywy2.LJII = eventType;
        }
        this.LJII.LIZ = 0;
        String strLIZ = p.LIZ(this.LIZIZ.getIdentifier(), aweme.getAid());
        q qVar = q.a.LIZ;
        p pVarLIZJ = qVar.LIZJ(strLIZ);
        if (pVarLIZJ == null) {
            pVarLIZJ = new p(aweme, new C0Y1C(1), strLIZ);
            qVar.LIZLLL(pVarLIZJ, strLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getShareInfo create shareInfo{");
            sb.append(pVarLIZJ.hashCode());
            StringBuilderCache.release(sb);
        }
        this.LJIIIZ = pVarLIZJ;
    }

    public SearchVideoPlayer(Context context, InterfaceC872300Y3t iContainerStatusProvider, KeepSurfaceTextureView videoView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iContainerStatusProvider, "iContainerStatusProvider");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.LIZ = context;
        this.LIZIZ = iContainerStatusProvider;
        this.LIZJ = videoView;
        C0Y5E c0y5e = new C0Y5E();
        this.LJFF = c0y5e;
        this.LJI = new C0YWY(videoView, c0y5e);
        this.LJII = new PlayStatusHelper();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(31));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 76));
        this.LJIIJJI = lazy;
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJJIIJ = VideoSurfaceHolderImpl.LJJIIJ(videoView);
        videoSurfaceHolderImplLJJIIJ.LJ((InterfaceC20176913qO) lazy.getValue());
        this.LJIIL = videoSurfaceHolderImplLJJIIJ;
    }
}
