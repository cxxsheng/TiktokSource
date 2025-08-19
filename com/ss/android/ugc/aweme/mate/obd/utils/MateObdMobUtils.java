package com.ss.android.ugc.aweme.mate.obd.utils;

import X.C0G0H;
import X.C19294910Tw;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateObdMobUtils {
    public static final MateObdMobUtils LIZ = new MateObdMobUtils();

    public static String LIZIZ(Integer num) {
        if (num != null && num.intValue() == 7) {
            return "obd_bigcard_click";
        }
        return null;
    }

    public static void LJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aciton_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("obd_friend_popview", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "mobObdFriendPopView", "(Ljava/lang/String;)V", "0");
    }

    public final void LJI(String enterFrom, String obdType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(obdType, "obdType");
        getClass();
        LIZJ(null, enterFrom, "notify_page", FreeSpaceBox.TYPE, obdType, "");
    }

    public final void LJII(String enterFrom, String obdType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(obdType, "obdType");
        getClass();
        LIZJ(null, enterFrom, "addfriend_page", FreeSpaceBox.TYPE, obdType, "");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static AddMateExtraParams LIZ(String enterFrom, String friendPanelPage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(friendPanelPage, "friendPanelPage");
        AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
        addMateExtraParams.LJIIIIZZ = "onboarding";
        switch (enterFrom.hashCode()) {
            case -1597806678:
                if (enterFrom.equals("moment_camera_page")) {
                    addMateExtraParams.LIZIZ = 575;
                    break;
                }
                break;
            case -1289597002:
                if (enterFrom.equals("homepage_familiar")) {
                    addMateExtraParams.LIZIZ = 24;
                    break;
                }
                break;
            case 472538542:
                if (enterFrom.equals("friend_application_list")) {
                    addMateExtraParams.LIZIZ = 577;
                    break;
                }
                break;
            case 639227144:
                if (enterFrom.equals("friends_list")) {
                    addMateExtraParams.LIZIZ = 579;
                    break;
                }
                break;
        }
        addMateExtraParams.LJIIJJI = friendPanelPage;
        addMateExtraParams.LIZ = 562;
        addMateExtraParams.LJIIJ = enterFrom;
        addMateExtraParams.LIZJ = 300235;
        addMateExtraParams.LJIILJJIL = AFLambdaS336S0000000_38.get$arr$(440);
        return addMateExtraParams;
    }

    public static void LJFF(int i, String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_user_id", C0G0H.LIZIZ(str3));
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("to_status", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", LIZIZ(Integer.valueOf(i)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("obd_select_friend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "mobObdSelectFriend", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJIIIIZZ(String str, User user, int i, String str2, Integer num) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", "onboarding");
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("card_type", "obd_card");
        eventMapBuilderNewBuilder.appendParam("rec_uid", user.getUid());
        eventMapBuilderNewBuilder.appendParam("impr_order", i);
        eventMapBuilderNewBuilder.appendParam("rec_reason", user.getRecommendReason());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", LIZIZ(num));
        eventMapBuilderNewBuilder.appendParam("request_id", C19294910Tw.LIZ(user));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "mobRecUserItem", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;ILjava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static void LIZJ(Integer num, String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("action_type", str3);
        eventMapBuilderNewBuilder.appendParam("page", str2);
        eventMapBuilderNewBuilder.appendParam("obd_type", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", LIZIZ(num));
        if (Intrinsics.areEqual(str, "friend_panel_banner") && str5.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("friend_panel_page", str5);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friend_obdpage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "mobAddFriendObdPage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }
}
