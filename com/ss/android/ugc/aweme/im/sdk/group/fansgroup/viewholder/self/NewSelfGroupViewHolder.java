package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.self;

import X.C1435605ct;
import X.C1438205dJ;
import X.C1511405p7;
import Y.ACListenerS40S0100000_2;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.IAction;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.self.NewSelfGroupViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NewSelfGroupViewHolder extends C1435605ct {
    public static final /* synthetic */ int l = 0;
    public final Lazy d;
    public final ImageView e;
    public final RemoteImageView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final DuxTextView j;
    public final DuxTextView k;

    @Override // X.C1435605ct
    public final boolean m2() {
        SelfFansGroup selfFansGroup;
        SelfFansGroupViewModel selfFansGroupViewModel;
        Object obj = this.a;
        if (obj instanceof SelfFansGroup) {
            selfFansGroup = (SelfFansGroup) obj;
        } else {
            selfFansGroup = null;
        }
        if (!C1438205dJ.LIZIZ(selfFansGroup) || (selfFansGroupViewModel = (SelfFansGroupViewModel) this.d.getValue()) == null || !selfFansGroupViewModel.ll1()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewSelfGroupViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(view, 308));
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kz3);
        this.f = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xq_);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w5u);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2dw_res_0x7f0ab8a5);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2de_res_0x7f0ab893);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2dg_res_0x7f0ab895);
        this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sme);
    }

    @Override // X.C1435605ct
    public final void i2(SelfFansGroup selfFansGroup, int i) {
        SelfFansGroupViewModel selfFansGroupViewModel;
        this.a = selfFansGroup;
        this.b = i;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 2776));
        DuxTextView operatorBtn = this.k;
        Intrinsics.checkNotNullExpressionValue(operatorBtn, "operatorBtn");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(operatorBtn, new View.OnClickListener() { // from class: X.05cp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1435205cp.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1435205cp viewOnClickListenerC1435205cp, View view) {
                SelfFansGroup selfFansGroup2;
                int i2;
                viewOnClickListenerC1435205cp.getClass();
                String simpleName = null;
                if (!C1373505Ja.LIZIZ(view, 1200)) {
                    Intrinsics.checkNotNull(view);
                    Object obj = viewOnClickListenerC1435205cp.a.a;
                    if (obj instanceof SelfFansGroup) {
                        selfFansGroup2 = (SelfFansGroup) obj;
                    } else {
                        selfFansGroup2 = null;
                    }
                    if (C1438205dJ.LIZIZ(selfFansGroup2)) {
                        i2 = R.string.__res_0x7f113bfa;
                    } else {
                        i2 = R.string.__res_0x7f114acd;
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        view.setAccessibilityPaneTitle(viewOnClickListenerC1435205cp.a.itemView.getContext().getString(i2));
                        view.setAccessibilityPaneTitle(null);
                    } else {
                        view.announceForAccessibility(viewOnClickListenerC1435205cp.a.itemView.getContext().getString(i2));
                    }
                    NewSelfGroupViewHolder newSelfGroupViewHolder = viewOnClickListenerC1435205cp.a;
                    IAction iAction = newSelfGroupViewHolder.c;
                    if (iAction != null) {
                        iAction.IJ(2, newSelfGroupViewHolder.b, "others_group_list", newSelfGroupViewHolder.a);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1435205cp.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.vie.self.NewSelfGroupViewHolder$initListener$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_viewholder_self_NewSelfGroupViewHolder$initListener$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.itemView.setLongClickable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, null);
        SelfFansGroupViewModel selfFansGroupViewModel2 = (SelfFansGroupViewModel) this.d.getValue();
        if (selfFansGroupViewModel2 != null && !selfFansGroupViewModel2.L) {
            C1511405p7.LIZ(R.drawable.im_bg_cell_ripple, this.itemView);
        } else {
            View view = this.itemView;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060004));
        }
        if (selfFansGroup != null) {
            if (C1438205dJ.LIZIZ(selfFansGroup) && (selfFansGroupViewModel = (SelfFansGroupViewModel) this.d.getValue()) != null && selfFansGroupViewModel.ll1()) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
            String strLJI = selfFansGroup.LJI();
            RemoteImageView avatar = this.f;
            Intrinsics.checkNotNullExpressionValue(avatar, "avatar");
            C1435605ct.j2(avatar, strLJI);
            DuxTextView duxTextView = this.g;
            String strLJII = selfFansGroup.LJII();
            if (strLJII == null) {
                strLJII = "";
            }
            duxTextView.setText(strLJII);
            this.h.setText(this.itemView.getContext().getString(R.string.__res_0x7f11414d, selfFansGroup.LJIIIIZZ()));
            if (TextUtils.isEmpty(selfFansGroup.LJ())) {
                this.i.setVisibility(8);
            } else {
                this.i.setVisibility(0);
                this.i.setText(selfFansGroup.LJ());
            }
            if (TextUtils.isEmpty(selfFansGroup.LIZLLL())) {
                this.j.setVisibility(8);
            } else {
                this.j.setVisibility(0);
                this.j.setText(this.itemView.getContext().getString(R.string.__res_0x7f113df5, selfFansGroup.LIZLLL()));
            }
            SelfFansGroupViewModel selfFansGroupViewModel3 = (SelfFansGroupViewModel) this.d.getValue();
            if (selfFansGroupViewModel3 != null && selfFansGroupViewModel3.ll1()) {
                this.k.setVisibility(8);
                return;
            }
            this.k.setVisibility(0);
            if (C1438205dJ.LIZIZ(selfFansGroup)) {
                this.k.setSelected(false);
                this.k.setText(this.itemView.getContext().getString(R.string.__res_0x7f113bf6));
            } else {
                this.k.setSelected(true);
                this.k.setText(this.itemView.getContext().getString(R.string.__res_0x7f114ac2));
            }
        }
    }
}
