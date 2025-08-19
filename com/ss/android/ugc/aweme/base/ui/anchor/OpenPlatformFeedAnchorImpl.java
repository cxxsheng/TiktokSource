package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1325400kUB;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorSchemaType;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.opensdk.OpenSDKUtils;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS10S1500000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class OpenPlatformFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile OpenPlatformFeedAnchorImpl a;

    public static OpenPlatformFeedAnchorImpl LIZLLL() {
        if (a == null) {
            synchronized (OpenPlatformFeedAnchorImpl.class) {
                if (a == null) {
                    a = new OpenPlatformFeedAnchorImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 15;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    public static Bundle LIZJ(VideoItemParams videoItemParams) {
        long id;
        String authorUid;
        AnchorInfo anchorInfo;
        String logExtra;
        Music music;
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        Bundle bundle = new Bundle();
        if (aweme != null && (music = aweme.getMusic()) != null) {
            id = music.getId();
        } else {
            id = 0;
        }
        bundle.putLong("music_id", id);
        bundle.putString("enter_from", "mv_anchor_page");
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        bundle.putString("author_id", authorUid);
        if (eventType == null) {
            eventType = "";
        }
        bundle.putString("diversion_enter_from", eventType);
        bundle.putString("from_entrance", "anchor");
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null) {
            str = logExtra;
        }
        bundle.putString("outer_anchor_info_log_extra", str);
        return bundle;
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
        return LJIIIIZZ(videoItemParams, mUiModuleBusinessScene, anchorInfo, "anchor_entrance_show");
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
        return LJIIIIZZ(videoItemParams, mUiModuleBusinessScene, anchorInfo, "anchor_entrance_click");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[PHI: r7
      0x0036: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:18:0x0034, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r8, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r9, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r10, java.lang.String r11) {
        /*
            org.json.JSONObject r1 = r8.LJJIJIIJIL()
            java.lang.String r0 = "request_id"
            java.lang.String r0 = r1.optString(r0)
            java.lang.String r6 = ""
            if (r0 != 0) goto Lf
            r0 = r6
        Lf:
            com.ss.android.ugc.aweme.feed.model.LogPbBean r1 = new com.ss.android.ugc.aweme.feed.model.LogPbBean
            r1.<init>()
            r1.setImprId(r0)
            java.lang.String r5 = r10.id
            if (r5 != 0) goto L1c
            r5 = r6
        L1c:
            java.lang.String r0 = r10.extra
            if (r0 != 0) goto L21
            r0 = r6
        L21:
            com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra r3 = com.ss.android.ugc.aweme.opensdk.OpenSDKUtils.LIZJ(r0)
            if (r3 == 0) goto L33
            com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra$ShareInfo r0 = r3.getShareInfo()
            if (r0 == 0) goto L33
            java.lang.String r7 = r0.getStyleId()
            if (r7 != 0) goto L36
        L33:
            r7 = r6
            if (r3 == 0) goto L43
        L36:
            com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra$ShareInfo r0 = r3.getShareInfo()
            if (r0 == 0) goto L43
            java.lang.String r0 = r0.getShareId()
            if (r0 == 0) goto L43
            r6 = r0
        L43:
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r8.getAweme()
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            X.0Ycn r0 = X.C1972707hK.LIZ
            java.lang.String r1 = r0.LIZ(r1)
            java.lang.String r0 = "log_pb"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "anchor_type"
            java.lang.String r0 = "third_party"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "client_key"
            r2.appendParam(r0, r5)
            java.lang.String r0 = "style_id"
            r2.appendParam(r0, r7)
            java.lang.String r0 = "share_id"
            r2.appendParam(r0, r6)
            java.lang.String r1 = "log_extra"
            java.lang.String r0 = r10.tracerInfo
            r2.appendParam(r1, r0)
            X.16B6 r1 = new X.16B6
            r0 = 0
            r1.<init>(r9, r0)
            X.C1031790cqc.LIZ(r2, r1)
            X.C1325400kUB.LIZ(r2, r3)
            java.lang.String r0 = r10.tracerInfo
            X.C1325400kUB.LJIILJJIL(r2, r3, r0)
            X.C1325400kUB.LJIILIIL(r2, r3)
            X.C1325400kUB.LJIILL(r2, r3)
            java.lang.String r0 = r10.extra
            java.util.HashMap r0 = X.C493801pN.LIZ(r5, r0)
            r2.appendParam(r0)
            X.C1325400kUB.LIZIZ(r2, r3, r4)
            java.lang.String r0 = "anchor_entrance_click"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto Lae
            if (r3 == 0) goto Lae
            boolean r1 = X.C1325400kUB.LJIIJJI(r3)
            r0 = 1
            if (r1 != r0) goto Lae
            X.0dm8 r0 = X.C21621719cq.LJIIIZ(r8)
            com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt.LIZJ(r2, r11, r0)
        Lae:
            java.util.Map r1 = r2.builder()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r0.putAll(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedAnchorImpl.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, java.lang.String):java.util.HashMap");
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo2;
        String schema;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        AnchorAction anchorAction = anchorInfo.action;
        if (anchorAction != null && anchorAction.schemaType == AnchorSchemaType.DetailPageTemplate.getValue()) {
            return false;
        }
        String str = anchorInfo.extra;
        if (str == null) {
            str = "";
        }
        OpenPlatformAnchorExtra openPlatformAnchorExtraLIZJ = OpenSDKUtils.LIZJ(str);
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        Context context = anchorView.getContext();
        if (openPlatformAnchorExtraLIZJ != null && (anchorInfo2 = openPlatformAnchorExtraLIZJ.getAnchorInfo()) != null && (schema = anchorInfo2.getSchema()) != null && schema.length() != 0 && schema != null) {
            if (openPlatformAnchorExtraLIZJ != null && C1325400kUB.LJIIJ(openPlatformAnchorExtraLIZJ)) {
                Intrinsics.checkNotNull(context);
                C1325400kUB.LJIIIIZZ(openPlatformAnchorExtraLIZJ, context, schema, aweme, eventType, new ALambdaS10S1500000_28(context, this, videoItemParams, schema, openPlatformAnchorExtraLIZJ, aweme, 0));
            } else {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
                smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
                smartRouteBuildRoute.withParam(LIZJ(videoItemParams));
                smartRouteBuildRoute.open();
                return true;
            }
        } else if (aweme != null) {
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNullParameter(context, "context");
            OpenSDKUtils.LIZIZ(context, aweme, Integer.valueOf(anchorInfo.type), anchorInfo.extra, eventType);
            return true;
        }
        return true;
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
