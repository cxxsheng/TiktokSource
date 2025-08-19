package org.bouncycastle.mime;

import java.io.InputStream;

/* loaded from: classes41.dex */
public interface MimeParserListener {
    MimeContext createContext(MimeParserContext mimeParserContext, Headers headers);

    void object(MimeParserContext mimeParserContext, Headers headers, InputStream inputStream);
}
