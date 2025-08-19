package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import android.view.View;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AvatarState extends C05I4 {
    public final boolean blurAvatar;
    public final int blurRadius;
    public final Function1<Unit, Unit> clickListener;
    public final String contentDesc;
    public final Function1<View, Unit> doubleClickListener;
    public final boolean isSender;
    public final Function1<Unit, Unit> longClickListener;
    public final Integer resId;
    public final boolean showAiIcon;
    public final boolean uiEnable;
    public final UrlModel uri;
    public final int visibility;

    public final AvatarState copy(boolean z, UrlModel urlModel, Integer num, boolean z2, boolean z3, String contentDesc, int i, Function1<? super Unit, Unit> function1, Function1<? super Unit, Unit> function12, Function1<? super View, Unit> function13, boolean z4, int i2) {
        Intrinsics.checkNotNullParameter(contentDesc, "contentDesc");
        return new AvatarState(z, urlModel, num, z2, z3, contentDesc, i, function1, function12, function13, z4, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvatarState)) {
            return false;
        }
        AvatarState avatarState = (AvatarState) obj;
        return this.isSender == avatarState.isSender && Intrinsics.areEqual(this.uri, avatarState.uri) && Intrinsics.areEqual(this.resId, avatarState.resId) && this.showAiIcon == avatarState.showAiIcon && this.uiEnable == avatarState.uiEnable && Intrinsics.areEqual(this.contentDesc, avatarState.contentDesc) && this.visibility == avatarState.visibility && Intrinsics.areEqual(this.clickListener, avatarState.clickListener) && Intrinsics.areEqual(this.longClickListener, avatarState.longClickListener) && Intrinsics.areEqual(this.doubleClickListener, avatarState.doubleClickListener) && this.blurAvatar == avatarState.blurAvatar && this.blurRadius == avatarState.blurRadius;
    }

    public int hashCode() {
        int i = (this.isSender ? 1231 : 1237) * 31;
        UrlModel urlModel = this.uri;
        int iHashCode = (i + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.resId;
        int iHashCode2 = (((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.showAiIcon ? 1231 : 1237)) * 31) + (this.uiEnable ? 1231 : 1237)) * 31) + this.contentDesc.hashCode()) * 31) + this.visibility) * 31;
        Function1<Unit, Unit> function1 = this.clickListener;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<Unit, Unit> function12 = this.longClickListener;
        int iHashCode4 = (iHashCode3 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<View, Unit> function13 = this.doubleClickListener;
        return ((((iHashCode4 + (function13 != null ? function13.hashCode() : 0)) * 31) + (this.blurAvatar ? 1231 : 1237)) * 31) + this.blurRadius;
    }

    public String toString() {
        return "AvatarState(isSender=" + this.isSender + ", uri=" + this.uri + ", resId=" + this.resId + ", showAiIcon=" + this.showAiIcon + ", uiEnable=" + this.uiEnable + ", contentDesc=" + this.contentDesc + ", visibility=" + this.visibility + ", clickListener=" + this.clickListener + ", longClickListener=" + this.longClickListener + ", doubleClickListener=" + this.doubleClickListener + ", blurAvatar=" + this.blurAvatar + ", blurRadius=" + this.blurRadius + ')';
    }

    public final boolean getBlurAvatar() {
        return this.blurAvatar;
    }

    public final int getBlurRadius() {
        return this.blurRadius;
    }

    public final Function1<Unit, Unit> getClickListener() {
        return this.clickListener;
    }

    public final String getContentDesc() {
        return this.contentDesc;
    }

    public final Function1<View, Unit> getDoubleClickListener() {
        return this.doubleClickListener;
    }

    public final Function1<Unit, Unit> getLongClickListener() {
        return this.longClickListener;
    }

    public final Integer getResId() {
        return this.resId;
    }

    public final boolean getShowAiIcon() {
        return this.showAiIcon;
    }

    public final boolean getUiEnable() {
        return this.uiEnable;
    }

    public final UrlModel getUri() {
        return this.uri;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public AvatarState() {
        this(false, null, null, false, false, "", 0, null, null, null, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AvatarState(boolean z, UrlModel urlModel, Integer num, boolean z2, boolean z3, String contentDesc, int i, Function1<? super Unit, Unit> function1, Function1<? super Unit, Unit> function12, Function1<? super View, Unit> function13, boolean z4, int i2) {
        Intrinsics.checkNotNullParameter(contentDesc, "contentDesc");
        this.isSender = z;
        this.uri = urlModel;
        this.resId = num;
        this.showAiIcon = z2;
        this.uiEnable = z3;
        this.contentDesc = contentDesc;
        this.visibility = i;
        this.clickListener = function1;
        this.longClickListener = function12;
        this.doubleClickListener = function13;
        this.blurAvatar = z4;
        this.blurRadius = i2;
    }
}
