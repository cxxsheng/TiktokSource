package com.ss.android.ugc.aweme.commerce.sdk.tagdetail;

import X.AbstractC336600D1j;
import X.C047S;
import X.C05X4;
import X.C05X6;
import X.C0EQB;
import X.C104C;
import X.C1392005Qd;
import X.C20628315h0;
import X.C20628915h6;
import X.C20630015hH;
import X.C20630915hQ;
import X.C20631515hW;
import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailPerformanceMonitorKt;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api.TagDetailApi;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api.TagDetailRelatedProductResponse;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailState;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.HorizontalOverScrollLayout;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.ProductCardView;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.TagDetailCollectionButton;
import com.ss.android.ugc.aweme.commerce.sdk.widget.flow.TagFlowLayout;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.ALambdaS108S0110000_42;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes38.dex */
public final class TageDetailHeaderFragment extends AbstractC336600D1j {
    public View d;
    public final Lazy e;
    public SimpleDraweeView f;
    public TextView g;
    public TextView h;
    public RelativeLayout j;
    public TextView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f9114m;
    public FrameLayout n;
    public RelativeLayout o;
    public TagDetailCollectionButton p;
    public ImageView q;
    public TextView r;
    public final List<C20630915hQ> s;

    /* renamed from: t, reason: collision with root package name */
    public TagFlowLayout f9115t;
    public final List<TextView> u;
    public boolean v;

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/tagdetail/TageDetailHeaderFragment";
    }

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TageDetailHeaderFragment";
    }

    public final TagDetailVM vV() {
        return (TagDetailVM) this.e.getValue();
    }

    public TageDetailHeaderFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TagDetailVM.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 83));
        this.s = new ArrayList();
        this.u = new ArrayList();
    }

    public final String uV(long j) {
        boolean z;
        Context context;
        String strValueOf;
        if (j > 0) {
            if (1 <= j && j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Context context2 = getContext();
                if (context2 != null) {
                    return C1392005Qd.LIZIZ(context2, R.string.__res_0x7f11190a, Long.valueOf(j));
                }
                return null;
            }
            if (ImSdkSlowDbOpCostLimitSettings.DEFAULT <= j && j < 9990001) {
                Context context3 = getContext();
                if (context3 != null) {
                    Object[] objArr = new Object[1];
                    if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        DecimalFormat decimalFormat = new DecimalFormat("0.0");
                        decimalFormat.setRoundingMode(RoundingMode.DOWN);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(decimalFormat.format(Float.valueOf(j / 10000.0f)));
                        sb.append('w');
                        strValueOf = StringBuilderCache.release(sb);
                    } else {
                        strValueOf = String.valueOf(j);
                    }
                    objArr[0] = strValueOf;
                    return C1392005Qd.LIZIZ(context3, R.string.__res_0x7f11190a, objArr);
                }
                return null;
            }
            if (j > 9990000 && (context = getContext()) != null) {
                return C1392005Qd.LIZIZ(context, R.string.__res_0x7f11190b, new Object[0]);
            }
            return null;
        }
        return null;
    }

    public final void wV(boolean z) {
        Context context = getContext();
        if (context != null) {
            if (z) {
                if (TiktokSkinHelper.isNightMode()) {
                    TagDetailCollectionButton tagDetailCollectionButton = this.p;
                    if (tagDetailCollectionButton != null) {
                        tagDetailCollectionButton.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06082a));
                    }
                    ImageView imageView = this.q;
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f081980);
                    }
                } else {
                    TagDetailCollectionButton tagDetailCollectionButton2 = this.p;
                    if (tagDetailCollectionButton2 != null) {
                        tagDetailCollectionButton2.setBackgroundResource(R.drawable.__res_0x7f081156);
                    }
                    ImageView imageView2 = this.q;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.__res_0x7f08197f);
                    }
                }
                TextView textView = this.r;
                if (textView != null) {
                    textView.setText(C1392005Qd.LIZIZ(context, R.string.__res_0x7f111909, new Object[0]));
                }
                TextView textView2 = this.r;
                if (textView2 != null) {
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = C047S.LIZ(6);
                layoutParams.topMargin = C047S.LIZ(Double.valueOf(7.5d));
                layoutParams.bottomMargin = C047S.LIZ(Double.valueOf(7.5d));
                TextView textView3 = this.r;
                if (textView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams);
                }
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C047S.LIZ(17), C047S.LIZ(17));
                layoutParams2.leftMargin = C047S.LIZ(12);
                layoutParams2.topMargin = C047S.LIZ(9);
                layoutParams2.bottomMargin = C047S.LIZ(10);
                ImageView imageView3 = this.q;
                if (imageView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams2);
                }
                vV().k = true;
                return;
            }
            TagDetailCollectionButton tagDetailCollectionButton3 = this.p;
            if (tagDetailCollectionButton3 != null) {
                tagDetailCollectionButton3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
            }
            ImageView imageView4 = this.q;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f081984);
            }
            TextView textView4 = this.r;
            if (textView4 != null) {
                textView4.setText(C1392005Qd.LIZIZ(context, R.string.__res_0x7f11190c, new Object[0]));
            }
            TextView textView5 = this.r;
            if (textView5 != null) {
                textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            }
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.leftMargin = C047S.LIZ(9);
            layoutParams3.topMargin = C047S.LIZ(Double.valueOf(7.5d));
            layoutParams3.bottomMargin = C047S.LIZ(Double.valueOf(7.5d));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(C047S.LIZ(17), C047S.LIZ(17));
            layoutParams4.leftMargin = C047S.LIZ(16);
            layoutParams4.topMargin = C047S.LIZ(9);
            layoutParams4.bottomMargin = C047S.LIZ(10);
            ImageView imageView5 = this.q;
            if (imageView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView5, layoutParams4);
            }
            TextView textView6 = this.r;
            if (textView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView6, layoutParams3);
            }
            vV().k = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.d;
        if (view2 != null) {
            this.f = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh__res_0x7f0a6da4);
            this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh_);
            this.j = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh6);
            this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh7);
            this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh5);
            this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p7__res_0x7f0a6b72);
            this.f9114m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.mso);
            this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vvo);
            this.o = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh9);
            this.p = (TagDetailCollectionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zx1);
            this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zx2);
            this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zx3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qh__res_0x7f0a6da6);
            this.f9115t = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zx0);
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, vV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment$initScribe$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((TagDetailState) obj).getTagDetailHeadResponse();
            }
        }, null, new ALambdaS979S0100000_42(this, 37), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, vV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment$initScribe$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((TagDetailState) obj).getTagDetailHeadResponse();
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment$initScribe$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((TagDetailState) obj).isProductCardApiFail());
            }
        }, null, new ALambdaS1026S0100000_42(this, 9), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, vV(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment$initScribe$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((TagDetailState) obj).getProductCardList();
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment$initScribe$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((TagDetailState) obj).getProductCardHasMore());
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment$initScribe$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((TagDetailState) obj).getSearchSchema();
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment$initScribe$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((TagDetailState) obj).isHeaderTitleReady());
            }
        }, null, new Function5<IdentitySubscriber, List<C20628315h0>, Boolean, String, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TageDetailHeaderFragment$initScribe$10
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, List<C20628315h0> list, Boolean bool, String str, Boolean bool2) throws Throwable {
                IdentitySubscriber selectSubscribe = identitySubscriber;
                List<C20628315h0> productCardList = list;
                boolean zBooleanValue = bool.booleanValue();
                String str2 = str;
                boolean zBooleanValue2 = bool2.booleanValue();
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                Intrinsics.checkNotNullParameter(productCardList, "productCardList");
                if (zBooleanValue2 && (!productCardList.isEmpty())) {
                    TextView textView = this.this$0.h;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    final C05X6 c05x6 = null;
                    if (productCardList.size() == 1) {
                        TageDetailHeaderFragment tageDetailHeaderFragment = this.this$0;
                        C20628315h0 c20628315h0 = (C20628315h0) CollectionsKt___CollectionsKt.first((List) productCardList);
                        tageDetailHeaderFragment.getClass();
                        TagDetailPerformanceMonitorKt.LIZ().LIZ("render_duration_related_product");
                        FrameLayout frameLayout = tageDetailHeaderFragment.n;
                        if (frameLayout != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                            marginLayoutParams.leftMargin = C047S.LIZ(16);
                            marginLayoutParams.rightMargin = C047S.LIZ(16);
                            Context context = frameLayout.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            ProductCardView productCardView = new ProductCardView(context);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(productCardView, marginLayoutParams);
                            frameLayout.addView(productCardView);
                            productCardView.LIZ(tageDetailHeaderFragment.vV(), c20628315h0, 0);
                        }
                        TagDetailPerformanceMonitorKt.LIZ().LIZLLL(null, "render_duration_related_product");
                    } else {
                        if (zBooleanValue && str2 != null && productCardList.size() >= 5) {
                            LinearLayout linearLayout = this.this$0.l;
                            if (linearLayout != null) {
                                linearLayout.setVisibility(0);
                            }
                            if (TiktokSkinHelper.isNightMode()) {
                                ImageView imageView = this.this$0.f9114m;
                                if (imageView != null) {
                                    imageView.setImageResource(R.drawable.__res_0x7f081240);
                                }
                            } else {
                                ImageView imageView2 = this.this$0.f9114m;
                                if (imageView2 != null) {
                                    imageView2.setImageResource(R.drawable.__res_0x7f08123f);
                                }
                            }
                            TageDetailHeaderFragment tageDetailHeaderFragment2 = this.this$0;
                            LinearLayout linearLayout2 = tageDetailHeaderFragment2.l;
                            if (linearLayout2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS29S1100000_2(tageDetailHeaderFragment2, str2, 14));
                            }
                            c05x6 = new C05X6(str2);
                        }
                        final TageDetailHeaderFragment tageDetailHeaderFragment3 = this.this$0;
                        tageDetailHeaderFragment3.getClass();
                        TagDetailPerformanceMonitorKt.LIZ().LIZ("render_duration_related_product");
                        FrameLayout frameLayout2 = tageDetailHeaderFragment3.n;
                        if (frameLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(tageDetailHeaderFragment3.getLayoutInflater(), R.layout.__res_0x7f0d07bd, tageDetailHeaderFragment3.n, true);
                        C20628915h6 c20628915h6 = new C20628915h6(tageDetailHeaderFragment3.vV());
                        c20628915h6.b = productCardList;
                        c20628915h6.c = c05x6;
                        c20628915h6.notifyDataSetChanged();
                        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vq4);
                        recyclerView.setAdapter(c20628915h6);
                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(tageDetailHeaderFragment3.getActivity());
                        linearLayoutManager.setOrientation(0);
                        recyclerView.setLayoutManager(linearLayoutManager);
                        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ry
                            public final int a = C047S.LIZ(12);
                            public final int b = C047S.LIZ(16);

                            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                            public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                                int itemCount;
                                Intrinsics.checkNotNullParameter(outRect, "outRect");
                                Intrinsics.checkNotNullParameter(view3, "view");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                Intrinsics.checkNotNullParameter(state, "state");
                                RecyclerView.Adapter adapter = parent.getAdapter();
                                if (adapter != null && (itemCount = adapter.getItemCount()) != 0) {
                                    if (parent.getChildAdapterPosition(view3) == 0) {
                                        outRect.left = this.b;
                                        return;
                                    }
                                    outRect.left = this.a;
                                    if (parent.getChildAdapterPosition(view3) != itemCount - 1) {
                                        return;
                                    }
                                    outRect.right = this.b;
                                }
                            }
                        });
                        HorizontalOverScrollLayout horizontalOverScrollLayout = (HorizontalOverScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kqf);
                        if (horizontalOverScrollLayout != null) {
                            horizontalOverScrollLayout.setScrollListener(new C05X4() { // from class: X.05X3
                                @Override // X.C05X4
                                public final void LIZ() {
                                    String str3;
                                    ECRouterService eCRouterService = ECRouterService.INSTANCE;
                                    Context context2 = tageDetailHeaderFragment3.getContext();
                                    C05X6 c05x62 = c05x6;
                                    if (c05x62 != null) {
                                        str3 = c05x62.LIZ;
                                    } else {
                                        str3 = null;
                                    }
                                    eCRouterService.openSchema(context2, str3);
                                }
                            });
                        }
                        c20628915h6.notifyDataSetChanged();
                    }
                    TextView textView2 = this.this$0.k;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 16, null);
        FragmentActivity activity = getActivity();
        boolean z = false;
        if (activity != null && (intent = activity.getIntent()) != null && intent.getIntExtra("disable_related_product", 0) == 1) {
            z = true;
        }
        this.v = z;
        TagDetailPerformanceMonitorKt.LIZ().LIZ("api_duration_related_product");
        TagDetailPerformanceMonitorKt.LIZ().LIZ("api_duration_header");
        final TagDetailVM tagDetailVMVV = vV();
        final boolean z2 = this.v;
        tagDetailVMVV.getClass();
        C20630015hH.LIZIZ(null, "ec_load_tag_detail_header_api", tagDetailVMVV.d, TagDetailVM.Yk1(tagDetailVMVV.e), tagDetailVMVV.f, null, null);
        TagDetailApi.LIZ.getClass();
        TagDetailApi tagDetailApi = C104C.LIZIZ;
        String str = tagDetailVMVV.d;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        tagDetailApi.getHeadData(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C20631515hW>() { // from class: X.15hU
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                TagDetailVM tagDetailVM = tagDetailVMVV;
                C20630015hH.LIZIZ(null, "ec_load_tag_detail_header_api_fail", tagDetailVM.d, TagDetailVM.Yk1(tagDetailVM.e), tagDetailVMVV.f, null, e.getMessage());
            }

            @Override // io.reactivex.Observer
            public final void onNext(C20631515hW c20631515hW) {
                String strLIZ;
                C20631515hW t2 = c20631515hW;
                Intrinsics.checkNotNullParameter(t2, "t");
                TagDetailPerformanceMonitorKt.LIZ().LIZJ("api_duration_header");
                Integer numLIZLLL = t2.LIZLLL();
                if (numLIZLLL != null && numLIZLLL.intValue() == 0 && t2.LJ() != null) {
                    tagDetailVMVV.setState(new ALambdaS108S0110000_42(t2, z2, 2));
                    return;
                }
                TagDetailVM tagDetailVM = tagDetailVMVV;
                String str3 = tagDetailVM.d;
                String strYk1 = TagDetailVM.Yk1(tagDetailVM.e);
                String str4 = tagDetailVMVV.f;
                C0EQB c0eqbLIZIZ = t2.LIZIZ();
                if (c0eqbLIZIZ != null) {
                    strLIZ = c0eqbLIZIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                C20630015hH.LIZIZ(t2.LIZLLL(), "ec_load_tag_detail_header_api_fail", str3, strYk1, str4, strLIZ, t2.LIZJ());
            }
        });
        if (!this.v) {
            final TagDetailVM tagDetailVMVV2 = vV();
            tagDetailVMVV2.getClass();
            C20630015hH.LIZJ("ec_load_tag_detail_product_card_api", null, tagDetailVMVV2.d, TagDetailVM.Yk1(tagDetailVMVV2.e), tagDetailVMVV2.f, "ecom_order_center", null, null);
            String str3 = tagDetailVMVV2.f;
            if (str3 != null) {
                str2 = str3;
            }
            tagDetailApi.getRelatedProduct(8, 0, str2, "video_tag_search", "ecom_order_center").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TagDetailRelatedProductResponse>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM$loadProductCardData$1
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    tagDetailVMVV2.setState(AFLambdaS401S0000000_42.get$arr$(22));
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    TagDetailVM tagDetailVM = tagDetailVMVV2;
                    C20630015hH.LIZJ("ec_load_tag_detail_product_card_api_fail", null, tagDetailVM.d, TagDetailVM.Yk1(tagDetailVM.e), tagDetailVMVV2.f, "ecom_order_center", null, e.getMessage());
                    tagDetailVMVV2.setState(AFLambdaS401S0000000_42.get$arr$(23));
                }

                @Override // io.reactivex.Observer
                public final void onNext(TagDetailRelatedProductResponse tagDetailRelatedProductResponse) {
                    String strLIZ;
                    List<C20628315h0> productCards;
                    Integer numLIZJ;
                    Integer numLIZJ2;
                    TagDetailRelatedProductResponse t2 = tagDetailRelatedProductResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    TagDetailPerformanceMonitorKt.LIZ().LIZJ("api_duration_related_product");
                    if (t2.getStatusCode() == 0 && (productCards = t2.getProductCards()) != null && (!productCards.isEmpty())) {
                        ArrayList arrayList = new ArrayList();
                        List<C20628315h0> productCards2 = t2.getProductCards();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : productCards2) {
                            C20628315h0 c20628315h0 = (C20628315h0) obj;
                            Integer numLIZJ3 = c20628315h0.LIZJ();
                            if ((numLIZJ3 != null && numLIZJ3.intValue() == 1) || (((numLIZJ = c20628315h0.LIZJ()) != null && numLIZJ.intValue() == 6) || ((numLIZJ2 = c20628315h0.LIZJ()) != null && numLIZJ2.intValue() == 2))) {
                                arrayList2.add(obj);
                            }
                        }
                        arrayList.addAll(arrayList2);
                        tagDetailVMVV2.setState(new ALambdaS515S0200000_42(t2, (TagDetailRelatedProductResponse) arrayList, (List<C20628315h0>) 43));
                        return;
                    }
                    TagDetailVM tagDetailVM = tagDetailVMVV2;
                    String str4 = tagDetailVM.d;
                    String strYk1 = TagDetailVM.Yk1(tagDetailVM.e);
                    String str5 = tagDetailVMVV2.f;
                    C0EQB extra = t2.getExtra();
                    if (extra != null) {
                        strLIZ = extra.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    C20630015hH.LIZJ("ec_load_tag_detail_product_card_api_fail", Integer.valueOf(t2.getStatusCode()), str4, strYk1, str5, "ecom_order_center", strLIZ, null);
                    tagDetailVMVV2.setState(AFLambdaS401S0000000_42.get$arr$(24));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d07b0, viewGroup, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
