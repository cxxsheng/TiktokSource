package com.bytedance.im.core.internal.db.base;

import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;

/* loaded from: classes37.dex */
public interface IIMDbHelperMultiInstanceExt {
    void close(ICursor iCursor);

    void close(ISQLiteStatement iSQLiteStatement);

    String getBinderContent(int i);
}
