package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CompilationEntranceParam {
    public Aweme aweme;
    public int curPhotosPos;
    public String eventType;
    public int flowStartPositionInGeneralSearch;
    public boolean isReportPlayTimeInDetail;
    public MixStruct mixInfo;
    public String searchId;
    public String searchKeyword;
    public String searchResultId;
    public VideoViewLocation videoViewLocation;
    public boolean watchedMonitor;
    public String panelStatus = "closed";
    public int adapterHashCode = -1;
    public String columnType = "";

    public final void LJIL() {
        this.isReportPlayTimeInDetail = true;
    }

    public final int LIZ() {
        return this.adapterHashCode;
    }

    public final Aweme LIZIZ() {
        return this.aweme;
    }

    public final String LIZJ() {
        return this.columnType;
    }

    public final int LIZLLL() {
        return this.curPhotosPos;
    }

    public final String LJ() {
        return this.eventType;
    }

    public final int LJFF() {
        return this.flowStartPositionInGeneralSearch;
    }

    public final MixStruct LJI() {
        return this.mixInfo;
    }

    public final String LJII() {
        return this.panelStatus;
    }

    public final String LJIIIIZZ() {
        return this.searchId;
    }

    public final String LJIIIZ() {
        return this.searchKeyword;
    }

    public final String LJIIJ() {
        return this.searchResultId;
    }

    public final VideoViewLocation LJIIJJI() {
        return this.videoViewLocation;
    }

    public final boolean LJIIL() {
        return this.watchedMonitor;
    }

    public final boolean LJIILIIL() {
        return this.isReportPlayTimeInDetail;
    }

    public final void LJIILJJIL(int i) {
        this.adapterHashCode = i;
    }

    public final void LJIILL(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void LJIIZILJ(int i) {
        this.curPhotosPos = i;
    }

    public final void LJIJ(String str) {
        this.eventType = str;
    }

    public final void LJIJI(int i) {
        this.flowStartPositionInGeneralSearch = i;
    }

    public final void LJIJJ(MixStruct mixStruct) {
        this.mixInfo = mixStruct;
    }

    public final void LJJ(String str) {
        this.searchId = str;
    }

    public final void LJJI(String str) {
        this.searchKeyword = str;
    }

    public final void LJJIFFI(String str) {
        this.searchResultId = str;
    }

    public final void LJJII(boolean z) {
        this.watchedMonitor = z;
    }

    public final void LJIILLIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.columnType = str;
    }

    public final void LJIJJLI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.panelStatus = str;
    }
}
