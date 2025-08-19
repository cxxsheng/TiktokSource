package com.bytedance.bpea.entry.api.content.provider;

import X.C0HE5;
import X.C1244030iMw;
import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver;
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
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.ALambdaS80S1300000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ContentResolverTranslateEntry {
    public static final Companion Companion = new Companion();

    public static final class Companion {

        public static final class InnerContentResolver implements BPEAContentResolver.Query, BPEAContentResolver.Insert, BPEAContentResolver.Update, BPEAContentResolver.Delete, BPEAContentResolver.ApplyBatch {
            public final String authority;
            public final CheckResult checkResult;
            public final ContentResolver contentResolver;
            public final CertContext context;
            public final Uri uri;
            public boolean valid = true;

            public final void invalid() {
                this.valid = false;
            }

            public final String getAuthority() {
                return this.authority;
            }

            public final CheckResult getCheckResult() {
                return this.checkResult;
            }

            public final ContentResolver getContentResolver() {
                return this.contentResolver;
            }

            public final CertContext getContext() {
                return this.context;
            }

            public final Uri getUri() {
                return this.uri;
            }

            private final void checkAndSetValid() throws BPEAException {
                if (this.valid) {
                    invalid();
                    return;
                }
                throw new BPEAException(-1, "contentResolver handler state illegal: can not be reused");
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.ApplyBatch
            public ContentProviderResult[] applyBatch(ArrayList<ContentProviderOperation> arrayList) throws BPEAException {
                checkAndSetValid();
                Object objCall = BaseAuthEntry.Companion.call(this.context, this.checkResult, new ALambdaS535S0200000_10(this, arrayList, 1));
                Intrinsics.checkExpressionValueIsNotNull(objCall, "BaseAuthEntry.call(conte…ations)\n                }");
                return (ContentProviderResult[]) objCall;
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Delete
            public int delete(final Bundle bundle) throws BPEAException {
                checkAndSetValid();
                return ((Number) BaseAuthEntry.Companion.call(this.context, this.checkResult, new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry$Companion$InnerContentResolver$delete$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* renamed from: com_bytedance_bpea_entry_api_content_provider_ContentResolverTranslateEntry$Companion$InnerContentResolver$delete$2_-943894792_android_content_ContentResolver_delete, reason: not valid java name */
                    public static int m381x38431961(ContentResolver contentResolver, Uri uri, Bundle bundle2) {
                        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
                            return contentResolver.delete(uri, bundle2);
                        }
                        Object[] objArr = {uri, bundle2};
                        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
                            return contentResolver.delete(uri, bundle2);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/os/Bundle;)I");
                        extraInfo.setHashTokenValue(-943894792);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
                        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, bundle2);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Integer invoke() {
                        return Integer.valueOf(m381x38431961(this.this$0.getContentResolver(), this.this$0.getUri(), bundle));
                    }
                })).intValue();
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Insert
            public Uri insert(ContentValues contentValues) throws BPEAException {
                checkAndSetValid();
                return (Uri) BaseAuthEntry.Companion.call(this.context, this.checkResult, new ALambdaS535S0200000_10(this, contentValues, 2));
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Insert
            public Uri insert(final ContentValues contentValues, final Bundle bundle) throws BPEAException {
                checkAndSetValid();
                return (Uri) BaseAuthEntry.Companion.call(this.context, this.checkResult, new Function0<Uri>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry$Companion$InnerContentResolver$insert$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public static Uri com_bytedance_bpea_entry_api_content_provider_ContentResolverTranslateEntry$Companion$InnerContentResolver$insert$2_612024266_android_content_ContentResolver_insert(ContentResolver contentResolver, Uri uri, ContentValues contentValues2, Bundle bundle2) {
                        if (HeliosOptimize.shouldSkip(240017, contentResolver)) {
                            return contentResolver.insert(uri, contentValues2, bundle2);
                        }
                        Object[] objArr = {uri, contentValues2, bundle2};
                        if (HeliosOptimize.shouldSkip(240017, contentResolver, objArr)) {
                            return contentResolver.insert(uri, contentValues2, bundle2);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;Landroid/os/Bundle;)Landroid/net/Uri;");
                        extraInfo.setHashTokenValue(612024266);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(240017, "android/content/ContentResolver", "insert", contentResolver, objArr, "android.net.Uri", extraInfo);
                        return resultPreInvoke.isIntercept() ? (Uri) resultPreInvoke.getReturnValue() : contentResolver.insert(uri, contentValues2, bundle2);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Uri invoke() {
                        return com_bytedance_bpea_entry_api_content_provider_ContentResolverTranslateEntry$Companion$InnerContentResolver$insert$2_612024266_android_content_ContentResolver_insert(this.this$0.getContentResolver(), this.this$0.getUri(), contentValues, bundle);
                    }
                });
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Update
            public int update(final ContentValues contentValues, final Bundle bundle) throws BPEAException {
                checkAndSetValid();
                return ((Number) BaseAuthEntry.Companion.call(this.context, this.checkResult, new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry$Companion$InnerContentResolver$update$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* renamed from: com_bytedance_bpea_entry_api_content_provider_ContentResolverTranslateEntry$Companion$InnerContentResolver$update$2_-441011562_android_content_ContentResolver_update, reason: not valid java name */
                    public static int m382xbb36f180(ContentResolver contentResolver, Uri uri, ContentValues contentValues2, Bundle bundle2) {
                        if (HeliosOptimize.shouldSkip(240018, contentResolver)) {
                            return contentResolver.update(uri, contentValues2, bundle2);
                        }
                        Object[] objArr = {uri, contentValues2, bundle2};
                        if (HeliosOptimize.shouldSkip(240018, contentResolver, objArr)) {
                            return contentResolver.update(uri, contentValues2, bundle2);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Landroid/content/ContentValues;Landroid/os/Bundle;)I");
                        extraInfo.setHashTokenValue(-441011562);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(240018, "android/content/ContentResolver", "update", contentResolver, objArr, "int", extraInfo);
                        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.update(uri, contentValues2, bundle2);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Integer invoke() {
                        return Integer.valueOf(m382xbb36f180(this.this$0.getContentResolver(), this.this$0.getUri(), contentValues, bundle));
                    }
                })).intValue();
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Delete
            public int delete(String str, String[] strArr) throws BPEAException {
                checkAndSetValid();
                return ((Number) BaseAuthEntry.Companion.call(this.context, this.checkResult, new ALambdaS139S1200000_10(this, str, strArr, 1))).intValue();
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Query
            public Cursor query(final String[] strArr, final Bundle bundle, final CancellationSignal cancellationSignal) throws BPEAException {
                checkAndSetValid();
                return (Cursor) BaseAuthEntry.Companion.call(this.context, this.checkResult, new Function0<Cursor>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry$Companion$InnerContentResolver$query$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Cursor invoke() {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(this.this$0.getContentResolver(), this.this$0.getUri(), strArr, bundle, cancellationSignal);
                    }
                });
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Update
            public int update(ContentValues contentValues, String str, String[] strArr) throws BPEAException {
                checkAndSetValid();
                return ((Number) BaseAuthEntry.Companion.call(this.context, this.checkResult, new ALambdaS80S1300000_10(this, contentValues, str, strArr, 1))).intValue();
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Query
            public Cursor query(final String[] strArr, final String str, final String[] strArr2, final String str2) throws BPEAException {
                checkAndSetValid();
                return (Cursor) BaseAuthEntry.Companion.call(this.context, this.checkResult, new Function0<Cursor>() { // from class: com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry$Companion$InnerContentResolver$query$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Cursor invoke() {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.this$0.getContentResolver(), this.this$0.getUri(), strArr, str, strArr2, str2);
                    }
                });
            }

            public InnerContentResolver(ContentResolver contentResolver, Uri uri, String str, CheckResult checkResult, CertContext certContext) {
                this.contentResolver = contentResolver;
                this.uri = uri;
                this.authority = str;
                this.checkResult = checkResult;
                this.context = certContext;
            }

            @Override // com.bytedance.bpea.entry.api.content.provider.BPEAContentResolver.Query
            public Cursor query(String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) throws BPEAException {
                checkAndSetValid();
                return (Cursor) BaseAuthEntry.Companion.call(this.context, this.checkResult, new ALambdaS11S2400000_10(this, strArr, str, strArr2, str2, cancellationSignal, 1));
            }
        }

        @JvmStatic
        public final ContentProviderResult[] applyBatch(ContentResolver contentResolver, String str, Cert cert, C0HE5<BPEAContentResolver.ApplyBatch, ContentProviderResult[]> c0he5) {
            CertContext certContextBuildContentResolverContext = ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{ContentResolverEntry.Companion.analyzeDataType$contentProvider_entry_release(str)}, "contentProvider_applyBatch", 240015);
            CheckResult checkResultCheck = BaseAuthEntry.Companion.check(certContextBuildContentResolverContext);
            Uri uri = Uri.EMPTY;
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.EMPTY");
            InnerContentResolver innerContentResolver = new InnerContentResolver(contentResolver, uri, str, checkResultCheck, certContextBuildContentResolverContext);
            if (checkResultCheck != null) {
                C1244030iMw.LIZJ(checkResultCheck);
            }
            ContentProviderResult[] contentProviderResultArr = (ContentProviderResult[]) c0he5.LIZ();
            innerContentResolver.invalid();
            return contentProviderResultArr;
        }

        @JvmStatic
        public final int delete(ContentResolver contentResolver, Uri uri, Cert cert, C0HE5<BPEAContentResolver.Delete, Integer> c0he5) {
            CertContext certContextBuildContentResolverContext = ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{ContentResolverEntry.Companion.analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_delete");
            CheckResult checkResultCheck = BaseAuthEntry.Companion.check(certContextBuildContentResolverContext);
            InnerContentResolver innerContentResolver = new InnerContentResolver(contentResolver, uri, "", checkResultCheck, certContextBuildContentResolverContext);
            if (checkResultCheck != null) {
                C1244030iMw.LIZJ(checkResultCheck);
            }
            int iIntValue = ((Number) c0he5.LIZ()).intValue();
            innerContentResolver.invalid();
            return iIntValue;
        }

        @JvmStatic
        public final Uri insert(ContentResolver contentResolver, Uri uri, Cert cert, C0HE5<BPEAContentResolver.Insert, Uri> c0he5) {
            CertContext certContextBuildContentResolverContext = ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{ContentResolverEntry.Companion.analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_insert");
            CheckResult checkResultCheck = BaseAuthEntry.Companion.check(certContextBuildContentResolverContext);
            InnerContentResolver innerContentResolver = new InnerContentResolver(contentResolver, uri, "", checkResultCheck, certContextBuildContentResolverContext);
            if (checkResultCheck != null) {
                C1244030iMw.LIZJ(checkResultCheck);
            }
            Uri uri2 = (Uri) c0he5.LIZ();
            innerContentResolver.invalid();
            return uri2;
        }

        @JvmStatic
        public final Cursor query(ContentResolver contentResolver, Uri uri, Cert cert, C0HE5<BPEAContentResolver.Query, Cursor> c0he5) {
            CertContext certContextBuildContentResolverContext = ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{ContentResolverEntry.Companion.analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_query", 240004);
            CheckResult checkResultCheck = BaseAuthEntry.Companion.check(certContextBuildContentResolverContext);
            InnerContentResolver innerContentResolver = new InnerContentResolver(contentResolver, uri, "", checkResultCheck, certContextBuildContentResolverContext);
            if (checkResultCheck != null) {
                C1244030iMw.LIZJ(checkResultCheck);
            }
            Cursor cursor = (Cursor) c0he5.LIZ();
            innerContentResolver.invalid();
            return cursor;
        }

        @JvmStatic
        public final int update(ContentResolver contentResolver, Uri uri, Cert cert, C0HE5<BPEAContentResolver.Update, Integer> c0he5) {
            CertContext certContextBuildContentResolverContext = ContentResolverEntryKt.buildContentResolverContext(cert, new String[]{ContentResolverEntry.Companion.analyzeDataType$contentProvider_entry_release(uri)}, "contentProvider_update");
            CheckResult checkResultCheck = BaseAuthEntry.Companion.check(certContextBuildContentResolverContext);
            InnerContentResolver innerContentResolver = new InnerContentResolver(contentResolver, uri, "", checkResultCheck, certContextBuildContentResolverContext);
            if (checkResultCheck != null) {
                C1244030iMw.LIZJ(checkResultCheck);
            }
            int iIntValue = ((Number) c0he5.LIZ()).intValue();
            innerContentResolver.invalid();
            return iIntValue;
        }
    }

    @JvmStatic
    public static final ContentProviderResult[] applyBatch(ContentResolver contentResolver, String str, Cert cert, C0HE5<BPEAContentResolver.ApplyBatch, ContentProviderResult[]> c0he5) {
        return Companion.applyBatch(contentResolver, str, cert, c0he5);
    }

    @JvmStatic
    public static final int delete(ContentResolver contentResolver, Uri uri, Cert cert, C0HE5<BPEAContentResolver.Delete, Integer> c0he5) {
        return Companion.delete(contentResolver, uri, cert, c0he5);
    }

    @JvmStatic
    public static final Uri insert(ContentResolver contentResolver, Uri uri, Cert cert, C0HE5<BPEAContentResolver.Insert, Uri> c0he5) {
        return Companion.insert(contentResolver, uri, cert, c0he5);
    }

    @JvmStatic
    public static final Cursor query(ContentResolver contentResolver, Uri uri, Cert cert, C0HE5<BPEAContentResolver.Query, Cursor> c0he5) {
        return Companion.query(contentResolver, uri, cert, c0he5);
    }

    @JvmStatic
    public static final int update(ContentResolver contentResolver, Uri uri, Cert cert, C0HE5<BPEAContentResolver.Update, Integer> c0he5) {
        return Companion.update(contentResolver, uri, cert, c0he5);
    }
}
