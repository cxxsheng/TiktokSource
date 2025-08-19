package com.ss.android.ugc.aweme.feed.ui.masklayer2.layout;

import X.C0XNL;
import X.C1083260eBd;
import X.InterfaceC1082820eAv;
import X.InterfaceC1083040eBH;
import X.InterfaceC1861020yQ5;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMContactDescItemLayout extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final RemoteImageView c;
    public final View d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public IMContact i;
    public InterfaceC1082820eAv j;
    public final View k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1861020yQ5 f10113m;
    public final CircleProgressView n;
    public ValueAnimator o;
    public final TextView p;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d08a1;
    }

    public final void setEnterfrom(String enterfrom) {
        Intrinsics.checkNotNullParameter(enterfrom, "enterfrom");
    }

    public final void setOnTargetViewClickListener(InterfaceC1083040eBH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void setOptionAction(OptionAction optionAction) {
    }

    public final void setReceiveClick(boolean z) {
    }

    public final boolean getMNeedSetPadding() {
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void LIZJ() {
        RemoteImageView remoteImageView = this.c;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        CircleProgressView circleProgressView = this.n;
        if (circleProgressView != null) {
            circleProgressView.setVisibility(8);
        }
    }

    public final void LIZIZ() {
        IMContact iMContact = this.i;
        if (iMContact != null) {
            TextView textView = this.a;
            if (textView != null) {
                Lazy lazy = IMSecurityUtils.LIZ;
                textView.setText(IMSecurityUtils.LIZ(iMContact));
                setClickable(false);
            }
            RemoteImageView remoteImageView = this.c;
            if (remoteImageView != null) {
                remoteImageView.setClickable(false);
            }
            setClickable(false);
            TextView textView2 = this.a;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, null);
            }
            RemoteImageView remoteImageView2 = this.c;
            if (remoteImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, null);
            }
        }
    }

    public final void LIZ() {
        InterfaceC1082820eAv interfaceC1082820eAv;
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
        if (this.j == null) {
            IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
            if (userActiveStatusService != null) {
                activeStatusViewHolderHolderLJ = userActiveStatusService.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4l4_res_0x7f0ac68f), UserActiveFetchScene.LONG_PRESS_PULL, getContext());
            } else {
                activeStatusViewHolderHolderLJ = null;
            }
            this.j = activeStatusViewHolderHolderLJ;
        }
        IMContact iMContact = this.i;
        if (iMContact instanceof IMUser) {
            InterfaceC1082820eAv interfaceC1082820eAv2 = this.j;
            if (interfaceC1082820eAv2 != null) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                interfaceC1082820eAv2.LIZIZ(iMContact.getSecUid(), 0, null);
                return;
            }
            return;
        }
        if (!(iMContact instanceof IMConversation) || (interfaceC1082820eAv = this.j) == null) {
            return;
        }
        Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
        interfaceC1082820eAv.LIZIZ(((IMConversation) iMContact).getConversationId(), 1, null);
    }

    public final void setMNeedSetPadding(boolean z) {
        this.l = z;
    }

    public final void LIZLLL(C1083260eBd v2) {
        Intrinsics.checkNotNullParameter(v2, "v2");
        LIZJ();
        UrlModel urlModel = v2.LIZ;
        if (urlModel != null) {
            FrescoHelper.LJIIJJI(urlModel, this.c);
        } else {
            RemoteImageView remoteImageView = this.c;
            if (remoteImageView != null) {
                remoteImageView.setActualImageResource(v2.LIZLLL);
            }
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(v2.LIZIZ);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        LIZ();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.IMContactDescItemLayout", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_IMContactDescItemLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        LIZJ();
        RemoteImageView remoteImageView = this.c;
        if (remoteImageView != null) {
            IMProxy.get().getGroupService().LJJJJIZL(remoteImageView, contact);
        }
        FrescoHelper.LJIIJJI(contact.getDisplayAvatar(), this.c);
        StringBuilder sb = new StringBuilder();
        Lazy lazy = IMSecurityUtils.LIZ;
        sb.append(IMSecurityUtils.LIZ(contact));
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(sb);
        }
        this.i = contact;
        LIZ();
        if (IMProxy.get().getContactSelectPanelService().LIZIZ()) {
            if (contact instanceof IMConversation) {
                IMConversation iMConversation = (IMConversation) contact;
                if (iMConversation.getConversationMemberCount() > 0 && iMConversation.isGroupChat()) {
                    TextView textView2 = this.p;
                    if (textView2 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('(');
                        sb2.append(iMConversation.getConversationMemberCount());
                        sb2.append(')');
                        textView2.setText(StringBuilderCache.release(sb2));
                    }
                    TextView textView3 = this.p;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                        return;
                    }
                    return;
                }
            }
            TextView textView4 = this.p;
            if (textView4 == null) {
                return;
            }
            textView4.setVisibility(8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.l) {
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 10.0f);
            setPadding(iDip2Px, iDip2Px2, 0, iDip2Px2);
        } else {
            setPadding(0, 0, 0, 0);
        }
        super.onMeasure(i, i2);
    }

    public IMContactDescItemLayout(Context context, AttributeSet attributeSet) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        TextView textView2;
        super(context, attributeSet);
        this.l = true;
        View.inflate(getContext(), getLayoutId(), this);
        this.n = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dl5);
        setGravity(16);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dfx);
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k5e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k45);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.k47);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) {
            textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            textView = null;
        }
        this.e = textView;
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xjp);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dfq);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.k48);
        } else {
            textView2 = null;
        }
        this.g = textView2;
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.k49) : null;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 10.0f);
        setPadding(iDip2Px, iDip2Px2, 0, iDip2Px2);
    }
}
