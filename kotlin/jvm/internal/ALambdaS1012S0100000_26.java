package kotlin.jvm.internal;

import X.AbstractC1190590gyk;
import X.AbstractC20294014Md;
import X.AbstractC20294214Mf;
import X.C0ME3;
import X.C0Z4V;
import X.C0Z4X;
import X.C0ZHL;
import X.C1198390hBK;
import X.C1202270hHa;
import X.C1202560hI3;
import X.C1203220hJ7;
import X.C1205140hMD;
import X.C1209290hSu;
import X.C1217090hfU;
import X.C1229530hzY;
import X.C1230110i0U;
import X.C1231430i2c;
import X.C1231620i2v;
import X.C1231630i2w;
import X.C1231650i2y;
import X.C1511005p3;
import X.C897670Z3i;
import X.InterfaceC1203780hK1;
import X.InterfaceC1209360hT1;
import X.InterfaceC2205021BBp;
import Y.ACallableS121S0200000_26;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.android.material.appbar.AppBarLayout;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.interest.tab.CommonInterestTab;
import com.ss.android.ugc.aweme.interest.tab.c2.InterestRepository;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.creationassistant.CreationAssistantPanel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.creationassistant.AiInputCreationAssistantPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.bottom.SearchAiChatFeedViewBottom;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiModuleClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultClickEvent;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchDialogFragment;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchDialogV1Fragment;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ALambdaS1012S0100000_26 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(GridCommodityFruitHandler gridCommodityFruitHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = gridCommodityFruitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(DetailPagePanelParams detailPagePanelParams, int i) {
        super(3);
        this.$t = i;
        this.l0 = detailPagePanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler gridCommodityFruitHandler, int i) {
        super(3);
        this.$t = i;
        this.l0 = gridCommodityFruitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(PhotoSearchDialogFragment photoSearchDialogFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = photoSearchDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(PhotoSearchDialogV1Fragment photoSearchDialogV1Fragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = photoSearchDialogV1Fragment;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(C0ZHL c0zhl, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(CreationAssistantPanel creationAssistantPanel, int i) {
        super(3);
        this.$t = i;
        this.l0 = creationAssistantPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(VisualSearchResultMainFragment visualSearchResultMainFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = visualSearchResultMainFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(CommonInterestTab commonInterestTab, int i) {
        super(3);
        this.$t = i;
        this.l0 = commonInterestTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(SearchAiChatFeedViewBottom searchAiChatFeedViewBottom, int i) {
        super(3);
        this.$t = i;
        this.l0 = searchAiChatFeedViewBottom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(AiInputCreationAssistantPresenter aiInputCreationAssistantPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = aiInputCreationAssistantPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1012S0100000_26(C1198390hBK c1198390hBK, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1198390hBK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1012S0100000_26(AiTextMarkdownControlPresenter aiTextMarkdownControlPresenter, AiTextMarkdownControlPresenter<Object> aiTextMarkdownControlPresenter2) {
        super(3);
        this.$t = aiTextMarkdownControlPresenter2;
        this.l0 = aiTextMarkdownControlPresenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        SmartImageView imageIcon = (SmartImageView) obj;
        ImageView closeIcon = (ImageView) obj2;
        TextView titleView = (TextView) obj3;
        Intrinsics.checkNotNullParameter(imageIcon, "imageIcon");
        Intrinsics.checkNotNullParameter(closeIcon, "closeIcon");
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        ((PhotoSearchDialogFragment) aLambdaS1012S0100000_26.l0).onFindSimilarTitleViewCreate(imageIcon, closeIcon, titleView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        SmartImageView imageIcon = (SmartImageView) obj;
        ImageView closeIcon = (ImageView) obj2;
        TextView titleView = (TextView) obj3;
        Intrinsics.checkNotNullParameter(imageIcon, "imageIcon");
        Intrinsics.checkNotNullParameter(closeIcon, "closeIcon");
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        ((PhotoSearchDialogV1Fragment) aLambdaS1012S0100000_26.l0).onFindSimilarTitleViewCreate(imageIcon, closeIcon, titleView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLJLIL;
        AiStatusRecordInfo aiStatusRecordInfoLJII;
        Integer num = (Integer) obj;
        Long l = (Long) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if (num != null) {
            C0ZHL c0zhl = (C0ZHL) aLambdaS1012S0100000_26.l0;
            num.intValue();
            C0Z4V c0z4vLIZ = C0Z4X.LIZ(c0zhl.LIZIZ);
            if (c0z4vLIZ != null && (c1205140hMD = c0z4vLIZ.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLJLIL = interfaceC1203780hK1LJ.LJLIL(num.intValue())) != null && (aiStatusRecordInfoLJII = aiCardClientDataHolderLJLIL.LJII()) != null) {
                aiStatusRecordInfoLJII.setReuse_request(iIntValue);
                aiStatusRecordInfoLJII.setTs_client_request_prefetch(l);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        VisualSearchResultViewModel visualSearchResultViewModel;
        String str = (String) obj;
        String enterMethod = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (str != null) {
            if (zBooleanValue && (visualSearchResultViewModel = ((VisualSearchResultMainFragment) aLambdaS1012S0100000_26.l0).I) != null) {
                visualSearchResultViewModel.k = true;
            }
            ((VisualSearchResultMainFragment) aLambdaS1012S0100000_26.l0).CV(str, enterMethod, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        MutableLiveData<Boolean> mutableLiveData;
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        C1202270hHa c1202270hHaLIZJ = ((SearchAiChatFeedViewBottom) aLambdaS1012S0100000_26.l0).LIZJ();
        if (c1202270hHaLIZJ != null && (mutableLiveData = c1202270hHaLIZJ.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            SearchAiChatFeedViewBottom.LIZ((SearchAiChatFeedViewBottom) aLambdaS1012S0100000_26.l0, false, 7);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        MutableLiveData<Boolean> mutableLiveData;
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        C1202270hHa c1202270hHaLIZJ = ((SearchAiChatFeedViewBottom) aLambdaS1012S0100000_26.l0).LIZJ();
        if (c1202270hHaLIZJ != null && (mutableLiveData = c1202270hHaLIZJ.d) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            SearchAiChatFeedViewBottom.LIZ((SearchAiChatFeedViewBottom) aLambdaS1012S0100000_26.l0, false, 7);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        DetailPagePanelFlow value;
        QLiveData<DetailPagePanelFlow> qLiveData;
        C2FeedArguments.Builder builder = (C2FeedArguments.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter((C0ME3) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((InterfaceC2205021BBp) obj3, "<unused var>");
        C1229530hzY c1229530hzYLLIIIZ = ((DetailPagePanelParams) aLambdaS1012S0100000_26.l0).LLIIIZ();
        if (c1229530hzYLLIIIZ != null && (qLiveData = c1229530hzYLLIIIZ.l) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        builder.LJ = value;
        builder.LIZ = new ALambdaS930S0100000_46((DetailPagePanelParams) aLambdaS1012S0100000_26.l0, 397);
        C1231430i2c c1231430i2c = new C1231430i2c((DetailPagePanelParams) aLambdaS1012S0100000_26.l0);
        c1231430i2c.f = false;
        c1231430i2c.c = false;
        c1231430i2c.d = false;
        builder.LIZJ = c1231430i2c;
        builder.LIZIZ = new ALambdaS930S0100000_46((DetailPagePanelParams) aLambdaS1012S0100000_26.l0, 399);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        PhotoSearchAppbarLayout photoSearchAppbarLayout;
        boolean z;
        boolean z2;
        boolean z3;
        View target = (View) obj;
        ((Number) obj2).floatValue();
        float fFloatValue = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(target, "target");
        AppBarLayout appBarLayout = ((C1198390hBK) aLambdaS1012S0100000_26.l0).g;
        if (appBarLayout instanceof PhotoSearchAppbarLayout) {
            photoSearchAppbarLayout = (PhotoSearchAppbarLayout) appBarLayout;
        } else {
            photoSearchAppbarLayout = null;
        }
        boolean z4 = true;
        boolean z5 = false;
        if (photoSearchAppbarLayout != null && !photoSearchAppbarLayout.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        boolean z6 = !z;
        if (target instanceof RecyclerView) {
            if (fFloatValue < 0.0f && target.canScrollVertically(-1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (fFloatValue > 0.0f && target.canScrollVertically(1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && !z3 && z6) {
                z4 = false;
            }
            z5 = z4;
        }
        return Boolean.valueOf(z5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        DetailPagePanelFlow value;
        QLiveData<DetailPagePanelFlow> qLiveData;
        C2FeedArguments.Builder builder = (C2FeedArguments.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter((C0ME3) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((InterfaceC2205021BBp) obj3, "<unused var>");
        C1229530hzY c1229530hzYLLIIIZ = ((DetailPagePanelParams) aLambdaS1012S0100000_26.l0).LLIIIZ();
        if (c1229530hzYLLIIIZ != null && (qLiveData = c1229530hzYLLIIIZ.l) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        builder.LJ = value;
        builder.LIZ = new ALambdaS930S0100000_46((DetailPagePanelParams) aLambdaS1012S0100000_26.l0, 406);
        C1231430i2c c1231430i2c = new C1231430i2c((DetailPagePanelParams) aLambdaS1012S0100000_26.l0);
        c1231430i2c.f = false;
        builder.LIZJ = c1231430i2c;
        builder.LIZIZ = new ALambdaS930S0100000_46((DetailPagePanelParams) aLambdaS1012S0100000_26.l0, 407);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        DetailPagePanelFlow value;
        QLiveData<DetailPagePanelFlow> qLiveData;
        C2FeedArguments.Builder builder = (C2FeedArguments.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter((C0ME3) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter((InterfaceC2205021BBp) obj3, "<unused var>");
        C1229530hzY c1229530hzYLLIIIZ = ((DetailPagePanelParams) aLambdaS1012S0100000_26.l0).LLIIIZ();
        if (c1229530hzYLLIIIZ != null && (qLiveData = c1229530hzYLLIIIZ.l) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        builder.LJ = value;
        builder.LIZ = new ALambdaS930S0100000_46((DetailPagePanelParams) aLambdaS1012S0100000_26.l0, 411);
        C1231430i2c c1231430i2c = new C1231430i2c((DetailPagePanelParams) aLambdaS1012S0100000_26.l0);
        c1231430i2c.f = false;
        builder.LIZJ = c1231430i2c;
        AFLambdaS405S0000000_46 cardConfigBuilder = AFLambdaS405S0000000_46.get$arr$(154);
        Intrinsics.checkNotNullParameter(cardConfigBuilder, "cardConfigBuilder");
        builder.LIZIZ = cardConfigBuilder;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        View itemView = (View) obj2;
        C1203220hJ7 requirement = (C1203220hJ7) obj3;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(requirement, "requirement");
        SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
        searchAiModuleClickEvent.LJJI("button_type", "click_board_request");
        searchAiModuleClickEvent.LJLJL("help_me_write_panel");
        searchAiModuleClickEvent.LJJI("list_result_type", requirement.LIZJ());
        searchAiModuleClickEvent.post();
        ((AiInputCreationAssistantPresenter) aLambdaS1012S0100000_26.l0).k = new C1511005p3(QPresenterKt.getActivity((AiInputCreationAssistantPresenter) aLambdaS1012S0100000_26.l0), requirement, new ALambdaS143S0201000_26(requirement, (AiInputCreationAssistantPresenter) aLambdaS1012S0100000_26.l0, iIntValue, 1));
        C1511005p3 c1511005p3 = ((AiInputCreationAssistantPresenter) aLambdaS1012S0100000_26.l0).k;
        if (c1511005p3 != null) {
            c1511005p3.LIZ(itemView);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        String strOptString;
        Map<String, Object> map;
        InterfaceC1209360hT1 interfaceC1209360hT1;
        IMarkdownTextView markdownTextView = (IMarkdownTextView) obj;
        String link = (String) obj2;
        JSONObject jSONObject = (JSONObject) obj3;
        Intrinsics.checkNotNullParameter(markdownTextView, "markdownTextView");
        Intrinsics.checkNotNullParameter(link, "link");
        Map<String, Object> map2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("link_style");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "dot_line")) {
            Task.callInBackground(new ACallableS121S0200000_26(jSONObject, (AiTextMarkdownControlPresenter) aLambdaS1012S0100000_26.l0, 5));
        } else {
            SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
            searchResultClickEvent.LJLJL("click_bluelink");
            C1209290hSu c1209290hSu = (C1209290hSu) ((AiTextMarkdownControlPresenter) aLambdaS1012S0100000_26.l0).b;
            if (c1209290hSu != null) {
                map = c1209290hSu.e;
            } else {
                map = null;
            }
            searchResultClickEvent.LJJ(map, false);
            C1209290hSu c1209290hSu2 = (C1209290hSu) ((AiTextMarkdownControlPresenter) aLambdaS1012S0100000_26.l0).b;
            if (c1209290hSu2 != null) {
                map2 = c1209290hSu2.f;
            }
            searchResultClickEvent.LJJIIZ(map2);
            searchResultClickEvent.post();
        }
        C1209290hSu c1209290hSu3 = (C1209290hSu) ((AiTextMarkdownControlPresenter) aLambdaS1012S0100000_26.l0).b;
        if (c1209290hSu3 != null && (interfaceC1209360hT1 = c1209290hSu3.k) != null) {
            interfaceC1209360hT1.LIZIZ(markdownTextView, c1209290hSu3.b, link, jSONObject, c1209290hSu3.e, c1209290hSu3.g);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS1012S0100000_26 r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            android.view.View r10 = (android.view.View) r10
            java.lang.Number r11 = (java.lang.Number) r11
            r11.floatValue()
            java.lang.Number r12 = (java.lang.Number) r12
            float r8 = r12.floatValue()
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r7 = 0
            int r0 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            r6 = 1
            if (r0 >= 0) goto L28
            r5 = -1
        L19:
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler r0 = (com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler) r0
            X.0hfG r0 = r0.b
            java.lang.Object r2 = r0.getValue()
            com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
            int r0 = com.ss.android.ugc.aweme.discover.commodity.kiwifruit.KiwiFruitHandlerKt.LIZ
            goto L2a
        L28:
            r5 = 1
            goto L19
        L2a:
            int r0 = r2.getTotalScrollRange()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L4f
            float r1 = r2.getY()     // Catch: java.lang.Throwable -> L43
            int r0 = r2.getTotalScrollRange()     // Catch: java.lang.Throwable -> L43
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L43
            float r1 = r1 / r0
            float r0 = java.lang.Math.abs(r1)     // Catch: java.lang.Throwable -> L43
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 == 0) goto L4f
            goto L51
        L43:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.com5.kiw1.kiw2"
            java.lang.String r0 = "isexp12"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4f:
            r2 = 1
            goto L52
        L51:
            r2 = 0
        L52:
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler r0 = (com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler) r0
            X.0hfG r0 = r0.c
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            boolean r1 = r0.canScrollVertically(r5)
            boolean r0 = r10 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto La1
            boolean r0 = r10.canScrollVertically(r5)
        L6a:
            if (r2 == 0) goto L9f
            if (r1 != 0) goto L9f
            if (r0 != 0) goto L9f
            r2 = 0
        L71:
            int r0 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r0 <= 0) goto L9d
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler r0 = (com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler) r0
            com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout r0 = r0.getKiwiAppBar()
            int r0 = r0.getBottom()
            if (r0 == 0) goto L9d
            r1 = 1
        L84:
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler r0 = (com.ss.android.ugc.aweme.discover.commodity.kiwifruit.GridCommodityFruitHandler) r0
            com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel r0 = r0.getViewModel()
            boolean r0 = r0.isBehaviorExpand()
            if (r0 == 0) goto L9b
            if (r1 != 0) goto L9b
            if (r2 == 0) goto L9b
        L96:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L9b:
            r6 = 0
            goto L96
        L9d:
            r1 = 0
            goto L84
        L9f:
            r2 = 1
            goto L71
        La1:
            r0 = 0
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1012S0100000_26.invoke$0(kotlin.jvm.internal.ALambdaS1012S0100000_26, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS1012S0100000_26 r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            android.view.View r10 = (android.view.View) r10
            java.lang.Number r11 = (java.lang.Number) r11
            r11.floatValue()
            java.lang.Number r12 = (java.lang.Number) r12
            float r8 = r12.floatValue()
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r7 = 0
            int r0 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            r6 = 1
            if (r0 >= 0) goto L28
            r5 = -1
        L19:
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler r0 = (com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler) r0
            X.0EuY r0 = r0.D
            java.lang.Object r2 = r0.getValue()
            com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
            int r0 = com.ss.android.ugc.aweme.search.common.kiwifruit.KiwiFruitHandlerKt.LIZ
            goto L2a
        L28:
            r5 = 1
            goto L19
        L2a:
            int r0 = r2.getTotalScrollRange()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L4f
            float r1 = r2.getY()     // Catch: java.lang.Throwable -> L43
            int r0 = r2.getTotalScrollRange()     // Catch: java.lang.Throwable -> L43
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L43
            float r1 = r1 / r0
            float r0 = java.lang.Math.abs(r1)     // Catch: java.lang.Throwable -> L43
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 == 0) goto L4f
            goto L51
        L43:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.com.kiw1.kiw2"
            java.lang.String r0 = "isExpand"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4f:
            r2 = 1
            goto L52
        L51:
            r2 = 0
        L52:
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler r0 = (com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler) r0
            kotlin.Lazy r0 = r0.E
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            boolean r1 = r0.canScrollVertically(r5)
            boolean r0 = r10 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto L9f
            boolean r0 = r10.canScrollVertically(r5)
        L6a:
            if (r2 == 0) goto L9d
            if (r1 != 0) goto L9d
            if (r0 != 0) goto L9d
            r2 = 0
        L71:
            int r0 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r0 <= 0) goto L9b
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler r0 = (com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler) r0
            com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout r0 = r0.LIZIZ()
            int r0 = r0.getBottom()
            if (r0 == 0) goto L9b
            r1 = 1
        L84:
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler r0 = (com.ss.android.ugc.aweme.search.common.kiwifruit.GridCommodityFruitHandler) r0
            com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel r0 = r0.k
            boolean r0 = r0.isBehaviorExpand()
            if (r0 == 0) goto L99
            if (r1 != 0) goto L99
            if (r2 == 0) goto L99
        L94:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L99:
            r6 = 0
            goto L94
        L9b:
            r1 = 0
            goto L84
        L9d:
            r2 = 1
            goto L71
        L9f:
            r0 = 0
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1012S0100000_26.invoke$11(kotlin.jvm.internal.ALambdaS1012S0100000_26, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iIntValue;
        NextLiveData<Integer> nextLiveData;
        Integer value;
        PhotoSearchAppbarLayout photoSearchAppbarLayout;
        View target = (View) obj;
        ((Number) obj2).floatValue();
        float fFloatValue = ((Number) obj3).floatValue();
        Intrinsics.checkNotNullParameter(target, "target");
        VisualSearchBehavior<?> visualSearchBehavior = ((VisualSearchResultMainFragment) aLambdaS1012S0100000_26.l0).F;
        Integer numValueOf = null;
        if (visualSearchBehavior != null) {
            numValueOf = Integer.valueOf(visualSearchBehavior.k);
        }
        boolean z5 = true;
        boolean z6 = false;
        if (numValueOf != null && numValueOf.intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        AppBarLayout appBarLayout = ((VisualSearchResultMainFragment) aLambdaS1012S0100000_26.l0).w;
        if ((appBarLayout instanceof PhotoSearchAppbarLayout) && (photoSearchAppbarLayout = (PhotoSearchAppbarLayout) appBarLayout) != null && !photoSearchAppbarLayout.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z7 = !z2;
        if (((VisualSearchResultMainFragment) aLambdaS1012S0100000_26.l0).HV()) {
            AbstractC1190590gyk abstractC1190590gyk = (AbstractC1190590gyk) ((VisualSearchResultMainFragment) aLambdaS1012S0100000_26.l0).M.getValue();
            if (abstractC1190590gyk != null && (nextLiveData = abstractC1190590gyk.b) != null && (value = nextLiveData.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            if (target instanceof C1217090hfU) {
                return Boolean.TRUE;
            }
            if ((target instanceof RecyclerView) && iIntValue > 0 && fFloatValue < 0.0f && z) {
                return Boolean.TRUE;
            }
        }
        if ((target instanceof RecyclerView) && z) {
            if (fFloatValue < 0.0f && target.canScrollVertically(-1)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (fFloatValue > 0.0f && target.canScrollVertically(1)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z3 && !z4 && z7) {
                z5 = false;
            }
            z6 = z5;
            if (z6 && z7) {
                ((VisualSearchResultMainFragment) aLambdaS1012S0100000_26.l0).JV();
            }
        }
        return Boolean.valueOf(z6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        C2FeedArguments.Builder assembleC2Feed = (C2FeedArguments.Builder) obj;
        C0ME3 archContext = (C0ME3) obj2;
        InterfaceC2205021BBp pageContext = (InterfaceC2205021BBp) obj3;
        Intrinsics.checkNotNullParameter(assembleC2Feed, "$this$assembleC2Feed");
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        CommonInterestTab commonInterestTab = (CommonInterestTab) aLambdaS1012S0100000_26.l0;
        InterestRepository interestRepository = new InterestRepository(commonInterestTab.LIZ, new ALambdaS857S0100000_26(commonInterestTab, 351));
        assembleC2Feed.getClass();
        assembleC2Feed.LIZLLL = interestRepository;
        C1231630i2w param = ((CommonInterestTab) aLambdaS1012S0100000_26.l0).LIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        final Map<String, String> mapLIZ = C1231620i2v.LIZ(param);
        final boolean z = !Intrinsics.areEqual(param.LIZLLL, param.LJI.LIZJ());
        C2MobEventName c2MobEventName = C2MobEventName.ENTER_DUAL_SCENE;
        final String str = param.LIZ;
        final String str2 = param.LIZIZ;
        C2MobEventName c2MobEventName2 = C2MobEventName.EXIT_DUAL_SCENE;
        final String str3 = param.LIZ;
        final String str4 = param.LIZJ;
        C2MobEventName c2MobEventName3 = C2MobEventName.FEED_CLIENT_SHOW;
        final String str5 = param.LIZ;
        C2MobEventName c2MobEventName4 = C2MobEventName.FEED_CLIENT_CLICK;
        final String str6 = param.LIZ;
        C2MobEventName c2MobEventName5 = C2MobEventName.DUAL_SCENE_SLIDE;
        final String str7 = param.LIZ;
        final Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(c2MobEventName, new AbstractC20294214Mf(str, str2) { // from class: X.0i2n
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj4) {
                return MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", this.LIZ), TuplesKt.to("enter_from", this.LIZIZ));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.ENTER_DUAL_SCENE);
                Intrinsics.checkNotNullParameter(str, "enterMethod");
                Intrinsics.checkNotNullParameter(str2, "enterFrom");
                this.LIZ = str;
                this.LIZIZ = str2;
            }
        }), TuplesKt.to(c2MobEventName2, new AbstractC20294214Mf(str3, str4) { // from class: X.0i2o
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj4) {
                return MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", this.LIZ), TuplesKt.to("enter_from", this.LIZIZ));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.EXIT_DUAL_SCENE);
                Intrinsics.checkNotNullParameter(str3, "enterMethod");
                Intrinsics.checkNotNullParameter(str4, "enterFrom");
                this.LIZ = str3;
                this.LIZIZ = str4;
            }
        }), TuplesKt.to(c2MobEventName3, new AbstractC20294014Md(str5) { // from class: X.0i2f
            public final String LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.FEED_CLIENT_SHOW);
                Intrinsics.checkNotNullParameter(str5, "enterMethod");
                this.LIZ = str5;
            }

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj4) {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", this.LIZ));
            }
        }), TuplesKt.to(c2MobEventName4, new AbstractC20294014Md(str6) { // from class: X.0i2e
            public final String LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.FEED_CLIENT_CLICK);
                Intrinsics.checkNotNullParameter(str6, "enterMethod");
                this.LIZ = str6;
            }

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj4) {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", this.LIZ));
            }
        }), TuplesKt.to(c2MobEventName5, new AbstractC20294214Mf(str7) { // from class: X.0i2p
            public final String LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.DUAL_SCENE_SLIDE);
                Intrinsics.checkNotNullParameter(str7, "enterMethod");
                this.LIZ = str7;
            }

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj4) {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", this.LIZ));
            }
        }));
        assembleC2Feed.LIZJ = new C1231650i2y(z, mapLIZ, mapMapOf) { // from class: X.0i2q
            public final boolean g;
            public final Map<String, String> h;

            @Override // X.C1231650i2y
            public final Map<String, String> LIZIZ(C1BBY pageMobInfo) {
                Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
                return this.h;
            }

            @Override // X.C1231650i2y
            public final boolean LJ(String eventName, C1BBY pageMobInfo) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
                if (!this.g) {
                    return false;
                }
                if (!TextUtils.equals(eventName, "enter_dual_scene") && !TextUtils.equals(eventName, "exit_dual_scene")) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mapMapOf, 0, 26);
                Intrinsics.checkNotNullParameter(mapLIZ, "commonParams");
                Intrinsics.checkNotNullParameter(mapMapOf, "customizedMobEvent");
                this.g = z;
                this.h = mapLIZ;
            }
        };
        archContext.WE0(Reflection.getOrCreateKotlinClass(C1230110i0U.class), archContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26((CommonInterestTab) aLambdaS1012S0100000_26.l0, 220));
        AFLambdaS405S0000000_46 pageConfigBuilder = AFLambdaS405S0000000_46.get$arr$(186);
        Intrinsics.checkNotNullParameter(pageConfigBuilder, "pageConfigBuilder");
        assembleC2Feed.LIZ = pageConfigBuilder;
        assembleC2Feed.LIZIZ = new ALambdaS917S0100000_33((CommonInterestTab) aLambdaS1012S0100000_26.l0, 329);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1012S0100000_26 aLambdaS1012S0100000_26, Object obj, Object obj2, Object obj3) {
        String enterFrom;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        int iIntValue = ((Number) obj).intValue();
        View itemView = (View) obj2;
        C1203220hJ7 requirement = (C1203220hJ7) obj3;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(requirement, "requirement");
        SearchAiModuleClickEvent searchAiModuleClickEvent = new SearchAiModuleClickEvent();
        searchAiModuleClickEvent.LJJI("button_type", "click_board_request");
        SearchAiViewModel viewModel = ((CreationAssistantPanel) aLambdaS1012S0100000_26.l0).getViewModel();
        String str = null;
        if (viewModel != null && (c1202560hI3 = viewModel.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchAiModuleClickEvent.LJJIJIIJI(enterFrom);
        searchAiModuleClickEvent.LJLJL("help_me_write_panel");
        if (((CreationAssistantPanel) aLambdaS1012S0100000_26.l0).getViewModel() != null) {
            str = "ai_chat";
        }
        searchAiModuleClickEvent.LJLJLJ(str);
        searchAiModuleClickEvent.LJJI("list_result_type", requirement.LIZJ());
        searchAiModuleClickEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c403345", ((CreationAssistantPanel) aLambdaS1012S0100000_26.l0).getViewModel()));
        searchAiModuleClickEvent.post();
        CreationAssistantPanel creationAssistantPanel = (CreationAssistantPanel) aLambdaS1012S0100000_26.l0;
        Context context = ((CreationAssistantPanel) aLambdaS1012S0100000_26.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        creationAssistantPanel.e = new C1511005p3(context, requirement, new ALambdaS143S0201000_26(requirement, (CreationAssistantPanel) aLambdaS1012S0100000_26.l0, iIntValue, 0));
        C1511005p3 c1511005p3 = ((CreationAssistantPanel) aLambdaS1012S0100000_26.l0).e;
        if (c1511005p3 != null) {
            c1511005p3.LIZ(itemView);
        }
        return Unit.INSTANCE;
    }
}
