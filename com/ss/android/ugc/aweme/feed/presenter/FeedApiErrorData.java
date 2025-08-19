package com.ss.android.ugc.aweme.feed.presenter;

import X.InterfaceC1023240ccp;
import com.ss.android.ugc.aweme.c2feed.helper.FixSizeLinkedList;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedApiErrorData implements InterfaceC1023240ccp {
    public long createTime;
    public String imprId = "";
    public FixSizeLinkedList<Integer> errorCodeList = new FixSizeLinkedList<>(10);
    public transient FixSizeLinkedList<String> errorMsgList = new FixSizeLinkedList<>(10);
    public String provider = "";

    @Override // X.InterfaceC1023240ccp
    public long createTime() {
        return this.createTime;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final FixSizeLinkedList<Integer> getErrorCodeList() {
        return this.errorCodeList;
    }

    public final FixSizeLinkedList<String> getErrorMsgList() {
        return this.errorMsgList;
    }

    public final String getImprId() {
        return this.imprId;
    }

    public final String getProvider() {
        return this.provider;
    }

    @Override // X.InterfaceC1023240ccp
    public String id() {
        return this.imprId;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setErrorCodeList(FixSizeLinkedList<Integer> fixSizeLinkedList) {
        Intrinsics.checkNotNullParameter(fixSizeLinkedList, "<set-?>");
        this.errorCodeList = fixSizeLinkedList;
    }

    public final void setErrorMsgList(FixSizeLinkedList<String> fixSizeLinkedList) {
        Intrinsics.checkNotNullParameter(fixSizeLinkedList, "<set-?>");
        this.errorMsgList = fixSizeLinkedList;
    }

    public final void setImprId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imprId = str;
    }

    public final void setProvider(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.provider = str;
    }

    public final void addErrorCode(int i) {
        this.errorCodeList.add(Integer.valueOf(i));
    }

    public final void addErrorMsg(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.errorMsgList.add(StringExtKt.LIZ(CameraPositionSearchWaitTime.DEFAULT, errorMsg));
    }
}
