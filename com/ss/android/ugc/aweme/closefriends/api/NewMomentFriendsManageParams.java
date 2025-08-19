package com.ss.android.ugc.aweme.closefriends.api;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NewMomentFriendsManageParams implements Serializable {
    public final String cameraPreviousPage;
    public final String enterFrom;
    public final String enterMethod;
    public final String scene;
    public final Function0<Unit> successCallback;

    public final NewMomentFriendsManageParams copy(String scene, String enterFrom, String enterMethod, String cameraPreviousPage, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(cameraPreviousPage, "cameraPreviousPage");
        return new NewMomentFriendsManageParams(scene, enterFrom, enterMethod, cameraPreviousPage, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewMomentFriendsManageParams)) {
            return false;
        }
        NewMomentFriendsManageParams newMomentFriendsManageParams = (NewMomentFriendsManageParams) obj;
        return Intrinsics.areEqual(this.scene, newMomentFriendsManageParams.scene) && Intrinsics.areEqual(this.enterFrom, newMomentFriendsManageParams.enterFrom) && Intrinsics.areEqual(this.enterMethod, newMomentFriendsManageParams.enterMethod) && Intrinsics.areEqual(this.cameraPreviousPage, newMomentFriendsManageParams.cameraPreviousPage) && Intrinsics.areEqual(this.successCallback, newMomentFriendsManageParams.successCallback);
    }

    public int hashCode() {
        int iHashCode = ((((((this.scene.hashCode() * 31) + this.enterFrom.hashCode()) * 31) + this.enterMethod.hashCode()) * 31) + this.cameraPreviousPage.hashCode()) * 31;
        Function0<Unit> function0 = this.successCallback;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMomentFriendsManageParams(scene=");
        sb.append(this.scene);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", cameraPreviousPage=");
        sb.append(this.cameraPreviousPage);
        sb.append(", successCallback=");
        sb.append(this.successCallback);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCameraPreviousPage() {
        return this.cameraPreviousPage;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getScene() {
        return this.scene;
    }

    public final Function0<Unit> getSuccessCallback() {
        return this.successCallback;
    }

    public NewMomentFriendsManageParams(String scene, String enterFrom, String enterMethod, String cameraPreviousPage, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(cameraPreviousPage, "cameraPreviousPage");
        this.scene = scene;
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.cameraPreviousPage = cameraPreviousPage;
        this.successCallback = function0;
    }
}
