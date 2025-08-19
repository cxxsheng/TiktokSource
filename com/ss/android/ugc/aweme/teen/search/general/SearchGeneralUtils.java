package com.ss.android.ugc.aweme.teen.search.general;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenVideoCard;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SearchGeneralUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(636));
    public static volatile boolean LIZIZ;
    public static volatile Double LIZJ;

    public static Aweme LIZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof TeenVideoCard) {
            return ((TeenVideoCard) data).getAwemeInfo();
        }
        if (data instanceof TeenAlbumCard) {
            return ((TeenAlbumCard) data).getAwemeInfo();
        }
        return null;
    }

    public static Double LIZIZ(boolean z) {
        Double dValueOf;
        if (((ITeenModeBusinessService) LIZ.getValue()).LIZ() != null) {
            dValueOf = Double.valueOf((SystemClock.elapsedRealtime() - r0.longValue()) * 0.001d);
        } else {
            dValueOf = null;
        }
        if (z) {
            LIZJ = dValueOf;
            LIZIZ = true;
        } else if (LIZIZ) {
            LIZIZ = false;
            return LIZJ;
        }
        return dValueOf;
    }

    public static int LIZJ(String str) {
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -2018127812:
                if (!str.equals("related_search")) {
                    return 0;
                }
                return 4;
            case -1882741760:
                if (!str.equals("normal_search")) {
                    return 0;
                }
                return 1;
            case -1816950631:
                if (!str.equals("recom_search")) {
                    return 0;
                }
                return 5;
            case -710131922:
                if (!str.equals("search_sug")) {
                    return 0;
                }
                return 3;
            case 36581392:
                if (!str.equals("default_search_keyword")) {
                    return 0;
                }
                return 7;
            case 182658389:
                if (!str.equals("voice_search")) {
                    return 0;
                }
                return 6;
            case 1081985277:
                if (!str.equals("search_history")) {
                    return 0;
                }
                return 2;
            default:
                return 0;
        }
    }
}
