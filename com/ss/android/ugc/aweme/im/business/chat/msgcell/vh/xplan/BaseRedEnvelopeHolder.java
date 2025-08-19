package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan;

import X.C0FF8;
import X.C0MYS;
import X.C0XNL;
import X.C1723450uqC;
import X.C1754620veT;
import X.C555440Ljf;
import X.C574480MYh;
import X.C575070MaE;
import X.InterfaceC1709500uTh;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedEnvelopeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.widget.dialog.XDownloadCheckDialog;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class BaseRedEnvelopeHolder<T extends SplitDataEx<? extends BaseRedEnvelopeContent>> extends BasicViewHolder<T> {
    public RemoteImageView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public View Q4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            o4(view);
        } else {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            o4(itemView);
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener(this) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.BaseRedEnvelopeHolder$initView$1
                public final /* synthetic */ BaseRedEnvelopeHolder<T> a;

                {
                    this.a = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, BaseRedEnvelopeHolder$initView$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(BaseRedEnvelopeHolder$initView$1 baseRedEnvelopeHolder$initView$1, View view2) {
                    String simpleName;
                    Message messageZ2 = baseRedEnvelopeHolder$initView$1.a.Z2();
                    if (messageZ2.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                        long jLJ = C1754620veT.LJ(messageZ2.getConversationId());
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                        c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(messageZ2.getConversationId());
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LJ = "MessageAdapter-tagType == TYPE_ITEM_RED_ENVELOPE";
                        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(baseRedEnvelopeHolder$initView$1.a, 403));
                    } else if (messageZ2.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(messageZ2.getConversationId());
                        C574480MYh c574480MYh = XDownloadCheckDialog.Companion;
                        ALambdaS538S0200000_13 aLambdaS538S0200000_13 = new ALambdaS538S0200000_13((BaseRedEnvelopeHolder) baseRedEnvelopeHolder$initView$1.a, conversationLJII, (Conversation) 29);
                        Context context = baseRedEnvelopeHolder$initView$1.a.itemView.getContext();
                        c574480MYh.getClass();
                        C574480MYh.LIZ(aLambdaS538S0200000_13, context);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(baseRedEnvelopeHolder$initView$1.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.xpl1.BaseRedEnvelopeHolder$initView$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_xplan_BaseRedEnvelopeHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRedEnvelopeHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void o4(View view) {
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vj3);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c5w);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFh
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(T item, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        BaseRedEnvelopeContent baseRedEnvelopeContent = (BaseRedEnvelopeContent) item.LIZIZ;
        if (baseRedEnvelopeContent != null) {
            DmtTextView dmtTextView = this.N4;
            if (dmtTextView != null) {
                dmtTextView.setText(baseRedEnvelopeContent.getRedEnvelopeTitle());
            }
            DmtTextView dmtTextView2 = this.O4;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.O4;
            if (dmtTextView3 != null) {
                dmtTextView3.setMaxLines(UserPublishActiveness.INVALID_VALUE);
            }
            DmtTextView dmtTextView4 = this.O4;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(R.string.__res_0x7f114d75);
            }
            DmtTextView dmtTextView5 = this.P4;
            if (dmtTextView5 != null) {
                dmtTextView5.setText(R.string.__res_0x7f114d45);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
            c555440Ljf.LIZ.LJ = R.drawable.im_ic_xplan_red_envelope;
            c555440Ljf.LIZ("cause_BaseRedEnvelopeHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView6 = this.N4;
            if (dmtTextView6 != null) {
                Intrinsics.checkNotNull(dmtTextView6);
                dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView6.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView7 = this.O4;
            if (dmtTextView7 != null) {
                Intrinsics.checkNotNull(dmtTextView7);
                dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView7.getContext(), c0mysLIZ.LJIIL));
            }
            DmtTextView dmtTextView8 = this.P4;
            if (dmtTextView8 != null) {
                Intrinsics.checkNotNull(dmtTextView8);
                dmtTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView8.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.Q4;
            if (view != null) {
                Intrinsics.checkNotNull(view);
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }
}
