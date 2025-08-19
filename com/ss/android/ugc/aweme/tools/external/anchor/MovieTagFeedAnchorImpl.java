package com.ss.android.ugc.aweme.tools.external.anchor;

import X.C1326250kVY;
import X.C1338760kpj;
import X.C1339690krE;
import X.C1340490ksW;
import X.C1340510ksY;
import X.C1972707hK;
import X.C21621719cq;
import X.C433190Gry;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import X.InterfaceC878110YQc;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.template.IImuseTemplateService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.anchor.MovieTagFeedAnchorImpl;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS152S1200000_24;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MovieTagFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile MovieTagFeedAnchorImpl a;

    public static MovieTagFeedAnchorImpl LIZJ() {
        if (a == null) {
            synchronized (MovieTagFeedAnchorImpl.class) {
                if (a == null) {
                    a = new MovieTagFeedAnchorImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 1003;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    public final String LJIIIIZZ(VideoItemParams videoItemParams) {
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

    public static C1340510ksY LIZLLL(VideoItemParams videoItemParams) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str;
        String str2;
        Boolean boolValueOf;
        MvInfo mvInfo;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (str = commonAnchorBasicInfoStruct.extra) != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("mv_type");
                CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                if (commonAnchorStruct2 == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) == null || (str2 = commonAnchorBasicInfoStruct2.id) == null) {
                    str2 = "";
                }
                C1339690krE c1339690krE = C1339690krE.LIZ;
                int awemeType = aweme.getAwemeType();
                List<MvInfo> list = aweme.mvInfo;
                if (list != null && (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    boolValueOf = Boolean.valueOf(mvInfo.isImageTemplate);
                } else {
                    boolValueOf = null;
                }
                int i = aweme.isDynamicTemplate;
                c1339690krE.getClass();
                String strLIZJ = C1339690krE.LIZJ(iOptInt, awemeType, i, boolValueOf);
                String strOptString = new JSONObject(str).optString("loki_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return new C1340510ksY(str2, iOptInt, strLIZJ, str, strOptString, C1339690krE.LIZ(aweme));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.an.mov4", "gexi", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return new C1340510ksY(0);
    }

    public final HashMap<String, String> LJIIIZ(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C1340490ksW c1340490ksW;
        String str;
        boolean z;
        String strLIZIZ;
        String strLIZLLL;
        boolean z2;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        String str2;
        Object objCreateFailure;
        String strOptString;
        HashMap<String, String> map = new HashMap<>();
        C1340510ksY c1340510ksYLIZLLL = LIZLLL(videoItemParams);
        String str3 = c1340510ksYLIZLLL.LIZ;
        String str4 = c1340510ksYLIZLLL.LIZJ;
        String str5 = c1340510ksYLIZLLL.LJ;
        String str6 = c1340510ksYLIZLLL.LJFF;
        Aweme aweme = videoItemParams.getAweme();
        String str7 = null;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) != null && (str2 = commonAnchorBasicInfoStruct2.extra) != null) {
            try {
                strOptString = new JSONObject(str2).optString("subheading_info");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.an.mov4", "gdou1lin1i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                c1340490ksW = (C1340490ksW) GsonUtil.fromJson(strOptString, C1340490ksW.class);
            } else {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1869exceptionOrNullimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                c1340490ksW = null;
            }
        } else {
            c1340490ksW = null;
        }
        map.put("log_pb", LJIIIIZZ(videoItemParams));
        String str8 = "";
        if (str3 == null) {
            str3 = "";
        }
        map.put("mv_id", str3);
        map.put("anchor_type", "mv_page");
        if (str4 == null) {
            str4 = "";
        }
        map.put("mv_type", str4);
        map.put("mv_loki_id", str5);
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.subDesc;
        if (anchorTextInfo != null) {
            str7 = anchorTextInfo.content;
        }
        if (StringExtKt.isNotNullOrEmpty(str7)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_dual_text", str);
        if (str6 != null) {
            map.put("general_post_theme_id", str6);
        }
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        Pair<Integer, String> currentApplyTemplateInfo = ((IImuseTemplateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IImuseTemplateService.class))).getCurrentApplyTemplateInfo(videoItemParams.getAweme());
        boolean z3 = true;
        if (currentApplyTemplateInfo != null) {
            String second = currentApplyTemplateInfo.getSecond();
            if (currentApplyTemplateInfo.getFirst().intValue() == 14) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (second == null) {
                    second = "";
                }
                map.put("pic_template_list", second);
            }
        }
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null && (strLIZLLL = AwemeUtilKt.LIZLLL(aweme2)) != null) {
            map.put("mv_provider", strLIZLLL);
        }
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null && (strLIZIZ = AwemeUtilKt.LIZIZ(aweme3)) != null) {
            map.put("mv_ability", strLIZIZ);
        }
        if (c1340490ksW != null) {
            if (StringExtKt.isNotNullOrEmpty(c1340490ksW.LIZ())) {
                String strLIZ = c1340490ksW.LIZ();
                if (strLIZ != null) {
                    str8 = strLIZ;
                }
                map.put("dual_text_op_title", str8);
            }
            if (c1340490ksW.LIZIZ() >= 0) {
                map.put("dual_text_friends_cnt", String.valueOf(c1340490ksW.LIZIZ()));
            }
            if (c1340490ksW.LIZJ() >= 0) {
                map.put("dual_text_user_cnt", String.valueOf(c1340490ksW.LIZJ()));
            }
        }
        String str9 = commonAnchorBasicInfoStruct.extra;
        if (str9 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str9);
                int iOptInt = jSONObject.optInt("dual_text_topn", -1);
                int iOptInt2 = jSONObject.optInt("dual_text_user_cnt_new", -1);
                String strOptString2 = jSONObject.optString("text_type");
                CommonUtilsKt.LJIJJLI(map, "text_type", strOptString2, StringExtKt.isNotNullOrEmpty(strOptString2));
                String strValueOf = String.valueOf(iOptInt);
                if (iOptInt > 0) {
                    z = true;
                } else {
                    z = false;
                }
                CommonUtilsKt.LJIJJLI(map, "dual_text_topn", strValueOf, z);
                String strValueOf2 = String.valueOf(iOptInt2);
                if (iOptInt2 <= 0) {
                    z3 = false;
                }
                CommonUtilsKt.LJIJJLI(map, "dual_text_user_cnt_new", strValueOf2, z3);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return map;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ext.an.mov4", "getMobParam", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return map;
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
        return LJIIIZ(videoItemParams, anchorInfo);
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
    public final void LJIIJJI(VideoItemParams videoItemParams, View anchorView, QUIModuleBusinessScene mUiModuleBusinessScene, boolean z) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJII(videoItemParams, anchorView, mUiModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        HashMap<String, String> mapLJIIIZ = LJIIIZ(videoItemParams, anchorInfo);
        CommonUtilsKt.LIZJ(mapLJIIIZ, "anchor_entrance_click", C21621719cq.LJIIIZ(videoItemParams));
        return mapLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(final View anchorView, final VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo, final String str) {
        String str2;
        String str3;
        boolean z;
        String str4;
        FragmentActivity activity;
        Intent intent;
        Bundle extras;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        CommonAnchorStruct commonAnchorStruct = videoItemParams.getAweme().commonAnchor;
        FragmentActivity activity2 = null;
        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            str2 = commonAnchorBasicInfoStruct.id;
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            ToolsLogUtil.i(C433190Gry.LIZIZ, "EditEffect onAnchorClick basicInfo is null");
            return true;
        }
        C1340510ksY c1340510ksYLIZLLL = LIZLLL(videoItemParams);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c1340510ksYLIZLLL.LIZ;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = c1340510ksYLIZLLL.LIZIZ;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = c1340510ksYLIZLLL.LIZLLL;
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = c1340510ksYLIZLLL.LJ;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        final Pair<Integer, String> currentApplyTemplateInfo = ((IImuseTemplateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IImuseTemplateService.class))).getCurrentApplyTemplateInfo(videoItemParams.getAweme());
        if (currentApplyTemplateInfo != null) {
            objectRef.element = currentApplyTemplateInfo.getSecond();
        }
        AnchorTextInfo anchorTextInfo = anchorInfo.title;
        String str5 = "";
        if (anchorTextInfo == null || (str3 = anchorTextInfo.content) == null) {
            str3 = "";
        }
        boolean z2 = false;
        if (currentApplyTemplateInfo != null && currentApplyTemplateInfo.getFirst().intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (videoItemParams.getAweme() != null) {
                ToolsDetailRouteService toolsDetailRouteServiceLJI = ToolsDetailRouteServiceImpl.LJI();
                Context context = anchorView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Aweme aweme = videoItemParams.getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                Bundle bundle = new Bundle();
                if (C1338760kpj.LIZIZ(anchorView) != null) {
                    z2 = true;
                }
                if (z2) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                bundle.putString("is_feed_video_anchor", str4);
                bundle.putString("previous_page", videoItemParams.getEventType());
                bundle.putString("shoot_previous_page", videoItemParams.getEventType());
                bundle.putString("from_anchor", ProfileManager.VERSION);
                Fragment fragment = videoItemParams.fragment;
                if (fragment != null && (activity = fragment.getActivity()) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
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
                        activity2 = fragment2.getActivity();
                    }
                    JSONObject jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(activity2, videoItemParams.getAweme());
                    if (jSONObjectLIZLLL != null) {
                        bundle.putString("prop_search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
                    }
                    if (videoItemParams.getEventType() != null) {
                        bundle.putString("enter_from", videoItemParams.getEventType());
                    }
                }
                String aid = videoItemParams.getAweme().getAid();
                if (aid != null) {
                    str5 = aid;
                }
                bundle.putString("from_group_id", str5);
                bundle.putLong("enter_timestamp", System.currentTimeMillis());
                bundle.putString("anchor_title", str3);
                String strLJIIIIZZ = C21621719cq.LJIIIIZZ(videoItemParams);
                if (strLJIIIIZZ != null) {
                    bundle.putSerializable("follow_shot_detail_param", new FollowShotDetailParam(strLJIIIIZZ));
                }
                toolsDetailRouteServiceLJI.LIZIZ(context, aweme, bundle, LJIIIIZZ(videoItemParams), null, new ALambdaS152S1200000_24(this, videoItemParams, str, 2));
            }
            return true;
        }
        final String str6 = str3;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.external.anchor.MovieTagFeedAnchorImpl$onAnchorClick$jumpCutSame$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z3;
                String strLIZLLL;
                String strLIZIZ;
                Long lValueOf;
                String str7;
                Integer numValueOf;
                Long lValueOf2;
                String str8;
                boolean z4;
                List<MvInfo> list;
                MvInfo mvInfo;
                UnifiedMusicGroupStruct unifiedMusicGroupStruct;
                Music music;
                boolean z5 = true;
                int i = 0;
                if (C1338760kpj.LIZIZ(anchorView) != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                Aweme aweme2 = videoItemParams.getAweme();
                String aid2 = null;
                if (aweme2 != null) {
                    strLIZLLL = AwemeUtilKt.LIZLLL(aweme2);
                } else {
                    strLIZLLL = null;
                }
                Aweme aweme3 = videoItemParams.getAweme();
                if (aweme3 != null) {
                    strLIZIZ = AwemeUtilKt.LIZIZ(aweme3);
                } else {
                    strLIZIZ = null;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(anchorView.getContext(), "//movie/detail");
                smartRouteBuildRoute.withParam("mv_id", objectRef.element);
                smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
                smartRouteBuildRoute.withParam("enter_method", "click_anchor");
                Aweme aweme4 = videoItemParams.getAweme();
                if (aweme4 != null && (music = aweme4.getMusic()) != null) {
                    lValueOf = Long.valueOf(music.getId());
                } else {
                    lValueOf = null;
                }
                smartRouteBuildRoute.withParam("music_id", lValueOf);
                Aweme aweme5 = videoItemParams.getAweme();
                if (aweme5 != null) {
                    str7 = aweme5.dynamicTemplateTransitionPath;
                } else {
                    str7 = null;
                }
                smartRouteBuildRoute.withParam("template_transition_path", str7);
                Aweme aweme6 = videoItemParams.getAweme();
                if (aweme6 != null) {
                    numValueOf = Integer.valueOf(aweme6.isDynamicTemplate);
                } else {
                    numValueOf = null;
                }
                smartRouteBuildRoute.withParam("is_dynamic_template", numValueOf);
                Aweme aweme7 = videoItemParams.getAweme();
                if (aweme7 != null && (unifiedMusicGroupStruct = aweme7.unifiedMusicGroup) != null) {
                    lValueOf2 = Long.valueOf(unifiedMusicGroupStruct.ugId);
                } else {
                    lValueOf2 = null;
                }
                smartRouteBuildRoute.withParam("ug_id", lValueOf2);
                Aweme aweme8 = videoItemParams.getAweme();
                if (aweme8 != null) {
                    aid2 = aweme8.getAid();
                }
                String str9 = "";
                if (aid2 == null) {
                    aid2 = "";
                }
                smartRouteBuildRoute.withParam("group_id", aid2);
                smartRouteBuildRoute.withParam("type", intRef.element);
                smartRouteBuildRoute.withParam("mv_type", intRef.element);
                smartRouteBuildRoute.withParam("new_selected_type", "click_cover");
                smartRouteBuildRoute.withParam("mv_source", "page_anchor");
                smartRouteBuildRoute.withParam("mv_loki_id", objectRef3.element);
                Pair<Integer, String> pair = currentApplyTemplateInfo;
                if (pair == null || pair.getFirst().intValue() != 14) {
                    z5 = false;
                }
                smartRouteBuildRoute.withParam("extra_is_note", z5);
                if (z3) {
                    str8 = ProfileManager.VERSION;
                } else {
                    str8 = "0";
                }
                smartRouteBuildRoute.withParam("is_feed_video_anchor", str8);
                smartRouteBuildRoute.withParam("anchor_title", str6);
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                smartRouteBuildRoute.withParam("mv_provider", strLIZLLL);
                Aweme aweme9 = videoItemParams.getAweme();
                if (aweme9 != null && (list = aweme9.mvInfo) != null && (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    z4 = mvInfo.isImageTemplate;
                } else {
                    z4 = false;
                }
                smartRouteBuildRoute.withParam("is_image_template", z4);
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                smartRouteBuildRoute.withParam("mv_ability", strLIZIZ);
                Aweme aweme10 = videoItemParams.getAweme();
                if (aweme10 != null) {
                    i = aweme10.isNewTextMode;
                }
                smartRouteBuildRoute.withParam("is_new_text_mode", i);
                String str10 = str;
                if (str10 != null) {
                    str9 = str10;
                }
                smartRouteBuildRoute.withParam("feed_anchor_delegate_id", str9);
                String strLJIIIIZZ2 = C21621719cq.LJIIIIZZ(videoItemParams);
                if (strLJIIIIZZ2 != null) {
                    smartRouteBuildRoute.withParam("follow_shot_detail_param", new FollowShotDetailParam(strLJIIIIZZ2));
                }
                final MovieTagFeedAnchorImpl movieTagFeedAnchorImpl = this;
                final VideoItemParams videoItemParams2 = videoItemParams;
                final String str11 = str;
                smartRouteBuildRoute.open(10086, new OnActivityResultCallback() { // from class: X.0csf
                    @Override // com.bytedance.router.OnActivityResultCallback
                    public final void onActivityResult(int i2, int i3, Intent intent2) {
                        String aid3;
                        MovieTagFeedAnchorImpl movieTagFeedAnchorImpl2 = movieTagFeedAnchorImpl;
                        Aweme aweme11 = videoItemParams2.getAweme();
                        if (aweme11 != null) {
                            aid3 = aweme11.getAid();
                        } else {
                            aid3 = null;
                        }
                        String str12 = str11;
                        movieTagFeedAnchorImpl2.getClass();
                        EntryName entryName = EntryName.Anchor;
                        String strValueOf = String.valueOf(1003);
                        DetailPageState detailPageState = DetailPageState.CLOSE_EVENT;
                        if (aid3 == null) {
                            aid3 = "";
                        }
                        C21642219g9.LIZIZ.LIZ(new C21642419gB(entryName, str12, strValueOf, detailPageState, aid3));
                    }
                });
                return Unit.INSTANCE;
            }
        };
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        Context context2 = anchorView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        asyncServiceAsyncSpi.withDialog(context2);
        asyncServiceAsyncSpi.execute(new ALambdaS90S0400000_12(anchorView, (View) videoItemParams, (VideoItemParams) objectRef2, (Ref.ObjectRef<String>) function0, (Function0<Unit>) 24));
        return true;
    }
}
