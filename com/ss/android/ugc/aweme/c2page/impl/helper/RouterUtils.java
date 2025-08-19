package com.ss.android.ugc.aweme.c2page.impl.helper;

import X.AbstractC922680a0d;
import X.C0G0D;
import X.C0M1X;
import X.C1079290e5E;
import X.C1230970i1s;
import X.C1673290tXI;
import X.C1678930tgO;
import X.C1693360u3f;
import X.C1888410z8G;
import X.C1BCM;
import X.C1BHR;
import X.C20123413hl;
import X.C21629519e6;
import X.C551550LdO;
import X.C554210Lhg;
import X.C554340Lht;
import X.C620150ODy;
import X.C841900Wtd;
import X.C857520Xdj;
import X.C923160a1P;
import X.C927110a7m;
import X.C937470aOU;
import X.InterfaceC1067450dm8;
import X.InterfaceC20123613hn;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow;
import com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable;
import com.ss.android.ugc.aweme.c2feed.helper.FixSizeLinkedList;
import com.ss.android.ugc.aweme.c2feed.ui.C2DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterUltraVersionExp;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.exp.C2ExitBackOptExp;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2RouterVideoDetailNitaPreload;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.VideoRouterUltra;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.c2recommend.C2RecommendService;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.experiment.DetailSlideBackAB;
import com.ss.android.ugc.aweme.experiment.RecommendDetailSlideBackAB;
import com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2EnterVideoAnimOptimizeExp;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FallCardStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes42.dex */
public final class RouterUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("c2_internal_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils", "com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils", "mobInternalCache", "(ILjava/lang/String;)V", "0");
    }

    public static void LJII(SlidesDetailParamsProxy.Builder builder, View view) {
        DraweeView draweeView;
        Drawable drawable;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        Bitmap bitmap;
        AbstractDraweeController abstractDraweeController;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (view == null) {
            builder.LJIILJJIL(1);
            return;
        }
        builder.LJIILJJIL(2);
        Bitmap bitmap2 = null;
        if (!(view instanceof SmartImageView) || (draweeView = (DraweeView) view) == null) {
            return;
        }
        DraweeController controller = draweeView.getController();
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
        builder.LJ(bitmap2);
    }

    public static C0M1X LJI(FragmentActivity activity, Aweme aweme) {
        String aid;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        List<Aweme> listNl1;
        Object obj;
        List<Aweme> listNl12;
        Aweme aweme2;
        FallCardStruct fallCardStruct;
        List<Aweme> listNl13;
        FallCardStruct fallCardStruct2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C857520Xdj.LIZ.getClass();
        C2AcViewModel c2AcViewModel = (C2AcViewModel) C857520Xdj.LJ(activity, null, true).get(C2AcViewModel.class);
        if (aweme != null) {
            aweme.putOtherParams("IS_INTERNAL_C2_CACHE", Boolean.FALSE);
        }
        c2AcViewModel.a.setValue(aweme);
        C2GlobalVariable.LIZLLL = aweme;
        C2GlobalVariable.LJ = null;
        C0M1X c0m1x = new C0M1X(null, null, 15);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        C2GlobalVariable.LIZIZ = C1888410z8G.LIZ(aid, Long.valueOf(jCurrentTimeMillis));
        c2AcViewModel.b.getValue().put(Integer.valueOf(C2GlobalVariable.LIZIZ), c0m1x);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("刚取出来时候的大小。size = ");
        List<Aweme> listNl14 = c0m1x.nl1();
        if (listNl14 != null) {
            numValueOf = Integer.valueOf(((ArrayList) listNl14).size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        List<Aweme> listNl15 = c0m1x.nl1();
        if (listNl15 != null) {
            numValueOf2 = Integer.valueOf(((ArrayList) listNl15).size());
        } else {
            numValueOf2 = null;
        }
        if (C0G0D.LJI(numValueOf2) < 1) {
            if (aweme != null && (fallCardStruct2 = aweme.fallCardStruct) != null && fallCardStruct2.isTidy) {
                Aweme aweme3 = new Aweme();
                aweme3.update(aweme);
                Boolean bool = Boolean.TRUE;
                aweme3.putOtherParams("aweme_set_not_update", bool);
                c0m1x.pl1(CollectionsKt__CollectionsKt.arrayListOf(aweme3), true, false);
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("is_tidy", bool);
                pairArr[1] = TuplesKt.to("pre_log_id", aweme.getRequestId());
                pairArr[2] = TuplesKt.to("pre_item_from", aweme.getOtherParam("pre_item_from"));
                String aid2 = aweme.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                pairArr[3] = TuplesKt.to("only_item_id", str);
                c0m1x.qU(MapsKt__MapsKt.hashMapOf(pairArr));
                return c0m1x;
            }
            ArrayList arrayList = new ArrayList();
            if (aweme != null) {
                arrayList.add(aweme);
            }
            FixSizeLinkedList fixSizeLinkedList = (FixSizeLinkedList) ((MutableStateFlow) c2AcViewModel.e.getValue()).getValue();
            if (fixSizeLinkedList.size() > 0) {
                T tPoll = fixSizeLinkedList.poll();
                if (tPoll == 0) {
                    LJFF(0, "aweme_is_null");
                } else {
                    LJFF(1, "get_from_internal_cache");
                    c2AcViewModel.f.setValue(Boolean.TRUE);
                    arrayList.add(tPoll);
                }
            } else {
                C2RecommendOuterFlow c2RecommendOuterFlow = C2GlobalVariable.LIZJ;
                if (c2RecommendOuterFlow != null) {
                    numValueOf3 = Integer.valueOf(c2RecommendOuterFlow.y);
                } else {
                    numValueOf3 = null;
                }
                int iLJI = C0G0D.LJI(numValueOf3);
                if (c2RecommendOuterFlow != null && (listNl13 = c2RecommendOuterFlow.nl1()) != null) {
                    numValueOf4 = Integer.valueOf(((ArrayList) listNl13).size());
                } else {
                    numValueOf4 = null;
                }
                int iLJI2 = C0G0D.LJI(numValueOf4);
                for (int i = iLJI; i < iLJI2; i++) {
                    if (c2RecommendOuterFlow == null || (listNl12 = c2RecommendOuterFlow.nl1()) == null || (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl12, i)) == null || (fallCardStruct = aweme2.fallCardStruct) == null || !fallCardStruct.isTidy) {
                        iLJI = i;
                        break;
                    }
                }
                if (iLJI >= iLJI2 - 3) {
                    LJFF(0, "c2_data_not_enough");
                } else if (c2RecommendOuterFlow != null && (listNl1 = c2RecommendOuterFlow.nl1()) != null && (obj = ((ArrayList) listNl1).get(iLJI2 - 1)) != null) {
                    LJFF(1, "get_from_c2");
                    BaseDataFlowViewModel.El1(c2RecommendOuterFlow, new C554340Lht(iLJI2 - 1));
                    c2RecommendOuterFlow.tl1();
                    c2AcViewModel.f.setValue(Boolean.TRUE);
                    arrayList.add(obj);
                } else {
                    LJFF(0, "c2_data_is_null");
                }
            }
            c0m1x.pl1(arrayList, true, false);
            c0m1x.R = 0;
            c0m1x.rl1(null);
            return c0m1x;
        }
        LJFF(0, "size large 1");
        return c0m1x;
    }

    public static void LIZ(Context context, Bundle bundle, Aweme aweme) {
        Room roomLIZ;
        C923160a1P c923160a1P;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            long roomId = roomLIZ.getRoomId();
            Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
            boolean z = true;
            if (roomLIZ2 != null) {
                C927110a7m.LIZ(aweme, roomLIZ2, bundle, 1);
            }
            LiveOuterService.LLLLLLIL().LJJLIL();
            C937470aOU c937470aOU = C620150ODy.LIZ;
            FallCardStruct fallCardStruct = aweme.fallCardStruct;
            if (fallCardStruct == null || !fallCardStruct.isTidy) {
                z = false;
            }
            if (z) {
                c923160a1P = new C923160a1P(context, roomId);
                AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                abstractC922680a0d.LJ = "homepage_square";
                abstractC922680a0d.LJFF = "double_cover";
                c923160a1P.LIZ(EntranceTag.TAG_HOMEPAGE_SQUARE);
                c923160a1P.LIZIZ.LJII = bundle;
            } else {
                c923160a1P = new C923160a1P(context, aweme);
                AbstractC922680a0d abstractC922680a0d2 = c923160a1P.LIZIZ;
                abstractC922680a0d2.LJ = "homepage_square";
                abstractC922680a0d2.LJFF = "double_cover";
                c923160a1P.LIZ(EntranceTag.TAG_HOMEPAGE_SQUARE);
                c923160a1P.LIZIZ.LJII = bundle;
            }
            c937470aOU.LIZJ(c923160a1P);
        }
    }

    public static void LIZLLL(FragmentActivity activity, Aweme aweme, View view, Long l) {
        boolean z;
        String aid;
        String requestId;
        String aid2;
        boolean z2;
        String aid3;
        Video video;
        UrlModel originCover;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC20123613hn interfaceC20123613hnLJ = C20123413hl.LJ("homepage_square");
        if (aweme != null && C1BCM.LJI(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z && aweme != null && C1BCM.LJII(aweme)) {
            if (interfaceC20123613hnLJ != null) {
                interfaceC20123613hnLJ.LIZJ("video_resume", "render_type");
            }
        } else if (interfaceC20123613hnLJ != null) {
            interfaceC20123613hnLJ.LIZJ("video_first_frame", "render_type");
        }
        if (C2ExitBackOptExp.LIZ()) {
            C2VariableStore.INSTANCE.getClass();
            C2VariableStore.LJIIIZ("homepage_square").LJIL = true;
        }
        String str = "";
        if (aweme != null) {
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            String aid4 = aweme.getAid();
            if (aid4 == null) {
                aid4 = "";
            }
            FallCardStruct fallCardStruct = aweme.fallCardStruct;
            if (fallCardStruct != null) {
                boolValueOf = Boolean.valueOf(fallCardStruct.isTidy);
            } else {
                boolValueOf = null;
            }
            c2VariableStore.getClass();
            C2VariableStore.LJIJJ(boolValueOf, "homepage_square", aid4);
        }
        C0M1X c0m1xLJI = LJI(activity, aweme);
        if (C2RouterUltraVersionExp.LIZ()) {
            if (aweme != null) {
                C551550LdO.LIZ(DetailFeedScene.HOMEPAGE_SQUARE, C2Scene.HOMEPAGE_SQUARE.getValue(), new ALambdaS236S0300000_13(c0m1xLJI, view, aweme, 6));
                return;
            }
            return;
        }
        Class<? extends FragmentActivity> c2RecommendDetailActivity = C2RecommendService.LIZ().getC2RecommendDetailActivity();
        if (c2RecommendDetailActivity != null) {
            if (((Boolean) C2RouterVideoDetailNitaPreload.LIZ.getValue()).booleanValue() && C554210Lhg.LIZ) {
                if (VideoDetailNitaPreloadV4.LIZ()) {
                    NitaOptInflate.LJFF(false);
                } else {
                    DetailFeedManager.LIZJ(activity);
                }
            }
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(activity, view, 28));
            C1230970i1s.LIZ(activity, c2RecommendDetailActivity);
            Intent intent = new Intent(activity, c2RecommendDetailActivity);
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            intent.putExtra("id", aid);
            intent.putExtra("previous_page", "homepage_square");
            intent.putExtra("refer", "homepage_square");
            intent.putExtra("enter_from", "homepage_square");
            intent.putExtra("enable_slides_related", true);
            intent.putExtra("live_enter_method", "live_room");
            if (aweme != null) {
                requestId = aweme.getRequestId();
            } else {
                requestId = null;
            }
            intent.putExtra("impr_id", requestId);
            if (aweme == null || (aid2 = aweme.getAid()) == null) {
                aid2 = "";
            }
            intent.putExtra("from_group_id", aid2);
            Lazy lazy2 = RecommendDetailSlideBackAB.LIZ;
            if (((Number) lazy2.getValue()).intValue() != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                intent.putExtra("detail_slide_back_style", ((Number) lazy2.getValue()).intValue());
            } else {
                intent.putExtra("detail_slide_back_style", DetailSlideBackAB.LIZ());
            }
            if (view == null) {
                return;
            }
            LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
            if (aweme != null) {
                aid3 = aweme.getAid();
            } else {
                aid3 = null;
            }
            SlidesStaggerScaleAnimStore.LJ(aid3, (C1BHR) lazy.getValue(), true, true);
            intent.putExtra("detail_cover_scale_style", true);
            if (l != null && l.longValue() > 0) {
                C1693360u3f.LJIIJ("homepage_square", aweme, null, l.longValue());
            }
            if (DetailDragExitAB.LIZLLL()) {
                intent.putExtra("drag_to_exit", true);
                if ((DetailDragExitAB.LJI() || C2EnterVideoAnimOptimizeExp.LIZIZ()) && !C21629519e6.LJJJIL(aweme) && aweme != null && (video = aweme.getVideo()) != null && (originCover = video.getOriginCover()) != null) {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    intent.putExtra("cover_model_url", (Serializable) originCover);
                    intent.putExtra("cover_model_url_width", video.getWidth());
                    intent.putExtra("cover_model_url_height", video.getHeight());
                    String aid5 = aweme.getAid();
                    if (aid5 != null) {
                        str = aid5;
                    }
                    intent.putExtra("cover_aid", str);
                    intent.putExtra("scale_transition", true);
                    intent.putExtra("fake_cover_transition", true);
                    if (C2EnterVideoAnimOptimizeExp.LIZ()) {
                        intent.putExtra(DetailFeedAnimExtension.class.getCanonicalName(), C2DetailFeedAnimExtension.class);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent, ActivityOptionsCompat.LIZJ(view, 0, 0, width, height).toBundle());
                    return;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
    }

    public static void LIZIZ(final Aweme aweme, final FragmentActivity activity, View view, int i, final View view2, final C2CardContext c2CardContext) {
        String aid;
        FallCardStruct fallCardStruct;
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z = true;
        if (C2ExitBackOptExp.LIZ()) {
            C2VariableStore.INSTANCE.getClass();
            C2VariableStore.LJIIIZ("homepage_square").LJIL = true;
        }
        if (aweme == null || (fallCardStruct = aweme.fallCardStruct) == null || !fallCardStruct.isTidy) {
            z = false;
        }
        String str = "";
        if (z) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//slides/detail");
            smartRouteBuildRoute.withParam("enter_from", "homepage_square");
            smartRouteBuildRoute.withParam("enter_method", "click");
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            smartRouteBuildRoute.withParam("id", str);
            smartRouteBuildRoute.withParam("enable_photo_auto_play", false);
            smartRouteBuildRoute.open();
            return;
        }
        if (!C2AnimCardReplaceCoverExp.LIZ()) {
            view2 = view;
        }
        InterfaceC1067450dm8 interfaceC1067450dm8 = new InterfaceC1067450dm8() { // from class: X.14MV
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
            public final void w9(C03B7 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                params.LIZJ(ProfileManager.VERSION, "is_outer", false, "default");
                params.LIZJ(C2VariableStore.INSTANCE.getProcessId("homepage_square"), "process_id", false, "default");
                Aweme aweme2 = aweme;
                if (aweme2 != null && C1BCM.LJI(aweme2) && C1BCM.LJII(aweme)) {
                    C1068800doJ.LIZ(params, "is_auto_play", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
                }
                String strLJFF = C1671410tUG.LJFF(aweme);
                if (strLJFF != null && StringExtKt.isNotNullOrEmpty(strLJFF)) {
                    C1068800doJ.LIZ(params, "search_query_all", strLJFF, InterfaceC1992507kW.LIZ);
                }
                String strLJI = C1671410tUG.LJI(aweme);
                if (strLJI != null && StringExtKt.isNotNullOrEmpty(strLJI)) {
                    C1068800doJ.LIZ(params, "sim_score", strLJI, InterfaceC1992507kW.LIZ);
                }
                String strLJ = C1671410tUG.LJ(aweme);
                if (strLJ != null && StringExtKt.isNotNullOrEmpty(strLJ)) {
                    C1068800doJ.LIZ(params, "keyphrase_recall_type", strLJ, InterfaceC1992507kW.LIZ);
                }
                String strLIZ = C1671410tUG.LIZ(aweme);
                if (strLIZ != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
                    C1068800doJ.LIZ(params, "content_understand_info", strLIZ, InterfaceC1992507kW.LIZ);
                }
                C1068800doJ.LIZ(params, "dual_scene_enter_method", C2VariableStore.LJIIJJI("homepage_square"), InterfaceC1992507kW.LIZ);
            }
        };
        SlidesDetailParamsProxy.Companion.getClass();
        SlidesDetailParamsProxy.Builder builderLIZIZ = C1678930tgO.LIZIZ();
        builderLIZIZ.LJI("click");
        String aid3 = null;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        builderLIZIZ.LIZLLL(str);
        builderLIZIZ.LJIILIIL(interfaceC1067450dm8);
        builderLIZIZ.LJFF(false);
        builderLIZIZ.LJIIJJI(i);
        Bundle bundle = new Bundle();
        if (aweme != null) {
            aid3 = aweme.getAid();
        }
        bundle.putString("from_gid", aid3);
        builderLIZIZ.setOptExtraBundle(bundle);
        LJII(builderLIZIZ, view);
        C1673290tXI.LIZ(builderLIZIZ, "homepage_square");
        SlidesStartContext slidesStartContext = new SlidesStartContext(activity, aweme, "homepage_square", builderLIZIZ);
        slidesStartContext.LJIIIZ = view2;
        C1079290e5E.LIZIZ.LIZ(slidesStartContext, new IEnterResultHandler() { // from class: X.1BEZ
            @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
            public final void onEnterFail() {
                C2CardContext c2CardContext2;
                if (C2RouterUltraVersionExp.LIZ() && (c2CardContext2 = c2CardContext) != null) {
                    VideoRouterUltra.LIZ(c2CardContext2);
                } else {
                    RouterUtils.LIZLLL(activity, aweme, view2, -1L);
                }
            }
        });
    }
}
