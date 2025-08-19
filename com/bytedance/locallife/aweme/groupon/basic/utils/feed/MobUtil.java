package com.bytedance.locallife.aweme.groupon.basic.utils.feed;

import X.C975750bOE;
import X.C979750bUg;
import X.C980760bWJ;
import X.C986890bgC;
import X.C995930bum;
import X.C997130bwi;
import X.C997300bwz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MobUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(Aweme aweme) {
        return C997300bwz.LIZIZ(LJ(aweme));
    }

    public static NearbyPageType LJ(Aweme aweme) {
        GrouponTransStruct grouponTransStruct;
        NearbyPageType nearbyPageTypeLIZJ;
        if (aweme == null || (grouponTransStruct = aweme.getGrouponTransStruct()) == null || (nearbyPageTypeLIZJ = C979750bUg.LIZJ(Integer.valueOf(grouponTransStruct.LIZIZ()))) == null) {
            return NearbyPageType.TAB_NEARBY;
        }
        return nearbyPageTypeLIZJ;
    }

    public static String LIZJ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        int i = C995930bum.LIZ[contextState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "slide_out";
                }
                return "click_card";
            }
            return "back_home";
        }
        return "change_tab";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r4, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r5) {
        /*
            r3 = 0
            if (r4 == 0) goto L5e
            java.lang.String r1 = r4.getAid()
        L7:
            X.0bwb r0 = X.C997060bwb.LJ
            if (r0 == 0) goto L5c
            com.bytedance.locallife.aweme.groupon.struct.NearbyMaskLayerStruct r0 = r0.LIZ
            if (r0 == 0) goto L5c
            java.lang.String r0 = r0.getAwemeId()
        L13:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
            X.0bwb r0 = X.C997060bwb.LJ
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.LIZIZ
        L1f:
            if (r5 != r0) goto L5a
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            if (r5 == r0) goto L33
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            if (r5 != r0) goto L5a
            X.0bsN r0 = X.C1002590c5W.LIZIZ(r5)
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L5a
        L33:
            r2 = 1
        L34:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "needShowMask...aid = "
            r1.append(r0)
            if (r4 == 0) goto L43
            java.lang.String r3 = r4.getAid()
        L43:
            r1.append(r3)
            java.lang.String r0 = ", ret = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MobUtil"
            com.bytedance.android.ug.Log.d(r0, r1)
            return r2
        L58:
            r0 = r3
            goto L1f
        L5a:
            r2 = 0
            goto L34
        L5c:
            r0 = r3
            goto L13
        L5e:
            r1 = r3
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):boolean");
    }

    public static void LIZ(Aweme aweme, C980760bWJ c980760bWJ, Function2 fillAction) {
        String str;
        boolean z;
        Object obj;
        String str2;
        String str3;
        NearbyVideoAttribute nearbyVideoAttribute;
        Intrinsics.checkNotNullParameter(fillAction, "fillAction");
        ALambdaS946S0100000_9 aLambdaS946S0100000_9 = new ALambdaS946S0100000_9(fillAction, (Function2<? super String, ? super String, Unit>) 1);
        if (c980760bWJ == null || (str = c980760bWJ.a) == null) {
            str = "";
        }
        aLambdaS946S0100000_9.invoke("feed_list_id", str);
        if (aweme != null && C986890bgC.LIZLLL(aweme)) {
            z = true;
        } else {
            z = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        fillAction.invoke("is_bigcard", obj);
        if (aweme == null || (nearbyVideoAttribute = aweme.nearbyVideoAttribute) == null || !C997130bwi.LIZ(nearbyVideoAttribute)) {
            str4 = "0";
        }
        fillAction.invoke("is_watching", str4);
        NearbyPageType nearbyPageTypeLJ = LJ(aweme);
        boolean z2 = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(nearbyPageTypeLJ);
        if (nearbyEnterStatusHelperLIZ != null && (str3 = nearbyEnterStatusHelperLIZ.LIZ().LIZJ) != null) {
            fillAction.invoke("previous_enter_from", str3);
        }
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(nearbyPageTypeLJ);
        if (nearbyEnterStatusHelperLIZ2 != null && (str2 = nearbyEnterStatusHelperLIZ2.LIZ().LIZIZ) != null) {
            fillAction.invoke("previous_enter_method", str2);
        }
    }

    public static void LIZIZ(Aweme aweme, NearbyPageType nearbyPageType, C980760bWJ c980760bWJ, Function2 fillAction) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(fillAction, "fillAction");
        ALambdaS946S0100000_9 aLambdaS946S0100000_9 = new ALambdaS946S0100000_9(fillAction, (Function2<? super String, ? super String, Unit>) 2);
        if (c980760bWJ == null || (str = c980760bWJ.a) == null) {
            str = "";
        }
        aLambdaS946S0100000_9.invoke("feed_list_id", str);
        if (LJFF(aweme, nearbyPageType)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        fillAction.invoke("is_mask_strengthen", str2);
    }
}
