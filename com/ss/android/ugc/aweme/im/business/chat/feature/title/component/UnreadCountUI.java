package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721230umc;
import X.C0UU4;
import X.C1721240umd;
import X.C1738730vEq;
import X.C514720K0l;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class UnreadCountUI extends RipsUI<UnreadCountLogical, C0UU4> {
    public final C0UU4 initState;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d4411;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UU4 initialState() {
        return this.initState;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UU4 provideInitialState() {
        return this.initState;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = (Context) getInjectionAware().LIZ(Context.class, "title_zoom_context");
        if (context != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), layoutResource(), parent, false)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.onCreateView(parent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnreadCountUI(InterfaceC1728110uxi ripsContext) {
        SessionInfo sessionInfo;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        AbstractC1721230umc abstractC1721230umc = (AbstractC1721230umc) getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
        int iLIZ = 0;
        if (!(abstractC1721230umc instanceof C1721240umd) && !abstractC1721230umc.LIZ()) {
            Object obj = getInjectionAware().get(SessionInfo.class, null);
            if (!(obj instanceof SingleSessionInfo) || (sessionInfo = (SessionInfo) obj) == null || sessionInfo.getEnterFrom() != 2) {
                iLIZ = C1738730vEq.LIZ();
            }
        }
        this.initState = new C0UU4(iLIZ);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514720K0l(new ALambdaS918S0100000_34(myView, 473)));
        if (getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene") instanceof C1721240umd) {
            ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(-ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(myView, marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
        }
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            ViewCompat.setImportantForAccessibility(myView, 2);
        }
    }
}
