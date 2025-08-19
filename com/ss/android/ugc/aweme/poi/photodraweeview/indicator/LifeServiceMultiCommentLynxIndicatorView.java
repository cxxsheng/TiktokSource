package com.ss.android.ugc.aweme.poi.photodraweeview.indicator;

import X.AbstractC1681660tkn;
import X.C0XNL;
import X.C16G3;
import X.C16G7;
import X.C16GC;
import X.C20576515Wu;
import X.C20576615Wv;
import X.C207595165e;
import X.C790550Ut0;
import Y.ACListenerS29S0200000_16;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.poi.lynx.element.rateimage.RatePicturePreviewDataHelper;
import com.ss.android.ugc.aweme.poi.photodraweeview.videoline.PoiProgressLayout;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LifeServiceMultiCommentLynxIndicatorView extends FrameLayout implements IIndicatorView, JsEventSubscriber {
    public int a;
    public String b;
    public C790550Ut0 c;
    public boolean d;
    public final View e;
    public View f;
    public BulletContainerView g;
    public CustomizedUISeekBar h;
    public PoiProgressLayout i;
    public View j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public RemoteImageView f11727m;
    public final C20576615Wv n;
    public String o;
    public List<C207595165e> p;
    public List<C16G3> q;
    public String r;
    public final AObjectS179S0100000_42 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS179S0100000_42 f11728t;
    public int u;
    public C16G3 v;
    public final Lazy w;

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Bg(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    public final String getLynxUrl() {
        return this.b;
    }

    public final C790550Ut0 getPerfMonitor() {
        return this.c;
    }

    public final int getPosition() {
        return this.a;
    }

    public final boolean getWaitAnimate() {
        return this.d;
    }

    private final C16GC getBulletLifeDelegate() {
        return (C16GC) this.w.getValue();
    }

    public final String getLynxIndicatorID() {
        Object objCreateFailure;
        BulletContext bulletContext;
        Object obj = "";
        try {
            BulletContainerView bulletContainerView = this.g;
            if (bulletContainerView == null || (bulletContext = bulletContainerView.getBulletContext()) == null || (objCreateFailure = bulletContext.getSessionId()) == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pho1.ind1.lif5", "glyind1id", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        QArchLiveData<Boolean> qArchLiveData;
        MutableLiveData<C20576515Wu> mutableLiveData;
        super.onDetachedFromWindow();
        EventCenter.unregisterJsEventSubscriber("poi_like_rate", this);
        EventCenter.unregisterJsEventSubscriber("big_picture_lynx_ready", this);
        C20576615Wv c20576615Wv = this.n;
        if (c20576615Wv != null && (mutableLiveData = c20576615Wv.b) != null) {
            mutableLiveData.removeObserver(this.s);
        }
        C20576615Wv c20576615Wv2 = this.n;
        if (c20576615Wv2 != null && (qArchLiveData = c20576615Wv2.d) != null) {
            qArchLiveData.removeObserver(this.f11728t);
        }
    }

    public final void LIZ() {
        C16G3 c16g3;
        C16G7 c16g7;
        String str;
        BulletContainerView bulletContainerView;
        String str2 = this.b;
        if (str2 != null && str2.length() != 0 && (c16g3 = this.v) != null && (c16g7 = c16g3.LIZIZ) != null && (str = c16g7.LIZLLL) != null && (bulletContainerView = this.g) != null) {
            Uri uri = Uri.parse(this.b);
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            String bid = bulletContainerView.getBid();
            Intrinsics.checkNotNull(uri);
            BulletContext orCreateContext = companion.getOrCreateContext(bid, uri, null, false, null);
            ICubeService iCubeServiceCreateICubeServicebyMonsterPlugin = CubeServiceImpl.createICubeServicebyMonsterPlugin(false);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("raw_data", str);
            bulletContainerView.loadUri(uri, null, orCreateContext, iCubeServiceCreateICubeServicebyMonsterPlugin.getContextProviderFactory(linkedHashMap), getBulletLifeDelegate());
        }
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i);
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    public final void setLynxUrl(String str) {
        this.b = str;
    }

    public final void setPerfMonitor(C790550Ut0 c790550Ut0) {
        this.c = c790550Ut0;
    }

    public final void setPosition(int i) {
        this.a = i;
    }

    public final void setWaitAnimate(boolean z) {
        this.d = z;
    }

    private final void setCurrentNode(C16G3 c16g3) {
        List<C207595165e> list;
        C16G7 c16g7;
        C16G7 c16g72;
        this.v = c16g3;
        String str = null;
        if (c16g3 != null && (c16g72 = c16g3.LIZIZ) != null) {
            list = c16g72.LJ;
        } else {
            list = null;
        }
        this.p = list;
        if (list != null) {
            list.size();
        }
        if (c16g3 != null && (c16g7 = c16g3.LIZIZ) != null) {
            str = c16g7.LIZ;
        }
        this.o = str;
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
        LJ("close");
        BulletContainerView bulletContainerView = this.g;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
    }

    public final String LIZJ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        C790550Ut0 c790550Ut0;
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
        if (i != 0 || (c790550Ut0 = this.c) == null) {
            return;
        }
        c790550Ut0.LIZ("animation_start");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
        if (i != 0) {
            return;
        }
        C790550Ut0 c790550Ut0 = this.c;
        if (c790550Ut0 != null) {
            c790550Ut0.LIZ("animation_end");
        }
        C790550Ut0 c790550Ut02 = this.c;
        if (c790550Ut02 != null) {
            c790550Ut02.LIZIZ();
        }
        LIZ();
    }

    public final void LJFF(List<C207595165e> list) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C207595165e c207595165e;
        View view = this.e;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.csb)) != null) {
            int i = 0;
            if (list.size() == 1 && (c207595165e = (C207595165e) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && c207595165e.LIZ == 0) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.lif5", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_LifeServiceMultiCommentLynxIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeServiceMultiCommentLynxIndicatorView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.q = CollectionsKt__CollectionsKt.emptyList();
        this.r = "picture";
        this.s = new AObjectS179S0100000_42(this, 135);
        this.f11728t = new AObjectS179S0100000_42(this, 134);
        this.u = -1;
        this.w = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS873S0100000_42(this, 474));
        this.e = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d21a5, this);
        try {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.n = (C20576615Wv) ViewModelProviders.of((FragmentActivity) currentActivity).get(C20576615Wv.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.lif5", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(boolean z) {
        CustomizedUISeekBar customizedUISeekBar = this.h;
        if (customizedUISeekBar != null) {
            if (z) {
                customizedUISeekBar.setThumb(customizedUISeekBar.getContext().getDrawable(R.drawable.__res_0x7f081382));
                ViewGroup.LayoutParams layoutParams = customizedUISeekBar.getLayoutParams();
                layoutParams.height = (int) UIUtils.dip2Px(customizedUISeekBar.getContext(), 18.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customizedUISeekBar, layoutParams);
            } else {
                customizedUISeekBar.setThumb(customizedUISeekBar.getContext().getDrawable(R.drawable.__res_0x7f081381));
                ViewGroup.LayoutParams layoutParams2 = customizedUISeekBar.getLayoutParams();
                layoutParams2.height = (int) UIUtils.dip2Px(customizedUISeekBar.getContext(), 25.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customizedUISeekBar, layoutParams2);
            }
            customizedUISeekBar.requestLayout();
        }
    }

    public final void LJ(String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_from", "native_rate_preview_picture");
            String str2 = this.o;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("rate_id", str2);
            jSONObject.put("action_type", str);
            jSONObject.put("content_type", this.r);
            jSONObject.put("index", this.a);
            EventCenter.enqueueEvent(new Event("poi_photo_detail_operation_rate", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pho1.ind1.lif5", "senetfe", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String string;
        String string2;
        Object next;
        Object objCreateFailure;
        boolean z;
        JSONObject jSONObject;
        int i;
        JSONObject jSONObject2;
        String str;
        Object obj;
        BulletContainerView bulletContainerView;
        C16G7 c16g7;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (Intrinsics.areEqual("poi_like_rate", jsEvent.getEventName())) {
            XReadableMap params = jsEvent.getParams();
            if (params == null || (string = params.getString("action_type")) == null) {
                string = "";
            }
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null) {
                string2 = params2.getString("rate_id");
            } else {
                string2 = null;
            }
            Iterator<T> it = this.q.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C16G3) next).LIZIZ.LIZ, string2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C16G3 c16g3 = (C16G3) next;
            if (c16g3 == null) {
                return;
            }
            List<String> list = RatePicturePreviewDataHelper.LIZ;
            C16G7 commentData = c16g3.LIZIZ;
            Intrinsics.checkNotNullParameter(commentData, "commentData");
            if (RatePicturePreviewDataHelper.LIZ.contains(string)) {
                try {
                    objCreateFailure = new JSONObject(commentData.LIZLLL);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ly.el.rat.rat1", "udigsta1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = new JSONObject();
                }
                JSONObject jSONObject3 = (JSONObject) objCreateFailure;
                if (!Intrinsics.areEqual(string, "dislike") && !Intrinsics.areEqual(string, "dislike_cancel")) {
                    if (jSONObject3.optBoolean("hasContentDiggedByRequestUser") != Intrinsics.areEqual(string, "like")) {
                        int iOptInt = jSONObject3.optInt("diggedCount");
                        boolean zOptBoolean = jSONObject3.optBoolean("hasContentBuriedByRequestUser");
                        boolean zOptBoolean2 = jSONObject3.optBoolean("hasContentDiggedByRequestUser");
                        if (!zOptBoolean2) {
                            i = iOptInt + 1;
                            zOptBoolean = false;
                        } else {
                            i = iOptInt - 1;
                        }
                        try {
                            JSONObject jSONObjectPut = jSONObject3.put("diggedCount", i).put("hasContentDiggedByRequestUser", !zOptBoolean2).put("hasContentBuriedByRequestUser", zOptBoolean);
                            Result.m1866constructorimpl(jSONObjectPut);
                            jSONObject2 = jSONObjectPut;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.ly.el.rat.rat1", "tog1dig5sta", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                            jSONObject2 = objCreateFailure2;
                        }
                        if (Result.m1869exceptionOrNullimpl(jSONObject2) == null) {
                            jSONObject3 = jSONObject2;
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        commentData.getClass();
                        commentData.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }
                } else if (jSONObject3.optBoolean("hasContentBuriedByRequestUser") != Intrinsics.areEqual(string, "dislike")) {
                    int iOptInt2 = jSONObject3.optInt("diggedCount");
                    boolean zOptBoolean3 = jSONObject3.optBoolean("hasContentBuriedByRequestUser");
                    boolean zOptBoolean4 = jSONObject3.optBoolean("hasContentDiggedByRequestUser");
                    boolean z2 = !zOptBoolean3;
                    if (!zOptBoolean3) {
                        z = false;
                    } else {
                        z = zOptBoolean4;
                    }
                    if (zOptBoolean4 && z2) {
                        iOptInt2--;
                    }
                    try {
                        JSONObject jSONObjectPut2 = jSONObject3.put("diggedCount", iOptInt2).put("hasContentBuriedByRequestUser", z2).put("hasContentDiggedByRequestUser", z);
                        Result.m1866constructorimpl(jSONObjectPut2);
                        jSONObject = jSONObjectPut2;
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.p.ly.el.rat.rat1", "tog1bursta", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure3 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure3);
                        jSONObject = objCreateFailure3;
                    }
                    if (Result.m1869exceptionOrNullimpl(jSONObject) == null) {
                        jSONObject3 = jSONObject;
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                    commentData.getClass();
                    commentData.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                }
            }
            String str2 = c16g3.LIZIZ.LIZ;
            C16G3 c16g32 = this.v;
            if (c16g32 != null && (c16g7 = c16g32.LIZIZ) != null) {
                str = c16g7.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str)) {
                try {
                    JSONObject jSONObject4 = new JSONObject();
                    String str3 = c16g3.LIZIZ.LIZLLL;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject4.put("raw_data", str3);
                    Result.m1866constructorimpl(jSONObject4);
                    obj = jSONObject4;
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.p.pho1.ind1.lif5", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure4 = ResultKt.createFailure(th4);
                    Result.m1866constructorimpl(objCreateFailure4);
                    obj = objCreateFailure4;
                }
                if (!Result.m1872isFailureimpl(obj) && obj != null && (bulletContainerView = this.g) != null) {
                    bulletContainerView.onEvent(new UpdateDataEvent(obj));
                }
            }
        }
        if (Intrinsics.areEqual("big_picture_lynx_ready", jsEvent.getEventName())) {
            LJ("show");
        }
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View view = this.e;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void LIZLLL(List<C16G3> commentNodeList, C16G3 currentCommentNode) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CustomizedUISeekBar customizedUISeekBar;
        PoiProgressLayout poiProgressLayout;
        BulletContainerView bulletContainerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        TextView textView2;
        QArchLiveData<Boolean> qArchLiveData;
        MutableLiveData<C20576515Wu> mutableLiveData;
        RemoteImageView remoteImageView;
        Intrinsics.checkNotNullParameter(commentNodeList, "commentNodeList");
        Intrinsics.checkNotNullParameter(currentCommentNode, "currentCommentNode");
        List<C207595165e> list = currentCommentNode.LIZIZ.LJ;
        setCurrentNode(currentCommentNode);
        this.p = list;
        this.q = commentNodeList;
        View view = this.e;
        RemoteImageView remoteImageView2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xz__res_0x7f0a9c9d);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(DrawableDslKt.shapeDrawable(AFLambdaS393S0000000_35.get$arr$(53)));
        }
        View view2 = this.e;
        if (view2 != null) {
            customizedUISeekBar = (CustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4i8_res_0x7f0ac61b);
        } else {
            customizedUISeekBar = null;
        }
        this.h = customizedUISeekBar;
        if (customizedUISeekBar != null) {
            customizedUISeekBar.setMax(10000);
        }
        View view3 = this.e;
        if (view3 != null) {
            poiProgressLayout = (PoiProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4gf_res_0x7f0ac5ae);
        } else {
            poiProgressLayout = null;
        }
        this.i = poiProgressLayout;
        if (poiProgressLayout != null) {
            poiProgressLayout.LIZ(list);
        }
        View view4 = this.e;
        if (view4 != null) {
            bulletContainerView = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.b_p_res_0x7f0a12b7);
        } else {
            bulletContainerView = null;
        }
        this.g = bulletContainerView;
        View view5 = this.e;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4i__res_0x7f0ac61e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view6 = this.e;
        if (view6 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.fg3);
        } else {
            textView = null;
        }
        this.k = textView;
        View view7 = this.e;
        if (view7 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._03b_res_0x7f0ab017);
        } else {
            textView2 = null;
        }
        this.l = textView2;
        View view8 = this.e;
        if (view8 != null && (remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._4gu_res_0x7f0ac5bd)) != null) {
            remoteImageView.setActualImageResource(R.drawable.__res_0x7f08346a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS29S0200000_16(this, remoteImageView, 56));
            remoteImageView2 = remoteImageView;
        }
        this.f11727m = remoteImageView2;
        EventCenter.registerJsEventSubscriber("poi_like_rate", this);
        EventCenter.registerJsEventSubscriber("big_picture_lynx_ready", this);
        C20576615Wv c20576615Wv = this.n;
        if (c20576615Wv != null && (mutableLiveData = c20576615Wv.b) != null) {
            mutableLiveData.observeForever(this.s);
        }
        C20576615Wv c20576615Wv2 = this.n;
        if (c20576615Wv2 != null && (qArchLiveData = c20576615Wv2.d) != null) {
            qArchLiveData.observeForever(this.f11728t);
        }
        CustomizedUISeekBar customizedUISeekBar2 = this.h;
        if (customizedUISeekBar2 != null) {
            customizedUISeekBar2.setOnSeekBarChangeListener(new AbstractC1681660tkn() { // from class: X.16G6
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    this.a.LIZIZ(false);
                    View view9 = this.a.j;
                    if (view9 != null) {
                        view9.setVisibility(0);
                    }
                    BulletContainerView bulletContainerView2 = this.a.g;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.setVisibility(8);
                    }
                    C16GB.LIZIZ("drag_rate_item_progress_bar", this.a.v, EventMapBuilder.newBuilder());
                }

                @Override // X.AbstractC1681660tkn
                public final void LIZJ(SeekBar seekBar, boolean z) {
                    this.a.LIZIZ(true);
                    View view9 = this.a.j;
                    if (view9 != null) {
                        view9.setVisibility(8);
                    }
                    BulletContainerView bulletContainerView2 = this.a.g;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.setVisibility(0);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                    MutableLiveData<C20576515Wu> mutableLiveData2;
                    C20576515Wu value;
                    MutableLiveData<Integer> mutableLiveData3;
                    C20576615Wv c20576615Wv3 = this.a.n;
                    if (c20576615Wv3 != null && (mutableLiveData3 = c20576615Wv3.c) != null) {
                        mutableLiveData3.setValue(Integer.valueOf(i));
                    }
                    C20576615Wv c20576615Wv4 = this.a.n;
                    if (c20576615Wv4 != null && (mutableLiveData2 = c20576615Wv4.b) != null && (value = mutableLiveData2.getValue()) != null) {
                        int i2 = (int) (value.LIZ * (i / 10000.0f));
                        TextView textView3 = this.a.k;
                        if (textView3 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            int i3 = i2 / 1000;
                            sb.append(this.a.LIZJ(i3 / 60));
                            sb.append(':');
                            sb.append(this.a.LIZJ(i3 % 60));
                            textView3.setText(StringBuilderCache.release(sb));
                        }
                    }
                }
            });
        }
        LJFF(list);
        if (!this.d) {
            LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00ef  */
    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photodraweeview.indicator.LifeServiceMultiCommentLynxIndicatorView.onPageSelected(int, boolean):void");
    }
}
