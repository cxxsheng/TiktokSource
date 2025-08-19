package com.ss.android.ugc.aweme.search.channelmob;

import X.C871740Y1p;
import X.C888760Yn1;
import com.bytedance.ies.abmock.SettingsManager;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public final class ChannelLogData implements Serializable {
    public static final C888760Yn1 Companion = new C888760Yn1();
    public final Map<String, String> commonLocalLogData;
    public final Lazy mMergedCommonLocalLogData$delegate;
    public final Lazy mMergedCommonLogData$delegate;
    public final Lazy mMergedServerLogData$delegate;
    public final Map<String, String> serverLogData;

    @JvmStatic
    public static final Map<String, String> addChannelLogData(Map<String, String> map, ChannelLogData channelLogData) {
        Companion.getClass();
        C888760Yn1.LIZ(map, channelLogData);
        return map;
    }

    @Deprecated(message = "use addChannelLogData instead", replaceWith = @ReplaceWith(expression = "addChannelLogData", imports = {}))
    @JvmStatic
    public static final Map<String, String> mergeLocalAndChannelLogData(Map<String, String> map, ChannelLogData channelLogData, Set<String> set, boolean z) {
        Companion.getClass();
        return C888760Yn1.LIZIZ(map, channelLogData, set, z);
    }

    @JvmStatic
    public static final Map<String, String> mergeParentAndChildLogData(Map<String, String> map, Map<String, String> map2) {
        Companion.getClass();
        return C888760Yn1.LIZLLL(map, map2);
    }

    public final Map<String, String> getMMergedCommonLocalLogData() {
        return (Map) this.mMergedCommonLocalLogData$delegate.getValue();
    }

    public final Map<String, String> getMMergedCommonLogData() {
        return (Map) this.mMergedCommonLogData$delegate.getValue();
    }

    public final Map<String, String> getMMergedServerLogData() {
        return (Map) this.mMergedServerLogData$delegate.getValue();
    }

    public final Map<String, String> toMutableMap() {
        return MapsKt__MapsKt.toMutableMap(getMMergedCommonLogData());
    }

    public ChannelLogData() {
        this(null, null, null);
    }

    public ChannelLogData(Map<String, String> map) {
        this(map, null, null);
    }

    public ChannelLogData(Map<String, String> map, Map<String, String> map2) {
        this(map, map2, null);
    }

    @Deprecated(message = "use addChannelLogData instead", replaceWith = @ReplaceWith(expression = "addChannelLogData", imports = {}))
    @JvmStatic
    public static final Map<String, String> mergeLocalAndChannelLogData(Map<String, String> map, ChannelLogData channelLogData) {
        C888760Yn1 c888760Yn1 = Companion;
        c888760Yn1.getClass();
        Set set = (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ);
        c888760Yn1.getClass();
        return C888760Yn1.LIZIZ(map, channelLogData, set, true);
    }

    @Deprecated(message = "use addChannelLogData instead", replaceWith = @ReplaceWith(expression = "addChannelLogData", imports = {}))
    @JvmStatic
    public static final Map<String, String> mergeLocalAndChannelLogData(Map<String, String> map, ChannelLogData channelLogData, Set<String> set) {
        C888760Yn1 c888760Yn1 = Companion;
        c888760Yn1.getClass();
        c888760Yn1.getClass();
        return C888760Yn1.LIZIZ(map, channelLogData, set, true);
    }

    public ChannelLogData(Map<String, String> map, Map<String, String> map2, final ChannelLogData channelLogData) {
        this.serverLogData = map;
        this.commonLocalLogData = map2;
        this.mMergedServerLogData$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, String>>() { // from class: com.ss.android.ugc.aweme.search.channelmob.ChannelLogData$mMergedServerLogData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, String> invoke() {
                Map<String, String> mMergedServerLogData;
                C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
                ChannelLogData channelLogData2 = this.$parentChannelLogData;
                if (channelLogData2 != null) {
                    mMergedServerLogData = channelLogData2.getMMergedServerLogData();
                } else {
                    mMergedServerLogData = null;
                }
                Map<String, String> map3 = this.serverLogData;
                c888760Yn1.getClass();
                return C888760Yn1.LIZLLL(mMergedServerLogData, map3);
            }
        });
        this.mMergedCommonLocalLogData$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, String>>() { // from class: com.ss.android.ugc.aweme.search.channelmob.ChannelLogData$mMergedCommonLocalLogData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, String> invoke() {
                Map<String, String> mMergedCommonLocalLogData;
                C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
                ChannelLogData channelLogData2 = this.$parentChannelLogData;
                if (channelLogData2 != null) {
                    mMergedCommonLocalLogData = channelLogData2.getMMergedCommonLocalLogData();
                } else {
                    mMergedCommonLocalLogData = null;
                }
                Map<String, String> map3 = this.commonLocalLogData;
                c888760Yn1.getClass();
                return C888760Yn1.LIZLLL(mMergedCommonLocalLogData, map3);
            }
        });
        this.mMergedCommonLogData$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, String>>() { // from class: com.ss.android.ugc.aweme.search.channelmob.ChannelLogData$mMergedCommonLogData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, String> invoke() {
                Map<String, String> mMergedCommonLogData;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map<String, String> map3 = this.this$0.serverLogData;
                if (map3 != null) {
                    linkedHashMap.putAll(map3);
                }
                Map<String, String> map4 = this.this$0.commonLocalLogData;
                if (map4 != null) {
                    linkedHashMap.putAll(map4);
                }
                C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
                ChannelLogData channelLogData2 = channelLogData;
                if (channelLogData2 != null) {
                    mMergedCommonLogData = channelLogData2.getMMergedCommonLogData();
                } else {
                    mMergedCommonLogData = null;
                }
                c888760Yn1.getClass();
                return C888760Yn1.LIZLLL(mMergedCommonLogData, linkedHashMap);
            }
        });
    }
}
