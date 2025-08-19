package com.ss.android.ugc.aweme.bullet.utils;

import X.InterfaceC1526750piw;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.PackagesInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class BulletUriBuilder {
    public static final BulletUriBuilder LIZ = new BulletUriBuilder();

    @JvmStatic
    public static final Uri oldToNew(String oldUri) {
        Intrinsics.checkNotNullParameter(oldUri, "oldUri");
        return LIZIZ(oldUri, null, null, null);
    }

    @JvmStatic
    public static final String LIZ(String str, String str2) {
        if (str == null) {
            return "";
        }
        Uri uriBuild = Uri.parse(str);
        if (uriBuild != null) {
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            if (TextUtils.isEmpty(uriBuild.getQueryParameter("hybrid_sdk_version"))) {
                if (!TextUtils.isEmpty(str2)) {
                    builderBuildUpon.appendQueryParameter(Constants.PACKAGE_NAME, str2);
                }
                builderBuildUpon.appendQueryParameter("hybrid_sdk_version", "bullet");
                uriBuild = builderBuildUpon.build();
            }
        }
        return String.valueOf(uriBuild);
    }

    @JvmStatic
    public static final Uri LIZJ(Uri uri, String str) {
        if (TextUtils.isEmpty(uri.getQueryParameter("url"))) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        builderBuildUpon.clearQuery();
        for (String str2 : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str2, "url")) {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str2, it.next());
                }
            } else {
                builderBuildUpon.appendQueryParameter(str2, str);
            }
        }
        return builderBuildUpon.build();
    }

    @JvmStatic
    public static final Uri LIZIZ(String oldUri, List<String> list, Bundle bundle, final InterfaceC1526750piw interfaceC1526750piw) {
        Intrinsics.checkNotNullParameter(oldUri, "oldUri");
        Uri uri = Uri.parse(oldUri);
        SchemaConfig schemaConfig = new SchemaConfig();
        if (list != null) {
            schemaConfig.addInterceptor(new PackagesInterceptor(list));
        }
        if (bundle != null) {
            schemaConfig.addInterceptor(new BundleInterceptor(bundle));
        }
        LIZ.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SchemaInterceptor() { // from class: X.0piv
            @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
            public final boolean convert(ISchemaMutableData schemaData) {
                Uri uriLIZ;
                String host;
                Intrinsics.checkNotNullParameter(schemaData, "schemaData");
                if (Intrinsics.areEqual(schemaData.getScheme(), "http") || Intrinsics.areEqual(schemaData.getScheme(), "https") || ((host = schemaData.getHost()) != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "webview", false, 2, (Object) null))) {
                    String string = schemaData.getQueryItems().get("url");
                    if (string == null) {
                        string = schemaData.getOriginUrl().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    String strCheckNeedCutOutParam = BulletService.createIBulletServicebyMonsterPlugin(false).checkNeedCutOutParam(string);
                    InterfaceC1526750piw interfaceC1526750piw2 = interfaceC1526750piw;
                    if (interfaceC1526750piw2 == null || (uriLIZ = interfaceC1526750piw2.LIZ(schemaData.getBundle(), strCheckNeedCutOutParam)) == null) {
                        uriLIZ = Uri.parse(strCheckNeedCutOutParam);
                    }
                } else {
                    uriLIZ = schemaData.getOriginUrl();
                }
                Bundle bundle2 = schemaData.getBundle();
                if (bundle2 != null) {
                    IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                    Intrinsics.checkNotNull(uriLIZ);
                    iBulletServiceCreateIBulletServicebyMonsterPlugin.appendOptimizeParams(uriLIZ, bundle2);
                }
                Intrinsics.checkNotNull(uriLIZ);
                schemaData.LIZIZ(uriLIZ);
                return true;
            }
        });
        schemaConfig.addInterceptors(arrayList);
        SchemaService companion = SchemaService.Companion.getInstance();
        Intrinsics.checkNotNull(uri);
        companion.generateSchemaDataInCache("default_bid", uri, schemaConfig);
        return uri;
    }
}
