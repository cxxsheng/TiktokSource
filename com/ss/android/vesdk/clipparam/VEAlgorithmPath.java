package com.ss.android.vesdk.clipparam;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public class VEAlgorithmPath {
    public static int BEATES_FILE_BEATS_A0 = 2;
    public static int BEATES_FILE_CUSTOM = 3;
    public static int BEATES_FILE_DEFAULT = 0;
    public static int BEATES_FILE_SERVER_C = 1;
    public static int INTMODE_ONSET = 0;
    public static int MODE_SUCCESSIVELY = 1;
    public String downBeatsPath;
    public String manMadePath;
    public int mode = INTMODE_ONSET;
    public String noStrengthBeatsPath;
    public String onlineBeatsPath;
    public int type;
    public String veBeatsPath;

    public String getDownBeatsPath() {
        return this.downBeatsPath;
    }

    public String getManMadePath() {
        return this.manMadePath;
    }

    public int getMode() {
        return this.mode;
    }

    public String getNoStrengthBeatsPath() {
        return this.noStrengthBeatsPath;
    }

    public String getOnlineBeatsPath() {
        return this.onlineBeatsPath;
    }

    public int getType() {
        return this.type;
    }

    public String getVeBeatsPath() {
        return this.veBeatsPath;
    }

    public String toString() {
        String strRelease = "";
        if (this.veBeatsPath != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(" veBeatsPath: ");
            sb.append(this.veBeatsPath);
            strRelease = StringBuilderCache.release(sb);
        }
        if (this.downBeatsPath != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" downBeatsPath: ");
            sb2.append(this.downBeatsPath);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (this.noStrengthBeatsPath != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" noStrengthBeatsPath: ");
            sb3.append(this.noStrengthBeatsPath);
            strRelease = StringBuilderCache.release(sb3);
        }
        if (this.onlineBeatsPath != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(" onlineBeatsPath: ");
            sb4.append(this.onlineBeatsPath);
            strRelease = StringBuilderCache.release(sb4);
        }
        if (this.manMadePath != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append(" manMadePath: ");
            sb5.append(this.manMadePath);
            strRelease = StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strRelease);
        sb6.append(" mode: ");
        sb6.append(this.mode);
        String strRelease2 = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(strRelease2);
        sb7.append(" type: ");
        sb7.append(this.type);
        return StringBuilderCache.release(sb7);
    }

    public void setDownBeatsPath(String str) {
        this.downBeatsPath = str;
    }

    public void setManMadePath(String str) {
        this.manMadePath = str;
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public void setNoStrengthBeatsPath(String str) {
        this.noStrengthBeatsPath = str;
    }

    public void setOnlineBeatsPath(String str) {
        this.onlineBeatsPath = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setVeBeatsPath(String str) {
        this.veBeatsPath = str;
    }
}
