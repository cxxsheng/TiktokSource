package com.ss.android.ugc.aweme.contact.keva;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class ContractUserSettingService {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(435));

    public static void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set local ContactUploadFrequency ");
        sb.append(i);
        RelationLog.i("relation_contact", StringBuilderCache.release(sb));
        ((Keva) LIZ.getValue()).storeInt("contact_upload_frequency", i);
    }
}
