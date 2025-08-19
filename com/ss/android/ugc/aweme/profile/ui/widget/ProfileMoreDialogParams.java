package com.ss.android.ugc.aweme.profile.ui.widget;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ProfileMoreDialogParams {
    public final UrlModel avatarUrl;
    public final Function1<Integer, Unit> callback;
    public final String confirmText;
    public final String descText;
    public final String titleText;

    public final ProfileMoreDialogParams copy(UrlModel urlModel, String str, String str2, String str3, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new ProfileMoreDialogParams(urlModel, str, str2, str3, callback);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileMoreDialogParams)) {
            return false;
        }
        ProfileMoreDialogParams profileMoreDialogParams = (ProfileMoreDialogParams) obj;
        return Intrinsics.areEqual(this.avatarUrl, profileMoreDialogParams.avatarUrl) && Intrinsics.areEqual(this.titleText, profileMoreDialogParams.titleText) && Intrinsics.areEqual(this.descText, profileMoreDialogParams.descText) && Intrinsics.areEqual(this.confirmText, profileMoreDialogParams.confirmText) && Intrinsics.areEqual(this.callback, profileMoreDialogParams.callback);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatarUrl;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.titleText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.descText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirmText;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.callback.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileMoreDialogParams(avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", titleText=");
        sb.append(this.titleText);
        sb.append(", descText=");
        sb.append(this.descText);
        sb.append(", confirmText=");
        sb.append(this.confirmText);
        sb.append(", callback=");
        sb.append(this.callback);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatarUrl() {
        return this.avatarUrl;
    }

    public final Function1<Integer, Unit> getCallback() {
        return this.callback;
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    public final String getDescText() {
        return this.descText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileMoreDialogParams(UrlModel urlModel, String str, String str2, String str3, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.avatarUrl = urlModel;
        this.titleText = str;
        this.descText = str2;
        this.confirmText = str3;
        this.callback = callback;
    }
}
