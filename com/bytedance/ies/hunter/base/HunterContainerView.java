package com.bytedance.ies.hunter.base;

import X.C028Q;
import X.C0XNL;
import X.C1561920qdf;
import X.C1802810wuC;
import X.C1BL8;
import X.C1EH0;
import X.C1EH3;
import X.C2120408Ch;
import X.C2214791BfW;
import X.C2322641Fp5;
import X.C2322871FpS;
import X.C2322911FpW;
import X.C599002Fd;
import X.InterfaceC2322921FpX;
import X.RunnableC1352130lBI;
import X.RunnableC2120308Cg;
import Y.ARunnableS175S0200000_44;
import Y.ARunnableS382S0100000_46;
import Y.ARunnableS386S0100000_50;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.anniex.HunterAnnieXDelegate;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegate;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.hunter_api.IHunterPreserveData;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class HunterContainerView extends FrameLayout {
    public static final /* synthetic */ int u = 0;
    public final FrameLayout a;
    public final LinkedList<IHunterAbility> b;
    public final Lazy c;
    public final Lazy d;
    public IHunterView e;
    public HunterContext f;
    public HunterContext g;
    public boolean h;
    public final List<C1EH3> i;
    public final Map<String, JsEventSubscriber> j;
    public boolean k;
    public C2322871FpS l;

    /* renamed from: m, reason: collision with root package name */
    public HunterCachePool f7592m;
    public boolean n;
    public C2120408Ch o;
    public C599002Fd p;
    public C2214791BfW q;
    public HunterBindParams r;
    public List<? extends IHunterAbility> s;

    /* renamed from: t, reason: collision with root package name */
    public final HunterContainerView$hunterContainerInnerLifecycle$1 f7593t;

    public final List<IHunterAbility> getCacheAbilityList() {
        return this.s;
    }

    public final HunterBindParams getHunterBindParams() {
        return this.r;
    }

    public final IHunterLifecycle getHunterContainerInnerLifecycle() {
        return this.f7593t;
    }

    public final HunterContext getHunterContext() {
        return this.f;
    }

    public final IHunterView getHunterView() {
        return this.e;
    }

    public final C2214791BfW getLifecycleManager() {
        return this.q;
    }

    public final C599002Fd getTimestampRecorder() {
        return this.p;
    }

    public final void LJIILJJIL() {
        IHunterView iHunterView = this.e;
        if (iHunterView != null) {
            iHunterView.LJFF(this.f, this);
        }
    }

    public final BulletContainerView getBulletContainerView() {
        HunterBulletDelegate hunterBulletDelegate;
        IHunterView iHunterView = this.e;
        if (!(iHunterView instanceof HunterBulletDelegate) || (hunterBulletDelegate = (HunterBulletDelegate) iHunterView) == null) {
            return null;
        }
        return hunterBulletDelegate.LIZIZ;
    }

    public final String getContainerId() {
        IHunterView iHunterView = this.e;
        if (iHunterView != null) {
            return iHunterView.getContainerId();
        }
        return null;
    }

    public final TextView getHunterTagView() {
        return (TextView) this.d.getValue();
    }

    public final IHunterUri getHunterUri() {
        HunterContext hunterContext = this.f;
        if (hunterContext != null) {
            return hunterContext.LJIIL;
        }
        return null;
    }

    public final C2322911FpW getInjectData() {
        HunterContext hunterContext = this.f;
        if (hunterContext != null) {
            return hunterContext.LIZJ;
        }
        return null;
    }

    public final IHunterView.LoadType getLoadType() {
        HunterContext hunterContext = this.f;
        if (hunterContext != null) {
            return hunterContext.LJIILLIIL;
        }
        return null;
    }

    public final LynxView getLynxView() {
        IHunterView iHunterView = this.e;
        if (iHunterView != null) {
            return iHunterView.getLynxView();
        }
        return null;
    }

    public final C1BL8 getStatusView() {
        return (C1BL8) this.c.getValue();
    }

    public final void LJFF() {
        if (this.h) {
            IHunterView iHunterView = this.e;
            if (iHunterView != null) {
                iHunterView.enterForeground();
                return;
            }
            return;
        }
        ((ArrayList) this.i).add(new C1EH3("viewAppear", new JSONObject()));
    }

    public final void LJIJ() {
        if (this.f7592m != null) {
            LJIILL();
            C2120408Ch c2120408Ch = this.o;
            if (c2120408Ch != null) {
                c2120408Ch.LIZ("unbind时缓存");
                return;
            }
            return;
        }
        destroy();
        C2120408Ch c2120408Ch2 = this.o;
        if (c2120408Ch2 == null) {
            return;
        }
        c2120408Ch2.LIZ("unbind时销毁");
    }

    public final void LJIILL() {
        HunterConfig hunterConfig;
        String str;
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        HunterContext hunterContext = this.f;
        Uri uri = null;
        if (hunterContext != null && (hunterConfig = hunterContext.LIZLLL) != null && (str = hunterConfig.LJFF) != null && str.length() != 0) {
            HunterCachePool hunterCachePool = this.f7592m;
            if (hunterCachePool != null) {
                hunterCachePool.LIZLLL(str, this.e);
                return;
            }
            return;
        }
        HunterCachePool hunterCachePool2 = this.f7592m;
        if (hunterCachePool2 == null) {
            return;
        }
        HunterContext hunterContext2 = this.f;
        if (hunterContext2 != null) {
            uri = hunterContext2.LIZIZ;
        }
        hunterCachePool2.LIZJ(uri, this.e);
    }

    public final void LJIIJJI() {
        ArrayList arrayList;
        List arrayList2;
        HunterConfig hunterConfig;
        IHunterUri iHunterUri;
        List<? extends IHunterAbility> list;
        C599002Fd c599002Fd = this.p;
        if (c599002Fd != null) {
            c599002Fd.LIZLLL("hunter_container_stage", "initLifecycleAndAbility");
        }
        this.b.clear();
        this.q.LIZIZ();
        if (this.s == null) {
            this.s = C2322641Fp5.LIZ(this.f);
        }
        HunterContext hunterContext = this.f;
        if (hunterContext != null && (iHunterUri = hunterContext.LJIIL) != null && (list = this.s) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((IHunterAbility) it.next()).processRawSchema(iHunterUri);
            }
        }
        List<? extends IHunterAbility> list2 = this.s;
        if (list2 != null) {
            arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((IHunterAbility) obj).matchRules(this.f)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        C1802810wuC.LIZJ(new ARunnableS175S0200000_44(arrayList, this, 2));
        LinkedList<IHunterAbility> linkedList = this.b;
        Intrinsics.checkNotNull(arrayList);
        linkedList.addAll(arrayList);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.b);
        HunterContext hunterContext2 = this.f;
        if (hunterContext2 == null || (hunterConfig = hunterContext2.LIZLLL) == null || (arrayList2 = hunterConfig.LJIIIZ) == null) {
            arrayList2 = new ArrayList();
        }
        linkedHashSet.addAll(arrayList2);
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            this.q.LIZ(null, it2.next());
        }
        C599002Fd c599002Fd2 = this.p;
        if (c599002Fd2 != null) {
            c599002Fd2.LJ("hunter_container_stage", "initLifecycleAndAbility");
        }
    }

    public final void destroy() {
        HunterContext hunterContext;
        IHunterView iHunterView = this.e;
        if (iHunterView != null) {
            iHunterView.release();
        }
        HunterCachePool hunterCachePool = this.f7592m;
        if (hunterCachePool != null && (hunterContext = this.f) != null && this.e != null) {
            Uri uri = hunterContext.LIZIZ;
            Intrinsics.checkNotNullParameter(uri, "uri");
            String strLIZ = C028Q.LIZ(uri);
            if (strLIZ != null) {
                hunterCachePool.LIZIZ(strLIZ).clear();
            }
        }
        Iterator it = ((LinkedHashMap) this.j).entrySet().iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) ((Map.Entry) it.next()).getKey(), new String[]{";:;:hunter_event_listener_divider:;:;"}, false, 0, 6, (Object) null);
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default);
            if (str != null) {
                String str2 = (String) CollectionsKt___CollectionsKt.lastOrNull(listSplit$default);
                Map<String, JsEventSubscriber> map = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(";:;:hunter_event_listener_divider:;:;");
                sb.append(str2);
                JsEventSubscriber jsEventSubscriber = (JsEventSubscriber) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
                if (jsEventSubscriber == null) {
                    return;
                } else {
                    EventCenter.unregisterJsEventSubscriber(str, jsEventSubscriber);
                }
            }
        }
        ((LinkedHashMap) this.j).clear();
        this.s = null;
        this.b.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void LIZJ() {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.hunter.base.HunterContainerView.LIZJ():void");
    }

    public final void setCacheAbilityList(List<? extends IHunterAbility> list) {
        this.s = list;
    }

    public final void setTimestampRecorder(C599002Fd c599002Fd) {
        this.p = c599002Fd;
    }

    public final void setHunterBindParams(HunterBindParams hunterBindParams) {
        Intrinsics.checkNotNullParameter(hunterBindParams, "<set-?>");
        this.r = hunterBindParams;
    }

    public final void setLifecycleManager(C2214791BfW c2214791BfW) {
        Intrinsics.checkNotNullParameter(c2214791BfW, "<set-?>");
        this.q = c2214791BfW;
    }

    public final void setDebugTagText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        IHunterView iHunterView = this.e;
        if (iHunterView != null) {
            iHunterView.LIZLLL(text);
        }
    }

    public final void LJIJJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        TextView hunterTagView = getHunterTagView();
        if (hunterTagView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hunter_");
            sb.append(type);
            hunterTagView.setText(StringBuilderCache.release(sb));
        }
    }

    public final void setTimestampStartBusiness(long j) {
        C2322871FpS c2322871FpS = this.l;
        if (c2322871FpS != null) {
            c2322871FpS.LIZ = new JSONObject();
        }
        C2322871FpS c2322871FpS2 = this.l;
        if (c2322871FpS2 != null) {
            c2322871FpS2.LJ(Long.valueOf(j), "timestamp_start_business");
        }
        this.k = true;
    }

    public static IHunterView LIZLLL(HunterContext hunterContext) {
        Integer num;
        HunterConfig hunterConfig = hunterContext.LIZLLL;
        if (hunterConfig != null && (num = hunterConfig.LIZ) != null) {
            if (num.intValue() == 0) {
                return new HunterBulletDelegate();
            }
            if (num.intValue() == 1) {
                return new HunterAnnieXDelegate();
            }
        }
        return new HunterBulletDelegate();
    }

    public final void LJIILLIIL(String str) {
        String bundle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预创建写入缓存 ");
        IHunterUri hunterUri = getHunterUri();
        Uri uri = null;
        if (hunterUri != null) {
            bundle = hunterUri.getBundle();
        } else {
            bundle = null;
        }
        sb.append(bundle);
        StringBuilderCache.release(sb);
        if (str != null && str.length() != 0) {
            HunterCachePool hunterCachePool = this.f7592m;
            if (hunterCachePool != null) {
                hunterCachePool.LIZLLL(str, this.e);
                return;
            }
            return;
        }
        HunterCachePool hunterCachePool2 = this.f7592m;
        if (hunterCachePool2 == null) {
            return;
        }
        HunterContext hunterContext = this.f;
        if (hunterContext != null) {
            uri = hunterContext.LIZIZ;
        }
        hunterCachePool2.LIZJ(uri, this.e);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.hu.ba.hun2", "com_bytedance_ies_hunter_base_HunterContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJI(HunterDynamicData hunterDynamicData) {
        HunterDynamicData hunterDynamicData2;
        HunterConfig hunterConfig;
        Intrinsics.checkNotNullParameter(hunterDynamicData, "hunterDynamicData");
        IHunterView hunterView = getHunterView();
        if (hunterView != null) {
            HunterContext hunterContext = this.f;
            if (hunterContext != null) {
                hunterConfig = hunterContext.LIZLLL;
            } else {
                hunterConfig = null;
            }
            hunterView.LIZJ(LJI(hunterDynamicData, hunterConfig));
        }
        HunterContext hunterContext2 = this.f;
        if (hunterContext2 != null && (hunterDynamicData2 = hunterContext2.LJIILIIL) != null) {
            String str = hunterDynamicData.LIZ;
            if (str == null) {
                str = hunterDynamicData2.LIZ;
            }
            hunterDynamicData2.LIZ = str;
            JSONObject jSONObject = hunterDynamicData.LIZIZ;
            if (jSONObject == null) {
                jSONObject = hunterDynamicData2.LIZIZ;
            }
            hunterDynamicData2.LIZIZ = jSONObject;
            IHunterPreserveData iHunterPreserveData = hunterDynamicData.LIZJ;
            if (iHunterPreserveData == null) {
                iHunterPreserveData = hunterDynamicData2.LIZJ;
            }
            hunterDynamicData2.LIZJ = iHunterPreserveData;
            Map<String, ? extends Object> map = hunterDynamicData.LIZLLL;
            if (map == null) {
                map = hunterDynamicData2.LIZLLL;
            }
            hunterDynamicData2.LIZLLL = map;
            if (!hunterDynamicData.LJ.isEmpty()) {
                hunterDynamicData2.LJ.putAll(hunterDynamicData.LJ);
            }
            Bundle bundle = hunterDynamicData.LJFF;
            if (bundle == null) {
                bundle = hunterDynamicData2.LJFF;
            }
            hunterDynamicData2.LJFF = bundle;
            Integer num = hunterDynamicData.LJII;
            if (num == null) {
                num = hunterDynamicData2.LJII;
            }
            hunterDynamicData2.LJII = num;
        }
    }

    public final void LJIIZILJ(String str, JSONObject jSONObject) {
        if (this.h) {
            IHunterView iHunterView = this.e;
            if (iHunterView != null) {
                iHunterView.LJ(new C1EH3(str, jSONObject));
                return;
            }
            return;
        }
        ((ArrayList) this.i).add(new C1EH3(str, jSONObject));
        C2120408Ch c2120408Ch = this.o;
        if (c2120408Ch == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("加载未完成，");
        sb.append(str);
        sb.append(" 事件进行了缓存");
        c2120408Ch.LIZ(StringBuilderCache.release(sb));
    }

    public final void registerListener(String eventName, final JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.1EIz
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                String containerId = null;
                if (params == null || (string = params.getString("containerId")) == null || string.length() == 0) {
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        string = params2.getString("containerID");
                    } else {
                        string = null;
                    }
                }
                IHunterView iHunterView = this.a.e;
                if (iHunterView != null) {
                    containerId = iHunterView.getContainerId();
                }
                if (TextUtils.equals(containerId, string)) {
                    subscriber.onReceiveJsEvent(jsEvent);
                }
            }
        };
        Map<String, JsEventSubscriber> map = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventName);
        sb.append(";:;:hunter_event_listener_divider:;:;");
        sb.append(subscriber.hashCode());
        map.put(StringBuilderCache.release(sb), jsEventSubscriber);
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
    }

    public final void unregisterListener(String eventName, JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Map<String, JsEventSubscriber> map = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventName);
        sb.append(";:;:hunter_event_listener_divider:;:;");
        sb.append(subscriber.hashCode());
        JsEventSubscriber jsEventSubscriberRemove = map.remove(StringBuilderCache.release(sb));
        if (jsEventSubscriberRemove == null) {
            return;
        }
        EventCenter.unregisterJsEventSubscriber(eventName, jsEventSubscriberRemove);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.bytedance.ies.hunter.base.HunterContainerView$hunterContainerInnerLifecycle$1] */
    public HunterContainerView(Context context, AttributeSet attributeSet) {
        Function0<Unit> function0;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C1561920qdf.LIZIZ && (function0 = C1561920qdf.LIZ) != null) {
            function0.invoke();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.a = frameLayout;
        addView(frameLayout, 0);
        this.b = new LinkedList<>();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(context, this, 33));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(this, context, 32));
        this.i = new ArrayList();
        this.j = new LinkedHashMap();
        this.l = new C2322871FpS();
        this.n = true;
        this.q = new C2214791BfW();
        this.r = new HunterBindParams();
        this.f7593t = new IHunterLifecycle() { // from class: com.bytedance.ies.hunter.base.HunterContainerView$hunterContainerInnerLifecycle$1
            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                final HunterContainerView hunterContainerView = this.a;
                return new IAnnieXLifeCycle() { // from class: X.0cHM
                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingSetup(Map<String, Object> map) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final String shouldRedirectImageUrl(String str) {
                        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFail(Uri uri, Throwable th) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, th);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateReady(String resFrom, boolean z) {
                        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z);
                        C1802810wuC.LIZIZ(new ARunnableS382S0100000_46(hunterContainerView, 7));
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onModuleMethodInvoked(String str, String str2, int i) {
                        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void loadImage(Context context2, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str, str2, f, f2, transformer, completionHandler);
                    }
                };
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                HunterContainerView hunterContainerView = this.a;
                hunterContainerView.h = true;
                Iterator it = ((ArrayList) hunterContainerView.i).iterator();
                while (it.hasNext()) {
                    C1EH3 c1eh3 = (C1EH3) it.next();
                    if (TextUtils.equals(c1eh3.LIZ, "viewAppear")) {
                        IHunterView iHunterView = hunterContainerView.e;
                        if (iHunterView != null) {
                            iHunterView.enterForeground();
                        }
                    } else if (TextUtils.equals(c1eh3.LIZ, "viewDisappear")) {
                        IHunterView iHunterView2 = hunterContainerView.e;
                        if (iHunterView2 != null) {
                            iHunterView2.enterBackground();
                        }
                    } else {
                        IHunterView iHunterView3 = hunterContainerView.e;
                        if (iHunterView3 != null) {
                            iHunterView3.LJ(c1eh3);
                        }
                    }
                }
                C2120408Ch c2120408Ch = hunterContainerView.o;
                if (c2120408Ch != null) {
                    c2120408Ch.LIZ("发送缓存事件");
                }
                ((ArrayList) hunterContainerView.i).clear();
                C2120408Ch c2120408Ch2 = this.a.o;
                if (c2120408Ch2 != null) {
                    c2120408Ch2.LIZ("runtimeReady");
                }
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1802810wuC.LIZJ(new ARunnableS386S0100000_50(this.a, 2));
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1802810wuC.LIZJ(new ARunnableS386S0100000_50(this.a, 1));
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams params) {
                String str;
                HunterConfig hunterConfig;
                C1EH0 c1eh0;
                HunterConfig hunterConfig2;
                Intrinsics.checkNotNullParameter(params, "params");
                HunterContext hunterContext = this.a.f;
                Uri uri = null;
                if (hunterContext != null && (hunterConfig2 = hunterContext.LIZLLL) != null) {
                    str = hunterConfig2.LJI;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "IMDynamicContainerView")) {
                    return;
                }
                if (params.LIZIZ == HunterLoadParams.HunterLoadStatus.SUCCESS) {
                    C1802810wuC.LIZIZ(new ARunnableS382S0100000_46(this.a, 4));
                    C2120408Ch c2120408Ch = this.a.o;
                    if (c2120408Ch != null) {
                        c2120408Ch.LIZ("loadUriSuccess");
                        return;
                    }
                    return;
                }
                HunterContext hunterContext2 = this.a.f;
                if (hunterContext2 != null && (hunterConfig = hunterContext2.LIZLLL) != null && (c1eh0 = hunterConfig.LIZIZ) != null && Intrinsics.areEqual(c1eh0.LJ, Boolean.FALSE)) {
                    C1802810wuC.LIZIZ(new ARunnableS382S0100000_46(this.a, 6));
                } else {
                    C1802810wuC.LIZIZ(new ARunnableS382S0100000_46(this.a, 5));
                }
                IHunterUri hunterUri = this.a.getHunterUri();
                if (hunterUri != null) {
                    uri = hunterUri.getUri();
                }
                Throwable th = params.LIZJ;
                if (uri != null) {
                    Schedulers.io().scheduleDirect(new RunnableC1352130lBI(uri, "hunter load error", th));
                }
                C2120408Ch c2120408Ch2 = this.a.o;
                if (c2120408Ch2 == null) {
                    return;
                }
                C1802810wuC.LIZJ(new RunnableC2120308Cg(c2120408Ch2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("stack", Log.getStackTraceString(params.LIZJ))), "loadFail"));
            }
        };
    }

    public static void LJIIL(HunterContext hunterContext, HunterContext hunterContext2) {
        boolean zAreEqual;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        InterfaceC2322921FpX interfaceC2322921FpX;
        InterfaceC2322921FpX interfaceC2322921FpX2;
        InterfaceC2322921FpX interfaceC2322921FpX3;
        Boolean boolLIZLLL;
        if (hunterContext2 == null) {
            return;
        }
        HunterConfig hunterConfig = hunterContext.LIZLLL;
        if (hunterConfig != null && (interfaceC2322921FpX3 = hunterConfig.LJIIIIZZ) != null && (boolLIZLLL = interfaceC2322921FpX3.LIZLLL(hunterContext2, hunterContext)) != null) {
            zAreEqual = boolLIZLLL.booleanValue();
        } else {
            zAreEqual = Intrinsics.areEqual(hunterContext2.LJIILIIL, hunterContext.LJIILIIL);
        }
        if (zAreEqual && TextUtils.equals(hunterContext.LIZIZ.toString(), hunterContext2.LIZIZ.toString())) {
            hunterContext.LIZ(IHunterView.LoadType.CACHE_ON_SHOW);
            return;
        }
        HunterConfig hunterConfig2 = hunterContext.LIZLLL;
        if (hunterConfig2 == null || (interfaceC2322921FpX2 = hunterConfig2.LJIIIIZZ) == null || !Intrinsics.areEqual(interfaceC2322921FpX2.LIZIZ(hunterContext2, hunterContext), Boolean.FALSE)) {
            Uri uri = hunterContext2.LIZIZ;
            Uri uri2 = hunterContext.LIZIZ;
            if (uri != null && uri2 != null && (strLIZ = C028Q.LIZ(uri)) != null && (strLIZ2 = C028Q.LIZ(uri2)) != null && Intrinsics.areEqual(strLIZ, strLIZ2)) {
                hunterContext.LIZ(IHunterView.LoadType.RELOAD_TEMPLATE);
                return;
            }
        }
        HunterConfig hunterConfig3 = hunterContext.LIZLLL;
        if (hunterConfig3 != null && (interfaceC2322921FpX = hunterConfig3.LJIIIIZZ) != null && Intrinsics.areEqual(interfaceC2322921FpX.LIZJ(hunterContext2, hunterContext), Boolean.FALSE)) {
            return;
        }
        Uri uri3 = hunterContext2.LIZIZ;
        Uri uri4 = hunterContext.LIZIZ;
        if (uri3 == null || uri4 == null || (strLIZ3 = C028Q.LIZ(uri3)) == null || (strLIZ4 = C028Q.LIZ(uri4)) == null || !Intrinsics.areEqual(strLIZ3, strLIZ4)) {
            return;
        }
        hunterContext.LIZ(IHunterView.LoadType.RELOAD_TEMPLATE_WITH_GLOBALPROPS);
    }

    public final C2322911FpW LJI(HunterDynamicData hunterDynamicData, HunterConfig hunterConfig) throws JSONException {
        String str;
        JSONObject jSONObject;
        boolean z;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ContextProviderFactory contextProviderFactory = null;
        C2322911FpW c2322911FpW = new C2322911FpW(null);
        C2322871FpS c2322871FpS = this.l;
        if (c2322871FpS != null) {
            c2322871FpS.LJ(null, "timestamp_start_server_data_parse");
        }
        if (hunterDynamicData != null) {
            str = hunterDynamicData.LIZ;
        } else {
            str = null;
        }
        c2322911FpW.LIZJ = str;
        C2322871FpS c2322871FpS2 = this.l;
        if (c2322871FpS2 != null) {
            c2322871FpS2.LJ(null, "timestamp_end_server_data_parse");
        }
        C2322871FpS c2322871FpS3 = this.l;
        if (c2322871FpS3 != null) {
            c2322871FpS3.LIZJ("duration_server_data_parse");
        }
        C2322871FpS c2322871FpS4 = this.l;
        if (c2322871FpS4 != null) {
            c2322871FpS4.LJ(null, "timestamp_start_client_data_parse");
        }
        if (hunterDynamicData == null || (jSONObject = hunterDynamicData.LIZIZ) == null) {
            jSONObject = new JSONObject();
        }
        c2322911FpW.LIZ = jSONObject;
        if (hunterConfig != null) {
            z = hunterConfig.LJ;
        } else {
            z = false;
        }
        jSONObject.putOpt("from_preload", Boolean.valueOf(z));
        if ((hunterConfig == null || !hunterConfig.LJIIJJI) && (jSONObject2 = c2322911FpW.LIZ) != null) {
            C2322871FpS c2322871FpS5 = this.l;
            if (c2322871FpS5 != null) {
                jSONObject3 = c2322871FpS5.LIZ;
            } else {
                jSONObject3 = null;
            }
            jSONObject2.putOpt("container_perf", jSONObject3);
        }
        C2322871FpS c2322871FpS6 = this.l;
        if (c2322871FpS6 != null) {
            c2322871FpS6.LJ(null, "timestamp_end_client_data_parse");
        }
        C2322871FpS c2322871FpS7 = this.l;
        if (c2322871FpS7 != null) {
            c2322871FpS7.LIZJ("duration_client_data_parse");
        }
        c2322911FpW.LIZIZ = new JSONObject();
        if (hunterDynamicData != null) {
            c2322911FpW.LIZLLL = hunterDynamicData.LIZJ;
            c2322911FpW.LJ = hunterDynamicData.LIZLLL;
            Map<String, Object> map = hunterDynamicData.LJ;
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            c2322911FpW.LJFF = map;
            c2322911FpW.LJI = hunterDynamicData.LJFF;
            c2322911FpW.LJII = hunterDynamicData.LJI;
            c2322911FpW.LJIIIIZZ = hunterDynamicData.LJII;
            Object obj = hunterDynamicData.LJIIIIZZ;
            if (obj instanceof ContextProviderFactory) {
                contextProviderFactory = (ContextProviderFactory) obj;
            }
            c2322911FpW.LJIIIZ = contextProviderFactory;
        }
        return c2322911FpW;
    }

    public final void LIZ(Uri uri, HunterDynamicData hunterDynamicData, HunterConfig config, IHunterAbility iHunterAbility) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            C599002Fd c599002Fd = new C599002Fd();
            this.p = c599002Fd;
            C2214791BfW c2214791BfW = this.q;
            Intrinsics.checkNotNull(c599002Fd);
            c2214791BfW.getClass();
            c2214791BfW.LIZIZ = c599002Fd;
            C599002Fd c599002Fd2 = this.p;
            if (c599002Fd2 != null) {
                c599002Fd2.LIZLLL("hunter_container_total", "bind");
            }
            if (!this.k) {
                C2322871FpS c2322871FpS = this.l;
                if (c2322871FpS != null) {
                    c2322871FpS.LIZ = new JSONObject();
                }
                C2322871FpS c2322871FpS2 = this.l;
                if (c2322871FpS2 != null) {
                    c2322871FpS2.LJ(null, "timestamp_start_business");
                }
            }
            C599002Fd c599002Fd3 = this.p;
            if (c599002Fd3 != null) {
                c599002Fd3.LIZLLL("hunter_container_stage", "resetContainerViewState");
            }
            this.h = false;
            ((ArrayList) this.i).clear();
            C599002Fd c599002Fd4 = this.p;
            if (c599002Fd4 != null) {
                c599002Fd4.LJ("hunter_container_stage", "resetContainerViewState");
            }
            LJIIJ(uri, hunterDynamicData, config, iHunterAbility);
            LJIIJJI();
            LIZJ();
            C599002Fd c599002Fd5 = this.p;
            if (c599002Fd5 != null) {
                c599002Fd5.LJ("hunter_container_total", "bind");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ba.hun2", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            Schedulers.io().scheduleDirect(new RunnableC1352130lBI(uri, "hunter bind error", th));
            C2120408Ch c2120408Ch = this.o;
            if (c2120408Ch != null) {
                C1802810wuC.LIZJ(new RunnableC2120308Cg(c2120408Ch, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("stack", Log.getStackTraceString(th))), "加载异常"));
            }
        }
    }

    public final void LJIIJ(Uri uri, HunterDynamicData hunterDynamicData, HunterConfig hunterConfig, IHunterAbility iHunterAbility) throws JSONException {
        C599002Fd c599002Fd = this.p;
        if (c599002Fd != null) {
            c599002Fd.LIZLLL("hunter_container_stage", "initHunterLogic");
        }
        HunterContext hunterContext = this.f;
        this.g = hunterContext;
        if (hunterContext == null && !Intrinsics.areEqual(hunterConfig.LJI, "IMDynamicContainerView")) {
            C1802810wuC.LIZ().post(new ARunnableS382S0100000_46(this, 3));
        }
        this.f7592m = hunterConfig.LIZLLL;
        if (iHunterAbility != null) {
            hunterConfig.LJIIIZ.add(iHunterAbility);
        }
        hunterConfig.LJIIIZ.add(this.f7593t);
        Integer num = null;
        if (hunterConfig.LJIIJJI) {
            this.l = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C2322911FpW c2322911FpWLJI = LJI(hunterDynamicData, hunterConfig);
        C2322871FpS c2322871FpS = this.l;
        if (hunterDynamicData != null) {
            num = hunterDynamicData.LJII;
        }
        HunterContext hunterContext2 = new HunterContext(context, uri, c2322911FpWLJI, hunterConfig, null, c2322871FpS, num);
        hunterContext2.LJIILIIL = hunterDynamicData;
        if (Intrinsics.areEqual(hunterConfig.LJI, "IMDynamicContainerView")) {
            final Uri uri2 = hunterContext2.LIZIZ;
            hunterContext2.LJIIL = new IHunterUri(uri2) { // from class: X.027m
                public Uri LIZ;
                public final Map<String, String> LIZIZ;

                @Override // com.bytedance.ies.hunter.base.IHunterUri
                public final Uri getUri() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.hunter.base.IHunterUri
                public final String getBundle() {
                    String queryParameter = this.LIZ.getQueryParameter("bundle");
                    if (queryParameter == null) {
                        return "";
                    }
                    return queryParameter;
                }

                @Override // com.bytedance.ies.hunter.base.IHunterUri
                public final String getChannel() {
                    String queryParameter = this.LIZ.getQueryParameter("channel");
                    if (queryParameter == null) {
                        return "";
                    }
                    return queryParameter;
                }

                @Override // com.bytedance.ies.hunter.base.IHunterUri
                public final String getUrl() {
                    String string = this.LIZ.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "_uri.toString()");
                    return string;
                }

                {
                    Intrinsics.checkNotNullParameter(uri2, "_uri");
                    this.LIZ = uri2;
                    this.LIZIZ = new LinkedHashMap();
                }

                @Override // com.bytedance.ies.hunter.base.IHunterUri
                public final String LIZJ(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
                    Object queryParameter = linkedHashMap.get(key);
                    if (queryParameter == null) {
                        queryParameter = this.LIZ.getQueryParameter(key);
                        linkedHashMap.put(key, queryParameter);
                    }
                    return (String) queryParameter;
                }

                @Override // com.bytedance.ies.hunter.base.IHunterUri
                public final IHunterUri LIZLLL(String str) {
                    if (CollectionsKt___CollectionsKt.contains(((LinkedHashMap) this.LIZIZ).keySet(), str)) {
                        ((LinkedHashMap) this.LIZIZ).clear();
                    }
                    if (str != null) {
                        Uri uri3 = this.LIZ;
                        List keys = CollectionsKt__CollectionsJVMKt.listOf(str);
                        Intrinsics.checkNotNullParameter(uri3, "<this>");
                        Intrinsics.checkNotNullParameter(keys, "keys");
                        Uri.Builder builderBuildUpon = uri3.buildUpon();
                        builderBuildUpon.clearQuery();
                        Set<String> queryParameterNames = uri3.getQueryParameterNames();
                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "queryParameterNames");
                        for (String str2 : queryParameterNames) {
                            if (!keys.contains(str2)) {
                                builderBuildUpon.appendQueryParameter(str2, uri3.getQueryParameter(str2));
                            }
                        }
                        Uri uriBuild = builderBuildUpon.build();
                        Intrinsics.checkNotNullExpressionValue(uriBuild, "with(buildUpon()) {\n    …  }\n        build()\n    }");
                        this.LIZ = uriBuild;
                    }
                    return this;
                }

                @Override // com.bytedance.ies.hunter.base.IHunterUri
                public final IHunterUri LJ(String str, String str2) {
                    if (CollectionsKt___CollectionsKt.contains(((LinkedHashMap) this.LIZIZ).keySet(), str)) {
                        ((LinkedHashMap) this.LIZIZ).clear();
                    }
                    if (str != null && str2 != null) {
                        this.LIZ = HunterUtilsKt.LIZ(this.LIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(str, str2)));
                    }
                    return this;
                }
            };
        } else {
            hunterContext2.LJIIL = new HunterUri(hunterContext2.LIZIZ);
        }
        hunterContext2.LJIILJJIL = this;
        hunterContext2.LJIIZILJ = this.p;
        this.f = hunterContext2;
        C2120408Ch c2120408Ch = new C2120408Ch(this.f);
        this.o = c2120408Ch;
        c2120408Ch.LIZ("触发加载");
        C599002Fd c599002Fd2 = this.p;
        if (c599002Fd2 != null) {
            c599002Fd2.LJ("hunter_container_stage", "initHunterLogic");
        }
    }

    public static /* synthetic */ void bind$default(HunterContainerView hunterContainerView, Uri uri, HunterDynamicData hunterDynamicData, HunterConfig hunterConfig, IHunterAbility iHunterAbility, int i, Object obj) {
        HunterConfig hunterConfig2 = hunterConfig;
        if (obj == null) {
            IHunterAbility iHunterAbility2 = null;
            if ((i & 2) != 0) {
                hunterDynamicData = null;
            }
            if ((i & 4) != 0) {
                hunterConfig2 = new HunterConfig(null, null, null, null, false, null, null, NitaOptAB.OPEN_ALL);
            }
            if ((i & 8) == 0) {
                iHunterAbility2 = iHunterAbility;
            }
            hunterContainerView.LIZ(uri, hunterDynamicData, hunterConfig2, iHunterAbility2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bind");
    }
}
