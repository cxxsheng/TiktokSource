package org.bouncycastle.jcajce.provider.asymmetric.x509;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.util.encoders.Base64;

/* loaded from: classes41.dex */
public class PEMUtil {
    public final Boundaries[] _supportedBoundaries;

    public class Boundaries {
        public final String _footer;
        public final String _header;

        public Boundaries(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-----BEGIN ");
            sb.append(str);
            sb.append("-----");
            this._header = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("-----END ");
            sb2.append(str);
            sb2.append("-----");
            this._footer = StringBuilderCache.release(sb2);
        }

        public boolean isTheExpectedFooter(String str) {
            return str.startsWith(this._footer);
        }

        public boolean isTheExpectedHeader(String str) {
            return str.startsWith(this._header);
        }
    }

    public PEMUtil(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("X509 ");
        sb.append(str);
        this._supportedBoundaries = new Boundaries[]{new Boundaries(str), new Boundaries(StringBuilderCache.release(sb)), new Boundaries("PKCS7")};
    }

    private Boundaries getBoundaries(String str) {
        Boundaries boundaries;
        int i = 0;
        while (true) {
            Boundaries[] boundariesArr = this._supportedBoundaries;
            if (i == boundariesArr.length) {
                return null;
            }
            boundaries = boundariesArr[i];
            if (boundaries.isTheExpectedHeader(str) || boundaries.isTheExpectedFooter(str)) {
                break;
            }
            i++;
        }
        return boundaries;
    }

    private String readLine(InputStream inputStream) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int i = inputStream.read();
            if (i == 13 || i == 10) {
                if (stringBuffer.length() != 0) {
                    if (i == 13) {
                        inputStream.mark(1);
                        int i2 = inputStream.read();
                        if (i2 == 10) {
                            inputStream.mark(1);
                        } else if (i2 > 0) {
                        }
                        inputStream.reset();
                    }
                    return stringBuffer.toString();
                }
            } else {
                if (i < 0) {
                    if (stringBuffer.length() == 0) {
                        return null;
                    }
                    return stringBuffer.toString();
                }
                stringBuffer.append((char) i);
            }
        }
    }

    public ASN1Sequence readPEMObject(InputStream inputStream) throws IOException {
        String line;
        Boundaries boundaries;
        StringBuffer stringBuffer = new StringBuffer();
        do {
            line = readLine(inputStream);
            if (line == null) {
                throw new IOException("malformed PEM data: no header found");
            }
            boundaries = getBoundaries(line);
        } while (boundaries == null);
        if (!boundaries.isTheExpectedHeader(line)) {
            throw new IOException("malformed PEM data: found footer where header was expected");
        }
        while (true) {
            String line2 = readLine(inputStream);
            if (line2 == null) {
                throw new IOException("malformed PEM data: no footer found");
            }
            if (getBoundaries(line2) != null) {
                if (!boundaries.isTheExpectedFooter(line2)) {
                    throw new IOException("malformed PEM data: header/footer mismatch");
                }
                if (stringBuffer.length() == 0) {
                    return null;
                }
                try {
                    return ASN1Sequence.getInstance(Base64.decode(stringBuffer.toString()));
                } catch (Exception unused) {
                    throw new IOException("malformed PEM data encountered");
                }
            }
            stringBuffer.append(line2);
        }
    }
}
