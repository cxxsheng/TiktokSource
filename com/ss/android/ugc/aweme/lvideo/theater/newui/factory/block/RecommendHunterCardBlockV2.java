package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block;

import X.C09HB;
import X.C09L0;
import X.C19405010pB;
import X.C1B93;
import X.C1B9A;
import X.C2323521FqV;
import X.C2392609Iz;
import X.C552300Leb;
import X.C788210UpE;
import X.C829960WaN;
import X.C945360abD;
import android.os.Bundle;
import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxInfo;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class RecommendHunterCardBlockV2 extends C09L0 implements OIDisplayListener, C1B93, IHunterAbility, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final HunterCachePool e;
    public final Fragment f;
    public final C2392609Iz g;
    public final HunterContainerView h;
    public C2323521FqV i;
    public int j;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.01f;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onPageDestroyed();
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onDestroy() {
        IHunterAbility.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onJSRuntimeReady() {
        IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        return C945360abD.LIZ(this);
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

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        return C829960WaN.LIZ(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onPageDestroyed() {
        HunterContainerView hunterContainerView = this.h;
        if (hunterContainerView != null) {
            hunterContainerView.destroy();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecommendHunterCardBlockV2.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String lynxSchema;
        LynxInfo lynxInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hunter_");
        C2323521FqV c2323521FqV = this.i;
        if (c2323521FqV != null && (lynxInfo = c2323521FqV.a) != null) {
            lynxSchema = lynxInfo.getLynxSchema();
        } else {
            lynxSchema = null;
        }
        sb.append(lynxSchema);
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        String lynxSchema;
        LynxInfo lynxInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hunter_");
        C2323521FqV c2323521FqV = this.i;
        if (c2323521FqV != null && (lynxInfo = c2323521FqV.a) != null) {
            lynxSchema = lynxInfo.getLynxSchema();
        } else {
            lynxSchema = null;
        }
        sb.append(lynxSchema);
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C09L0
    public final void onViewRecycled() {
        if (C788210UpE.LIZ[this.f.getLifecycle().getCurrentState().ordinal()] == 1) {
            HunterContainerView hunterContainerView = this.h;
            if (hunterContainerView != null) {
                hunterContainerView.destroy();
                return;
            }
            return;
        }
        HunterContainerView hunterContainerView2 = this.h;
        if (hunterContainerView2 == null) {
            return;
        }
        hunterContainerView2.LJIJ();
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

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadFail(Throwable th) {
        HunterContainerView hunterContainerView;
        if (this.f.isAdded() && (hunterContainerView = this.h) != null) {
            C552300Leb.LIZLLL(hunterContainerView, -2);
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadSuccess(String str) {
        HunterContainerView hunterContainerView;
        if (this.f.isAdded() && (hunterContainerView = this.h) != null) {
            C552300Leb.LIZLLL(hunterContainerView, -2);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState cardContextState, C09HB c09hb) {
        C829960WaN.LIZIZ(cardContextState, c09hb);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendHunterCardBlockV2(HunterCachePool hunterCachePool, Fragment fragment, ViewGroup parent) {
        super(C19405010pB.LIZJ(R.layout.__res_0x7f0d2393, parent));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = hunterCachePool;
        this.f = fragment;
        fragment.getLifecycle().addObserver(this);
        this.g = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 8));
        this.h = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kwn);
        this.j = -1;
    }
}
