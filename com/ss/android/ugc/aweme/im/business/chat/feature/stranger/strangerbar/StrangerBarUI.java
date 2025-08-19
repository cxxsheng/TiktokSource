package com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar;

import X.C1435805cv;
import X.C1718950uiw;
import X.C1719030uj4;
import X.C1720150uks;
import X.C1723450uqC;
import X.C1727090uw4;
import X.C1729700v0H;
import X.C514660K0f;
import X.InterfaceC1728110uxi;
import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.AbTestStrangerBarExp;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.CoverOffsetServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerDisturbSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class StrangerBarUI extends RipsUI<StrangerBarLogic, C1720150uks> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public TextView blackView;
    public View.OnClickListener clickListener;
    public TextView confirmView;
    public final Conversation conversation;
    public final ReadOnlyProperty coverOffsetServiceLogic$delegate;
    public View inputLayoutMask;
    public boolean isReject;
    public final SessionInfo mSessionInfo;
    public TextView rejectView;
    public final boolean showStrangerBar;
    public TextView titleTv;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ada;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void obtainClickHandle() {
        if (this.clickListener == null) {
            this.clickListener = new ACListenerS71S0100000_34(this, 21);
        }
    }

    public final CoverOffsetServiceLogic getCoverOffsetServiceLogic() {
        return (CoverOffsetServiceLogic) this.coverOffsetServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StrangerBarUI.class, "coverOffsetServiceLogic", "getCoverOffsetServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/CoverOffsetServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C1720150uks initialState() {
        boolean zIsBlock;
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        boolean z = this.showStrangerBar;
        SessionInfo sessionInfo = this.mSessionInfo;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            zIsBlock = fromUser.isBlock();
        } else {
            zIsBlock = false;
        }
        return new C1720150uks(z, zIsBlock);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720150uks provideInitialState() {
        boolean zIsBlock;
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        boolean z = this.showStrangerBar;
        SessionInfo sessionInfo = this.mSessionInfo;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            zIsBlock = fromUser.isBlock();
        } else {
            zIsBlock = false;
        }
        return new C1720150uks(z, zIsBlock);
    }

    private final void initListener() {
        obtainClickHandle();
        TextView textView = this.blackView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blackView");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.clickListener);
        TextView textView3 = this.confirmView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmView");
            textView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this.clickListener);
        TextView textView4 = this.rejectView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rejectView");
        } else {
            textView2 = textView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this.clickListener);
    }

    private final void setAccessibilityDelegate() {
        TextView textView = this.blackView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blackView");
            textView = null;
        }
        if (textView.getText() != null) {
            TextView textView3 = this.blackView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("blackView");
                textView3 = null;
            }
            TextView textView4 = this.blackView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("blackView");
                textView4 = null;
            }
            C1435805cv.LIZJ(textView3, textView4.getText().toString());
        }
        TextView textView5 = this.confirmView;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmView");
            textView5 = null;
        }
        if (textView5.getText() != null) {
            TextView textView6 = this.confirmView;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmView");
                textView6 = null;
            }
            TextView textView7 = this.confirmView;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmView");
                textView7 = null;
            }
            C1435805cv.LIZJ(textView6, textView7.getText().toString());
        }
        TextView textView8 = this.rejectView;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rejectView");
            textView8 = null;
        }
        if (textView8.getText() != null) {
            TextView textView9 = this.rejectView;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rejectView");
                textView9 = null;
            }
            TextView textView10 = this.rejectView;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rejectView");
            } else {
                textView2 = textView10;
            }
            C1435805cv.LIZJ(textView9, textView2.getText().toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrangerBarUI(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.mSessionInfo = sessionInfo;
        this.coverOffsetServiceLogic$delegate = getInjectionAware().LJI(this, CoverOffsetServiceLogic.class, null);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.conversation = conversationLJII;
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        boolean z = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.showStrangerBar = zBooleanValue;
        if (!C1727090uw4.LIZ(conversationLJII) && C1719030uj4.LIZIZ(conversationLJII, sessionInfo) && Intrinsics.areEqual(((C1718950uiw) AbTestStrangerBarExp.LIZIZ.getValue()).LIZJ(), Boolean.TRUE)) {
            z = true;
        }
        this.isReject = z;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        SingleSessionInfo singleSessionInfo;
        int i;
        String str;
        SingleSessionInfo singleSessionInfo2;
        String strLJJ;
        IMUser fromUser;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.b0e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.blackView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.c_b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.confirmView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.vu5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.rejectView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.y_6_res_0x7f0aa4a3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.titleTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.k_n_res_0x7f0a4c4c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.inputLayoutMask = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        TextView textView = this.blackView;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blackView");
            textView = null;
        }
        SessionInfo sessionInfo = this.mSessionInfo;
        if (sessionInfo instanceof SingleSessionInfo) {
            singleSessionInfo = (SingleSessionInfo) sessionInfo;
        } else {
            singleSessionInfo = null;
        }
        if (singleSessionInfo != null && (fromUser = singleSessionInfo.getFromUser()) != null && fromUser.isBlock()) {
            i = R.string.__res_0x7f114c55;
        } else {
            i = R.string.__res_0x7f113bbf;
        }
        textView.setText(i);
        TextView textView2 = this.confirmView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmView");
            textView2 = null;
        }
        String strLIZ = StrangerDisturbSetting.LIZ().LIZ();
        if (strLIZ == null) {
            strLIZ = "确认";
        }
        textView2.setText(strLIZ);
        TextView textView3 = this.rejectView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rejectView");
            textView3 = null;
        }
        if (this.isReject) {
            str = "拒绝";
        } else {
            str = "删除";
        }
        textView3.setText(str);
        SessionInfo sessionInfo2 = this.mSessionInfo;
        if ((sessionInfo2 instanceof SingleSessionInfo) && (singleSessionInfo2 = (SingleSessionInfo) sessionInfo2) != null) {
            TextView textView4 = this.titleTv;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                textView4 = null;
            }
            IMUser fromUser2 = singleSessionInfo2.getFromUser();
            if (fromUser2 == null || (strLJJ = C1729700v0H.LJJ(fromUser2)) == null) {
                strLJJ = "此用户";
            }
            textView4.setText(strLJJ);
        }
        if (this.showStrangerBar) {
            viewOnCreateView.setVisibility(0);
        } else {
            viewOnCreateView.setVisibility(8);
        }
        View view2 = this.inputLayoutMask;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputLayoutMask");
        } else {
            view = view2;
        }
        view.setClickable(true);
        return viewOnCreateView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        MutableLiveData<Integer> mutableLiveData;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        MutableLiveData<Integer> mutableLiveData2;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initListener();
        setAccessibilityDelegate();
        if (this.showStrangerBar) {
            CoverOffsetServiceLogic coverOffsetServiceLogic = getCoverOffsetServiceLogic();
            if (coverOffsetServiceLogic != null && (mutableLiveData2 = coverOffsetServiceLogic.d) != null) {
                Context context = myView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mutableLiveData2.setValue(Integer.valueOf(ZoomUtils.LJI(context, 70)));
            }
        } else {
            CoverOffsetServiceLogic coverOffsetServiceLogic2 = getCoverOffsetServiceLogic();
            if (coverOffsetServiceLogic2 != null && (mutableLiveData = coverOffsetServiceLogic2.d) != null) {
                mutableLiveData.setValue(0);
            }
        }
        TextView textView = null;
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1720150uks) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514660K0f(new ALambdaS507S0200000_34(myView, this, 47)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1720150uks) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514660K0f(new ALambdaS918S0100000_34(this, 438)));
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            myView.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
            View view = this.inputLayoutMask;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputLayoutMask");
                view = null;
            }
            Drawable background = view.getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.BGCard));
                View view2 = this.inputLayoutMask;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputLayoutMask");
                    view2 = null;
                }
                view2.setBackground(gradientDrawable);
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 8));
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.BGInput));
            TextView textView2 = this.blackView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("blackView");
                textView2 = null;
            }
            textView2.setBackground(gradientDrawable2);
            TextView textView3 = this.confirmView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmView");
                textView3 = null;
            }
            textView3.setBackground(gradientDrawable2);
            TextView textView4 = this.rejectView;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rejectView");
            } else {
                textView = textView4;
            }
            textView.setBackground(gradientDrawable2);
        }
    }
}
