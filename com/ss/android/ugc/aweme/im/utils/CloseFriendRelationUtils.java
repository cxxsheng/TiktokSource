package com.ss.android.ugc.aweme.im.utils;

import X.C1726330uuq;
import X.C1726340uur;
import X.InterfaceC1851520yAl;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* loaded from: classes29.dex */
public final class CloseFriendRelationUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getMoment().LJJL() && platformAbility.getMoment().LJJLIIIJJIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(String str) {
        C1726340uur c1726340uurLJFF;
        if (str != null && (c1726340uurLJFF = PlatformAbility.LIZIZ.getFriends().LJFF(str)) != null) {
            return C1726330uuq.LIZ(c1726340uurLJFF);
        }
        return false;
    }

    public static String LIZJ(String str) {
        C1726340uur c1726340uurLJFF;
        if (TextUtils.isEmpty(str) || (c1726340uurLJFF = PlatformAbility.LIZIZ.getFriends().LJFF(str)) == null) {
            return null;
        }
        if (C1726330uuq.LIZ(c1726340uurLJFF)) {
            return "both_way_close_friends";
        }
        if (c1726340uurLJFF.LIZ <= 0) {
            return null;
        }
        return "one_way_close_friends";
    }

    public static boolean LJ(String str) {
        C1726340uur c1726340uurLJFF;
        if (str != null && (c1726340uurLJFF = PlatformAbility.LIZIZ.getFriends().LJFF(str)) != null) {
            int i = c1726340uurLJFF.LIZ;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getFriends().LJJIJIIJI();
            if (i != 1) {
                platformAbility.getFriends().LJIILIIL();
                if (i != 3) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static void LIZ(String str, Function0 function0) {
        PlatformAbility.LIZIZ.getFriends().LJJIII();
        LJFF(str, 1, null, function0, "close_friends_card_click", -1);
    }

    public static void LJFF(String str, int i, Function0 function0, Function0 function02, String str2, int i2) {
        Map<String, String> mapMapOf;
        if (str != null && str.length() != 0) {
            InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
            if (i2 == -1) {
                mapMapOf = MapsKt__MapsKt.emptyMap();
            } else {
                mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("relation_tag", String.valueOf(i2)));
            }
            friends.LJIJI(str, i, str2, "", new ALambdaS865S0100000_34(function0, (Function0<Unit>) 947), new ALambdaS886S0100000_2(function02, (Function0<Unit>) 272), mapMapOf);
            return;
        }
        if (function02 != null) {
            function02.invoke();
        }
    }
}
