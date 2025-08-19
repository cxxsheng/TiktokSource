package com.ss.android.ugc.aweme.experiment;

import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

@ABKey("feed_cache_timeout_portrait_exp")
/* loaded from: classes.dex */
public final class FeedCacheTimeoutPortraitExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheTimeoutPortraitExp$config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.FeedCacheTimeoutPortraitExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "feed_cache_timeout_portrait_exp", 31744, "");
        }
    });

    public static long LIZ(long j) {
        Object obj;
        Object obj2;
        long j2;
        int iIntValue;
        Lazy lazy = LIZ;
        String str = (String) lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-config>(...)");
        if (str.length() == 0) {
            return j;
        }
        int iIntValue2 = ((Number) FeedCacheTimeoutPortraitConfig.LIZJ.getValue()).intValue();
        try {
            String str2 = (String) lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(str2, "<get-config>(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                arrayList.add(Integer.valueOf(iIntValue));
            }
            Result.m1866constructorimpl(arrayList);
            obj = arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.fee234", "gtim2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj3 = obj;
        if (zM1872isFailureimpl) {
            obj3 = null;
        }
        List listEmptyList = (List) obj3;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (iIntValue2 >= 0 && iIntValue2 < listEmptyList.size()) {
            obj2 = listEmptyList.get(iIntValue2);
        } else {
            obj2 = 0;
        }
        int iIntValue3 = ((Number) obj2).intValue();
        if (iIntValue3 > 0) {
            j2 = iIntValue3;
        } else {
            j2 = j;
        }
        Log.INSTANCE.d("FeedCacheTimeoutPortraitExp", "origin: " + j + " portraitTimeout: " + iIntValue3 + " timeout: " + j2 + " portrait: " + iIntValue2);
        return j2;
    }
}
