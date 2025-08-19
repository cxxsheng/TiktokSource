package com.oplus.channel.client.provider;

import X.C0H58;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.channel.client.ClientProxy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class ChannelClientProvider extends ContentProvider {
    public static final a Companion = new a();

    public static final class a {
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_oplus_channel_client_provider_ChannelClientProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    public String com_oplus_channel_client_provider_ChannelClientProvider__getType$___twin___(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Uri com_oplus_channel_client_provider_ChannelClientProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public Cursor com_oplus_channel_client_provider_ChannelClientProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    public int com_oplus_channel_client_provider_ChannelClientProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(ChannelClientProvider channelClientProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, channelClientProvider.getClass().getCanonicalName());
        return channelClientProvider.com_oplus_channel_client_provider_ChannelClientProvider__getType$___twin___(uri);
    }

    public static Uri com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(ChannelClientProvider channelClientProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, channelClientProvider.getClass().getCanonicalName());
        return channelClientProvider.com_oplus_channel_client_provider_ChannelClientProvider__insert$___twin___(uri, contentValues);
    }

    public Bundle com_oplus_channel_client_provider_ChannelClientProvider__call$___twin___(String method, String str, Bundle bundle) {
        Object next;
        Intrinsics.checkNotNullParameter(method, "method");
        Bundle bundle2 = new Bundle();
        if (!Intrinsics.areEqual(method, "pull")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call, failed with method=");
            sb.append(method);
            sb.append(", arg=");
            sb.append((Object) str);
            sb.append(", extras=");
            sb.append(bundle);
            C0H58.LJ(StringBuilderCache.release(sb));
            bundle2.putInt("call_result", 1);
            return bundle2;
        }
        if (str == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("call, failed with method=");
            sb2.append(method);
            sb2.append(", arg=");
            sb2.append((Object) str);
            sb2.append(", extras=");
            sb2.append(bundle);
            C0H58.LJ(StringBuilderCache.release(sb2));
            bundle2.putInt("call_result", 1);
            return bundle2;
        }
        Iterator it = ((ArrayList) com.oplus.channel.client.a.LIZJ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ClientProxy) next).LIZIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ClientProxy clientProxy = (ClientProxy) next;
        if (clientProxy == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("call, failed with clientProxy=");
            sb3.append(clientProxy);
            sb3.append(", clientName=");
            sb3.append((Object) str);
            C0H58.LJ(StringBuilderCache.release(sb3));
            bundle2.putInt("call_result", 1);
            return bundle2;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("call, clientProxy=");
        sb4.append(clientProxy);
        sb4.append(", clientName=");
        sb4.append((Object) str);
        C0H58.LIZLLL(StringBuilderCache.release(sb4));
        if (bundle != null && bundle.getByteArray("RESULT_COMMAND_LIST") != null) {
            C0H58.LIZ("call, has RESULT_COMMAND_LIST in extras");
            clientProxy.LJ(clientProxy.LIZIZ(bundle).LIZ);
            bundle2.putInt("call_result", 0);
            bundle2.putBoolean("consumed", true);
            return bundle2;
        }
        C0H58.LIZ("call, has no RESULT_COMMAND_LIST in extras");
        clientProxy.LJII();
        bundle2.putInt("call_result", 0);
        return bundle2;
    }

    public static Bundle com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(ChannelClientProvider channelClientProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, channelClientProvider.getClass().getCanonicalName());
        return channelClientProvider.com_oplus_channel_client_provider_ChannelClientProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(ChannelClientProvider channelClientProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, channelClientProvider.getClass().getCanonicalName());
        return channelClientProvider.com_oplus_channel_client_provider_ChannelClientProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(ChannelClientProvider channelClientProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, channelClientProvider.getClass().getCanonicalName());
        return channelClientProvider.com_oplus_channel_client_provider_ChannelClientProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_oplus_channel_client_provider_ChannelClientProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(ChannelClientProvider channelClientProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, channelClientProvider.getClass().getCanonicalName());
        return channelClientProvider.com_oplus_channel_client_provider_ChannelClientProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
