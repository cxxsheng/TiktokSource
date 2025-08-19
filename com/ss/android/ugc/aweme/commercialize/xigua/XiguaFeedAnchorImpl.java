package com.ss.android.ugc.aweme.commercialize.xigua;

import X.C0Y0O;
import X.C1340550ksc;
import X.C1544500qBZ;
import X.C1570370qrI;
import X.C16B6;
import X.C1972707hK;
import X.C1IUN;
import X.C882420Ycn;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.ClickDescLayerMaskPopViewFragment;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class XiguaFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile XiguaFeedAnchorImpl b;
    public Activity a;

    public static XiguaFeedAnchorImpl LIZLLL() {
        if (b == null) {
            synchronized (XiguaFeedAnchorImpl.class) {
                if (b == null) {
                    b = new XiguaFeedAnchorImpl();
                }
            }
        }
        return b;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10004;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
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
        return LIZJ(videoItemParams, mUiModuleBusinessScene, anchorInfo, "anchor_entrance_show");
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
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZJ(videoItemParams, mUiModuleBusinessScene, anchorInfo, "anchor_entrance_click");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIIZZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Activity activity;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        Context context = anchorView.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.a = activity;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        String host;
        IAppLogDepend iAppLogDepend;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        AnchorAction anchorAction = anchorInfo.action;
        if (anchorAction != null && (str = anchorAction.schema) != null && (host = Uri.parse(str).getHost()) != null && host.equals("webcast_live_appointment") && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", eventType);
            eventMapBuilderNewBuilder.appendParam("enter_method", "official_video_feed");
            iAppLogDepend.onEventV3Map("livesdk_live_program_entrance_show", eventMapBuilderNewBuilder.builder());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        FragmentActivity fragmentActivity;
        ClickDescLayerMaskPopViewFragment clickDescLayerMaskPopViewFragment;
        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment clickDescLayerMaskPopViewFragment2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Aweme aweme = videoItemParams.getAweme();
        if (this.a != null && aweme != null) {
            IAnchorsService iAnchorsServiceLIZ = AnchorsServiceImpl.LIZ();
            if (iAnchorsServiceLIZ != null) {
                iAnchorsServiceLIZ.setOtherAnchorIsPlaying();
            }
            C1340550ksc c1340550ksc = C1340550ksc.LIZ;
            AnchorAction anchorAction = anchorInfo.action;
            String str = null;
            if (anchorAction != null) {
                str = anchorAction.schema;
            }
            c1340550ksc.getClass();
            if (C1340550ksc.LJI(str)) {
                new C1570370qrI().LJJIIZI(this.a, aweme, videoItemParams, "click_from_anchor");
                try {
                    if (mUiModuleBusinessScene == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                        Activity activity = this.a;
                        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment.class.getCanonicalName());
                            if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment) && (clickDescLayerMaskPopViewFragment2 = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment) fragmentFindFragmentByTag) != null && !clickDescLayerMaskPopViewFragment2.isDetached() && clickDescLayerMaskPopViewFragment2.isAdded()) {
                                ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
                            }
                            Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(ClickDescLayerMaskPopViewFragment.class.getCanonicalName());
                            if (fragmentFindFragmentByTag2 != null && (fragmentFindFragmentByTag2 instanceof ClickDescLayerMaskPopViewFragment) && (clickDescLayerMaskPopViewFragment = (ClickDescLayerMaskPopViewFragment) fragmentFindFragmentByTag2) != null && !clickDescLayerMaskPopViewFragment.isDetached() && clickDescLayerMaskPopViewFragment.isAdded()) {
                                ((ClickDescLayerMaskPopViewFragment) fragmentFindFragmentByTag2).dismissAllowingStateLoss();
                                return true;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.xi.xig1", "oanccl", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final HashMap LIZJ(VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) throws JSONException {
        Integer numValueOf;
        String authorUid;
        String requestId;
        String aid;
        String str2;
        String str3;
        String str4;
        String str5;
        Uri uri;
        String queryParameter;
        Uri uri2;
        String path;
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        final HashMap map = new HashMap();
        map.put("enter_method", "click_label");
        map.put("enter_from", eventType);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        map.put("aweme_type", String.valueOf(numValueOf));
        String str6 = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        map.put("author_id", authorUid);
        String str7 = commonAnchorBasicInfoStruct.id;
        if (str7 == null) {
            str7 = "";
        }
        map.put("anchor_id", str7);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        map.put("log_pb", c882420Ycn.LIZIZ(requestId));
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        map.put("group_id", aid);
        JSONObject jSONObject = new JSONObject();
        AnchorAction anchorAction = commonAnchorBasicInfoStruct.action;
        if (anchorAction != null) {
            str2 = anchorAction.schema;
        } else {
            str2 = null;
        }
        jSONObject.put("value", str2);
        map.put("related_component", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.desc;
        if (anchorTextInfo == null || (str3 = anchorTextInfo.content) == null) {
            str3 = "";
        }
        map.put("sub_page_title", str3);
        AnchorAction anchorAction2 = commonAnchorBasicInfoStruct.action;
        if (anchorAction2 == null || (str5 = anchorAction2.schema) == null || (uri = Uri.parse(str5)) == null || (queryParameter = uri.getQueryParameter("url")) == null || (uri2 = Uri.parse(queryParameter)) == null || (path = uri2.getPath()) == null) {
            str4 = "";
        } else if (StringsKt__StringsJVMKt.endsWith$default(path, "mvideo.html", false, 2, null)) {
            str4 = "mvideo";
        } else if (StringsKt__StringsJVMKt.endsWith$default(path, "lvideo.html", false, 2, null)) {
            str4 = "lvideo";
        } else if (StringsKt__StringsJVMKt.endsWith$default(path, "author.html", false, 2, null)) {
            str4 = "author";
        } else if (StringsKt__StringsJVMKt.endsWith$default(path, "theme.html", false, 2, null)) {
            str4 = "theme";
        } else if (StringsKt__StringsJVMKt.endsWith$default(path, "default.html", false, 2, null)) {
            str4 = LiveAudienceAvatarConfig.DEFAULT;
        } else {
            str4 = "other";
        }
        map.put("sub_page_type", str4);
        AnchorsServiceImpl.LIZ().appendAnchorParams(new C16B6(qUIModuleBusinessScene, null), new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.xigua.XiguaFeedAnchorImpl$appendAnchorParams$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str8, String str9) {
                String k = str8;
                String v = str9;
                Intrinsics.checkNotNullParameter(k, "k");
                Intrinsics.checkNotNullParameter(v, "v");
                map.put(k, v);
                return Unit.INSTANCE;
            }
        });
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                map.put("cid", awemeRawAdLIZIZ.getCreativeIdStr());
                String logExtra = awemeRawAdLIZIZ.getLogExtra();
                if (logExtra != null) {
                    str6 = logExtra;
                }
                map.put("log_extra", str6);
            }
            if (aweme.isAwemeFromXiGua()) {
                C0Y0O c0y0oF = C1IUN.LIZJ.F();
                Activity activity = this.a;
                ParamsBundle paramsBundle = new ParamsBundle();
                paramsBundle.put((Class<Class>) Aweme.class, (Class) aweme);
                Map<String, String> mapLIZIZ = c0y0oF.LIZIZ(activity, str, paramsBundle);
                if (mapLIZIZ != null) {
                    for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
                map.put("enter_method", "click_label");
            }
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
