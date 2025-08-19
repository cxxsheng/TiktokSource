package com.common.utils;

import X.C1740710vI2;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UExKt {
    public static final float LIZ(float f) {
        return UIUtils.dip2Px(C1740710vI2.LIZJ(), f);
    }

    public static final int LIZIZ(int i) {
        return (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), i);
    }

    public static final float dp(int i) {
        return UIUtils.dip2Px(C1740710vI2.LIZJ(), i);
    }

    public static final String LIZJ(IMUser iMUser) {
        if (iMUser == null) {
            return "";
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getRelation().LJII(iMUser)) {
            return "";
        }
        return platformAbility.getAwemeUser().LIZJ(iMUser);
    }

    public static final JsonObject LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), str).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }

    public static final String LIZLLL(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder("[");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append("\"");
            sb.append(list.get(i));
            sb.append("\"");
            if (i != list.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
