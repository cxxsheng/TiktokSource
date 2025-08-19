package com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base;

import X.C1003050c6G;
import X.C1003100c6L;
import X.C1003110c6M;
import X.C1003120c6N;
import Y.ACListenerS1S0201000_2;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuItemType;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuStyle;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyTabPopupMenuAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C1003050c6G> a = CollectionsKt__CollectionsKt.emptyList();
    public Function2<? super C1003050c6G, ? super Integer, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType;
        int i2;
        C1003050c6G c1003050c6G = (C1003050c6G) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (c1003050c6G != null) {
            nearbyTabPopupMenuItemType = c1003050c6G.LIZ;
        } else {
            nearbyTabPopupMenuItemType = null;
        }
        int i3 = -1;
        if (nearbyTabPopupMenuItemType != null && (i2 = C1003100c6L.LIZ[nearbyTabPopupMenuItemType.ordinal()]) != -1) {
            i3 = 1;
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                return 0;
            }
        }
        return i3;
    }

    public final void updateData(final List<C1003050c6G> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            this.a = data;
            notifyDataSetChanged();
            return;
        }
        final List<C1003050c6G> list = this.a;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list, data) { // from class: X.0c6U
            public final List<C1003050c6G> a;
            public final List<C1003050c6G> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(list, "oldItemBeans");
                Intrinsics.checkNotNullParameter(data, "newItemBeans");
                this.a = list;
                this.b = data;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(this.a, i), CollectionsKt___CollectionsKt.getOrNull(this.b, i));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType;
                NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType2;
                NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle;
                C1003050c6G c1003050c6G = (C1003050c6G) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle2 = null;
                if (c1003050c6G != null) {
                    nearbyTabPopupMenuItemType = c1003050c6G.LIZ;
                } else {
                    nearbyTabPopupMenuItemType = null;
                }
                C1003050c6G c1003050c6G2 = (C1003050c6G) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
                if (c1003050c6G2 != null) {
                    nearbyTabPopupMenuItemType2 = c1003050c6G2.LIZ;
                } else {
                    nearbyTabPopupMenuItemType2 = null;
                }
                if (nearbyTabPopupMenuItemType == nearbyTabPopupMenuItemType2) {
                    C1003050c6G c1003050c6G3 = (C1003050c6G) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                    if (c1003050c6G3 != null) {
                        nearbyTabPopupMenuStyle = c1003050c6G3.LJ;
                    } else {
                        nearbyTabPopupMenuStyle = null;
                    }
                    C1003050c6G c1003050c6G4 = (C1003050c6G) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
                    if (c1003050c6G4 != null) {
                        nearbyTabPopupMenuStyle2 = c1003050c6G4.LJ;
                    }
                    if (nearbyTabPopupMenuStyle == nearbyTabPopupMenuStyle2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(this);
        this.a = data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d26e7, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1003110c6M(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d26e9, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1003120c6N(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String name;
        TextView textView;
        ImageView imageView;
        SimpleDraweeView simpleDraweeView;
        TextView textView2;
        SimpleDraweeView simpleDraweeView2;
        ImageView imageView2;
        String name2;
        String strRelease;
        TextView textView3;
        SimpleDraweeView simpleDraweeView3;
        ImageView imageView3;
        boolean z;
        TextView textView4;
        SimpleDraweeView simpleDraweeView4;
        ImageView imageView4;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1003050c6G c1003050c6G = (C1003050c6G) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        if (c1003050c6G != null) {
            if (viewHolder instanceof C1003120c6N) {
                C1003120c6N c1003120c6N = (C1003120c6N) viewHolder;
                c1003120c6N.getClass();
                if (c1003050c6G.LIZ != NearbyTabPopupMenuItemType.TITLE) {
                    DuxTextView duxTextView = c1003120c6N.a;
                    if (duxTextView != null) {
                        duxTextView.setVisibility(8);
                    }
                    DuxTextView duxTextView2 = c1003120c6N.b;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(8);
                        return;
                    }
                    return;
                }
                DuxTextView duxTextView3 = c1003120c6N.a;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(0);
                }
                DuxTextView duxTextView4 = c1003120c6N.b;
                if (duxTextView4 != null) {
                    duxTextView4.setVisibility(0);
                }
                DuxTextView duxTextView5 = c1003120c6N.a;
                if (duxTextView5 != null) {
                    duxTextView5.setText(c1003050c6G.LIZIZ);
                }
                DuxTextView duxTextView6 = c1003120c6N.b;
                if (duxTextView6 != null) {
                    duxTextView6.setText(c1003050c6G.LIZIZ);
                }
                if (c1003050c6G.LJFF) {
                    c1003050c6G.LJFF = false;
                    NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle = c1003050c6G.LJ;
                    ValueAnimator valueAnimator = c1003120c6N.c;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator valueAnimator2 = c1003120c6N.d;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (nearbyTabPopupMenuStyle == NearbyTabPopupMenuStyle.DARK) {
                        ValueAnimator valueAnimator3 = c1003120c6N.d;
                        if (valueAnimator3 == null) {
                            return;
                        }
                        valueAnimator3.start();
                        return;
                    }
                    ValueAnimator valueAnimator4 = c1003120c6N.c;
                    if (valueAnimator4 == null) {
                        return;
                    }
                    valueAnimator4.start();
                    return;
                }
                if (c1003050c6G.LJ == NearbyTabPopupMenuStyle.DARK) {
                    DuxTextView duxTextView7 = c1003120c6N.a;
                    if (duxTextView7 != null) {
                        duxTextView7.setAlpha(0.0f);
                    }
                    DuxTextView duxTextView8 = c1003120c6N.b;
                    if (duxTextView8 == null) {
                        return;
                    }
                    duxTextView8.setAlpha(1.0f);
                    return;
                }
                DuxTextView duxTextView9 = c1003120c6N.a;
                if (duxTextView9 != null) {
                    duxTextView9.setAlpha(1.0f);
                }
                DuxTextView duxTextView10 = c1003120c6N.b;
                if (duxTextView10 == null) {
                    return;
                }
                duxTextView10.setAlpha(0.0f);
                return;
            }
            if (!(viewHolder instanceof C1003110c6M)) {
                return;
            }
            C1003110c6M c1003110c6M = (C1003110c6M) viewHolder;
            ALambdaS960S0100000_23 aLambdaS960S0100000_23 = new ALambdaS960S0100000_23(this, 14);
            c1003110c6M.getClass();
            if (c1003050c6G.LJFF) {
                c1003050c6G.LJFF = false;
                NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle2 = c1003050c6G.LJ;
                ValueAnimator valueAnimator5 = c1003110c6M.d;
                if (valueAnimator5 != null) {
                    valueAnimator5.cancel();
                }
                ValueAnimator valueAnimator6 = c1003110c6M.e;
                if (valueAnimator6 != null) {
                    valueAnimator6.cancel();
                }
                if (nearbyTabPopupMenuStyle2 == NearbyTabPopupMenuStyle.DARK) {
                    ValueAnimator valueAnimator7 = c1003110c6M.e;
                    if (valueAnimator7 != null) {
                        valueAnimator7.start();
                    }
                } else {
                    ValueAnimator valueAnimator8 = c1003110c6M.d;
                    if (valueAnimator8 != null) {
                        valueAnimator8.start();
                    }
                }
            } else if (c1003050c6G.LJ == NearbyTabPopupMenuStyle.DARK) {
                LinearLayout linearLayout = c1003110c6M.b;
                if (linearLayout != null) {
                    linearLayout.setAlpha(0.0f);
                }
                LinearLayout linearLayout2 = c1003110c6M.c;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(1.0f);
                }
            } else {
                LinearLayout linearLayout3 = c1003110c6M.b;
                if (linearLayout3 != null) {
                    linearLayout3.setAlpha(1.0f);
                }
                LinearLayout linearLayout4 = c1003110c6M.c;
                if (linearLayout4 != null) {
                    linearLayout4.setAlpha(0.0f);
                }
            }
            NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType = c1003050c6G.LIZ;
            if (nearbyTabPopupMenuItemType == NearbyTabPopupMenuItemType.FEED_STYLE_BTN) {
                LinearLayout linearLayout5 = c1003110c6M.b;
                if (linearLayout5 != null) {
                    textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id.r0__res_0x7f0a76e5);
                    simpleDraweeView3 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id.r09);
                    imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout5, R.id.r0_);
                } else {
                    textView3 = null;
                    simpleDraweeView3 = null;
                    imageView3 = null;
                }
                if (simpleDraweeView3 != null && (layoutParams2 = simpleDraweeView3.getLayoutParams()) != null) {
                    Lazy lazy = UtilsKt.LIZ;
                    double d = 24;
                    layoutParams2.width = UnitUtils.dp2px(d);
                    layoutParams2.height = UnitUtils.dp2px(d);
                }
                NearbyFeedStyle nearbyFeedStyle = c1003050c6G.LIZJ;
                if (nearbyFeedStyle != null && nearbyFeedStyle.isDual()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (simpleDraweeView3 != null) {
                        simpleDraweeView3.setActualImageResource(R.drawable.__res_0x7f084a89);
                    }
                    if (textView3 != null) {
                        textView3.setText("双列模式");
                        Lazy lazy2 = UtilsKt.LIZ;
                        textView3.setPadding(0, 0, UnitUtils.dp2px(7), 0);
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
                        textView3.requestLayout();
                        textView3.invalidate();
                    }
                    if (linearLayout5 != null) {
                        linearLayout5.setBackgroundResource(R.drawable.__res_0x7f084a39);
                    }
                } else {
                    if (simpleDraweeView3 != null) {
                        simpleDraweeView3.setActualImageResource(R.drawable.__res_0x7f084a8a);
                    }
                    if (textView3 != null) {
                        textView3.setText("单列模式");
                        Lazy lazy3 = UtilsKt.LIZ;
                        textView3.setPadding(0, 0, UnitUtils.dp2px(7), 0);
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        textView3.requestLayout();
                        textView3.invalidate();
                    }
                    if (linearLayout5 != null) {
                        linearLayout5.setBackgroundResource(R.drawable.__res_0x7f084a38);
                    }
                }
                if (simpleDraweeView3 != null) {
                    ViewExtKt.LIZJ(UnitUtils.dp2px(0.0d), simpleDraweeView3);
                    simpleDraweeView3.setVisibility(0);
                }
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                LinearLayout linearLayout6 = c1003110c6M.c;
                if (linearLayout6 != null) {
                    textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout6, R.id.r0__res_0x7f0a76e5);
                    simpleDraweeView4 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout6, R.id.r09);
                    imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout6, R.id.r0_);
                } else {
                    textView4 = null;
                    simpleDraweeView4 = null;
                    imageView4 = null;
                }
                if (simpleDraweeView4 != null && (layoutParams = simpleDraweeView4.getLayoutParams()) != null) {
                    Lazy lazy4 = UtilsKt.LIZ;
                    double d2 = 24;
                    layoutParams.width = UnitUtils.dp2px(d2);
                    layoutParams.height = UnitUtils.dp2px(d2);
                }
                NearbyFeedStyle nearbyFeedStyle2 = c1003050c6G.LIZJ;
                if (nearbyFeedStyle2 != null && nearbyFeedStyle2.isDual()) {
                    if (simpleDraweeView4 != null) {
                        simpleDraweeView4.setActualImageResource(R.drawable.__res_0x7f084a88);
                    }
                    if (textView4 != null) {
                        textView4.setText("双列模式");
                        Lazy lazy5 = UtilsKt.LIZ;
                        textView4.setPadding(0, 0, UnitUtils.dp2px(7), 0);
                        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                        textView4.requestLayout();
                        textView4.invalidate();
                    }
                    if (linearLayout6 != null) {
                        linearLayout6.setBackgroundResource(R.drawable.__res_0x7f084a37);
                    }
                } else {
                    if (simpleDraweeView4 != null) {
                        simpleDraweeView4.setActualImageResource(R.drawable.__res_0x7f084a8a);
                    }
                    if (textView4 != null) {
                        textView4.setText("单列模式");
                        Lazy lazy6 = UtilsKt.LIZ;
                        textView4.setPadding(0, 0, UnitUtils.dp2px(7), 0);
                        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        textView4.requestLayout();
                        textView4.invalidate();
                    }
                    if (linearLayout6 != null) {
                        linearLayout6.setBackgroundResource(R.drawable.__res_0x7f084a3a);
                    }
                }
                if (simpleDraweeView4 != null) {
                    ViewExtKt.LIZJ(UnitUtils.dp2px(0.0d), simpleDraweeView4);
                    simpleDraweeView4.setVisibility(0);
                }
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
            } else {
                String str = "";
                if (nearbyTabPopupMenuItemType == NearbyTabPopupMenuItemType.LOCATION_CITY_BTN) {
                    LinearLayout linearLayout7 = c1003110c6M.b;
                    if (linearLayout7 != null) {
                        textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout7, R.id.r0__res_0x7f0a76e5);
                        simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout7, R.id.r09);
                        imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout7, R.id.r0_);
                    } else {
                        textView2 = null;
                        simpleDraweeView2 = null;
                        imageView2 = null;
                    }
                    if (simpleDraweeView2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = simpleDraweeView2.getLayoutParams();
                        if (layoutParams3 != null) {
                            Lazy lazy7 = UtilsKt.LIZ;
                            double d3 = 14;
                            layoutParams3.width = UnitUtils.dp2px(d3);
                            layoutParams3.height = UnitUtils.dp2px(d3);
                        }
                        simpleDraweeView2.setActualImageResource(R.drawable.__res_0x7f084a8c);
                        if (simpleDraweeView2 != null) {
                            ViewExtKt.LIZJ(UnitUtils.dp2px(4.5d), simpleDraweeView2);
                            simpleDraweeView2.setVisibility(0);
                        }
                    }
                    String strRelease2 = "默认位置：同城";
                    if (textView2 != null) {
                        NearbyCities.CityBean cityBean = c1003050c6G.LIZLLL;
                        if (cityBean == null || ((name2 = cityBean.cityName) == null && (name2 = cityBean.getName()) == null)) {
                            name2 = "";
                        }
                        if (!SimpleLocationHelper.Companion.isLocationEnabled() || name2.length() <= 0) {
                            strRelease = "默认位置：同城";
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("当前定位：");
                            sb.append(name2);
                            strRelease = StringBuilderCache.release(sb);
                        }
                        textView2.setText(strRelease);
                        textView2.setPadding(0, 0, 0, 0);
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        textView2.requestLayout();
                        textView2.invalidate();
                    }
                    if (linearLayout7 != null) {
                        linearLayout7.setBackgroundResource(R.drawable.__res_0x7f084a38);
                    }
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    LinearLayout linearLayout8 = c1003110c6M.c;
                    if (linearLayout8 != null) {
                        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout8, R.id.r0__res_0x7f0a76e5);
                        SimpleDraweeView simpleDraweeView5 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout8, R.id.r09);
                        ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout8, R.id.r0_);
                        if (simpleDraweeView5 != null) {
                            ViewGroup.LayoutParams layoutParams4 = simpleDraweeView5.getLayoutParams();
                            if (layoutParams4 != null) {
                                Lazy lazy8 = UtilsKt.LIZ;
                                double d4 = 14;
                                layoutParams4.width = UnitUtils.dp2px(d4);
                                layoutParams4.height = UnitUtils.dp2px(d4);
                            }
                            simpleDraweeView5.setActualImageResource(R.drawable.__res_0x7f084a8b);
                            ViewExtKt.LIZJ(UnitUtils.dp2px(4.5d), simpleDraweeView5);
                            simpleDraweeView5.setVisibility(0);
                        }
                        if (textView5 != null) {
                            NearbyCities.CityBean cityBean2 = c1003050c6G.LIZLLL;
                            if (cityBean2 != null) {
                                String str2 = cityBean2.cityName;
                                if (str2 == null) {
                                    String name3 = cityBean2.getName();
                                    if (name3 != null) {
                                        str = name3;
                                    }
                                } else {
                                    str = str2;
                                }
                            }
                            if (SimpleLocationHelper.Companion.isLocationEnabled() && str.length() > 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("当前定位：");
                                sb2.append(str);
                                strRelease2 = StringBuilderCache.release(sb2);
                            }
                            textView5.setText(strRelease2);
                            textView5.setPadding(0, 0, 0, 0);
                            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                            textView5.requestLayout();
                            textView5.invalidate();
                        }
                        if (linearLayout8 != null) {
                            linearLayout8.setBackgroundResource(R.drawable.__res_0x7f084a37);
                        }
                        if (imageView5 != null) {
                            imageView5.setVisibility(8);
                        }
                    }
                } else if (nearbyTabPopupMenuItemType == NearbyTabPopupMenuItemType.ALL_CITIES_BTN) {
                    LinearLayout linearLayout9 = c1003110c6M.b;
                    if (linearLayout9 != null) {
                        textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout9, R.id.r0__res_0x7f0a76e5);
                        imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout9, R.id.r09);
                        simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout9, R.id.r0_);
                    } else {
                        textView = null;
                        imageView = null;
                        simpleDraweeView = null;
                    }
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    if (textView != null) {
                        textView.setText("全部城市");
                        textView.setPadding(0, 0, 0, 0);
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        textView.requestLayout();
                        textView.invalidate();
                    }
                    if (simpleDraweeView != null) {
                        ViewGroup.LayoutParams layoutParams5 = simpleDraweeView.getLayoutParams();
                        if (layoutParams5 != null) {
                            Lazy lazy9 = UtilsKt.LIZ;
                            layoutParams5.width = UnitUtils.dp2px(12);
                        }
                        ViewGroup.LayoutParams layoutParams6 = simpleDraweeView.getLayoutParams();
                        if (layoutParams6 != null) {
                            Lazy lazy10 = UtilsKt.LIZ;
                            layoutParams6.height = UnitUtils.dp2px(12);
                        }
                        simpleDraweeView.requestLayout();
                        simpleDraweeView.invalidate();
                    }
                    if (linearLayout9 != null) {
                        linearLayout9.setBackgroundResource(R.drawable.__res_0x7f084a38);
                    }
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f084a8e);
                        simpleDraweeView.setVisibility(0);
                    }
                    LinearLayout linearLayout10 = c1003110c6M.c;
                    if (linearLayout10 != null) {
                        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout10, R.id.r0__res_0x7f0a76e5);
                        ImageView imageView6 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout10, R.id.r09);
                        SimpleDraweeView simpleDraweeView6 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout10, R.id.r0_);
                        if (imageView6 != null) {
                            imageView6.setVisibility(8);
                        }
                        if (textView6 != null) {
                            textView6.setText("全部城市");
                            textView6.setPadding(0, 0, 0, 0);
                            textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                            textView6.requestLayout();
                            textView6.invalidate();
                        }
                        if (simpleDraweeView6 != null) {
                            ViewGroup.LayoutParams layoutParams7 = simpleDraweeView6.getLayoutParams();
                            if (layoutParams7 != null) {
                                Lazy lazy11 = UtilsKt.LIZ;
                                layoutParams7.width = UnitUtils.dp2px(12);
                            }
                            ViewGroup.LayoutParams layoutParams8 = simpleDraweeView6.getLayoutParams();
                            if (layoutParams8 != null) {
                                Lazy lazy12 = UtilsKt.LIZ;
                                layoutParams8.height = UnitUtils.dp2px(12);
                            }
                            simpleDraweeView6.requestLayout();
                            simpleDraweeView6.invalidate();
                        }
                        if (linearLayout10 != null) {
                            linearLayout10.setBackgroundResource(R.drawable.__res_0x7f084a37);
                        }
                        if (simpleDraweeView6 != null) {
                            simpleDraweeView6.setActualImageResource(R.drawable.__res_0x7f084a8d);
                            simpleDraweeView6.setVisibility(0);
                        }
                    }
                } else {
                    LinearLayout linearLayout11 = c1003110c6M.b;
                    if (linearLayout11 != null) {
                        TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout11, R.id.r0__res_0x7f0a76e5);
                        ImageView imageView7 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout11, R.id.r09);
                        ImageView imageView8 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout11, R.id.r0_);
                        if (imageView7 != null) {
                            imageView7.setVisibility(8);
                        }
                        if (imageView8 != null) {
                            imageView8.setVisibility(8);
                        }
                        if (textView7 != null) {
                            NearbyCities.CityBean cityBean3 = c1003050c6G.LIZLLL;
                            if (cityBean3 == null || ((name = cityBean3.cityName) == null && (name = cityBean3.getName()) == null)) {
                                name = "";
                            }
                            textView7.setText(name);
                            textView7.setPadding(0, 0, 0, 0);
                            textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                            textView7.requestLayout();
                            textView7.invalidate();
                        }
                        if (linearLayout11 != null) {
                            linearLayout11.setBackgroundResource(R.drawable.__res_0x7f084a38);
                        }
                    }
                    LinearLayout linearLayout12 = c1003110c6M.c;
                    if (linearLayout12 != null) {
                        TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout12, R.id.r0__res_0x7f0a76e5);
                        ImageView imageView9 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout12, R.id.r09);
                        ImageView imageView10 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout12, R.id.r0_);
                        if (imageView9 != null) {
                            imageView9.setVisibility(8);
                        }
                        if (imageView10 != null) {
                            imageView10.setVisibility(8);
                        }
                        if (textView8 != null) {
                            NearbyCities.CityBean cityBean4 = c1003050c6G.LIZLLL;
                            if (cityBean4 != null) {
                                String str3 = cityBean4.cityName;
                                if (str3 != null) {
                                    str = str3;
                                } else {
                                    String name4 = cityBean4.getName();
                                    if (name4 != null) {
                                        str = name4;
                                    }
                                }
                            }
                            textView8.setText(str);
                            textView8.setPadding(0, 0, 0, 0);
                            textView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                            textView8.requestLayout();
                            textView8.invalidate();
                        }
                        if (linearLayout12 != null) {
                            linearLayout12.setBackgroundResource(R.drawable.__res_0x7f084a37);
                        }
                    }
                }
            }
            FrameLayout frameLayout = c1003110c6M.a;
            if (frameLayout == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS1S0201000_2(i, aLambdaS960S0100000_23, c1003050c6G, 56));
        }
    }
}
