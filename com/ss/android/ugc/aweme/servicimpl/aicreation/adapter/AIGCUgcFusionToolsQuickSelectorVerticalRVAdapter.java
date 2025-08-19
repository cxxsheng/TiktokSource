package com.ss.android.ugc.aweme.servicimpl.aicreation.adapter;

import X.C0GQU;
import X.C1898770zOy;
import X.C419480GQd;
import X.C419560GQl;
import X.InterfaceC419670GQw;
import Y.ACListenerS4S0301000_9;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C0GQU a;
    public final Function1<InterfaceC419670GQw, Unit> b;
    public final Function0<Boolean> c;
    public final Function1<Boolean, Unit> d;
    public final Function1<Boolean, Unit> e;
    public final List<InterfaceC419670GQw> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.c.invoke().booleanValue()) {
            return ((ArrayList) this.f).size() + 1;
        }
        return ((ArrayList) this.f).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == ((ArrayList) this.f).size()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0BQx
            public long a;

            public final boolean LLJJIJIL(LinearLayoutManager linearLayoutManager) {
                boolean z;
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null && adapter.getItemCount() == 0) {
                    return true;
                }
                if (linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zCanScrollVertically = recyclerView.canScrollVertically(-1);
                if (z && !zCanScrollVertically) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                LinearLayoutManager linearLayoutManager;
                boolean z;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && i == 0) {
                    this.b.d.invoke(Boolean.valueOf(!LLJJIJIL(linearLayoutManager)));
                    Function1<Boolean, Unit> function1 = this.b.e;
                    if (this.b.getItemViewType(linearLayoutManager.findLastVisibleItemPosition()) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    function1.invoke(Boolean.valueOf(!z));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                boolean z;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, i, i2);
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.a > 100) {
                    this.b.d.invoke(Boolean.valueOf(!LLJJIJIL(linearLayoutManager)));
                    Function1<Boolean, Unit> function1 = this.b.e;
                    if (this.b.getItemViewType(linearLayoutManager.findLastVisibleItemPosition()) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    function1.invoke(Boolean.valueOf(!z));
                    this.a = jCurrentTimeMillis;
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0233, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0GSU
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0234, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new AIGCUgcFusionToolsQuickSelectorViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    public final class AIGCUgcFusionToolsQuickSelectorViewHolder extends RecyclerView.ViewHolder {
        public final SmartImageView a;
        public final View b;
        public final View c;
        public final Lazy d;
        public final /* synthetic */ AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AIGCUgcFusionToolsQuickSelectorViewHolder(AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.e = aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter;
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.aem);
            View view = null;
            if (smartImageView != null) {
                smartImageView.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                smartImageView = null;
            }
            this.a = smartImageView;
            this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.aen);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.aeo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f060354), 0});
                float fApplyDimension = TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            this.c = view;
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 381));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        List<String> urlListImpl;
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.f).size()) {
            AIGCUgcFusionToolsQuickSelectorViewHolder aIGCUgcFusionToolsQuickSelectorViewHolder = (AIGCUgcFusionToolsQuickSelectorViewHolder) holder;
            InterfaceC419670GQw data = (InterfaceC419670GQw) ((ArrayList) this.f).get(i);
            aIGCUgcFusionToolsQuickSelectorViewHolder.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            if (((ArrayList) aIGCUgcFusionToolsQuickSelectorViewHolder.e.f).size() == 1) {
                View itemView = aIGCUgcFusionToolsQuickSelectorViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            } else {
                View itemView2 = aIGCUgcFusionToolsQuickSelectorViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                ViewGroup.LayoutParams layoutParams2 = itemView2.getLayoutParams();
                if (layoutParams2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView2, marginLayoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            View itemView3 = aIGCUgcFusionToolsQuickSelectorViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView3, new ACListenerS4S0301000_9(itemView3, aIGCUgcFusionToolsQuickSelectorViewHolder.e, data, i, 0));
            if (data instanceof C419480GQd) {
                View view = aIGCUgcFusionToolsQuickSelectorViewHolder.c;
                if (view != null) {
                    view.setVisibility(0);
                }
                aIGCUgcFusionToolsQuickSelectorViewHolder.b.setVisibility(0);
                C419480GQd c419480GQd = (C419480GQd) data;
                int taskStatusImpl = c419480GQd.a.getTaskStatusImpl();
                if (taskStatusImpl != AiPortraitTaskStatusEnum.AiPortraitFinished.getValue() && taskStatusImpl != AiPortraitTaskStatusEnum.AiPortraitFailed.getValue()) {
                    if (taskStatusImpl == AiPortraitTaskStatusEnum.AiPortraitRunning.getValue()) {
                        int modelUserTypeImpl = c419480GQd.a.getModelUserTypeImpl();
                        if (modelUserTypeImpl != 0) {
                            if (modelUserTypeImpl != 1) {
                                i2 = R.drawable.__res_0x7f08036c;
                            } else {
                                i2 = R.drawable.__res_0x7f08036a;
                            }
                        } else {
                            i2 = R.drawable.__res_0x7f08036b;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i2);
                        lightenImageRequestBuilderLoad.into(aIGCUgcFusionToolsQuickSelectorViewHolder.a);
                        lightenImageRequestBuilderLoad.display();
                        return;
                    }
                    return;
                }
                UrlStruct coverImpl = c419480GQd.a.getCoverImpl();
                if (coverImpl == null || (urlListImpl = coverImpl.getUrlListImpl()) == null) {
                    return;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(urlListImpl));
                lightenImageRequestBuilderLoad2.LJIIZILJ = (Drawable) aIGCUgcFusionToolsQuickSelectorViewHolder.d.getValue();
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.into(aIGCUgcFusionToolsQuickSelectorViewHolder.a);
                lightenImageRequestBuilderLoad2.display();
                return;
            }
            if (!(data instanceof C419560GQl)) {
                return;
            }
            View view2 = aIGCUgcFusionToolsQuickSelectorViewHolder.c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            aIGCUgcFusionToolsQuickSelectorViewHolder.b.setVisibility(8);
            if (aIGCUgcFusionToolsQuickSelectorViewHolder.a == null) {
                return;
            }
            String path = ((C419560GQl) data).a.getPath();
            SmartImageView smartImageView = aIGCUgcFusionToolsQuickSelectorViewHolder.a;
            if (FileAdapterUtils.LJIJJLI(path)) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(path);
                lightenImageRequestBuilderLoad3.LJIIZILJ = (Drawable) aIGCUgcFusionToolsQuickSelectorViewHolder.d.getValue();
                lightenImageRequestBuilderLoad3.with(aIGCUgcFusionToolsQuickSelectorViewHolder.itemView.getContext());
                lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad3.into(smartImageView);
                lightenImageRequestBuilderLoad3.display();
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(C1898770zOy.LIZ(path, true));
            lightenImageRequestBuilderLoad4.LJIIZILJ = (Drawable) aIGCUgcFusionToolsQuickSelectorViewHolder.d.getValue();
            lightenImageRequestBuilderLoad4.with(aIGCUgcFusionToolsQuickSelectorViewHolder.itemView.getContext());
            lightenImageRequestBuilderLoad4.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad4.into(smartImageView);
            lightenImageRequestBuilderLoad4.display();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter(C0GQU mob, Function1<? super InterfaceC419670GQw, Unit> onClickItem, Function0<Boolean> showFooterViewProvider, Function1<? super Boolean, Unit> showQuickSelectorTopMask, Function1<? super Boolean, Unit> showQuickSelectorBottomMask) {
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
        Intrinsics.checkNotNullParameter(showFooterViewProvider, "showFooterViewProvider");
        Intrinsics.checkNotNullParameter(showQuickSelectorTopMask, "showQuickSelectorTopMask");
        Intrinsics.checkNotNullParameter(showQuickSelectorBottomMask, "showQuickSelectorBottomMask");
        this.a = mob;
        this.b = onClickItem;
        this.c = showFooterViewProvider;
        this.d = showQuickSelectorTopMask;
        this.e = showQuickSelectorBottomMask;
        this.f = new ArrayList();
    }
}
