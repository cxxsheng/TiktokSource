package com.ss.android.ugc.aweme.playlet.feed.bottom;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PlayletBarNewStyleOptConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("iaa_btn_txt")
    public final String iaaBtnTxt;

    @SerializedName("iap_btn_txt")
    public final String iapBtnTxt;

    @SerializedName("init_delay_time")
    public final long initDelayTime;

    @SerializedName("init_state")
    public final int initState;

    @SerializedName("go_next")
    public final boolean isGoNext;

    @SerializedName("pre_render")
    public final long preRender;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), this.iaaBtnTxt, this.iapBtnTxt, Boolean.valueOf(this.isGoNext), Integer.valueOf(this.initState), Long.valueOf(this.initDelayTime), Long.valueOf(this.preRender)};
    }

    public final PlayletBarNewStyleOptConfig copy(boolean z, String iaaBtnTxt, String iapBtnTxt, boolean z2, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(iaaBtnTxt, "iaaBtnTxt");
        Intrinsics.checkNotNullParameter(iapBtnTxt, "iapBtnTxt");
        return new PlayletBarNewStyleOptConfig(z, iaaBtnTxt, iapBtnTxt, z2, i, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayletBarNewStyleOptConfig) {
            return CheckNpe.checkEqual(((PlayletBarNewStyleOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayletBarNewStyleOptConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getIaaBtnTxt() {
        return this.iaaBtnTxt;
    }

    public final String getIapBtnTxt() {
        return this.iapBtnTxt;
    }

    public final long getInitDelayTime() {
        return this.initDelayTime;
    }

    public final int getInitState() {
        return this.initState;
    }

    public final long getPreRender() {
        return this.preRender;
    }

    public final boolean isGoNext() {
        return this.isGoNext;
    }

    public PlayletBarNewStyleOptConfig() {
        this(false, "", "", false, 0, 0L, 0L);
    }

    public PlayletBarNewStyleOptConfig(boolean z, String iaaBtnTxt, String iapBtnTxt, boolean z2, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(iaaBtnTxt, "iaaBtnTxt");
        Intrinsics.checkNotNullParameter(iapBtnTxt, "iapBtnTxt");
        this.enable = z;
        this.iaaBtnTxt = iaaBtnTxt;
        this.iapBtnTxt = iapBtnTxt;
        this.isGoNext = z2;
        this.initState = i;
        this.initDelayTime = j;
        this.preRender = j2;
    }
}
