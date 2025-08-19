package com.ss.android.ugc.aweme.favorites.ui;

import X.AbstractC19287710Rc;
import X.C10OS;
import X.C10P5;
import X.C10TZ;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19348710g6;
import X.C2322581Foz;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.ui.CollectTabShootPositionFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.lynx.HunterTabView;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class CollectTabShootPositionFragment extends AbstractC19287710Rc implements C10OS, IProfileSubTabVisibleListener {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public View f9756m;
    public HunterTabView n;
    public HunterDynamicData o;
    public User q;
    public boolean r;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(264));
    public final C2322581Foz s = new IHunterAbility() { // from class: X.1Foz
        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IAnnieXLifeCycle getAnnieXLifecycle() {
            return null;
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onLoadFail(Throwable th) {
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onDestroy() {
            IHunterAbility.DefaultImpls.onDestroy(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onJSRuntimeReady() {
            IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final String getAbilityId() {
            return IHunterAbility.DefaultImpls.getAbilityId(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IBulletLifeCycle getBulletLifecycle() {
            final CollectTabShootPositionFragment collectTabShootPositionFragment = this.a;
            return new IBulletLifeCycle.Base() { // from class: X.0qPg
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                    JSONObject cacheByScheme;
                    BulletContext bulletContext;
                    BulletContainerContext containerContext;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                    IPrefetchService iPrefetchService = (IPrefetchService) ServiceCenter.Companion.instance().get(IPrefetchService.class);
                    if (iPrefetchService != null && (cacheByScheme = iPrefetchService.getCacheByScheme(uri)) != null) {
                        CollectTabShootPositionFragment collectTabShootPositionFragment2 = collectTabShootPositionFragment;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("prefetchInitData", cacheByScheme);
                        HunterTabView hunterTabView = collectTabShootPositionFragment2.n;
                        if (hunterTabView != null && (bulletContext = hunterTabView.getBulletContext()) != null && (containerContext = bulletContext.getContainerContext()) != null) {
                            containerContext.setGlobalProps(linkedHashMap);
                        }
                    }
                    super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                }
            };
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final IBulletPerfClient getBulletPerfClient() {
            return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final List<View> getChildViews() {
            return IHunterAbility.DefaultImpls.getChildViews(this);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBind(HunterContext hunterContext) {
            IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
            IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterBindStart(HunterBindParams hunterBindParams) {
            IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
            IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
            IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
            IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
            IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        @Deprecated(message = "废弃，不建议使用")
        public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
            IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
            IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
            IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
            IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onHunterProcessUri(IHunterUri iHunterUri) {
            IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        public final void onLoadSuccess(String str) {
            IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final void processRawSchema(IHunterUri iHunterUri) {
            IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
        @Deprecated(message = "废弃，不建议使用")
        public final void LLIZ(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // com.bytedance.ies.hunter.ability.IHunterAbility
        public final boolean matchRules(HunterContext hunterContext) {
            return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
        }
    };

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void LJIJJ(Aweme aweme) {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/CollectTabShootPositionFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectTabShootPositionFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return false;
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void yf() {
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        HunterTabView hunterTabView = this.n;
        if (hunterTabView == null) {
            return null;
        }
        return HV(hunterTabView);
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        HunterTabView hunterTabView = this.n;
        if (hunterTabView == null) {
            return null;
        }
        return HV(hunterTabView);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        HunterTabView hunterTabView = this.n;
        if (hunterTabView != null) {
            hunterTabView.unregisterListener(hunterTabView.w, hunterTabView.y);
            hunterTabView.unregisterListener(hunterTabView.x, hunterTabView.z);
        }
    }

    public final String getEnterMethod() {
        C10TZ c10tz;
        C19290610Sf c19290610SfLJIILIIL;
        if (this.g) {
            MyPandaFragment myPandaFragmentLIZ = C19287610Rb.LIZ(this);
            if (myPandaFragmentLIZ != null && (c10tz = myPandaFragmentLIZ.f) != null && (c19290610SfLJIILIIL = c10tz.LJIILIIL()) != null) {
                return c19290610SfLJIILIIL.LJIIJ;
            }
            return null;
        }
        C19348710g6 c19348710g6LIZJ = C19288310Ri.LIZJ(this);
        if (c19348710g6LIZJ != null) {
            return c19348710g6LIZJ.LJIL;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0241  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.CollectTabShootPositionFragment.onResume():void");
    }

    @Override // X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final RecyclerView HV(ViewGroup viewGroup) {
        RecyclerView recyclerViewHV;
        if (viewGroup instanceof RecyclerView) {
            return (RecyclerView) viewGroup;
        }
        for (View view : UtilityKotlinExtentionsKt.LJII(viewGroup)) {
            if ((view instanceof ViewGroup) && (recyclerViewHV = HV((ViewGroup) view)) != null) {
                return recyclerViewHV;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) throws JSONException {
        HunterTabView hunterTabView;
        HunterTabView hunterTabView2;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        if (z) {
            if (!this.r && (hunterTabView2 = this.n) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tab_enter_method", getEnterMethod());
                hunterTabView2.LJIIZILJ("profileViewAppeared", jSONObject);
            }
        } else if (this.r && (hunterTabView = this.n) != null) {
            hunterTabView.LJIIZILJ("profileViewDisappeared", new JSONObject());
        }
        this.r = z;
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.l = false;
        this.q = data.LIZIZ;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.f9756m == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2aae, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.n = (HunterTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kwg);
            this.f9756m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        HunterTabView hunterTabView = this.n;
        if (hunterTabView != null) {
            hunterTabView.registerListener(hunterTabView.w, hunterTabView.y);
            hunterTabView.registerListener(hunterTabView.x, hunterTabView.z);
        }
        return this.f9756m;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) throws JSONException {
        int screenHeight = (UIUtils.getScreenHeight(getContext()) - (i3 - i)) - i4;
        HunterTabView hunterTabView = this.n;
        if (hunterTabView != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("scroll_bottom", UIUtils.px2dip(getContext(), screenHeight));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.CollectTabShootPositionFragment", "oproscr1", "org/json/JSONException", ProfileManager.VERSION);
            }
            hunterTabView.LJIIZILJ("profileScrollBottom", jSONObject);
        }
    }
}
