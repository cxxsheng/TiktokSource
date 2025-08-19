package com.ccit.tiktok;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class CCITResultVo {
    public String HMAC;
    public String certAlg;
    public String certDN;
    public String certIssureDN;
    public String certNotAfter;
    public String certNotBefore;
    public String certSN;
    public String certVersion;
    public String csr;
    public String encData;
    public String encKey;
    public String publicKey;
    public String q1Id;
    public String resultCode;
    public String resultMsg;

    public String getCertAlg() {
        return this.certAlg;
    }

    public String getCertDN() {
        return this.certDN;
    }

    public String getCertIssureDN() {
        return this.certIssureDN;
    }

    public String getCertNotAfter() {
        return this.certNotAfter;
    }

    public String getCertNotBefore() {
        return this.certNotBefore;
    }

    public String getCertSN() {
        return this.certSN;
    }

    public String getCertVersion() {
        return this.certVersion;
    }

    public String getCsr() {
        return this.csr;
    }

    public String getEncData() {
        return this.encData;
    }

    public String getEncKey() {
        return this.encKey;
    }

    public String getHMAC() {
        return this.HMAC;
    }

    public String getPublicKey() {
        return this.publicKey;
    }

    public String getQ1Id() {
        return this.q1Id;
    }

    public String getResultCode() {
        return this.resultCode;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CCITResultVo{resultCode='");
        sb.append(this.resultCode);
        sb.append('\'');
        sb.append(", resultMsg='");
        sb.append(this.resultMsg);
        sb.append('\'');
        sb.append(", encKey='");
        sb.append(this.encKey);
        sb.append('\'');
        sb.append(", encData='");
        sb.append(this.encData);
        sb.append('\'');
        sb.append(", HMAC='");
        sb.append(this.HMAC);
        sb.append('\'');
        sb.append(", csr='");
        sb.append(this.csr);
        sb.append('\'');
        sb.append(", q1Id='");
        sb.append(this.q1Id);
        sb.append('\'');
        sb.append(", certDN='");
        sb.append(this.certDN);
        sb.append('\'');
        sb.append(", certIssureDN='");
        sb.append(this.certIssureDN);
        sb.append('\'');
        sb.append(", certVersion='");
        sb.append(this.certVersion);
        sb.append('\'');
        sb.append(", certSN='");
        sb.append(this.certSN);
        sb.append('\'');
        sb.append(", certNotBefore='");
        sb.append(this.certNotBefore);
        sb.append('\'');
        sb.append(", certNotAfter='");
        sb.append(this.certNotAfter);
        sb.append('\'');
        sb.append(", certAlg='");
        sb.append(this.certAlg);
        sb.append('\'');
        sb.append(", publicKey='");
        sb.append(this.publicKey);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCertAlg(String str) {
        this.certAlg = str;
    }

    public void setCertDN(String str) {
        this.certDN = str;
    }

    public void setCertIssureDN(String str) {
        this.certIssureDN = str;
    }

    public void setCertNotAfter(String str) {
        this.certNotAfter = str;
    }

    public void setCertNotBefore(String str) {
        this.certNotBefore = str;
    }

    public void setCertSN(String str) {
        this.certSN = str;
    }

    public void setCertVersion(String str) {
        this.certVersion = str;
    }

    public void setCsr(String str) {
        this.csr = str;
    }

    public void setEncData(String str) {
        this.encData = str;
    }

    public void setEncKey(String str) {
        this.encKey = str;
    }

    public void setHMAC(String str) {
        this.HMAC = str;
    }

    public void setPublicKey(String str) {
        this.publicKey = str;
    }

    public void setQ1Id(String str) {
        this.q1Id = str;
    }

    public void setResultCode(String str) {
        this.resultCode = str;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }
}
