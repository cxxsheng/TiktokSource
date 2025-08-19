package com.ss.android.ugc.aweme.commercialize.anchors.feed.base;

import X.C1075290dym;
import X.C1076360e0V;
import X.C1555370qT6;
import X.C1569840qqR;
import X.C21426618mT;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.ability.AppContextAbility;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseAnchorRangeSetting;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.ChildViewInfo;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class AdFeedAnchorDelegate implements IFeedAnchorFrameworkService {
    public final int a;
    public long b;
    public long c;
    public View d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 441));

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return (C1076360e0V) this.e.getValue();
    }

    public final boolean LIZLLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.d;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ChildViewInfo.SUBDESC.getId())) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public AdFeedAnchorDelegate(int i) {
        this.a = i;
    }

    public final void LIZJ(Aweme aweme, HashMap map) {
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
        HashMap<String, String> map = new HashMap<>();
        View view = this.d;
        if (view != null) {
            int[] iArr = EnterpriseAnchorRangeSetting.LIZ;
            if (EnterpriseAnchorRangeSetting.LIZ(this.a)) {
                String strLJFF = AdFeedAnchorUtil.LJFF(this.a, view, false);
                if (strLJFF == null) {
                    strLJFF = "";
                }
                map.put("btm_id", strLJFF);
            }
        }
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        LIZJ(aweme, map);
        C1075290dym.LIZ(this.a, map, videoItemParams.getAweme(), anchorInfo);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.d = anchorView;
        C21426618mT.LIZ("锚点", "信息流锚点UI绘制成功");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.d = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIJJI(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        C1075290dym.LJFF(this.a, this.b, videoItemParams, anchorInfo);
        this.c = 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        HashMap map = new HashMap();
        boolean zLIZLLL = LIZLLL();
        map.put("click_position", AdFeedAnchorUtil.LIZ(clickView));
        if (zLIZLLL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_double_line", str);
        if (zLIZLLL) {
            map.put("double_line_time", String.valueOf(this.c));
        }
        map.put("click_time", String.valueOf(System.currentTimeMillis() - this.b));
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        LIZJ(aweme, map);
        C1075290dym.LIZ(this.a, map, videoItemParams.getAweme(), anchorInfo);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        HashMap map = new HashMap();
        AnchorAction anchorAction = anchorInfo.action;
        if (anchorAction != null && anchorAction.schemaType == 0) {
            String str3 = "";
            if (anchorAction == null || (str2 = anchorAction.schema) == null) {
                str2 = "";
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str2, "aweme://lynxview_popup", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str2, "aweme://lynxview", false, 2, null)) {
                String eventType = videoItemParams.getEventType();
                if (eventType != null) {
                    str3 = eventType;
                }
                map.put("enter_from", str3);
            }
        }
        AnchorAction anchorAction2 = anchorInfo.action;
        if (anchorAction2 != null && 1 == anchorAction2.schemaType && (str = anchorInfo.tracerInfo) != null) {
            map.put("log_extra", str);
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        this.b = System.currentTimeMillis();
        Intrinsics.checkNotNullExpressionValue(videoItemParams.getAweme(), "getAweme(...)");
        Intrinsics.checkNotNull(AppContextAbility.LIZ(), "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppContextAbility");
        if (anchorView.getVisibility() == 0) {
            Aweme aweme = videoItemParams.getAweme();
            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C1569840qqR c1569840qqRLIZ = C1555370qT6.LIZ(iAdLandPagePreloadServiceLJIILL.LJFF(awemeRawAdLIZIZ));
            if (c1569840qqRLIZ != null) {
                c1569840qqRLIZ.LJIIIIZZ("anchor_page");
            }
            C1075290dym.LJ(this.a, "anchor_ad_entrance_show", videoItemParams, anchorInfo, "anchor", "feed_anchor_ad", null);
        }
        if (LIZLLL()) {
            C1075290dym.LJI(this.a, 0L, videoItemParams, anchorInfo);
        }
        C21426618mT.LIZ("锚点", "信息流锚点展示");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(android.view.View r20, com.ss.android.ugc.aweme.feed.model.VideoItemParams r21, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r22, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r23) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.anchors.feed.base.AdFeedAnchorDelegate.LJFF(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct):boolean");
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
