package com.ss.android.ugc.aweme.commerce.anchor;

import X.C1025820cgz;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public interface IShopAnchorService {
    void LIZ(Aweme aweme, SimplePromotion simplePromotion, String str, String str2, String str3, String str4, String str5, Map<String, String> map);

    void LIZIZ(Aweme aweme, SimplePromotion simplePromotion, String str, String str2);

    void LIZJ(Context context, Aweme aweme, SimplePromotion simplePromotion, JSONObject jSONObject, String str, String str2, String str3, String str4, Map<String, String> map);

    void LIZLLL(View view, Aweme aweme, SimplePromotion simplePromotion, String str, JSONObject jSONObject, String str2, String str3, String str4, String str5, C1025820cgz c1025820cgz, long j, String str6, boolean z, OnShowHeightChangeListener onShowHeightChangeListener, String str7, Map<String, String> map, Boolean bool);

    void LJ(String str, String str2, String str3, String str4, String str5, String str6, String str7, Aweme aweme);

    boolean LJFF();

    void onAnchorToastShowEvent(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, String str9);
}
