package com.ss.android.ugc.aweme.profile.dot;

import X.C854830XYo;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ProfileDotBusiness {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfileDotBusiness[] $VALUES;
    public static final ProfileDotBusiness CINEMA;
    public static final ProfileDotBusiness COLLECT_GROUPON_TAB;
    public static final ProfileDotBusiness COLLECT_POI_TAB;
    public static final ProfileDotBusiness COLLECT_TAB;
    public static final ProfileDotBusiness COMPILATION_TAB;
    public static final ProfileDotBusiness DOU_LAB;
    public static final ProfileDotBusiness OUTER_TEST;
    public static final ProfileDotBusiness PROFILE_ACCOUNT_CREDENTIAL_GUIDE_POP;
    public static final ProfileDotBusiness PROFILE_ADD_FRIEND;
    public static final ProfileDotBusiness PROFILE_LOGIN_GUIDE;
    public static final ProfileDotBusiness PROFILE_MULTI_ACCOUNT;
    public final Function0<C854830XYo> builder;
    public final String business;
    public final String componentId;
    public final int priority;

    public static EnumEntries<ProfileDotBusiness> getEntries() {
        return $ENTRIES;
    }

    public final Function0<C854830XYo> getBuilder() {
        return this.builder;
    }

    public final String getBusiness() {
        return this.business;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static ProfileDotBusiness[] values() {
        return (ProfileDotBusiness[]) $VALUES.clone();
    }

    static {
        ProfileDotBusiness profileDotBusiness = new ProfileDotBusiness("PROFILE_MULTI_ACCOUNT", 0, "multi_account", "", 50, AFLambdaS318S0000000_20.get$arr$(523));
        PROFILE_MULTI_ACCOUNT = profileDotBusiness;
        ProfileDotBusiness profileDotBusiness2 = new ProfileDotBusiness("PROFILE_LOGIN_GUIDE", 1, "login_guide", "profile_login_dot", 100, AFLambdaS318S0000000_20.get$arr$(524));
        PROFILE_LOGIN_GUIDE = profileDotBusiness2;
        ProfileDotBusiness profileDotBusiness3 = new ProfileDotBusiness("PROFILE_ADD_FRIEND", 2, "add_friend", "profile_newfriends_number_dot", CameraPositionSearchWaitTime.DEFAULT, AFLambdaS318S0000000_20.get$arr$(525));
        PROFILE_ADD_FRIEND = profileDotBusiness3;
        ProfileDotBusiness profileDotBusiness4 = new ProfileDotBusiness("PROFILE_ACCOUNT_CREDENTIAL_GUIDE_POP", 3, "profile_account_credential_guid_pop", "profile_account_credential_dot", 250, AFLambdaS318S0000000_20.get$arr$(526));
        PROFILE_ACCOUNT_CREDENTIAL_GUIDE_POP = profileDotBusiness4;
        ProfileDotBusiness profileDotBusiness5 = new ProfileDotBusiness("OUTER_TEST", 4, "slide_setting_more_func_outer_test", "", 300, AFLambdaS318S0000000_20.get$arr$(527));
        OUTER_TEST = profileDotBusiness5;
        ProfileDotBusiness profileDotBusiness6 = new ProfileDotBusiness("DOU_LAB", 5, "slide_setting_more_func_dou_lab", "", 400, AFLambdaS318S0000000_20.get$arr$(528));
        DOU_LAB = profileDotBusiness6;
        ProfileDotBusiness profileDotBusiness7 = new ProfileDotBusiness("COLLECT_TAB", 6, "collect_tab", "profile_favorite_update_dot", 600, AFLambdaS318S0000000_20.get$arr$(529));
        COLLECT_TAB = profileDotBusiness7;
        ProfileDotBusiness profileDotBusiness8 = new ProfileDotBusiness("COLLECT_GROUPON_TAB", 7, "collect_groupon_tab", "profile_favorite_discount_dot", 701, AFLambdaS318S0000000_20.get$arr$(530));
        COLLECT_GROUPON_TAB = profileDotBusiness8;
        ProfileDotBusiness profileDotBusiness9 = new ProfileDotBusiness("COLLECT_POI_TAB", 8, "collect_poi_tab", "profile_favorite_lbs_dot", 702, AFLambdaS318S0000000_20.get$arr$(531));
        COLLECT_POI_TAB = profileDotBusiness9;
        ProfileDotBusiness profileDotBusiness10 = new ProfileDotBusiness("COMPILATION_TAB", 9, "compilation_tab", "compilation_update_number", 800, AFLambdaS318S0000000_20.get$arr$(521));
        COMPILATION_TAB = profileDotBusiness10;
        ProfileDotBusiness profileDotBusiness11 = new ProfileDotBusiness("CINEMA", 10, "slide_setting_more_func_cinema", "", 900, AFLambdaS318S0000000_20.get$arr$(522));
        CINEMA = profileDotBusiness11;
        ProfileDotBusiness[] profileDotBusinessArr = {profileDotBusiness, profileDotBusiness2, profileDotBusiness3, profileDotBusiness4, profileDotBusiness5, profileDotBusiness6, profileDotBusiness7, profileDotBusiness8, profileDotBusiness9, profileDotBusiness10, profileDotBusiness11};
        $VALUES = profileDotBusinessArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profileDotBusinessArr);
    }

    public static ProfileDotBusiness valueOf(String str) {
        return (ProfileDotBusiness) Enum.valueOf(ProfileDotBusiness.class, str);
    }

    public ProfileDotBusiness(String str, int i, String str2, String str3, int i2, Function0 function0) {
        this.business = str2;
        this.componentId = str3;
        this.priority = i2;
        this.builder = function0;
    }
}
