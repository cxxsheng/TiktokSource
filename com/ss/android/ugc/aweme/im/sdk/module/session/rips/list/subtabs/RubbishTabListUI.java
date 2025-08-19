package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs;

import X.C1750190vXK;
import X.C1865690yXc;
import X.C2288908rE;
import X.C961040b0V;
import X.InterfaceC1728110uxi;
import X.InterfaceC2276871DxS;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS123S0100000_36;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.IMModifyConLifeExperiment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class RubbishTabListUI extends SessionListUI implements InterfaceC2276871DxS {
    public final DmtDefaultView emptyView;
    public long lastRequestTime;
    public MutableLiveData<Pair<Boolean, String>> switcherStatusLiveData;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, X.InterfaceC2276871DxS
    public String scopeName() {
        return "115";
    }

    public final DmtDefaultView getEmptyView() {
        return this.emptyView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public /* bridge */ /* synthetic */ BasicRipsLogic provideLogic() {
        return provideLogic();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        fetchInvalidConvSwitcherStatus(null);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        fetchInvalidConvSwitcherStatus(new ALambdaS867S0100000_36(this, 616));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public BaseSessionListLogic provideLogic() {
        return new RubbishTabSessionListLogic(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        this.switcherStatusLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2288908rE(new ALambdaS920S0100000_36(this, 296)));
    }

    public final boolean shouldMob() {
        boolean z;
        boolean z2;
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null && mStatusView.isShowingEmpty()) {
            z = true;
        } else {
            z = false;
        }
        Pair<Boolean, String> value = this.switcherStatusLiveData.getValue();
        if (value != null && !value.getFirst().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI
    public void initStatusView() {
        setMStatusView((DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.uje));
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder((Context) getInjectionAware().get(Context.class, null));
        builder.LIZIZ(generateEmptyDesc(this.switcherStatusLiveData.getValue()));
        builder.LIZ.LJIILLIIL = true;
        if (IMMessageTabBigFontOpt.LIZ()) {
            AhaUtil.Companion.getClass();
            builder.LIZ.LJI = C1865690yXc.LJFF(14.0f, getContext());
        }
        this.emptyView.setStatus(builder.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.emptyView, new ACListenerS42S0100000_4(this, 366));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder((Context) getInjectionAware().get(Context.class, null));
        builderCreateDefaultBuilder.setEmptyView(this.emptyView);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    @Subscribe
    public final void onPageSelectEvent(C961040b0V event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 115) {
            fetchInvalidConvSwitcherStatus(new ALambdaS867S0100000_36(this, 615));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        myView.setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
        ((ViewGroup) myView).setClipToPadding(false);
    }

    private final CharSequence generateEmptyDesc(final Pair<Boolean, String> pair) {
        if (pair != null && pair.getFirst().booleanValue()) {
            return "暂时没有更多了";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("打开私信防骚扰，将为你自动折叠无效/骚扰消息 去设置");
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0FVy
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                String second;
                String second2;
                Intrinsics.checkNotNullParameter(widget, "widget");
                Pair<Boolean, String> pair2 = pair;
                if (pair2 == null || (second = pair2.getSecond()) == null) {
                    second = "";
                }
                C16ET c16etLIZ = C1726060uuP.LIZ(second, "B2C_SERVICE_RUBBISH_DEFENCE_SWITCHER");
                c16etLIZ.LJFF = "smart_router";
                c16etLIZ.LIZIZ();
                C1866710yZG.onEventV3("im_invalid_message_click");
                IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("spanclick:");
                Pair<Boolean, String> pair3 = pair;
                if (pair3 != null) {
                    second2 = pair3.getSecond();
                } else {
                    second2 = null;
                }
                sb.append(second2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        }, 23, 26, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0601f2)), 23, 26, 17);
        return spannableStringBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RubbishTabListUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        IMKevaConfig.Companion.getClass();
        this.switcherStatusLiveData = new MutableLiveData<>(TuplesKt.to(Boolean.valueOf(C1750190vXK.LIZ().getInvalidConvSwitcherStatus() == 1), C1750190vXK.LIZ().getInvalidConvSwitcherStatusSchema()));
        this.emptyView = new DmtDefaultView((Context) getInjectionAware().get(Context.class, null), null);
    }

    private final void fetchInvalidConvSwitcherStatus(final Function0<Unit> function0) {
        if (IMModifyConLifeExperiment.LIZ() && System.currentTimeMillis() - this.lastRequestTime < 60000) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        CommonNetApiUtil.LIZ.invalidConvSwitchStatus().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36(this, (RubbishTabListUI) function0, (Function0<Unit>) 53), 54), new AConsumerS123S0100000_36((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.RubbishTabListUI$fetchInvalidConvSwitcherStatus$disposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rubbish tab switcher fetcher fail: ");
                sb.append(th);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                return Unit.INSTANCE;
            }
        }, 54));
    }

    public final void updateEmptyView(View view, Pair<Boolean, String> pair) {
        DmtDefaultView dmtDefaultView = this.emptyView;
        CharSequence charSequenceGenerateEmptyDesc = generateEmptyDesc(pair);
        DmtTextView dmtTextView = dmtDefaultView.g;
        if (dmtTextView != null) {
            dmtTextView.setText(charSequenceGenerateEmptyDesc);
        }
    }
}
