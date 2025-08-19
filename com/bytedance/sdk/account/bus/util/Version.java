package com.bytedance.sdk.account.bus.util;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes13.dex */
public final class Version implements Comparable<Version> {
    public final String a;
    public final String[] b;
    public final String[] c;
    public final VersionType d;
    public final int e = 0;

    public enum VersionType {
        STABLE,
        RC,
        ALPHA
    }

    public Version(String str) {
        this.d = VersionType.STABLE;
        this.a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        this.b = strArrSplit[0].split("\\.");
        if (strArrSplit.length > 1) {
            String[] strArrSplit2 = strArrSplit[1].split("\\.");
            this.c = strArrSplit2;
            if ("rc".equalsIgnoreCase(strArrSplit2[0])) {
                this.d = VersionType.RC;
            } else {
                if (!"alpha".equalsIgnoreCase(strArrSplit2[0])) {
                    return;
                }
                this.d = VersionType.ALPHA;
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Version version) {
        VersionType versionType;
        int i = this.e - version.e;
        if (i != 0) {
            return i;
        }
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(version.a)) {
            return 0;
        }
        if (TextUtils.isEmpty(version.a)) {
            return 1;
        }
        if (TextUtils.isEmpty(this.a)) {
            return -1;
        }
        if (this.a.equals(version.a)) {
            return 0;
        }
        int iMin = Math.min(this.b.length, version.b.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            int i3 = Integer.parseInt(this.b[i2]) - Integer.parseInt(version.b[i2]);
            if (i3 != 0) {
                return i3;
            }
        }
        if (this.b.length > iMin) {
            return 1;
        }
        if (version.b.length > iMin) {
            return -1;
        }
        VersionType versionType2 = this.d;
        VersionType versionType3 = VersionType.STABLE;
        if (versionType2 == versionType3 && version.d == versionType3) {
            return 0;
        }
        VersionType versionType4 = VersionType.RC;
        if ((versionType2 == versionType4 && version.d == versionType4) || (versionType2 == (versionType = VersionType.ALPHA) && version.d == versionType)) {
            return Integer.parseInt(this.c[1]) - Integer.parseInt(version.c[1]);
        }
        if (versionType2 == versionType3) {
            return 1;
        }
        if (version.d != versionType3 && versionType2 == versionType4) {
            return 1;
        }
        return -1;
    }
}
