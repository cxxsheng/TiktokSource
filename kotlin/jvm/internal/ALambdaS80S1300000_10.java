package kotlin.jvm.internal;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS80S1300000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* renamed from: com_bytedance_bpea_entry_api_content_provider_ContentResolverEntry$Companion$delete$1_-1234872066_android_content_ContentResolver_delete$0, reason: not valid java name */
    public static int m3144xaa61e491(ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, str, strArr);
        }
        Object[] objArr = {uri, str, strArr};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, str, strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1234872066);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, str, strArr);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS80S1300000_10 aLambdaS80S1300000_10) {
        return Integer.valueOf(m3144xaa61e491((ContentResolver) aLambdaS80S1300000_10.l2, (Uri) aLambdaS80S1300000_10.l3, aLambdaS80S1300000_10.s0, (String[]) aLambdaS80S1300000_10.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S1300000_10 aLambdaS80S1300000_10) {
        return Integer.valueOf(GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS80S1300000_10.l3).getContentResolver(), ((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS80S1300000_10.l3).getUri(), (ContentValues) aLambdaS80S1300000_10.l2, aLambdaS80S1300000_10.s0, (String[]) aLambdaS80S1300000_10.l1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S1300000_10(ContentResolverTranslateEntry.Companion.InnerContentResolver innerContentResolver, ContentValues contentValues, String str, String[] strArr, int i) {
        super(0);
        this.$t = i;
        this.l3 = innerContentResolver;
        this.l2 = contentValues;
        this.s0 = str;
        this.l1 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S1300000_10(ContentResolver contentResolver, Uri uri, String str, String[] strArr, int i) {
        super(0);
        this.$t = i;
        this.l2 = contentResolver;
        this.l3 = uri;
        this.s0 = str;
        this.l1 = strArr;
    }
}
