package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LongVideoInfoState extends C05I4 {
    public final Function0<Unit> attachCallback;
    public final ShareAwemeContent.LongVideoInfo info;
    public final Message msg;
    public final String text;

    public final LongVideoInfoState copy(Message message, String str, ShareAwemeContent.LongVideoInfo longVideoInfo, Function0<Unit> function0) {
        return new LongVideoInfoState(message, str, longVideoInfo, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongVideoInfoState)) {
            return false;
        }
        LongVideoInfoState longVideoInfoState = (LongVideoInfoState) obj;
        return Intrinsics.areEqual(this.msg, longVideoInfoState.msg) && Intrinsics.areEqual(this.text, longVideoInfoState.text) && Intrinsics.areEqual(this.info, longVideoInfoState.info) && Intrinsics.areEqual(this.attachCallback, longVideoInfoState.attachCallback);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ShareAwemeContent.LongVideoInfo longVideoInfo = this.info;
        int iHashCode3 = (iHashCode2 + (longVideoInfo == null ? 0 : longVideoInfo.hashCode())) * 31;
        Function0<Unit> function0 = this.attachCallback;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongVideoInfoState(msg=");
        sb.append(this.msg);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", info=");
        sb.append(this.info);
        sb.append(", attachCallback=");
        sb.append(this.attachCallback);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function0<Unit> getAttachCallback() {
        return this.attachCallback;
    }

    public final ShareAwemeContent.LongVideoInfo getInfo() {
        return this.info;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final String getText() {
        return this.text;
    }

    public LongVideoInfoState() {
        this(null, null, null, null);
    }

    public LongVideoInfoState(Message message, String str, ShareAwemeContent.LongVideoInfo longVideoInfo, Function0<Unit> function0) {
        this.msg = message;
        this.text = str;
        this.info = longVideoInfo;
        this.attachCallback = function0;
    }
}
