package com.dragon.reader.lib.context;

import X.C0H99;
import X.C0H9B;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class ReaderContentProvider extends ContentProvider {
    public int com_dragon_reader_lib_context_ReaderContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_dragon_reader_lib_context_ReaderContentProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_dragon_reader_lib_context_ReaderContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_dragon_reader_lib_context_ReaderContentProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_dragon_reader_lib_context_ReaderContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context != null) {
            new WeakReference(context);
            C0H9B.LIZ = new WeakReference<>(context);
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ReaderBaseApplication_onCreate");
            transmitHandler.post(new C0H99(context));
            return true;
        }
        return true;
    }

    public static String com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(ReaderContentProvider readerContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, readerContentProvider.getClass().getCanonicalName());
        return readerContentProvider.com_dragon_reader_lib_context_ReaderContentProvider__getType$___twin___(uri);
    }

    public static Uri com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(ReaderContentProvider readerContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, readerContentProvider.getClass().getCanonicalName());
        return readerContentProvider.com_dragon_reader_lib_context_ReaderContentProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(ReaderContentProvider readerContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, readerContentProvider.getClass().getCanonicalName());
        return readerContentProvider.com_dragon_reader_lib_context_ReaderContentProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(ReaderContentProvider readerContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, readerContentProvider.getClass().getCanonicalName());
        return readerContentProvider.com_dragon_reader_lib_context_ReaderContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_dragon_reader_lib_context_ReaderContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(ReaderContentProvider readerContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, readerContentProvider.getClass().getCanonicalName());
        return readerContentProvider.com_dragon_reader_lib_context_ReaderContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
