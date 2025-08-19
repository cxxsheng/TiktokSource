package com.ut.mini.base;

import com.ut.mini.sdkevents.UTMI1010_2001Event;

/* loaded from: classes41.dex */
public class UTMIVariables {
    public static UTMIVariables a = new UTMIVariables();
    public boolean S;

    /* renamed from: a, reason: collision with other field name */
    public UTMI1010_2001Event f96a;
    public String aj;
    public String am;
    public String an;

    public static UTMIVariables getInstance() {
        return a;
    }

    public String getH5RefPage() {
        return this.am;
    }

    public String getH5Url() {
        return this.an;
    }

    public String getRefPage() {
        return this.aj;
    }

    public synchronized UTMI1010_2001Event getUTMI1010_2001EventInstance() {
        return this.f96a;
    }

    public synchronized boolean isAliyunOSPlatform() {
        return this.S;
    }

    public void setH5RefPage(String str) {
        this.am = str;
    }

    public void setH5Url(String str) {
        this.an = str;
    }

    public void setRefPage(String str) {
        this.aj = str;
    }

    public synchronized void setToAliyunOSPlatform() {
        this.S = true;
    }

    public synchronized void setUTMI1010_2001EventInstance(UTMI1010_2001Event uTMI1010_2001Event) {
        this.f96a = uTMI1010_2001Event;
    }
}
