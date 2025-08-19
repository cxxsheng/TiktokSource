package com.ss.android.ugc.aweme.poi.ugc.ui;

import X.C0XNL;
import X.C1002310c54;
import X.C1068910doU;
import X.C1300104w8;
import X.C165W;
import X.C1909360zg3;
import X.C207595165e;
import X.C2226408h9;
import X.C790550Ut0;
import X.C835650WjY;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.photodraweeview.IRestoreTransitionProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiUgcRateDecorateView;
import com.ss.android.ugc.aweme.poi.ugc.ui.RatePhotosView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes38.dex */
public final class RatePhotosView extends GridLayout {
    public static final /* synthetic */ int n = 0;
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public PoiBundle g;
    public PoiDetail h;
    public C2226408h9 i;
    public Map<String, String> j;
    public Function3<? super Boolean, ? super PoiUgcFeedItem, ? super Integer, Unit> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public PoiUgcRateDecorateView f11758m;

    public final int getItemSpace() {
        return this.b;
    }

    public final int getMarginScreenLeft() {
        return this.c;
    }

    public final int getMarginScreenRight() {
        return this.d;
    }

    public final int getNumOfColumns() {
        return this.a;
    }

    public final int getSingleWidth() {
        return this.f;
    }

    public final boolean getSingleZoomIn() {
        return this.e;
    }

    public final void setItemSpace(int i) {
        this.b = i;
    }

    public final void setMarginScreenLeft(int i) {
        this.c = i;
    }

    public final void setMarginScreenRight(int i) {
        this.d = i;
    }

    public final void setNumOfColumns(int i) {
        this.a = i;
    }

    public final void setSingleWidth(int i) {
        this.f = i;
    }

    public final void setSingleZoomIn(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.RatePhotosView", "com_ss_android_ugc_aweme_poi_ugc_ui_RatePhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatePhotosView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 3;
        this.j = new LinkedHashMap();
        this.l = true;
    }

    public final void LIZ(final Context context, final PoiUgcFeedItem poiUgcFeedItem, ImageView imageView, final int i, final int i2, final int i3, final RatePhotosView ratePhotosView, final C1909360zg3 c1909360zg3) {
        String str;
        C1002310c54.LIZJ("click_poi_comment_pic", this.j);
        final ArrayList arrayList = new ArrayList();
        List<UrlModel> images = poiUgcFeedItem.getImages();
        if (images != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : images) {
                List<String> urlList = ((UrlModel) obj).getUrlList();
                if (urlList != null && !urlList.isEmpty()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                List<String> urlList2 = ((UrlModel) it.next()).getUrlList();
                if (urlList2 == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0)) == null) {
                    str = "";
                }
                arrayList.add(new C207595165e(0, 0L, str, 0, 0, null, null, null, 508));
            }
        }
        final C790550Ut0 c790550Ut0 = new C790550Ut0("poi_ugc_photo_preview_new");
        if (imageView == null) {
            return;
        }
        final PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(context, new C165W(arrayList, null, null, null, false, null, null, null, 2046), true, R.drawable.__res_0x7f084d79, c790550Ut0, null);
        poiPreviewDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16Fa
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                RatePhotosView ratePhotosView2 = this.a;
                PoiUgcRateDecorateView poiUgcRateDecorateView = new PoiUgcRateDecorateView(context);
                PoiUgcFeedItem poiUgcFeedItem2 = poiUgcFeedItem;
                RatePhotosView ratePhotosView3 = this.a;
                int i4 = i2;
                int i5 = i;
                final ArrayList<C207595165e> arrayList3 = arrayList;
                C790550Ut0 c790550Ut02 = c790550Ut0;
                C1909360zg3 c1909360zg32 = c1909360zg3;
                PoiPreviewDialog poiPreviewDialog2 = poiPreviewDialog;
                final int i6 = i3;
                final RatePhotosView ratePhotosView4 = ratePhotosView;
                poiUgcRateDecorateView.E1(poiUgcFeedItem2, ratePhotosView3.h, ratePhotosView3.i, ratePhotosView3.j, i4, i5, arrayList3.size(), ratePhotosView3.k, ratePhotosView3.l, c790550Ut02, c1909360zg32);
                poiPreviewDialog2.setRestoreTransitionProvider(new IRestoreTransitionProvider() { // from class: X.16Fe
                    @Override // com.bytedance.photodraweeview.IRestoreTransitionProvider
                    public final View getRestoreView(int i7) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        if (i7 >= RangesKt___RangesKt.coerceAtMost(arrayList3.size(), i6)) {
                            return null;
                        }
                        RatePhotosView ratePhotosView5 = ratePhotosView4;
                        if (ratePhotosView5 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(ratePhotosView5, i7);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                        }
                        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C835650WjY) || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                            return null;
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.s_v_res_0x7f0a7f18);
                    }
                });
                ratePhotosView2.f11758m = poiUgcRateDecorateView;
                PoiPreviewDialog poiPreviewDialog3 = poiPreviewDialog;
                PoiUgcRateDecorateView poiUgcRateDecorateView2 = this.a.f11758m;
                Intrinsics.checkNotNull(poiUgcRateDecorateView2);
                poiPreviewDialog3.addIndicatorView(poiUgcRateDecorateView2);
            }
        });
        poiPreviewDialog.showAnimated(i, imageView);
    }

    public final void LIZIZ(final PoiUgcFeedItem poiUgcFeedItem, PoiBundle poiBundle, PoiDetail poiDetail, C2226408h9 c2226408h9, Map mobParams, final int i, Function3 function3, boolean z, final C1909360zg3 c1909360zg3) {
        int screenWidth;
        int size;
        C835650WjY c835650WjY;
        float fLIZ;
        float fLIZ2;
        float fLIZ3;
        Number numberValueOf;
        float fLIZ4;
        int screenWidth2;
        AppCompatActivity appCompatActivity;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.g = poiBundle;
        this.h = poiDetail;
        this.i = c2226408h9;
        this.j = mobParams;
        this.k = function3;
        this.l = z;
        setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        final List<UrlModel> images = poiUgcFeedItem.getImages();
        int size2 = 0;
        if (images != null && !images.isEmpty()) {
            setVisibility(0);
            if (C1068910doU.LIZIZ.LIZIZ(getContext())) {
                Context context = getContext();
                if ((context instanceof AppCompatActivity) && (appCompatActivity = (AppCompatActivity) context) != null && (viewFindViewById = appCompatActivity.findViewById(R.id.f9w)) != null) {
                    screenWidth = viewFindViewById.getWidth();
                } else {
                    screenWidth = UIUtils.getScreenWidth(getContext());
                }
            } else {
                screenWidth = UIUtils.getScreenWidth(getContext());
            }
            int i2 = (screenWidth - this.c) - this.d;
            int i3 = this.a;
            int i4 = (i2 - ((i3 - 1) * this.b)) / i3;
            if (images.size() == 1) {
                if (c1909360zg3 != null && c1909360zg3.LIZIZ()) {
                    screenWidth2 = (i4 * 2) + this.b;
                } else {
                    screenWidth2 = (int) ((UIUtils.getScreenWidth(getContext()) - DimensUtilKt.getDp(32)) * 0.66d);
                }
                this.f = screenWidth2;
                setRowCount(1);
                setColumnCount(1);
                if (this.e) {
                    i4 = this.f;
                }
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                final C835650WjY c835650WjY2 = new C835650WjY(context2);
                if (c1909360zg3 != null && c1909360zg3.LIZIZ()) {
                    float fLIZ5 = C1300104w8.LIZ(c835650WjY2.getContext(), 8.0f);
                    c835650WjY2.b = fLIZ5;
                    c835650WjY2.c = fLIZ5;
                    c835650WjY2.d = fLIZ5;
                    c835650WjY2.e = fLIZ5;
                }
                c835650WjY2.LIZIZ(this.i, images.get(0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c835650WjY2, new View.OnClickListener() { // from class: X.05HO
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C05HO.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C05HO c05ho, View view) {
                        String simpleName;
                        RatePhotosView ratePhotosView = c05ho.a;
                        Context context3 = c835650WjY2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        PoiUgcFeedItem poiUgcFeedItem2 = poiUgcFeedItem;
                        C835650WjY c835650WjY3 = c835650WjY2;
                        c835650WjY3.getClass();
                        ratePhotosView.LIZ(context3, poiUgcFeedItem2, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c835650WjY3, R.id.s_v_res_0x7f0a7f18), 0, i, images.size(), null, c1909360zg3);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c05ho.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.RatePhotosView$bindPhotos$photo$1$1", "com_ss_android_ugc_aweme_poi_ugc_ui_RatePhotosView$bindPhotos$photo$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                addView(c835650WjY2, new ViewGroup.MarginLayoutParams(i4, i4));
                return;
            }
            final int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(images.size(), poiUgcFeedItem.getImgShowNum());
            setColumnCount(this.a);
            int i5 = 0;
            for (Object obj : images.subList(0, iCoerceAtMost)) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                UrlModel urlModel = (UrlModel) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i4, i4);
                if (i5 % this.a != 0) {
                    marginLayoutParams.setMarginStart(this.b);
                }
                if (i5 >= this.a) {
                    marginLayoutParams.topMargin = this.b;
                }
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                final C835650WjY c835650WjY3 = new C835650WjY(context3);
                if (c1909360zg3 != null && c1909360zg3.LIZIZ()) {
                    if (i5 == 0) {
                        fLIZ = C1300104w8.LIZ(c835650WjY3.getContext(), 8.0f);
                    } else {
                        fLIZ = 0.0f;
                    }
                    if (iCoerceAtMost != 1 ? iCoerceAtMost != 2 ? iCoerceAtMost < 3 || i5 != 2 : i5 != 1 : i5 != 0) {
                        fLIZ2 = 0.0f;
                    } else {
                        fLIZ2 = C1300104w8.LIZ(c835650WjY3.getContext(), 8.0f);
                    }
                    int i7 = iCoerceAtMost % this.a;
                    int i8 = iCoerceAtMost - 1;
                    if (i5 == i8 || (i7 != 0 && i5 == i8 - i7)) {
                        fLIZ3 = C1300104w8.LIZ(c835650WjY3.getContext(), 8.0f);
                    } else {
                        fLIZ3 = 0.0f;
                    }
                    int i9 = this.a;
                    if (iCoerceAtMost / i9 > 0) {
                        numberValueOf = Float.valueOf(iCoerceAtMost / i9);
                    } else {
                        numberValueOf = 1;
                    }
                    if (i5 == (((int) Math.ceil(numberValueOf.doubleValue())) - 1) * this.a) {
                        fLIZ4 = C1300104w8.LIZ(c835650WjY3.getContext(), 8.0f);
                    } else {
                        fLIZ4 = 0.0f;
                    }
                    c835650WjY3.b = fLIZ;
                    c835650WjY3.c = fLIZ2;
                    c835650WjY3.d = fLIZ3;
                    c835650WjY3.e = fLIZ4;
                }
                c835650WjY3.LIZIZ(this.i, urlModel);
                final int i10 = i5;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c835650WjY3, new View.OnClickListener() { // from class: X.05HN
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C05HN.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C05HN c05hn, View view) {
                        String simpleName;
                        RatePhotosView ratePhotosView = c05hn.a;
                        Context context4 = c835650WjY3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        PoiUgcFeedItem poiUgcFeedItem2 = poiUgcFeedItem;
                        C835650WjY c835650WjY4 = c835650WjY3;
                        c835650WjY4.getClass();
                        ratePhotosView.LIZ(context4, poiUgcFeedItem2, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c835650WjY4, R.id.s_v_res_0x7f0a7f18), i10, i, iCoerceAtMost, c05hn.a, c1909360zg3);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c05hn.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.RatePhotosView$bindPhotos$1$photo$1$1", "com_ss_android_ugc_aweme_poi_ugc_ui_RatePhotosView$bindPhotos$1$photo$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                addView(c835650WjY3, marginLayoutParams);
                i5 = i6;
                size2 = 0;
            }
            List<UrlModel> images2 = poiUgcFeedItem.getImages();
            if (images2 != null) {
                size = images2.size();
            } else {
                size = 0;
            }
            if (size <= poiUgcFeedItem.getImgShowNum()) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, getChildCount() - 1);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C835650WjY) || (c835650WjY = (C835650WjY) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) == null) {
                return;
            }
            List<UrlModel> images3 = poiUgcFeedItem.getImages();
            if (images3 != null) {
                size2 = images3.size();
            }
            c835650WjY.setCount(size2);
        }
    }
}
