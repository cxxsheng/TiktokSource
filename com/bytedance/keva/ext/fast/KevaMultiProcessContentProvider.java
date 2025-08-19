package com.bytedance.keva.ext.fast;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.keva.Keva;
import com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public class KevaMultiProcessContentProvider extends ContentProvider {
    public static final KevaMultiProcessFastAIDL.Stub stub = new KevaMultiProcessFastAIDL.Stub() { // from class: com.bytedance.keva.ext.fast.KevaMultiProcessContentProvider.1
        public final Map<String, Keva> mImplMap = new HashMap();

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void init(String str, boolean z, boolean z2) {
            initKeva(str, z, z2);
        }

        private Keva getImpl(String str, boolean z, boolean z2) {
            return initKeva(str, z, z2);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public ValueWrapper[] buildNewMap(String str, boolean z, boolean z2) {
            return getAll(str, z, z2);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void clear(String str, boolean z, boolean z2) {
            getImpl(str, z, z2).clear();
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void dump(String str, boolean z, boolean z2) {
            getImpl(str, z, z2).dump();
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public int count(String str, boolean z, boolean z2) {
            return getImpl(str, z, z2).count();
        }

        private Keva initKeva(String str, boolean z, boolean z2) {
            Keva repo;
            Keva keva = this.mImplMap.get(str);
            if (keva == null) {
                synchronized (this.mImplMap) {
                    repo = this.mImplMap.get(str);
                    if (repo == null) {
                        if (z) {
                            if (z2) {
                                repo = Keva.getRepoFromSpSync(KevaMultiProcessFast.getContext(), str, 0);
                            } else {
                                repo = Keva.getRepoFromSp(KevaMultiProcessFast.getContext(), str, 0);
                            }
                        } else if (z2) {
                            repo = Keva.getRepoSync(str, 0);
                        } else {
                            repo = Keva.getRepo(str, 0);
                        }
                        this.mImplMap.put(str, repo);
                    }
                }
                return repo;
            }
            return keva;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public ValueWrapper[] getAll(String str, boolean z, boolean z2) {
            double d;
            Map<String, ?> all = getImpl(str, z, z2).getAll();
            if (all != null) {
                ValueWrapper[] valueWrapperArr = new ValueWrapper[all.size()];
                int i = 0;
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    ValueWrapper valueWrapper = new ValueWrapper();
                    valueWrapper.key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof Boolean) {
                        valueWrapper.valueType = 2;
                        if (((Boolean) value).booleanValue()) {
                            d = 1.0d;
                        } else {
                            d = 0.0d;
                        }
                        valueWrapper.numValue = d;
                    } else if (value instanceof Integer) {
                        valueWrapper.valueType = 1;
                        valueWrapper.numValue = ((Integer) value).intValue();
                    } else if (value instanceof Long) {
                        valueWrapper.valueType = 3;
                        valueWrapper.numValue = ((Long) value).longValue();
                    } else if (value instanceof Float) {
                        valueWrapper.valueType = 4;
                        valueWrapper.numValue = ((Float) value).floatValue();
                    } else if (value instanceof Double) {
                        valueWrapper.valueType = 5;
                        valueWrapper.numValue = ((Double) value).doubleValue();
                    } else if (value instanceof String) {
                        valueWrapper.valueType = 6;
                        valueWrapper.sValue = (String) value;
                    } else if (value instanceof String[]) {
                        valueWrapper.valueType = 55;
                        valueWrapper.sArrayValue = (String[]) value;
                    } else if (value instanceof byte[]) {
                        valueWrapper.valueType = 7;
                        valueWrapper.bArrayValue = (byte[]) value;
                    }
                    valueWrapperArr[i] = valueWrapper;
                    i++;
                }
                return valueWrapperArr;
            }
            return null;
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void erase(String str, boolean z, boolean z2, String str2) {
            getImpl(str, z, z2).erase(str2);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public boolean contains(String str, boolean z, boolean z2, String str2) {
            return getImpl(str, z, z2).contains(str2);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeBoolean(String str, boolean z, boolean z2, String str2, boolean z3) {
            getImpl(str, z, z2).storeBoolean(str2, z3);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeBytes(String str, boolean z, boolean z2, String str2, byte[] bArr) {
            getImpl(str, z, z2).storeBytes(str2, bArr);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeBytesJustDisk(String str, boolean z, boolean z2, String str2, byte[] bArr) {
            getImpl(str, z, z2).storeBytesJustDisk(str2, bArr);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeDouble(String str, boolean z, boolean z2, String str2, double d) {
            getImpl(str, z, z2).storeDouble(str2, d);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeFloat(String str, boolean z, boolean z2, String str2, float f) {
            getImpl(str, z, z2).storeFloat(str2, f);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeInt(String str, boolean z, boolean z2, String str2, int i) {
            getImpl(str, z, z2).storeInt(str2, i);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeLong(String str, boolean z, boolean z2, String str2, long j) {
            getImpl(str, z, z2).storeLong(str2, j);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeString(String str, boolean z, boolean z2, String str2, String str3) {
            getImpl(str, z, z2).storeString(str2, str3);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringArray(String str, boolean z, boolean z2, String str2, String[] strArr) {
            getImpl(str, z, z2).storeStringArray(str2, strArr);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringArrayJustDisk(String str, boolean z, boolean z2, String str2, String[] strArr) {
            getImpl(str, z, z2).storeStringArrayJustDisk(str2, strArr);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringJustDisk(String str, boolean z, boolean z2, String str2, String str3) {
            getImpl(str, z, z2).storeStringJustDisk(str2, str3);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public boolean getBoolean(String str, boolean z, boolean z2, String str2, boolean z3) {
            return getImpl(str, z, z2).getBoolean(str2, z3);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public byte[] getBytes(String str, boolean z, boolean z2, String str2, byte[] bArr) {
            return getImpl(str, z, z2).getBytes(str2, bArr);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public byte[] getBytesJustDisk(String str, boolean z, boolean z2, String str2, byte[] bArr) {
            return getImpl(str, z, z2).getBytesJustDisk(str2, bArr);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public double getDouble(String str, boolean z, boolean z2, String str2, double d) {
            return getImpl(str, z, z2).getDouble(str2, d);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public float getFloat(String str, boolean z, boolean z2, String str2, float f) {
            return getImpl(str, z, z2).getFloat(str2, f);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public int getInt(String str, boolean z, boolean z2, String str2, int i) {
            return getImpl(str, z, z2).getInt(str2, i);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public long getLong(String str, boolean z, boolean z2, String str2, long j) {
            return getImpl(str, z, z2).getLong(str2, j);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public String getString(String str, boolean z, boolean z2, String str2, String str3) {
            return getImpl(str, z, z2).getString(str2, str3);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public String[] getStringArray(String str, boolean z, boolean z2, String str2, String[] strArr) {
            return getImpl(str, z, z2).getStringArray(str2, strArr);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public String[] getStringArrayJustDisk(String str, boolean z, boolean z2, String str2, String[] strArr) {
            return getImpl(str, z, z2).getStringArrayJustDisk(str2, strArr);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public String getStringJustDisk(String str, boolean z, boolean z2, String str2, String str3) {
            return getImpl(str, z, z2).getStringJustDisk(str2, str3);
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringSet(String str, boolean z, boolean z2, String str2, List<String> list) {
            getImpl(str, z, z2).storeStringSet(str2, new HashSet(list));
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public void storeStringSetJustDisk(String str, boolean z, boolean z2, String str2, List<String> list) {
            getImpl(str, z, z2).storeStringSetJustDisk(str2, new HashSet(list));
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public List<String> getStringSet(String str, boolean z, boolean z2, String str2, List<String> list) {
            return new ArrayList(getImpl(str, z, z2).getStringSet(str2, new HashSet(list)));
        }

        @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastAIDL
        public List<String> getStringSetJustDisk(String str, boolean z, boolean z2, String str2, List<String> list) {
            return new ArrayList(getImpl(str, z, z2).getStringSetJustDisk(str2, new HashSet(list)));
        }
    };

    public int com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public int com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(KevaMultiProcessContentProvider kevaMultiProcessContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, kevaMultiProcessContentProvider.getClass().getCanonicalName());
        return kevaMultiProcessContentProvider.com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(KevaMultiProcessContentProvider kevaMultiProcessContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, kevaMultiProcessContentProvider.getClass().getCanonicalName());
        return kevaMultiProcessContentProvider.com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(KevaMultiProcessContentProvider kevaMultiProcessContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, kevaMultiProcessContentProvider.getClass().getCanonicalName());
        return kevaMultiProcessContentProvider.com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__delete$___twin___(uri, str, strArr);
    }

    public Cursor com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return new KevaBinderCursor("keva_fast_binder", new StubParcelable(stub));
    }

    public static int com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(KevaMultiProcessContentProvider kevaMultiProcessContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, kevaMultiProcessContentProvider.getClass().getCanonicalName());
        return kevaMultiProcessContentProvider.com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(KevaMultiProcessContentProvider kevaMultiProcessContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, kevaMultiProcessContentProvider.getClass().getCanonicalName());
        return kevaMultiProcessContentProvider.com_bytedance_keva_ext_fast_KevaMultiProcessContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
