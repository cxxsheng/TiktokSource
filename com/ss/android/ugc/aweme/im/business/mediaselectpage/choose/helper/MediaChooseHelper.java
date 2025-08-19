package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper;

import android.database.Cursor;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaChooseHelper {
    public static final Function1<Cursor, MediaModel> LIZ = AFLambdaS367S0000000_13.get$arr$(132);

    @JvmStatic
    public static final void LIZIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【MediaChooseOpt】");
        sb.append(content);
        IMLog.i(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final <T> List<T> LIZ(Cursor cursor, Function1<? super Cursor, ? extends T> converter) {
        Intrinsics.checkNotNullParameter(converter, "converter");
        if (cursor == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(cursor.getCount());
        if (cursor.getCount() == 0) {
            return arrayList;
        }
        int position = cursor.getPosition();
        if (!cursor.moveToFirst()) {
            return null;
        }
        do {
            arrayList.add(converter.invoke(cursor));
        } while (cursor.moveToNext());
        cursor.moveToPosition(position);
        return arrayList;
    }

    @JvmStatic
    public static final void LIZJ(String content, Throwable e) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【MediaChooseOpt】");
        sb.append(content);
        sb.append(", ERROR: ");
        sb.append(Log.getStackTraceString(e));
        IMLog.i(StringBuilderCache.release(sb));
    }
}
