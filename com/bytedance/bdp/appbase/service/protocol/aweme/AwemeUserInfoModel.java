package com.bytedance.bdp.appbase.service.protocol.aweme;

import X.C1803150wuk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AwemeUserInfoModel {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final VerifyType LJI;

    public enum VerifyType {
        NONE,
        PERSONAL,
        ORGANIZATION,
        MERCHANT;

        public static final C1803150wuk Companion = new Object() { // from class: X.0wuk
        };
    }

    public final String getAvatar() {
        return this.LJ;
    }

    public final String getAwemeId() {
        return this.LIZJ;
    }

    public final boolean getHasFollowed() {
        return this.LJFF;
    }

    public final String getNickName() {
        return this.LIZLLL;
    }

    public final String getSecUid() {
        return this.LIZIZ;
    }

    public final String getUid() {
        return this.LIZ;
    }

    public final VerifyType getVerifyType() {
        return this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid:");
        sb.append(this.LIZ);
        sb.append(", secUid:");
        sb.append(this.LIZIZ);
        sb.append(", awemeId:");
        sb.append(this.LIZJ);
        sb.append(", nickName:");
        sb.append(this.LIZLLL);
        sb.append(", avatar:");
        sb.append(this.LJ);
        sb.append(", hasFollowed:");
        sb.append(this.LJFF);
        sb.append(", verifyType:");
        sb.append(this.LJI.name());
        return StringBuilderCache.release(sb);
    }

    public AwemeUserInfoModel(JSONObject json) {
        VerifyType verifyType;
        Intrinsics.checkNotNullParameter(json, "json");
        String string = JSONObjectProtectorUtils.getString(json, "uid");
        Intrinsics.checkNotNullExpressionValue(string, "json.getString(\"uid\")");
        this.LIZ = string;
        String string2 = JSONObjectProtectorUtils.getString(json, "sec_uid");
        Intrinsics.checkNotNullExpressionValue(string2, "json.getString(\"sec_uid\")");
        this.LIZIZ = string2;
        String string3 = JSONObjectProtectorUtils.getString(json, "aweme_id");
        Intrinsics.checkNotNullExpressionValue(string3, "json.getString(\"aweme_id\")");
        this.LIZJ = string3;
        String strOptString = json.optString("nick_name");
        this.LIZLLL = strOptString == null ? "" : strOptString;
        String strOptString2 = json.optString("avatar");
        this.LJ = strOptString2 != null ? strOptString2 : "";
        this.LJFF = JSONObjectProtectorUtils.getBoolean(json, "has_followed");
        C1803150wuk c1803150wuk = VerifyType.Companion;
        int i = JSONObjectProtectorUtils.getInt(json, "verify_type");
        c1803150wuk.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        verifyType = VerifyType.NONE;
                    } else {
                        verifyType = VerifyType.MERCHANT;
                    }
                } else {
                    verifyType = VerifyType.ORGANIZATION;
                }
            } else {
                verifyType = VerifyType.PERSONAL;
            }
        } else {
            verifyType = VerifyType.NONE;
        }
        this.LJI = verifyType;
    }
}
