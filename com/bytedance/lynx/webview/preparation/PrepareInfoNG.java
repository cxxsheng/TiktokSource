package com.bytedance.lynx.webview.preparation;

import X.C21701119pe;
import X.C21702719pu;
import X.C21705219qJ;
import java.io.File;

/* loaded from: classes41.dex */
public final class PrepareInfoNG extends C21701119pe {
    public final String c;
    public final String d;
    public long e;
    public boolean f;
    public boolean g;
    public int h;
    public PreparePhase i;
    public int j;
    public String k;

    public enum PreparePhase {
        NOT_STARTED,
        DOWNLOADED,
        DECOMPRESSED,
        COMPILED
    }

    public final PreparePhase LJIIIIZZ() {
        if (LIZIZ()) {
            return PreparePhase.COMPILED;
        }
        if (new File(C21702719pu.LJI(this.b)).exists()) {
            return PreparePhase.DECOMPRESSED;
        }
        File file = new File(C21702719pu.LJIIL(this.b));
        boolean zEquals = C21705219qJ.LIZ().LIZ.getString("downloaded_so_md5", "").equals(this.b);
        if (file.exists() && zEquals) {
            return PreparePhase.DOWNLOADED;
        }
        return PreparePhase.NOT_STARTED;
    }

    public PrepareInfoNG(String str, String str2, String str3, String str4) {
        super(str, str2);
        this.i = PreparePhase.COMPILED;
        this.k = "";
        this.c = str3;
        this.d = str4;
    }
}
