package com.ss.android.ugc.aweme.rank.api.service;

import X.C0LNU;
import X.C20023913Gg;
import X.InterfaceC20023513Gc;
import X.InterfaceC890620Yq1;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IUniversalFeedRankService {
    void LIZ(C20023913Gg c20023913Gg);

    void LIZIZ(C20023913Gg c20023913Gg);

    void LIZJ(int i, InterfaceC890620Yq1 interfaceC890620Yq1);

    void LIZLLL(String str);

    void LJ(int i, List list, InterfaceC20023513Gc interfaceC20023513Gc);

    void LJFF(int i, WeakReference weakReference, C0LNU c0lnu, JSONObject jSONObject);

    String getRecentItems();

    void updateLastServerSideParam(String str);

    void updateUserSideParam(String str);
}
