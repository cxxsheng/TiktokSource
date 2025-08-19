package com.ss.android.ugc.aweme.tools.infini.effect.mob;

import X.C0RRS;
import X.C1357880lKZ;
import X.C701120RVj;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS11S0202000_29;
import kotlin.jvm.internal.ALambdaS37S0500000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class EditLogStickerDownloadObserver implements C0RRS {
    public final String LIZ;

    public void LIZLLL(EventMapBuilder param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public /* synthetic */ EditLogStickerDownloadObserver() {
        this("edit");
    }

    public EditLogStickerDownloadObserver(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
    }

    @Override // X.InterfaceC1358270lLC
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C701120RVj key, int i, int i2) {
        Intrinsics.checkNotNullParameter(key, "key");
        CreativeMonitorExperiment.LJII("tp_effect_begin_download_context_info", new ALambdaS11S0202000_29(key, i, i2, this, 2));
    }

    @Override // X.InterfaceC1358270lLC
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public void LIZ(C701120RVj key, Long l, C1357880lKZ c1357880lKZ) {
        Intrinsics.checkNotNullParameter(key, "key");
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS107S0400000_29(l, key.LIZ, key, this, 14));
    }

    @Override // X.InterfaceC1358270lLC
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public void LIZJ(C701120RVj key, Long l, Exception exc, C1357880lKZ c1357880lKZ) {
        Intrinsics.checkNotNullParameter(key, "key");
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS37S0500000_29(l, key.LIZ, c1357880lKZ, this, key, 4));
    }
}
