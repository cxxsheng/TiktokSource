package com.ss.android.ugc.aweme.simreporterdt.impl;

import X.C13Z5;
import X.C13ZX;
import X.C20074313Zq;
import X.C20074413Zr;
import X.C20075513a2;
import X.C20082213b7;
import X.C20082313b8;
import X.C20099813dx;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;
import com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class EmptyPlayerReportImpl implements IPlayerEventReporter {
    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LIZIZ(UpdateCallback updateCallback) {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJ(C20082313b8 videoPlayTimeInfo, VideoInfo videoInfo) {
        Intrinsics.checkNotNullParameter(videoPlayTimeInfo, "videoPlayTimeInfo");
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJI(C20074413Zr videoPlayFailInfo, VideoInfo vi) {
        Intrinsics.checkNotNullParameter(videoPlayFailInfo, "videoPlayFailInfo");
        Intrinsics.checkNotNullParameter(vi, "vi");
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIIIZZ(C13Z5 vff, VideoInfo videoInfo) {
        Intrinsics.checkNotNullParameter(vff, "vff");
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIIZ(int i, VideoInfo videoInfo, C20099813dx vri) {
        Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
        Intrinsics.checkNotNullParameter(vri, "vri");
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIJ(String str, VideoInfo vi, C13ZX vpsi) {
        Intrinsics.checkNotNullParameter(vi, "vi");
        Intrinsics.checkNotNullParameter(vpsi, "vpsi");
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIIL(C20082213b7 videoPlayFinishInfo, VideoInfo videoInfo) {
        Intrinsics.checkNotNullParameter(videoPlayFinishInfo, "videoPlayFinishInfo");
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIILJJIL(C20075513a2 vps) {
        Intrinsics.checkNotNullParameter(vps, "vps");
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void LJIILL(VideoInfo vi, C20074313Zq vbi, long j, String endType, boolean z) {
        Intrinsics.checkNotNullParameter(vi, "vi");
        Intrinsics.checkNotNullParameter(vbi, "vbi");
        Intrinsics.checkNotNullParameter(endType, "endType");
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void init() {
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.report.IPlayerEventReporter
    public final void release() {
    }
}
