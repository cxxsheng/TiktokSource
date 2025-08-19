package com.ss.android.ugc.aweme.minigame_impl.merge.anchor;

import X.C1025120cfr;
import X.C1033390ctC;
import X.C1328480kZ9;
import X.C19KT;
import X.C1IUN;
import X.C788130Up6;
import X.C946520ad5;
import X.InterfaceC1678570tfo;
import X.InterfaceC1682730tmW;
import X.InterfaceC21562519Ka;
import X.InterfaceC21639419fh;
import X.InterfaceC878110YQc;
import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.service.AdFeedAnchorEventServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniGameFeedsAnchorImpl implements IFeedAnchorFrameworkService, InterfaceC21639419fh {
    public static volatile MiniGameFeedsAnchorImpl d;
    public boolean a;
    public long b;
    public long c;

    public static MiniGameFeedsAnchorImpl LJIJ() {
        if (d == null) {
            synchronized (MiniGameFeedsAnchorImpl.class) {
                if (d == null) {
                    d = new MiniGameFeedsAnchorImpl();
                }
            }
        }
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 14;
    }

    @Override // X.InterfaceC21639419fh
    public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return this;
    }

    public final String LJIL(VideoItemParams videoItemParams) {
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNull(eventType);
        if (eventType.length() <= 0) {
            return "video_page";
        }
        return eventType;
    }

    public final boolean LJJIII(VideoItemParams videoItemParams) {
        InterfaceC21562519Ka interfaceC21562519Ka;
        C1033390ctC c1033390ctCLLLIIII;
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr == null || (interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class)) == null || (c1033390ctCLLLIIII = interfaceC21562519Ka.LLLIIII()) == null) {
            return false;
        }
        return c1033390ctCLLLIIII.LIZ;
    }

    public static boolean LJJIIJ(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String str = commonAnchorBasicInfoStruct.tracerInfo;
        if (str != null) {
            try {
                if (new JSONObject(str).optInt("animation_title_type", 2) != 1) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.an.min45", "isfri1ancty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return false;
    }

    public static C19KT LJJI(CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        Object objCreateFailure;
        String strOptString;
        String str = commonAnchorBasicInfoStruct.extra;
        if (str != null) {
            try {
                strOptString = new JSONObject(str).optString(MiPushMessage.KEY_EXTRA);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.an.min45", "gmigaancexi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!TextUtils.isEmpty(strOptString)) {
                Gson gson = new Gson();
                Intrinsics.checkNotNull(strOptString);
                Object objFromJson = gson.fromJson(strOptString, C19KT.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (C19KT) objFromJson;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1865boximpl(objCreateFailure);
            return null;
        }
        return null;
    }

    public final void LJJIIJZLJL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LIZIZ(14, this.c, videoItemParams, commonAnchorBasicInfoStruct);
        }
    }

    public static Map LJJII(Activity activity, Aweme aweme) {
        C1IUN c1iun = C1IUN.LIZJ;
        InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = c1iun.LLZZJLIL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strE = c1iun.E();
        if (strE != null) {
            linkedHashMap.put("search_keyword", strE);
        }
        JSONObject jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(activity, aweme);
        if (jSONObjectLIZLLL == null) {
            return linkedHashMap;
        }
        linkedHashMap.put("search_id", jSONObjectLIZLLL.optString("search_id", ""));
        linkedHashMap.put("search_result_id", jSONObjectLIZLLL.optString("search_result_id", ""));
        return linkedHashMap;
    }

    public final void LJIILL(Aweme aweme, HashMap map) {
        String starAtlasLogExtra;
        String strValueOf = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(aweme));
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo != null) {
            starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra();
        } else {
            starAtlasLogExtra = null;
        }
        map.put("is_from_ad", strValueOf);
        String aid = aweme.getAid();
        if (aid != null) {
            map.put("aweme_id", aid);
        }
        if (starAtlasLogExtra != null) {
            map.put("star_atlas_log_extra", starAtlasLogExtra);
        }
    }

    public final String LJJIFFI(Aweme aweme, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String name;
        MicroAppInfo microAppInfo;
        if (aweme != null && (microAppInfo = aweme.getMicroAppInfo()) != null) {
            name = microAppInfo.getName();
        } else {
            name = null;
        }
        String str = commonAnchorBasicInfoStruct.extra;
        if (str != null) {
            JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str);
            if (jSONObjectOrNull == null) {
                jSONObjectOrNull = new JSONObject();
            }
            String strOptString = jSONObjectOrNull.optString("original_name");
            if (!TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
        }
        return name;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r17, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r18) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct):java.util.HashMap");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        HashMap<String, String> mapLJIIIIZZ = LJIIIIZZ(videoItemParams, anchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        LJIILL(aweme, mapLJIIIIZZ);
        return mapLJIIIIZZ;
    }

    public final String LJJ(Aweme aweme, VideoItemParams videoItemParams, String str) {
        Fragment fragment;
        Integer numValueOf;
        if (Intrinsics.areEqual(str, "homepage_square") && (fragment = videoItemParams.fragment) != null && fragment.isAdded()) {
            C788130Up6.LIZ.getClass();
            InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1678570tfo.class, fragment);
            if (interfaceC1682730tmW != null && (numValueOf = Integer.valueOf(interfaceC1682730tmW.q11(aweme))) != null && numValueOf.intValue() == 0) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "0";
    }

    public final void LJJIIZ(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        String strLIZIZ;
        String strLIZ;
        String str;
        String str2;
        long j;
        boolean zLJJIIJ = LJJIIJ(commonAnchorBasicInfoStruct);
        String str3 = ProfileManager.VERSION;
        String str4 = null;
        if (zLJJIIJ) {
            EventMapBuilder eventMapBuilderLJIJJLI = LJIJJLI(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
            AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.subDesc;
            if (anchorTextInfo != null) {
                str4 = anchorTextInfo.content;
            }
            if (TextUtils.isEmpty(str4)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderLJIJJLI.appendParam("is_friend_info", str2);
            if (!LJJIII(videoItemParams)) {
                str3 = "0";
            }
            eventMapBuilderLJIJJLI.appendParam("is_friend_info_show", str3);
            AnchorAnimation anchorAnimation = commonAnchorBasicInfoStruct.animation;
            if (anchorAnimation != null) {
                j = anchorAnimation.delay;
            } else {
                j = 0;
            }
            eventMapBuilderLJIJJLI.appendParam("friend_info_show_time", j / 1000);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_friend_info_show_result", eventMapBuilderLJIJJLI.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl", "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl", "reportFriendInfoShow", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Lcom/ss/ugc/aweme/CommonAnchorBasicInfoStruct;Lcom/ss/android/ugc/aweme/feed/quick/uimodule/QUIModuleBusinessScene;)V", "0");
            return;
        }
        C19KT c19ktLJJI = LJJI(commonAnchorBasicInfoStruct);
        EventMapBuilder eventMapBuilderLJIJJLI2 = LJIJJLI(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        if (c19ktLJJI != null) {
            strLIZIZ = c19ktLJJI.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderLJIJJLI2.appendParam("user_type", strLIZIZ);
        if (c19ktLJJI != null) {
            strLIZ = c19ktLJJI.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderLJIJJLI2.appendParam("is_double_info", strLIZ);
        if (!LJJIII(videoItemParams)) {
            str3 = "0";
        }
        eventMapBuilderLJIJJLI2.appendParam("is_double_info_show", str3);
        if (!LJJIII(videoItemParams)) {
            AnchorTextInfo anchorTextInfo2 = commonAnchorBasicInfoStruct.subDesc;
            if (anchorTextInfo2 != null) {
                str4 = anchorTextInfo2.content;
            }
            if (TextUtils.isEmpty(str4)) {
                str = "network";
            } else {
                str = "play_time_limit";
            }
            eventMapBuilderLJIJJLI2.appendParam("fail_reason", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_double_info_show_result", eventMapBuilderLJIJJLI2.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl", "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl", "reportGameInfoShow", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Lcom/ss/ugc/aweme/CommonAnchorBasicInfoStruct;Lcom/ss/android/ugc/aweme/feed/quick/uimodule/QUIModuleBusinessScene;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.app.event.EventMapBuilder LJIJJLI(com.ss.android.ugc.aweme.feed.model.VideoItemParams r10, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r11, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r12) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl.LJIJJLI(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJFF(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // X.InterfaceC21639419fh
    public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.a = true;
        this.c = SystemClock.elapsedRealtime() - this.b;
        LJJIIZ(videoItemParams, anchorInfo, mUiModuleBusinessScene);
        LJJIIJZLJL(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        if (!this.a) {
            LJJIIZ(videoItemParams, anchorInfo, mUiModuleBusinessScene);
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LIZLLL(14, this.b, videoItemParams, anchorInfo);
        }
        this.b = 0L;
        this.c = 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        HashMap<String, String> mapLJIIIIZZ = LJIIIIZZ(videoItemParams, anchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        LJIILL(aweme, mapLJIIIIZZ);
        return mapLJIIIIZZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r7, com.ss.android.ugc.aweme.feed.model.VideoItemParams r8, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r9, boolean r10) {
        /*
            r6 = this;
            boolean r2 = LJJIIJ(r9)
            java.lang.String r3 = "1"
            r4 = 0
            java.lang.String r5 = "0"
            if (r2 == 0) goto L5c
            com.ss.ugc.aweme.AnchorTextInfo r0 = r9.subDesc
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.content
        L11:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5c
            r1 = r3
        L18:
            java.lang.String r0 = "is_friend_info"
            r7.appendParam(r0, r1)
            if (r10 != 0) goto L2d
            if (r2 == 0) goto L58
            boolean r0 = r6.LJJIII(r8)
            if (r0 == 0) goto L58
            r1 = r3
        L28:
            java.lang.String r0 = "is_friend_info_show"
            r7.appendParam(r0, r1)
        L2d:
            X.19KT r2 = LJJI(r9)
            if (r2 == 0) goto L56
            java.lang.String r1 = r2.LIZIZ()
        L37:
            java.lang.String r0 = "user_type"
            r7.appendParam(r0, r1)
            if (r2 == 0) goto L42
            java.lang.String r4 = r2.LIZ()
        L42:
            java.lang.String r0 = "is_double_info"
            r7.appendParam(r0, r4)
            if (r10 != 0) goto L55
            boolean r0 = r6.LJJIII(r8)
            if (r0 != 0) goto L50
            r3 = r5
        L50:
            java.lang.String r0 = "is_double_info_show"
            r7.appendParam(r0, r3)
        L55:
            return
        L56:
            r1 = r4
            goto L37
        L58:
            r1 = r5
            goto L28
        L5a:
            r0 = r4
            goto L11
        L5c:
            r1 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl.LJIIIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        InterfaceC21562519Ka interfaceC21562519Ka;
        AnchorTextInfo anchorTextInfoLLL;
        String str;
        IMiniAppService service;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        AnchorAction anchorAction = anchorInfo.action;
        if (anchorAction != null && (str = anchorAction.schema) != null && (service = MiniAppServiceProxy.inst().getService()) != null) {
            service.preloadMiniApp(str);
        }
        this.a = false;
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null && (interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class)) != null && (anchorTextInfoLLL = interfaceC21562519Ka.LLL()) != null && TextUtils.isEmpty(anchorTextInfoLLL.content)) {
            anchorTextInfoLLL.content = "视频同款，点击即玩";
            InterfaceC21562519Ka interfaceC21562519Ka2 = (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class);
            if (interfaceC21562519Ka2 != null) {
                interfaceC21562519Ka2.LJLIIL(anchorTextInfoLLL, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.b = SystemClock.elapsedRealtime();
        Aweme aweme = videoItemParams.getAweme();
        EventMapBuilder eventMapBuilderLJIJJLI = LJIJJLI(videoItemParams, anchorInfo, mUiModuleBusinessScene);
        LJIIIZ(eventMapBuilderLJIJJLI, videoItemParams, anchorInfo, true);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderLJIJJLI.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl", "com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl", "reportMpShow", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Lcom/ss/ugc/aweme/CommonAnchorBasicInfoStruct;Lcom/ss/android/ugc/aweme/feed/quick/uimodule/QUIModuleBusinessScene;)V", "0");
        if (aweme != null && aweme.isAd()) {
            AdFeedAnchorEventServiceImpl.LJFF().LIZ(14, videoItemParams, anchorInfo, "feed_anchor_mg");
        }
        if (LJJIII(videoItemParams)) {
            this.c = SystemClock.elapsedRealtime() - this.b;
            LJJIIJZLJL(videoItemParams, anchorInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e2  */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(android.view.View r19, com.ss.android.ugc.aweme.feed.model.VideoItemParams r20, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r21, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r22, final java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame_impl.merge.anchor.MiniGameFeedsAnchorImpl.LJ(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, java.lang.String):boolean");
    }
}
