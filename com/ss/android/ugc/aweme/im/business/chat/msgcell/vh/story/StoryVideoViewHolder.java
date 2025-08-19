package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story;

import X.AbstractC1714740uc9;
import X.C0FEA;
import X.C0MGX;
import X.C0MLJ;
import X.C0MT1;
import X.C0MYI;
import X.C0MZA;
import X.C0MZC;
import X.C0MZV;
import X.C0MZW;
import X.C1702090uHk;
import X.C1729600v07;
import X.C1738940vFB;
import X.C1746200vQt;
import X.C1754270vdu;
import X.C1866710yZG;
import X.C2171008Vt;
import X.C405980FpB;
import X.C574620MYv;
import X.C574650MYy;
import X.C575070MaE;
import X.C575410Mam;
import X.C577040MdP;
import X.C580980Mjl;
import X.InterfaceC1702120uHn;
import X.InterfaceC1702790uIs;
import X.InterfaceC1709500uTh;
import X.InterfaceC2170908Vs;
import X.ViewOnAttachStateChangeListenerC579660Mhd;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.StoryVideoReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressTextView;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryVideoViewHolder extends BasicViewHolder<C574650MYy> {
    public final String M4;
    public FrameLayout N4;
    public SmartImageView O4;
    public ImageView P4;
    public ImageView Q4;
    public CircleProgressTextView R4;
    public View S4;
    public String T4;
    public Map<String, String> U4;
    public final Lazy V4;
    public final AdapterController<Message> W4;
    public ViewOnAttachStateChangeListenerC579660Mhd X4;
    public TextView Y4;
    public View Z4;
    public FrameLayout a5;
    public C0MZV b5;
    public WaitCollShootView c5;
    public final AbstractC1714740uc9 d5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean I3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C1702090uHk O2() {
        return new C0MT1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J3() {
        if (this.n4 != null && !this.g2) {
            return true;
        }
        return false;
    }

    public final SmartImageView q4() {
        SmartImageView smartImageView = this.O4;
        if (smartImageView != null) {
            return smartImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mStoryCoverImage");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        if (super.K2() && !C1729600v07.LJJIIZI(Z2(), this.C1)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        Message message;
        super.unbind();
        ViewOnAttachStateChangeListenerC579660Mhd viewOnAttachStateChangeListenerC579660Mhd = this.X4;
        if (viewOnAttachStateChangeListenerC579660Mhd != null && (message = viewOnAttachStateChangeListenerC579660Mhd.a) != null) {
            VideoMsgSender.LJFF.LJIIIIZZ(message);
        }
    }

    public final void u4() {
        ViewGroup.LayoutParams layoutParams;
        TextView textView = this.Y4;
        if (textView != null && (layoutParams = textView.getLayoutParams()) != null) {
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                if (this.g2) {
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.rightToRight = 0;
                    layoutParams2.leftToLeft = -1;
                } else {
                    ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams3.leftToLeft = 0;
                    layoutParams3.rightToRight = -1;
                }
            }
        } else {
            layoutParams = null;
        }
        TextView textView2 = this.Y4;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        C0MZC c0mzc;
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        super.onAttachedToWindow();
        if (this.C1 != null) {
            t4("chat_video_share_show");
        }
        synchronized (C0MZC.LIZIZ) {
            if (C0MZC.LIZJ == null) {
                C0MZC.LIZJ = new C0MZC();
            }
            c0mzc = C0MZC.LIZJ;
            Intrinsics.checkNotNull(c0mzc);
        }
        Context context = q4().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c0mzc.LIZ(context);
        Context context2 = this.itemView.getContext();
        if (context2 != null && (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context2, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) != null) {
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            absSingleServiceCombineLogic.onStrangerViewHolderAttach(context3, Z2(), this.g2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r3() {
        ImageView imageView;
        DmtTextView dmtTextView;
        if (j3() == null) {
            C1702090uHk c1702090uHkL3 = l3();
            Intrinsics.checkNotNull(c1702090uHkL3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.StorySendStatusManager");
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            CircleProgressTextView uploadProgressView = this.R4;
            CircleProgressView circleProgressView = null;
            if (uploadProgressView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadProgressView");
                uploadProgressView = null;
            }
            ImageView mStoryPlayableImage = this.P4;
            if (mStoryPlayableImage == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStoryPlayableImage");
                mStoryPlayableImage = null;
            }
            c1702090uHkL3.getClass();
            Intrinsics.checkNotNullParameter(uploadProgressView, "uploadProgressView");
            Intrinsics.checkNotNullParameter(mStoryPlayableImage, "mStoryPlayableImage");
            if (c1702090uHkL3.LIZJ == null) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4r3_res_0x7f0ac77f);
                if (viewStub != null) {
                    viewStub.inflate();
                }
                c1702090uHkL3.LIZJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.prd);
            }
            LinearLayout linearLayout = c1702090uHkL3.LIZJ;
            if (linearLayout != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.y05);
            } else {
                imageView = null;
            }
            c1702090uHkL3.LIZIZ = imageView;
            LinearLayout linearLayout2 = c1702090uHkL3.LIZJ;
            if (linearLayout2 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.y1k);
            } else {
                dmtTextView = null;
            }
            c1702090uHkL3.LIZLLL = dmtTextView;
            LinearLayout linearLayout3 = c1702090uHkL3.LIZJ;
            if (linearLayout3 != null) {
                circleProgressView = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.nh__res_0x7f0a5ac6);
            }
            ViewOnAttachStateChangeListenerC579660Mhd viewOnAttachStateChangeListenerC579660Mhd = new ViewOnAttachStateChangeListenerC579660Mhd(mStoryPlayableImage, c1702090uHkL3.LIZIZ, c1702090uHkL3.LIZLLL, circleProgressView);
            this.X4 = viewOnAttachStateChangeListenerC579660Mhd;
            viewOnAttachStateChangeListenerC579660Mhd.i = l3();
            return;
        }
        InterfaceC1702120uHn interfaceC1702120uHnJ3 = j3();
        if (interfaceC1702120uHnJ3 == null) {
            return;
        }
        interfaceC1702120uHnJ3.LIZJ(this, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        super.s3();
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sdh), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nmc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.Q4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view = this.y;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oif);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.N4 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nl__res_0x7f0a5b6a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.P4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nl7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            Intrinsics.checkNotNullParameter(smartImageView, "<set-?>");
            this.O4 = smartImageView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oif);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            this.N4 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ns7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
            this.R4 = (CircleProgressTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
            this.Y4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qs__res_0x7f0a6f5d);
            View view2 = this.y;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4kr_res_0x7f0ac65a);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.Z4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view3 = this.y;
            if (view3 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.content_layout);
            } else {
                frameLayout = null;
            }
            this.a5 = frameLayout;
            View view4 = this.y;
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.x66);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.S4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View view5 = this.y;
            if (view5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.k_b);
            }
            this.c5 = new WaitCollShootView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            r4(this.y);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oif);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.N4 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nl__res_0x7f0a5b6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.P4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nl7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        SmartImageView smartImageView2 = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        Intrinsics.checkNotNullParameter(smartImageView2, "<set-?>");
        this.O4 = smartImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oif);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.N4 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ns7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.R4 = (CircleProgressTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        this.Y4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qs__res_0x7f0a6f5d);
        this.Z4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4kr_res_0x7f0ac65a);
        this.a5 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
        View view6 = this.itemView;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.x66);
        }
        this.S4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.c5 = new WaitCollShootView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_b));
        r4(this.itemView);
    }

    public final void r4(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rma);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.b5 = new C0MZV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 644));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryVideoViewHolder(View itemView) {
        String str;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (!this.g2) {
            str = "IMVideoRecv";
        } else {
            str = "IMVideoSend";
        }
        this.M4 = str;
        this.T4 = "";
        this.V4 = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(216));
        this.d5 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.W4 = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        InjectionViewModelKt.LIZIZ(context2, "recycler_view");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        if (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZIZ(r7) != false) goto L17;
     */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n4(com.bytedance.im.core.model.Message r7) {
        /*
            r6 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.isWallpaperFinalSet()
            if (r0 == 0) goto L24
            com.bytedance.im.core.model.Message r0 = r6.Z2()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper.LJII(r0)
            if (r0 == 0) goto L24
            android.view.View r0 = r6.v
            if (r0 == 0) goto L1c
            X.C1707880uR5.LIZLLL(r0)
        L1c:
            android.view.View r0 = r6.Z4
            if (r0 == 0) goto L23
            X.C1707880uR5.LJFF(r0)
        L23:
            return
        L24:
            X.0McC r0 = r6.T1
            if (r0 == 0) goto L3c
            boolean r1 = r0.LJIIIIZZ
            r0 = 1
            if (r1 != r0) goto L3c
        L2d:
            android.view.View r0 = r6.v
            if (r0 == 0) goto L34
            X.C1707880uR5.LIZLLL(r0)
        L34:
            android.view.View r0 = r6.Z4
            if (r0 == 0) goto L23
            X.C1707880uR5.LJFF(r0)
            return
        L3c:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.SireVideoWallperViewColorFixSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper.LIZIZ(r7)
            if (r0 == 0) goto L56
            goto L2d
        L56:
            boolean r0 = X.C0MZA.LIZ()
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r6.C1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent
            r5 = 0
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent) r1
            if (r1 == 0) goto L8b
            long r3 = r1.getCreateTimeStampLong()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L8b
            android.view.View r0 = r6.v
            if (r0 == 0) goto L78
            X.C1707880uR5.LIZLLL(r0)
        L78:
            android.view.View r0 = r6.Z4
            if (r0 == 0) goto L7f
            X.C1707880uR5.LJFF(r0)
        L7f:
            android.widget.TextView r1 = r6.Y4
            boolean r0 = X.C1722330uoO.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            X.C1722330uoO.LJII(r1, r0, r5)
            return
        L8b:
            android.view.View r0 = r6.Z4
            if (r0 == 0) goto L92
            X.C1707880uR5.LIZLLL(r0)
        L92:
            super.n4(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoViewHolder.n4(com.bytedance.im.core.model.Message):void");
    }

    public final void o4(boolean z) {
        long createTimeStampLong;
        ViewGroup.LayoutParams layoutParams;
        StoryVideoContent storyVideoContent;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof StoryVideoContent) && (storyVideoContent = (StoryVideoContent) baseContent) != null) {
            createTimeStampLong = storyVideoContent.getCreateTimeStampLong();
        } else {
            createTimeStampLong = -1;
        }
        int iLJII = 0;
        if (LightCameraInteractiveHelper.LJII(Z2())) {
            TextView textView = this.Y4;
            if (textView != null) {
                textView.setVisibility(0);
            }
            u4();
            if (z) {
                TextView textView2 = this.Y4;
                if (textView2 != null) {
                    textView2.setText(C0FEA.LIZ(R.string.__res_0x7f11439b));
                }
            } else {
                TextView textView3 = this.Y4;
                if (textView3 != null) {
                    textView3.setText(C0FEA.LIZ(R.string.__res_0x7f11439a));
                }
            }
            iLJII = DuxUnitExtensionKt.LJII(4.0f);
            m4(this.Y4, null);
        } else if (C0MZA.LIZ() && createTimeStampLong > 0) {
            TextView textView4 = this.Y4;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            u4();
            TextView textView5 = this.Y4;
            if (textView5 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0FEA.LIZ(R.string.__res_0x7f11443b));
                sb.append(C0FEA.LIZIZ(R.string.__res_0x7f114d31, TimeUtils.getOnlyYear(createTimeStampLong * 1000)));
                textView5.setText(StringBuilderCache.release(sb));
            }
            iLJII = DuxUnitExtensionKt.LJII(4.0f);
            m4(this.Y4, null);
        } else {
            TextView textView6 = this.Y4;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        }
        FrameLayout frameLayout = this.a5;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null && (layoutParams instanceof ConstraintLayout.LayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iLJII;
            FrameLayout frameLayout2 = this.a5;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
        }
    }

    public final void t4(String eventName) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String str4 = "";
        if (Intrinsics.areEqual(this.T4, "")) {
            String strM3 = m3();
            if (strM3 != null) {
                str4 = strM3;
            }
            this.T4 = str4;
        }
        Map<String, String> map = null;
        if (this.U4 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.U4 = linkedHashMap;
            linkedHashMap.put("to_user_id", this.T4);
            Map<String, String> map2 = this.U4;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logParam");
                map2 = null;
            }
            if (x3(Z2())) {
                str3 = "group";
            } else {
                str3 = "private";
            }
            map2.put("chat_type", str3);
            Map<String, String> map3 = this.U4;
            if (map3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logParam");
                map3 = null;
            }
            map3.put("conversation_id", Z2().getConversationId());
        }
        Map<String, String> map4 = this.U4;
        if (map4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logParam");
            map4 = null;
        }
        BaseContent baseContent = this.C1;
        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent");
        if (((StoryVideoContent) baseContent).getFromGallery() == 1) {
            str = "upload";
        } else {
            str = "shoot";
        }
        map4.put("video_source", str);
        Map<String, String> map5 = this.U4;
        if (map5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logParam");
            map5 = null;
        }
        map5.put("server_message_id", String.valueOf(Z2().getMsgId()));
        BaseContent baseContent2 = this.C1;
        Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent");
        String itemId = ((StoryVideoContent) baseContent2).getItemId();
        if (itemId != null) {
            Map<String, String> map6 = this.U4;
            if (map6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logParam");
                map6 = null;
            }
            map6.put("group_id", itemId);
        }
        Map<String, String> map7 = this.U4;
        if (map7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logParam");
        } else {
            map = map7;
        }
        boolean z = this.g2;
        HashMap map8 = new HashMap(map);
        if (z) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        map8.put("user_role", str2);
        C1866710yZG.LJFF(eventName, map8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702310uI6
    public final InterfaceC2170908Vs C(Message message, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new StoryVideoReadSendStatusController(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.C0MT0
    public final C0MYI LLJ(BasicViewHolder<?> vh, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new UploadReadSendStatusUI(vh, stateContext);
    }

    public final void p4(View view, boolean z) {
        String strLIZ = C0MZW.LIZ(this.C1, z);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1738940vFB.LIZ.LIZ(strLIZ, context, Z2(), this.n4, this.C1, null, "sticker_shoot");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean z = true;
        if (!C574620MYv.LIZJ(message, true) || CommonExtKt.LJJJLL(message) || !C580980Mjl.LIZ(Z2(), baseContent)) {
            z = false;
        }
        final Context context = this.itemView.getContext();
        final boolean z2 = this.u2;
        return new C575070MaE(baseContent, z, this, context, z2) { // from class: X.0MSH
            public final /* synthetic */ boolean LJIIJ;
            public final /* synthetic */ StoryVideoViewHolder LJIIJJI;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIJ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                if (this.LJIIJ) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (this.LJIIJ && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (this.LJIIJ && super.LJIL()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (this.LJIIJ && this.LJIIIZ.getMsgStatus() != 3) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                Context context2;
                AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
                if (!this.LJIIJ || (context2 = this.LJIIJJI.itemView.getContext()) == null || (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context2, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) == null) {
                    return false;
                }
                Context context3 = this.LJIIJJI.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                if (!Intrinsics.areEqual(absSingleServiceCombineLogic.shouldMenuShowReport(context3, this.LJIIJJI.g2), Boolean.TRUE)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent, z2);
                this.LJIIJ = z;
                this.LJIIJJI = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // X.AbstractC577610MeK
    public final void j2(InterfaceC1702790uIs item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.j2(item, i, payloads);
        o4(true);
    }

    @Override // X.AbstractC577610MeK
    public final void i2(InterfaceC1702790uIs item, int i, List payloads) {
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(item, i, payloads);
        Context context = this.itemView.getContext();
        if (context != null && (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Boolean boolShowReportWarningIfShould = absSingleServiceCombineLogic.showReportWarningIfShould(context2, Z2(), null);
            if (boolShowReportWarningIfShould != null && boolShowReportWarningIfShould.booleanValue() && !CommonExtKt.LJJJLL(Z2())) {
                Q3();
            }
        }
        o4(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s4(StoryVideoContent storyVideoContent, Message message, boolean z) {
        List<String> urlList;
        List<String> urlList2;
        List<C1746200vQt> listLJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind ");
        sb.append(message.getUuid());
        IMLog.i(StringBuilderCache.release(sb));
        IMLog.i("storyVideoVh, loadPoster");
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(q4());
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setCallerId(this.M4);
        frescoLoadParams.LJIIL = new C0MLJ(this, message);
        C577040MdP c577040MdP = (C577040MdP) this.v2;
        C1746200vQt c1746200vQt = null;
        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
            Iterator<T> it = listLJIIJJI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1746200vQt) next).LJII, LiveAudienceAvatarConfig.DEFAULT)) {
                    c1746200vQt = next;
                    break;
                }
            }
            c1746200vQt = c1746200vQt;
        }
        C575410Mam.LIZ(q4(), frescoLoadParams, c1746200vQt);
        int size = 0;
        if (z && c1746200vQt != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("storyVideo url size ");
            List<String> urlList3 = c1746200vQt.LIZ.getUrlList();
            if (urlList3 != null) {
                size = urlList3.size();
            }
            sb2.append(size);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            List<String> urlList4 = c1746200vQt.LIZ.getUrlList();
            if (urlList4 != null) {
                for (String str : urlList4) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("storyVideo url is ");
                    sb3.append(str);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("storyVideoVh, loadPoster1, ");
            sb4.append(C405980FpB.LIZ(c1746200vQt.LIZ));
            IMLog.i(StringBuilderCache.release(sb4));
            ImFrescoHelper.LJIIIZ(c1746200vQt, q4(), frescoLoadParams, null, null, true);
            return;
        }
        frescoLoadParams.setUrlModel(C0MGX.LJ(storyVideoContent.getDisplayPoster("medium"), storyVideoContent.getLocalPoster()));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("storyVideo url size ");
        UrlModel urlModel = frescoLoadParams.LIZJ;
        if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
            size = urlList2.size();
        }
        sb5.append(size);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb5));
        UrlModel urlModel2 = frescoLoadParams.LIZJ;
        if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null) {
            for (String str2 : urlList) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("storyVideo url is ");
                sb6.append(str2);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb6));
            }
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("storyVideoVh, loadPoster2, ");
        sb7.append(C405980FpB.LIZ(frescoLoadParams.LIZJ));
        IMLog.i(StringBuilderCache.release(sb7));
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x052b  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r26, int r27, java.util.List r28) {
        /*
            Method dump skipped, instructions count: 1440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
