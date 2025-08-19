package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1853250yDY;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@ABKey("im_lite_interaction_filter_negative_relation")
/* loaded from: classes31.dex */
public final class ABIMRelationFilterLight {
    public static boolean LJ;
    public static final ABIMRelationFilterLight LIZ = new ABIMRelationFilterLight();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(572));
    public static final Set<String> LIZJ = new HashSet();
    public static final Set<String> LIZLLL = new HashSet();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(569));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(571));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(570));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(419));

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateUserEvent(C1853250yDY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event.LIZLLL.getValue() & 4) == 0) {
            return;
        }
        Lazy lazy = LIZIZ;
        if (((Number) lazy.getValue()).intValue() != 0) {
            IMUser iMUser = event.LIZJ;
            Integer numValueOf = Integer.valueOf(iMUser.getSocialRelationSubType());
            if (((Number) lazy.getValue()).intValue() != 0 && numValueOf != null) {
                numValueOf.intValue();
                if (((List) LJIIIIZZ.getValue()).contains(numValueOf)) {
                    LIZ(iMUser.getUid(), iMUser.getSecUid());
                    return;
                }
            }
            String uid = iMUser.getUid();
            String secUid = iMUser.getSecUid();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeFilteredUser: secUid=");
            sb.append(secUid);
            IMLog.LIZIZ("FilterNegativeRelation", StringBuilderCache.release(sb));
            if (uid != null && uid.length() != 0) {
                ((HashSet) LIZJ).remove(uid);
            }
            if (secUid == null || secUid.length() == 0) {
                return;
            }
            ((HashSet) LIZLLL).remove(secUid);
        }
    }

    public static void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFilteredUser: secUid=");
        sb.append(str2);
        IMLog.LIZIZ("FilterNegativeRelation", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            ((HashSet) LIZJ).add(str);
        }
        if (str2 != null && str2.length() != 0) {
            ((HashSet) LIZLLL).add(str2);
        }
    }

    @JvmStatic
    public static final boolean LIZIZ(String str, String str2) {
        boolean z = true;
        if (LJ) {
            if (!CollectionsKt___CollectionsKt.contains(LIZJ, str) && !CollectionsKt___CollectionsKt.contains(LIZLLL, str2)) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filter by cache: secUid=");
            sb.append(str2);
            sb.append(", result=");
            sb.append(z);
            IMLog.LIZIZ("FilterNegativeRelation", StringBuilderCache.release(sb));
            return z;
        }
        IMLog.i("FilterNegativeRelation", "return DEFAULT_FILTER_RESULT");
        return false;
    }
}
