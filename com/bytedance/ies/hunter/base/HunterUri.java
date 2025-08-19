package com.bytedance.ies.hunter.base;

import X.C1523540pdl;
import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class HunterUri implements IHunterUri {
    public Uri LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final Map<String, String> LJ;
    public String LJFF;
    public Uri LJI;
    public Pair<String, String> LJII;

    @Override // com.bytedance.ies.hunter.base.IHunterUri
    public final String getBundle() {
        String second;
        if (this.LJII == null) {
            this.LJII = LIZ();
        }
        Pair<String, String> pair = this.LJII;
        if (pair == null || (second = pair.getSecond()) == null) {
            return "";
        }
        return second;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterUri
    public final String getChannel() {
        String first;
        if (this.LJII == null) {
            this.LJII = LIZ();
        }
        Pair<String, String> pair = this.LJII;
        if (pair == null || (first = pair.getFirst()) == null) {
            return "";
        }
        return first;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterUri
    public final Uri getUri() {
        if (this.LJI == null) {
            this.LJI = Uri.parse(getUrl());
        }
        Uri uri = this.LJI;
        Intrinsics.checkNotNull(uri);
        return uri;
    }

    public final Pair<String, String> LIZ() {
        String strLIZJ;
        if (LIZJ("channel") != null && (!StringsKt__StringsKt.isBlank(r0)) && (strLIZJ = LIZJ("bundle")) != null && (!StringsKt__StringsKt.isBlank(strLIZJ))) {
            String strLIZJ2 = LIZJ("channel");
            String str = "";
            if (strLIZJ2 == null) {
                strLIZJ2 = "";
            }
            String strLIZJ3 = LIZJ("bundle");
            if (strLIZJ3 != null) {
                str = strLIZJ3;
            }
            return TuplesKt.to(strLIZJ2, str);
        }
        if (LIZJ("surl") == null && LIZJ("url") == null) {
            return null;
        }
        String strLIZJ4 = LIZJ("surl");
        if (strLIZJ4 == null) {
            strLIZJ4 = LIZJ("url");
        }
        return C1523540pdl.LIZ(strLIZJ4);
    }

    @Override // com.bytedance.ies.hunter.base.IHunterUri
    public final String getUrl() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.LIZIZ);
        sb.append("://");
        sb.append(this.LIZJ);
        sb.append(this.LIZLLL);
        boolean z = true;
        if (!this.LJ.isEmpty()) {
            for (Map.Entry<String, String> entry : this.LJ.entrySet()) {
                if (z) {
                    sb.append('?');
                    z = false;
                } else {
                    sb.append('&');
                }
                sb.append(entry.getKey());
                sb.append('=');
                sb.append(entry.getValue());
            }
        }
        String str = this.LJFF;
        if (str != null) {
            sb.append("#");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "urlBuilder.toString()");
        return string;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterUri
    public final IHunterUri LIZLLL(String str) {
        if (str == null) {
            return this;
        }
        this.LJ.remove(str);
        this.LJI = null;
        this.LJII = null;
        return this;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterUri
    public final String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Uri.decode((String) ((LinkedHashMap) this.LJ).get(key));
    }

    public HunterUri(Uri uri) {
        String authority;
        String path;
        String fragment;
        String encodedQuery;
        int iIndexOf$default;
        String strSubstring;
        Uri.Builder builderBuildUpon;
        Uri uriBuild;
        Intrinsics.checkNotNullParameter(uri, "uri");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJ = linkedHashMap;
        if (!Intrinsics.areEqual(uri, this.LIZ)) {
            this.LIZ = uri;
            this.LIZIZ = uri.getScheme();
            Uri uri2 = this.LIZ;
            if (uri2 != null) {
                authority = uri2.getAuthority();
            } else {
                authority = null;
            }
            this.LIZJ = authority;
            Uri uri3 = this.LIZ;
            if (uri3 != null) {
                path = uri3.getPath();
            } else {
                path = null;
            }
            this.LIZLLL = path;
            Uri uri4 = this.LIZ;
            if (uri4 != null) {
                fragment = uri4.getFragment();
            } else {
                fragment = null;
            }
            this.LJFF = fragment;
            Uri uri5 = this.LIZ;
            if (uri5 != null && (builderBuildUpon = uri5.buildUpon()) != null && (uriBuild = builderBuildUpon.build()) != null) {
                encodedQuery = uriBuild.getEncodedQuery();
            } else {
                encodedQuery = null;
            }
            LIZIZ(encodedQuery, linkedHashMap);
            String strValueOf = String.valueOf(this.LIZ);
            if (!Intrinsics.areEqual(strValueOf, getUrl()) && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, "://", 0, false, 6, (Object) null)) != -1) {
                int length = strValueOf.length();
                String strSubstring2 = strValueOf.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                this.LIZIZ = strSubstring2;
                int i = iIndexOf$default + 3;
                String strSubstring3 = null;
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, '?', i, false, 4, (Object) null);
                if (iIndexOf$default2 == -1) {
                    strSubstring = strValueOf.substring(i, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = strValueOf.substring(i, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    int i2 = iIndexOf$default2 + 1;
                    int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) strValueOf, '#', i2, false, 4, (Object) null);
                    if (iIndexOf$default3 == -1) {
                        strSubstring3 = strValueOf.substring(i2, length);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring3 = strValueOf.substring(i2, iIndexOf$default3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                        String strSubstring4 = strValueOf.substring(iIndexOf$default3 + 1, length);
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                        this.LJFF = strSubstring4;
                    }
                }
                int iIndexOf$default4 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null);
                if (iIndexOf$default4 == -1) {
                    this.LIZJ = strSubstring;
                } else {
                    String strSubstring5 = strSubstring.substring(0, iIndexOf$default4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                    this.LIZJ = strSubstring5;
                    String strSubstring6 = strSubstring.substring(iIndexOf$default4, strSubstring.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring6, "this as java.lang.String…ing(startIndex, endIndex)");
                    this.LIZLLL = strSubstring6;
                }
                LIZIZ(strSubstring3, linkedHashMap);
                Intrinsics.areEqual(String.valueOf(this.LIZ), getUrl());
            }
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterUri
    public final IHunterUri LJ(String str, String str2) {
        if (str == null) {
            return this;
        }
        this.LJ.put(str, Uri.encode(str2));
        this.LJI = null;
        this.LJII = null;
        return this;
    }

    public static void LIZIZ(String str, Map map) {
        List listSplit$default;
        List mutableList;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) != null) {
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new char[]{'='}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() == 2) {
                    String strDecode = Uri.decode((String) listSplit$default2.get(0));
                    Object obj = listSplit$default2.get(1);
                    if (strDecode != null && obj != null && map.get(strDecode) == null) {
                        map.put(strDecode, obj);
                    }
                }
            }
        }
    }
}
