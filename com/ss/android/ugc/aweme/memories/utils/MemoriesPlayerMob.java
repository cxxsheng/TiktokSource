package com.ss.android.ugc.aweme.memories.utils;

import X.C1387700m6f;
import X.C676990QaE;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.FlashbackSubtype;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalImagesMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS19S1110000_29;
import kotlin.jvm.internal.ALambdaS1S2301000_17;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.ALambdaS38S0200100_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS53S0210000_29;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.ALambdaS9S2300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class MemoriesPlayerMob {
    public static final HashSet<String> LIZ = new HashSet<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes10.dex */
    public static final class MemoriesSubPage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MemoriesSubPage[] $VALUES;
        public static final MemoriesSubPage GRIDVIEW;
        public static final MemoriesSubPage PLAYER;
        public final String tag;

        public static EnumEntries<MemoriesSubPage> getEntries() {
            return $ENTRIES;
        }

        public final String getTag() {
            return this.tag;
        }

        public static MemoriesSubPage[] values() {
            return (MemoriesSubPage[]) $VALUES.clone();
        }

        static {
            MemoriesSubPage memoriesSubPage = new MemoriesSubPage("PLAYER", 0, "memories_player");
            PLAYER = memoriesSubPage;
            MemoriesSubPage memoriesSubPage2 = new MemoriesSubPage("GRIDVIEW", 1, "gridview");
            GRIDVIEW = memoriesSubPage2;
            MemoriesSubPage[] memoriesSubPageArr = {memoriesSubPage, memoriesSubPage2};
            $VALUES = memoriesSubPageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(memoriesSubPageArr);
        }

        public static MemoriesSubPage valueOf(String str) {
            return (MemoriesSubPage) Enum.valueOf(MemoriesSubPage.class, str);
        }

        public MemoriesSubPage(String str, int i, String str2) {
            this.tag = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes10.dex */
    public static final class MultiSelectMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MultiSelectMethod[] $VALUES;
        public static final MultiSelectMethod METHOD_FLASHBACK_BUTTON;
        public static final MultiSelectMethod METHOD_GRIDVIEW_BUTTON;
        public final String method;

        public static EnumEntries<MultiSelectMethod> getEntries() {
            return $ENTRIES;
        }

        public final String getMethod() {
            return this.method;
        }

        public static MultiSelectMethod[] values() {
            return (MultiSelectMethod[]) $VALUES.clone();
        }

        static {
            MultiSelectMethod multiSelectMethod = new MultiSelectMethod("METHOD_FLASHBACK_BUTTON", 0, "click_flashback_button");
            METHOD_FLASHBACK_BUTTON = multiSelectMethod;
            MultiSelectMethod multiSelectMethod2 = new MultiSelectMethod("METHOD_GRIDVIEW_BUTTON", 1, "click_gridview_button");
            METHOD_GRIDVIEW_BUTTON = multiSelectMethod2;
            MultiSelectMethod[] multiSelectMethodArr = {multiSelectMethod, multiSelectMethod2};
            $VALUES = multiSelectMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(multiSelectMethodArr);
        }

        public static MultiSelectMethod valueOf(String str) {
            return (MultiSelectMethod) Enum.valueOf(MultiSelectMethod.class, str);
        }

        public MultiSelectMethod(String str, int i, String str2) {
            this.method = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SlideMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SlideMethod[] $VALUES;
        public static final SlideMethod METHOD_AUTO;
        public static final SlideMethod METHOD_GRID_CLICK;
        public static final SlideMethod METHOD_MANUAL;
        public final String method;

        public static EnumEntries<SlideMethod> getEntries() {
            return $ENTRIES;
        }

        public final String getMethod() {
            return this.method;
        }

        public static SlideMethod[] values() {
            return (SlideMethod[]) $VALUES.clone();
        }

        static {
            SlideMethod slideMethod = new SlideMethod("METHOD_AUTO", 0, "auto");
            METHOD_AUTO = slideMethod;
            SlideMethod slideMethod2 = new SlideMethod("METHOD_MANUAL", 1, "manual");
            METHOD_MANUAL = slideMethod2;
            SlideMethod slideMethod3 = new SlideMethod("METHOD_GRID_CLICK", 2, "grid_click");
            METHOD_GRID_CLICK = slideMethod3;
            SlideMethod[] slideMethodArr = {slideMethod, slideMethod2, slideMethod3};
            $VALUES = slideMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(slideMethodArr);
        }

        public static SlideMethod valueOf(String str) {
            return (SlideMethod) Enum.valueOf(SlideMethod.class, str);
        }

        public SlideMethod(String str, int i, String str2) {
            this.method = str2;
        }
    }

    public static void LJIIIIZZ(long j) {
        CreativeMonitorExperiment.LJII("memories_clear_playtime", new ALambdaS21S0000100_16(j, 1));
    }

    public static void LJIIJ(LaunchConfig launchConfig) {
        CreativeMonitorExperiment.LJII("click_gridview", new ALambdaS154S1100000_29("inside_flashback", launchConfig, 10));
    }

    public static String LJJIIZI(LaunchConfig launchConfig) {
        String mobTitle;
        Intrinsics.checkNotNullParameter(launchConfig, "<this>");
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().isMemoryTypeAdded(MemoryType.LOCAL)) {
            Mob mob = launchConfig.getMob();
            if (mob == null || (mobTitle = mob.getMobTitle()) == null) {
                return launchConfig.getScene();
            }
            return mobTitle;
        }
        return launchConfig.getScene();
    }

    public static void LJIIJJI(long j, LaunchConfig launchConfig) {
        CreativeMonitorExperiment.LJII("memories_time", new ALambdaS55S0100100_29(j, launchConfig, 10));
    }

    public static void LJJ(LaunchConfig launchConfig, LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme) {
        CreativeMonitorExperiment.LJII("memories_cnt", new ALambdaS502S0200000_29(launchConfig, localThemeVideoMemoryAweme, 51));
    }

    public static void LJII(String showFrom, LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(showFrom, "showFrom");
        CreativeMonitorExperiment.LJII("flashback_local_album_agreement_show", new ALambdaS154S1100000_29(showFrom, launchConfig, 9));
    }

    public static void LJIJI(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!Intrinsics.areEqual(enterFrom, "message") && !Intrinsics.areEqual(enterFrom, "private_tab")) {
            CreativeMonitorExperiment.LJII("flashback_entrance_click", new ALambdaS143S1100000_18(context, enterFrom, 6));
        }
    }

    public static void LJIILL(final long j, final long j2, final LocalThemeVideoMemoryAweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        CreativeMonitorExperiment.LJII("event_extract_memories_video_cover", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobExtractVideoCover$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int i;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("extract_cover_duration", j - j2);
                creativeMobEvent.appendParam("pic_cnt", aweme.getMemoryInfo().getAssets().size());
                List<LocalData> assets = aweme.getMemoryInfo().getAssets();
                int i2 = 0;
                if ((assets instanceof Collection) && assets.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<T> it = assets.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if ((!((LocalData) it.next()).isVideo()) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                creativeMobEvent.appendParam("img_count", i);
                List<LocalData> assets2 = aweme.getMemoryInfo().getAssets();
                if (!(assets2 instanceof Collection) || !assets2.isEmpty()) {
                    Iterator<T> it2 = assets2.iterator();
                    while (it2.hasNext()) {
                        if (((LocalData) it2.next()).isVideo() && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                creativeMobEvent.appendParam("video_cnt", i2);
                creativeMobEvent.appendParam("video_width", aweme.getMemoryInfo().getLocalData().getWidth());
                creativeMobEvent.appendParam("video_height", aweme.getMemoryInfo().getLocalData().getHeight());
                creativeMobEvent.appendParam("video_duration", aweme.getMemoryInfo().getLocalData().getDurationMs());
                creativeMobEvent.appendParam("theme", aweme.getServerInfo().getTitle());
                creativeMobEvent.appendParam("past_memory_topic_id", aweme.getServerInfo().getId());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJI(boolean z, String enterFrom, LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("flashback_local_album_agreement", new ALambdaS19S1110000_29(enterFrom, launchConfig, z, 1));
    }

    public static void LJIJ(final long j, final boolean z, final boolean z2) {
        CreativeMonitorExperiment.LJII("flashback_first_frame", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobFirstUIFrameShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("first_frame_duration", j);
                if (z) {
                    str = ProfileManager.VERSION;
                } else if (z2) {
                    str = "internet_fail";
                } else {
                    str = "0";
                }
                creativeMobEvent.appendParam("has_content", str);
                return Unit.INSTANCE;
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesPlayerMob:mobFirstUIFrameShow] duration:");
        sb.append(j);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public static void LJIJJ(long j, List assets, MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        CreativeMonitorExperiment.LJII("event_memories_found_theme_video_cover", new ALambdaS38S0200100_29(j, (long) assets, (List<? extends Asset>) memoriesThemeVideoServerInfo, (MemoriesThemeVideoServerInfo) 6));
    }

    public static void LJJIIZ(LaunchConfig launchConfig, Aweme aweme, SlideMethod slideMethod) {
        if (slideMethod != null && aweme != null && !(aweme instanceof PlaceholderAweme)) {
            CreativeMonitorExperiment.LJII("memories_player_slide", new ALambdaS502S0200000_29(slideMethod, launchConfig, 52));
        }
    }

    public static void LJIILLIIL(final long j, final String scene, final boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CreativeMonitorExperiment.LJII("first_memory_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobFirstDataFrameShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesPlayerMob:mobFirstDataFrameShow] duration:");
        sb.append(j);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public static void LJJIFFI(LaunchConfig launchConfig, MultiSelectMethod sceneEnterMethod, Context context) {
        Intrinsics.checkNotNullParameter(sceneEnterMethod, "sceneEnterMethod");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("gridview_select_more", new ALambdaS53S0210000_29(sceneEnterMethod, launchConfig, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().checkLocalMemoryPermission(context), 1));
    }

    public static void LJJIII(LaunchConfig launchConfig, MultiSelectMethod method, Context context) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeMonitorExperiment.LJII("gridview_select_all", new ALambdaS53S0210000_29(method, launchConfig, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().checkLocalMemoryPermission(context), 2));
    }

    public static void LJJIIJ(String enterMethod, LaunchConfig launchConfig, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("flashback_more", new ALambdaS19S1110000_29(enterMethod, launchConfig, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().checkLocalMemoryPermission(fragmentActivity), 2));
    }

    public static void LIZLLL(C676990QaE info, long j, long j2) {
        Intrinsics.checkNotNullParameter(info, "info");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesPlayerMob$mobAggregateComplete$1(info, j, j2, null), 2, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesPlayerMob:mobAggregateComplete]duration:");
        sb.append(j);
        sb.append(" albumKey:");
        sb.append(info.LJI);
        sb.append(" count:");
        sb.append(j2);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public static void LJIIZILJ(C676990QaE info, long j, boolean z) {
        Intrinsics.checkNotNullParameter(info, "info");
        HashSet<String> hashSet = LIZ;
        if (hashSet.contains(info.LJI)) {
            return;
        }
        hashSet.add(info.LJI);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesPlayerMob$mobFirstLocalMemoryResult$1(info, j, z, null), 2, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesPlayerMob:mobFirstLocalMemoryResult]duration:");
        sb.append(j);
        sb.append(" albumKey:");
        sb.append(info.LJI);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public static void LJIILJJIL(final String method, final String enterFrom, final boolean z, final LaunchConfig launchConfig) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("enter_memories_player", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobEnterMethod$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String strLJJIIZI;
                int i;
                MemoriesInfo memoriesInfo;
                Integer type;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("flashback_status", z ? 1 : 0);
                creativeMobEvent.appendParam("enter_method", method);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                LaunchConfig launchConfig2 = launchConfig;
                List<MemoriesThemeVideoServerInfo> themeVideoInfo = null;
                if (launchConfig2 != null) {
                    strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig2);
                } else {
                    strLJJIIZI = null;
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
                LaunchConfig launchConfig3 = launchConfig;
                if (launchConfig3 != null) {
                    themeVideoInfo = launchConfig3.getThemeVideoInfo();
                }
                int i2 = 0;
                if (themeVideoInfo != null && !themeVideoInfo.isEmpty()) {
                    i = 0;
                } else {
                    i = 1;
                }
                creativeMobEvent.appendParam("has_memories_recall", i ^ 1);
                creativeMobEvent.appendParam("story_category", "memories");
                LaunchConfig launchConfig4 = launchConfig;
                if (launchConfig4 != null && (memoriesInfo = launchConfig4.getMemoriesInfo()) != null && (type = memoriesInfo.getType()) != null) {
                    if (FlashbackSubtype.Companion.fromInt(Integer.valueOf(type.intValue())) == FlashbackSubtype.LOCAL) {
                        i2 = 1;
                    }
                    creativeMobEvent.appendParam("from_local", i2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJI(Aweme aweme, LaunchConfig launchConfig, Context context, String str) {
        CreativeMonitorExperiment.LJII("memory_edit_popup_click", new ALambdaS9S2300000_17(aweme, launchConfig, context, "memory_player", str, 0));
    }

    public static void LJIILIIL(final int i, final long j, final String str, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishSource: mobEnterEditPage scene=");
        sb.append(str);
        sb.append("  isSuccess=");
        sb.append(z);
        sb.append(" duration=");
        sb.append(j);
        sb.append(" errorCode=");
        sb.append(i);
        sb.append(" preload=true");
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("past_memory_open_editor", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobEnterEditPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                String str2 = str;
                if (str2 == null) {
                    str2 = "unknown";
                }
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str2);
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam("preload", Boolean.TRUE);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIL(final LaunchConfig launchConfig, final long j, final Aweme aweme, Context context) {
        final int i = 1;
        final boolean zCheckLocalMemoryPermission = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().checkLocalMemoryPermission(context);
        CreativeMonitorExperiment.LJII("memories_loading_status", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobLoadingStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String enterMethod;
                String strLJJIIZI;
                int i2;
                Mob mob;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("is_local_item", i);
                creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
                LaunchConfig launchConfig2 = launchConfig;
                List<MemoriesThemeVideoServerInfo> themeVideoInfo = null;
                if (launchConfig2 != null && (mob = launchConfig2.getMob()) != null) {
                    enterMethod = mob.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                creativeMobEvent.appendParam("enter_method", enterMethod);
                LaunchConfig launchConfig3 = launchConfig;
                if (launchConfig3 != null) {
                    strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig3);
                } else {
                    strLJJIIZI = null;
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
                Aweme aweme2 = aweme;
                if (aweme2 instanceof LocalThemeVideoMemoryAweme) {
                    creativeMobEvent.appendParam("theme", ((LocalThemeVideoMemoryAweme) aweme2).getServerInfo().getTitle());
                }
                LaunchConfig launchConfig4 = launchConfig;
                if (launchConfig4 != null) {
                    themeVideoInfo = launchConfig4.getThemeVideoInfo();
                }
                if (themeVideoInfo != null && !themeVideoInfo.isEmpty()) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                creativeMobEvent.appendParam("has_memories_recall", 1 ^ i2);
                creativeMobEvent.appendParam("story_category", "memories");
                creativeMobEvent.appendParam("flashback_status", zCheckLocalMemoryPermission ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[PHI: r2
      0x0031: PHI (r2v2 java.lang.String) = (r2v5 java.lang.String), (r2v5 java.lang.String), (r2v6 java.lang.String) binds: [B:7:0x0029, B:9:0x002f, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig r8, android.content.Context r9) {
        /*
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r5 = 0
            r3 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r5, r3, r5)
            com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService r0 = r0.memoriesService()
            com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper r0 = r0.localMemoryHelper()
            boolean r4 = r0.checkLocalMemoryPermission(r9)
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme
            if (r0 == 0) goto L66
            r0 = r7
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme r0 = (com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme) r0
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo r0 = r0.getServerInfo()
            java.lang.String r2 = r0.getTitle()
        L23:
            if (r8 == 0) goto L31
        L25:
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob r0 = r8.getMob()
            if (r0 == 0) goto L31
            java.lang.String r1 = r0.getEnterMethod()
            if (r1 != 0) goto L33
        L31:
            java.lang.String r1 = "unknown"
        L33:
            java.lang.String r0 = "enter_method"
            r6.appendParam(r0, r1)
            java.lang.String r0 = "theme"
            r6.appendParam(r0, r2)
            if (r8 == 0) goto L43
            java.lang.String r5 = LJJIIZI(r8)
        L43:
            java.lang.String r0 = "title"
            r6.appendParam(r0, r5)
            java.lang.String r0 = "flashback_status"
            r6.appendParam(r0, r4)
            java.lang.String r2 = "story_category"
            java.lang.String r1 = "memories"
            r6.appendParam(r2, r1)
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalVideoMemoryAweme
            if (r0 != 0) goto L5d
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalImagesMemoryAweme
            if (r0 != 0) goto L5d
            r3 = 0
        L5d:
            java.lang.String r0 = "from_local"
            r6.appendParam(r0, r3)
            r6.appendParam(r2, r1)
            return
        L66:
            if (r8 == 0) goto L74
            com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig r0 = r8.getUi()
            if (r0 == 0) goto L74
            java.lang.String r2 = r0.getPlayerTitle()
            if (r2 != 0) goto L25
        L74:
            java.lang.String r2 = "往年今日"
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig, android.content.Context):void");
    }

    public static void LJ(int i, String albumKey, long j, Integer num) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesPlayerMob$mobAggregateTime$1(j, num, i, albumKey, null), 2, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesPlayerMob:mobAggregateTime] count:");
        sb.append(num);
        sb.append(" duration:");
        sb.append(j);
        sb.append(" index:");
        sb.append(i);
        sb.append(" albumKey:");
        sb.append(albumKey);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public static void LJFF(int i, int i2, long j, String albumKey) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesPlayerMob$mobAggregateTimeFirstAvailable$1(j, i, i2, albumKey, null), 2, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesPlayerMob:mobAggregateTimeFirstAvailable] count:");
        sb.append(i);
        sb.append(" duration:");
        sb.append(j);
        sb.append(" index:");
        sb.append(i2);
        sb.append(" albumKey:");
        sb.append(albumKey);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
    }

    public static void LJIIL(LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme, LaunchConfig launchConfig, Context context, int i, String str) {
        CreativeMonitorExperiment.LJII("memory_edit_popup_show", new ALambdaS1S2301000_17(localThemeVideoMemoryAweme, launchConfig, context, "memory_player", i, str, 0));
    }

    public static void LJJIIJZLJL(final long j, final List assets, final MemoriesThemeVideoServerInfo info, final int i, final long j2) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(assets, "assets");
        CreativeMonitorExperiment.LJII("event_filter_similarity", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobSimilarityFilter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int i2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("filter_similarity_time", j);
                creativeMobEvent.appendParam("pic_cnt", assets.size());
                creativeMobEvent.appendParam("is_success", !assets.isEmpty() ? 1 : 0);
                List<Asset> list = assets;
                int i3 = 0;
                if ((list instanceof Collection) && list.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator<T> it = list.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((Asset) it.next()).getMedia_type_() == AssetMediaType.kAssetTypeImage && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                creativeMobEvent.appendParam("img_count", i2);
                List<Asset> list2 = assets;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it2 = list2.iterator();
                    i3 = 0;
                    while (it2.hasNext()) {
                        if (((Asset) it2.next()).getMedia_type_() == AssetMediaType.kAssetTypeVideo && (i3 = i3 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                creativeMobEvent.appendParam("video_cnt", i3);
                creativeMobEvent.appendParam("theme", info.getTitle());
                creativeMobEvent.appendParam("past_memory_topic_id", info.getId());
                creativeMobEvent.appendParam("source_count", i);
                creativeMobEvent.appendParam("check_valid_time", j2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(long j, long j2, String stage, String albumKey, Function1 appendParams) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        Intrinsics.checkNotNullParameter(appendParams, "appendParams");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesPlayerMob$memoryAggregateTrack$2(stage, j, j2, albumKey, appendParams, null), 2, null);
    }

    public static void LJIJJLI(final LaunchConfig launchConfig, final Memento memento, final MultiSelectMethod method, final boolean z, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(memento, "memento");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(context, "context");
        final boolean zCheckLocalMemoryPermission = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().checkLocalMemoryPermission(context);
        CreativeMonitorExperiment.LJII("gridview_select_item", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobItemSelect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String groupIdForMob;
                String str;
                String enterMethod;
                List<MemoriesThemeVideoServerInfo> themeVideoInfo;
                int i;
                List<ImageUrlStruct> list;
                Mob mob;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_method", method.getMethod());
                creativeMobEvent.appendParam("is_local_item", !MementoExtKt.isAweme(memento) ? 1 : 0);
                Aweme playerAweme = memento.getPlayerAweme();
                String strLJJIIZI = null;
                if (playerAweme != null) {
                    groupIdForMob = playerAweme.getGroupIdForMob();
                } else {
                    groupIdForMob = null;
                }
                creativeMobEvent.appendParam("group_id", groupIdForMob);
                if (z) {
                    str = "auto";
                } else {
                    str = "manual";
                }
                creativeMobEvent.appendParam("selected_method", str);
                LaunchConfig launchConfig2 = launchConfig;
                if (launchConfig2 != null && (mob = launchConfig2.getMob()) != null) {
                    enterMethod = mob.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                creativeMobEvent.appendParam("flashback_enter_method", enterMethod);
                LaunchConfig launchConfig3 = launchConfig;
                if (launchConfig3 != null) {
                    strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig3);
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
                int i2 = 0;
                if (MementoExtKt.isAweme(memento)) {
                    Aweme playerAweme2 = memento.getPlayerAweme();
                    if (playerAweme2 != null && playerAweme2.isMultiImage() && (list = playerAweme2.images) != null && list.size() > 1) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    creativeMobEvent.appendParam("is_multi_content", i);
                }
                LaunchConfig launchConfig4 = launchConfig;
                if (launchConfig4 == null || (themeVideoInfo = launchConfig4.getThemeVideoInfo()) == null || themeVideoInfo.isEmpty()) {
                    i2 = 1;
                }
                creativeMobEvent.appendParam("has_memories_recall", i2 ^ 1);
                creativeMobEvent.appendParam("story_category", "memories");
                creativeMobEvent.appendParam("flashback_status", zCheckLocalMemoryPermission ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIJ(final Aweme aweme, final LaunchConfig launchConfig, final SlideMethod slideMethod, Context context, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null || slideMethod == null || (aweme instanceof PlaceholderAweme)) {
            return;
        }
        final boolean zCheckLocalMemoryPermission = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().checkLocalMemoryPermission(context);
        ThreadExtensionKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobVV$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final Aweme aweme2 = aweme;
                final LaunchConfig launchConfig2 = launchConfig;
                final String str2 = str;
                final MemoriesPlayerMob.SlideMethod slideMethod2 = slideMethod;
                final boolean z = zCheckLocalMemoryPermission;
                CreativeMonitorExperiment.LJII("memories_vv", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobVV$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        String str3;
                        String playerTitle;
                        UIConfig ui;
                        String enterMethod;
                        String strLJJIIZI;
                        int i;
                        int i2;
                        String musicId;
                        List<MemoriesThemeVideoServerInfo> themeVideoInfo;
                        Mob mob;
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        Aweme aweme3 = aweme2;
                        if (!(aweme3 instanceof LocalImagesMemoryAweme) && !aweme3.isMultiImage() && !aweme2.isImage()) {
                            str3 = UGCMonitor.TYPE_VIDEO;
                        } else {
                            str3 = "multi_photo";
                        }
                        Aweme aweme4 = aweme2;
                        if (aweme4 instanceof LocalThemeVideoMemoryAweme) {
                            playerTitle = ((LocalThemeVideoMemoryAweme) aweme4).getServerInfo().getTitle();
                        } else {
                            LaunchConfig launchConfig3 = launchConfig2;
                            if (launchConfig3 == null || (ui = launchConfig3.getUi()) == null || (playerTitle = ui.getPlayerTitle()) == null) {
                                playerTitle = "往年今日";
                            }
                        }
                        String str4 = str2;
                        if (str4 != null) {
                            creativeMobEvent.appendParam("mv_id", str4);
                        }
                        if (ToolThemeVideoSupportTemplate.LIZIZ()) {
                            creativeMobEvent.appendParam("sync_mode", "sync_on");
                        } else {
                            creativeMobEvent.appendParam("sync_mode", "sync_off");
                        }
                        creativeMobEvent.appendParam("content_type", str3);
                        LaunchConfig launchConfig4 = launchConfig2;
                        if (launchConfig4 == null || (mob = launchConfig4.getMob()) == null || (enterMethod = mob.getEnterMethod()) == null) {
                            enterMethod = "unknown";
                        }
                        creativeMobEvent.appendParam("enter_method", enterMethod);
                        creativeMobEvent.appendParam("play_method", slideMethod2.getMethod());
                        LaunchConfig launchConfig5 = launchConfig2;
                        if (launchConfig5 != null) {
                            strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig5);
                        } else {
                            strLJJIIZI = null;
                        }
                        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
                        creativeMobEvent.appendParam("theme", playerTitle);
                        Aweme aweme5 = aweme2;
                        boolean z2 = false;
                        if (!(aweme5 instanceof LocalImagesMemoryAweme) && !(aweme5 instanceof LocalVideoMemoryAweme) && !(aweme5 instanceof LocalThemeVideoMemoryAweme)) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        creativeMobEvent.appendParam("is_local_item", i);
                        creativeMobEvent.appendParam("is_memories_recall", aweme2 instanceof LocalThemeVideoMemoryAweme ? 1 : 0);
                        LaunchConfig launchConfig6 = launchConfig2;
                        if (launchConfig6 != null && (themeVideoInfo = launchConfig6.getThemeVideoInfo()) != null && !themeVideoInfo.isEmpty()) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        creativeMobEvent.appendParam("has_memories_recall", i2 ^ 1);
                        creativeMobEvent.appendParam("story_category", "memories");
                        creativeMobEvent.appendParam("flashback_status", z ? 1 : 0);
                        if (aweme2 instanceof LocalThemeVideoMemoryAweme) {
                            AVMusic usedMusic = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService().getUsedMusic(((LocalThemeVideoMemoryAweme) aweme2).getServerInfo());
                            if (usedMusic == null || (musicId = usedMusic.getMusicId()) == null) {
                                musicId = "";
                            }
                            creativeMobEvent.appendParam("music_id", musicId);
                            if (usedMusic != null) {
                                z2 = true;
                            }
                            creativeMobEvent.appendParam("music_download_success", Boolean.valueOf(z2));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIZ(final MemoriesSubPage clickPage, final String creationId, List selectedMemento, final LaunchConfig launchConfig, final boolean z) {
        Intrinsics.checkNotNullParameter(clickPage, "clickPage");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(selectedMemento, "selectedMemento");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        Iterator it = selectedMemento.iterator();
        while (it.hasNext()) {
            Memento memento = (Memento) it.next();
            if (MementoExtKt.isAweme(memento)) {
                booleanRef.element = true;
            }
            longRef.element += memento.getDuration();
            if (MementoExtKt.isVideo(memento)) {
                intRef.element++;
            } else {
                intRef2.element++;
            }
        }
        CreativeMonitorExperiment.LJII("flashback_click_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobClickEnterEdit$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String enterMethod;
                String strLJJIIZI;
                int i;
                Mob mob;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("video_cnt", intRef.element);
                creativeMobEvent.appendParam("pic_cnt", intRef2.element);
                creativeMobEvent.appendParam("has_aweme_content", booleanRef.element ? 1 : 0);
                creativeMobEvent.appendParam("video_duration", longRef.element);
                creativeMobEvent.appendParam("creation_id", creationId);
                creativeMobEvent.appendParam("click_method", clickPage.getTag());
                LaunchConfig launchConfig2 = launchConfig;
                List<MemoriesThemeVideoServerInfo> themeVideoInfo = null;
                if (launchConfig2 != null && (mob = launchConfig2.getMob()) != null) {
                    enterMethod = mob.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                creativeMobEvent.appendParam("flashback_enter_method", enterMethod);
                creativeMobEvent.appendParam("is_valid", z ? 1 : 0);
                LaunchConfig launchConfig3 = launchConfig;
                if (launchConfig3 != null) {
                    strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig3);
                } else {
                    strLJJIIZI = null;
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
                LaunchConfig launchConfig4 = launchConfig;
                if (launchConfig4 != null) {
                    themeVideoInfo = launchConfig4.getThemeVideoInfo();
                }
                if (themeVideoInfo != null && !themeVideoInfo.isEmpty()) {
                    i = 0;
                } else {
                    i = 1;
                }
                creativeMobEvent.appendParam("has_memories_recall", 1 ^ i);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJII(final LaunchConfig launchConfig, final long j, final int i, final boolean z, final long j2, final long j3, final long j4, final int i2, final int i3, final int i4, final int i5) {
        final boolean zCheckLocalMemoryPermission$default = ILocalMemoryHelper.DefaultImpls.checkLocalMemoryPermission$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper(), null, 1, null);
        CreativeMonitorExperiment.LJII("memories_playtime", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$mobPlaytime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String enterMethod;
                String strLJJIIZI;
                int i6;
                Mob mob;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("consumed_pic_cnt", i);
                creativeMobEvent.appendParam("is_finish", z ? 1 : 0);
                creativeMobEvent.appendParam("local_pic_cnt", j2);
                creativeMobEvent.appendParam("aweme_pic_cnt", j3);
                creativeMobEvent.appendParam("total_pic_cnt", j4);
                LaunchConfig launchConfig2 = launchConfig;
                if (launchConfig2 == null || (mob = launchConfig2.getMob()) == null || (enterMethod = mob.getEnterMethod()) == null) {
                    enterMethod = "unknown";
                }
                creativeMobEvent.appendParam("enter_method", enterMethod);
                LaunchConfig launchConfig3 = launchConfig;
                List<MemoriesThemeVideoServerInfo> themeVideoInfo = null;
                if (launchConfig3 != null) {
                    strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig3);
                } else {
                    strLJJIIZI = null;
                }
                creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
                LaunchConfig launchConfig4 = launchConfig;
                if (launchConfig4 != null) {
                    themeVideoInfo = launchConfig4.getThemeVideoInfo();
                }
                if (themeVideoInfo != null && !themeVideoInfo.isEmpty()) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
                creativeMobEvent.appendParam("has_memories_recall", 1 ^ i6);
                creativeMobEvent.appendParam("flashback_status", zCheckLocalMemoryPermission$default ? 1 : 0);
                creativeMobEvent.appendParam("consumed_flashback_cnt", i2);
                creativeMobEvent.appendParam("consumed_memories_recall_cnt", i3);
                creativeMobEvent.appendParam("flashback_cnt", i4);
                creativeMobEvent.appendParam("story_category", "memories");
                creativeMobEvent.appendParam("memories_recall_cnt", i5);
                return Unit.INSTANCE;
            }
        });
    }
}
