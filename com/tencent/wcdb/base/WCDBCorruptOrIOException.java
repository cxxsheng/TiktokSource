package com.tencent.wcdb.base;

import com.tencent.wcdb.base.WCDBException;

/* loaded from: classes37.dex */
public class WCDBCorruptOrIOException extends WCDBException {
    public WCDBCorruptOrIOException(WCDBException.Level level, WCDBException.Code code, long j) {
        super(level, code, j);
    }
}
