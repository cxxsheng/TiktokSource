package com.bytedance.android.shopping.api.anchorv3;

import android.content.Context;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IECAnchorV3StoreService {
    @Deprecated(message = "不要直接调用，走不到参数校验", replaceWith = @ReplaceWith(expression = "ECShopJump.startAnchor", imports = {}))
    void startFromStore(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, String str12, JSONObject jSONObject, String str13, boolean z, String str14, String str15, long j, Boolean bool, String str16, Integer num2, String str17, Integer num3, String str18, String str19, String str20);
}
