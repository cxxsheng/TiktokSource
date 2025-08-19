package com.bytedance.im.core.model;

import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;

/* loaded from: classes37.dex */
public interface IIMDBHelper {
    public static final Companion LLLLL = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final String[] LIZIZ = {"", "-journal", "-wal", ".sm", ".bak", "-vfslog", "-vfslo1"};
    }

    ISQLiteDatabase LLJLLL(boolean z);
}
