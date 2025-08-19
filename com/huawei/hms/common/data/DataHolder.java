package com.huawei.hms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import com.huawei.hms.common.sqlite.HMSCursorWrapper;
import com.huawei.hms.support.log.HMSLog;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes42.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public String[] columns;
    public Bundle columnsBundle;
    public CursorWindow[] cursorWindows;
    public int dataCount;
    public boolean isInstance;
    public boolean mClosed;
    public Bundle metadata;
    public int[] perCursorCounts;
    public int statusCode;
    public int version;
    public static final Parcelable.Creator<DataHolder> CREATOR = new DataHolderCreator();
    public static final Builder BUILDER = new DataHolderBuilderCreator(new String[0], null);

    public final int getCount() {
        return this.dataCount;
    }

    public final Bundle getMetadata() {
        return this.metadata;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final synchronized boolean isClosed() {
        return this.mClosed;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.mClosed) {
            for (CursorWindow cursorWindow : this.cursorWindows) {
                cursorWindow.close();
            }
            this.mClosed = true;
        }
    }

    public final void finalize() throws Throwable {
        if (this.isInstance && this.cursorWindows.length > 0 && !isClosed()) {
            close();
        }
        super.finalize();
    }

    public final void collectColumsAndCount() {
        this.columnsBundle = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.columns;
            if (i2 >= strArr.length) {
                break;
            }
            this.columnsBundle.putInt(strArr[i2], i2);
            i2++;
        }
        this.perCursorCounts = new int[this.cursorWindows.length];
        int startPosition = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.cursorWindows;
            if (i < cursorWindowArr.length) {
                this.perCursorCounts[i] = startPosition;
                startPosition = cursorWindowArr[i].getStartPosition() + this.cursorWindows[i].getNumRows();
                i++;
            } else {
                this.dataCount = startPosition;
                return;
            }
        }
    }

    public static class DataHolderException extends RuntimeException {
        public DataHolderException(String str) {
            super(str);
        }
    }

    public static class Builder {
        public String[] builderColumns;
        public final ArrayList<HashMap<String, Object>> dataCollectionList;
        public final String type;
        public final HashMap<Object, Integer> typeAndDataCollectionCountMapping;

        /* JADX WARN: Multi-variable type inference failed */
        public DataHolder build(int i) {
            return new DataHolder(this, i, (Bundle) null);
        }

        public Builder setDataForContentValuesHashMap(HashMap<String, Object> map) {
            Object obj;
            Preconditions.checkNotNull(map, "contentValuesHashMap cannot be null");
            String str = this.type;
            if (str != null && (obj = map.get(str)) != null) {
                Integer num = this.typeAndDataCollectionCountMapping.get(obj);
                if (num != null) {
                    int iIntValue = num.intValue();
                    this.dataCollectionList.remove(iIntValue);
                    this.dataCollectionList.add(iIntValue, map);
                    return this;
                }
                this.typeAndDataCollectionCountMapping.put(obj, Integer.valueOf(this.dataCollectionList.size()));
            }
            this.dataCollectionList.add(map);
            return this;
        }

        public Builder withRow(ContentValues contentValues) {
            Preconditions.checkNotNull(contentValues, "contentValues cannot be null");
            HashMap<String, Object> map = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            return setDataForContentValuesHashMap(map);
        }

        public DataHolder build(int i, Bundle bundle) {
            return new DataHolder(this, i, bundle, -1);
        }

        public Builder(String[] strArr, String str) {
            Preconditions.checkNotNull(strArr, "builderColumnsP cannot be null");
            this.builderColumns = strArr;
            this.dataCollectionList = new ArrayList<>();
            this.type = str;
            this.typeAndDataCollectionCountMapping = new HashMap<>();
        }

        public Builder(String[] strArr, String str, DataHolderBuilderCreator dataHolderBuilderCreator) {
            this(strArr, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Builder builder(String[] strArr) {
        return new Builder(strArr, (String) null);
    }

    public final boolean hasColumn(String str) {
        return this.columnsBundle.containsKey(str);
    }

    public static DataHolder empty(int i) {
        return new DataHolder(BUILDER, i, (Bundle) null);
    }

    public final int getWindowIndex(int i) {
        boolean z;
        int[] iArr;
        int i2 = 0;
        if (i < 0 && i >= this.dataCount) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rowIndex is out of index:");
        sb.append(i);
        Preconditions.checkArgument(z, StringBuilderCache.release(sb));
        while (true) {
            iArr = this.perCursorCounts;
            if (i2 >= iArr.length) {
                break;
            }
            if (i < iArr[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        if (i2 == iArr.length) {
            return i2 - 1;
        }
        return i2;
    }

    public static CursorWindow[] getCursorWindows(HMSCursorWrapper hMSCursorWrapper) {
        int numRows;
        ArrayList arrayList = new ArrayList();
        try {
            int count = hMSCursorWrapper.getCount();
            CursorWindow window = hMSCursorWrapper.getWindow();
            if (window != null && window.getStartPosition() == 0) {
                window.acquireReference();
                hMSCursorWrapper.setWindow(null);
                arrayList.add(window);
                numRows = window.getNumRows();
            } else {
                numRows = 0;
            }
            arrayList.addAll(iterCursorWrapper(hMSCursorWrapper, numRows, count));
            return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
        } catch (Throwable th) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fail to getCursorWindows: ");
                sb.append(th.getMessage());
                HMSLog.e("DataHolder", StringBuilderCache.release(sb));
                return new CursorWindow[0];
            } finally {
                hMSCursorWrapper.close();
            }
        }
    }

    public static CursorWindow[] getCursorWindows(Builder builder, int i) {
        if (builder.builderColumns.length == 0) {
            return new CursorWindow[0];
        }
        if (i < 0 || i >= builder.dataCollectionList.size()) {
            i = builder.dataCollectionList.size();
        }
        ArrayList<CursorWindow> arrayListIterCursorWindow = iterCursorWindow(builder, i, builder.dataCollectionList.subList(0, i));
        return (CursorWindow[]) arrayListIterCursorWindow.toArray(new CursorWindow[arrayListIterCursorWindow.size()]);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeStringArray(parcel, 1, this.columns, false);
        SafeParcelWriter.writeTypedArray(parcel, 2, this.cursorWindows, i, false);
        SafeParcelWriter.writeInt(parcel, 3, getStatusCode());
        SafeParcelWriter.writeBundle(parcel, 4, getMetadata(), false);
        SafeParcelWriter.writeInt(parcel, 1000, this.version);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        if ((i & 1) != 0) {
            close();
        }
    }

    private void checkAvailable(String str, int i) {
        String strRelease;
        Bundle bundle = this.columnsBundle;
        if (bundle != null && bundle.containsKey(str)) {
            if (isClosed()) {
                strRelease = "buffer has been closed";
            } else if (i >= 0 && i < this.dataCount) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("row is out of index:");
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot find column: ");
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        }
        Preconditions.checkArgument(strRelease.isEmpty(), strRelease);
    }

    public DataHolder(HMSCursorWrapper hMSCursorWrapper, int i, Bundle bundle) {
        this(hMSCursorWrapper.getColumnNames(), getCursorWindows(hMSCursorWrapper), i, bundle);
    }

    public final boolean hasNull(String str, int i, int i2) {
        checkAvailable(str, i);
        if (this.cursorWindows[i2].getType(i, this.columnsBundle.getInt(str)) == 0) {
            return true;
        }
        return false;
    }

    public static ArrayList<CursorWindow> iterCursorWrapper(HMSCursorWrapper hMSCursorWrapper, int i, int i2) {
        ArrayList<CursorWindow> arrayList = new ArrayList<>();
        while (i < i2 && hMSCursorWrapper.moveToPosition(i)) {
            CursorWindow window = hMSCursorWrapper.getWindow();
            if (window == null) {
                window = new CursorWindow((String) null);
                window.setStartPosition(i);
                hMSCursorWrapper.fillWindow(i, window);
            } else {
                window.acquireReference();
                hMSCursorWrapper.setWindow(null);
            }
            if (window.getNumRows() == 0) {
                break;
            }
            arrayList.add(window);
            i = window.getNumRows() + window.getStartPosition();
        }
        return arrayList;
    }

    public DataHolder(Builder builder, int i, Bundle bundle) {
        this(builder.builderColumns, getCursorWindows(builder, -1), i, (Bundle) null);
    }

    public static ArrayList<CursorWindow> iterCursorWindow(Builder builder, int i, List list) {
        ArrayList<CursorWindow> arrayList = new ArrayList<>();
        CursorWindow cursorWindow = new CursorWindow((String) null);
        cursorWindow.setNumColumns(builder.builderColumns.length);
        arrayList.add(cursorWindow);
        for (int i2 = 0; i2 < i; i2++) {
            try {
                if (!cursorWindow.allocRow()) {
                    HMSLog.d("DataHolder", "Failed to allocate a row");
                    cursorWindow = new CursorWindow((String) null);
                    cursorWindow.setStartPosition(i2);
                    cursorWindow.setNumColumns(builder.builderColumns.length);
                    if (!cursorWindow.allocRow()) {
                        HMSLog.e("DataHolder", "Failed to retry to allocate a row");
                        return arrayList;
                    }
                    arrayList.add(cursorWindow);
                }
                HashMap map = (HashMap) list.get(i2);
                boolean zPutValue = true;
                int i3 = 0;
                while (true) {
                    String[] strArr = builder.builderColumns;
                    if (i3 >= strArr.length || !(zPutValue = putValue(cursorWindow, map.get(strArr[i3]), i2, i3))) {
                        break;
                    }
                    i3++;
                }
                if (!zPutValue) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fail to put data for row ");
                    sb.append(i2);
                    HMSLog.d("DataHolder", StringBuilderCache.release(sb));
                    cursorWindow.freeLastRow();
                    CursorWindow cursorWindow2 = new CursorWindow((String) null);
                    cursorWindow2.setStartPosition(i2);
                    cursorWindow2.setNumColumns(builder.builderColumns.length);
                    arrayList.add(cursorWindow2);
                    return arrayList;
                }
            } catch (RuntimeException e) {
                Iterator<CursorWindow> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().close();
                }
                throw e;
            }
        }
        return arrayList;
    }

    public DataHolder(Cursor cursor, int i, Bundle bundle) {
        this(new HMSCursorWrapper(cursor), i, bundle);
    }

    public DataHolder(Builder builder, int i, Bundle bundle, int i2) {
        this(builder.builderColumns, getCursorWindows(builder, -1), i, bundle);
    }

    public final void copyToBuffer(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        checkAvailable(str, i);
        this.cursorWindows[i2].copyStringToBuffer(i, this.columnsBundle.getInt(str), charArrayBuffer);
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        Preconditions.checkNotNull(strArr, "columnsP cannot be null");
        Preconditions.checkNotNull(cursorWindowArr, "cursorWindowP cannot be null");
        this.mClosed = false;
        this.isInstance = true;
        this.version = 1;
        this.columns = strArr;
        this.cursorWindows = cursorWindowArr;
        this.statusCode = i;
        this.metadata = bundle;
        collectColumsAndCount();
    }

    public static boolean putValue(CursorWindow cursorWindow, Object obj, int i, int i2) {
        long j;
        if (obj == null) {
            return cursorWindow.putNull(i, i2);
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                j = 1;
            } else {
                j = 0;
            }
            return cursorWindow.putLong(j, i, i2);
        }
        if (obj instanceof Integer) {
            return cursorWindow.putLong(((Integer) obj).intValue(), i, i2);
        }
        if (obj instanceof Long) {
            return cursorWindow.putLong(((Long) obj).longValue(), i, i2);
        }
        if (obj instanceof Float) {
            return cursorWindow.putDouble(((Float) obj).floatValue(), i, i2);
        }
        if (obj instanceof Double) {
            return cursorWindow.putDouble(((Double) obj).doubleValue(), i, i2);
        }
        if (obj instanceof String) {
            return cursorWindow.putString((String) obj, i, i2);
        }
        if (obj instanceof byte[]) {
            return cursorWindow.putBlob((byte[]) obj, i, i2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsupported type for column: ");
        sb.append(obj);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final Object getValue(String str, int i, int i2, String str2) {
        str2.getClass();
        boolean z = true;
        switch (str2.hashCode()) {
            case -1092271849:
                if (!str2.equals("type_float")) {
                    return null;
                }
                checkAvailable(str, i);
                return Float.valueOf(this.cursorWindows[i2].getFloat(i, this.columnsBundle.getInt(str)));
            case -870070237:
                if (!str2.equals("type_boolean")) {
                    return null;
                }
                checkAvailable(str, i);
                if (this.cursorWindows[i2].getLong(i, this.columnsBundle.getInt(str)) != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case -675993238:
                if (!str2.equals("type_int")) {
                    return null;
                }
                checkAvailable(str, i);
                return Integer.valueOf(this.cursorWindows[i2].getInt(i, this.columnsBundle.getInt(str)));
            case 445002870:
                if (!str2.equals("type_double")) {
                    return null;
                }
                checkAvailable(str, i);
                return Double.valueOf(this.cursorWindows[i2].getDouble(i, this.columnsBundle.getInt(str)));
            case 519136353:
                if (!str2.equals("type_long")) {
                    return null;
                }
                checkAvailable(str, i);
                return Long.valueOf(this.cursorWindows[i2].getLong(i, this.columnsBundle.getInt(str)));
            case 878975158:
                if (!str2.equals("type_string")) {
                    return null;
                }
                checkAvailable(str, i);
                return this.cursorWindows[i2].getString(i, this.columnsBundle.getInt(str));
            case 1300508295:
                if (!str2.equals("type_byte_array")) {
                    return null;
                }
                checkAvailable(str, i);
                return this.cursorWindows[i2].getBlob(i, this.columnsBundle.getInt(str));
            default:
                return null;
        }
    }

    public DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.mClosed = false;
        this.isInstance = true;
        this.version = i;
        this.columns = strArr;
        this.cursorWindows = cursorWindowArr;
        this.statusCode = i2;
        this.metadata = bundle;
        collectColumsAndCount();
    }
}
