package com.lynx.devtoolwrapper;

/* loaded from: classes46.dex */
public class CustomizedMessage {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public String getData() {
        return this.LIZIZ;
    }

    public int getMark() {
        return this.LIZJ;
    }

    public String getType() {
        return this.LIZ;
    }

    public CustomizedMessage(String str, String str2) {
        this(str, str2, -1);
    }

    public CustomizedMessage(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
