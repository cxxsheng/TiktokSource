package com.bytedance.im.core.internal.db.wrapper.delegate;

import android.util.Pair;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public interface IOpenHelper {
    void close();

    Pair<Boolean, String> doReconstructDB(String str, Function1<Integer, Unit> function1);

    ISQLiteDatabase getIWritableDatabase();
}
