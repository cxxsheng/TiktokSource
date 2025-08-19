package com.bytedance.mira.core;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.bytedance.android.ug.expore.ExploreServiceImpl;

/* loaded from: classes3.dex */
public class Courier extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_bytedance_mira_core_Courier__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_mira_core_Courier__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_mira_core_Courier__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_mira_core_Courier__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_mira_core_Courier__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    public void onTransact(int i, Parcel parcel, Parcel parcel2) {
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static Bundle readFromParcel(Parcel parcel) {
        if (parcel == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        parcel.setDataPosition(0);
        Parcel parcelObtain = Parcel.obtain();
        int iDataSize = parcel.dataSize();
        parcelObtain.writeInt(iDataSize);
        parcelObtain.writeInt(1279544898);
        parcelObtain.appendFrom(parcel, 0, iDataSize);
        parcelObtain.setDataPosition(0);
        bundle.readFromParcel(parcelObtain);
        parcel.recycle();
        return bundle;
    }

    public static Parcel writeToParcel(Bundle bundle) {
        if (bundle == null) {
            return Parcel.obtain();
        }
        Parcel parcelObtain = Parcel.obtain();
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        parcelObtain.readInt();
        parcelObtain.readInt();
        int iDataPosition = parcelObtain.dataPosition();
        int iDataSize = parcelObtain.dataSize() - iDataPosition;
        Parcel parcelObtain2 = Parcel.obtain();
        parcelObtain2.appendFrom(parcelObtain, iDataPosition, iDataSize);
        parcelObtain2.setDataPosition(0);
        parcelObtain.recycle();
        return parcelObtain2;
    }

    public static String com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(Courier courier, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, courier.getClass().getCanonicalName());
        return courier.com_bytedance_mira_core_Courier__getType$___twin___(uri);
    }

    public void execTransact(int i, Parcel parcel, Parcel parcel2) {
        try {
            onTransact(i, parcel, parcel2);
        } catch (Exception e) {
            parcel2.setDataPosition(0);
            parcel2.writeException(e);
        }
        parcel.recycle();
    }

    public static Uri com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(Courier courier, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, courier.getClass().getCanonicalName());
        return courier.com_bytedance_mira_core_Courier__insert$___twin___(uri, contentValues);
    }

    public Bundle com_bytedance_mira_core_Courier__call$___twin___(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str) && "execTransact".equals(str)) {
            Parcel parcelWriteToParcel = writeToParcel(bundle);
            Parcel parcelObtain = Parcel.obtain();
            execTransact(parcelWriteToParcel.readInt(), parcelWriteToParcel, parcelObtain);
            return readFromParcel(parcelObtain);
        }
        return Bundle.EMPTY;
    }

    public static Bundle com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(Courier courier, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, courier.getClass().getCanonicalName());
        return courier.com_bytedance_mira_core_Courier__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(Courier courier, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, courier.getClass().getCanonicalName());
        return courier.com_bytedance_mira_core_Courier__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(Courier courier, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, courier.getClass().getCanonicalName());
        return courier.com_bytedance_mira_core_Courier__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_mira_core_Courier_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(Courier courier, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, courier.getClass().getCanonicalName());
        return courier.com_bytedance_mira_core_Courier__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
