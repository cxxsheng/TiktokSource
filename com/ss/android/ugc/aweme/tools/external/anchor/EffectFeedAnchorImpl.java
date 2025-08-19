package com.ss.android.ugc.aweme.tools.external.anchor;

import X.C1007470cDO;
import X.C1025120cfr;
import X.C1326250kVY;
import X.C1328480kZ9;
import X.C1972707hK;
import X.C21621719cq;
import X.C460350Hug;
import X.C946520ad5;
import X.InterfaceC21562519Ka;
import X.InterfaceC21639419fh;
import X.InterfaceC878110YQc;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS152S1200000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class EffectFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile EffectFeedAnchorImpl a;

    public static EffectFeedAnchorImpl LIZJ() {
        if (a == null) {
            synchronized (EffectFeedAnchorImpl.class) {
                if (a == null) {
                    a = new EffectFeedAnchorImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 1002;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    public final String LIZLLL(VideoItemParams videoItemParams) {
        String strOptString;
        JSONObject jSONObjectLIZLLL;
        String strOptString2;
        JSONObject jSONObjectLJJIJIIJIL = videoItemParams.LJJIJIIJIL();
        if (jSONObjectLJJIJIIJIL == null || (strOptString = jSONObjectLJJIJIIJIL.optString("request_id")) == null) {
            strOptString = "";
        }
        if (Intrinsics.areEqual(strOptString, "") && (jSONObjectLIZLLL = ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZJLIL().LIZLLL(videoItemParams.fragment.getActivity(), videoItemParams.getAweme())) != null && (strOptString2 = jSONObjectLIZLLL.optString("log_pb")) != null) {
            return strOptString2;
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        String strLIZ = C1972707hK.LIZ.LIZ(logPbBean);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "formatLogPb(...)");
        return strLIZ;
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
        return LJIIIIZZ(videoItemParams, anchorInfo, "anchor_entrance_show");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0369 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r23, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 987
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.anchor.EffectFeedAnchorImpl.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, java.lang.String):java.util.HashMap");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIJJI(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    @Deprecated(message = "推荐使用 onPageSelect with 4 params")
    public final void LJIJI(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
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

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Map<String, String> map;
        C1007470cDO c1007470cDOE;
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        if (!Intrinsics.areEqual("general_search", videoItemParams.getEventType())) {
            C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            InterfaceC21562519Ka interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(feedItemFragment).getAbility(InterfaceC21562519Ka.class);
            if (interfaceC21562519Ka != null && (c1007470cDOE = interfaceC21562519Ka.e()) != null) {
                c1007470cDOE.LIZ(0, "is_hint");
                Application application = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                if (!C460350Hug.LIZ(application) && !PadCommonServiceImpl.LIZJ().isPad()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                c1007470cDOE.LJFF("is_half_screen", str);
                c1007470cDOE.LJ(LJIIIIZZ(videoItemParams, anchorInfo, "enter_prop_detail"));
                map = c1007470cDOE.LIZ;
            } else {
                map = null;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_prop_detail", map, "com.ss.android.ugc.aweme.tools.external.anchor.EffectFeedAnchorImpl", "com.ss.android.ugc.aweme.tools.external.anchor.EffectFeedAnchorImpl", "appendClickEventParams", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Lcom/ss/ugc/aweme/CommonAnchorBasicInfoStruct;Landroid/view/View;Lcom/ss/android/ugc/aweme/feed/quick/uimodule/QUIModuleBusinessScene;)Ljava/util/HashMap;", "0");
        }
        HashMap mapLJIIIIZZ = LJIIIIZZ(videoItemParams, anchorInfo, "anchor_entrance_click");
        CommonUtilsKt.LIZJ(mapLJIIIIZZ, "anchor_entrance_click", C21621719cq.LJIIIZ(videoItemParams));
        return mapLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo, String str) {
        boolean z;
        String str2;
        String str3;
        FragmentActivity activity;
        FragmentActivity activity2;
        Intent intent;
        Bundle extras;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            ToolsDetailRouteService toolsDetailRouteServiceLJI = ToolsDetailRouteServiceImpl.LJI();
            Context context = anchorView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Bundle bundle = new Bundle();
            if (mUiModuleBusinessScene == QUIModuleBusinessScene.FEED) {
                z = true;
            } else {
                z = false;
            }
            AnchorTextInfo anchorTextInfo = anchorInfo.title;
            String str4 = "";
            if (anchorTextInfo == null || (str2 = anchorTextInfo.content) == null) {
                str2 = "";
            }
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            bundle.putString("is_feed_video_anchor", str3);
            bundle.putString("previous_page", videoItemParams.getEventType());
            bundle.putString("shoot_previous_page", videoItemParams.getEventType());
            bundle.putString("from_anchor", ProfileManager.VERSION);
            Fragment fragment = videoItemParams.fragment;
            if (fragment != null && (activity2 = fragment.getActivity()) != null && (intent = activity2.getIntent()) != null && (extras = intent.getExtras()) != null) {
                String string = extras.getString("activity_video_type");
                if (string != null) {
                    bundle.putString("activity_video_type", string);
                }
                String string2 = extras.getString("activity_extra_json");
                if (string2 != null) {
                    bundle.putString("activity_extra_json", string2);
                }
                String string3 = extras.getString("activity_mob_json");
                if (string3 != null) {
                    bundle.putString("activity_mob_json", string3);
                }
            }
            C1326250kVY.LJ(bundle, videoItemParams.getEventType(), new JSONObject());
            if (Intrinsics.areEqual("general_search", videoItemParams.getEventType())) {
                InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZJLIL();
                Fragment fragment2 = videoItemParams.fragment;
                if (fragment2 != null) {
                    activity = fragment2.getActivity();
                } else {
                    activity = null;
                }
                JSONObject jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(activity, videoItemParams.getAweme());
                if (jSONObjectLIZLLL != null) {
                    bundle.putString("prop_search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
                }
                if (videoItemParams.getEventType() != null) {
                    bundle.putString("enter_from", videoItemParams.getEventType());
                }
            }
            bundle.putString("from_group_id", aweme.getFromGroupId());
            bundle.putLong("enter_timestamp", System.currentTimeMillis());
            String str5 = anchorInfo.id;
            if (str5 != null) {
                str4 = str5;
            }
            bundle.putString("from_anchor_prop_id", str4);
            bundle.putString("anchor_title", str2);
            String strLJIIIIZZ = C21621719cq.LJIIIIZZ(videoItemParams);
            if (strLJIIIIZZ != null) {
                bundle.putSerializable("follow_shot_detail_param", new FollowShotDetailParam(strLJIIIIZZ));
            }
            toolsDetailRouteServiceLJI.LIZIZ(context, aweme, bundle, LIZLLL(videoItemParams), null, new ALambdaS152S1200000_24(this, videoItemParams, str, 1));
        }
        return true;
    }
}
