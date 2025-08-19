package kotlin.jvm.internal;

import X.C1166740gMH;
import X.C1690690tzM;
import X.C1IUN;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.exp.C2AnimCardReplaceCoverExp;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.search.op.api.ISearchJson;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHelper;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ALambdaS28S0600000_26 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0600000_26 aLambdaS28S0600000_26, Object obj) {
        ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
        final VideoSearchTagPresenter videoSearchTagPresenter = (VideoSearchTagPresenter) aLambdaS28S0600000_26.l5;
        final List list = (List) aLambdaS28S0600000_26.l4;
        final JSONObject jSONObject = (JSONObject) aLambdaS28S0600000_26.l3;
        final SearchTagView searchTagView = (SearchTagView) aLambdaS28S0600000_26.l2;
        final List list2 = (List) aLambdaS28S0600000_26.l1;
        final Function1 function1 = (Function1) aLambdaS28S0600000_26.l0;
        iSearchServiceLIZ.LLLLLLLLL((Bitmap) obj, new Function2<Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter$buildSafeTagViewsWithPitaya$1$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                final boolean zBooleanValue = bool.booleanValue();
                final boolean zBooleanValue2 = bool2.booleanValue();
                final VideoSearchTagPresenter videoSearchTagPresenter2 = videoSearchTagPresenter;
                final List<SearchTagView> list3 = list;
                final JSONObject jSONObject2 = jSONObject;
                final SearchTagView searchTagView2 = searchTagView;
                final List<SearchVTagInfo> list4 = list2;
                final Function1<Boolean, Unit> function12 = function1;
                videoSearchTagPresenter2.m0("pitaya", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter$buildSafeTagViewsWithPitaya$1$3$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pitaya result : canshow = ");
                        sb.append(zBooleanValue);
                        CrashlyticsWrapper.log(4, "VideoSearchTagPresenter-Pitaya", StringBuilderCache.release(sb));
                        if (zBooleanValue) {
                            videoSearchTagPresenter2.i = list3;
                        } else {
                            list3.clear();
                            String str = null;
                            videoSearchTagPresenter2.i = null;
                            ISearchJson iSearchJsonH = C1IUN.LIZJ.h();
                            JSONObject jSONObject3 = jSONObject2;
                            SearchVTagInfo tagInfo = searchTagView2.getTagInfo();
                            if (tagInfo != null) {
                                str = tagInfo.tagUid;
                            }
                            iSearchJsonH.put(jSONObject3, str, GeckoXAdapter.DEFAULT_BUCKET_ID);
                        }
                        videoSearchTagPresenter2.c0(list4, list3, jSONObject2);
                        videoSearchTagPresenter2.a0(zBooleanValue2);
                        function12.invoke(Boolean.TRUE);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0600000_26 aLambdaS28S0600000_26, Object obj) {
        View view;
        SurfaceView surfaceView;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        View view2;
        NavigationParams.Builder openDetailFeed = (NavigationParams.Builder) obj;
        Intrinsics.checkNotNullParameter(openDetailFeed, "$this$openDetailFeed");
        if (C2AnimCardReplaceCoverExp.LIZ()) {
            view = (View) aLambdaS28S0600000_26.l0;
        } else {
            view = (View) aLambdaS28S0600000_26.l2;
        }
        BaseFeedPlayerView feedPlayerView = ((DetailPagePanelParams) aLambdaS28S0600000_26.l5).b.getFeedPlayerAbility().getFeedPlayerView();
        if (feedPlayerView != null && (videoSurfaceHolderLJ = feedPlayerView.LJ()) != null && (view2 = videoSurfaceHolderLJ.getView()) != null && (view2 instanceof SurfaceView)) {
            surfaceView = (SurfaceView) view2;
        } else {
            surfaceView = null;
        }
        if (view != null) {
            openDetailFeed.LIZJ(new ALambdaS91S0400000_13(view, (Aweme) aLambdaS28S0600000_26.l3, (FragmentActivity) aLambdaS28S0600000_26.l1, surfaceView, 4));
        }
        Aweme aweme = (Aweme) aLambdaS28S0600000_26.l3;
        IPlayerManager playerManager = C1690690tzM.LIZJ();
        openDetailFeed.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(playerManager, "playerManager");
        openDetailFeed.LJI = TuplesKt.to(aweme, playerManager);
        List<? extends Aweme> listListOf = CollectionsKt__CollectionsJVMKt.listOf((Aweme) aLambdaS28S0600000_26.l3);
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        openDetailFeed.LIZIZ = listListOf;
        openDetailFeed.LIZ(new ALambdaS249S0300000_26((DetailPagePanelParams) aLambdaS28S0600000_26.l5, (DetailPagePanelParams) aLambdaS28S0600000_26.l3, (Aweme) aLambdaS28S0600000_26.l4, (Map<String, String>) 11));
        openDetailFeed.LIZIZ(new ALambdaS910S0100000_26((DetailPagePanelParams) aLambdaS28S0600000_26.l5, 168));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006d A[PHI: r13
      0x006d: PHI (r13v1 android.graphics.Bitmap) = (r13v0 android.graphics.Bitmap), (r13v0 android.graphics.Bitmap), (r13v2 android.graphics.Bitmap) binds: [B:13:0x0042, B:15:0x004b, B:17:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS28S0600000_26 r20, java.lang.Object r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS28S0600000_26.invoke$2(kotlin.jvm.internal.ALambdaS28S0600000_26, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0600000_26(Function0 function0, Function0<Boolean> function02, Function1<? super Boolean, Unit> function1, VisualSearchImageGuideHelper visualSearchImageGuideHelper, View view, FragmentActivity fragmentActivity, C1166740gMH c1166740gMH) {
        super(1);
        this.$t = c1166740gMH;
        this.l3 = function0;
        this.l2 = function02;
        this.l5 = function1;
        this.l1 = visualSearchImageGuideHelper;
        this.l0 = view;
        this.l4 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0600000_26(View view, View view2, View view3, DetailPagePanelParams detailPagePanelParams, Aweme aweme, FragmentActivity fragmentActivity, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = view;
        this.l2 = view2;
        this.l5 = view3;
        this.l3 = detailPagePanelParams;
        this.l1 = aweme;
        this.l4 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S0600000_26(VideoSearchTagPresenter videoSearchTagPresenter, VideoSearchTagPresenter videoSearchTagPresenter2, List<SearchTagView> list, JSONObject jSONObject, SearchTagView searchTagView, List<SearchVTagInfo> list2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l5 = videoSearchTagPresenter;
        this.l4 = videoSearchTagPresenter2;
        this.l3 = list;
        this.l2 = jSONObject;
        this.l1 = searchTagView;
        this.l0 = list2;
    }
}
