package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist;

import X.C05JL;
import X.C0O2G;
import X.C0XNL;
import X.C1027390cjW;
import X.C144F;
import X.C144S;
import X.C19890512lI;
import X.C202467143y;
import X.C604702Hi;
import X.C755920TeF;
import X.C961170b0i;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView;
import com.bytedance.android.ec.host.api.ui.xelement.LynxEcomHorizonListCardData;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomgiftlist.ECGiftListView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.ALambdaS997S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class ECGiftListView extends IECGiftListView {
    public final RecyclerView a;
    public final C144S b;
    public C0O2G c;
    public final Lazy d;
    public final C202467143y e;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> f;
    public String g;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        EventBusWrapper.unregister(this);
        super.onDetachedFromWindow();
    }

    private final GiftListSnapAlignHelper getSnapHelper() {
        return (GiftListSnapAlignHelper) this.d.getValue();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView
    public void setStateChangeReporter(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.f = function2;
    }

    @Subscribe
    public final void onEvent(C19890512lI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.h = (int) (event.LIZIZ * 1000);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView
    public final void updateVideoSize(IECGiftListView.VideoSize videoSize) {
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        C144S c144s = this.b;
        if (c144s != null) {
            c144s.a = videoSize;
        }
        requestLayout();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco6.ecg3", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomgiftlist_ECGiftListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView
    public final void updateSpace(float f) {
        RecyclerView recyclerView;
        C0O2G c0o2g = this.c;
        if (c0o2g != null && (recyclerView = this.a) != null) {
            recyclerView.removeItemDecoration(c0o2g);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0O2G c0o2g2 = new C0O2G(f, context);
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(c0o2g2);
        }
        this.c = c0o2g2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECGiftListView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(520));
        this.g = "";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0751, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wn__res_0x7f0a9459);
        this.a = recyclerView;
        C144S c144s = new C144S();
        this.b = c144s;
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        C0O2G c0o2g = new C0O2G(13.0f, context);
        if (recyclerView != null) {
            recyclerView.addItemDecoration(c0o2g);
        }
        this.c = c0o2g;
        if (recyclerView != null) {
            recyclerView.setAdapter(c144s);
            recyclerView.addOnAttachStateChangeListener(new C144F());
        }
        getSnapHelper().attachToRecyclerView(recyclerView);
        C202467143y c202467143y = new C202467143y();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(c202467143y);
        }
        this.e = c202467143y;
    }

    @Subscribe
    public final void onCompilerVideoCompeleteEvent(C755920TeF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1027390cjW.LIZ(event.LIZ)) {
            try {
                String str = event.LIZ;
                Intrinsics.checkNotNull(str);
                JSONObject jSONObject = new JSONObject(str);
                C604702Hi c604702Hi = new C604702Hi(this.g);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c604702Hi.LIZ(next, jSONObject.get(next).toString());
                }
                ECRouterService.INSTANCE.openSchema(getContext(), c604702Hi.LIZIZ());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco6.ecg3", "ocom24vicom43e", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @Subscribe
    public final void onGiftVideoEvent(final C961170b0i event) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 1) {
            C202467143y c202467143y = this.e;
            if (c202467143y != null) {
                c202467143y.b = Integer.valueOf(event.LIZIZ);
            }
            RecyclerView recyclerView = this.a;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(event.LIZIZ, DimensUtilKt.getDp(11));
            }
            if (!event.LIZJ) {
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.1444
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C144D next;
                        ECGiftListView eCGiftListView = this.a;
                        C202467143y c202467143y2 = eCGiftListView.e;
                        if (c202467143y2 != null) {
                            int i = event.LIZIZ;
                            int i2 = eCGiftListView.h;
                            Iterator<C144D> it = c202467143y2.a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next.getPosition() == i) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C144D c144d = next;
                            if (c144d != null) {
                                c144d.LIZIZ(i2, false);
                            }
                        }
                    }
                }, 500L);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView
    public final void updateContentInset(IECGiftListView.ContentInset contentInset) {
        if (contentInset == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDp2Px = DimensUtilKt.dp2Px(context, contentInset.getLeft());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDp2Px2 = DimensUtilKt.dp2Px(context2, contentInset.getTop());
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iDp2Px3 = DimensUtilKt.dp2Px(context3, contentInset.getRight());
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        setPadding(iDp2Px, iDp2Px2, iDp2Px3, DimensUtilKt.dp2Px(context4, contentInset.getBottom()));
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView
    public final void bind(List<LynxEcomHorizonListCardData> list) {
        Object next;
        String schema;
        String str = "";
        if (list != null) {
            C144S c144s = this.b;
            if (c144s != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (LynxEcomHorizonListCardData lynxEcomHorizonListCardData : list) {
                    boolean zAreEqual = Intrinsics.areEqual(lynxEcomHorizonListCardData.getHorizontalCardName(), "horizontal_camera");
                    String schema2 = lynxEcomHorizonListCardData.getSchema();
                    if (schema2 == null) {
                        schema2 = "";
                    }
                    arrayList.add(new C05JL(zAreEqual ? 1 : 0, schema2, (UrlModel) GsonUtil.fromJson(String.valueOf(lynxEcomHorizonListCardData.getBackgroundImage()), UrlModel.class), (Aweme) GsonUtil.fromJson(String.valueOf(lynxEcomHorizonListCardData.getAwemeStruct()), Aweme.class), new ALambdaS997S0100000_9(this, 4), new ALambdaS946S0100000_9(this, 10), new ALambdaS997S0100000_9(this, 5)));
                }
                List<C05JL> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
                Intrinsics.checkNotNullParameter(list2, "list");
                c144s.b = list2;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    Aweme aweme = ((C05JL) it.next()).LIZLLL;
                    if (aweme != null) {
                        arrayList2.add(aweme);
                    }
                }
                c144s.c = arrayList2;
                c144s.notifyDataSetChanged();
            }
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((LynxEcomHorizonListCardData) next).getHorizontalCardName(), "horizontal_camera")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LynxEcomHorizonListCardData lynxEcomHorizonListCardData2 = (LynxEcomHorizonListCardData) next;
            if (lynxEcomHorizonListCardData2 != null && (schema = lynxEcomHorizonListCardData2.getSchema()) != null) {
                str = schema;
            }
        }
        this.g = str;
    }
}
