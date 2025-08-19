package com.ss.android.ugc.aweme.hotspot.xtab.view;

import X.C03GK;
import X.C0XNL;
import X.C1231970i3U;
import X.C1EH0;
import X.C2202291B1c;
import X.C2322691FpA;
import X.C241800pp;
import X.C552720LfH;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBackgroundAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelSkylightLeaksAb;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightContainerType;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelLaunchState;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotspotBackgroundPrefetch;
import com.ss.android.ugc.aweme.hotspot.xtab.view.HotSpotXTabSkyLightView;
import defpackage.v2;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class HotSpotXTabSkyLightView extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final C1231970i3U a;
    public final HunterContainerView b;
    public boolean c;
    public HunterDynamicData d;
    public final C2322691FpA e;

    public final void LIZIZ(HunterDynamicData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.c) {
            this.b.LJIJI(data);
        } else {
            this.d = data;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.xt.v.HotSpotXTabSkyLightView", "com_ss_android_ugc_aweme_hotspot_xtab_view_HotSpotXTabSkyLightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String name, String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        HunterContainerView hunterContainerView = this.b;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("eventName", name);
        jSONObject2.put("previous_page", str);
        jSONObject2.put("data", jSONObject);
        hunterContainerView.LJIIZILJ("notification", jSONObject2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1FpA] */
    public HotSpotXTabSkyLightView(Context context, InterfaceC1659530tB6 feedContext, MutableLiveData<String> insertData) throws Throwable {
        String strLIZIZ;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(insertData, "insertData");
        this.e = new IHunterAbility() { // from class: X.1FpA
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

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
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
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
                HotSpotXTabSkyLightView hotSpotXTabSkyLightView = this.a;
                hotSpotXTabSkyLightView.c = true;
                HunterDynamicData hunterDynamicData = hotSpotXTabSkyLightView.d;
                if (hunterDynamicData != null) {
                    hotSpotXTabSkyLightView.b.LJIJI(hunterDynamicData);
                }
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
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (layoutInflaterFrom != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1611, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kvk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (HunterContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (feedContext instanceof C1231970i3U) {
            C1231970i3U c1231970i3U = (C1231970i3U) feedContext;
            this.a = c1231970i3U;
            Fragment fragmentP = c1231970i3U.getFragmentP();
            if (fragmentP != null && fragmentP.isAdded()) {
                insertData.observe(fragmentP, new C03GK(new ALambdaS913S0100000_29(this, 355)));
            }
            HotspotBackgroundPrefetch.LIZ.getClass();
            if (!HotSpotChannelBackgroundUtil.LIZJ) {
                HotSpotChannelBackgroundUtil.LIZIZ = HotSpotChannelBackgroundUtil.LIZLLL();
                HotSpotChannelBackgroundUtil.LIZJ = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFeConfig initConfig ");
                sb.append(HotSpotChannelBackgroundUtil.LIZIZ);
                ALog.i("HotSpotChannelBGUtil", StringBuilderCache.release(sb));
            }
            C552720LfH c552720LfH = HotSpotChannelBackgroundUtil.LIZIZ;
            if (c552720LfH != null) {
                strLIZIZ = c552720LfH.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getFeConfig: ");
            sb2.append(strLIZIZ);
            ALog.i("HotSpotChannelBGUtil", StringBuilderCache.release(sb2));
            C552720LfH c552720LfH2 = (C552720LfH) HotSpotChannelBackgroundAB.LIZJ.getValue();
            strLIZIZ = (c552720LfH2 == null || !c552720LfH2.LIZ() || strLIZIZ == null || strLIZIZ.length() == 0) ? HotSpotChannelBackgroundAB.LIZIZ : strLIZIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fe_config", strLIZIZ);
            HunterDynamicData hunterDynamicData = new HunterDynamicData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()), jSONObject, null, null, null, null, null, null, 1020);
            Uri uri = Uri.parse(C241800pp.LIZ);
            HunterContainerView hunterContainerView = this.b;
            Integer numValueOf = Integer.valueOf(((Boolean) HotSpotSkyLightContainerType.LIZ.getValue()).booleanValue() ? 1 : 0);
            C1EH0 c1eh0 = new C1EH0(uri);
            Boolean bool = Boolean.FALSE;
            c1eh0.LJ = bool;
            c1eh0.LIZLLL = bool;
            HunterConfig hunterConfig = new HunterConfig(numValueOf, c1eh0, null, null, false, null, null, 124);
            if (((Number) HotSpotChannelSkylightLeaksAb.LIZ.getValue()).intValue() == 1) {
                Fragment fragmentP2 = c1231970i3U.getFragmentP();
                hunterConfig.LJIIL = fragmentP2 != null ? fragmentP2.getLifecycle() : null;
            }
            hunterContainerView.LIZ(uri, hunterDynamicData, hunterConfig, this.e);
            C2202291B1c.LIZJ(HotSpotChannelLaunchState.SKY_LIGHT_INIT);
        }
    }
}
