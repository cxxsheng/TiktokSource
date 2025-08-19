package com.ss.android.ugc.aweme.shortvideo.model;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ExtraMentionUserModel implements Serializable {
    public static final Companion Companion = new Companion();
    public List<Pair<String, String>> userList = new ArrayList();

    public final List<Pair<String, String>> getUserList() {
        return this.userList;
    }

    public static final class Companion {
        public static ExtraMentionUserModel LIZ(String uid, String nickname) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(nickname, "nickname");
            ExtraMentionUserModel extraMentionUserModel = new ExtraMentionUserModel();
            extraMentionUserModel.addMentionUser(uid, nickname);
            return extraMentionUserModel;
        }
    }

    public final void addMentionUser(String uid, String name) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(name)) {
            this.userList.add(new Pair<>(uid, name));
        }
    }
}
