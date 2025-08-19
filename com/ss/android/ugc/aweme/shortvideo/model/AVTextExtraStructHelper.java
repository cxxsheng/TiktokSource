package com.ss.android.ugc.aweme.shortvideo.model;

import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes11.dex */
public final class AVTextExtraStructHelper {
    public static final AVTextExtraStructHelper INSTANCE = new AVTextExtraStructHelper();

    @JvmStatic
    public static final TextExtraStruct LIZJ(int i, int i2, CommentVideoModel commentVideoModel) {
        int i3;
        Intrinsics.checkNotNullParameter(commentVideoModel, "commentVideoModel");
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setType(0);
        if (commentVideoModel.isCommentType()) {
            i3 = 2;
        } else {
            i3 = 5;
        }
        textExtraStruct.setSubType(i3);
        textExtraStruct.setStart(i);
        textExtraStruct.setEnd(i2);
        String userId = commentVideoModel.getUserId();
        if (userId == null) {
            userId = "0";
        }
        textExtraStruct.setUserId(userId);
        return textExtraStruct;
    }

    @JvmStatic
    public static final TextExtraStruct LIZLLL(int i, int i2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setType(1);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = name.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        textExtraStruct.setHashTagName(new Regex("#").replace(lowerCase, ""));
        textExtraStruct.setStart(i);
        textExtraStruct.setEnd(i2);
        return textExtraStruct;
    }

    @JvmStatic
    public static final TextExtraStruct LIZ(int i, int i2, String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setAtUserType("");
        textExtraStruct.setType(0);
        textExtraStruct.setStart(i);
        textExtraStruct.setEnd(i2);
        textExtraStruct.setUserId(userId);
        if (str == null) {
            str = "";
        }
        textExtraStruct.setSecUid(str);
        return textExtraStruct;
    }

    @JvmStatic
    public static final TextExtraStruct LIZIZ(int i, int i2, String str, String str2, String str3) {
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setAtUserType("");
        textExtraStruct.setType(0);
        textExtraStruct.setSubType(23);
        textExtraStruct.setStart(i);
        textExtraStruct.setEnd(i2);
        if (str == null) {
            str = "";
        }
        textExtraStruct.setUserId(str);
        if (str2 == null) {
            str2 = "";
        }
        textExtraStruct.setSecUid(str2);
        if (str3 == null) {
            str3 = "";
        }
        textExtraStruct.setAwemeId(str3);
        return textExtraStruct;
    }
}
