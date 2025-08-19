package org.bouncycastle.util.io.pem;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import org.bouncycastle.util.encoders.Base64;

/* loaded from: classes41.dex */
public class PemReader extends BufferedReader {
    public PemReader(Reader reader) {
        super(reader);
    }

    private PemObject loadObject(String str) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-----END ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        while (true) {
            String line = readLine();
            if (line == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" not found");
                throw new IOException(StringBuilderCache.release(sb2));
            }
            if (line.indexOf(Constants.COLON_SEPARATOR) >= 0) {
                int iIndexOf = line.indexOf(58);
                arrayList.add(new PemHeader(line.substring(0, iIndexOf), line.substring(iIndexOf + 1).trim()));
            } else {
                if (line.indexOf(strRelease) != -1) {
                    return new PemObject(str, arrayList, Base64.decode(stringBuffer.toString()));
                }
                stringBuffer.append(line.trim());
            }
        }
    }

    public PemObject readPemObject() throws IOException {
        String line;
        do {
            line = readLine();
            if (line == null) {
                return null;
            }
        } while (!line.startsWith("-----BEGIN "));
        String strSubstring = line.substring(11);
        int iIndexOf = strSubstring.indexOf(45);
        if (iIndexOf > 0 && strSubstring.endsWith("-----") && strSubstring.length() - iIndexOf == 5) {
            return loadObject(strSubstring.substring(0, iIndexOf));
        }
        return null;
    }
}
