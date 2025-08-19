package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob;

import X.C0SRQ;
import X.C1357880lKZ;
import X.C1G59;
import X.C701120RVj;
import X.C718060RzN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS37S0500000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ADVEditLogStickerDownloadObserver extends EditLogStickerDownloadObserver {
    public ADVEditLogStickerDownloadObserver() {
        super("advanced_edit");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver
    public final void LIZLLL(EventMapBuilder param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C0SRQ.LIZ(param);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver, X.InterfaceC1358270lLC
    public final /* bridge */ /* synthetic */ void LIZ(Long l, Object obj, Object obj2) {
        LIZ((C701120RVj) obj, l, (C1357880lKZ) obj2);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver, X.InterfaceC1358270lLC
    public final /* bridge */ /* synthetic */ void LIZIZ(int i, int i2, C701120RVj c701120RVj) {
        LIZIZ(c701120RVj, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver
    /* renamed from: LJFF */
    public final void LIZIZ(C701120RVj key, int i, int i2) {
        Intrinsics.checkNotNullParameter(key, "key");
        super.LIZIZ(key, i, i2);
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDownloadStart] request effect name:");
        sb.append(key.LIZ.getName());
        sb.append(" id:");
        sb.append(key.LIZ.getId());
        C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver
    /* renamed from: LJI */
    public final void LIZ(C701120RVj key, Long l, C1357880lKZ c1357880lKZ) {
        Intrinsics.checkNotNullParameter(key, "key");
        super.LIZ(key, l, c1357880lKZ);
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDownloadSuccess] request effect name:");
        sb.append(key.LIZ.getName());
        sb.append(" id:");
        sb.append(key.LIZ.getId());
        sb.append(" duration:");
        sb.append(l);
        C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("tools_edit_generic_template_download_perf", new ALambdaS107S0400000_29(key.LIZ, l, this, key, 11));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver, X.InterfaceC1358270lLC
    public final /* bridge */ /* synthetic */ void LIZJ(C701120RVj c701120RVj, Long l, Exception exc, C1357880lKZ c1357880lKZ) {
        LIZJ(c701120RVj, l, exc, c1357880lKZ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver
    /* renamed from: LJ */
    public final void LIZJ(C701120RVj key, Long l, Exception exc, C1357880lKZ c1357880lKZ) {
        Integer num;
        Intrinsics.checkNotNullParameter(key, "key");
        super.LIZJ(key, l, exc, c1357880lKZ);
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDownloadFailed] request effect name:");
        sb.append(key.LIZ.getName());
        sb.append(" id:");
        sb.append(key.LIZ.getId());
        sb.append(" duration:");
        sb.append(l);
        sb.append(" errorCode:");
        String str = null;
        if (c1357880lKZ != null) {
            num = c1357880lKZ.LIZ;
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(" errorMsg:");
        if (c1357880lKZ != null) {
            str = c1357880lKZ.LIZIZ;
        }
        sb.append(str);
        C1G59.LJII(c718060RzN, "effect", StringBuilderCache.release(sb));
        C1G59.LJIIIIZZ(c718060RzN, "effect", exc);
        CreativeMonitorExperiment.LJII("tools_edit_generic_template_download_perf", new ALambdaS37S0500000_29(key.LIZ, l, this, key, c1357880lKZ, 3));
    }
}
