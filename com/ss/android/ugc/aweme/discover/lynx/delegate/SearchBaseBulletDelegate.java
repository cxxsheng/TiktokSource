package com.ss.android.ugc.aweme.discover.lynx.delegate;

import X.AbstractC892220Ysb;
import X.AbstractC895040Yx9;
import X.C14HI;
import X.C3156014d;
import X.C404380Fmb;
import X.C877980YPp;
import X.C888910YnG;
import X.C890080Yp9;
import X.C893480Yud;
import X.C893510Yug;
import X.C895530Yxw;
import X.InterfaceC861170Xjc;
import X.InterfaceC889500YoD;
import X.InterfaceC892700YtN;
import Y.ACallableS12S1100000_21;
import Y.ACallableS408S0100000_21;
import Y.AObjectS77S0200000_21;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.components.absettings.AwemeJsonMapWriterExperiment;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes15.dex */
public abstract class SearchBaseBulletDelegate extends DefaultBulletContainer {
    public final RecyclerView H;
    public final InterfaceC889500YoD I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC892700YtN f9407J;
    public C893510Yug K;
    public Object L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9408O;
    public final AObjectS77S0200000_21 P;

    @Override // X.InterfaceC893040Ytv
    public void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public InterfaceC892700YtN LJLJL() {
        return this.f9407J;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJIZ() {
        LJLJLLL().LIZJ.LJJLIL();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJ() {
        LJLJLLL().LIZJ.LJJLJ(1);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJIL() {
        LJLJJL();
        LJLJLLL().LJIIIZ("onDrawFromCache");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJJ() {
        LJLJLLL().LJIIIZ("onFlushEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJJL() {
        LJLJLLL().LJIIIZ("onFlushStart");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJL() {
        LJLJLLL().LJIIIZ("onHydrateDecodeEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJLI() {
        LJLJLLL().LJIIIZ("onHydrateDecodeStart");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJLL() {
        LJLJLLL().LJIIIZ("onHydrateEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJZI() {
        LJLJLLL().LJIIIZ("onHydrateStart");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJLIIL() {
        LJLJLLL().LJIIIZ("onLoadBulletEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJLZIJ() {
        LJLJLLL().LJIIIZ("onLoadBusinessEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJZ() {
        LJLJLLL().LJIIIZ("onPageUpdate");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJLIIIIJ() {
        LJLJLLL().LJIIIZ("onSSRDecodeEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJLIIIJ() {
        LJLJLLL().LJIIIZ("onSSRDecodeStart");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJLIIIJILLIZJL() {
        LJLJLLL().LJIIIZ("onSSRRenderEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJLIIIJJI() {
        LJLJLLL().LJIIIZ("onSSRRenderStart");
    }

    public void LJLJJLL() {
        FragmentActivity fragmentActivity = this.h;
        if (fragmentActivity != null && this.K == null) {
            this.K = C893480Yud.LIZ(fragmentActivity);
        }
    }

    public final LynxCardLoadDurationHelper LJLJLLL() {
        return (LynxCardLoadDurationHelper) this.N.getValue();
    }

    public final C877980YPp LJLLI() {
        return (C877980YPp) this.f9408O.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJL() {
        LJLJJL();
        LJLJLLL().LJIIIZ("onReuseEnd");
        LJLLI().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJLIIIJJIZ() {
        LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJLJLLL = LJLJLLL();
        lynxCardLoadDurationHelperLJLJLLL.getClass();
        Task.call(new ACallableS408S0100000_21(lynxCardLoadDurationHelperLJLJLLL, 4), Task.BACKGROUND_EXECUTOR);
    }

    public final void LJLJJL() {
        Integer numValueOf;
        LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJLJLLL = LJLJLLL();
        ThreadStrategyForRendering threadStrategyForRenderingLJJIJIIJI = LJJIJIIJI();
        if (threadStrategyForRenderingLJJIJIIJI != null) {
            numValueOf = Integer.valueOf(threadStrategyForRenderingLJJIJIIJI.id());
        } else {
            numValueOf = null;
        }
        lynxCardLoadDurationHelperLJLJLLL.LIZJ.LJLILLLLZI(numValueOf);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public JSONObject LJJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCommonParam, dynamicPatch: ");
        sb.append(System.identityHashCode(this.v));
        CachalotALog.LJ("SearchBaseBullet", StringBuilderCache.release(sb));
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        JSONObject jSONObjectLJ = SearchDynamicTools.LJ(this.v, this.h);
        jSONObjectLJ.put("__isPreload", false);
        Lazy lazy = AwemeJsonMapWriterExperiment.LIZ;
        AwemeJsonMapWriterExperiment.LIZJ(new ALambdaS546S0200000_21(jSONObjectLJ, this, 37));
        Map mapLogPbToMap = null;
        if (!C3156014d.LIZ()) {
            AwemeJsonMapWriterExperiment.LIZIZ(new ALambdaS546S0200000_21(jSONObjectLJ, this, 38));
        } else {
            LogPbBean logPbBean = this.u;
            if (logPbBean != null) {
                mapLogPbToMap = logPbBean.logPbToMap();
            }
            jSONObjectLJ.put("logPb", mapLogPbToMap);
        }
        jSONObjectLJ.put("preIndex", -1);
        jSONObjectLJ.put("scrollIndex", -1);
        jSONObjectLJ.put("rank", this.d);
        jSONObjectLJ.put("reactId", this.c);
        if (this.v != null) {
            jSONObjectLJ.put("sessionid", String.valueOf(this.b));
        }
        Object objFromJson = this.L;
        if (objFromJson != null) {
            if (!(objFromJson instanceof JSONObject)) {
                if (AwemeJsonMapWriterExperiment.LIZ()) {
                    objFromJson = C404380Fmb.LIZIZ(objFromJson);
                } else {
                    objFromJson = GsonUtil.fromJson(GsonUtil.toJson(objFromJson), (Class<Object>) Map.class);
                }
            }
            jSONObjectLJ.put("log_data", objFromJson);
        }
        for (Map.Entry<String, Object> entry : LJLL().entrySet()) {
            jSONObjectLJ.put(entry.getKey(), entry.getValue());
        }
        return jSONObjectLJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, Object> LJLL() {
        float screenWidth;
        InterfaceC861170Xjc interfaceC861170XjcE0;
        AbstractC892220Ysb abstractC892220YsbLIZ;
        InterfaceC892700YtN interfaceC892700YtNLJLJL = LJLJL();
        if (interfaceC892700YtNLJLJL != null && (interfaceC861170XjcE0 = interfaceC892700YtNLJLJL.E0()) != null && (abstractC892220YsbLIZ = interfaceC861170XjcE0.LIZ()) != null) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            screenWidth = abstractC892220YsbLIZ.LIZIZ(C14HI.LIZIZ(this.a.getContext(), null, null), context, null);
        } else {
            screenWidth = UIUtils.getScreenWidth(this.a.getContext());
        }
        Lazy lazy = SearchTools.LIZ;
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("containerWidth", Integer.valueOf(SearchTools.LJJ(screenWidth))), TuplesKt.to("isLandscape", Integer.valueOf(SearchTools.LJIILLIIL())));
        Map map = (Map) C888910YnG.LIZ(this.a).c.getValue();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                mapMutableMapOf.put(entry.getKey(), entry.getValue());
            }
        }
        return mapMutableMapOf;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC889950Yow
    public final void LIZ(long j) {
        LJLJLLL().LIZ(j, "duration_measure");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC889950Yow
    public final void LJI(long j) {
        LJLJLLL().LIZ(j, "duration_layout");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJI(int i) {
        LJLJLLL().LIZJ.LJJLL(i);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC895160YxL
    public final void LIZLLL(DynamicPatch dynamicPatch) {
        LJLJLLL().LJIIIZ("onReuseStart");
        LJLJLLL().LJII(dynamicPatch);
    }

    public final void LJLLILLLL(String str) {
        this.f = str;
        LJLJLLL().LJII = str;
        LJLLI().LIZ.LJFF(str);
    }

    public void LJLLJ(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLogData, dynamicPatch: ");
        sb.append(System.identityHashCode(this.v));
        CachalotALog.LJ("SearchBaseBullet", StringBuilderCache.release(sb));
        this.L = jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        InterfaceC861170Xjc interfaceC861170XjcE0;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        InterfaceC892700YtN interfaceC892700YtNLJLJL = LJLJL();
        if (interfaceC892700YtNLJLJL != null && (interfaceC861170XjcE0 = interfaceC892700YtNLJLJL.E0()) != null) {
            interfaceC861170XjcE0.LIZJ(this.P);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        InterfaceC861170Xjc interfaceC861170XjcE0;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        InterfaceC892700YtN interfaceC892700YtNLJLJL = LJLJL();
        if (interfaceC892700YtNLJLJL != null && (interfaceC861170XjcE0 = interfaceC892700YtNLJLJL.E0()) != null) {
            interfaceC861170XjcE0.LIZLLL(this.P);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(java.lang.Integer r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper r4 = r5.LJLJLLL()
            if (r6 == 0) goto L30
            int r2 = r6.intValue()
            androidx.recyclerview.widget.RecyclerView r0 = X.C895330Yxc.LIZLLL
            if (r0 == 0) goto L30
            java.util.HashMap r1 = X.C895330Yxc.LIZ(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r1.get(r0)
            com.ss.ugc.android.cachalot.api.TaskInfo r0 = (com.ss.ugc.android.cachalot.api.TaskInfo) r0
        L1c:
            boolean r1 = com.ss.android.ugc.aweme.search.utils.SearchTools.LJIIZILJ()
            r3 = 1
            r2 = r1 ^ 1
            X.0YxU r1 = r4.LIZJ
            r1.LJJLIIJ(r3)
            X.0YxU r1 = r4.LIZJ
            r1.LJJL = r0
            r1.LJJJJ(r2)
            return
        L30:
            r0 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate.LJJIL(java.lang.Integer):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJLL(boolean z) {
        LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJLJLLL = LJLJLLL();
        Uri uri = this.e;
        if (uri != null) {
            lynxCardLoadDurationHelperLJLJLLL.LIZJ.LJIILLIIL(uri.getQueryParameter("group"));
        } else {
            lynxCardLoadDurationHelperLJLJLLL.getClass();
        }
        LJLJLLL().LJIIIZ("onLoadBulletStart");
        LJLLI().LIZJ();
        LJLJLLL().LIZJ.LJIJJ(Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE) ? 1 : 0);
        LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJLJLLL2 = LJLJLLL();
        lynxCardLoadDurationHelperLJLJLLL2.LIZJ.LJIJ(this.d);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJIZL(JSONObject jSONObject, JSONObject jSONObject2) {
        LJLJJL();
        LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJLJLLL = LJLJLLL();
        lynxCardLoadDurationHelperLJLJLLL.LJFF = jSONObject2;
        lynxCardLoadDurationHelperLJLJLLL.LJI = jSONObject;
        LJLJLLL().LJIIIZ("onFirstLoadPerfReady");
        LJLLI().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJJJJZ(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        LJLJLLL().LJIIIIZZ(uri, e);
        LJLJLLL().LJIIIZ("onLoadFail");
        super.LJJJJZ(uri, e);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        LJLJLLL().LJIIIIZZ(uri, e);
        LJLJLLL().LJIIIZ("onLoadFail");
        super.onLoadFail(uri, e);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        int height;
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        C895530Yxw c895530Yxw = C895530Yxw.LIZ;
        DynamicPatch dynamicPatch = this.v;
        if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
            height = viewRealView.getHeight();
        } else {
            height = 0;
        }
        c895530Yxw.LIZLLL(height, dynamicPatch, "success");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBaseBulletDelegate(RecyclerView recyclerView, InterfaceC889500YoD interfaceC889500YoD, BulletWrapperView itemView, InterfaceC892700YtN interfaceC892700YtN) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.H = recyclerView;
        this.I = interfaceC889500YoD;
        this.f9407J = interfaceC892700YtN;
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 318));
        this.N = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(233));
        this.f9408O = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(234));
        this.P = new AObjectS77S0200000_21(itemView, this, 4);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public boolean LJIILLIIL(DynamicPatch dynamicPatch, Integer num, LogPbBean logPbBean, boolean z, int i, C890080Yp9 c890080Yp9) throws Throwable {
        SearchDynamicPatch searchDynamicPatch;
        LJLJLLL().LJIIIZ("onLoadBusinessStart");
        LJLJLLL().LJII(dynamicPatch);
        LJLLI().LIZIZ(dynamicPatch);
        SearchDynamicTools.LIZIZ(new ACallableS408S0100000_21(dynamicPatch, 22));
        SearchDynamicTools.LIZIZ(new ACallableS12S1100000_21(dynamicPatch, this.f, 6));
        if ((dynamicPatch instanceof SearchDynamicPatch) && (searchDynamicPatch = (SearchDynamicPatch) dynamicPatch) != null) {
            searchDynamicPatch.realShowTimes++;
        }
        this.w = (AbstractC895040Yx9) this.M.getValue();
        boolean zLJIILLIIL = super.LJIILLIIL(dynamicPatch, num, logPbBean, z, i, c890080Yp9);
        if (!zLJIILLIIL) {
            return zLJIILLIIL;
        }
        LJLJJLL();
        return zLJIILLIIL;
    }
}
