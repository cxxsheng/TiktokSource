package com.ss.android.ugc.aweme.feed.llm.assist;

import X.AbstractC2285991ETa;
import X.C1ETF;
import X.C1ETI;
import X.C1ETW;
import X.C1ETX;
import X.C1ETZ;
import X.C2286031ETe;
import X.C2286061ETh;
import X.C945090aam;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0400000_2;
import android.animation.AnimatorSet;
import android.content.Context;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.llm.api.LLMApi;
import com.ss.android.ugc.aweme.feed.llm.assist.PrinterTextView;
import com.ss.android.ugc.aweme.feed.llm.assist.RAKeyWordsListView;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS133S0201000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public final class RAChatRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public C1ETF a;
    public List<? extends AbstractC2285991ETa> b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        C945090aam.LIZ.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        AbstractC2285991ETa abstractC2285991ETa = this.b.get(i);
        if (abstractC2285991ETa instanceof C1ETZ) {
            return 1;
        }
        if (abstractC2285991ETa instanceof C2286031ETe) {
            return 2;
        }
        if (abstractC2285991ETa instanceof C1ETW) {
            return 3;
        }
        if (abstractC2285991ETa instanceof C1ETX) {
            return 4;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C1ETI c1eti;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C1ETI) && (c1eti = (C1ETI) holder) != null) {
            c1eti.onViewAttachedToWindow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        C1ETI c1eti;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C1ETI) && (c1eti = (C1ETI) holder) != null) {
            c1eti.onViewDetachedFromWindow();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GifImageSpanUtilsKt.tryCatch(new ALambdaS133S0201000_49(this, i, holder, 4), new ALambdaS114S0101000_9(i, holder, 6));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        final Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return new C1ETI<C2286061ETh>(context, parent) { // from class: X.1ETL
                            @Override // X.C1ETI
                            public final void h2(AbstractC2285991ETa data) {
                                Intrinsics.checkNotNullParameter(data, "data");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, parent, R.layout.__res_0x7f0d0921, null);
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                            }
                        };
                    }
                    final Context context2 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    final C1ETF c1etf = this.a;
                    return new C1ETI<C1ETX>(context2, parent, c1etf) { // from class: X.1ETG
                        public final PrinterTextView b;

                        @Override // X.C1ETI
                        public final void onViewAttachedToWindow() {
                            this.b.LJIL();
                        }

                        @Override // X.C1ETI
                        public final void onViewDetachedFromWindow() {
                            this.b.LJJ();
                        }

                        @Override // X.C1ETI
                        public final void h2(AbstractC2285991ETa abstractC2285991ETa) {
                            boolean z;
                            String str;
                            C1919850zwy c1919850zwy;
                            final C1ETX data = (C1ETX) abstractC2285991ETa;
                            Intrinsics.checkNotNullParameter(data, "data");
                            ((ArrayList) this.b.l).clear();
                            C1ETO c1eto = data.e;
                            if (c1eto.c == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                if (c1eto.b == 1) {
                                    str = "增加";
                                } else {
                                    str = "减少";
                                }
                                C1ETJ c1etj = new C1ETJ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append((char) 8220);
                                sb.append(data.e.a);
                                sb.append((char) 8221);
                                c1etj.LIZ(StringBuilderCache.release(sb), new StyleSpan(1));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("内容已");
                                sb2.append(str);
                                sb2.append((char) 12290);
                                c1etj.LIZ(StringBuilderCache.release(sb2), new Object[0]);
                                c1etj.LIZ("取消推荐", new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060192)), new ClickableSpan() { // from class: X.1ETM
                                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                    public final void updateDrawState(TextPaint ds) {
                                        Intrinsics.checkNotNullParameter(ds, "ds");
                                    }

                                    @Override // android.text.style.ClickableSpan
                                    public final void onClick(View p0) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        C1ETF c1etf2 = this.a.a;
                                        if (c1etf2 != null) {
                                            c1etf2.onItemAction(1, data);
                                        }
                                    }
                                });
                                C2286011ETc c2286011ETc = data.c;
                                if (c2286011ETc != null && (c1919850zwy = c2286011ETc.LIZ) != null) {
                                    this.b.LJIJJLI(new C1ETC(c1919850zwy));
                                }
                                PrinterTextView.LJJIFFI(this.b, c1etj.LIZ, data.a, true);
                            } else {
                                C1ETJ c1etj2 = new C1ETJ();
                                c1etj2.LIZ("已取消。", new Object[0]);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append((char) 8220);
                                sb3.append(data.e.a);
                                sb3.append((char) 8221);
                                c1etj2.LIZ(StringBuilderCache.release(sb3), new StyleSpan(1));
                                c1etj2.LIZ("内容已恢复默认推荐。", new Object[0]);
                                PrinterTextView.LJJI(this.b, c1etj2.LIZ, false);
                            }
                            C945090aam.LIZIZ(data.a, "cancel", null);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context2, parent, R.layout.__res_0x7f0d0924, c1etf);
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            PrinterTextView printerTextView = (PrinterTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v1h);
                            printerTextView.setMovementMethod(LinkMovementMethod.getInstance());
                            this.b = printerTextView;
                        }
                    };
                }
                final Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                final C1ETF c1etf2 = this.a;
                return new C1ETI<C1ETW>(context3, parent, c1etf2) { // from class: X.1ETD
                    public final C1225430hsw b;

                    @Override // X.C1ETI
                    public final void h2(AbstractC2285991ETa abstractC2285991ETa) {
                        boolean z;
                        float f;
                        C2286011ETc c2286011ETc;
                        C1919850zwy c1919850zwy;
                        final C1ETW data = (C1ETW) abstractC2285991ETa;
                        Intrinsics.checkNotNullParameter(data, "data");
                        C1225430hsw c1225430hsw = this.b;
                        final C1ETF c1etf3 = this.a;
                        c1225430hsw.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bindSysRecommendKeyWordsMsg ");
                        sb.append(data);
                        C1225470ht0.LIZ("AnimPrintContainerLayout", StringBuilderCache.release(sb));
                        ((ArrayList) c1225430hsw.e.l).clear();
                        c1225430hsw.e.LJIJJLI(c1225430hsw);
                        int i2 = 0;
                        if (data.h) {
                            c1225430hsw.b = PrinterTextView.LJJIFFI(c1225430hsw.e, data.e, data.a, false) ? 1 : 0;
                        } else {
                            c1225430hsw.b = 0;
                            PrinterTextView.LJJI(c1225430hsw.e, data.e, false);
                        }
                        if (c1225430hsw.b == 1 && (c2286011ETc = data.c) != null && (c1919850zwy = c2286011ETc.LIZ) != null) {
                            c1225430hsw.e.LJIJJLI(new C1ETC(c1919850zwy));
                        }
                        RAKeyWordsListView rAKeyWordsListView = c1225430hsw.f;
                        if (c1225430hsw.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        rAKeyWordsListView.getClass();
                        rAKeyWordsListView.a = data;
                        if (data.f.isEmpty()) {
                            ViewExtensionsKt.makeGone(rAKeyWordsListView);
                        } else {
                            ViewExtensionsKt.LJIIIIZZ(rAKeyWordsListView);
                            int childCount = rAKeyWordsListView.getChildCount();
                            for (int i3 = 0; i3 < childCount; i3++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rAKeyWordsListView, i3);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                            }
                            int i4 = 0;
                            for (Object obj : data.f) {
                                int i5 = i4 + 1;
                                if (i4 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C1ETO c1eto = (C1ETO) obj;
                                if (i4 >= rAKeyWordsListView.getChildCount() - 1) {
                                    Context context4 = rAKeyWordsListView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                    View viewLIZ = RAKeyWordsListView.LIZ(context4);
                                    FrameLayout frameLayout = new FrameLayout(rAKeyWordsListView.getContext());
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                    layoutParams.gravity = 17;
                                    frameLayout.addView(viewLIZ, layoutParams);
                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    rAKeyWordsListView.addView(frameLayout, rAKeyWordsListView.getChildCount() - 1, layoutParams2);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rAKeyWordsListView, i4);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type android.widget.FrameLayout");
                                ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
                                AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3;
                                appCompatTextView.setText(c1eto.a);
                                ViewExtensionsKt.LJIIIIZZ(viewGroup);
                                if (c1eto.c == 0) {
                                    appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(rAKeyWordsListView.getContext(), R.color.__res_0x7f0608d0));
                                    appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f0828f5, 0);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, null);
                                    viewGroup.setBackgroundResource(R.drawable.__res_0x7f0814e0);
                                    i2 = 0;
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS1S0400000_2(viewGroup, c1eto, data, rAKeyWordsListView, 16));
                                    viewGroup.setBackgroundResource(R.drawable.__res_0x7f0814df);
                                    appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(rAKeyWordsListView.getContext(), R.color.__res_0x7f0608ce));
                                    i2 = 0;
                                    appCompatTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                                }
                                i4 = i5;
                            }
                            int i6 = data.g;
                            if ((i6 == 0 || i6 == 1) && (!data.f.isEmpty())) {
                                DuxTextView duxTextView = rAKeyWordsListView.d;
                                if (duxTextView != null) {
                                    ViewExtensionsKt.LJIIIIZZ(duxTextView);
                                }
                                DuxTextView duxTextView2 = rAKeyWordsListView.d;
                                if (duxTextView2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(duxTextView2, rAKeyWordsListView, 526));
                                }
                            } else {
                                DuxTextView duxTextView3 = rAKeyWordsListView.d;
                                if (duxTextView3 != null) {
                                    ViewExtensionsKt.makeGone(duxTextView3);
                                }
                            }
                            AnimatorSet animatorSet = rAKeyWordsListView.c;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            rAKeyWordsListView.c = null;
                            int childCount2 = rAKeyWordsListView.getChildCount();
                            while (i2 < childCount2) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rAKeyWordsListView, i2);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4, "getChildAt(...)");
                                if (ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4)) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rAKeyWordsListView, i2);
                                    if (z) {
                                        f = 0.0f;
                                    } else {
                                        f = 1.0f;
                                    }
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5.setAlpha(f);
                                }
                                i2++;
                            }
                        }
                        c1225430hsw.f.setOnKeywordItemClick(new C05FF() { // from class: X.1ETE
                            @Override // X.C05FF
                            public final void LIZ() {
                                C1ETF c1etf4 = c1etf3;
                                if (c1etf4 != null) {
                                    c1etf4.onItemAction(2, data);
                                }
                            }

                            @Override // X.C05FF
                            public final void LIZIZ(C1ETO sysRecommendKeyWord, C1ETW sysRecommendKeyWordsMsg) {
                                Intrinsics.checkNotNullParameter(sysRecommendKeyWord, "sysRecommendKeyWord");
                                Intrinsics.checkNotNullParameter(sysRecommendKeyWordsMsg, "sysRecommendKeyWordsMsg");
                                C1ETF c1etf4 = c1etf3;
                                if (c1etf4 != null) {
                                    c1etf4.onItemAction(0, sysRecommendKeyWord, sysRecommendKeyWordsMsg);
                                }
                            }
                        });
                        int i7 = data.a;
                        List<C1ETO> list = data.f;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C1ETO) it.next()).a);
                        }
                        C945090aam.LIZIZ(i7, "option", arrayList);
                        int i8 = data.a;
                        List<C1ETO> list2 = data.f;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((C1ETO) it2.next()).d);
                        }
                        HashSet<Integer> hashSet = C945090aam.LIZIZ;
                        if (!hashSet.contains(Integer.valueOf(i8))) {
                            hashSet.add(Integer.valueOf(i8));
                            Lazy lazy = LLMApi.LIZ;
                            LLMApi.LJI(new C2029207qR(arrayList2));
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(context3, "context");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        C1225430hsw c1225430hsw = new C1225430hsw(context3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1225430hsw, new RecyclerView.LayoutParams(-1, -2));
                        super(context3, c1225430hsw, c1etf2);
                        View view = this.itemView;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.llm.assist.AnimPrintContainerLayout");
                        this.b = (C1225430hsw) view;
                    }
                };
            }
            final Context context4 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            return new C1ETI<C2286031ETe>(context4, parent) { // from class: X.1ETK
                public final LottieAnimationView b;

                @Override // X.C1ETI
                public final void h2(AbstractC2285991ETa data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.b.playAnimation();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context4, parent, R.layout.__res_0x7f0d0926, null);
                    Intrinsics.checkNotNullParameter(context4, "context");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.b = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.p8q);
                }
            };
        }
        final Context context5 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        return new C1ETI<C1ETZ>(context5, parent) { // from class: X.1ETH
            public final PrinterTextView b;

            @Override // X.C1ETI
            public final void onViewAttachedToWindow() {
                this.b.LJIL();
            }

            @Override // X.C1ETI
            public final void onViewDetachedFromWindow() {
                this.b.LJJ();
            }

            @Override // X.C1ETI
            public final void h2(AbstractC2285991ETa abstractC2285991ETa) {
                C1919850zwy c1919850zwy;
                C1ETZ data = (C1ETZ) abstractC2285991ETa;
                Intrinsics.checkNotNullParameter(data, "data");
                ((ArrayList) this.b.l).clear();
                C2286011ETc c2286011ETc = data.c;
                if (c2286011ETc != null && (c1919850zwy = c2286011ETc.LIZ) != null) {
                    this.b.LJIJJLI(new C1ETC(c1919850zwy));
                }
                AbstractC2286001ETb abstractC2286001ETb = data.e;
                C1ETP c1etp = C1ETP.LIZ;
                if (Intrinsics.areEqual(abstractC2286001ETb, c1etp)) {
                    PrinterTextView.LJJIFFI(this.b, data.d, data.a, false);
                } else {
                    PrinterTextView.LJJI(this.b, data.d, true);
                }
                if (Intrinsics.areEqual(data.e, c1etp)) {
                    C945090aam.LIZIZ(data.a, "confuse", null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context5, parent, R.layout.__res_0x7f0d0928, null);
                Intrinsics.checkNotNullParameter(context5, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.b = (PrinterTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yca);
            }

            @Override // X.C1ETI
            public final void i2(int i2, AbstractC2285991ETa data) {
                Intrinsics.checkNotNullParameter(data, "data");
                super.i2(i2, data);
                if (data.b) {
                    ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 8388613;
                    this.b.setBackgroundResource(R.drawable.__res_0x7f0814e4);
                    PrinterTextView printerTextView = this.b;
                    printerTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(printerTextView.getContext(), R.color.white));
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams2).gravity = 8388611;
                this.b.setBackgroundResource(R.drawable.__res_0x7f0814e1);
                PrinterTextView printerTextView2 = this.b;
                printerTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(printerTextView2.getContext(), R.color.__res_0x7f0608cf));
            }
        };
    }
}
