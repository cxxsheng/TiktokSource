package org.bouncycastle.jce.provider;

import java.util.Date;

/* loaded from: classes41.dex */
public class CertStatus {
    public int certStatus = 11;
    public Date revocationDate;

    public int getCertStatus() {
        return this.certStatus;
    }

    public Date getRevocationDate() {
        return this.revocationDate;
    }

    public void setCertStatus(int i) {
        this.certStatus = i;
    }

    public void setRevocationDate(Date date) {
        this.revocationDate = date;
    }
}
