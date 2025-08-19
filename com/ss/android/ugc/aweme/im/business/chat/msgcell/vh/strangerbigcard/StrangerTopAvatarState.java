package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StrangerTopAvatarState extends C05I4 {
    public final UrlModel avatar;
    public final String nickName;
    public final Function0<Unit> onClickListener;
    public final int paddingTop;

    public final StrangerTopAvatarState copy(UrlModel urlModel, String str, int i, Function0<Unit> function0) {
        return new StrangerTopAvatarState(urlModel, str, i, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrangerTopAvatarState)) {
            return false;
        }
        StrangerTopAvatarState strangerTopAvatarState = (StrangerTopAvatarState) obj;
        return Intrinsics.areEqual(this.avatar, strangerTopAvatarState.avatar) && Intrinsics.areEqual(this.nickName, strangerTopAvatarState.nickName) && this.paddingTop == strangerTopAvatarState.paddingTop && Intrinsics.areEqual(this.onClickListener, strangerTopAvatarState.onClickListener);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatar;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.nickName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.paddingTop) * 31;
        Function0<Unit> function0 = this.onClickListener;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrangerTopAvatarState(avatar=");
        sb.append(this.avatar);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", paddingTop=");
        sb.append(this.paddingTop);
        sb.append(", onClickListener=");
        sb.append(this.onClickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Function0<Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public final int getPaddingTop() {
        return this.paddingTop;
    }

    public StrangerTopAvatarState() {
        this(null, "", 24, null);
    }

    public StrangerTopAvatarState(UrlModel urlModel, String str, int i, Function0<Unit> function0) {
        this.avatar = urlModel;
        this.nickName = str;
        this.paddingTop = i;
        this.onClickListener = function0;
    }
}
