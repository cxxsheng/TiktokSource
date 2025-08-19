package com.bytedance.android.shopping.anchorv3.view;

import X.C0XNL;
import X.C20584215Zt;
import X.C324750ChS;
import X.C324970Cho;
import X.C324980Chp;
import X.C325000Chr;
import X.C332620Cu9;
import X.InterfaceC324990Chq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.guessulike.model.FeedbackItem;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeFeedbackView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class AnchorV3GuessULikeFeedbackView extends ConstraintLayout {
    public RecyclerView a;
    public RecyclerView.Adapter<?> b;
    public int c;
    public Function0<String> d;
    public String e;
    public C332620Cu9 f;
    public boolean g;
    public InterfaceC324990Chq h;
    public Function0<Unit> i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final RecyclerView f7032m;
    public final TextView n;
    public final FrameLayout o;
    public final ImageView p;
    public final List<FeedbackItem> q;
    public final List<FeedbackItem> r;
    public final GestureDetectorCompat s;

    /* renamed from: t, reason: collision with root package name */
    public final C325000Chr f7033t;
    public final C324980Chp u;
    public boolean v;

    static {
        new Object() { // from class: X.0CQf
        };
    }

    public final void E1() {
        C324750ChS c324750ChS;
        TextView textView = this.n;
        if (textView != null) {
            textView.setVisibility(8);
        }
        RecyclerView recyclerView = this.f7032m;
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C324750ChS) && (c324750ChS = (C324750ChS) adapter) != null) {
            List<FeedbackItem> list = this.r;
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            c324750ChS.b = list;
            c324750ChS.notifyDataSetChanged();
        }
    }

    public final boolean L1(String str) {
        if (!C20584215Zt.LIZ.getShowSearchSameProductEntry() || str == null || !(!StringsKt__StringsKt.isBlank(str)) || !this.g) {
            return false;
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3GuessULikeFeedbackView", "com_bytedance_android_shopping_anchorv3_view_AnchorV3GuessULikeFeedbackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorV3GuessULikeFeedbackView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0Chr] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0Chp] */
    public AnchorV3GuessULikeFeedbackView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0cb3, this);
        this.c = -1;
        this.e = "product";
        this.f7032m = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.il_);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f49);
        this.o = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xfz);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ilq);
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0Chs
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.k = true;
            }
        });
        this.f7033t = new RecyclerView.OnScrollListener() { // from class: X.0Chr
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (this.a.getVisibility() == 0) {
                    AnchorV3GuessULikeFeedbackView anchorV3GuessULikeFeedbackView = this.a;
                    if (anchorV3GuessULikeFeedbackView.j == 0 && i2 == 1 && !anchorV3GuessULikeFeedbackView.k) {
                        anchorV3GuessULikeFeedbackView.H1(null, "3", false);
                    }
                }
                this.a.j = i2;
            }
        };
        this.u = new RecyclerView.OnItemTouchListener() { // from class: X.0Chp
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.getVisibility() == 0 && e.getAction() == 1) {
                    AnchorV3GuessULikeFeedbackView anchorV3GuessULikeFeedbackView = this.a;
                    anchorV3GuessULikeFeedbackView.k = false;
                    if (anchorV3GuessULikeFeedbackView.j == 1) {
                        anchorV3GuessULikeFeedbackView.H1(null, "3", false);
                    }
                }
                this.a.s.onTouchEvent(e);
                return false;
            }
        };
    }

    public final void H1(View view, String str, boolean z) {
        int i;
        String strInvoke;
        String commodityType;
        ItemCardProductStruct itemCardProductStructLJFF;
        ItemCardProductStruct itemCardProductStructLJFF2;
        String similarLink;
        RecyclerView.Adapter<?> adapter;
        RecyclerView.Adapter<?> adapter2;
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        String commodityType2;
        String productId;
        ItemCardProductStruct itemCardProductStructLJFF3;
        ItemCardProductStruct itemCardProductStructLJFF4;
        String strInvoke2;
        InterfaceC324990Chq interfaceC324990Chq;
        String strInvoke3;
        String productId2;
        String commodityType3;
        ItemCardProductStruct itemCardProductStructLJFF5;
        ItemCardProductStruct itemCardProductStructLJFF6;
        ItemCardProductStruct itemCardProductStructLJFF7;
        ItemCardProductStruct.ProductExtra extra;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
        String str2 = "";
        String productId3 = null;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        productId3 = null;
        if (z) {
            C332620Cu9 c332620Cu9 = this.f;
            if (c332620Cu9 != null && (itemCardProductStructLJFF7 = c332620Cu9.LJFF()) != null && (extra = itemCardProductStructLJFF7.getExtra()) != null) {
                similarLink = extra.getSimilarLink();
            } else {
                similarLink = null;
            }
            if (L1(similarLink) && (interfaceC324990Chq = this.h) != null) {
                getContext();
                String str3 = this.e;
                Function0<String> function0 = this.d;
                if (function0 == null || (strInvoke3 = function0.invoke()) == null) {
                    strInvoke3 = "";
                }
                C332620Cu9 c332620Cu92 = this.f;
                if (c332620Cu92 == null || (itemCardProductStructLJFF6 = c332620Cu92.LJFF()) == null || (productId2 = itemCardProductStructLJFF6.getProductId()) == null) {
                    productId2 = "";
                }
                C332620Cu9 c332620Cu93 = this.f;
                if (c332620Cu93 != null && (itemCardProductStructLJFF5 = c332620Cu93.LJFF()) != null) {
                    commodityType3 = itemCardProductStructLJFF5.getCommodityType();
                } else {
                    commodityType3 = null;
                }
                interfaceC324990Chq.LJII(str3, strInvoke3, productId2, commodityType3);
            }
            InterfaceC324990Chq interfaceC324990Chq2 = this.h;
            if (interfaceC324990Chq2 != null) {
                String str4 = this.e;
                Function0<String> function02 = this.d;
                if (function02 != null && (strInvoke2 = function02.invoke()) != null) {
                    str2 = strInvoke2;
                }
                C332620Cu9 c332620Cu94 = this.f;
                if (c332620Cu94 != null && (itemCardProductStructLJFF4 = c332620Cu94.LJFF()) != null) {
                    commodityType2 = itemCardProductStructLJFF4.getCommodityType();
                } else {
                    commodityType2 = null;
                }
                C332620Cu9 c332620Cu95 = this.f;
                if (c332620Cu95 != null && (itemCardProductStructLJFF3 = c332620Cu95.LJFF()) != null) {
                    productId = itemCardProductStructLJFF3.getProductId();
                } else {
                    productId = null;
                }
                getContext();
                interfaceC324990Chq2.LIZLLL(str4, str2, commodityType2, productId);
            }
            if (view != null) {
                this.c = -1;
                RecyclerView recyclerView = this.a;
                if (recyclerView != null) {
                    this.c = recyclerView.getChildAdapterPosition(view);
                }
                C324970Cho.LIZ.getClass();
                int i2 = C324970Cho.LIZJ;
                RecyclerView recyclerView2 = this.a;
                if (recyclerView2 != null && (layoutManager = recyclerView2.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i2)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.apn);
                }
                if (i2 != this.c && i2 > 0 && (adapter = this.b) != null && i2 < adapter.getItemCount() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0 && (adapter2 = this.b) != null) {
                    adapter2.notifyItemChanged(i2, "hide_feedback");
                }
            }
            C324970Cho c324970Cho = C324970Cho.LIZ;
            int i3 = this.c;
            c324970Cho.getClass();
            C324970Cho.LIZJ = i3;
            E1();
            return;
        }
        InterfaceC324990Chq interfaceC324990Chq3 = this.h;
        if (interfaceC324990Chq3 == null) {
            return;
        }
        String str5 = this.e;
        Function0<String> function03 = this.d;
        if (function03 == null || (strInvoke = function03.invoke()) == null) {
            strInvoke = "";
        }
        C332620Cu9 c332620Cu96 = this.f;
        if (c332620Cu96 != null && (itemCardProductStructLJFF2 = c332620Cu96.LJFF()) != null) {
            commodityType = itemCardProductStructLJFF2.getCommodityType();
        } else {
            commodityType = null;
        }
        C332620Cu9 c332620Cu97 = this.f;
        if (c332620Cu97 != null && (itemCardProductStructLJFF = c332620Cu97.LJFF()) != null) {
            productId3 = itemCardProductStructLJFF.getProductId();
        }
        getContext();
        interfaceC324990Chq3.LJI(str5, strInvoke, commodityType, productId3, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x011e A[PHI: r4
      0x011e: PHI (r4v1 com.bytedance.android.shopping.anchorv3.guessulike.model.NegFeedbackStyle) = 
      (r4v10 com.bytedance.android.shopping.anchorv3.guessulike.model.NegFeedbackStyle)
      (r4v0 com.bytedance.android.shopping.anchorv3.guessulike.model.NegFeedbackStyle)
      (r4v8 com.bytedance.android.shopping.anchorv3.guessulike.model.NegFeedbackStyle)
      (r4v8 com.bytedance.android.shopping.anchorv3.guessulike.model.NegFeedbackStyle)
     binds: [B:25:0x00b0, B:27:0x00b6, B:32:0x00c8, B:34:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeFeedbackView$initFeedbackRV$itemClickCB$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(final X.C332620Cu9 r14, kotlin.jvm.functions.Function0 r15, androidx.recyclerview.widget.RecyclerView r16, androidx.recyclerview.widget.RecyclerView.Adapter r17, boolean r18, final X.C332610Cu8 r19, kotlin.jvm.functions.Function0 r20) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeFeedbackView.D1(X.0Cu9, kotlin.jvm.functions.Function0, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$Adapter, boolean, X.0Cu8, kotlin.jvm.functions.Function0):void");
    }
}
