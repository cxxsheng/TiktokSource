package com.bytedance.bdp.appbase.base.launchcache.meta;

import com.bytedance.bdp.appbase.errorcode.ErrorCode;

/* loaded from: classes4.dex */
public class MetaParseException extends Exception {
    public final ErrorCode.META errorCode;
    public final String errorMsg;

    public MetaParseException(ErrorCode.META meta, String str) {
        this.errorCode = meta;
        this.errorMsg = str;
    }
}
