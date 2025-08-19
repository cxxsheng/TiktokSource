package com.ss.android.ugc.aweme.closefriends.relation.sk2;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CloseFriendsManageParams implements Serializable {
    public final String cameraPreviousPage;
    public final String enterFrom;
    public final String enterMethod;
    public final String momentPreviousPage;
    public final String publishBtnText;
    public final String scene;
    public final Function0<Unit> successCallback;

    public final CloseFriendsManageParams copy(String scene, String enterFrom, String enterMethod, String cameraPreviousPage, Function0<Unit> function0, String str, String str2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(cameraPreviousPage, "cameraPreviousPage");
        return new CloseFriendsManageParams(scene, enterFrom, enterMethod, cameraPreviousPage, function0, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseFriendsManageParams)) {
            return false;
        }
        CloseFriendsManageParams closeFriendsManageParams = (CloseFriendsManageParams) obj;
        return Intrinsics.areEqual(this.scene, closeFriendsManageParams.scene) && Intrinsics.areEqual(this.enterFrom, closeFriendsManageParams.enterFrom) && Intrinsics.areEqual(this.enterMethod, closeFriendsManageParams.enterMethod) && Intrinsics.areEqual(this.cameraPreviousPage, closeFriendsManageParams.cameraPreviousPage) && Intrinsics.areEqual(this.successCallback, closeFriendsManageParams.successCallback) && Intrinsics.areEqual(this.publishBtnText, closeFriendsManageParams.publishBtnText) && Intrinsics.areEqual(this.momentPreviousPage, closeFriendsManageParams.momentPreviousPage);
    }

    public int hashCode() {
        int iHashCode = ((((((this.scene.hashCode() * 31) + this.enterFrom.hashCode()) * 31) + this.enterMethod.hashCode()) * 31) + this.cameraPreviousPage.hashCode()) * 31;
        Function0<Unit> function0 = this.successCallback;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str = this.publishBtnText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.momentPreviousPage;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsManageParams(scene=");
        sb.append(this.scene);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", cameraPreviousPage=");
        sb.append(this.cameraPreviousPage);
        sb.append(", successCallback=");
        sb.append(this.successCallback);
        sb.append(", publishBtnText=");
        sb.append(this.publishBtnText);
        sb.append(", momentPreviousPage=");
        sb.append(this.momentPreviousPage);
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

    public final String getMomentPreviousPage() {
        return this.momentPreviousPage;
    }

    public final String getPublishBtnText() {
        return this.publishBtnText;
    }

    public final String getScene() {
        return this.scene;
    }

    public final Function0<Unit> getSuccessCallback() {
        return this.successCallback;
    }

    public CloseFriendsManageParams() {
        this("", "", "", "", null, null, null);
    }

    public CloseFriendsManageParams(String scene, String enterFrom, String enterMethod, String cameraPreviousPage, Function0<Unit> function0, String str, String str2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(cameraPreviousPage, "cameraPreviousPage");
        this.scene = scene;
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.cameraPreviousPage = cameraPreviousPage;
        this.successCallback = function0;
        this.publishBtnText = str;
        this.momentPreviousPage = str2;
    }
}
