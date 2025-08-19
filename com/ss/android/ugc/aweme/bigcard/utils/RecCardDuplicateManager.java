package com.ss.android.ugc.aweme.bigcard.utils;

import X.C19336010e3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.bigcard.utils.RecCardDuplicateManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecCardDuplicateManager {
    public static final Map<String, Set<String>> LIZ;
    public static final Set<String> LIZIZ;
    public static final Lazy LIZJ;

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10e7
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "RecCardDuplicateManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 2 && i != 3) {
                    return;
                }
                Map<String, Set<String>> map = RecCardDuplicateManager.LIZ;
                ((LinkedHashMap) RecCardDuplicateManager.LIZ).clear();
                RecCardDuplicateManager.LIZIZ.clear();
            }
        });
        LIZ = new LinkedHashMap();
        LIZIZ = new LinkedHashSet();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(95));
    }

    public static boolean LIZ(String eventType, String uid) {
        Set linkedHashSet;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!C19336010e3.LIZ()) {
            return true;
        }
        if (Intrinsics.areEqual(eventType, "homepage_familiar")) {
            linkedHashSet = (Set) ((LinkedHashMap) LIZ).get("homepage_hot");
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
            }
        } else if (!Intrinsics.areEqual(eventType, "homepage_hot") || (linkedHashSet = (Set) ((LinkedHashMap) LIZ).get("homepage_familiar")) == null) {
            linkedHashSet = new LinkedHashSet();
        }
        boolean z = !linkedHashSet.contains(uid);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUserCanShow  ");
        sb.append(z);
        sb.append("  eventType [");
        sb.append(eventType);
        sb.append("]  uid  [");
        sb.append(uid);
        sb.append(']');
        RelationLog.i("RecCardDuplicateManager", StringBuilderCache.release(sb));
        return !linkedHashSet.contains(uid);
    }
}
