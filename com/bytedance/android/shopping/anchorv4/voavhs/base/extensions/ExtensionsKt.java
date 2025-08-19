package com.bytedance.android.shopping.anchorv4.voavhs.base.extensions;

import X.C04WG;
import X.C0CTL;
import X.C0CYF;
import X.C337620D5h;
import X.InterfaceC319430CXi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.LocalImage;
import com.bytedance.android.shopping.anchorv4.dto.base.Padding;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.AnchorV4BaseInfoView$BaseInfoLayoutOnHierarchyChangeListener$onChildViewRemoved$$inlined$cacheSimpleDraweeView$1;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class ExtensionsKt {
    public static final HashMap<String, WeakReference<Bitmap>> LIZ = new HashMap<>();

    public static final void LIZ(LinearLayout linearLayout, int i) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    linearLayout.setVerticalGravity(48);
                    return;
                } else {
                    linearLayout.setVerticalGravity(80);
                    return;
                }
            }
            linearLayout.setVerticalGravity(16);
            return;
        }
        linearLayout.setVerticalGravity(48);
    }

    public static final void LIZIZ(ViewGroup viewGroup, InterfaceC319430CXi hub) {
        ActionHubAccessor actionHubAccessor;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(hub, "hub");
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            KeyEvent.Callback callback = (View) it2.next();
            if ((callback instanceof ActionHubAccessor) && (actionHubAccessor = (ActionHubAccessor) callback) != null) {
                actionHubAccessor.dispatchPossibleShow();
            }
            if (callback instanceof ViewGroup) {
                LIZIZ((ViewGroup) callback, hub);
            }
        }
    }

    public static final void LJ(ViewGroup viewGroup, InterfaceC319430CXi hub) {
        ActionHubAccessor actionHubAccessor;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(hub, "hub");
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            KeyEvent.Callback callback = (View) it2.next();
            if ((callback instanceof ActionHubAccessor) && (actionHubAccessor = (ActionHubAccessor) callback) != null) {
                actionHubAccessor.setActionHub(hub);
            }
            if (callback instanceof ViewGroup) {
                LJ((ViewGroup) callback, hub);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJFF(ViewGroup viewGroup, Function1<? super ShowEvent, Unit> process) {
        C0CYF c0cyf;
        List<ShowEvent> listShowEvent;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(process, "process");
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            KeyEvent.Callback callback = (View) it2.next();
            if ((callback instanceof C0CYF) && (c0cyf = (C0CYF) callback) != null && (listShowEvent = c0cyf.showEvent()) != null) {
                Iterator<T> it3 = listShowEvent.iterator();
                while (it3.hasNext()) {
                    process.invoke(it3.next());
                }
            }
            if (callback instanceof ViewGroup) {
                LJFF((ViewGroup) callback, process);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View LJI(ViewGroup viewGroup, String str) {
        ViewGroup viewGroup2;
        View viewLJI;
        C0CTL c0ctl;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            String viewTag = null;
            if (!it2.hasNext()) {
                return null;
            }
            View view = (View) it2.next();
            if ((view instanceof C0CTL) && (c0ctl = (C0CTL) view) != null) {
                viewTag = c0ctl.getViewTag();
            }
            if (Intrinsics.areEqual(viewTag, str)) {
                return view;
            }
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null && (viewLJI = LJI(viewGroup2, str)) != null) {
                return viewLJI;
            }
        }
    }

    public static final View LJIIJ(ViewGroup viewGroup, String refId) {
        ViewGroup viewGroup2;
        View viewLJIIJ;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(refId, "refId");
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            if (Intrinsics.areEqual(view.getTag(), refId)) {
                return view;
            }
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null && (viewLJIIJ = LJIIJ(viewGroup2, refId)) != null) {
                return viewLJIIJ;
            }
        }
        return null;
    }

    public static final void LJIIIZ(final View view, final Background background) {
        Drawable drawableLIZIZ;
        final String str;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (background != null) {
            Padding padding = background.getPadding();
            if (padding != null) {
                view.setPadding(DimensUtilKt.getDp(Integer.valueOf(padding.getLeft())), DimensUtilKt.getDp(Integer.valueOf(padding.getTop())), DimensUtilKt.getDp(Integer.valueOf(padding.getRight())), DimensUtilKt.getDp(Integer.valueOf(padding.getBottom())));
            }
            if (background != null && background.getBackgroundImageModel() != null) {
                if (background.getBackgroundImageModel().getRemote() != null) {
                    List<String> urlList = background.getBackgroundImageModel().getRemote().getUrlList();
                    if (urlList == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                        str = "";
                    }
                    WeakReference<Bitmap> weakReference = LIZ.get(str);
                    if (weakReference != null && (bitmap = weakReference.get()) != null) {
                        Drawable drawableLJII = LJII(view.getContext(), bitmap, background.getMaskColor());
                        if (drawableLJII != null) {
                            view.setBackground(drawableLJII);
                            return;
                        }
                        return;
                    }
                    ECFrescoHelper.loadBitmapSynchronized(background.getBackgroundImageModel().getRemote(), -1, -1, new ECFrescoHelper.ConsumerC() { // from class: X.0Ce6
                        @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.ConsumerC
                        public final void accept(Object obj) {
                            final Bitmap bitmap2 = (Bitmap) obj;
                            final View view2 = view;
                            final Background background2 = background;
                            final String str2 = str;
                            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Cg7
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Drawable drawableLJII2 = ExtensionsKt.LJII(view2.getContext(), bitmap2, background2.getMaskColor());
                                    if (drawableLJII2 != null) {
                                        view2.setBackground(drawableLJII2);
                                    }
                                    ExtensionsKt.LIZ.put(str2, new WeakReference<>(bitmap2));
                                }
                            });
                        }
                    });
                    return;
                }
                if (background.getBackgroundImageModel().getLocal() != null) {
                    LocalImage local = background.getBackgroundImageModel().getLocal();
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String maskColor = background.getMaskColor();
                    if (C337620D5h.LIZJ(maskColor)) {
                        drawableLIZIZ = new LayerDrawable(new Drawable[]{ImageExtensionsKt.LIZIZ(local, context), new ColorDrawable(C04WG.LIZ(0, maskColor))});
                    } else {
                        drawableLIZIZ = ImageExtensionsKt.LIZIZ(local, context);
                    }
                    view.setBackground(drawableLIZIZ);
                    return;
                }
                return;
            }
        }
        view.setBackground(DrawableDslKt.shapeDrawable(new Function1<IGradientDrawable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt$setBackground$3
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00f0  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0115  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.commerce.base.drawable.IGradientDrawable r13) {
                /*
                    Method dump skipped, instructions count: 360
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt$setBackground$3.invoke(java.lang.Object):java.lang.Object");
            }
        }));
    }

    public static final void LJIIIIZZ(View theView, ImageModel imageModel) {
        Intrinsics.checkNotNullParameter(theView, "theView");
        if (imageModel != null) {
            if (imageModel.getRemote() != null) {
                if (imageModel.getRemote().getWidth() > 0 && imageModel.getRemote().getHeight() > 0) {
                    ViewGroup.LayoutParams layoutParams = theView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = DimensUtilKt.getDp(Integer.valueOf(imageModel.getRemote().getWidth()));
                        layoutParams.height = DimensUtilKt.getDp(Integer.valueOf(imageModel.getRemote().getHeight()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(theView, layoutParams);
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(theView, new ViewGroup.LayoutParams(DimensUtilKt.getDp(Integer.valueOf(imageModel.getRemote().getWidth())), DimensUtilKt.getDp(Integer.valueOf(imageModel.getRemote().getHeight()))));
                    return;
                }
            } else if (imageModel != null) {
            }
            if (imageModel.getLocal() != null && imageModel.getLocal().getWidth() > 0 && imageModel.getLocal().getHeight() > 0) {
                ViewGroup.LayoutParams layoutParams2 = theView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = DimensUtilKt.getDp(Integer.valueOf(imageModel.getLocal().getWidth()));
                    layoutParams2.height = DimensUtilKt.getDp(Integer.valueOf(imageModel.getLocal().getHeight()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(theView, layoutParams2);
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(theView, new ViewGroup.LayoutParams(DimensUtilKt.getDp(Integer.valueOf(imageModel.getLocal().getWidth())), DimensUtilKt.getDp(Integer.valueOf(imageModel.getLocal().getHeight()))));
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams3 = theView.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.width = -2;
            layoutParams3.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(theView, layoutParams3);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(theView, new ViewGroup.LayoutParams(-2, -2));
    }

    public static final Drawable LJII(Context context, Bitmap bitmap, String str) {
        if (context == null) {
            return null;
        }
        if (C337620D5h.LIZJ(str)) {
            return new LayerDrawable(new Drawable[]{new BitmapDrawable(context.getResources(), bitmap), new ColorDrawable(C04WG.LIZ(0, str))});
        }
        return new BitmapDrawable(context.getResources(), bitmap);
    }

    public static final void LIZJ(ViewGroup viewGroup, List result, AnchorV4BaseInfoView$BaseInfoLayoutOnHierarchyChangeListener$onChildViewRemoved$$inlined$cacheSimpleDraweeView$1 predicate) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        for (View view : ViewKt.getChildren(viewGroup)) {
            if (((Boolean) predicate.invoke(view)).booleanValue()) {
                ((ArrayList) result).add(view);
            } else if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                LIZJ(viewGroup2, result, predicate);
            }
        }
    }

    public static final void LIZLLL(ViewGroup viewGroup, String str, List<View> result) {
        ViewGroup viewGroup2;
        C0CTL c0ctl;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            KeyEvent.Callback callback = (View) it2.next();
            String viewTag = null;
            if ((callback instanceof C0CTL) && (c0ctl = (C0CTL) callback) != null) {
                viewTag = c0ctl.getViewTag();
            }
            if (Intrinsics.areEqual(viewTag, str)) {
                Intrinsics.checkNotNull(callback);
                ((ArrayList) result).add(callback);
            }
            if ((callback instanceof ViewGroup) && (viewGroup2 = (ViewGroup) callback) != null) {
                LIZLLL(viewGroup2, str, result);
            }
        }
    }
}
