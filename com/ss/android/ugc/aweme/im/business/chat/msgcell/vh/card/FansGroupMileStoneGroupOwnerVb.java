package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card;

import Y.ACListenerS33S0300000_34;
import Y.ACListenerS42S0200000_30;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FansGroupMileStoneGroupOwnerVb extends ExViewStub {
    public RelativeLayout a;
    public RelativeLayout b;
    public RelativeLayout c;
    public DmtTextView d;
    public final Lazy e;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1aa5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansGroupMileStoneGroupOwnerVb(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(396));
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.wdm);
        this.b = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.wdn);
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.wcx);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id._2i2_res_0x7f0ab976);
    }

    public final void LIZJ(SessionInfo sessionInfo, FansGroupMileStoneContent content, Message msg) {
        Context context;
        Context context2;
        Context context3;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(msg, "msg");
        String string = null;
        if (content.getMileStoneType() == 1) {
            RelativeLayout relativeLayout = this.c;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            DmtTextView dmtTextView = this.d;
            if (dmtTextView != null) {
                View parentView = getParentView();
                if (parentView != null && (context3 = parentView.getContext()) != null) {
                    string = context3.getString(R.string.__res_0x7f1145e4);
                }
                dmtTextView.setText(string);
            }
            RelativeLayout relativeLayout2 = this.c;
            if (relativeLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout2, new ACListenerS42S0200000_30(this, content, 13));
            }
        } else if (content.getMileStoneType() == 3) {
            RelativeLayout relativeLayout3 = this.c;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 != null) {
                View parentView2 = getParentView();
                if (parentView2 != null && (context2 = parentView2.getContext()) != null) {
                    string = context2.getString(R.string.__res_0x7f1145e6);
                }
                dmtTextView2.setText(string);
            }
            RelativeLayout relativeLayout4 = this.c;
            if (relativeLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout4, new ACListenerS42S0200000_30(this, content, 14));
            }
        } else if (content.getMileStoneType() != 4 && content.getMileStoneType() != 5) {
            RelativeLayout relativeLayout5 = this.c;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(8);
            }
        } else {
            RelativeLayout relativeLayout6 = this.c;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.d;
            if (dmtTextView3 != null) {
                View parentView3 = getParentView();
                if (parentView3 != null && (context = parentView3.getContext()) != null) {
                    string = context.getString(R.string.__res_0x7f1145e5);
                }
                dmtTextView3.setText(string);
            }
            RelativeLayout relativeLayout7 = this.c;
            if (relativeLayout7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout7, new ACListenerS42S0200000_30(this, content, 15));
            }
        }
        if (DefaultFlavorService.LIZIZ().LJJII()) {
            RelativeLayout relativeLayout8 = this.b;
            if (relativeLayout8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout8, new ACListenerS33S0300000_34(this, msg, content, 7));
            }
        } else {
            RelativeLayout relativeLayout9 = this.b;
            if (relativeLayout9 != null) {
                relativeLayout9.setVisibility(8);
            }
        }
        RelativeLayout relativeLayout10 = this.a;
        if (relativeLayout10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout10, new ACListenerS33S0300000_34(this, sessionInfo, content, 8));
        }
    }
}
