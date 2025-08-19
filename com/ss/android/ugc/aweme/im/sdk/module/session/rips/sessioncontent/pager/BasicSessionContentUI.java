package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager;

import X.C08D7;
import X.C1708080uRP;
import X.InterfaceC1728110uxi;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BasicSessionContentUI extends NestedRipsUI<SessionContentLogic, C1708080uRP> {
    public final boolean canShowOldPushGuide;
    public final Context context;

    public void bindRips() {
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean getCanShowOldPushGuide() {
        return this.canShowOldPushGuide;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        bindRips();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        C08D7.LIZ(new Runnable() { // from class: X.0yUn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PlatformAbility.LIZIZ.getShare().tryShowLikeDialog(this.a.context);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicSessionContentUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.canShowOldPushGuide = ((Boolean) getInjectionAware().get(Boolean.class, "can_show_old_push_guide")).booleanValue();
        this.context = (Context) getInjectionAware().get(Context.class, null);
    }
}
