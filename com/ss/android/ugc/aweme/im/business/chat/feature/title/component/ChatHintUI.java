package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.C1180004cl;
import X.C1721420umv;
import X.C1721430umw;
import X.InterfaceC1728110uxi;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.util.TitleHintPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class ChatHintUI extends RipsUI<ChatHintLogical, C1721420umv> {
    public final TitleHintPerfMonitor hintPerfMonitor;
    public final SessionInfo sessionInfo;
    public final C1721430umw titleAssembler;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d066e;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1721420umv initialState() {
        boolean z = false;
        return new C1721420umv(null, z, z, z, 63);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatHintUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.hintPerfMonitor = new TitleHintPerfMonitor((SessionInfo) getInjectionAware().get(SessionInfo.class, null));
        this.titleAssembler = new C1721430umw();
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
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

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.hintPerfMonitor.LIZLLL = ImPerfMonitor.LJJ(this.sessionInfo.getConversationId());
        this.hintPerfMonitor.LIZIZ();
        RipsLiveDataDslKt.LIZ(getUiState()).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1180004cl(new ALambdaS507S0200000_34(this, myView, 50)));
    }

    public final void updateTitleHint(String str, boolean z, int i) {
        boolean z2;
        View myView = getMyView();
        Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        TextView textView = (TextView) myView;
        C1721430umw c1721430umw = this.titleAssembler;
        c1721430umw.getClass();
        if (i == 2) {
            if (str == null) {
                str = "";
            }
            c1721430umw.LIZ = str;
            StringBuilder sb = new StringBuilder();
            sb.append(c1721430umw.LIZJ);
            if (c1721430umw.LIZ.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (sb.length() > 0) {
                    sb.append(" · ");
                }
                sb.append(c1721430umw.LIZ);
            }
            if (c1721430umw.LIZIZ.length() > 0) {
                if (sb.length() > 0) {
                    sb.append(" · ");
                }
                sb.append(c1721430umw.LIZIZ);
            }
            str = sb.toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        textView.setText(str);
        if (getMyView().getVisibility() != 0 && z) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(200L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(getMyView(), (Property<View, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(getMyView(), (Property<View, Float>) View.TRANSLATION_Y, ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 10), 0.0f));
            animatorSet.start();
        }
    }
}
