package com.bytedance.im.core.internal.db.wcdb;

import android.database.Cursor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes13.dex */
public class CursorImpl extends MultiInstanceBaseObject implements ICursor {
    public final Cursor a;

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final void close() {
        this.a.close();
    }

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final int getCount() {
        return this.a.getCount();
    }

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final boolean moveToFirst() {
        return this.a.moveToFirst();
    }

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final boolean moveToNext() {
        try {
            return this.a.moveToNext();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.wc.CursorImpl", "movtnex", "java/lang/Throwable", ProfileManager.VERSION);
            loge("Exception when move to next in CursorImpl", th);
            IMMonitor.LIZLLL(this.imSdkContext, th);
            return false;
        }
    }

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final byte[] getBlob(int i) {
        return this.a.getBlob(i);
    }

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final int getInt(int i) {
        return this.a.getInt(i);
    }

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final long getLong(int i) {
        return this.a.getLong(i);
    }

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final String getString(int i) {
        return this.a.getString(i);
    }

    @Override // com.bytedance.im.core.db.wrapper.ICursor
    public final int getColumnIndex(String str) {
        Cursor cursor = this.a;
        if (!HeliosOptimize.shouldSkip(104503, cursor)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                extraInfo.setHashTokenValue(604516125);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
                int columnIndex = cursor.getColumnIndex(str);
                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                return columnIndex;
            }
        }
        return cursor.getColumnIndex(str);
    }

    public CursorImpl(IMSdkContext iMSdkContext, Cursor cursor) {
        super(iMSdkContext);
        this.a = cursor;
    }
}
