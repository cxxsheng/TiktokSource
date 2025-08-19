package com.ss.android.ugc.aweme.xiaoyi.report;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes3.dex */
public final class DonationIdHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(messageDigest.digest(bytes));
            Intrinsics.checkNotNull(bArrDigest);
            return ArraysKt___ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS363S0000000_10.get$arr$(44), 30, (Object) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xia.rep1.don1", "simhasdevid", "java/lang/Exception", ProfileManager.VERSION);
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
    }
}
