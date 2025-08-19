package com.huawei.updatesdk.fileprovider;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class b implements a {
    public final String a;
    public final HashMap<String, File> b = new HashMap<>();

    public b(String str) {
        this.a = str;
    }

    @Override // com.huawei.updatesdk.fileprovider.a
    public Uri a(File file) throws IOException {
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry<String, File> entry = null;
            for (Map.Entry<String, File> entry2 : this.b.entrySet()) {
                String path = entry2.getValue().getPath();
                if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                throw new IllegalArgumentException("wisedist: Failed to find configured root that contains");
            }
            String path2 = entry.getValue().getPath();
            boolean zEndsWith = path2.endsWith("/");
            int length = path2.length();
            if (!zEndsWith) {
                length++;
            }
            String strSubstring = canonicalPath.substring(length);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Uri.encode(entry.getKey()));
            sb.append('/');
            sb.append(Uri.encode(strSubstring, "/"));
            return new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).authority(this.a).encodedPath(StringBuilderCache.release(sb)).build();
        } catch (Exception unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for wisedist");
        }
    }

    @Override // com.huawei.updatesdk.fileprovider.a
    public File a(Uri uri) throws IOException {
        try {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.b.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("wisedist: Unable to find configured root for");
            }
            if (TextUtils.isEmpty(strDecode2) || strDecode2.contains("../") || strDecode2.contains("..") || strDecode2.contains("%00") || strDecode2.contains(".\\.\\") || strDecode2.contains("./")) {
                throw new IllegalArgumentException("wisedist: Not a standard path");
            }
            try {
                File canonicalFile = new File(file, strDecode2).getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("wisedist: Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("wisedist: Failed to resolve canonical path for");
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UpdateSDKFileProvider error: ");
            sb.append(e.toString());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    @Override // com.huawei.updatesdk.fileprovider.a
    public void a(String str, File file) throws IOException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("wisedist Name must not be empty");
        }
        try {
            this.b.put(str, file.getCanonicalFile());
        } catch (Exception unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for root");
        }
    }
}
