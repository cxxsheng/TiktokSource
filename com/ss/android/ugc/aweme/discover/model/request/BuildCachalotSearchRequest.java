package com.ss.android.ugc.aweme.discover.model.request;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public class BuildCachalotSearchRequest extends DefaultCachalotSearchRequest {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final transient Map<String, String> LIZLLL;
    public final ReadWriteProperty bcmChain$delegate;
    public final ReadWriteProperty enterFromSecond$delegate;
    public final ReadWriteProperty extra$delegate;
    public final ReadWriteProperty filterLiveIdList$delegate;
    public final ReadWriteProperty instantAddress$delegate;
    public final ReadWriteProperty isLargeFontMode$delegate;
    public final ReadWriteProperty isMuteStatus$delegate;
    public final ReadWriteProperty level$delegate;
    public final ReadWriteProperty liveSearchDoubleCol$delegate;
    public final ReadWriteProperty liveSearchStyleUpgrade$delegate;
    public final ReadOnlyProperty locationPermission$delegate;
    public final ReadWriteProperty originSearchId$delegate;
    public final ReadWriteProperty queryCorrectType$delegate;
    public final ReadOnlyProperty searchReRankInfo$delegate;
    public final ReadWriteProperty searchSessionId$delegate;
    public final ReadWriteProperty sortParams$delegate;
    public final ReadWriteProperty timezoneName$delegate;

    public BuildCachalotSearchRequest() {
        this(null);
    }

    public final void LJJJJ() {
        this.liveSearchDoubleCol$delegate.setValue(this, $$delegatedProperties[15], ProfileManager.VERSION);
    }

    public final void LJJJJI() {
        this.liveSearchStyleUpgrade$delegate.setValue(this, $$delegatedProperties[16], ProfileManager.VERSION);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "level", "getLevel()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "originSearchId", "getOriginSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, MiPushMessage.KEY_EXTRA, "getExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "enterFromSecond", "getEnterFromSecond()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "isLargeFontMode", "isLargeFontMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "isMuteStatus", "isMuteStatus()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "sortParams", "getSortParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "instantAddress", "getInstantAddress()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BuildCachalotSearchRequest.class, "locationPermission", "getLocationPermission()I", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BuildCachalotSearchRequest.class, "searchReRankInfo", "getSearchReRankInfo()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "queryCorrectType", "getQueryCorrectType()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "filterLiveIdList", "getFilterLiveIdList()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "searchSessionId", "getSearchSessionId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "timezoneName", "getTimezoneName()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "liveSearchDoubleCol", "getLiveSearchDoubleCol()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(BuildCachalotSearchRequest.class, "liveSearchStyleUpgrade", "getLiveSearchStyleUpgrade()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, propertyReference1Impl, propertyReference1Impl2, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15};
    }

    public final void LJJJI(String str) {
        this.bcmChain$delegate.setValue(this, $$delegatedProperties[14], str);
    }

    public final void LJJJIL(String str) {
        this.filterLiveIdList$delegate.setValue(this, $$delegatedProperties[11], "");
    }

    public final void LJJJJIZL(Integer num) {
        this.queryCorrectType$delegate.setValue(this, $$delegatedProperties[10], num);
    }

    public final void LJJJJJ(String str) {
        this.searchSessionId$delegate.setValue(this, $$delegatedProperties[12], str);
    }

    public BuildCachalotSearchRequest(String str) {
        int i;
        super(str);
        this.LIZLLL = new LinkedHashMap();
        new LinkedHashMap();
        this.level$delegate = LIZLLL(null, "level");
        this.originSearchId$delegate = LIZLLL(null, "original_search_id");
        this.extra$delegate = LIZLLL(null, MiPushMessage.KEY_EXTRA);
        this.enterFromSecond$delegate = LIZLLL(null, "enter_from_second");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
            i = 1;
        } else {
            i = 0;
        }
        this.isLargeFontMode$delegate = LIZJ(Integer.valueOf(i), "large_font_mode");
        this.isMuteStatus$delegate = LIZLLL(Integer.valueOf(MuteModeService.LIZIZ.LIZIZ() ? 1 : 0), "is_mute_status");
        this.sortParams$delegate = LIZLLL(null, "sort_params");
        this.instantAddress$delegate = LIZLLL(null, "instant_address");
        this.locationPermission$delegate = LIZ("location_permission", new ALambdaS857S0100000_26(this, 113));
        this.searchReRankInfo$delegate = LIZIZ(new ALambdaS857S0100000_26(this, 114));
        this.queryCorrectType$delegate = LIZLLL(1, "query_correct_type");
        this.filterLiveIdList$delegate = LIZLLL(null, "live_id_list");
        this.searchSessionId$delegate = LIZLLL(null, "search_session_id");
        String id = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
        this.timezoneName$delegate = LIZJ(id, "timezone_name");
        this.bcmChain$delegate = LIZLLL(null, "bcm_chain");
        this.liveSearchDoubleCol$delegate = LIZLLL(null, "live_search_double_col");
        this.liveSearchStyleUpgrade$delegate = LIZLLL(null, "live_search_style_upgrade");
    }
}
