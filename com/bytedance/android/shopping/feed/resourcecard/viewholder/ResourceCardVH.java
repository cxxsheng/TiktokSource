package com.bytedance.android.shopping.feed.resourcecard.viewholder;

import X.C0DCT;
import X.C0DE8;
import X.C0DHV;
import X.C0DHX;
import X.C0DHZ;
import X.C0E5M;
import X.InterfaceC338530D8u;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.resourcecard.frequency.MallDivertShowJudge;
import com.bytedance.android.shopping.feed.resourcecard.viewholder.ResourceCardVH;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class ResourceCardVH extends JediSimpleViewHolder<C0DCT<C0DE8>> {
    public final ProductFeedAdapter a;
    public final Lazy b;
    public final List<C0DE8> c;
    public C0DE8 d;
    public final Rect e;
    public final C0DHX f;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ProductFeedViewModel h2() {
        return (ProductFeedViewModel) this.b.getValue();
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void detachFromWindow() {
        C0DHV c0dhvLJIIIIZZ;
        C0DHV c0dhvLJIIIIZZ2;
        super.detachFromWindow();
        C0DE8 c0de8 = this.d;
        if (c0de8 != null && (c0dhvLJIIIIZZ2 = c0de8.LJIIIIZZ()) != null && c0dhvLJIIIIZZ2.LJIIZILJ() == 7) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.itemView.getViewTreeObserver(), this.f);
        }
        C0DE8 c0de82 = this.d;
        if (c0de82 != null && (c0dhvLJIIIIZZ = c0de82.LJIIIIZZ()) != null && c0dhvLJIIIIZZ.LJIIZILJ() == 9) {
            h2().ul1(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x0307 A[PHI: r29
      0x0307: PHI (r29v2 java.lang.String) = (r29v0 java.lang.String), (r29v3 java.lang.String) binds: [B:345:0x04c9, B:209:0x0305] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:385:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void attachToWindow() {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.resourcecard.viewholder.ResourceCardVH.attachToWindow():void");
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C0DCT<C0DE8> c0dct) {
        int iLIZ;
        int size;
        int size2;
        ProductFeedViewModel productFeedViewModel;
        List<? extends Object> list;
        ProductFeedViewModel productFeedViewModel2;
        List<? extends Object> list2;
        ProductFeedViewModel productFeedViewModel3;
        AnchorV3Param anchorV3ParamAl1;
        C0DE8 c0de8;
        String str;
        C0DHV c0dhvLJIIIIZZ;
        C0DHV c0dhvLJIIIIZZ2;
        C0DHV c0dhvLJIIIIZZ3;
        C0DCT<C0DE8> item = c0dct;
        Intrinsics.checkNotNullParameter(item, "item");
        C0DE8 c0de82 = item.LIZIZ;
        if (c0de82 != null && (c0dhvLJIIIIZZ3 = c0de82.LJIIIIZZ()) != null) {
            iLIZ = c0dhvLJIIIIZZ3.LIZ();
        } else {
            iLIZ = 0;
        }
        if (iLIZ > 0) {
            C0DE8 c0de83 = item.LIZIZ;
            if (c0de83 != null) {
                c0de83.LJIL = getAdapterPosition();
            }
        } else {
            C0DE8 c0de84 = item.LIZIZ;
            if (c0de84 != null) {
                int adapterPosition = getAdapterPosition();
                C0DE8 c0de85 = item.LIZIZ;
                if (c0de85 != null && (productFeedViewModel2 = c0de85.LJIJ) != null && (list2 = productFeedViewModel2.b) != null) {
                    size = list2.size();
                } else {
                    size = 1;
                }
                int i = adapterPosition - size;
                C0DE8 c0de86 = item.LIZIZ;
                if (c0de86 != null && (productFeedViewModel = c0de86.LJIJ) != null && (list = productFeedViewModel.f) != null) {
                    size2 = list.size();
                } else {
                    size2 = 0;
                }
                c0de84.LJIL = (i - size2) - h2().el1(getAdapterPosition());
            }
        }
        C0DE8 c0de87 = item.LIZIZ;
        if (!Intrinsics.areEqual(this.d, c0de87)) {
            this.d = c0de87;
            C0DE8 c0de88 = this.d;
            if (c0de88 != null) {
                View view = this.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.resourcecard.view.ResourceCardView");
                ((C0DHZ) view).LIZIZ(c0de88);
            }
        }
        if (this.a.H) {
            C0DE8 c0de89 = this.d;
            if (c0de89 != null && (productFeedViewModel3 = c0de89.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel3.al1()) != null) {
                C0E5M c0e5m = C0E5M.LIZ;
                InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                if (interfaceC338530D8u != null) {
                    interfaceC338530D8u.LIZ("guess_u_like_render_end");
                }
                C0DE8 c0de810 = this.d;
                if ((c0de810 != null && (c0dhvLJIIIIZZ2 = c0de810.LJIIIIZZ()) != null && c0dhvLJIIIIZZ2.LJIIZILJ() == 7) || ((c0de8 = this.d) != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && c0dhvLJIIIIZZ.LJIIZILJ() == 9)) {
                    str = "guide_mall";
                } else {
                    str = "resource";
                }
                InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                if (interfaceC338530D8u2 != null) {
                    interfaceC338530D8u2.LIZIZ(str, "guess_u_like_type");
                }
                if (!this.a.G) {
                    InterfaceC338530D8u interfaceC338530D8u3 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                    if (interfaceC338530D8u3 != null) {
                        interfaceC338530D8u3.LIZ("render_end");
                    }
                    InterfaceC338530D8u interfaceC338530D8u4 = c0e5m.get(anchorV3ParamAl1.getFullPageMonitorName());
                    if (interfaceC338530D8u4 != null) {
                        interfaceC338530D8u4.report();
                    }
                }
            }
            this.a.H = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0DHX] */
    public ResourceCardVH(Context context, ProductFeedAdapter adapter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        C0DHZ c0dhz = new C0DHZ(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0dhz, new RecyclerView.LayoutParams(-1, -2));
        super(c0dhz);
        this.a = adapter;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ProductFeedViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 28));
        this.c = new ArrayList();
        this.e = new Rect();
        this.f = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0DHX
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Lazy<MallDivertShowJudge> lazy = MallDivertShowJudge.LJI;
                if (!C340390DFy.LIZ().LIZ()) {
                    return;
                }
                ResourceCardVH resourceCardVH = this.a;
                resourceCardVH.itemView.getLocalVisibleRect(resourceCardVH.e);
                if (this.a.e.height() > this.a.itemView.getMeasuredHeight() / 2) {
                    MallDivertShowJudge mallDivertShowJudgeLIZ = C340390DFy.LIZ();
                    if (mallDivertShowJudgeLIZ.LIZ == 2 && mallDivertShowJudgeLIZ.LIZ()) {
                        mallDivertShowJudgeLIZ.LIZLLL = mallDivertShowJudgeLIZ.LJ;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        mallDivertShowJudgeLIZ.LIZJ = jCurrentTimeMillis;
                        C0DI4.LIZ.getClass();
                        ECSPService.INSTANCE.setLong("ec_last_hit_mall_time", jCurrentTimeMillis);
                    }
                }
            }
        };
    }
}
