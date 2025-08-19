package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.C1708080uRP;
import X.C1848800y6N;
import X.InterfaceC1728110uxi;
import Y.ACListenerS21S0200000_8;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes29.dex */
public final class GroupAgreementUI extends RipsUI<NothingLogic, C1708080uRP> {
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        String str = C1848800y6N.LIZ;
        C1848800y6N.LJJLI("chat", this.sessionInfo.getConversationId(), "show");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS21S0200000_8(this, myView, 13));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAgreementUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        float f = 8;
        imageView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        imageView.setImageResource(R.drawable.im_icon_chat_title_group_agreement);
        imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextPrimary)));
        return imageView;
    }
}
