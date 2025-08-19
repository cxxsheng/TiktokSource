package com.bytedance.android.shopping.buynow.yata.abilities;

import X.C08FX;
import X.C08FY;
import X.C0E6Y;
import X.C337470D4s;
import X.C337620D5h;
import X.C352390Dkw;
import X.C352400Dkx;
import X.C352520Dl9;
import X.C352740DlV;
import X.C353950DnS;
import X.C354450DoG;
import X.InterfaceC353890DnM;
import android.app.Activity;
import android.view.View;
import android.widget.HorizontalScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.jedi.arch.JediView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowUIAbility implements InterfaceC353890DnM {
    public final Activity LIZ;
    public final BuyNowFragment LIZIZ;
    public final BuyNowViewModel LIZJ;
    public final YaTaInstance LIZLLL;

    @Override // X.InterfaceC353890DnM
    public void quitPage() {
        C352390Dkw.LIZ(this.LIZ, this.LIZIZ);
    }

    private final HorizontalScrollView findParentScrollView(View view) {
        Object parent;
        View view2;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View) || (view2 = (View) parent) == null) {
            return null;
        }
        if (view2 instanceof HorizontalScrollView) {
            return (HorizontalScrollView) view2;
        }
        return findParentScrollView(view2);
    }

    @Override // X.InterfaceC353890DnM
    public View getViewByCode(String str) {
        if (Intrinsics.areEqual(str, "main_scroll_view")) {
            return this.LIZIZ._$_findCachedViewById(R.id.a0c);
        }
        return null;
    }

    @Override // X.InterfaceC353890DnM
    public void registerPageVisibilityChangeListener(C08FY listener) {
        C08FX c08fx;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((listener instanceof C08FX) && (c08fx = (C08FX) listener) != null) {
            BuyNowFragment buyNowFragment = this.LIZIZ;
            buyNowFragment.getClass();
            JediView.DefaultImpls.getLifecycleOwner(buyNowFragment);
            buyNowFragment.getLifecycle().addObserver(c08fx);
        }
    }

    @Override // X.InterfaceC353890DnM
    public void setDialog(boolean z) {
        if (z) {
            C352740DlV c352740DlV = this.LIZIZ.r;
            if (c352740DlV != null) {
                c352740DlV.LIZ.setVisibility(0);
                return;
            }
            return;
        }
        C352740DlV c352740DlV2 = this.LIZIZ.r;
        if (c352740DlV2 == null) {
            return;
        }
        c352740DlV2.LIZ.setVisibility(8);
    }

    @Override // X.InterfaceC353890DnM
    public void setLoading(boolean z) {
        if (z) {
            C352400Dkx c352400Dkx = this.LIZIZ.k;
            if (c352400Dkx != null) {
                c352400Dkx.LIZIZ(new C352520Dl9(false, false));
                return;
            }
            return;
        }
        C352400Dkx c352400Dkx2 = this.LIZIZ.k;
        if (c352400Dkx2 == null) {
            return;
        }
        c352400Dkx2.LIZJ();
    }

    @Override // X.InterfaceC353890DnM
    public void unregisterPageVisibilityChangeListener(C08FY c08fy) {
        C08FX c08fx;
        if ((c08fy instanceof C08FX) && (c08fx = (C08FX) c08fy) != null) {
            BuyNowFragment buyNowFragment = this.LIZIZ;
            buyNowFragment.getClass();
            JediView.DefaultImpls.getLifecycleOwner(buyNowFragment);
            buyNowFragment.getLifecycle().removeObserver(c08fx);
        }
    }

    @Override // X.InterfaceC353890DnM
    public View findSliceView(Map<String, ?> map) {
        boolean z;
        C0E6Y c0e6y;
        String strLJIJJ;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c0e6y = (C0E6Y) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZLLL.LJIJI(new ALambdaS891S0100000_7(map, (Map<String, ?>) 290)))) == null || (strLJIJJ = c0e6y.LJIJJ()) == null || strLJIJJ.length() == 0) {
            return null;
        }
        return this.LIZLLL.LJJIJIIJIL(strLJIJJ);
    }

    @Override // X.InterfaceC353890DnM
    public void setStatusBar(String theme) {
        ImmersionBar immersionBarWith;
        Intrinsics.checkNotNullParameter(theme, "theme");
        if (Intrinsics.areEqual(theme, "dark")) {
            ImmersionBar immersionBarWith2 = ImmersionBar.with(this.LIZ);
            if (immersionBarWith2 != null) {
                immersionBarWith2.statusBarDarkFont(false);
                immersionBarWith2.init();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(theme, "light") || (immersionBarWith = ImmersionBar.with(this.LIZ)) == null) {
            return;
        }
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // X.InterfaceC353890DnM
    public Object getPageStatusValueForKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1992012396:
                if (!key.equals("duration")) {
                    return null;
                }
                return Long.valueOf(System.currentTimeMillis() - this.LIZJ.a.LJ);
            case -1340077734:
                if (!key.equals("page_hidden")) {
                    return null;
                }
                ShoppingOpenAppBackLogWatcher.LIZ.getClass();
                return Integer.valueOf(C337620D5h.LJIILIIL(Boolean.valueOf(ShoppingOpenAppBackLogWatcher.LJ)));
            case 360133620:
                if (!key.equals("startup_status")) {
                    return null;
                }
                return this.LIZJ.j;
            case 876458707:
                if (!key.equals("popup_codes")) {
                    return null;
                }
                return CollectionsKt___CollectionsKt.joinToString$default(this.LIZJ.k, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            default:
                return null;
        }
    }

    @Override // X.InterfaceC353890DnM
    public Map<String, Integer> getBoundingRect(View view) {
        View view2;
        SlcRenderContext slcRenderContext;
        SlcDisplayMetrics displayMetrics;
        if (view == null || (view2 = this.LIZIZ.getView()) == null || (slcRenderContext = this.LIZIZ.q) == null || (displayMetrics = slcRenderContext.getDisplayMetrics()) == null) {
            return null;
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("width", Integer.valueOf((int) SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(view.getWidth()), displayMetrics))), TuplesKt.to("height", Integer.valueOf((int) SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(view.getHeight()), displayMetrics))), TuplesKt.to("top", Integer.valueOf((int) SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(C353950DnS.LIZIZ(view, view2)), displayMetrics))), TuplesKt.to("left", Integer.valueOf((int) SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(C353950DnS.LIZ(view, view2)), displayMetrics))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    @Override // X.InterfaceC353890DnM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<java.lang.Integer, java.lang.String> getSliceMetaInfo(java.util.Map<java.lang.String, ?> r12) {
        /*
            r11 = this;
            if (r12 == 0) goto Ld
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto Ld
            r0 = 0
        L9:
            r7 = 0
            if (r0 == 0) goto Lf
            return r7
        Ld:
            r0 = 1
            goto L9
        Lf:
            com.bytedance.android.ec.yata.YaTaInstance r1 = r11.LIZLLL
            java.lang.String r0 = "body"
            java.util.List r6 = r1.LJIILLIIL(r0)
            r5 = -1
            if (r6 == 0) goto L7e
            java.util.Iterator r10 = r6.iterator()
            r9 = 0
        L1f:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r4 = r10.next()
            X.0E6Y r4 = (X.C0E6Y) r4
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L71
            java.util.Set r0 = r12.entrySet()
            java.util.Iterator r8 = r0.iterator()
        L39:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r3 = r8.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r2 = r3.getKey()
            java.lang.String r2 = (java.lang.String) r2
            X.0E6m r0 = r4.getNodeInfo()
            com.bytedance.android.ec.yata.common.protocol.data.NodeData r1 = r0.getNodeData()
            if (r1 == 0) goto L63
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r1 = r1.LJIIIZ(r2, r0)
            boolean r0 = r1 instanceof java.lang.Object
            if (r0 != 0) goto L64
        L63:
            r1 = r7
        L64:
            java.lang.Object r0 = r3.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L39
            int r9 = r9 + 1
            goto L1f
        L71:
            r5 = r9
        L72:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r6, r5)
            X.0E6Y r0 = (X.C0E6Y) r0
            if (r0 == 0) goto L7e
            java.lang.String r7 = r0.LJIJJ()
        L7e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.yata.abilities.BuyNowUIAbility.getSliceMetaInfo(java.util.Map):kotlin.Pair");
    }

    @Override // X.InterfaceC353890DnM
    public void scrollItemToPosition(View touchView, String position) {
        Intrinsics.checkNotNullParameter(touchView, "touchView");
        Intrinsics.checkNotNullParameter(position, "position");
        if (Intrinsics.areEqual(position, "horizontal_center")) {
            C353950DnS.LIZJ(touchView, findParentScrollView(touchView));
        }
    }

    @Override // X.InterfaceC353890DnM
    public void scrollToPosition(View targetView, String position) {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(position, "position");
        if (Intrinsics.areEqual(position, "top")) {
            if (targetView instanceof RecyclerView) {
                C337470D4s.LJ((RecyclerView) targetView);
            }
        } else {
            if (!Intrinsics.areEqual(position, "bottom") || !(targetView instanceof RecyclerView) || (adapter = (recyclerView = (RecyclerView) targetView).getAdapter()) == null) {
                return;
            }
            Integer numValueOf = Integer.valueOf(adapter.getItemCount());
            if (numValueOf.intValue() <= 0) {
                return;
            }
            recyclerView.scrollToPosition(numValueOf.intValue() - 1);
        }
    }

    @Override // X.InterfaceC353890DnM
    public void registerHybridEvent(String eventName, IECJsEventSubscriber listener, C354450DoG config) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZIZ.h == null) {
        } else {
            throw null;
        }
    }

    public BuyNowUIAbility(Activity activity, BuyNowFragment buyNowFragment, BuyNowViewModel viewModel, YaTaInstance yataInstance) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(buyNowFragment, "buyNowFragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        this.LIZ = activity;
        this.LIZIZ = buyNowFragment;
        this.LIZJ = viewModel;
        this.LIZLLL = yataInstance;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01aa  */
    @Override // X.InterfaceC353890DnM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void scrollToComponent(android.view.View r20, android.view.View r21, java.lang.Integer r22, java.util.Map<java.lang.String, ?> r23, final java.lang.String r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.yata.abilities.BuyNowUIAbility.scrollToComponent(android.view.View, android.view.View, java.lang.Integer, java.util.Map, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
