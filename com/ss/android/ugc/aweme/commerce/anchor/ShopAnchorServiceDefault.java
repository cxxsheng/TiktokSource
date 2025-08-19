package com.ss.android.ugc.aweme.commerce.anchor;

import X.C1025820cgz;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ShopAnchorServiceDefault implements IShopAnchorService {
    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final void LIZ(Aweme aweme, SimplePromotion simplePromotion, String productTag, String ecomEntranceForm, String ecomGroupType, String str, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(productTag, "productTag");
        Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
        Intrinsics.checkNotNullParameter(ecomGroupType, "ecomGroupType");
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final void LIZIZ(Aweme aweme, SimplePromotion simplePromotion, String ecomEntranceForm, String str) {
        Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final void LIZJ(Context context, Aweme aweme, SimplePromotion simplePromotion, JSONObject jSONObject, String ecomEntranceForm, String ecomGroupType, String str, String btmId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
        Intrinsics.checkNotNullParameter(ecomGroupType, "ecomGroupType");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final void LIZLLL(View view, Aweme aweme, SimplePromotion simplePromotion, String str, JSONObject jSONObject, String enterMethod, String ecomEntranceForm, String ecomGroupType, String eventType, C1025820cgz c1025820cgz, long j, String str2, boolean z, OnShowHeightChangeListener onShowHeightChangeListener, String btm, Map<String, String> map, Boolean bool) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(ecomEntranceForm, "ecomEntranceForm");
        Intrinsics.checkNotNullParameter(ecomGroupType, "ecomGroupType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(btm, "btm");
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final void LJ(String str, String str2, String str3, String str4, String str5, String str6, String str7, Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public final boolean LJFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService
    public void onAnchorToastShowEvent(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, String str9) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
