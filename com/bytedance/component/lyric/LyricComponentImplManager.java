package com.bytedance.component.lyric;

import X.C0PYR;
import X.C0PYT;
import X.C0PYW;
import X.C0PZV;
import X.C652110PbC;
import X.C652130PbE;
import X.C652160PbH;
import X.C652170PbI;
import X.C652880PcR;
import X.InterfaceC650870PYc;
import X.InterfaceC652200PbL;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.vivo.push.BuildConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LyricComponentImplManager implements C0PYR, InterfaceC652200PbL, InterfaceC650870PYc {
    public final LyricsDisplayConfig LIZ;
    public final C652130PbE LIZIZ;
    public volatile C652110PbC LIZJ;
    public C652110PbC LIZLLL;
    public final Function2<Integer, Integer, Unit> LJ;
    public C0PYW LJFF;

    @Override // X.C0PYR
    public final LyricsDisplayConfig LJ() {
        return this.LIZ;
    }

    @Override // X.C0PYR
    public final C652110PbC LJFF() {
        return this.LIZJ;
    }

    @Override // X.C0PYR
    public final C0PYW LJIIIIZZ() {
        return this.LJFF;
    }

    @Override // X.C0PYR
    public final C0PYT LIZIZ() {
        return this.LIZIZ.LIZLLL;
    }

    @Override // X.C0PYR
    public final C0PZV LIZLLL() {
        C652130PbE c652130PbE = this.LIZIZ;
        if (c652130PbE != null) {
            return c652130PbE.LIZJ;
        }
        return null;
    }

    @Override // X.C0PYR
    public final void release() {
        C652110PbC c652110PbC = this.LIZJ;
        if (c652110PbC != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release:");
            sb.append(c652110PbC);
            C652170PbI.LIZLLL(StringBuilderCache.release(sb));
            c652110PbC.LJ.dispose();
            this.LIZLLL = null;
            this.LIZIZ.LIZ.LIZ(c652110PbC);
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this, BuildConfig.VERSION_CODE));
        }
        this.LIZJ = null;
    }

    @Override // X.InterfaceC652200PbL
    public final void LJIIJ(C652110PbC request) {
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadCancel,request:");
        sb.append(this.LIZJ);
        C652170PbI.LIZLLL(StringBuilderCache.release(sb));
        C652110PbC c652110PbC = this.LIZLLL;
    }

    @Override // X.C0PYR
    public final void LJI(long j) {
        C0PYT c0pyt;
        C652110PbC c652110PbC = this.LIZJ;
        if (c652110PbC == null || c652110PbC.LJIIIIZZ.isEmpty()) {
            return;
        }
        this.LIZIZ.LIZJ.LIZJ(c652110PbC, j);
        C652160PbH c652160PbH = c652110PbC.LJIIIZ;
        if (c652160PbH != null && (c0pyt = this.LIZIZ.LIZLLL) != null) {
            c0pyt.LIZ(c652110PbC, c652160PbH, c652110PbC.LIZLLL);
        }
    }

    @Override // X.InterfaceC652200PbL
    public final void LJIIJJI(C652110PbC request) {
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadSuccess,request:");
        sb.append(this.LIZJ);
        C652170PbI.LIZLLL(StringBuilderCache.release(sb));
        C652110PbC c652110PbC = this.LIZLLL;
        C652110PbC c652110PbC2 = this.LIZJ;
        if (c652110PbC2 != null && c652110PbC2.LIZIZ(request)) {
            this.LIZIZ.LIZIZ.LIZ(this, request);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC650870PYc
    public final void LJIIIZ(C652110PbC request) {
        View view;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParseSuccess,request:");
        sb.append(this.LIZJ);
        C652170PbI.LIZLLL(StringBuilderCache.release(sb));
        C652110PbC c652110PbC = this.LIZLLL;
        if (c652110PbC != null) {
            c652110PbC.LJIIIZ(request);
        }
        C652110PbC c652110PbC2 = this.LIZJ;
        if (c652110PbC2 != null && c652110PbC2.LIZIZ(request)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real onParseSuccess ;; request == ");
            sb2.append(request);
            C652170PbI.LIZLLL(StringBuilderCache.release(sb2));
            request.LJIIIZ(request);
            C0PYT c0pyt = this.LIZIZ.LIZLLL;
            if (c0pyt instanceof View) {
                view = (View) c0pyt;
            } else {
                view = null;
            }
            if (this.LIZ.LJ && view != null) {
                if (c0pyt != 0) {
                    c0pyt.setSizeChangeListener(this.LJ);
                }
                if (view.getWidth() > 0) {
                    this.LIZ.LJFF(view.getWidth());
                }
            }
            this.LIZIZ.LIZJ.LIZ(request, this.LIZ);
            request.LIZLLL(request);
        }
    }

    @Override // X.C0PYR
    public final void LJIIL(C652110PbC request) {
        List<C652880PcR> list;
        Intrinsics.checkNotNullParameter(request, "request");
        C652110PbC c652110PbC = this.LIZJ;
        if (c652110PbC != null && c652110PbC.LIZIZ(request)) {
            C652110PbC c652110PbC2 = this.LIZJ;
            if (c652110PbC2 != null && (list = c652110PbC2.LJI) != null && (!list.isEmpty())) {
                C652170PbI.LIZLLL("has load lyric");
                return;
            } else if (this.LIZIZ.LIZ.LIZJ()) {
                C652170PbI.LIZLLL("is downloading lyric");
                return;
            }
        }
        release();
        if (!TextUtils.isEmpty(request.LIZ) && !TextUtils.isEmpty(request.LIZIZ) && !TextUtils.isEmpty(request.LIZJ)) {
            this.LIZLLL = request;
            this.LIZJ = request;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load: ");
            sb.append(request);
            C652170PbI.LIZLLL(StringBuilderCache.release(sb));
            List<C652880PcR> list2 = request.LJI;
            if (list2 != null && !list2.isEmpty()) {
                LJIIIZ(request);
                return;
            } else {
                this.LIZIZ.LIZ.LIZIZ(this, request);
                return;
            }
        }
        request.LIZJ(request, 100, "base config param error");
    }

    @Override // X.C0PYR
    public final void LIZ(String url, String path) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(path, "path");
        String strLIZJ = C652170PbI.LIZJ(path);
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLIZIZ = C652170PbI.LIZIZ(path);
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        LJIIL(this.LJFF.LIZ(url, strLIZJ, str, this.LIZ));
    }

    @Override // X.InterfaceC650870PYc
    public final void LJII(C652110PbC request, String errorMsg) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParseFail,request:");
        sb.append(this.LIZJ);
        C652170PbI.LIZLLL(StringBuilderCache.release(sb));
        C652110PbC c652110PbC = this.LIZLLL;
        if (c652110PbC != null) {
            c652110PbC.LJII(request, errorMsg);
        }
    }

    public LyricComponentImplManager(Context context, LyricsDisplayConfig styleConfig, C652130PbE componentHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
        Intrinsics.checkNotNullParameter(componentHolder, "componentHolder");
        this.LIZ = styleConfig;
        this.LIZIZ = componentHolder;
        this.LJ = new ALambdaS952S0100000_15(this, 85);
        this.LJFF = new C0PYW() { // from class: X.0PbG
            @Override // X.C0PYW
            public final C652110PbC LIZ(String url, String savePath, String fileName, LyricsDisplayConfig config) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(config, "config");
                return new C652110PbC(url, savePath, fileName, this.LIZ.LIZ);
            }
        };
    }

    @Override // X.InterfaceC652200PbL
    public final void LIZJ(C652110PbC c652110PbC, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDownloadFailed,request:");
        sb.append(this.LIZJ);
        C652170PbI.LIZLLL(StringBuilderCache.release(sb));
        C652110PbC c652110PbC2 = this.LIZLLL;
        if (c652110PbC2 != null) {
            c652110PbC2.LIZJ(c652110PbC, i, errorMsg);
        }
    }
}
