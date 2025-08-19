package org.bouncycastle.mime;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class MimeWriter {
    public final Headers headers;

    public MimeWriter(Headers headers) {
        this.headers = headers;
    }

    public static List<String> mapToLines(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (String str : map.keySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": ");
            sb.append(map.get(str));
            arrayList.add(StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public abstract OutputStream getContentStream();

    public Headers getHeaders() {
        return this.headers;
    }
}
