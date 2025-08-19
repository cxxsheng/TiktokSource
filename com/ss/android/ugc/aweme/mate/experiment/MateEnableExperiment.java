package com.ss.android.ugc.aweme.mate.experiment;

import X.C035V;
import X.C1381380lwT;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@ClearCacheWhenAccountChange
@ConfigKey("friend_rebrand_enable")
@NoCache
/* loaded from: classes33.dex */
public final class MateEnableExperiment {
    public static final Map<String, Integer> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(422));
    public static boolean LIZJ = LIZJ();

    public static boolean LIZ() {
        boolean zBooleanValue;
        if (C035V.LIZ()) {
            zBooleanValue = LIZJ;
        } else {
            zBooleanValue = ((Boolean) LIZIZ.getValue()).booleanValue();
        }
        if (zBooleanValue && LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        UserCertInfo accountCertInfoStruct;
        OriginalMusician originalMusician;
        Integer labelStyle;
        if (C1381380lwT.LIZ()) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (!curUser.isBusinessAccount() && (((accountCertInfoStruct = curUser.getAccountCertInfoStruct()) == null || (labelStyle = accountCertInfoStruct.getLabelStyle()) == null || labelStyle.intValue() != 4) && ((originalMusician = curUser.getOriginalMusician()) == null || originalMusician.getLunaDiversion() == null || ((Boolean) EnableMateForMusicianSetting.LIZ.getValue()).booleanValue()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZJ() {
        boolean z;
        int iIntValue;
        boolean z2 = false;
        if (ConfigCenter.getInstance().getBooleanValue("friend_rebrand_enable", false, false)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            RelationLog.i("mate_enable_experiment", "mate exp disable");
            if (SettingsManager.getInstance().getBooleanValue("mate_fission_local_read_enable", false)) {
                String curUserId = AccountProxyService.userService().getCurUserId();
                LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
                Integer num = (Integer) linkedHashMap.get(curUserId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("putOrQueryFission localValue: ");
                sb.append(num);
                RelationLog.i("mate_enable_experiment", StringBuilderCache.release(sb));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    Lazy lazy = MateDynamicStatusKeva.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mate_fission");
                    sb2.append(curUserId);
                    String key = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullParameter(key, "key");
                    iIntValue = ((Keva) MateDynamicStatusKeva.LIZ.getValue()).getInt(key, 0);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("putOrQueryFission kevaValue: ");
                    sb3.append(iIntValue);
                    RelationLog.i("mate_enable_experiment", StringBuilderCache.release(sb3));
                    linkedHashMap.put(curUserId, Integer.valueOf(iIntValue));
                }
                RelationLog.i("mate_enable_experiment", "localFlag=" + iIntValue);
                if (iIntValue != 0) {
                }
            } else {
                RelationLog.i("mate_enable_experiment", "MateFissionLocalReadSetting disable");
            }
            LIZJ = z2;
            return z2;
        }
        RelationLog.i("mate_enable_experiment", "mate exp enable");
        z2 = true;
        LIZJ = z2;
        return z2;
    }
}
