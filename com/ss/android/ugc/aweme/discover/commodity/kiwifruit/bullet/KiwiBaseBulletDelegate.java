package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet;

import X.AbstractC895030Yx8;
import X.C404380Fmb;
import X.C877980YPp;
import X.C888910YnG;
import X.C893480Yud;
import X.C893510Yug;
import X.C895250YxU;
import X.C895530Yxw;
import X.InterfaceC895150YxK;
import Y.ACallableS12S1100000_21;
import Y.ACallableS408S0100000_21;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.components.absettings.AwemeJsonMapWriterExperiment;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import java.util.Set;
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

/* loaded from: classes15.dex */
public abstract class KiwiBaseBulletDelegate extends KiwiDefaultBulletContainer {
    public C893510Yug C;
    public InterfaceC895150YxK D;
    public Object E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;

    @Override // X.InterfaceC893040Ytv
    public void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIILL() {
        LJJJJ().LIZJ.LJJLIL();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIJJ() {
        LJJJJ().LJIIIZ("onHydrateDecodeEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIJJLI() {
        LJJJJ().LJIIIZ("onHydrateDecodeStart");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJ() {
        LJJJJ().LJIIIZ("onHydrateEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJI() {
        LJJJJ().LJIIIZ("onHydrateStart");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIIJ() {
        LJJJJ().LJIIIZ("onLoadBusinessEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIIJZLJL() {
        LJJJJ().LJIIIZ("onPageUpdate");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIIZI() {
        LJJJJ().LJIIIZ("onSSRDecodeEnd");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIJ() {
        LJJJJ().LJIIIZ("onSSRDecodeStart");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIJIIJI() {
        LJJJJ().LJIIIZ("onSSRRenderEnd");
    }

    public void LJJJIL() {
        FragmentActivity fragmentActivity = this.g;
        if (fragmentActivity != null && this.C == null) {
            this.C = C893480Yud.LIZ(fragmentActivity);
        }
    }

    public final LynxCardLoadDurationHelper LJJJJ() {
        return (LynxCardLoadDurationHelper) this.G.getValue();
    }

    public final C877980YPp LJJJJIZL() {
        return (C877980YPp) this.H.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIILJJIL() {
        LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJJJJ = LJJJJ();
        Lazy<Set<String>> lazy = LynxCardLoadDurationHelper.LJIIIZ;
        lynxCardLoadDurationHelperLJJJJ.LIZJ.LJJLIIJ(1);
        C895250YxU c895250YxU = lynxCardLoadDurationHelperLJJJJ.LIZJ;
        c895250YxU.LJJL = null;
        c895250YxU.LJJJJ(0);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIFFI() {
        LJJJJ().LJIIIZ("onLoadBulletEnd");
        InterfaceC895150YxK interfaceC895150YxK = this.D;
        if (interfaceC895150YxK != null) {
            interfaceC895150YxK.M1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIIZ() {
        LJJJJ().LJIIIZ("onReuseEnd");
        LJJJJIZL().LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, Object> LJJJJI() {
        Lazy lazy = SearchTools.LIZ;
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("containerWidth", Integer.valueOf(SearchTools.LJJ(UIUtils.getScreenWidth(this.a.getContext())))), TuplesKt.to("isLandscape", Integer.valueOf(SearchTools.LJIILLIIL())));
        Map map = (Map) C888910YnG.LIZ(this.a).c.getValue();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                mapMutableMapOf.put(entry.getKey(), entry.getValue());
            }
        }
        return mapMutableMapOf;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public JSONObject LJIIJJI() throws JSONException {
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        JSONObject jSONObjectLJ = SearchDynamicTools.LJ(this.q, this.g);
        jSONObjectLJ.put("__isPreload", false);
        Lazy lazy = AwemeJsonMapWriterExperiment.LIZ;
        AwemeJsonMapWriterExperiment.LIZJ(new ALambdaS546S0200000_21(jSONObjectLJ, this, 34));
        AwemeJsonMapWriterExperiment.LIZIZ(new ALambdaS546S0200000_21(jSONObjectLJ, this, 35));
        jSONObjectLJ.put("preIndex", -1);
        jSONObjectLJ.put("scrollIndex", -1);
        jSONObjectLJ.put("rank", this.d);
        jSONObjectLJ.put("reactId", this.c);
        if (this.q != null) {
            jSONObjectLJ.put("sessionid", String.valueOf(this.b));
        }
        Object objFromJson = this.E;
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
        for (Map.Entry<String, Object> entry : LJJJJI().entrySet()) {
            jSONObjectLJ.put(entry.getKey(), entry.getValue());
        }
        return jSONObjectLJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIILLIIL(int i) {
        LJJJJ().LIZJ.LJJLL(i);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, X.InterfaceC895160YxL
    public final void LIZLLL(DynamicPatch dynamicPatch) {
        LJJJJ().LJIIIZ("onReuseStart");
        LJJJJ().LJII(dynamicPatch);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KiwiBaseBulletDelegate(BulletWrapperView itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 288));
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(201));
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJJIII(boolean z) {
        LJJJJ().LJIIIZ("onLoadBulletStart");
        LJJJJIZL().LIZJ();
        LJJJJ().LIZJ.LJIJJ(Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE) ? 1 : 0);
        LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJJJJ = LJJJJ();
        lynxCardLoadDurationHelperLJJJJ.LIZJ.LJIJ(this.d);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJIJI(JSONObject jSONObject, JSONObject jSONObject2) {
        LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJJJJ = LJJJJ();
        lynxCardLoadDurationHelperLJJJJ.LJFF = jSONObject2;
        lynxCardLoadDurationHelperLJJJJ.LJI = jSONObject;
        LJJJJ().LJIIIZ("onFirstLoadPerfReady");
        LJJJJIZL().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        LJJJJ().LJIIIIZZ(uri, e);
        LJJJJ().LJIIIZ("onLoadFail");
        super.onLoadFail(uri, e);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        int height;
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        C895530Yxw c895530Yxw = C895530Yxw.LIZ;
        DynamicPatch dynamicPatch = this.q;
        if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
            height = viewRealView.getHeight();
        } else {
            height = 0;
        }
        c895530Yxw.LIZLLL(height, dynamicPatch, "success");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final boolean LJ(DynamicPatch dynamicPatch, Integer num, LogPbBean logPbBean) {
        LJJJJ().LJIIIZ("onLoadBusinessStart");
        LJJJJ().LJII(dynamicPatch);
        LJJJJIZL().LIZIZ(dynamicPatch);
        SearchDynamicTools.LIZIZ(new ACallableS408S0100000_21(dynamicPatch, 22));
        SearchDynamicTools.LIZIZ(new ACallableS12S1100000_21(dynamicPatch, this.f, 6));
        this.r = (AbstractC895030Yx8) this.F.getValue();
        boolean zLJ = super.LJ(dynamicPatch, num, logPbBean);
        if (!zLJ) {
            return zLJ;
        }
        LJJJIL();
        return zLJ;
    }
}
