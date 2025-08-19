package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C865803Jt;
import X.C920530ZxA;
import X.C932530aGW;
import X.InterfaceC931920aFX;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class PreviewControlComponent extends AbstractC933230aHe {
    public final String c;

    @Override // X.AbstractC933230aHe
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC933230aHe
    public final void onCreate() {
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null) {
            mutableLiveData.observe(LJ(), new C865803Jt(new ALambdaS906S0100000_22(this, 719)));
        }
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewControlComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = "PreviewControlComponent";
    }

    @Subscribe
    public final void onLivePreviewAutoTrigger(C920530ZxA event) {
        boolean zBooleanValue;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        Intrinsics.checkNotNullParameter(event, "event");
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.e) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLivePreviewAutoTrigger called & unregister fold: ");
        sb.append(zBooleanValue);
        sb.append(' ');
        C932530aGW.LJ(str, StringBuilderCache.release(sb));
        LJIJ(this, !zBooleanValue);
        EventBusWrapper.unregister(this);
    }

    public static void LJIJ(PreviewControlComponent previewControlComponent, final boolean z) {
        previewControlComponent.b.post(new Runnable() { // from class: X.0ZxN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.post(new C920400Zwx(z));
            }
        });
    }
}
