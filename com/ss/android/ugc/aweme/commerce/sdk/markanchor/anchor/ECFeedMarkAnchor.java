package com.ss.android.ugc.aweme.commerce.sdk.markanchor.anchor;

import X.C1028480clH;
import X.C603702Gy;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.IMarkAnchorService;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECFeedMarkAnchor implements IFeedAnchorFrameworkService {
    public static volatile ECFeedMarkAnchor b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(254));

    public static ECFeedMarkAnchor LIZJ() {
        if (b == null) {
            synchronized (ECFeedMarkAnchor.class) {
                if (b == null) {
                    b = new ECFeedMarkAnchor();
                }
            }
        }
        return b;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return AnchorBusinessType.EC_MARK_ANCHOR.getTYPE();
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZJ(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    public static void LIZLLL(String str, VideoItemParams videoItemParams, View view) {
        String str2;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null) {
            str2 = anchorAction.schema;
        } else {
            str2 = null;
        }
        C1028480clH c1028480clH = C1028480clH.LIZ;
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        Aweme aweme2 = videoItemParams.getAweme();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ecom_entrance_form", "video_cart_tag");
        String btm = BtmPointConst.FEED_MARK_ANCHOR.getBtm();
        c1028480clH.getClass();
        linkedHashMap.putAll(C1028480clH.LIZ(btm, view));
        C1028480clH.LJ(str, str2, feedParamLJJ, aweme2, linkedHashMap);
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
    public final HashMap LJIILJJIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        LIZLLL("product_entrance_show", videoItemParams, anchorView);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        AnchorAction anchorAction = anchorInfo.action;
        if (anchorAction != null) {
            str = anchorAction.schema;
        } else {
            str = null;
        }
        C1028480clH.LIZ.getClass();
        Long lLIZJ = C1028480clH.LIZJ(str);
        if (lLIZJ != null) {
            ((IMarkAnchorService) this.a.getValue()).LIZ(lLIZJ.longValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        AnchorAction anchorAction = anchorInfo.action;
        if (anchorAction != null) {
            str = anchorAction.schema;
        } else {
            str = null;
        }
        C1028480clH.LIZ.getClass();
        Long lLIZJ = C1028480clH.LIZJ(str);
        if (lLIZJ != null) {
            ((IMarkAnchorService) this.a.getValue()).LIZIZ(lLIZJ.longValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        AnchorAction anchorAction = anchorInfo.action;
        OnShowHeightChangeListener onShowHeightChangeListener = null;
        if (anchorAction != null) {
            str = anchorAction.schema;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return true;
        }
        try {
            C603702Gy c603702Gy = new C603702Gy(str);
            c603702Gy.LIZIZ.put("type", "popup");
            objCreateFailure = c603702Gy.LIZ();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.an.ECFeedMarkAnchor", "oanccl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        IMarkAnchorService iMarkAnchorService = (IMarkAnchorService) this.a.getValue();
        Context context = anchorView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        Aweme aweme = videoItemParams.getAweme();
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate;
        if (contentConsumptionViewHolderDelegate != null) {
            onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(35));
        }
        C1028480clH c1028480clH = C1028480clH.LIZ;
        String btm = BtmPointConst.FEED_MARK_ANCHOR.getBtm();
        c1028480clH.getClass();
        String strLIZIZ = C1028480clH.LIZIZ(anchorView, btm);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ecom_entrance_form", "video_cart_tag");
        iMarkAnchorService.LIZJ(context, str2, feedParamLJJ, aweme, onShowHeightChangeListener, strLIZIZ, linkedHashMap);
        LIZLLL("product_entrance_click", videoItemParams, anchorView);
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
