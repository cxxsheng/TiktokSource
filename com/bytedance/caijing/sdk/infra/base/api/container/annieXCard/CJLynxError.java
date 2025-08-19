package com.bytedance.caijing.sdk.infra.base.api.container.annieXCard;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes17.dex */
public final class CJLynxError {
    public static final Companion Companion = new Companion();
    public final Integer code;
    public final String msg;

    public static final class Companion {
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean isFatalError() {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100, 102, 103, 104, 106, 1201, 12002}), this.code);
    }

    public CJLynxError(Integer num, String str) {
        this.code = num;
        this.msg = str;
    }
}
