package org.bouncycastle.jce.provider;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.util.encoders.Base64;

/* loaded from: classes41.dex */
public class PEMUtil {
    public final String _footer1;
    public final String _footer2;
    public final String _header1;
    public final String _header2;

    public PEMUtil(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-----BEGIN ");
        sb.append(str);
        sb.append("-----");
        this._header1 = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("-----BEGIN X509 ");
        sb2.append(str);
        sb2.append("-----");
        this._header2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("-----END ");
        sb3.append(str);
        sb3.append("-----");
        this._footer1 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("-----END X509 ");
        sb4.append(str);
        sb4.append("-----");
        this._footer2 = StringBuilderCache.release(sb4);
    }

    private String readLine(InputStream inputStream) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int i = inputStream.read();
            if (i == 13 || i == 10) {
                if (stringBuffer.length() != 0) {
                    return stringBuffer.toString();
                }
            } else {
                if (i < 0) {
                    return null;
                }
                if (i != 13) {
                    stringBuffer.append((char) i);
                }
            }
        }
    }

    public ASN1Sequence readPEMObject(InputStream inputStream) {
        String line;
        StringBuffer stringBuffer = new StringBuffer();
        do {
            line = readLine(inputStream);
            if (line == null || line.startsWith(this._header1)) {
                break;
            }
        } while (!line.startsWith(this._header2));
        while (true) {
            String line2 = readLine(inputStream);
            if (line2 == null || line2.startsWith(this._footer1) || line2.startsWith(this._footer2)) {
                break;
            }
            stringBuffer.append(line2);
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        ASN1Primitive object = new ASN1InputStream(Base64.decode(stringBuffer.toString())).readObject();
        if (object instanceof ASN1Sequence) {
            return (ASN1Sequence) object;
        }
        throw new IOException("malformed PEM data encountered");
    }
}
