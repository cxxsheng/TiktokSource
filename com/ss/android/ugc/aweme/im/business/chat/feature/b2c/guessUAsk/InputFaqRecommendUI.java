package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk;

import X.AbstractC2279621E4n;
import X.C1713130uZY;
import X.C1754620veT;
import X.C2274308os;
import X.C2279601E4l;
import X.C558270LoE;
import X.C558280LoF;
import X.InterfaceC1728110uxi;
import Y.ACListenerS31S1100000_4;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS231S0100000_49;
import Y.AUListenerS32S0101000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class InputFaqRecommendUI extends PriorityOptionalUI<InputFaqRecommendLogic, C1713130uZY> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public View closeBtn;
    public TextView itemView1;
    public TextView itemView2;
    public TextView itemView3;
    public final InputPanelParams params;
    public final ReadOnlyProperty rootApi$delegate;
    public boolean uiExpModeUpdated;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ac9;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1713130uZY initialState() {
        return new C1713130uZY(0);
    }

    private final long getOppoUid() {
        return C1754620veT.LJ(this.params.LIZ.getConversationId());
    }

    private final int getQuestionCount() {
        return getRequireState().c.size();
    }

    private final ChatRoomRootUIApi getRootApi() {
        return (ChatRoomRootUIApi) this.rootApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1E4l] */
    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public C2279601E4l onCreateAnim() {
        final View myView = getMyView();
        return new AbstractC2279621E4n(myView) { // from class: X.1E4l
            public final String LJFF;

            @Override // X.AbstractC2279621E4n
            public final String LIZJ() {
                return this.LJFF;
            }

            @Override // X.AbstractC2279621E4n
            public final void LJ() {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(this, 14));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1E4q
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation, boolean z) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        IMLog iMLog = IMLog.LIZ;
                        InterfaceC2279671E4s interfaceC2279671E4s = this.a.LJ;
                        if (interfaceC2279671E4s != null) {
                            interfaceC2279671E4s.onShowDone();
                        }
                    }
                });
                this.LIZLLL = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            }

            @Override // X.AbstractC2279621E4n
            public final void LIZLLL() {
                int height = this.LIZ.getHeight();
                if (height <= 0) {
                    this.LIZ.setVisibility(8);
                    InterfaceC2279671E4s interfaceC2279671E4s = this.LJ;
                    if (interfaceC2279671E4s != null) {
                        interfaceC2279671E4s.onHideDone();
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do hide origHeight:");
                sb.append(height);
                IMLog.LIZ(StringBuilderCache.release(sb));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(250L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS32S0101000_49(this, height, 0));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1E4m
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        IMLog iMLog = IMLog.LIZ;
                        this.a.LIZ.setAlpha(0.0f);
                        this.a.LIZ.setTranslationY(0.0f);
                        this.a.LIZ.setVisibility(8);
                        InterfaceC2279671E4s interfaceC2279671E4s2 = this.a.LJ;
                        if (interfaceC2279671E4s2 != null) {
                            interfaceC2279671E4s2.onHideDone();
                        }
                    }
                });
                this.LIZLLL = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(myView, true);
                Intrinsics.checkNotNullParameter(myView, "targetView");
                this.LJFF = "HeightAnim";
            }
        };
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputFaqRecommendUI.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void applyUiMode() {
        int i = getRequireState().b;
        if ((i != 1 && i != 2) || this.uiExpModeUpdated) {
            return;
        }
        this.uiExpModeUpdated = true;
        TextView textView = this.itemView1;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView1");
            textView = null;
        }
        doApplyUiMode(textView, i);
        TextView textView3 = this.itemView2;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView2");
            textView3 = null;
        }
        doApplyUiMode(textView3, i);
        TextView textView4 = this.itemView3;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView3");
        } else {
            textView2 = textView4;
        }
        doApplyUiMode(textView2, i);
    }

    private final void observeChatBgChange() {
        LiveData<C558270LoE> chatBgChange = getRootApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2274308os(new ALambdaS918S0100000_34(this, 124)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public void initView() {
        getMyView().setBackgroundColor(C558280LoF.LIZIZ());
        this.closeBtn = findViewById(R.id.iv_close);
        this.itemView1 = (TextView) findViewById(R.id._2ik_res_0x7f0ab964);
        this.itemView2 = (TextView) findViewById(R.id._2il_res_0x7f0ab965);
        this.itemView3 = (TextView) findViewById(R.id._2im_res_0x7f0ab966);
        View view = this.closeBtn;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 308));
        observeChatBgChange();
    }

    @Override // com.ss.android.ugc.aweme.im.rips.priority.PriorityOptionalUI
    public void onShow() {
        List<String> list = getRequireState().c;
        TextView textView = this.itemView1;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView1");
            textView = null;
        }
        bindItem(textView, (String) CollectionsKt___CollectionsKt.getOrNull(list, 0));
        TextView textView3 = this.itemView2;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView2");
            textView3 = null;
        }
        bindItem(textView3, (String) CollectionsKt___CollectionsKt.getOrNull(list, 1));
        TextView textView4 = this.itemView3;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemView3");
        } else {
            textView2 = textView4;
        }
        bindItem(textView2, (String) CollectionsKt___CollectionsKt.getOrNull(list, 2));
        applyUiMode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputFaqRecommendUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.params = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.rootApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindItem(TextView textView, String str) {
        if (str != null && str.length() != 0) {
            textView.setMaxWidth(ScreenUtils.getScreenWidth(textView.getContext()) - UnitExtKt.getDp2px(32.0f));
            textView.setVisibility(0);
            textView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS31S1100000_4(this, str, 6));
            ((InputFaqRecommendLogic) getLogic()).mobShow(str);
            return;
        }
        textView.setVisibility(8);
    }

    private final void doApplyUiMode(TextView textView, int i) {
        if (i != 1) {
            if (i == 2) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.TextPrimary));
                textView.setBackgroundResource(0);
                int iDp2px = UnitUtils.dp2px(8.0d);
                textView.setPadding(iDp2px, textView.getPaddingTop(), iDp2px, textView.getPaddingBottom());
                return;
            }
            return;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.TextPrimary));
    }
}
