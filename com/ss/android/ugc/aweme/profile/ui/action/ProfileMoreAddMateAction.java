package com.ss.android.ugc.aweme.profile.ui.action;

import X.C10VO;
import X.C10VT;
import X.C10YQ;
import X.C19308410Zb;
import X.C19311010a1;
import X.C19348710g6;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileMoreAddMateAction extends C10VO {
    public View d;

    @Override // X.C10VR
    public final String getTag() {
        return "add_mate";
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        String str;
        User user = this.c;
        String enterFrom = this.a.getEnterFrom();
        C19348710g6 c19348710g6Rl1 = this.b.rl1();
        if (c19348710g6Rl1 != null) {
            str = c19348710g6Rl1.LJIJ;
        } else {
            str = null;
        }
        return C10YQ.LJII(user, "ProfileAddMateAction", enterFrom, str);
    }

    public final AddMateExtraParams LIZJ() {
        int iIntValue;
        String str;
        AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
        addMateExtraParams.LJIILLIIL = this.b.getAweme();
        addMateExtraParams.LIZ = 19;
        Integer numEl1 = this.b.el1();
        if (numEl1 != null) {
            iIntValue = numEl1.intValue();
        } else {
            iIntValue = -1;
        }
        addMateExtraParams.LIZIZ = iIntValue;
        addMateExtraParams.LIZJ = -1;
        addMateExtraParams.LIZLLL = 19001;
        addMateExtraParams.LJI = "ProfileAddMateAction";
        addMateExtraParams.LJIIIIZZ = this.a.getEnterFrom();
        addMateExtraParams.LJIIIZ = this.b.getEnterMethod();
        C19348710g6 c19348710g6Rl1 = this.b.rl1();
        if (c19348710g6Rl1 != null) {
            str = c19348710g6Rl1.LJFF;
        } else {
            str = null;
        }
        addMateExtraParams.LJIIJ = str;
        if (C19311010a1.LIZ(addMateExtraParams.LJIILLIIL)) {
            addMateExtraParams.LJIILJJIL = AFLambdaS336S0000000_38.get$arr$(602);
        }
        return addMateExtraParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMoreAddMateAction(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
    }

    public static boolean LIZLLL(User user) {
        MateRelationStructData mateRelation;
        if (user != null && (mateRelation = user.getMateRelation()) != null && mateRelation.getMateApplyReverse() == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileMoreAddMateAction.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // X.C10VO
    public final boolean LIZ(ViewGroup container) throws Throwable {
        String string;
        String strLIZJ;
        MateRelationStructData mateRelation;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getWindowContext()), R.layout.__res_0x7f0d2bd8, container, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag("add_mate");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        if (LIZLLL(this.c)) {
            string = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getResources().getString(R.string.__res_0x7f116d01);
        } else {
            string = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getResources().getString(R.string.__res_0x7f116cc6);
        }
        textView.setText(string);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uvg);
        textView2.setText(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getResources().getString(R.string.__res_0x7f116cc7));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r0c);
        imageView.setImageResource(R.drawable.__res_0x7f084faf);
        imageView.setVisibility(0);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.right_switch);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (!C10YQ.LIZLLL(this.c) && !LIZLLL(this.c)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setEnabled(false);
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getWindowContext(), R.color.__res_0x7f060192), PorterDuff.Mode.SRC_IN);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getWindowContext(), R.color.__res_0x7f060192));
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getWindowContext(), R.color.__res_0x7f060192));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zc_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        AddMateExtraParams extraParams = LIZJ();
        User user = this.c;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", extraParams.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", extraParams.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("previous_page", extraParams.LJIIJ);
        String uid = null;
        if (user != null && (mateRelation = user.getMateRelation()) != null) {
            strLIZJ = C19308410Zb.LIZJ(mateRelation);
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_status", strLIZJ);
        if (user != null) {
            uid = user.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friend_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "com.ss.android.ugc.aweme.profile.util.ProfileMoreMobUtils", "mobAddFriendButtonShow", "(Lcom/ss/android/ugc/aweme/socialrelation/relation/mate/operate/AddMateExtraParams;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreAddMateAction r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreAddMateAction.LIZIZ(com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreAddMateAction, android.view.View):void");
    }
}
