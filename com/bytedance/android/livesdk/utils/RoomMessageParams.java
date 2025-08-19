package com.bytedance.android.livesdk.utils;

import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;

/* loaded from: classes25.dex */
public class RoomMessageParams {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final WRDSManager LJI;
    public final boolean LJII;

    public long getRoomId() {
        return this.LIZ;
    }

    public String getRoomTag() {
        return this.LJFF;
    }

    public WRDSManager getWrdsManager() {
        return this.LJI;
    }

    public boolean isAnchor() {
        return this.LIZJ;
    }

    public boolean isEpisode() {
        return this.LJ;
    }

    public boolean isMedia() {
        return this.LIZLLL;
    }

    public boolean isSupportDispatchControl() {
        return this.LJII;
    }

    public static class Builder {
        public long LIZ;
        public boolean LIZJ;
        public boolean LIZLLL;
        public boolean LJ;
        public WRDSManager LJI;
        public boolean LJII;
        public String LIZIZ = "";
        public String LJFF = "";

        public RoomMessageParams build() {
            return new RoomMessageParams(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII);
        }

        public Builder setAnchor(boolean z) {
            this.LIZJ = z;
            return this;
        }

        public Builder setEpisode(boolean z) {
            this.LJ = z;
            return this;
        }

        public Builder setMedia(boolean z) {
            this.LIZLLL = z;
            return this;
        }

        public Builder setRoomId(long j) {
            this.LIZ = j;
            return this;
        }

        public Builder setRoomTag(String str) {
            this.LJFF = str;
            return this;
        }

        public Builder setSupportDispatchControl(boolean z) {
            this.LJII = z;
            return this;
        }

        public Builder setWrdsManager(WRDSManager wRDSManager) {
            this.LJI = wRDSManager;
            return this;
        }
    }

    public RoomMessageParams(long j, String str, boolean z, boolean z2, boolean z3, String str2, WRDSManager wRDSManager, boolean z4) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = str2;
        this.LJI = wRDSManager;
        this.LJII = z4;
    }
}
