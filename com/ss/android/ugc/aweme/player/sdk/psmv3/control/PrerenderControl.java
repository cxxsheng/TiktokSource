package com.ss.android.ugc.aweme.player.sdk.psmv3.control;

import X.C20108013fH;
import X.C20108113fI;
import X.C20108213fJ;
import X.C20108713fO;
import X.InterfaceC20110013fb;
import X.InterfaceC20110913fk;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.playerkit.model.PrepareData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PrerenderControl implements InterfaceC20110013fb {
    public final InterfaceC20110913fk LIZ;
    public PlaySessionV3 LIZIZ;
    public final Function1<PlaySessionV3, Unit> LIZJ;

    @Override // X.InterfaceC20110013fb
    public final void clean() {
        PlaySessionV3 playSessionV3 = this.LIZIZ;
        if (playSessionV3 != null) {
            playSessionV3.LJIILLIIL();
        }
        PlaySessionV3 playSessionV32 = this.LIZIZ;
        if (playSessionV32 != null) {
            playSessionV32.LJIILIIL();
        }
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC20108313fK
    public final void release() {
        PlaySessionV3 playSessionV3 = this.LIZIZ;
        if (playSessionV3 != null) {
            playSessionV3.LJIILJJIL(true);
        }
        this.LIZIZ = null;
        this.LIZ.release();
    }

    public PrerenderControl(InterfaceC20110913fk recycler) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        this.LIZ = recycler;
        this.LIZJ = new ALambdaS924S0100000_40(this, 204);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recycler : ");
        String simpleName = recycler.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "toString(...)");
        sb.append(simpleName);
        C20108113fI.LIZIZ("PrerenderControl", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20110013fb
    public final C20108213fJ LIZLLL(PrepareData prepareData) {
        Intrinsics.checkNotNullParameter(prepareData, "prepareData");
        if (C20108013fH.LIZIZ(this.LIZIZ, prepareData)) {
            return C20108713fO.LIZ(null, 26, 0, 5);
        }
        return C20108713fO.LIZIZ(this.LIZ.LIZIZ(prepareData), new ALambdaS924S0100000_40(this, 206));
    }

    @Override // X.InterfaceC20110013fb
    public final int LJ(String str) {
        PlaySessionV3 playSessionV3 = this.LIZIZ;
        if (playSessionV3 == null) {
            return 100;
        }
        Intrinsics.checkNotNull(playSessionV3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3");
        if (TextUtils.isEmpty(str) || playSessionV3.LJIIIZ || playSessionV3.LJIIJ || !TextUtils.equals(playSessionV3.LIZ, str)) {
            return 100;
        }
        int state = playSessionV3.LJFF.getState();
        if (state != 1) {
            if (state != 2) {
                return 100;
            }
            return 102;
        }
        return 101;
    }

    @Override // X.InterfaceC20108313fK
    public final C20108213fJ LIZIZ(PlaySessionV3 playSessionV3, PrepareData prepareData, OnUIPlayListener onUIPlayListener, Function0<Unit> clean) {
        String str;
        Intrinsics.checkNotNullParameter(prepareData, "prepareData");
        Intrinsics.checkNotNullParameter(clean, "clean");
        if (!C20108013fH.LIZJ(this.LIZIZ)) {
            return C20108713fO.LIZ(new ALambdaS924S0100000_40(this, 205), 27, 0, 4);
        }
        String str2 = prepareData.LJI;
        PlaySessionV3 playSessionV32 = this.LIZIZ;
        String str3 = null;
        if (playSessionV32 != null) {
            str = playSessionV32.LIZ;
        } else {
            str = null;
        }
        if (TextUtils.equals(str2, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prerender session #hit#!!! : ");
            sb.append(this.LIZIZ);
            C20108113fI.LIZIZ("PrerenderControl", StringBuilderCache.release(sb));
            this.LIZ.LIZ(playSessionV3);
            PlaySessionV3 playSessionV33 = this.LIZIZ;
            Intrinsics.checkNotNull(playSessionV33);
            return C20108713fO.LIZIZ(playSessionV33, this.LIZJ);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("prerender session #miss#!!! : ");
        sb2.append(this.LIZIZ);
        C20108113fI.LIZIZ("PrerenderControl", StringBuilderCache.release(sb2));
        if (onUIPlayListener != null) {
            PlaySessionV3 playSessionV34 = this.LIZIZ;
            if (playSessionV34 != null) {
                str3 = playSessionV34.LIZ;
            }
            onUIPlayListener.onPreRenderSessionMissed(str3);
        }
        this.LIZ.LIZ(this.LIZIZ);
        return C20108713fO.LIZ(this.LIZJ, 28, 0, 4);
    }
}
