package com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme;

import X.C01YA;
import X.C1729080uzH;
import X.C20437814rN;
import X.C20440214rl;
import X.C470940ISb;
import X.InterfaceC20452714tm;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.abtest.AwemeCacheBugFixSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes29.dex */
public final class AwemePreloadMemoryCacheModel implements InterfaceC20452714tm {
    public static final AwemePreloadMemoryCacheModel a;
    public static final Lazy b;
    public static final Lazy c;

    public static LinkedHashMap LIZIZ() {
        return (LinkedHashMap) c.getValue();
    }

    static {
        AwemePreloadMemoryCacheModel awemePreloadMemoryCacheModel = new AwemePreloadMemoryCacheModel();
        a = awemePreloadMemoryCacheModel;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(618));
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(617));
        if (((Boolean) AwemeCacheBugFixSetting.LIZ.getValue()).booleanValue()) {
            C20437814rN.LIZ().LIZ(awemePreloadMemoryCacheModel);
        }
    }

    public static void LJ(Aweme aweme) {
        AwemePreloadMemoryCacheModel awemePreloadMemoryCacheModel = a;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        awemePreloadMemoryCacheModel.LIZLLL(aweme, aid);
    }

    public final Aweme LIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Aweme aweme = (Aweme) LIZIZ().get(C01YA.LIZ(aid));
        if (aweme instanceof EmptyAweme) {
            return null;
        }
        return aweme;
    }

    public final void LIZJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LIZIZ().remove(C01YA.LIZ(aid));
    }

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        Intrinsics.checkNotNullParameter(type, "type");
        C470940ISb.LIZIZ(new Runnable() { // from class: X.0v02
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((Boolean) AwemeCacheBugFixSetting.LIZ.getValue()).booleanValue()) {
                    AwemePreloadMemoryCacheModel awemePreloadMemoryCacheModel = AwemePreloadMemoryCacheModel.a;
                    AwemePreloadMemoryCacheModel.LIZIZ().clear();
                }
            }
        });
    }

    public final void LIZLLL(Aweme aweme, String aid) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(aid, "aid");
        String strLIZ = C01YA.LIZ(aid);
        Aweme awemeLIZ = LIZ(strLIZ);
        String strLIZ2 = null;
        if (!Intrinsics.areEqual(aweme, b.getValue())) {
            long jLongValue = -1;
            if (aweme.fansGroupDigCount == -1) {
                if (awemeLIZ != null && (lValueOf = Long.valueOf(awemeLIZ.fansGroupDigCount)) != null) {
                    jLongValue = lValueOf.longValue();
                }
                aweme.fansGroupDigCount = jLongValue;
            }
        }
        if (awemeLIZ == null) {
            int size = LIZIZ().size();
            boolean z = C1729080uzH.LIZ;
            if (size >= 100) {
                Iterator it = LIZIZ().entrySet().iterator();
                it.next();
                it.remove();
            }
            LIZIZ().put(strLIZ, aweme);
        } else {
            LinkedHashMap linkedHashMapLIZIZ = LIZIZ();
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                strLIZ2 = C01YA.LIZ(aid2);
            }
            TypeIntrinsics.asMutableMap(linkedHashMapLIZIZ).remove(strLIZ2);
            LIZIZ().put(strLIZ, aweme);
        }
        PlatformAbility.LIZIZ.getAweme().LLIIIZ(aweme);
    }
}
