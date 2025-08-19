package com.bytedance.ug.sdk.tools.check.api.model;

/* loaded from: classes13.dex */
public class CheckItem {
    public final String LIZ;
    public final CheckType LIZIZ;
    public final CheckLevel LIZJ;
    public final String LIZLLL;

    public CheckLevel getCheckLevel() {
        return this.LIZJ;
    }

    public CheckType getCheckType() {
        return this.LIZIZ;
    }

    public String getDescription() {
        return this.LIZLLL;
    }

    public String getName() {
        return this.LIZ;
    }

    public CheckItem(String str, CheckType checkType, CheckLevel checkLevel, String str2) {
        this.LIZ = str;
        this.LIZIZ = checkType;
        this.LIZJ = checkLevel;
        this.LIZLLL = str2;
    }
}
