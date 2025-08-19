package com.ss.android.ugc.aweme.setting.serverpush.subpage;

import X.C0W49;
import X.C0W4A;
import X.C0W4B;
import X.C0W4F;
import X.C0W5K;
import X.C0W6I;
import X.C0W6O;
import X.C0XNL;
import X.C1029160cmN;
import X.C714580Rtl;
import X.C821480W4h;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S1500000_42;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S0500000_19;
import kotlin.jvm.internal.ALambdaS97S0400000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PushSettingHelper {
    public static final PushSettingHelper LIZ = new PushSettingHelper();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NameType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NameType[] $VALUES;
        public static final NameType INSIDE_IM;
        public static final NameType INSIDE_MAIN;
        public static final NameType INSIDE_MALL;
        public static final NameType INSIDE_OTHER;
        public static final NameType INSIDE_RECOMMEND;
        public static final NameType INSIDE_REDDOT;
        public static final NameType OUTSIDE_IM;
        public static final NameType OUTSIDE_MAIN;
        public static final NameType OUTSIDE_MALL;
        public static final NameType OUTSIDE_OTHER;
        public static final NameType OUTSIDE_RECOMMEND;
        public static final NameType OUTSIDE_SUBSCRIBE;
        public final String desc;
        public final int value;

        public static EnumEntries<NameType> getEntries() {
            return $ENTRIES;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final int getValue() {
            return this.value;
        }

        public static NameType[] values() {
            return (NameType[]) $VALUES.clone();
        }

        static {
            NameType nameType = new NameType("OUTSIDE_MAIN", 0, 1, "主页面");
            OUTSIDE_MAIN = nameType;
            NameType nameType2 = new NameType("OUTSIDE_IM", 1, 2, "私信通知页");
            OUTSIDE_IM = nameType2;
            NameType nameType3 = new NameType("OUTSIDE_MALL", 2, 3, "物流订单页");
            OUTSIDE_MALL = nameType3;
            NameType nameType4 = new NameType("OUTSIDE_SUBSCRIBE", 3, 4, "订阅预约页");
            OUTSIDE_SUBSCRIBE = nameType4;
            NameType nameType5 = new NameType("OUTSIDE_OTHER", 4, 5, "其他通知页");
            OUTSIDE_OTHER = nameType5;
            NameType nameType6 = new NameType("OUTSIDE_RECOMMEND", 5, 6, "推荐内容页");
            OUTSIDE_RECOMMEND = nameType6;
            NameType nameType7 = new NameType("INSIDE_MAIN", 6, 11, "消息横幅页");
            INSIDE_MAIN = nameType7;
            NameType nameType8 = new NameType("INSIDE_REDDOT", 7, 12, "红点通知页");
            INSIDE_REDDOT = nameType8;
            NameType nameType9 = new NameType("INSIDE_IM", 8, 13, "横幅-私信通知页");
            INSIDE_IM = nameType9;
            NameType nameType10 = new NameType("INSIDE_MALL", 9, 14, "横幅-物流订单页");
            INSIDE_MALL = nameType10;
            NameType nameType11 = new NameType("INSIDE_OTHER", 10, 15, "横幅-其他通知页");
            INSIDE_OTHER = nameType11;
            NameType nameType12 = new NameType("INSIDE_RECOMMEND", 11, 16, "横幅-推荐内容页");
            INSIDE_RECOMMEND = nameType12;
            NameType[] nameTypeArr = {nameType, nameType2, nameType3, nameType4, nameType5, nameType6, nameType7, nameType8, nameType9, nameType10, nameType11, nameType12};
            $VALUES = nameTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(nameTypeArr);
        }

        public static NameType valueOf(String str) {
            return (NameType) Enum.valueOf(NameType.class, str);
        }

        public NameType(String str, int i, int i2, String str2) {
            this.value = i2;
            this.desc = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ReceiveType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReceiveType[] $VALUES;
        public static final ReceiveType ALL;
        public static final C0W4B Companion;
        public static final ReceiveType NONE;
        public static final ReceiveType ONLY_FOLLOWEE;
        public static final ReceiveType ONLY_FRIEND;
        public static final ReceiveType UNSELECTED;
        public final String desc;
        public final int value;

        public static EnumEntries<ReceiveType> getEntries() {
            return $ENTRIES;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final int getValue() {
            return this.value;
        }

        public static ReceiveType[] values() {
            return (ReceiveType[]) $VALUES.clone();
        }

        static {
            ReceiveType receiveType = new ReceiveType("ALL", 0, 1, "全部");
            ALL = receiveType;
            ReceiveType receiveType2 = new ReceiveType("ONLY_FOLLOWEE", 1, 2, "来自关注");
            ONLY_FOLLOWEE = receiveType2;
            ReceiveType receiveType3 = new ReceiveType("ONLY_FRIEND", 2, 3, "来自朋友");
            ONLY_FRIEND = receiveType3;
            ReceiveType receiveType4 = new ReceiveType("NONE", 3, 0, "都不接收");
            NONE = receiveType4;
            ReceiveType receiveType5 = new ReceiveType("UNSELECTED", 4, 4, "不选中");
            UNSELECTED = receiveType5;
            ReceiveType[] receiveTypeArr = {receiveType, receiveType2, receiveType3, receiveType4, receiveType5};
            $VALUES = receiveTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(receiveTypeArr);
            Companion = new C0W4B();
        }

        public static ReceiveType valueOf(String str) {
            return (ReceiveType) Enum.valueOf(ReceiveType.class, str);
        }

        public ReceiveType(String str, int i, int i2, String str2) {
            this.value = i2;
            this.desc = str2;
        }
    }

    @JvmStatic
    public static final Map<String, NameType> LIZIZ() {
        String name;
        String name2;
        String name3;
        String name4;
        String name5;
        String name6;
        String name7;
        String name8;
        String name9;
        String name10;
        String name11;
        String name12;
        String name13;
        String name14;
        String name15;
        String name16;
        String name17;
        String name18;
        String name19;
        String name20;
        String name21;
        String name22;
        String name23;
        String name24;
        String name25;
        String name26;
        String name27;
        String name28;
        String name29;
        String name30;
        String name31;
        String name32;
        String name33;
        String name34;
        String name35;
        String name36;
        String name37;
        String name38;
        String name39;
        String name40;
        String name41;
        String name42;
        String name43;
        String name44;
        String name45;
        String name46;
        String name47;
        String name48;
        String name49;
        String name50;
        Pair[] pairArr = new Pair[51];
        Field fieldLIZ = LIZ(PushSettings.class, "receive_push_range");
        String name51 = null;
        if (fieldLIZ != null) {
            name = fieldLIZ.getName();
        } else {
            name = null;
        }
        String strValueOf = String.valueOf(name);
        NameType nameType = NameType.OUTSIDE_MAIN;
        pairArr[0] = TuplesKt.to(strValueOf, nameType);
        Field fieldLIZ2 = LIZ(PushSettings.class, "digg_push");
        if (fieldLIZ2 != null) {
            name2 = fieldLIZ2.getName();
        } else {
            name2 = null;
        }
        pairArr[1] = TuplesKt.to(String.valueOf(name2), nameType);
        Field fieldLIZ3 = LIZ(PushSettings.class, "collect_push");
        if (fieldLIZ3 != null) {
            name3 = fieldLIZ3.getName();
        } else {
            name3 = null;
        }
        pairArr[2] = TuplesKt.to(String.valueOf(name3), nameType);
        Field fieldLIZ4 = LIZ(PushSettings.class, "comment_push");
        if (fieldLIZ4 != null) {
            name4 = fieldLIZ4.getName();
        } else {
            name4 = null;
        }
        pairArr[3] = TuplesKt.to(String.valueOf(name4), nameType);
        Field fieldLIZ5 = LIZ(PushSettings.class, "mention_push");
        if (fieldLIZ5 != null) {
            name5 = fieldLIZ5.getName();
        } else {
            name5 = null;
        }
        pairArr[4] = TuplesKt.to(String.valueOf(name5), nameType);
        Field fieldLIZ6 = LIZ(PushSettings.class, "follow_push");
        if (fieldLIZ6 != null) {
            name6 = fieldLIZ6.getName();
        } else {
            name6 = null;
        }
        pairArr[5] = TuplesKt.to(String.valueOf(name6), nameType);
        Field fieldLIZ7 = LIZ(PushSettings.class, "other_recommend_video_push");
        if (fieldLIZ7 != null) {
            name7 = fieldLIZ7.getName();
        } else {
            name7 = null;
        }
        pairArr[6] = TuplesKt.to(String.valueOf(name7), nameType);
        Field fieldLIZ8 = LIZ(PushSettings.class, "profile_visitor_push");
        if (fieldLIZ8 != null) {
            name8 = fieldLIZ8.getName();
        } else {
            name8 = null;
        }
        pairArr[7] = TuplesKt.to(String.valueOf(name8), nameType);
        Field fieldLIZ9 = LIZ(PushSettings.class, "update_video_push");
        if (fieldLIZ9 != null) {
            name9 = fieldLIZ9.getName();
        } else {
            name9 = null;
        }
        pairArr[8] = TuplesKt.to(String.valueOf(name9), nameType);
        Field fieldLIZ10 = LIZ(PushSettings.class, "update_live_push");
        if (fieldLIZ10 != null) {
            name10 = fieldLIZ10.getName();
        } else {
            name10 = null;
        }
        pairArr[9] = TuplesKt.to(String.valueOf(name10), nameType);
        Field fieldLIZ11 = LIZ(PushSettings.class, "im_private_push");
        if (fieldLIZ11 != null) {
            name11 = fieldLIZ11.getName();
        } else {
            name11 = null;
        }
        String strValueOf2 = String.valueOf(name11);
        NameType nameType2 = NameType.OUTSIDE_IM;
        pairArr[10] = TuplesKt.to(strValueOf2, nameType2);
        Field fieldLIZ12 = LIZ(PushSettings.class, "im_group_push");
        if (fieldLIZ12 != null) {
            name12 = fieldLIZ12.getName();
        } else {
            name12 = null;
        }
        pairArr[11] = TuplesKt.to(String.valueOf(name12), nameType2);
        Field fieldLIZ13 = LIZ(PushSettings.class, "im_voip_push");
        if (fieldLIZ13 != null) {
            name13 = fieldLIZ13.getName();
        } else {
            name13 = null;
        }
        pairArr[12] = TuplesKt.to(String.valueOf(name13), nameType2);
        Field fieldLIZ14 = LIZ(PushSettings.class, "im_urge_reply_push");
        if (fieldLIZ14 != null) {
            name14 = fieldLIZ14.getName();
        } else {
            name14 = null;
        }
        pairArr[13] = TuplesKt.to(String.valueOf(name14), nameType2);
        Field fieldLIZ15 = LIZ(PushSettings.class, "mall_after_sales_push");
        if (fieldLIZ15 != null) {
            name15 = fieldLIZ15.getName();
        } else {
            name15 = null;
        }
        String strValueOf3 = String.valueOf(name15);
        NameType nameType3 = NameType.OUTSIDE_MALL;
        pairArr[14] = TuplesKt.to(strValueOf3, nameType3);
        Field fieldLIZ16 = LIZ(PushSettings.class, "mall_logistics_push");
        if (fieldLIZ16 != null) {
            name16 = fieldLIZ16.getName();
        } else {
            name16 = null;
        }
        pairArr[15] = TuplesKt.to(String.valueOf(name16), nameType3);
        Field fieldLIZ17 = LIZ(PushSettings.class, "mall_platformact_push");
        if (fieldLIZ17 != null) {
            name17 = fieldLIZ17.getName();
        } else {
            name17 = null;
        }
        pairArr[16] = TuplesKt.to(String.valueOf(name17), nameType3);
        Field fieldLIZ18 = LIZ(PushSettings.class, "im_kefu_push");
        if (fieldLIZ18 != null) {
            name18 = fieldLIZ18.getName();
        } else {
            name18 = null;
        }
        pairArr[17] = TuplesKt.to(String.valueOf(name18), nameType3);
        Field fieldLIZ19 = LIZ(PushSettings.class, "activity_push");
        if (fieldLIZ19 != null) {
            name19 = fieldLIZ19.getName();
        } else {
            name19 = null;
        }
        String strValueOf4 = String.valueOf(name19);
        NameType nameType4 = NameType.OUTSIDE_OTHER;
        pairArr[18] = TuplesKt.to(strValueOf4, nameType4);
        Field fieldLIZ20 = LIZ(PushSettings.class, "shoot_push");
        if (fieldLIZ20 != null) {
            name20 = fieldLIZ20.getName();
        } else {
            name20 = null;
        }
        pairArr[19] = TuplesKt.to(String.valueOf(name20), nameType4);
        Field fieldLIZ21 = LIZ(PushSettings.class, "im_other_user_push");
        if (fieldLIZ21 != null) {
            name21 = fieldLIZ21.getName();
        } else {
            name21 = null;
        }
        pairArr[20] = TuplesKt.to(String.valueOf(name21), nameType4);
        Field fieldLIZ22 = LIZ(PushSettings.class, "finance_push");
        if (fieldLIZ22 != null) {
            name22 = fieldLIZ22.getName();
        } else {
            name22 = null;
        }
        pairArr[21] = TuplesKt.to(String.valueOf(name22), nameType4);
        Field fieldLIZ23 = LIZ(PushSettings.class, "user_security_push");
        if (fieldLIZ23 != null) {
            name23 = fieldLIZ23.getName();
        } else {
            name23 = null;
        }
        pairArr[22] = TuplesKt.to(String.valueOf(name23), nameType4);
        Field fieldLIZ24 = LIZ(PushSettings.class, "other_subscribe_push");
        if (fieldLIZ24 != null) {
            name24 = fieldLIZ24.getName();
        } else {
            name24 = null;
        }
        pairArr[23] = TuplesKt.to(String.valueOf(name24), nameType4);
        Field fieldLIZ25 = LIZ(PushSettings.class, "rec_push");
        if (fieldLIZ25 != null) {
            name25 = fieldLIZ25.getName();
        } else {
            name25 = null;
        }
        String strValueOf5 = String.valueOf(name25);
        NameType nameType5 = NameType.OUTSIDE_RECOMMEND;
        pairArr[24] = TuplesKt.to(strValueOf5, nameType5);
        Field fieldLIZ26 = LIZ(PushSettings.class, "recommend_product_push");
        if (fieldLIZ26 != null) {
            name26 = fieldLIZ26.getName();
        } else {
            name26 = null;
        }
        pairArr[25] = TuplesKt.to(String.valueOf(name26), nameType5);
        Field fieldLIZ27 = LIZ(PushSettings.class, "recommend_business_push");
        if (fieldLIZ27 != null) {
            name27 = fieldLIZ27.getName();
        } else {
            name27 = null;
        }
        pairArr[26] = TuplesKt.to(String.valueOf(name27), nameType5);
        Field fieldLIZ28 = LIZ(PushSettings.class, "user_rec_push");
        if (fieldLIZ28 != null) {
            name28 = fieldLIZ28.getName();
        } else {
            name28 = null;
        }
        pairArr[27] = TuplesKt.to(String.valueOf(name28), nameType5);
        Field fieldLIZ29 = LIZ(PushSettings.class, "hot_topics_push");
        if (fieldLIZ29 != null) {
            name29 = fieldLIZ29.getName();
        } else {
            name29 = null;
        }
        pairArr[28] = TuplesKt.to(String.valueOf(name29), nameType5);
        Field fieldLIZ30 = LIZ(PushSettings.class, "when_to_push");
        if (fieldLIZ30 != null) {
            name30 = fieldLIZ30.getName();
        } else {
            name30 = null;
        }
        String strValueOf6 = String.valueOf(name30);
        NameType nameType6 = NameType.INSIDE_MAIN;
        pairArr[29] = TuplesKt.to(strValueOf6, nameType6);
        Field fieldLIZ31 = LIZ(PushSettings.class, "inner_digg_push");
        if (fieldLIZ31 != null) {
            name31 = fieldLIZ31.getName();
        } else {
            name31 = null;
        }
        pairArr[30] = TuplesKt.to(String.valueOf(name31), nameType6);
        Field fieldLIZ32 = LIZ(PushSettings.class, "inner_collect_push");
        if (fieldLIZ32 != null) {
            name32 = fieldLIZ32.getName();
        } else {
            name32 = null;
        }
        pairArr[31] = TuplesKt.to(String.valueOf(name32), nameType6);
        Field fieldLIZ33 = LIZ(PushSettings.class, "inner_comment_push");
        if (fieldLIZ33 != null) {
            name33 = fieldLIZ33.getName();
        } else {
            name33 = null;
        }
        pairArr[32] = TuplesKt.to(String.valueOf(name33), nameType6);
        Field fieldLIZ34 = LIZ(PushSettings.class, "inner_mention_push");
        if (fieldLIZ34 != null) {
            name34 = fieldLIZ34.getName();
        } else {
            name34 = null;
        }
        pairArr[33] = TuplesKt.to(String.valueOf(name34), nameType6);
        Field fieldLIZ35 = LIZ(PushSettings.class, "inner_follow_push");
        if (fieldLIZ35 != null) {
            name35 = fieldLIZ35.getName();
        } else {
            name35 = null;
        }
        pairArr[34] = TuplesKt.to(String.valueOf(name35), nameType6);
        Field fieldLIZ36 = LIZ(PushSettings.class, "inner_other_recommend_video_push");
        if (fieldLIZ36 != null) {
            name36 = fieldLIZ36.getName();
        } else {
            name36 = null;
        }
        pairArr[35] = TuplesKt.to(String.valueOf(name36), nameType6);
        Field fieldLIZ37 = LIZ(PushSettings.class, "inner_profile_visitor_push");
        if (fieldLIZ37 != null) {
            name37 = fieldLIZ37.getName();
        } else {
            name37 = null;
        }
        pairArr[36] = TuplesKt.to(String.valueOf(name37), nameType6);
        Field fieldLIZ38 = LIZ(PushSettings.class, "inner_friend_online_push");
        if (fieldLIZ38 != null) {
            name38 = fieldLIZ38.getName();
        } else {
            name38 = null;
        }
        pairArr[37] = TuplesKt.to(String.valueOf(name38), nameType6);
        Field fieldLIZ39 = LIZ(PushSettings.class, "inner_update_video_push");
        if (fieldLIZ39 != null) {
            name39 = fieldLIZ39.getName();
        } else {
            name39 = null;
        }
        pairArr[38] = TuplesKt.to(String.valueOf(name39), nameType6);
        Field fieldLIZ40 = LIZ(PushSettings.class, "inner_update_live_push");
        if (fieldLIZ40 != null) {
            name40 = fieldLIZ40.getName();
        } else {
            name40 = null;
        }
        pairArr[39] = TuplesKt.to(String.valueOf(name40), nameType6);
        Field fieldLIZ41 = LIZ(PushSettings.class, "inner_mall_after_sales_push");
        if (fieldLIZ41 != null) {
            name41 = fieldLIZ41.getName();
        } else {
            name41 = null;
        }
        String strValueOf7 = String.valueOf(name41);
        NameType nameType7 = NameType.INSIDE_MALL;
        pairArr[40] = TuplesKt.to(strValueOf7, nameType7);
        Field fieldLIZ42 = LIZ(PushSettings.class, "inner_mall_logistics_push");
        if (fieldLIZ42 != null) {
            name42 = fieldLIZ42.getName();
        } else {
            name42 = null;
        }
        pairArr[41] = TuplesKt.to(String.valueOf(name42), nameType7);
        Field fieldLIZ43 = LIZ(PushSettings.class, "inner_mall_platformact_push");
        if (fieldLIZ43 != null) {
            name43 = fieldLIZ43.getName();
        } else {
            name43 = null;
        }
        pairArr[42] = TuplesKt.to(String.valueOf(name43), nameType7);
        Field fieldLIZ44 = LIZ(PushSettings.class, "inner_shoot_push");
        if (fieldLIZ44 != null) {
            name44 = fieldLIZ44.getName();
        } else {
            name44 = null;
        }
        String strValueOf8 = String.valueOf(name44);
        NameType nameType8 = NameType.INSIDE_OTHER;
        pairArr[43] = TuplesKt.to(strValueOf8, nameType8);
        Field fieldLIZ45 = LIZ(PushSettings.class, "inner_other_subscribe_push");
        if (fieldLIZ45 != null) {
            name45 = fieldLIZ45.getName();
        } else {
            name45 = null;
        }
        pairArr[44] = TuplesKt.to(String.valueOf(name45), nameType8);
        Field fieldLIZ46 = LIZ(PushSettings.class, "inner_rec_push");
        if (fieldLIZ46 != null) {
            name46 = fieldLIZ46.getName();
        } else {
            name46 = null;
        }
        String strValueOf9 = String.valueOf(name46);
        NameType nameType9 = NameType.INSIDE_RECOMMEND;
        pairArr[45] = TuplesKt.to(strValueOf9, nameType9);
        Field fieldLIZ47 = LIZ(PushSettings.class, "inner_recommend_product_push");
        if (fieldLIZ47 != null) {
            name47 = fieldLIZ47.getName();
        } else {
            name47 = null;
        }
        pairArr[46] = TuplesKt.to(String.valueOf(name47), nameType9);
        Field fieldLIZ48 = LIZ(PushSettings.class, "inner_recommend_business_push");
        if (fieldLIZ48 != null) {
            name48 = fieldLIZ48.getName();
        } else {
            name48 = null;
        }
        pairArr[47] = TuplesKt.to(String.valueOf(name48), nameType9);
        Field fieldLIZ49 = LIZ(PushSettings.class, "inner_user_rec_push");
        if (fieldLIZ49 != null) {
            name49 = fieldLIZ49.getName();
        } else {
            name49 = null;
        }
        pairArr[48] = TuplesKt.to(String.valueOf(name49), nameType9);
        Field fieldLIZ50 = LIZ(PushSettings.class, "familiar_tab_yellow_point");
        if (fieldLIZ50 != null) {
            name50 = fieldLIZ50.getName();
        } else {
            name50 = null;
        }
        String strValueOf10 = String.valueOf(name50);
        NameType nameType10 = NameType.INSIDE_REDDOT;
        pairArr[49] = TuplesKt.to(strValueOf10, nameType10);
        Field fieldLIZ51 = LIZ(PushSettings.class, "follow_tab_yellow_point");
        if (fieldLIZ51 != null) {
            name51 = fieldLIZ51.getName();
        }
        pairArr[50] = TuplesKt.to(String.valueOf(name51), nameType10);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        HashMap map = new HashMap();
        if (C821480W4h.LIZ.getValue() != null) {
            for (C714580Rtl c714580Rtl : C0W4F.LIZ) {
                Field fieldLIZ52 = LIZ(PushSettings.class, String.valueOf(c714580Rtl.LIZIZ()));
                if (fieldLIZ52 != null) {
                    map.put(fieldLIZ52.toString(), NameType.OUTSIDE_SUBSCRIBE);
                }
            }
        }
        mapHashMapOf.putAll(map);
        return mapHashMapOf;
    }

    @JvmStatic
    public static final void LJII(List<? extends LinearLayout> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        for (LinearLayout linearLayout : sections) {
            LIZ.getClass();
            LJIIJ(linearLayout, 0);
            LJIIJJI(true, linearLayout);
        }
    }

    public static void LJIIL(PushSettings settings) {
        int i;
        int i2;
        boolean z;
        int iLLJL;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(settings, "settings");
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        boolean z4 = false;
        if (settings.LLZZ() == 0) {
            i = 0;
        } else {
            i = 1;
        }
        iNotificationManagerLIZ.LJJJI(Integer.valueOf(i));
        if (settings.q() <= 1 && settings.LLLJL() != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        iNotificationManagerLIZ.LJIL(Integer.valueOf(i2));
        C0W6O c0w6o = C0W6O.a;
        if (settings.LLLLIL() != 0) {
            z = true;
        } else {
            z = false;
        }
        C0W6O.b = z;
        if (settings.q() > 1) {
            iLLJL = 0;
        } else {
            iLLJL = settings.LLJL();
        }
        iNotificationManagerLIZ.LJJIJIIJI(Integer.valueOf(iLLJL));
        if (settings.q() <= 1 && settings.LLJLILLLLZIIL() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        iNotificationManagerLIZ.LJIILJJIL(z2);
        if (settings.q() <= 1 && settings.LLJLIL() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        iNotificationManagerLIZ.LJJIJLIJ(z3);
        if (settings.LLLZ() == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        iNotificationManagerLIZ.LJIIJJI(Integer.valueOf(i3));
        if (settings.LLJIJIL() == 0) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        iNotificationManagerLIZ.LJJJJIZL(Integer.valueOf(i4));
        iNotificationManagerLIZ.LJIILL(Integer.valueOf(settings.LLLI()));
        if (settings.LLJZ() == 1) {
            z4 = true;
        }
        iNotificationManagerLIZ.LJJIIZI(z4);
    }

    @JvmStatic
    public static final void LIZLLL(CommonItemView commonItemView, Runnable runnable) {
        if (commonItemView != null) {
            PushSettingHelper pushSettingHelper = LIZ;
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(runnable, 3755);
            pushSettingHelper.getClass();
            LJIIIIZZ(aCListenerS40S0100000_2, commonItemView);
        }
    }

    @JvmStatic
    public static final Field LIZ(Class<?> clazz, String serializedName) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(serializedName, "serializedName");
        Field[] declaredFields = clazz.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        int length = declaredFields.length;
        int i = 0;
        while (true) {
            String strValue = null;
            if (i >= length) {
                return null;
            }
            Field field = declaredFields[i];
            SerializedName serializedName2 = (SerializedName) field.getAnnotation(SerializedName.class);
            if (serializedName2 != null) {
                strValue = serializedName2.value();
            }
            if (Intrinsics.areEqual(strValue, serializedName)) {
                return field;
            }
            i++;
        }
    }

    public static void LJIIIIZZ(View.OnClickListener listener, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, listener);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                LJIIIIZZ(listener, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public static void LJIIIZ(int i, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            if (((ReceiveType) entry.getKey()).getValue() == i) {
                LJIIJ((LinearLayout) entry.getValue(), 1);
            }
        }
    }

    public static void LJIIJJI(boolean z, LinearLayout linearLayout) {
        if (linearLayout != null) {
            linearLayout.setClickable(z);
            List<View> children = DitoUIUtils.INSTANCE.getChildren(linearLayout);
            if (children != null) {
                Iterator<T> it = children.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setClickable(z);
                }
            }
        }
    }

    public static boolean LIZJ(Set keySet, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(keySet, "keySet");
        if (obj == null) {
            return false;
        }
        Class<?> cls = obj.getClass();
        Iterator it = keySet.iterator();
        Object obj2 = null;
        boolean z = true;
        while (it.hasNext()) {
            try {
                Field declaredField = cls.getDeclaredField((String) it.next());
                declaredField.setAccessible(true);
                Object obj3 = declaredField.get(obj);
                if (z) {
                    z = false;
                    obj2 = obj3;
                } else if (!Intrinsics.areEqual(obj2, obj3)) {
                    return false;
                }
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper", "isContentValueSame", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
        return true;
    }

    public static void LJIIJ(LinearLayout linearLayout, int i) {
        ImageView imageView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        if (linearLayout != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 1);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof DuxTextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                if (i == 1) {
                    LJIIJJI(false, linearLayout);
                    linearLayout.setBackgroundResource(R.drawable.__res_0x7f0858a2);
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156);
                    ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    return;
                }
                LJIIJJI(true, linearLayout);
                linearLayout.setBackgroundResource(R.drawable.__res_0x7f0858a3);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextSecondary);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary);
                ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
            }
        }
    }

    public static void LJI(Map mobMaps, C0W5K c0w5k, C0W6I c0w6i, CommonItemView commonItemView, String tagName, int i) {
        Intrinsics.checkNotNullParameter(mobMaps, "mobMaps");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        if (commonItemView != null) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            commonItemView.setChecked(z);
            commonItemView.setTag(tagName);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS4S1500000_42(commonItemView, commonItemView, mobMaps, tagName, c0w6i, c0w5k, 1));
        }
    }

    public static void LJFF(final LinearLayout linearLayout, final AmeBaseFragment fragment, final C0W6I c0w6i, final C0W5K c0w5k, final ReceiveType receiveType, final Map map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(receiveType, "receiveType");
        MutableLiveData<PushSettings> mutableLiveData = C821480W4h.LIZ;
        PushSettings value = mutableLiveData.getValue();
        if (value != null && value.LLLZ() == receiveType.getValue()) {
            LJII(CollectionsKt___CollectionsKt.toList(((HashMap) map).values()));
            LJIIJ(linearLayout, 1);
        }
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper$processItemForShortcut$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, PushSettingHelper$processItemForShortcut$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(PushSettingHelper$processItemForShortcut$1 pushSettingHelper$processItemForShortcut$1, View view) {
                    String simpleName;
                    FragmentActivity activity;
                    int i = C0W49.LIZ[receiveType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4 && (activity = fragment.getActivity()) != null) {
                                    Map<PushSettingHelper.ReceiveType, LinearLayout> map2 = map;
                                    C0W6I c0w6i2 = c0w6i;
                                    C0W5K c0w5k2 = c0w5k;
                                    LinearLayout linearLayout2 = linearLayout;
                                    C0W4A c0w4a = new C0W4A(activity);
                                    c0w4a.LIZIZ = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ed0);
                                    String string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ecc);
                                    if (string != null) {
                                        c0w4a.LIZJ = string;
                                    }
                                    String string2 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ed3);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    c0w4a.LIZIZ(string2);
                                    String string3 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ecd);
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    c0w4a.LJ = string3;
                                    c0w4a.LJFF = new ALambdaS97S0400000_19((Map) map2, (Map<PushSettingHelper.ReceiveType, ? extends LinearLayout>) c0w6i2, (C0W6I) c0w5k2, (C0W5K) linearLayout2, (LinearLayout) 4);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w4a.LIZ());
                                }
                            } else {
                                FragmentActivity activity2 = fragment.getActivity();
                                if (activity2 != null) {
                                    Map<PushSettingHelper.ReceiveType, LinearLayout> map3 = map;
                                    LinearLayout linearLayout3 = linearLayout;
                                    C0W6I c0w6i3 = c0w6i;
                                    PushSettingHelper.ReceiveType receiveType2 = receiveType;
                                    C0W5K c0w5k3 = c0w5k;
                                    C0W4A c0w4a2 = new C0W4A(activity2);
                                    c0w4a2.LIZIZ = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ede);
                                    String string4 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ed5);
                                    if (string4 != null) {
                                        c0w4a2.LIZJ = string4;
                                    }
                                    String string5 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ebd);
                                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                    c0w4a2.LIZIZ(string5);
                                    c0w4a2.LJFF = new ALambdaS31S0500000_19((Map) map3, (Map<PushSettingHelper.ReceiveType, ? extends LinearLayout>) linearLayout3, (LinearLayout) c0w6i3, (C0W6I) receiveType2, (PushSettingHelper.ReceiveType) c0w5k3, (C0W5K) 4);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w4a2.LIZ());
                                }
                            }
                        } else {
                            FragmentActivity activity3 = fragment.getActivity();
                            if (activity3 != null) {
                                Map<PushSettingHelper.ReceiveType, LinearLayout> map4 = map;
                                LinearLayout linearLayout4 = linearLayout;
                                C0W6I c0w6i4 = c0w6i;
                                PushSettingHelper.ReceiveType receiveType3 = receiveType;
                                C0W5K c0w5k4 = c0w5k;
                                C0W4A c0w4a3 = new C0W4A(activity3);
                                c0w4a3.LIZIZ = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ede);
                                String string6 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ed2);
                                if (string6 != null) {
                                    c0w4a3.LIZJ = string6;
                                }
                                String string7 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f117ebd);
                                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                c0w4a3.LIZIZ(string7);
                                c0w4a3.LJFF = new ALambdaS31S0500000_19((Map) map4, (Map<PushSettingHelper.ReceiveType, ? extends LinearLayout>) linearLayout4, (LinearLayout) c0w6i4, (C0W6I) receiveType3, (PushSettingHelper.ReceiveType) c0w5k4, (C0W5K) 3);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w4a3.LIZ());
                            }
                        }
                    } else {
                        PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(map.values()));
                        PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
                        LinearLayout linearLayout5 = linearLayout;
                        pushSettingHelper.getClass();
                        PushSettingHelper.LJIIJ(linearLayout5, 1);
                        C0W6I c0w6i5 = c0w6i;
                        if (c0w6i5 != null) {
                            c0w6i5.sendRequest("receive_push_range", Integer.valueOf(receiveType.getValue()));
                        }
                        C0W5K c0w5k5 = c0w5k;
                        if (c0w5k5 != null) {
                            c0w5k5.sendRequest(new Object[0]);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(pushSettingHelper$processItemForShortcut$1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper$processItemForShortcut$1", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingHelper$processItemForShortcut$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        mutableLiveData.observe(fragment, new C1029160cmN(new Function1<PushSettings, Unit>() { // from class: com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper$processItemForShortcut$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PushSettings pushSettings) {
                int value2;
                PushSettings pushSettings2 = pushSettings;
                Map<String, PushSettingHelper.NameType> mapLIZIZ = PushSettingHelper.LIZIZ();
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new PushSettingHelper.NameType[]{PushSettingHelper.NameType.OUTSIDE_MAIN, PushSettingHelper.NameType.OUTSIDE_IM, PushSettingHelper.NameType.OUTSIDE_MALL, PushSettingHelper.NameType.OUTSIDE_SUBSCRIBE, PushSettingHelper.NameType.OUTSIDE_RECOMMEND, PushSettingHelper.NameType.INSIDE_REDDOT});
                Map<PushSettingHelper.ReceiveType, LinearLayout> map2 = map;
                for (Object obj : listListOf) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, PushSettingHelper.NameType> entry : mapLIZIZ.entrySet()) {
                        if (entry.getValue() == obj) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set setKeySet = linkedHashMap.keySet();
                    PushSettingHelper.LIZ.getClass();
                    if (!PushSettingHelper.LIZJ(setKeySet, pushSettings2)) {
                        PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(map2.values()));
                        if (pushSettings2 != null) {
                            value2 = pushSettings2.LLLZ();
                        } else {
                            value2 = PushSettingHelper.ReceiveType.UNSELECTED.getValue();
                        }
                        PushSettingHelper.LJIIIZ(value2, map2);
                    }
                }
                return Unit.INSTANCE;
            }
        }));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c4, code lost:
    
        if (r21.equals("update_video_push") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00cd, code lost:
    
        if (r21.equals("inner_update_live_push") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d6, code lost:
    
        if (r21.equals("inner_update_video_push") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d9, code lost:
    
        r2 = com.bytedance.android.ug.UGFileUtilsKt.getContext().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f117fa3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "getString(...)");
        r7 = new X.C1291704um(com.ss.android.ugc.aweme.R.id.xxg, r2, 1, new Y.ACListenerS26S0200000_13(r9, r17, 83));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fb, code lost:
    
        if (r21.equals("update_live_push") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fd, code lost:
    
        r2 = com.bytedance.android.ug.UGFileUtilsKt.getContext().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f117b8c);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "getString(...)");
        r7 = new X.C1291704um(com.ss.android.ugc.aweme.R.id.xxg, r2, 1, new Y.ACListenerS16S0200000_2(r9, r17, 1001));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0118, code lost:
    
        r5.add(r7);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.ss.android.ugc.aweme.setting.ui.SettingBottomPushCheckDialog] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(android.app.Activity r17, final X.C0W5K r18, final X.C0W6I r19, final com.bytedance.ies.dmt.ui.common.views.CommonItemView r20, final java.lang.String r21, final int r22) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper.LJ(android.app.Activity, X.0W5K, X.0W6I, com.bytedance.ies.dmt.ui.common.views.CommonItemView, java.lang.String, int):void");
    }
}
