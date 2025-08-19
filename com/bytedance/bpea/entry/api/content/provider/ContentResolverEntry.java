package com.bytedance.bpea.entry.api.content.provider;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS11S2400000_10;
import kotlin.jvm.internal.ALambdaS139S1200000_10;
import kotlin.jvm.internal.ALambdaS284S0300000_10;
import kotlin.jvm.internal.ALambdaS49S0500000_10;
import kotlin.jvm.internal.ALambdaS7S2500000_10;
import kotlin.jvm.internal.ALambdaS80S1300000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ContentResolverEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final ContentProviderResult[] applyBatch(ContentResolver contentResolver, String str, ArrayList<ContentProviderOperation> arrayList, Cert cert) {
        return Companion.applyBatch(contentResolver, str, arrayList, cert);
    }

    @JvmStatic
    public static final int delete(ContentResolver contentResolver, Uri uri, Bundle bundle, Cert cert) {
        return Companion.delete(contentResolver, uri, bundle, cert);
    }

    @JvmStatic
    public static final int delete(ContentResolver contentResolver, Uri uri, String str, String[] strArr, Cert cert) {
        return Companion.delete(contentResolver, uri, str, strArr, cert);
    }

    @JvmStatic
    public static final Uri insert(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Bundle bundle, Cert cert) {
        return Companion.insert(contentResolver, uri, contentValues, bundle, cert);
    }

    @JvmStatic
    public static final Uri insert(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Cert cert) {
        return Companion.insert(contentResolver, uri, contentValues, cert);
    }

    @JvmStatic
    public static final Cursor query(ContentResolver contentResolver, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, Cert cert) {
        return Companion.query(contentResolver, uri, strArr, bundle, cancellationSignal, cert);
    }

    @JvmStatic
    public static final Cursor query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal, Cert cert) {
        return Companion.query(contentResolver, uri, strArr, str, strArr2, str2, cancellationSignal, cert);
    }

    @JvmStatic
    public static final Cursor query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, Cert cert) {
        return Companion.query(contentResolver, uri, strArr, str, strArr2, str2, cert);
    }

    @JvmStatic
    public static final int update(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Bundle bundle, Cert cert) {
        return Companion.update(contentResolver, uri, contentValues, bundle, cert);
    }

    @JvmStatic
    public static final int update(ContentResolver contentResolver, Uri uri, ContentValues contentValues, String str, String[] strArr, Cert cert) {
        return Companion.update(contentResolver, uri, contentValues, str, strArr, cert);
    }

    public static final class Companion {
        public final String analyzeDataType$contentProvider_entry_release(Uri uri) {
            return analyzeDataType$contentProvider_entry_release(uri.getAuthority());
        }

        public final String analyzeDataType$contentProvider_entry_release(String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -845193793) {
                    if (iHashCode == -456066902 && str.equals("com.android.calendar")) {
                        return "calendar";
                    }
                    return "contentProvider";
                }
                if (str.equals("com.android.contacts")) {
                    return "contact";
                }
                return "contentProvider";
            }
            return "contentProvider";
        }

        @JvmStatic
        public final ContentProviderResult[] applyBatch(ContentResolver contentResolver, String str, ArrayList<ContentProviderOperation> arrayList, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(str)}, "contentProvider_applyBatch", 240015), new ALambdaS139S1200000_10(contentResolver, str, arrayList, 0));
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…operations)\n            }");
            return (ContentProviderResult[]) objCheckAndCall;
        }

        @JvmStatic
        public final int delete(final ContentResolver contentResolver, final Uri uri, final Bundle bundle, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_delete", 240019), new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverEntry$Companion$delete$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: com_bytedance_bpea_entry_api_content_provider_ContentResolverEntry$Companion$delete$2_-1234872065_android_content_ContentResolver_delete, reason: not valid java name */
                public static int m379x6daec6c5(ContentResolver contentResolver2, Uri uri2, Bundle bundle2) {
                    if (HeliosOptimize.shouldSkip(240019, contentResolver2)) {
                        return contentResolver2.delete(uri2, bundle2);
                    }
                    Object[] objArr = {uri2, bundle2};
                    if (HeliosOptimize.shouldSkip(240019, contentResolver2, objArr)) {
                        return contentResolver2.delete(uri2, bundle2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/os/Bundle;)I");
                    extraInfo.setHashTokenValue(-1234872065);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver2, objArr, "int", extraInfo);
                    return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver2.delete(uri2, bundle2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(m379x6daec6c5(contentResolver, uri, bundle));
                }
            })).intValue();
        }

        @JvmStatic
        public final Uri insert(ContentResolver contentResolver, Uri uri, ContentValues contentValues, Cert cert) {
            return (Uri) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_insert", 240017), new ALambdaS284S0300000_10(contentResolver, uri, contentValues, 2));
        }

        @JvmStatic
        public final Uri insert(final ContentResolver contentResolver, final Uri uri, final ContentValues contentValues, final Bundle bundle, Cert cert) {
            return (Uri) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_insert", 240017), new Function0<Uri>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverEntry$Companion$insert$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static Uri com_bytedance_bpea_entry_api_content_provider_ContentResolverEntry$Companion$insert$2_321046993_android_content_ContentResolver_insert(ContentResolver contentResolver2, Uri uri2, ContentValues contentValues2, Bundle bundle2) {
                    if (HeliosOptimize.shouldSkip(240017, contentResolver2)) {
                        return contentResolver2.insert(uri2, contentValues2, bundle2);
                    }
                    Object[] objArr = {uri2, contentValues2, bundle2};
                    if (HeliosOptimize.shouldSkip(240017, contentResolver2, objArr)) {
                        return contentResolver2.insert(uri2, contentValues2, bundle2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;Landroid/os/Bundle;)Landroid/net/Uri;");
                    extraInfo.setHashTokenValue(321046993);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(240017, "android/content/ContentResolver", "insert", contentResolver2, objArr, "android.net.Uri", extraInfo);
                    return resultPreInvoke.isIntercept() ? (Uri) resultPreInvoke.getReturnValue() : contentResolver2.insert(uri2, contentValues2, bundle2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Uri invoke() {
                    return com_bytedance_bpea_entry_api_content_provider_ContentResolverEntry$Companion$insert$2_321046993_android_content_ContentResolver_insert(contentResolver, uri, contentValues, bundle);
                }
            });
        }

        @JvmStatic
        public final int update(final ContentResolver contentResolver, final Uri uri, final ContentValues contentValues, final Bundle bundle, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_update", 240018), new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverEntry$Companion$update$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: com_bytedance_bpea_entry_api_content_provider_ContentResolverEntry$Companion$update$2_-731988835_android_content_ContentResolver_update, reason: not valid java name */
                public static int m380x9d1caf83(ContentResolver contentResolver2, Uri uri2, ContentValues contentValues2, Bundle bundle2) {
                    if (HeliosOptimize.shouldSkip(240018, contentResolver2)) {
                        return contentResolver2.update(uri2, contentValues2, bundle2);
                    }
                    Object[] objArr = {uri2, contentValues2, bundle2};
                    if (HeliosOptimize.shouldSkip(240018, contentResolver2, objArr)) {
                        return contentResolver2.update(uri2, contentValues2, bundle2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;Landroid/os/Bundle;)I");
                    extraInfo.setHashTokenValue(-731988835);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(240018, "android/content/ContentResolver", "update", contentResolver2, objArr, "int", extraInfo);
                    return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver2.update(uri2, contentValues2, bundle2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(m380x9d1caf83(contentResolver, uri, contentValues, bundle));
                }
            })).intValue();
        }

        @JvmStatic
        public final int delete(ContentResolver contentResolver, Uri uri, String str, String[] strArr, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_delete", 240019), new ALambdaS80S1300000_10(contentResolver, uri, str, strArr, 0))).intValue();
        }

        @JvmStatic
        public final Cursor query(ContentResolver contentResolver, Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal, Cert cert) {
            return (Cursor) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_query", 240004), new ALambdaS49S0500000_10(contentResolver, uri, strArr, bundle, cancellationSignal, 0));
        }

        @JvmStatic
        public final int update(final ContentResolver contentResolver, final Uri uri, final ContentValues contentValues, final String str, final String[] strArr, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_update", 240018), new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverEntry$Companion$update$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(contentResolver, uri, contentValues, str, strArr));
                }
            })).intValue();
        }

        @JvmStatic
        public final Cursor query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, Cert cert) {
            return (Cursor) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_query", 240004), new ALambdaS11S2400000_10(contentResolver, uri, strArr, str, strArr2, str2, 0));
        }

        @JvmStatic
        public final Cursor query(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal, Cert cert) {
            return (Cursor) BaseAuthEntry.Companion.checkAndCall(ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_query", 240004), new ALambdaS7S2500000_10(contentResolver, uri, strArr, str, strArr2, str2, cancellationSignal, 0));
        }
    }
}
