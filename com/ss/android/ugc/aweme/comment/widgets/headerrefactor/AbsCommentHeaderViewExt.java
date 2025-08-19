package com.ss.android.ugc.aweme.comment.widgets.headerrefactor;

import X.C1032050cr2;
import X.C16EO;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentHeaderLogImprSettings;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* loaded from: classes18.dex */
public abstract class AbsCommentHeaderViewExt implements View.OnClickListener {
    public View a;
    public C1032050cr2 b;
    public Context c;
    public ViewGroup d;
    public InterfaceC1057970dWq e;

    public abstract int LIZJ();

    public abstract void LIZLLL();

    public abstract TopBarBusinessType LJ();

    public abstract void LJFF(View view);

    public abstract void LJI(boolean z);

    public abstract boolean LJII(C1032050cr2 c1032050cr2);

    public final <T extends View> T LIZIZ(int i) {
        View view = this.a;
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String groupId;
        String enterFrom;
        VideoCommentPageParam videoCommentPageParam;
        VideoCommentPageParam videoCommentPageParam2;
        ViewEventTracker.onViewClick(view);
        if (view == null || NoDoubleClickUtils.isDoubleClick(this.d)) {
            return;
        }
        InterfaceC1057970dWq interfaceC1057970dWq = this.e;
        if (interfaceC1057970dWq != null && interfaceC1057970dWq.LIZIZ(view)) {
            return;
        }
        LJFF(view);
        if (LJ() != TopBarBusinessType.NONE) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("business_type", LJ().getType());
            C1032050cr2 c1032050cr2 = this.b;
            if (c1032050cr2 == null || (videoCommentPageParam2 = c1032050cr2.LIZIZ) == null || (groupId = videoCommentPageParam2.getGroupId()) == null) {
                groupId = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupId);
            C1032050cr2 c1032050cr22 = this.b;
            if (c1032050cr22 == null || (videoCommentPageParam = c1032050cr22.LIZIZ) == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
                enterFrom = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_header_area_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt", "com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt", "logAreaClick", "()V", "0");
        }
    }

    public final void LIZ(C1032050cr2 c1032050cr2, boolean z) throws Throwable {
        Integer numValueOf;
        String groupId;
        String enterFrom;
        String groupId2;
        VideoCommentPageParam videoCommentPageParam;
        VideoCommentPageParam videoCommentPageParam2;
        VideoCommentPageParam videoCommentPageParam3;
        VideoCommentPageParam videoCommentPageParam4;
        Context context;
        this.b = c1032050cr2;
        String requestId = null;
        if (this.a == null) {
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                context = viewGroup.getContext();
            } else {
                context = null;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            LIZLLL();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d047e, this.d, false);
            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
            }
            ViewGroup viewGroup2 = this.d;
            if (viewGroup2 != null) {
                viewGroup2.addView(this.a);
            }
        }
        View view = this.a;
        if (view != null) {
            view.setVisibility(0);
        }
        LJI(z);
        View view2 = this.a;
        if (view2 != null && (numValueOf = Integer.valueOf(view2.getVisibility())) != null && numValueOf.intValue() == 0 && LJ() != TopBarBusinessType.NONE) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("business_type", LJ().getType());
            C1032050cr2 c1032050cr22 = this.b;
            if (c1032050cr22 == null || (videoCommentPageParam4 = c1032050cr22.LIZIZ) == null || (groupId = videoCommentPageParam4.getGroupId()) == null) {
                groupId = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupId);
            C1032050cr2 c1032050cr23 = this.b;
            if (c1032050cr23 == null || (videoCommentPageParam3 = c1032050cr23.LIZIZ) == null || (enterFrom = videoCommentPageParam3.getEnterFrom()) == null) {
                enterFrom = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            if (((Boolean) CommentHeaderLogImprSettings.LIZ.getValue()).booleanValue()) {
                C1032050cr2 c1032050cr24 = this.b;
                if (c1032050cr24 != null && (videoCommentPageParam2 = c1032050cr24.LIZIZ) != null) {
                    groupId2 = videoCommentPageParam2.getGroupId();
                } else {
                    groupId2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", C16EO.LJIJ(groupId2));
                C1032050cr2 c1032050cr25 = this.b;
                if (c1032050cr25 != null && (videoCommentPageParam = c1032050cr25.LIZIZ) != null) {
                    requestId = videoCommentPageParam.getRequestId();
                }
                eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_header_area_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt", "com.ss.android.ugc.aweme.comment.widgets.headerrefactor.AbsCommentHeaderViewExt", "logAreaShow", "()V", "0");
        }
    }
}
