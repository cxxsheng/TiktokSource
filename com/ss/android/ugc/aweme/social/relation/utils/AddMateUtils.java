package com.ss.android.ugc.aweme.social.relation.utils;

import X.C19365810ir;
import X.C19366110iu;
import X.C19368510jI;
import X.C19369010jN;
import X.InterfaceC19374710kI;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.userview.mate.AddMateStateType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS115S0400000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AddMateUtils {
    public static final int LIZ;

    static {
        ProfileLargeFontModeUtil.LIZ.getClass();
        LIZ = ProfileLargeFontModeUtil.LJIILIIL(16);
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, AddMateExtraParams addMateExtraParams) {
        String strInvoke;
        Function0<String> function0 = addMateExtraParams.LJIILJJIL;
        String strInvoke2 = null;
        if (function0 != null && (strInvoke = function0.invoke()) != null && strInvoke.length() != 0) {
            Function0<String> function02 = addMateExtraParams.LJIILJJIL;
            if (function02 != null) {
                strInvoke2 = function02.invoke();
            }
            eventMapBuilder.appendParam("card_type", strInvoke2);
        }
    }

    public static boolean LJ(MateButton addMateButton, AddMateStateType addMateStateType, C19366110iu state) {
        Intrinsics.checkNotNullParameter(addMateButton, "addMateButton");
        Intrinsics.checkNotNullParameter(state, "state");
        if ((addMateButton.getVisibility() == 0 && state.LIZIZ != state.LIZJ) || (state.LIZIZ == state.LIZJ && addMateButton.getVisibility() == 0 && addMateStateType != state.LIZIZ)) {
            return true;
        }
        return false;
    }

    public static void LIZJ(AddMateExtraParams addMateExtraParams, AddMateStateType addMateStateType, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", addMateExtraParams.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", "button");
        eventMapBuilderNewBuilder.appendParam("previous_page", addMateExtraParams.LJIIJ);
        int i = C19365810ir.LIZ[addMateStateType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "applied";
                }
            } else {
                str2 = "add_pass";
            }
        } else {
            str2 = "add_friend";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        LIZ(eventMapBuilderNewBuilder, addMateExtraParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friend_btn_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils", "com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils", "mobAddFriendButtonClick", "(Lcom/ss/android/ugc/aweme/socialrelation/relation/mate/operate/AddMateExtraParams;Lcom/ss/android/ugc/aweme/userview/mate/AddMateStateType;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(AddMateExtraParams addMateExtraParams, AddMateStateType addMateStateType, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", addMateExtraParams.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", "button");
        eventMapBuilderNewBuilder.appendParam("previous_page", addMateExtraParams.LJIIJ);
        int i = C19365810ir.LIZ[addMateStateType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "applied";
                }
            } else {
                str2 = "add_pass";
            }
        } else {
            str2 = "add_friend";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        LIZ(eventMapBuilderNewBuilder, addMateExtraParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friend_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils", "com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils", "mobAddFriendButtonShow", "(Lcom/ss/android/ugc/aweme/socialrelation/relation/mate/operate/AddMateExtraParams;Lcom/ss/android/ugc/aweme/userview/mate/AddMateStateType;Ljava/lang/String;)V", "0");
    }

    public static InterfaceC19374710kI LIZIZ(C19368510jI c19368510jI, MateButton addMateButton, AddMateExtraParams extraParams, Function0 showDialog, Function0 onClick) {
        Intrinsics.checkNotNullParameter(addMateButton, "addMateButton");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(showDialog, "showDialog");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        if (c19368510jI == null) {
            return null;
        }
        return C19369010jN.LIZ(c19368510jI, new ALambdaS115S0400000_38(extraParams, (AddMateExtraParams) onClick, (Function0<Unit>) showDialog, (Function0<Unit>) addMateButton, (MateButton) 13));
    }
}
