package com.bytedance.ies.ugc.aweme.hangout.utils;

import X.AbstractC2309008uT;
import X.C1067440dm7;
import X.C1079290e5E;
import X.C14MK;
import X.C14MQ;
import X.C14MS;
import X.C1673290tXI;
import X.C1673300tXJ;
import X.C2308808uR;
import X.C2308908uS;
import X.InterfaceC1067450dm8;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.utils.PageJumper;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PageJumper {
    public static final PageJumper LIZ = new PageJumper();

    public static void LIZIZ(final C14MQ params) {
        Drawable drawable;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        Bitmap bitmap;
        AbstractDraweeController abstractDraweeController;
        Intrinsics.checkNotNullParameter(params, "params");
        final Aweme aweme = params.LIZJ;
        final FeedScene feedScene = params.LIZIZ;
        Bundle bundle = new Bundle();
        bundle.putString("pre_enter_method", C14MK.LIZIZ);
        Context context = params.LIZ;
        String str = feedScene.LIZIZ;
        SlidesDetailParamsProxy.Builder builderLIZ = C1673300tXJ.LIZ(SlidesDetailParams.Companion);
        builderLIZ.LJIIJ(feedScene.LIZJ);
        builderLIZ.LJII(18);
        builderLIZ.LJIIIIZZ(56);
        builderLIZ.LJI("click");
        builderLIZ.LJFF(false);
        builderLIZ.LJIILIIL(new InterfaceC1067450dm8() { // from class: X.0tU6
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params2) {
                Intrinsics.checkNotNullParameter(params2, "params");
                InterfaceC1067450dm8 interfaceC1067450dm8 = feedScene.LJ;
                if (interfaceC1067450dm8 != null) {
                    interfaceC1067450dm8.w9(params2);
                }
                String strLJFF = C1671410tUG.LJFF(aweme);
                if (strLJFF != null) {
                    C1068800doJ.LIZ(params2, "search_query_all", strLJFF, InterfaceC1992507kW.LIZ);
                }
                String strLJI = C1671410tUG.LJI(aweme);
                if (strLJI != null) {
                    C1068800doJ.LIZ(params2, "sim_score", strLJI, InterfaceC1992507kW.LIZ);
                }
                String strLJ = C1671410tUG.LJ(aweme);
                if (strLJ != null) {
                    C1068800doJ.LIZ(params2, "keyphrase_recall_type", strLJ, InterfaceC1992507kW.LIZ);
                }
                String strLIZ = C1671410tUG.LIZ(aweme);
                if (strLIZ != null) {
                    C1068800doJ.LIZ(params2, "content_understand_info", strLIZ, InterfaceC1992507kW.LIZ);
                }
            }
        });
        builderLIZ.setOptExtraBundle(bundle);
        View view = params.LJI;
        if (view == null) {
            builderLIZ.LJIILJJIL(1);
        } else {
            builderLIZ.LJIILJJIL(2);
            DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cw__res_0x7f0a1738);
            if (draweeView != null) {
                DraweeController controller = draweeView.getController();
                Bitmap bitmap2 = null;
                if ((controller instanceof PipelineDraweeController) && (abstractDraweeController = (AbstractDraweeController) controller) != null) {
                    drawable = abstractDraweeController.getDrawable();
                } else {
                    drawable = null;
                }
                if ((drawable instanceof BitmapDrawable) && (bitmapDrawable2 = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable2.getBitmap()) != null) {
                    bitmap2 = bitmap;
                } else {
                    Drawable drawable2 = draweeView.getDrawable();
                    if ((drawable2 instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable2) != null) {
                        bitmap2 = bitmapDrawable.getBitmap();
                    }
                }
                builderLIZ.LJ(bitmap2);
            }
        }
        C1673290tXI.LIZ(builderLIZ, feedScene.LIZIZ);
        SlidesStartContext slidesStartContext = new SlidesStartContext(context, aweme, str, builderLIZ);
        slidesStartContext.LJIIIZ = params.LJI;
        C1079290e5E.LIZIZ.LIZ(slidesStartContext, new IEnterResultHandler() { // from class: X.1BEa
            @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
            public final void onEnterFail() {
                PageJumper pageJumper = PageJumper.LIZ;
                C14MQ c14mq = params;
                pageJumper.getClass();
                PageJumper.LIZJ(c14mq);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C14MQ r17) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.utils.PageJumper.LIZJ(X.14MQ):void");
    }

    public static void LIZ(Context context, FeedScene scene, Aweme aweme) {
        User author;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (aweme == null || (author = aweme.getAuthor()) == null) {
            return;
        }
        C2308908uS c2308908uSLIZ = C2308808uR.LIZ(context, author.getUid());
        String secUid = author.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        c2308908uSLIZ.LIZLLL(secUid);
        c2308908uSLIZ.LIZIZ(scene.LIZIZ, "enter_from");
        c2308908uSLIZ.LIZIZ(aweme.getRequestId(), "enter_from_request_id");
        c2308908uSLIZ.LIZIZ(aweme.getAid(), "id");
        c2308908uSLIZ.LIZIZ(Integer.valueOf(aweme.getAwemeType()), "extra_aweme_type");
        InterfaceC1067450dm8 interfaceC1067450dm8 = scene.LJ;
        if (interfaceC1067450dm8 != null) {
            c2308908uSLIZ.LIZIZ(C1067440dm7.LJFF(interfaceC1067450dm8), "track_node");
        }
        Intrinsics.checkNotNull(c2308908uSLIZ, "null cannot be cast to non-null type T of com.bytedance.ies.ugc.aweme.category.router.GenericRouter");
        if (C14MS.LIZIZ[scene.LIZ.ordinal()] == 1) {
            c2308908uSLIZ.LIZIZ("hangout_outer", "extra_previous_page_position");
        }
        AbstractC2309008uT.LIZ(c2308908uSLIZ, new ALambdaS565S0200000_40(scene, aweme, 5), 2);
    }
}
