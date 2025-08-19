package com.ss.android.ugc.aweme.commerce.sdk.commentlist.widget;

import X.C0XNL;
import X.C1030200co3;
import X.C1030310coE;
import X.C1030330coG;
import X.C1065300dif;
import X.InterfaceC1050640dL1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentDiggView extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public PromotionProductCommentDTO c;
    public boolean d;
    public long e;
    public InterfaceC1050640dL1 f;
    public int g;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.com33.w.CommentDiggView", "com_ss_android_ugc_aweme_commerce_sdk_commentlist_widget_CommentDiggView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentDiggView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d072a, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gs5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gtk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.commentlist.widget.CommentDiggView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                long j;
                long j2;
                String simpleName;
                Long id;
                String str;
                CommentDiggView commentDiggView = CommentDiggView.this;
                if (!commentDiggView.d) {
                    j = 1;
                } else {
                    j = 2;
                }
                PromotionProductCommentDTO promotionProductCommentDTO = commentDiggView.c;
                if (promotionProductCommentDTO != null && (id = promotionProductCommentDTO.getId()) != null) {
                    CommentDiggView commentDiggView2 = CommentDiggView.this;
                    Context context2 = context;
                    long jLongValue = id.longValue();
                    InterfaceC1050640dL1 interfaceC1050640dL1 = commentDiggView2.f;
                    if (interfaceC1050640dL1 != null) {
                        interfaceC1050640dL1.h91(new C1030310coE(jLongValue, j, commentDiggView2.e), new ALambdaS908S0100000_24(commentDiggView2, 343));
                    }
                    int i = commentDiggView2.g;
                    boolean z = !commentDiggView2.d;
                    Long lValueOf = Long.valueOf(jLongValue);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    C1030200co3 c1030200co3 = new C1030200co3();
                    c1030200co3.LJ = Integer.valueOf(i + 1);
                    c1030200co3.LJI = lValueOf;
                    if (z) {
                        str = "like";
                    } else {
                        str = "cancel";
                    }
                    c1030200co3.LJFF = str;
                    C1065300dif.LIZ(c1030200co3, context2);
                }
                CommentDiggView commentDiggView3 = CommentDiggView.this;
                boolean z2 = commentDiggView3.d;
                boolean z3 = !z2;
                long j3 = commentDiggView3.e;
                if (z2) {
                    j2 = j3 - 1;
                } else {
                    j2 = j3 + 1;
                }
                commentDiggView3.LIZ(j2, z3);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.com33.w.CommentDiggView$1", "com_ss_android_ugc_aweme_commerce_sdk_commentlist_widget_CommentDiggView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void LIZ(long j, boolean z) {
        if (z) {
            this.a.setImageResource(R.drawable.__res_0x7f081955);
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06087b));
        } else {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            if (commentServiceLLLL.LJJIJIL((FragmentActivity) context)) {
                this.a.setImageResource(R.drawable.__res_0x7f081957);
                this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060098));
            } else {
                this.a.setImageResource(R.drawable.__res_0x7f081956);
                this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060857));
            }
        }
        if (j > 0) {
            this.b.setVisibility(0);
            this.b.setText(C1030330coG.LIZIZ(j));
        } else {
            this.b.setVisibility(8);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0co2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.b.getWidth() < C047S.LIZ(24)) {
                    this.a.setPadding(0, 0, C047S.LIZ(16), 0);
                    return;
                }
                float width = ((this.a.b.getWidth() - C047S.LIZ(24)) / 2.0f) - C047S.LIZ(16);
                if (width > 0.0f) {
                    this.a.setPadding(0, 0, (int) width, 0);
                } else {
                    this.a.setPadding(0, 0, C047S.LIZ(3), 0);
                }
            }
        });
    }
}
