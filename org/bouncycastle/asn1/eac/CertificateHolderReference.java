package org.bouncycastle.asn1.eac;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;

/* loaded from: classes30.dex */
public class CertificateHolderReference {
    public String countryCode;
    public String holderMnemonic;
    public String sequenceNumber;

    public CertificateHolderReference(String str, String str2, String str3) {
        this.countryCode = str;
        this.holderMnemonic = str2;
        this.sequenceNumber = str3;
    }

    public CertificateHolderReference(byte[] bArr) {
        try {
            String str = new String(bArr, "ISO-8859-1");
            this.countryCode = str.substring(0, 2);
            this.holderMnemonic = str.substring(2, str.length() - 5);
            this.sequenceNumber = str.substring(str.length() - 5);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e.toString());
        }
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public byte[] getEncoded() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.countryCode);
        sb.append(this.holderMnemonic);
        sb.append(this.sequenceNumber);
        try {
            return StringBuilderCache.release(sb).getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e.toString());
        }
    }

    public String getHolderMnemonic() {
        return this.holderMnemonic;
    }

    public String getSequenceNumber() {
        return this.sequenceNumber;
    }
}
