package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk;

import X.C1718730uia;
import Y.AObjectS144S0100000_4;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleInputFaqRecommendLogic extends InputFaqRecommendLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty inputMenuApi$delegate;
    public final Observer<Boolean> menuObserver;

    private final InputMenuApi getInputMenuApi() {
        return (InputMenuApi) this.inputMenuApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleInputFaqRecommendLogic.class, "inputMenuApi", "getInputMenuApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/menu/InputMenuApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendLogic, com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public boolean isDataValid() {
        C1718730uia value;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(getParams().LIZ.getChatType()))) {
            if (!(!getRequireState().c.isEmpty())) {
                return false;
            }
            LiveData<C1718730uia> liveDataExposeState = getInputMenuApi().exposeState();
            if (liveDataExposeState != null && (value = liveDataExposeState.getValue()) != null && Intrinsics.areEqual(value.a, Boolean.TRUE)) {
                return false;
            }
        } else {
            if (!(!getRequireState().c.isEmpty())) {
                return false;
            }
            Boolean value2 = getInputApi().getEnterPriseMenuShowStatus().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value2, bool) || Intrinsics.areEqual(getInputApi().getImPrivateChatMenuShowStatus().getValue(), bool)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendLogic, com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public void onHide() {
        LiveData liveDataLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTAG());
        sb.append(" onHide");
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (ImInputDrawerExp.LIZ(Integer.valueOf(getParams().LIZ.getChatType()))) {
            getDrawerApi().getInputChannelClickStatus().removeObserver(getInputChannelClickObserver());
            LiveData<C1718730uia> liveDataExposeState = getInputMenuApi().exposeState();
            if (liveDataExposeState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(liveDataExposeState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.SingleInputFaqRecommendLogic.onHide.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1718730uia) obj).a;
                }
            })) != null) {
                liveDataLIZIZ.removeObserver(this.menuObserver);
                return;
            }
            return;
        }
        getInputApi().getInputChannelClickStatus().removeObserver(getInputChannelClickObserver());
        getInputApi().getEnterPriseMenuShowStatus().removeObserver(getEnterPriseMenuObserver());
        getInputApi().getImPrivateChatMenuShowStatus().removeObserver(getPrivateChatMenuObserver());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendLogic, com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalLogic
    public void onShow() {
        LiveData liveDataLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTAG());
        sb.append(" onShow");
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (ImInputDrawerExp.LIZ(Integer.valueOf(getParams().LIZ.getChatType()))) {
            getDrawerApi().getInputChannelClickStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getInputChannelClickObserver());
            LiveData<C1718730uia> liveDataExposeState = getInputMenuApi().exposeState();
            if (liveDataExposeState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(liveDataExposeState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.SingleInputFaqRecommendLogic.onShow.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1718730uia) obj).a;
                }
            })) != null) {
                liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), this.menuObserver);
                return;
            }
            return;
        }
        getInputApi().getInputChannelClickStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getInputChannelClickObserver());
        getInputApi().getEnterPriseMenuShowStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getEnterPriseMenuObserver());
        getInputApi().getImPrivateChatMenuShowStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), getPrivateChatMenuObserver());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleInputFaqRecommendLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.inputMenuApi$delegate = getInjectionAware().LJIIIZ(this, InputMenuApi.class, null);
        this.menuObserver = new AObjectS144S0100000_4(this, 89);
    }
}
