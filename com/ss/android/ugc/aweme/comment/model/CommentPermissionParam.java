package com.ss.android.ugc.aweme.comment.model;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.constants.CommentConstants$PermissionChangeScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPermissionParam {
    public final String aid;
    public final Aweme aweme;
    public final Function1<Integer, Unit> callback;
    public final Context context;
    public final int initPermission;
    public final Pair<String, String> params;
    public final CommentConstants$PermissionChangeScene permissionChangeScene;

    public CommentPermissionParam() {
        throw null;
    }

    public final String LIZ() {
        return this.aid;
    }

    public final Aweme LIZIZ() {
        return this.aweme;
    }

    public final Function1<Integer, Unit> LIZJ() {
        return this.callback;
    }

    public final Context LIZLLL() {
        return this.context;
    }

    public final int LJ() {
        return this.initPermission;
    }

    public final Pair<String, String> LJFF() {
        return this.params;
    }

    public final CommentConstants$PermissionChangeScene LJI() {
        return this.permissionChangeScene;
    }

    public CommentPermissionParam(String str, Context context, Pair pair, CommentConstants$PermissionChangeScene permissionChangeScene, int i, Aweme aweme, Function1 function1, int i2) {
        permissionChangeScene = (i2 & 8) != 0 ? CommentConstants$PermissionChangeScene.VIDEO : permissionChangeScene;
        i = (i2 & 16) != 0 ? 0 : i;
        aweme = (i2 & 32) != 0 ? null : aweme;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionChangeScene, "permissionChangeScene");
        this.aid = str;
        this.context = context;
        this.params = pair;
        this.permissionChangeScene = permissionChangeScene;
        this.initPermission = i;
        this.aweme = aweme;
        this.callback = function1;
    }
}
