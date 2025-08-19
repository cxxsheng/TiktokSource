package com.ss.android.ugc.aweme.im.sdk.chat.rips.title;

import X.C0UU8;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1881460yx3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1847080y3b;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ConsultTitleUI extends RipsUI<ConsultTitleLogic, C0UU8> {
    public final IMConsultSessionInfo currentSessionInfo;
    public ImTextTitleBar titleBar;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bee;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void clickLeft() {
        getLogic().clickLeft();
    }

    public final ImTextTitleBar getTitleBar() {
        ImTextTitleBar imTextTitleBar = this.titleBar;
        if (imTextTitleBar != null) {
            return imTextTitleBar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UU8 initialState() {
        return new C0UU8("");
    }

    public final void setTitleBar(ImTextTitleBar imTextTitleBar) {
        Intrinsics.checkNotNullParameter(imTextTitleBar, "<set-?>");
        this.titleBar = imTextTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo");
        this.currentSessionInfo = (IMConsultSessionInfo) obj;
    }

    private final void modifyBackGroundColor(ImTextTitleBar imTextTitleBar) {
        Drawable background;
        Drawable drawableMutate;
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZJ) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C1720520ulT.LIZ);
            if (imTextTitleBar != null && (background = imTextTitleBar.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
                if (drawableMutate instanceof GradientDrawable) {
                    ((GradientDrawable) drawableMutate).setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                } else {
                    if (!(drawableMutate instanceof ColorDrawable)) {
                        return;
                    }
                    ((ColorDrawable) drawableMutate).setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        if (ABIMExperienceOptPart1.LJIILJJIL() && !this.currentSessionInfo.getFromHalfScreen()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.dg1).setBackgroundColor(ABIMExperienceOptPart1.LJIILL());
        }
        return viewOnCreateView;
    }

    private final void initTitleBarBG(ImTextTitleBar imTextTitleBar) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (!this.currentSessionInfo.getFromHalfScreen()) {
            if (C1722330uoO.LIZ(Boolean.valueOf(this.currentSessionInfo.getFromHalfScreen()), this.currentSessionInfo.getConversationId())) {
                imTextTitleBar.setBackgroundColor(0);
                return;
            }
            if (C1720520ulT.LIZJ) {
                modifyBackGroundColor(imTextTitleBar);
                return;
            }
            if (ABIMExperienceOptPart1.LJIILJJIL()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ABIMExperienceOptPart1.LJIILL();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imTextTitleBar.getContext(), R.color.BGPrimary);
            }
            imTextTitleBar.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            return;
        }
        modifyBackGroundColor(imTextTitleBar);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.dg1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setTitleBar((ImTextTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        getTitleBar().setTitleLayoutStyle(false);
        getUiState().observe(getLifecycleOwner(), new C1881460yx3(new ALambdaS918S0100000_34(this, 824)));
        getTitleBar().setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0ulo
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.clickLeft();
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                this.LIZ.getLogic().clickRight();
            }
        });
        initTitleBarBG(getTitleBar());
    }
}
