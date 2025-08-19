package com.ss.android.ugc.aweme.feed.visual_speech.utils;

import X.C1994307ko;
import X.C19VI;
import X.C562730LvQ;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S2100100_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VisualSpeechTracker {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(C19VI params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIILJJIL("click_more_button", new ALambdaS885S0100000_1(params, 175));
    }

    @JvmStatic
    public static final void LIZIZ(final Aweme aweme, final String str) {
        LJIILJJIL("click_search_icon", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportClickSearchIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                String authorUid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str2 = str;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                track.put("enter_from", str2);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                track.put("author_id", str3);
                track.put("enter_method", "ai_to_text");
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJFF(final Aweme aweme, final String str) {
        LJIILJJIL("copy_ai_text", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportCopyText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                String authorUid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str2 = str;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                track.put("enter_from", str2);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                track.put("author_id", str3);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJI(final Aweme aweme, final String str) {
        LJIILJJIL("forward_ai_click", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportForwardAIClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                String authorUid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str2 = str;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                track.put("enter_from", str2);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                track.put("author_id", str3);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJII(final Aweme aweme, final String str) {
        LJIILJJIL("forward_ai_show", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportForwardAIShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                String authorUid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str2 = str;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                track.put("enter_from", str2);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                track.put("author_id", str3);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJIIIIZZ(final Aweme aweme, final String str) {
        LJIILJJIL("play_ai_text", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportPlayText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                String authorUid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str2 = str;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                track.put("enter_from", str2);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                track.put("author_id", str3);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJIIIZ(final Aweme aweme, final String str) {
        LJIILJJIL("show_search_icon", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportShowSearchIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                String authorUid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str2 = str;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                track.put("enter_from", str2);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                track.put("author_id", str3);
                track.put("enter_method", "ai_to_text");
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJIIJ(final Aweme aweme, final String str) {
        final String str2 = "long_press";
        LJIILJJIL("show_ai_text_button", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportShowVSEntrance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                track.put("enter_from", str3);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                track.put("enter_method", str4);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIILJJIL(final String str, final Function1 function1) {
        LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: X.01aY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                function1.invoke(linkedHashMap);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, linkedHashMap, "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$track$1", "run", "()V", "0");
            }
        });
    }

    @JvmStatic
    public static final void LJIIJJI(C19VI c19vi, String exitMethod) {
        String str;
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        if (c19vi == null) {
            return;
        }
        String str2 = c19vi.f;
        if (Intrinsics.areEqual(str2, "auto_open_detail_page")) {
            str = "others_ai_forward";
        } else if (Intrinsics.areEqual(str2, "click_panel")) {
            str = "long_press";
        } else {
            str = "click_bar";
        }
        LJIILJJIL("ai_text_stay_time", new ALambdaS2S2100100_1(c19vi, str, System.currentTimeMillis() - c19vi.d, exitMethod, 0));
    }

    @JvmStatic
    public static final void LJIIL(final Aweme aweme, final boolean z, final String str) {
        final String str2 = "personal_homepage";
        LJIILJJIL("click_ai_video_to_text_button", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportSwitchStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String str3;
                String aid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str4 = str2;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                track.put("enter_from", str4);
                if (z) {
                    str3 = "on";
                } else {
                    str3 = "off";
                }
                track.put("to_status", str3);
                String str6 = str;
                if (str6 == null) {
                    str6 = "";
                }
                track.put("enter_method", str6);
                if (!Intrinsics.areEqual(str2, "general_settings")) {
                    Aweme aweme2 = aweme;
                    if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                        str5 = aid;
                    }
                    track.put("group_id", str5);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJIILIIL(final String str, final Aweme aweme, final int i) {
        LJIILJJIL("tap_ai_text", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportTapText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                String authorUid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str2 = str;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                track.put("enter_from", str2);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                track.put("author_id", str3);
                track.put("text_num", String.valueOf(i));
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LIZLLL(final Aweme aweme, final String str, String str2) {
        final String str3;
        if (Intrinsics.areEqual(str2, "click_panel")) {
            str3 = "long_press";
        } else {
            str3 = "click_bar";
        }
        LJIILJJIL("click_ai_text_button", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportClickVSEntrance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str4 = str;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                track.put("enter_from", str4);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                String str6 = str3;
                if (str6 != null) {
                    str5 = str6;
                }
                track.put("enter_method", str5);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LIZ(final Aweme aweme, final String str, String str2) {
        final String str3;
        if (Intrinsics.areEqual(str2, "auto_open_detail_page")) {
            str3 = "others_ai_forward";
        } else if (Intrinsics.areEqual(str2, "click_panel")) {
            str3 = "long_press";
        } else {
            str3 = "click_bar";
        }
        LJIILJJIL("ai_text_panel_show", new Function1<Map<String, String>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker$reportAITextPanelShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) {
                String aid;
                Map<String, String> track = map;
                Intrinsics.checkNotNullParameter(track, "$this$track");
                String str4 = str;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                track.put("enter_from", str4);
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                track.put("group_id", aid);
                String str6 = str3;
                if (str6 != null) {
                    str5 = str6;
                }
                track.put("enter_method", str5);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJ(Context context, Aweme aweme, String awemeType, String action) {
        String aid;
        String searchId;
        Intrinsics.checkNotNullParameter(awemeType, "awemeType");
        Intrinsics.checkNotNullParameter(action, "action");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        eventMapBuilderNewBuilder.appendParam("action_type", action);
        eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        String searchResultId = null;
        if (context != null) {
            C1994307ko.b.getClass();
            searchId = C562730LvQ.LIZ(context).getSearchId();
        } else {
            searchId = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_id", searchId);
        if (context != null) {
            C1994307ko.b.getClass();
            searchResultId = C562730LvQ.LIZ(context).getSearchResultId();
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", searchResultId);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker", "reportClickVideoTextSection", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }
}
