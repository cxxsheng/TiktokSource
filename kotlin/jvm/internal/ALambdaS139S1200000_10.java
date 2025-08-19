package kotlin.jvm.internal;

import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.OperationApplicationException;
import android.net.Uri;
import android.os.RemoteException;
import com.bytedance.bpea.entry.api.content.provider.ContentResolverTranslateEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS139S1200000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* renamed from: com_bytedance_bpea_entry_api_content_provider_ContentResolverTranslateEntry$Companion$InnerContentResolver$delete$1_-943894793_android_content_ContentResolver_delete$0, reason: not valid java name */
    public static int m3122xae0ccd4b(ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, str, strArr);
        }
        Object[] objArr = {uri, str, strArr};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, str, strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-943894793);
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS139S1200000_10 aLambdaS139S1200000_10) throws RemoteException, OperationApplicationException {
        ContentProviderResult[] contentProviderResultArrApplyBatch = ((ContentResolver) aLambdaS139S1200000_10.l2).applyBatch(aLambdaS139S1200000_10.s0, (ArrayList) aLambdaS139S1200000_10.l1);
        Intrinsics.checkExpressionValueIsNotNull(contentProviderResultArrApplyBatch, "this.applyBatch(authority, operations)");
        return contentProviderResultArrApplyBatch;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS139S1200000_10 aLambdaS139S1200000_10) {
        return Integer.valueOf(m3122xae0ccd4b(((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS139S1200000_10.l2).getContentResolver(), ((ContentResolverTranslateEntry.Companion.InnerContentResolver) aLambdaS139S1200000_10.l2).getUri(), aLambdaS139S1200000_10.s0, (String[]) aLambdaS139S1200000_10.l1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1200000_10(ContentResolverTranslateEntry.Companion.InnerContentResolver innerContentResolver, String str, String[] strArr, int i) {
        super(0);
        this.$t = i;
        this.l2 = innerContentResolver;
        this.s0 = str;
        this.l1 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS139S1200000_10(ContentResolver contentResolver, String str, ArrayList arrayList, int i) {
        super(0);
        this.$t = i;
        this.l2 = contentResolver;
        this.s0 = str;
        this.l1 = arrayList;
    }
}
