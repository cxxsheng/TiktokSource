package com.oplus.pantanal.seedling.serviceLayer;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.oplus.channel.client.provider.ChannelClientProvider;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class BaseSeedlingCardStrategyProvider extends ChannelClientProvider {
    public static final a Companion = new a();
    public ArrayList<String> allowVisitPackageNameList;
    public PackageManager packageManager;
    public final ArrayList<Integer> sysAppUids = new ArrayList<>();

    public static final class a {
    }

    public BaseSeedlingCardStrategyProvider() {
        ArrayList<String> arrayList = new ArrayList<>();
        this.allowVisitPackageNameList = arrayList;
        arrayList.add("com.coloros.assistantscreen");
        this.allowVisitPackageNameList.add("com.oplus.assistantscreen");
        this.allowVisitPackageNameList.add("com.oplus.cardservice");
        this.allowVisitPackageNameList.add("com.oplus.smartengine");
    }

    private final boolean checkCallPermission() {
        Context applicationContext;
        int callingUid = Binder.getCallingUid();
        if (this.sysAppUids.contains(Integer.valueOf(callingUid))) {
            return true;
        }
        if (callingUid == Process.myUid() || callingUid == 1000) {
            this.sysAppUids.add(Integer.valueOf(callingUid));
            return true;
        }
        if (CollectionsKt___CollectionsKt.contains(this.allowVisitPackageNameList, getCallingPackage())) {
            this.sysAppUids.add(Integer.valueOf(callingUid));
            return true;
        }
        PackageManager packageManager = this.packageManager;
        if (packageManager == null) {
            Context context = getContext();
            packageManager = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getPackageManager();
        }
        this.packageManager = packageManager;
        try {
            Intrinsics.checkNotNull(packageManager);
            String nameForUid = packageManager.getNameForUid(callingUid);
            if (nameForUid != null) {
                PackageManager packageManager2 = this.packageManager;
                Intrinsics.checkNotNull(packageManager2);
                ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager2, nameForUid, 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo, "packageManager!!.getApplicationInfo(it, 0)");
                if ((applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.flags & 1) == 1) {
                    this.sysAppUids.add(Integer.valueOf(callingUid));
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Logger.INSTANCE.e("BaseSeedlingCardStrategyProvider", Intrinsics.stringPlus("checkPermission error:", e.getMessage()));
        }
        Logger.INSTANCE.d("BaseSeedlingCardStrategyProvider", Intrinsics.stringPlus("checkPermission:result: ", Boolean.TRUE));
        return true;
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public Bundle com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__call$___twin___(String method, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (checkCallPermission()) {
            return super.call(method, str, bundle);
        }
        Logger.INSTANCE.e("BaseSeedlingCardStrategyProvider", "call permission limit !");
        return null;
    }

    public int com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (checkCallPermission()) {
            return super.delete(uri, str, strArr);
        }
        Logger.INSTANCE.e("BaseSeedlingCardStrategyProvider", "delete permission limit !");
        return 0;
    }

    public Uri com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (checkCallPermission()) {
            return super.insert(uri, contentValues);
        }
        Logger.INSTANCE.e("BaseSeedlingCardStrategyProvider", "insert permission limit !");
        return null;
    }

    public Cursor com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (checkCallPermission()) {
            return super.query(uri, strArr, str, strArr2, str2);
        }
        Logger.INSTANCE.e("BaseSeedlingCardStrategyProvider", "query permission limit !");
        return null;
    }

    public int com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (checkCallPermission()) {
            return super.update(uri, contentValues, str, strArr);
        }
        Logger.INSTANCE.e("BaseSeedlingCardStrategyProvider", "update permission limit !");
        return 0;
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context != null) {
            this.allowVisitPackageNameList.add(context.getPackageName());
        }
        return super.onCreate();
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // com.oplus.channel.client.provider.ChannelClientProvider, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static Uri com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(BaseSeedlingCardStrategyProvider baseSeedlingCardStrategyProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, baseSeedlingCardStrategyProvider.getClass().getCanonicalName());
        return baseSeedlingCardStrategyProvider.com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__insert$___twin___(uri, contentValues);
    }

    public static Bundle com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(BaseSeedlingCardStrategyProvider baseSeedlingCardStrategyProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, baseSeedlingCardStrategyProvider.getClass().getCanonicalName());
        return baseSeedlingCardStrategyProvider.com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(BaseSeedlingCardStrategyProvider baseSeedlingCardStrategyProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, baseSeedlingCardStrategyProvider.getClass().getCanonicalName());
        return baseSeedlingCardStrategyProvider.com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(BaseSeedlingCardStrategyProvider baseSeedlingCardStrategyProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, baseSeedlingCardStrategyProvider.getClass().getCanonicalName());
        return baseSeedlingCardStrategyProvider.com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(BaseSeedlingCardStrategyProvider baseSeedlingCardStrategyProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, baseSeedlingCardStrategyProvider.getClass().getCanonicalName());
        return baseSeedlingCardStrategyProvider.com_oplus_pantanal_seedling_serviceLayer_BaseSeedlingCardStrategyProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
