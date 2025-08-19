package com.ss.android.ugc.aweme.profile.util;

import java.util.ArrayList;

/* loaded from: classes22.dex */
public class RegionLevel extends ArrayList<RegionLevel> {
    public String code;
    public String name;

    public String getCode() {
        String str = this.code;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getName() {
        String str = this.name;
        if (str == null) {
            return "";
        }
        return str;
    }

    public RegionLevel() {
        this.name = "";
        this.code = "";
    }

    public RegionLevel(String str) {
        this.name = str;
        this.code = "";
    }

    public RegionLevel(String str, String str2) {
        this.code = str;
        this.name = str2;
    }

    public void setValue(String str, String str2) {
        this.code = str;
        this.name = str2;
    }
}
