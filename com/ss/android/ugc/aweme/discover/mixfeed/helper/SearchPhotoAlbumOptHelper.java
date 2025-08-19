package com.ss.android.ugc.aweme.discover.mixfeed.helper;

import X.C05NV;
import X.C0G0D;
import X.C1675830tbO;
import X.C21629419e5;
import X.C21629519e6;
import X.C841900Wtd;
import X.C860260Xi9;
import X.C861580XkH;
import X.C871120Xzf;
import X.C871160Xzj;
import X.InterfaceC871420Y0j;
import X.RunnableC871070Xza;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S0101000_2;
import Y.ASListenerS2S0000000_6;
import android.content.Context;
import android.content.res.Resources;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumGridType;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumJumpStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.discover.widget.SearchFlexLayoutConfig;
import com.ss.android.ugc.aweme.discover.widget.SearchHorizontalSlideAlbumLayout;
import com.ss.android.ugc.aweme.discover.widget.SearchNewFlexLayout;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.DampReboundEdgeEffectFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.view.SearchRoundImageView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS597S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbumOptHelper {
    public static final /* synthetic */ int LIZIZ = 0;
    public int LIZ;

    public static void LIZLLL(SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout, Aweme aweme) {
        Integer numValueOf;
        RecyclerView slideRecyclerView;
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        Object obj = null;
        if (searchHorizontalSlideAlbumLayout != null && (slideRecyclerView = searchHorizontalSlideAlbumLayout.getSlideRecyclerView()) != null && (layoutManager = slideRecyclerView.getLayoutManager()) != null && (childAt = layoutManager.getChildAt(0)) != null) {
            numValueOf = Integer.valueOf(childAt.getLeft());
            Object tag = childAt.getTag();
            if (tag instanceof Integer) {
                obj = tag;
            }
        } else {
            numValueOf = null;
        }
        if (aweme != null) {
            aweme.putOtherParams("search_photo_position_and_offset", new Pair(obj, numValueOf));
        }
    }

    public static void LJ(SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout, Aweme aweme) {
        Pair pair;
        if (aweme != null && (pair = (Pair) aweme.getOtherParam("search_photo_position_and_offset")) != null) {
            Integer num = (Integer) pair.getFirst();
            Integer num2 = (Integer) pair.getSecond();
            if (searchHorizontalSlideAlbumLayout != null && num2 != null && num != null) {
                searchHorizontalSlideAlbumLayout.LIZ(num.intValue(), num2.intValue());
            }
        }
    }

    public final void LIZ(SearchNewFlexLayout searchNewFlexLayout, final Aweme aweme, final Context context, final Function2<? super Integer, ? super View, Unit> function2) {
        boolean z;
        boolean z2;
        List<ImageUrlStruct> list;
        List<ImageUrlStruct> list2;
        int size;
        if (searchNewFlexLayout == null || context == null) {
            return;
        }
        SearchFlexLayoutConfig searchFlexLayoutConfig = new SearchFlexLayoutConfig();
        int i = 3;
        if (aweme != null && (list2 = aweme.images) != null && (size = list2.size()) < 3) {
            i = size;
        }
        searchFlexLayoutConfig.LIZIZ = i;
        searchFlexLayoutConfig.LIZLLL = 2.0f;
        searchFlexLayoutConfig.LJII = 8;
        Lazy lazy = SearchAlbumGridType.LIZ;
        int i2 = 2;
        if (((Number) lazy.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        searchFlexLayoutConfig.LIZJ = z;
        if (((Number) lazy.getValue()).intValue() != 0 && ((Number) lazy.getValue()).intValue() != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        searchFlexLayoutConfig.LIZ = z2;
        if (((Number) lazy.getValue()).intValue() != 1) {
            i2 = -1;
        }
        searchFlexLayoutConfig.LJIIIIZZ = i2;
        searchNewFlexLayout.setConfig(searchFlexLayoutConfig);
        searchNewFlexLayout.setSearchFlexItem(new C05NV() { // from class: X.0XzZ
            @Override // X.C05NV
            public final View LIZ(int i3) throws Resources.NotFoundException {
                List<ImageUrlStruct> list3;
                ImageUrlStruct imageUrlStruct;
                Aweme aweme2 = aweme;
                if (aweme2 != null && (list3 = aweme2.images) != null && (imageUrlStruct = list3.get(i3)) != null) {
                    SearchRoundImageView searchRoundImageView = new SearchRoundImageView(context);
                    this.getClass();
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUri(imageUrlStruct.uri);
                    urlModel.setUrlList(imageUrlStruct.urlList);
                    urlModel.setWidth(Integer.valueOf(imageUrlStruct.width));
                    urlModel.setHeight(Integer.valueOf(imageUrlStruct.height));
                    FrescoHelper.LIZJ(searchRoundImageView, urlModel);
                    searchRoundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    searchRoundImageView.setRadius(0.0f);
                    searchRoundImageView.setDrawOutline(true);
                    searchRoundImageView.setBackgroundResource(R.color.__res_0x7f060040);
                    searchRoundImageView.setOutlineColor(R.color.__res_0x7f060040);
                    searchRoundImageView.setDrawDiffCorners(true);
                    return searchRoundImageView;
                }
                return new View(context);
            }

            @Override // X.C05NV
            public final void LIZIZ(int i3, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ = i3;
                Function2<Integer, View, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(i3), view);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchNewFlexLayout, new ACListenerS40S0100000_2(function2, 1853));
        if (aweme != null) {
            list = aweme.images;
        } else {
            list = null;
        }
        searchNewFlexLayout.LJIIJJI(C0G0D.LIZIZ(list));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Xzg] */
    public final void LIZIZ(SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout, final Aweme aweme, Context context, Function2<? super Integer, ? super View, Unit> function2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (searchHorizontalSlideAlbumLayout == null || context == null) {
            return;
        }
        ViewExtensionKt.setMargin(searchHorizontalSlideAlbumLayout, -1, -1, -1, -1);
        ViewGroup.LayoutParams layoutParams = searchHorizontalSlideAlbumLayout.getLayoutParams();
        List<ImageUrlStruct> list = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchHorizontalSlideAlbumLayout, marginLayoutParams);
        }
        final ALambdaS597S0200000_21 aLambdaS597S0200000_21 = new ALambdaS597S0200000_21(this, (SearchPhotoAlbumOptHelper) function2, (Function2<? super Integer, ? super View, Unit>) 3);
        searchHorizontalSlideAlbumLayout.a = aweme;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(searchHorizontalSlideAlbumLayout);
        if (aweme != null) {
            list = aweme.images;
        }
        final List listLIZIZ = C0G0D.LIZIZ(list);
        searchHorizontalSlideAlbumLayout.c = new RecyclerView.Adapter<C871160Xzj>(listLIZIZ, aLambdaS597S0200000_21) { // from class: X.0Xzg
            public final List<ImageUrlStruct> a;
            public final Function2<Integer, View, Unit> b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                ImageUrlStruct imageUrlStruct = this.a.get(i);
                if (imageUrlStruct.width / imageUrlStruct.height <= 1.0f) {
                    return 1;
                }
                return 2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(listLIZIZ, "data");
                this.a = listLIZIZ;
                this.b = aLambdaS597S0200000_21;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3171, parent, false);
                if (i == 1) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    final Function2<Integer, View, Unit> function22 = this.b;
                    return new C871160Xzj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function22) { // from class: X.0Xzi
                        @Override // X.C871160Xzj
                        public final void h2(SearchRoundImageView searchImageView) {
                            Intrinsics.checkNotNullParameter(searchImageView, "searchImageView");
                            searchImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            searchImageView.getLayoutParams().width = (int) (C850710XIs.LIZIZ(202) * 0.75f);
                            searchImageView.requestLayout();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function22);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        }
                    };
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                final Function2<Integer, View, Unit> function23 = this.b;
                return new C871160Xzj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function23) { // from class: X.0Xzh
                    @Override // X.C871160Xzj
                    public final void h2(SearchRoundImageView searchImageView) {
                        Intrinsics.checkNotNullParameter(searchImageView, "searchImageView");
                        searchImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        searchImageView.getLayoutParams().width = (int) (C850710XIs.LIZIZ(202) * 1.3333334f);
                        searchImageView.requestLayout();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function23);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
                C871160Xzj holder = (C871160Xzj) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                ImageUrlStruct imageUrlStruct = this.a.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(imageUrlStruct, "imageUrlStruct");
                holder.itemView.setTag(Integer.valueOf(i));
                SearchRoundImageView searchRoundImageView = holder.b;
                if (searchRoundImageView != null) {
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUri(imageUrlStruct.uri);
                    urlModel.setUrlList(imageUrlStruct.urlList);
                    urlModel.setWidth(Integer.valueOf(imageUrlStruct.width));
                    urlModel.setHeight(Integer.valueOf(imageUrlStruct.height));
                    FrescoHelper.LIZJ(searchRoundImageView, urlModel);
                    holder.h2(searchRoundImageView);
                    searchRoundImageView.setRadius(8.0f);
                    searchRoundImageView.setDrawOutline(true);
                    searchRoundImageView.setOutlineColor(R.color.__res_0x7f060040);
                    searchRoundImageView.setBackgroundResource(R.color.__res_0x7f060040);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchRoundImageView, new ACListenerS7S0101000_2(i, holder, 23));
                }
            }
        };
        RecyclerView recyclerView = new RecyclerView(searchHorizontalSlideAlbumLayout.getContext());
        final Context context2 = recyclerView.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context2) { // from class: com.ss.android.ugc.aweme.discover.widget.SearchHorizontalSlideAlbumLayout$bindRecyclerView$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                List<ImageUrlStruct> list2;
                Aweme aweme2 = aweme;
                if (aweme2 != null) {
                    list2 = aweme2.images;
                } else {
                    list2 = null;
                }
                if (C0G0D.LIZIZ(list2).size() == 1) {
                    return false;
                }
                return super.canScrollHorizontally();
            }
        };
        linearLayoutManager.setInitialPrefetchItemCount(3);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(searchHorizontalSlideAlbumLayout.c);
        recyclerView.setEdgeEffectFactory(new DampReboundEdgeEffectFactory());
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setClipChildren(false);
        recyclerView.setClipToPadding(false);
        float f = 16;
        recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        recyclerView.addOnScrollListener(new ASListenerS2S0000000_6(1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new RecyclerView.LayoutParams(-1, -2));
        searchHorizontalSlideAlbumLayout.b = recyclerView;
        searchHorizontalSlideAlbumLayout.addView(recyclerView);
    }

    public final void onPhotosChangeEvent(View view, C861580XkH event, SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout, Aweme aweme, final InterfaceC871420Y0j interfaceC871420Y0j) {
        String aid;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            if (SearchAlbumStyleAB.LJ() && searchHorizontalSlideAlbumLayout != null) {
                searchHorizontalSlideAlbumLayout.LIZ(event.LIZJ, 0);
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Xzd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC871420Y0j interfaceC871420Y0j2 = interfaceC871420Y0j;
                    if (interfaceC871420Y0j2 != null) {
                        interfaceC871420Y0j2.onEvent(PopularRecommendEvent.NATIVE_REQUEST, null);
                    }
                }
            });
        }
    }

    public final void onGridVideoEvent(View view, C21629419e5 event, SearchNewFlexLayout searchNewFlexLayout, Aweme aweme, final InterfaceC871420Y0j interfaceC871420Y0j) {
        String aid;
        Integer num;
        String aid2;
        String aid3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        if (searchNewFlexLayout != null && SearchAlbumJumpStyleAB.LIZ() && event.LIZ == 74) {
            String str = event.LJJIIZI;
            String aid4 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                Object obj = event.LIZIZ;
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    if (num.intValue() > 8) {
                        num = 8;
                    }
                    View viewFindViewWithTag = searchNewFlexLayout.findViewWithTag(num);
                    if (viewFindViewWithTag != null) {
                        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                            aid3 = aweme.getAid();
                        } else {
                            aid2 = null;
                            aid3 = null;
                        }
                        SlidesStaggerScaleAnimStore.LJII(aid2, aid3, viewFindViewWithTag, false, false, null);
                    }
                    if (aweme != null) {
                        aid4 = aweme.getAid();
                    }
                    EventBusWrapper.post(new C871120Xzf(aid4));
                } else {
                    if (aweme != null) {
                        aid4 = aweme.getAid();
                    }
                    EventBusWrapper.post(new C871120Xzf(aid4));
                }
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Xzc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC871420Y0j interfaceC871420Y0j2 = interfaceC871420Y0j;
                        if (interfaceC871420Y0j2 != null) {
                            interfaceC871420Y0j2.onEvent(PopularRecommendEvent.NATIVE_REQUEST, null);
                        }
                    }
                });
            }
        }
    }

    public final void onSlideVideoEvent(View view, C21629419e5 event, final SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout, final Aweme aweme, final InterfaceC871420Y0j interfaceC871420Y0j) {
        final int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        if (searchHorizontalSlideAlbumLayout != null && SearchAlbumJumpStyleAB.LIZ() && event.LIZ == 74) {
            String str = event.LJJIIZI;
            String aid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (Intrinsics.areEqual(str, aid)) {
                Object obj = event.LIZIZ;
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = this.LIZ;
                }
                searchHorizontalSlideAlbumLayout.LIZ(iIntValue, 0);
                if (ViewCompat.isLaidOut(searchHorizontalSlideAlbumLayout) && !searchHorizontalSlideAlbumLayout.isLayoutRequested()) {
                    TimonTransmit.android_view_View_postDelayed(searchHorizontalSlideAlbumLayout, new RunnableC871070Xza(searchHorizontalSlideAlbumLayout, iIntValue, aweme), 100L);
                } else {
                    searchHorizontalSlideAlbumLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Xzb
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            view2.removeOnLayoutChangeListener(this);
                            SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout2 = searchHorizontalSlideAlbumLayout;
                            TimonTransmit.android_view_View_postDelayed(searchHorizontalSlideAlbumLayout2, new RunnableC871070Xza(searchHorizontalSlideAlbumLayout2, iIntValue, aweme), 100L);
                        }
                    });
                }
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Xze
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC871420Y0j interfaceC871420Y0j2 = interfaceC871420Y0j;
                        if (interfaceC871420Y0j2 != null) {
                            interfaceC871420Y0j2.onEvent(PopularRecommendEvent.NATIVE_REQUEST, null);
                        }
                    }
                });
            }
        }
    }

    public final void onVideoEvent(View view, C21629419e5 event, SearchNewFlexLayout searchNewFlexLayout, SearchHorizontalSlideAlbumLayout searchHorizontalSlideAlbumLayout, Aweme aweme, InterfaceC871420Y0j interfaceC871420Y0j) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        String aid = null;
        if (i != 21) {
            if (i == 74) {
                String str = event.LJJIIZI;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid)) {
                    if (SearchAlbumStyleAB.LIZLLL()) {
                        onGridVideoEvent(view, event, searchNewFlexLayout, aweme, interfaceC871420Y0j);
                        return;
                    } else {
                        onSlideVideoEvent(view, event, searchHorizontalSlideAlbumLayout, aweme, interfaceC871420Y0j);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (!MixSearchReRankExperiment.LIZ() || event.LJIILL) {
            return;
        }
        String str2 = event.LJJIIZI;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (!Intrinsics.areEqual(str2, aid) || !SearchAlbumStyleAB.LJ() || searchHorizontalSlideAlbumLayout == null) {
            return;
        }
        searchHorizontalSlideAlbumLayout.LIZ(this.LIZ, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(SearchPhotoAlbumOptHelper searchPhotoAlbumOptHelper, View rootView, View view, Aweme aweme, Context context, ItemMobParam itemMobParam, Integer num, IPlayerManager iPlayerManager, Boolean bool, String str, Function0 function0, int i) throws JSONException {
        boolean z;
        C1675830tbO c1675830tbOLIZ;
        String str2;
        String str3;
        int iIntValue;
        String aid;
        String str4;
        String str5;
        String str6;
        String aid2;
        AFLambdaS319S0000000_21 aFLambdaS319S0000000_21 = function0;
        Boolean bool2 = bool;
        String str7 = str;
        IPlayerManager iPlayerManager2 = iPlayerManager;
        if ((i & 32) != 0) {
            num = null;
        }
        if ((i & 64) != 0) {
            iPlayerManager2 = null;
        }
        if ((i & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 256) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i & 512) != 0) {
            str7 = null;
        }
        if ((i & 1024) != 0) {
            aFLambdaS319S0000000_21 = AFLambdaS319S0000000_21.get$arr$(255);
        }
        searchPhotoAlbumOptHelper.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C21629519e6.LJJJIL(aweme) && !NoDoubleClickUtils.isDoubleClick(rootView) && (c1675830tbOLIZ = C860260Xi9.LIZ(context)) != 0) {
            c1675830tbOLIZ.LIZIZ = aweme;
            if (str7 == null) {
                str7 = "general_search";
            }
            if (itemMobParam != null) {
                str2 = itemMobParam.LJIIL;
            } else {
                str2 = null;
            }
            JSONObject jSONObject = new JSONObject();
            if (itemMobParam != null) {
                try {
                    str3 = itemMobParam.LJIIL;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.h.sea373", "enins19det", "org/json/JSONException", ProfileManager.VERSION);
                }
            } else {
                str3 = null;
            }
            jSONObject.putOpt("search_id", str3);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            jSONObject.putOpt("search_result_id", aid);
            if (itemMobParam != null) {
                str4 = itemMobParam.LJFF;
            } else {
                str4 = null;
            }
            jSONObject.putOpt("search_keyword", str4);
            jSONObject.putOpt("enter_from", "general_search");
            jSONObject.putOpt("is_fullscreen", ProfileManager.VERSION);
            if (itemMobParam != null) {
                str5 = itemMobParam.LJIIL;
            } else {
                str5 = null;
            }
            jSONObject.putOpt("outer_search_id", str5);
            if (itemMobParam != null) {
                str6 = itemMobParam.LJFF;
            } else {
                str6 = null;
            }
            jSONObject.putOpt("outer_search_keyword", str6);
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            jSONObject.put("outer_search_result_id", aid2);
            C1675830tbO.LJFF(c1675830tbOLIZ, str7, "click", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 1424, str2, null, BalanceExecutionNormalLow.ID);
            C1675830tbO.LJ(c1675830tbOLIZ, Boolean.valueOf(z), Boolean.TRUE, bool2, null, null, null, null, null, 248);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = searchPhotoAlbumOptHelper.LIZ;
            }
            c1675830tbOLIZ.LJIILLIIL = iIntValue;
            c1675830tbOLIZ.LJIJI = iPlayerManager2;
            c1675830tbOLIZ.LJIJJ = null;
            c1675830tbOLIZ.LIZLLL(view, aFLambdaS319S0000000_21);
        }
    }
}
