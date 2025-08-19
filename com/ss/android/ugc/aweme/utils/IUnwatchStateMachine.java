package com.ss.android.ugc.aweme.utils;

import X.C140U;
import X.C140W;
import X.C19470910zo;
import X.C566540M3t;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapWithDefaultKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes36.dex */
public interface IUnwatchStateMachine<UNREAD_ID> {
    public static final C140U K1 = C140U.LIZ;

    void LIZ(LifecycleOwner lifecycleOwner, C140W<UNREAD_ID> c140w);

    boolean LIZIZ(Object obj, String str);

    void LIZJ(C140W<UNREAD_ID> c140w);

    void onPlayEvent(WatchedScene watchedScene, Aweme aweme);

    void onPlayEvent(WatchedScene watchedScene, String str);

    Set<C19470910zo<UNREAD_ID>> query(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class WatchedScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WatchedScene[] $VALUES;
        public static final C566540M3t Companion;
        public static final WatchedScene FOLLOW_RELATED;
        public static final WatchedScene FollowingUnreadFeed;
        public static final WatchedScene FrequentVisitedUnreadFeed;
        public static final WatchedScene HomePageFollow;
        public static final WatchedScene NOT_SPECIFIED;
        public static final WatchedScene OthersProfilePostFeed;
        public static final WatchedScene RecentUpdateUnreadFeed;
        public static final WatchedScene SkyLightHighValueRecentUpdateUnreadFeed;
        public static final Map<String, WatchedScene> map;
        public final String eventType;
        public String tag;

        public static EnumEntries<WatchedScene> getEntries() {
            return $ENTRIES;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public final String getTag() {
            return this.tag;
        }

        public static WatchedScene[] values() {
            return (WatchedScene[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v12, types: [X.0M3t] */
        static {
            WatchedScene watchedScene = new WatchedScene("OthersProfilePostFeed", 0, "others_homepage");
            OthersProfilePostFeed = watchedScene;
            WatchedScene watchedScene2 = new WatchedScene("FollowingUnreadFeed", 1, "following_unread_feed");
            FollowingUnreadFeed = watchedScene2;
            WatchedScene watchedScene3 = new WatchedScene("RecentUpdateUnreadFeed", 2, "recent_update");
            RecentUpdateUnreadFeed = watchedScene3;
            WatchedScene watchedScene4 = new WatchedScene("SkyLightHighValueRecentUpdateUnreadFeed", 3, "skylight_high_value_recent_update");
            SkyLightHighValueRecentUpdateUnreadFeed = watchedScene4;
            WatchedScene watchedScene5 = new WatchedScene("HomePageFollow", 4, "homepage_follow");
            HomePageFollow = watchedScene5;
            WatchedScene watchedScene6 = new WatchedScene("FrequentVisitedUnreadFeed", 5, "homepage_frequent");
            FrequentVisitedUnreadFeed = watchedScene6;
            WatchedScene watchedScene7 = new WatchedScene("FOLLOW_RELATED", 6, "recommend_page");
            FOLLOW_RELATED = watchedScene7;
            WatchedScene watchedScene8 = new WatchedScene("NOT_SPECIFIED", 7, "");
            NOT_SPECIFIED = watchedScene8;
            WatchedScene[] watchedSceneArr = {watchedScene, watchedScene2, watchedScene3, watchedScene4, watchedScene5, watchedScene6, watchedScene7, watchedScene8};
            $VALUES = watchedSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(watchedSceneArr);
            Companion = new Object() { // from class: X.0M3t
            };
            WatchedScene[] watchedSceneArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(watchedSceneArrValues.length), 16));
            for (WatchedScene watchedScene9 : watchedSceneArrValues) {
                linkedHashMap.put(watchedScene9.eventType, watchedScene9);
            }
            map = MapsKt__MapWithDefaultKt.withDefault(linkedHashMap, new Function1() { // from class: X.0M3s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return IUnwatchStateMachine.WatchedScene.lambda$semisugar$map$lambda$0$0((String) obj);
                }
            });
        }

        public static WatchedScene lambda$semisugar$map$lambda$0$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return NOT_SPECIFIED;
        }

        public final void setTag(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.tag = str;
        }

        public static WatchedScene valueOf(String str) {
            return (WatchedScene) Enum.valueOf(WatchedScene.class, str);
        }

        public WatchedScene(String str, int i, String str2) {
            this.eventType = str2;
            this.tag = str2;
        }
    }
}
