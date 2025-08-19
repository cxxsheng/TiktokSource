package com.ss.android.ugc.aweme.commerce.sdk.videodetail.impl;

import X.C14HE;
import X.C202511145q;
import X.C594430NDa;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commerce.sdk.videodetail.anim.ECMallProductDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.commerce.sdk.videodetail.anim.ECSearchDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.commerce.service.videodetail.IECVideoDetailService;
import com.ss.android.ugc.aweme.commerce.service.videodetail.p022enum.JumpVideoDetailTag;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailAnimConfig4ScaleCover;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECVideoDetailServiceImpl implements IECVideoDetailService {
    public static volatile ECVideoDetailServiceImpl LIZ;

    public static ECVideoDetailServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (ECVideoDetailServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECVideoDetailServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.commerce.service.videodetail.IECVideoDetailService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r23, java.lang.String r24, java.util.Map<java.lang.String, java.lang.Object> r25) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.videodetail.impl.ECVideoDetailServiceImpl.LIZIZ(android.content.Context, java.lang.String, java.util.Map):void");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.videodetail.IECVideoDetailService
    public final void LIZ(Context context, String awemeId, List<? extends Aweme> list, String url, final String jumpVideoDetailTag, Bundle bundle, View view, final Boolean bool, final IPlayerManager iPlayerManager, boolean z, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(jumpVideoDetailTag, "jumpVideoDetailTag");
        if (iPlayerManager != null && view != null && list != null && !list.isEmpty()) {
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                iPlayerManager.seek(0.0f);
            }
            Aweme aweme = list.get(0);
            VideoViewLocation videoViewLocation = new VideoViewLocation();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            videoViewLocation.x = iArr[0];
            videoViewLocation.y = iArr[1];
            videoViewLocation.width = view.getWidth();
            videoViewLocation.height = view.getHeight();
            videoViewLocation.aid = awemeId;
            videoViewLocation.token = System.currentTimeMillis();
            VideoViewLocation.aweme = aweme;
            videoViewLocation.transitionDuration = CameraPositionSearchWaitTime.DEFAULT;
            videoViewLocation.bottomSpaceHeight = C14HE.LJIJ;
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            if (bundle != null) {
                detailFeedRouterBuildRoute.withParam(bundle);
            }
            detailFeedRouterBuildRoute.animConfig(new C202511145q(videoViewLocation, iPlayerManager));
            detailFeedRouterBuildRoute.listener(new IDetailFeedListener() { // from class: X.0YIh
                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void onExit() {
                    IDetailFeedListener.DefaultImpls.onExit(this);
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void LJLIIL(Aweme aweme2) {
                    IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme2);
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void O1(DetailDataEvent detailDataEvent) {
                    IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void LJIIJ(Aweme aweme2) {
                    IPlayerManager iPlayerManagerLIZ;
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    if (Intrinsics.areEqual(jumpVideoDetailTag, JumpVideoDetailTag.EC_SEARCH_PRODUCT.getTag())) {
                        C872560Y4t.LIZ = "";
                        if (!Intrinsics.areEqual(C0Y1L.LIZIZ().LIZIZ, aweme2.getAid()) && (iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ()) != null) {
                            iPlayerManagerLIZ.LJIIIZ();
                        }
                    }
                    if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        iPlayerManager.seek(0.0f);
                    }
                }
            }, null);
            detailFeedRouterBuildRoute.withUrl(url);
            detailFeedRouterBuildRoute.withParam(bundle);
            detailFeedRouterBuildRoute.open();
            return;
        }
        DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.Companion.buildRoute(context);
        if (z) {
            if (Intrinsics.areEqual(jumpVideoDetailTag, JumpVideoDetailTag.EC_SEARCH_PRODUCT.getTag())) {
                detailFeedRouterBuildRoute2.animExtension(ECSearchDetailFeedAnimExtension.class);
            } else if (Intrinsics.areEqual(jumpVideoDetailTag, JumpVideoDetailTag.EC_MALL_PIC.getTag())) {
                detailFeedRouterBuildRoute2.animExtension(ECMallProductDetailFeedAnimExtension.class);
            }
        } else if (view != null && list != null && !list.isEmpty()) {
            detailFeedRouterBuildRoute2.animConfig(new DetailAnimConfig4ScaleCover(view, list.get(0)));
        }
        if (bundle != null) {
            detailFeedRouterBuildRoute2.withParam(bundle);
        }
        if (Intrinsics.areEqual(jumpVideoDetailTag, JumpVideoDetailTag.EC_MALL_PIC.getTag())) {
            detailFeedRouterBuildRoute2.withCallback(new C594430NDa(url, map));
        }
        detailFeedRouterBuildRoute2.listener(new IDetailFeedListener() { // from class: X.0YIi
            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void onExit() {
                IDetailFeedListener.DefaultImpls.onExit(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJLIIL(Aweme aweme2) {
                IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme2);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void O1(DetailDataEvent detailDataEvent) {
                IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
            }

            @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
            public final void LJIIJ(Aweme aweme2) {
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                if (Intrinsics.areEqual(jumpVideoDetailTag, JumpVideoDetailTag.EC_SEARCH_PRODUCT.getTag())) {
                    C872560Y4t.LIZ = "";
                }
            }
        }, null);
        detailFeedRouterBuildRoute2.withUrl(url);
        detailFeedRouterBuildRoute2.withParam("ec_jump_tag", jumpVideoDetailTag);
        detailFeedRouterBuildRoute2.withParam("ec_click_jump_time", System.currentTimeMillis());
        detailFeedRouterBuildRoute2.open();
    }
}
