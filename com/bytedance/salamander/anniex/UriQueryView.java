package com.bytedance.salamander.anniex;

import X.C21286518Bw;
import X.C21286618Bx;
import X.C950360ajH;
import android.net.Uri;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class UriQueryView {
    public final C21286518Bw LIZ;
    public final Map<String, Object> LIZIZ;

    public final C21286518Bw LIZJ() {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderClearQuery;
        C21286518Bw c21286518Bw = this.LIZ;
        Uri uriBuild = null;
        if (c21286518Bw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseUri");
            c21286518Bw = null;
        }
        Uri uri = c21286518Bw.LIZ;
        if (uri != null && (builderBuildUpon = uri.buildUpon()) != null && (builderClearQuery = builderBuildUpon.clearQuery()) != null) {
            uriBuild = builderClearQuery.build();
        }
        c21286518Bw.LIZ = uriBuild;
        Intrinsics.checkNotNull(c21286518Bw);
        C950360ajH.LIZIZ(this.LIZIZ, new ALambdaS981S0100000_44(c21286518Bw, 4));
        Intrinsics.checkNotNull(c21286518Bw);
        return c21286518Bw;
    }

    public UriQueryView(C21286518Bw baseUri) throws IOException {
        Intrinsics.checkNotNullParameter(baseUri, "baseUri");
        this.LIZIZ = new LinkedHashMap();
        this.LIZ = baseUri;
        Iterator it = C950360ajH.LIZLLL(baseUri.LIZJ()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map<String, Object> map = this.LIZIZ;
            C21286518Bw c21286518Bw = this.LIZ;
            if (c21286518Bw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("baseUri");
                c21286518Bw = null;
            }
            String strLIZIZ = c21286518Bw.LIZIZ(str);
            Intrinsics.checkNotNull(strLIZIZ);
            C950360ajH.LJ(map, str, strLIZIZ);
        }
    }

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if (obj instanceof UriQueryView) {
            return ((UriQueryView) obj).LIZJ().LIZLLL();
        }
        if (obj != null && (obj instanceof String)) {
            return (String) obj;
        }
        return null;
    }

    public final UriQueryView LIZLLL(String key) throws IOException {
        UriQueryView uriQueryView;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if (obj instanceof UriQueryView) {
            return (UriQueryView) obj;
        }
        if (obj != null && (obj instanceof String)) {
            C21286518Bw c21286518BwLIZ = C21286618Bx.LIZ((String) obj);
            Intrinsics.checkNotNull(c21286518BwLIZ);
            uriQueryView = new UriQueryView(c21286518BwLIZ);
        } else {
            uriQueryView = new UriQueryView("");
        }
        this.LIZIZ.put(key, uriQueryView);
        return uriQueryView;
    }

    public UriQueryView(String baseUriString) throws IOException {
        Intrinsics.checkNotNullParameter(baseUriString, "baseUriString");
        this.LIZIZ = new LinkedHashMap();
        C21286518Bw c21286518BwLIZ = C21286618Bx.LIZ(baseUriString);
        Intrinsics.checkNotNull(c21286518BwLIZ);
        this.LIZ = c21286518BwLIZ;
        if (c21286518BwLIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseUri");
            c21286518BwLIZ = null;
        }
        Iterator it = C950360ajH.LIZLLL(c21286518BwLIZ.LIZJ()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map<String, Object> map = this.LIZIZ;
            C21286518Bw c21286518Bw = this.LIZ;
            if (c21286518Bw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("baseUri");
                c21286518Bw = null;
            }
            String strLIZIZ = c21286518Bw.LIZIZ(str);
            Intrinsics.checkNotNull(strLIZIZ);
            C950360ajH.LJ(map, str, strLIZIZ);
        }
    }

    public final void LIZIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.LIZIZ.put(key, str);
        } else {
            C950360ajH.LIZ(key, this.LIZIZ);
        }
    }
}
