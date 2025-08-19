package com.ss.android.ugc.aweme;

import X.C698360RKt;
import X.C701020RUz;
import X.InterfaceC1392280mE3;
import X.InterfaceC1392410mEG;
import X.InterfaceC701000RUx;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.aweme.data.CKBeautyUIChangeType;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes9.dex */
public final class CKBeautyContextImpl implements InterfaceC1392280mE3 {
    public final InterfaceC701000RUx LIZ;
    public final MutableStateFlow<C698360RKt> LIZIZ;
    public final MutableStateContainer<C701020RUz> LIZJ;
    public BeautyCategoryGender LIZLLL;

    @Override // X.InterfaceC1392280mE3
    public final BeautyCategoryGender getGender() {
        return this.LIZLLL;
    }

    public final C698360RKt LIZ() {
        return this.LIZIZ.getValue();
    }

    public final void LIZLLL(CKBeautyUIChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZJ.LIZLLL(new ALambdaS900S0100000_16(changeType, 35));
    }

    public CKBeautyContextImpl(DefaultBeautyEffectDataImpl effectContextAPi) {
        Intrinsics.checkNotNullParameter(effectContextAPi, "effectContextAPi");
        this.LIZ = effectContextAPi;
        this.LIZIZ = StateFlowKt.MutableStateFlow(new C698360RKt(new ArrayList()));
        this.LIZJ = new MutableStateContainer<>(new C701020RUz(0));
        this.LIZLLL = BeautyCategoryGender.FEMALE;
    }

    public final void LJ(BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CQ, setGender ");
        sb.append(gender.getFlag());
        sb.append(" (male:");
        sb.append(BeautyCategoryGender.MALE);
        sb.append(" female:");
        sb.append(BeautyCategoryGender.FEMALE);
        sb.append(')');
        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
        this.LIZLLL = gender;
    }

    public final Object LIZJ(C698360RKt c698360RKt, Continuation<? super Unit> continuation) {
        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreFetchBeautyData# setBeautyData size=");
        sb.append(c698360RKt.LIZ.size());
        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
        Object objEmit = this.LIZIZ.emit(c698360RKt, continuation);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmit;
        }
        return Unit.INSTANCE;
    }

    public final void LIZIZ(LifecycleOwner lifecycleOwner, Function1 observer, boolean z) {
        CoroutineContext coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreFetchBeautyData# registerBeautyObserver isMainThread=");
        sb.append(z);
        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
        if (z) {
            coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = Dispatchers.getMain();
        } else {
            coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineContextCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO), null, null, new CKBeautyContextImpl$registerBeautyObserver$1(this, observer, null), 3, null);
    }
}
