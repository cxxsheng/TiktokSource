package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan;

import X.C0MZ2;
import X.C0XNL;
import X.C1731290v2q;
import X.C20861016dR;
import X.C555440Ljf;
import X.C570420MIr;
import X.C574480MYh;
import X.C574620MYv;
import X.C575070MaE;
import X.C577040MdP;
import X.InterfaceC1709500uTh;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EventMode;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.widget.dialog.XDownloadCheckDialog;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class XPlanCardViewHolder extends C570420MIr<C577040MdP<? extends XPlanCardContent>> {
    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        super.s3();
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanCardViewHolder$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, XPlanCardViewHolder$initView$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(XPlanCardViewHolder$initView$1 xPlanCardViewHolder$initView$1, View view) {
                    String eventName;
                    XPlanCardContent xPlanCardContent;
                    EventMode event;
                    BaseContent baseContent = xPlanCardViewHolder$initView$1.a.C1;
                    String simpleName = null;
                    if (!(baseContent instanceof XPlanCardContent) || (xPlanCardContent = (XPlanCardContent) baseContent) == null || (event = xPlanCardContent.getEvent()) == null || (eventName = event.getEventName()) == null) {
                        eventName = "";
                    }
                    if (C1731290v2q.LJIIJJI(xPlanCardViewHolder$initView$1.a.Z2())) {
                        Context context = xPlanCardViewHolder$initView$1.a.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C0MZ2.LIZJ("message_card", context, xPlanCardViewHolder$initView$1.a.Z2());
                    } else {
                        C574480MYh c574480MYh = XDownloadCheckDialog.Companion;
                        ALambdaS189S1100000_13 aLambdaS189S1100000_13 = new ALambdaS189S1100000_13(xPlanCardViewHolder$initView$1.a, eventName, 4);
                        Context context2 = xPlanCardViewHolder$initView$1.a.itemView.getContext();
                        c574480MYh.getClass();
                        C574480MYh.LIZ(aLambdaS189S1100000_13, context2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(xPlanCardViewHolder$initView$1.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.xpl1.XPlanCardViewHolder$initView$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_xplan_XPlanCardViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPlanCardViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MYq
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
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
    /* renamed from: o4, reason: merged with bridge method [inline-methods] */
    public void r2(C577040MdP<? extends XPlanCardContent> item, int i, List<Object> payloads) {
        Context context;
        List<String> urlList;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        XPlanCardContent xPlanCardContent = (XPlanCardContent) item.LIZIZ;
        if (xPlanCardContent != null) {
            DmtTextView dmtTextView = this.N4;
            if (dmtTextView != null) {
                dmtTextView.setText(xPlanCardContent.getTitle());
            }
            DmtTextView dmtTextView2 = this.P4;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.N4;
            String eventName = null;
            if (dmtTextView3 != null) {
                context = dmtTextView3.getContext();
            } else {
                context = null;
            }
            if (C20861016dR.LIZ(context)) {
                DmtTextView dmtTextView4 = this.P4;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(xPlanCardContent.getInstalledDesc());
                }
            } else {
                DmtTextView dmtTextView5 = this.P4;
                if (dmtTextView5 != null) {
                    dmtTextView5.setText(xPlanCardContent.getUnInstallDesc());
                }
            }
            RemoteImageView remoteImageView = this.M4;
            if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                hierarchy.setPlaceholderImage(R.drawable.im_share_web_cover);
            }
            UrlModel icon = xPlanCardContent.getIcon();
            if (icon != null && (urlList = icon.getUrlList()) != null && (!urlList.isEmpty())) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                c555440Ljf.LIZ.setUrlModel(xPlanCardContent.getIcon());
                c555440Ljf.LIZ("cause_XPlanCardViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
            DmtTextView dmtTextView6 = this.Q4;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(xPlanCardContent.getSourceTitle());
            }
            View view = this.T4;
            if (view != null) {
                view.setVisibility(0);
            }
            EventMode event = xPlanCardContent.getEvent();
            if (event != null) {
                eventName = event.getEventName();
            }
            C574620MYv.LIZLLL(eventName, "impression");
        }
    }
}
