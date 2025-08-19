package com.ss.android.ugc.aweme.feed.ui.masklayer2.layout;

import X.AbstractC1083370eBo;
import X.C0XNL;
import X.C1083310eBi;
import X.C1362860lSb;
import X.C15NY;
import X.C1754620veT;
import X.C1849310y7C;
import X.C20553215Nv;
import X.InterfaceC1083010eBE;
import X.InterfaceC1083350eBm;
import X.InterfaceC1092660eQn;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class IMContactLayout extends FrameLayout implements InterfaceC1092660eQn {
    public InterfaceC1083350eBm a;
    public boolean b;
    public Rect c;
    public IMContactDescItemLayout d;
    public OptionAction e;
    public final DmtTextView f;
    public View g;
    public final DmtToast h;
    public View i;
    public View j;
    public AbsRecallableMessageButton k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10114m;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d08a3;
    }

    public final View getMArrow() {
        return this.i;
    }

    public final View getMButtonArea() {
        return this.j;
    }

    public final IMContactDescItemLayout getMDescLayout() {
        return this.d;
    }

    public final String getMEnterFrom() {
        return this.l;
    }

    public final AbsRecallableMessageButton getMMessageButton() {
        return this.k;
    }

    public final OptionAction getMOptionAction() {
        return this.e;
    }

    public final View getMRootView() {
        return this.g;
    }

    public final DmtToast getMToast() {
        return this.h;
    }

    public final String getShareBtnText() {
        return this.f10114m;
    }

    public final void LIZJ() {
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k45);
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            if (context != null) {
                UIUtils.expandClickRegion(frameLayout, 0, -((int) UIUtils.dip2Px(context, 6.0f)), 0, (int) UIUtils.dip2Px(context, 6.0f));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS37S0200000_24(frameLayout, this, 43));
            C1362860lSb.LIZIZ(0.75f, frameLayout);
        }
    }

    public final void LIZIZ() {
        Rect rect;
        IMConversation iMConversation;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.b || (rect = this.c) == null) {
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        if (rect.contains(iArr[0], iArr[1])) {
            this.b = true;
            IMContactDescItemLayout iMContactDescItemLayout = this.d;
            IMContact iMContact = iMContactDescItemLayout.i;
            String conversationId = null;
            if (iMContact instanceof IMUser) {
                IMUser iMUser = (IMUser) iMContact;
                if (iMUser != null) {
                    conversationId = iMUser.getUid();
                }
                conversationId = C1754620veT.LIZJ(conversationId);
            } else if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null) {
                conversationId = iMConversation.getConversationId();
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = iMContactDescItemLayout.f10113m;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(8);
            }
            TextView textView = iMContactDescItemLayout.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (conversationId != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(iMContactDescItemLayout, R.id.y_m)) != null) {
                if (iMContactDescItemLayout.f10113m == null) {
                    iMContactDescItemLayout.f10113m = C20553215Nv.LIZIZ.LJIILLIIL();
                }
                StreakUIConfigParams.Companion.getClass();
                C1849310y7C c1849310y7C = new C1849310y7C();
                c1849310y7C.LIZ.setIconWidth(15);
                c1849310y7C.LIZ.setIconHeight(20);
                c1849310y7C.LIZ.setIcon2TextMargin(2);
                c1849310y7C.LIZ.setTextSizeSp(15);
                C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, conversationId, "edit_page_share", false, c1849310y7C.LIZ, 32);
                TextView textView2 = iMContactDescItemLayout.b;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                InterfaceC1861020yQ5 interfaceC1861020yQ52 = iMContactDescItemLayout.f10113m;
                if (interfaceC1861020yQ52 != null) {
                    interfaceC1861020yQ52.setViewVisibility(0);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                InterfaceC1861020yQ5 interfaceC1861020yQ53 = iMContactDescItemLayout.f10113m;
                if (interfaceC1861020yQ53 != null) {
                    interfaceC1861020yQ53.LIZ(c15ny);
                }
            }
            InterfaceC1083350eBm interfaceC1083350eBm = this.a;
            if (interfaceC1083350eBm != null) {
                interfaceC1083350eBm.onShown();
            }
        }
    }

    @Override // X.InterfaceC1092660eQn
    public void setBackgroundRes(int i) {
        super.setBackgroundResource(i);
    }

    public final void setMArrow(View view) {
        this.i = view;
    }

    public final void setMButtonArea(View view) {
        this.j = view;
    }

    public final void setMMessageButton(AbsRecallableMessageButton absRecallableMessageButton) {
        this.k = absRecallableMessageButton;
    }

    public final void setMOptionAction(OptionAction optionAction) {
        this.e = optionAction;
    }

    public final void setMRootView(View view) {
        this.g = view;
    }

    public final void setShareBtnText(String str) {
        this.f10114m = str;
    }

    public void LIZ(AbstractC1083370eBo item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC1092660eQn
    public void setCellOnPressBackgroundRes(int i) {
        AbsRecallableMessageButton absRecallableMessageButton = this.k;
        if (absRecallableMessageButton != null) {
            absRecallableMessageButton.setCellOnPressBackgroundRes(i);
        }
    }

    public void setEnterfrom(String enterfrom) {
        Intrinsics.checkNotNullParameter(enterfrom, "enterfrom");
        this.l = enterfrom;
    }

    public final void setMDescLayout(IMContactDescItemLayout iMContactDescItemLayout) {
        Intrinsics.checkNotNullParameter(iMContactDescItemLayout, "<set-?>");
        this.d = iMContactDescItemLayout;
    }

    public final void setMEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.l = str;
    }

    public void setReceiveClick(boolean z) {
        IMContactDescItemLayout iMContactDescItemLayout = this.d;
        if (iMContactDescItemLayout != null) {
            iMContactDescItemLayout.setReceiveClick(z);
        }
    }

    public final void setOnSendMessageTargetListener(InterfaceC1083010eBE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AbsRecallableMessageButton absRecallableMessageButton = this.k;
        if (absRecallableMessageButton != null) {
            absRecallableMessageButton.setOnSendMessageTargetListener(listener);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.IMContactLayout", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_IMContactLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMContactLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f111c5f);
        this.l = "";
        this.g = View.inflate(getContext(), getLayoutId(), this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fwl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (IMContactDescItemLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k47);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k5e);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k45);
        LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0eBk
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LIZIZ();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0eBl
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.LIZIZ();
            }
        });
    }

    public final void LIZLLL(C1083310eBi item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.e = item.b;
        this.d.setEnterfrom(this.l);
        this.d.setOptionAction(this.e);
        this.d.LJ(item.a);
        AbsRecallableMessageButton absRecallableMessageButton = this.k;
        if (absRecallableMessageButton != null) {
            absRecallableMessageButton.setContact(item.a);
            absRecallableMessageButton.a = item;
        }
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null) {
            String str = this.f10114m;
            if (str != null) {
                dmtTextView.setText(str);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) dmtTextView.getText());
            sb.append(" 按钮");
            dmtTextView.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMContactLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f111c5f);
        this.l = "";
        this.g = View.inflate(getContext(), getLayoutId(), this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fwl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (IMContactDescItemLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k47);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k5e);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k45);
        LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0eBk
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LIZIZ();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0eBl
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.LIZIZ();
            }
        });
    }
}
