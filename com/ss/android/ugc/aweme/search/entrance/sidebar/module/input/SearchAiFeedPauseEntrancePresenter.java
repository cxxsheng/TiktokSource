package com.ss.android.ugc.aweme.search.entrance.sidebar.module.input;

import X.C0ODC;
import X.C1201400hGB;
import X.C1229440hzP;
import X.C1FMV;
import X.C1FMX;
import X.C20350914dM;
import X.InterfaceC1659530tB6;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PauseSearchStruct;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS103S1000000_4;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SearchAiFeedPauseEntrancePresenter {
    public final View LIZ;
    public final C1FMX LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final void LIZIZ() {
        ImageView imageView = (ImageView) this.LJ.getValue();
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f085558);
            DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f0617f8));
        }
    }

    public SearchAiFeedPauseEntrancePresenter(C1FMV parentView, C1FMX viewModel) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = parentView;
        this.LIZIZ = viewModel;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 258));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 260));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 259));
    }

    public final void LIZ(C20350914dM c20350914dM, String buttonType) {
        String aid;
        String str;
        Integer numValueOf;
        UrlModel cover;
        Integer numValueOf2;
        UrlModel urlModel;
        String eventType;
        String eventType2;
        String aid2;
        Fragment fragmentP;
        Map<String, Object> mapCreateReportParams;
        LinkedHashMap linkedHashMap;
        String eventType3;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedPlayerContext feedPlayerContext;
        Aweme aweme;
        Integer numValueOf3;
        int iIntValue;
        VideoItemParams videoItemParams;
        Aweme aweme2;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        Object objFirstOrNull;
        Aweme aweme3;
        Video video;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        FeedPlayerContext feedPlayerContext2;
        Aweme aweme4 = this.LIZIZ.getAweme();
        String eventType4 = null;
        if (aweme4 != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        PauseSearchStruct pauseSearchStruct = c20350914dM.a;
        if (pauseSearchStruct != null) {
            str = pauseSearchStruct.mediaType;
        } else {
            str = null;
        }
        C1FMX c1fmx = this.LIZIZ;
        VideoItemParams videoItemParams2 = c1fmx.b;
        if (videoItemParams2 != null && (interfaceC1659530tB63 = videoItemParams2.mFeedContext) != null && (feedPlayerContext2 = interfaceC1659530tB63.feedPlayerContext()) != null) {
            numValueOf = Integer.valueOf(feedPlayerContext2.currentPosition(c1fmx.getAweme()));
        } else {
            numValueOf = null;
        }
        Aweme aweme5 = this.LIZIZ.getAweme();
        if (aweme5 != null && (video = aweme5.getVideo()) != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        VideoItemParams videoItemParams3 = this.LIZIZ.b;
        if (videoItemParams3 != null && (aweme3 = videoItemParams3.getAweme()) != null) {
            numValueOf2 = Integer.valueOf(aweme3.photosCurPos);
        } else {
            numValueOf2 = null;
        }
        C1FMX c1fmx2 = this.LIZIZ;
        VideoItemParams videoItemParams4 = c1fmx2.b;
        if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null && (numValueOf3 = Integer.valueOf(aweme.photosCurPos)) != null && (iIntValue = numValueOf3.intValue()) >= 0 && (videoItemParams = c1fmx2.b) != null && (aweme2 = videoItemParams.getAweme()) != null && (list = aweme2.images) != null && (imageUrlStruct = list.get(iIntValue)) != null) {
            urlModel = new UrlModel();
            urlModel.setUri(imageUrlStruct.uri);
            List<String> list2 = imageUrlStruct.urlList;
            if (list2 == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) == null) {
                objFirstOrNull = "";
            }
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(objFirstOrNull));
            urlModel.setWidth(Integer.valueOf(imageUrlStruct.width));
            urlModel.setHeight(Integer.valueOf(imageUrlStruct.height));
        } else {
            urlModel = null;
        }
        C1201400hGB c1201400hGB = new C1201400hGB(aid, str, numValueOf, cover, urlModel, numValueOf2);
        String strLIZ = c20350914dM.LIZ();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "//search/aigc/feedpause");
        smartRouteBuildRoute.withParam("feed_pause_info", GsonUtil.toJson(c1201400hGB));
        smartRouteBuildRoute.withParam("placeholder", strLIZ);
        FeedParam feedParamYk1 = this.LIZIZ.Yk1();
        if (feedParamYk1 != null) {
            eventType = feedParamYk1.getEventType();
        } else {
            eventType = null;
        }
        smartRouteBuildRoute.withParam("enter_from", eventType);
        smartRouteBuildRoute.withParam("enter_from_second", "feed_pause_bar");
        final C1FMX c1fmx3 = this.LIZIZ;
        final ALambdaS499S0200000_26 aLambdaS499S0200000_26 = new ALambdaS499S0200000_26(smartRouteBuildRoute, this, 79);
        c1fmx3.getClass();
        Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: X.1FMY
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Bitmap bitmap) {
                Bitmap bitmap2;
                if (bitmap != null) {
                    c1fmx3.c = new SoftReference<>(bitmap);
                    aLambdaS499S0200000_26.invoke(bitmap);
                } else {
                    SoftReference<Bitmap> softReference = c1fmx3.c;
                    if (softReference != null && (bitmap2 = softReference.get()) != null && !bitmap2.isRecycled()) {
                        aLambdaS499S0200000_26.invoke(bitmap2);
                    } else {
                        aLambdaS499S0200000_26.invoke(null);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        VideoItemParams videoItemParams5 = c1fmx3.b;
        if (videoItemParams5 != null && (interfaceC1659530tB62 = videoItemParams5.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null) {
            C0ODC.LIZIZ(feedPlayerContext.LIZIZ.feedPlayerViewProxy().LIZ(c1fmx3.getAweme()), function1);
        }
        FeedParam feedParamYk12 = this.LIZIZ.Yk1();
        if (feedParamYk12 != null) {
            eventType2 = feedParamYk12.getEventType();
        } else {
            eventType2 = null;
        }
        Aweme aweme6 = this.LIZIZ.getAweme();
        if (aweme6 != null) {
            aid2 = aweme6.getAid();
        } else {
            aid2 = null;
        }
        VideoItemParams videoItemParams6 = this.LIZIZ.b;
        if (videoItemParams6 != null && (interfaceC1659530tB6 = videoItemParams6.mFeedContext) != null) {
            fragmentP = interfaceC1659530tB6.getFragmentP();
        } else {
            fragmentP = null;
        }
        if (fragmentP == null) {
            mapCreateReportParams = null;
        } else {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(fragmentP);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b0438.c126869.d0", pageFinderVia);
        }
        if (strLIZ != null) {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("words_content", strLIZ);
        } else {
            linkedHashMap = null;
        }
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder.appendParam("btm", mapCreateReportParams);
        eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
        eventMapBuilderNewBuilder.appendParam("ai_chat_button_position", "feed_pause_bar");
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chat_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.utils.SearchAiEntranceMob", "com.ss.android.ugc.aweme.search.ai.utils.SearchAiEntranceMob", "aiChatButtonClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;)V", "0");
        FeedParam feedParamYk13 = this.LIZIZ.Yk1();
        if (feedParamYk13 != null) {
            eventType3 = feedParamYk13.getEventType();
        } else {
            eventType3 = null;
        }
        Aweme aweme7 = this.LIZIZ.getAweme();
        IFeedPauseModeBizModule.ModuleName moduleName = IFeedPauseModeBizModule.ModuleName.AI_SEARCH;
        FeedPauseModeMobHelper.LIZIZ(eventType3, aweme7, moduleName.getValue(), new ALambdaS103S1000000_4(strLIZ, 5));
        String value = moduleName.getValue();
        FeedParam feedParamYk14 = this.LIZIZ.Yk1();
        if (feedParamYk14 != null) {
            eventType4 = feedParamYk14.getEventType();
        }
        C1229440hzP.LIZIZ(value, eventType4);
    }
}
