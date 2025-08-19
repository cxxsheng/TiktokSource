package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal;

import X.C03K6;
import X.C1712980uZJ;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public final class AutoGreetingEmojiBarUI extends GreetingEmojiBarUI {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public GreetingEmojiBarLogic provideLogic() {
        return new AutoGreetingEmojiBarLogic(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.greeting.GreetingEmojiBarUI
    public void installUI() {
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarUI.installUI.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1712980uZJ) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(317)).observe(getLifecycleOwner(), new C03K6(new ALambdaS918S0100000_34(this, 202)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoGreetingEmojiBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}
