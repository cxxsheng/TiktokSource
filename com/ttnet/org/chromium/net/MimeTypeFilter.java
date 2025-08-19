package com.ttnet.org.chromium.net;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileFilter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class MimeTypeFilter implements FileFilter {
    public boolean mAcceptAllMimeTypes;
    public boolean mAcceptDirectory;
    public MimeTypeMap mMimeTypeMap;
    public HashSet<String> mExtensions = new HashSet<>();
    public HashSet<String> mMimeTypes = new HashSet<>();
    public HashSet<String> mMimeSupertypes = new HashSet<>();

    public static String getMimeSupertype(String str) {
        return str.split("/", 2)[0];
    }

    private String getMimeTypeFromExtension(String str) {
        String mimeTypeFromExtension = this.mMimeTypeMap.getMimeTypeFromExtension(str);
        if (mimeTypeFromExtension != null) {
            return mimeTypeFromExtension.toLowerCase(Locale.US);
        }
        return null;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (file.isDirectory()) {
            return this.mAcceptDirectory;
        }
        return accept(Uri.fromFile(file), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean accept(android.net.Uri r4, java.lang.String r5) {
        /*
            r3 = this;
            r2 = 1
            if (r4 == 0) goto L20
            java.lang.String r0 = r4.toString()
            java.lang.String r1 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r0)
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = r1.toLowerCase(r0)
            java.util.HashSet<java.lang.String> r0 = r3.mExtensions
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L1a
            return r2
        L1a:
            if (r5 != 0) goto L22
            java.lang.String r5 = r3.getMimeTypeFromExtension(r1)
        L20:
            if (r5 == 0) goto L3b
        L22:
            boolean r0 = r3.mAcceptAllMimeTypes
            if (r0 != 0) goto L3a
            java.util.HashSet<java.lang.String> r0 = r3.mMimeTypes
            boolean r0 = r0.contains(r5)
            if (r0 != 0) goto L3a
            java.util.HashSet<java.lang.String> r1 = r3.mMimeSupertypes
            java.lang.String r0 = getMimeSupertype(r5)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L3b
        L3a:
            return r2
        L3b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.net.MimeTypeFilter.accept(android.net.Uri, java.lang.String):boolean");
    }

    public MimeTypeFilter(List<String> list, boolean z) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String lowerCase = it.next().trim().toLowerCase(Locale.US);
            if (lowerCase.startsWith(".")) {
                this.mExtensions.add(lowerCase.substring(1));
            } else if (lowerCase.equals("*/*")) {
                this.mAcceptAllMimeTypes = true;
            } else if (lowerCase.endsWith("/*")) {
                this.mMimeSupertypes.add(lowerCase.substring(0, lowerCase.length() - 2));
            } else if (lowerCase.contains("/")) {
                this.mMimeTypes.add(lowerCase);
            }
        }
        this.mMimeTypeMap = MimeTypeMap.getSingleton();
        this.mAcceptDirectory = z;
    }
}
