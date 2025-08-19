package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper;

import X.C18Y5;
import X.C21330818Sx;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public abstract class TopViewSdkRouterRegistry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopViewSdkRouterRegistry[] $VALUES;
    public static final TopViewSdkRouterRegistry DEFAULT;
    public static final TopViewSdkRouterRegistry ECOMMERCE_CIRCLE;
    public static final TopViewSdkRouterRegistry FRESH_SLIDE;
    public static final TopViewSdkRouterRegistry LIVE_DIRECT;

    public TopViewSdkRouterRegistry() {
        throw null;
    }

    public static EnumEntries<TopViewSdkRouterRegistry> getEntries() {
        return $ENTRIES;
    }

    public abstract boolean isAvailable(Aweme aweme);

    public abstract void onTrigger(C18Y5 c18y5, String str, float f, float f2, HashMap<String, String> map, HashMap<String, Object> map2);

    public static TopViewSdkRouterRegistry[] values() {
        return (TopViewSdkRouterRegistry[]) $VALUES.clone();
    }

    static {
        TopViewSdkRouterRegistry topViewSdkRouterRegistry = new TopViewSdkRouterRegistry("ECOMMERCE_CIRCLE", 0) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry.ECOMMERCE_CIRCLE
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return CommonAdDataBaseUtils.LJJJJZI(aweme);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry
            public void onTrigger(C18Y5 styleContext, String buttonType, float f, float f2, HashMap<String, String> map, HashMap<String, Object> map2) {
                Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                styleContext.LJI.LIZ().LIZJ(f, f2, "semicircle", map, map2);
            }
        };
        ECOMMERCE_CIRCLE = topViewSdkRouterRegistry;
        TopViewSdkRouterRegistry topViewSdkRouterRegistry2 = new TopViewSdkRouterRegistry("FRESH_SLIDE", 1) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry.FRESH_SLIDE
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry
            public boolean isAvailable(Aweme aweme) {
                AwemeSplashInfo.NewStyleInfo newStyleInfo;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                if (awemeSplashInfoLJIILLIIL == null || (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) == null) {
                    return false;
                }
                return newStyleInfo.isSlideStyle();
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry
            public void onTrigger(C18Y5 styleContext, String buttonType, float f, float f2, HashMap<String, String> map, HashMap<String, Object> map2) {
                Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                styleContext.LJI.LIZ().LIZJ(f, f2, "slide", map, map2);
            }
        };
        FRESH_SLIDE = topViewSdkRouterRegistry2;
        TopViewSdkRouterRegistry topViewSdkRouterRegistry3 = new TopViewSdkRouterRegistry("LIVE_DIRECT", 2) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry.LIVE_DIRECT
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return CommonAdDataBaseUtils.LJJLIIIJLJLI(aweme);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry
            public void onTrigger(C18Y5 styleContext, String buttonType, float f, float f2, HashMap<String, String> map, HashMap<String, Object> map2) {
                String ownerUserIdString;
                IRoom liveRoom;
                IRoom liveRoom2;
                Room room;
                Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZLLL, R.id.p23);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag("toplive_splash");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.performClick();
                    C21330818Sx.LIZ(23);
                } else {
                    C21330818Sx.LIZ(22);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Aweme aweme = styleContext.LIZIZ;
                String strValueOf = "";
                if (aweme == null || aweme.getLiveRoom() == null || (liveRoom2 = aweme.getLiveRoom()) == null || (room = AwemeUtilsKt.toRoom(liveRoom2)) == null) {
                    ownerUserIdString = "";
                } else {
                    ownerUserIdString = room.getOwnerUserIdString();
                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                }
                linkedHashMap.put("anchor_id", ownerUserIdString);
                Aweme aweme2 = styleContext.LIZIZ;
                if (aweme2 != null && aweme2.getLiveRoom() != null && (liveRoom = aweme2.getLiveRoom()) != null) {
                    strValueOf = String.valueOf(liveRoom.getRoomId());
                }
                linkedHashMap.put("room_id", strValueOf);
                styleContext.LJI.LIZ().LIZJ(f, f2, null, map, map2);
            }
        };
        LIVE_DIRECT = topViewSdkRouterRegistry3;
        TopViewSdkRouterRegistry topViewSdkRouterRegistry4 = new TopViewSdkRouterRegistry("DEFAULT", 3) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry.DEFAULT
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkRouterRegistry
            public void onTrigger(C18Y5 styleContext, String buttonType, float f, float f2, HashMap<String, String> map, HashMap<String, Object> map2) {
                Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                styleContext.LJI.LIZ().LIZJ(f, f2, null, map, map2);
            }
        };
        DEFAULT = topViewSdkRouterRegistry4;
        TopViewSdkRouterRegistry[] topViewSdkRouterRegistryArr = {topViewSdkRouterRegistry, topViewSdkRouterRegistry2, topViewSdkRouterRegistry3, topViewSdkRouterRegistry4};
        $VALUES = topViewSdkRouterRegistryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topViewSdkRouterRegistryArr);
    }

    public static TopViewSdkRouterRegistry valueOf(String str) {
        return (TopViewSdkRouterRegistry) Enum.valueOf(TopViewSdkRouterRegistry.class, str);
    }

    public TopViewSdkRouterRegistry(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
