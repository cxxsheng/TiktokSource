package com.ss.android.ugc.aweme.innerpush.ui;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.data.AVInnerPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RectangleCoverPushContent extends BannerInfo {
    public final String actionText;
    public final String coverUrl;
    public final AVInnerPushMessage innerPushMessage;
    public final Function0<Unit> onAutoDismiss;
    public final Function0<Unit> onConfirm;
    public final Function1<Context, Unit> onShow;
    public final Function0<Unit> onUserDismiss;
    public final String text;
    public final String title;

    public final RectangleCoverPushContent copy(String str, String str2, String str3, String str4, AVInnerPushMessage aVInnerPushMessage, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function1<? super Context, Unit> function1) {
        return new RectangleCoverPushContent(str, str2, str3, str4, aVInnerPushMessage, function0, function02, function03, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RectangleCoverPushContent)) {
            return false;
        }
        RectangleCoverPushContent rectangleCoverPushContent = (RectangleCoverPushContent) obj;
        return Intrinsics.areEqual(this.coverUrl, rectangleCoverPushContent.coverUrl) && Intrinsics.areEqual(this.title, rectangleCoverPushContent.title) && Intrinsics.areEqual(this.text, rectangleCoverPushContent.text) && Intrinsics.areEqual(this.actionText, rectangleCoverPushContent.actionText) && Intrinsics.areEqual(this.innerPushMessage, rectangleCoverPushContent.innerPushMessage) && Intrinsics.areEqual(this.onConfirm, rectangleCoverPushContent.onConfirm) && Intrinsics.areEqual(this.onAutoDismiss, rectangleCoverPushContent.onAutoDismiss) && Intrinsics.areEqual(this.onUserDismiss, rectangleCoverPushContent.onUserDismiss) && Intrinsics.areEqual(this.onShow, rectangleCoverPushContent.onShow);
    }

    public int hashCode() {
        String str = this.coverUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.actionText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AVInnerPushMessage aVInnerPushMessage = this.innerPushMessage;
        int iHashCode5 = (iHashCode4 + (aVInnerPushMessage == null ? 0 : aVInnerPushMessage.hashCode())) * 31;
        Function0<Unit> function0 = this.onConfirm;
        int iHashCode6 = (iHashCode5 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.onAutoDismiss;
        int iHashCode7 = (iHashCode6 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function0<Unit> function03 = this.onUserDismiss;
        int iHashCode8 = (iHashCode7 + (function03 == null ? 0 : function03.hashCode())) * 31;
        Function1<Context, Unit> function1 = this.onShow;
        return iHashCode8 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RectangleCoverPushContent(coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", actionText=");
        sb.append(this.actionText);
        sb.append(", innerPushMessage=");
        sb.append(this.innerPushMessage);
        sb.append(", onConfirm=");
        sb.append(this.onConfirm);
        sb.append(", onAutoDismiss=");
        sb.append(this.onAutoDismiss);
        sb.append(", onUserDismiss=");
        sb.append(this.onUserDismiss);
        sb.append(", onShow=");
        sb.append(this.onShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionText() {
        return this.actionText;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final AVInnerPushMessage getInnerPushMessage() {
        return this.innerPushMessage;
    }

    public final Function0<Unit> getOnAutoDismiss() {
        return this.onAutoDismiss;
    }

    public final Function0<Unit> getOnConfirm() {
        return this.onConfirm;
    }

    public final Function1<Context, Unit> getOnShow() {
        return this.onShow;
    }

    public final Function0<Unit> getOnUserDismiss() {
        return this.onUserDismiss;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RectangleCoverPushContent(String str, String str2, String str3, String str4, AVInnerPushMessage aVInnerPushMessage, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function1<? super Context, Unit> function1) {
        this.coverUrl = str;
        this.title = str2;
        this.text = str3;
        this.actionText = str4;
        this.innerPushMessage = aVInnerPushMessage;
        this.onConfirm = function0;
        this.onAutoDismiss = function02;
        this.onUserDismiss = function03;
        this.onShow = function1;
    }
}
