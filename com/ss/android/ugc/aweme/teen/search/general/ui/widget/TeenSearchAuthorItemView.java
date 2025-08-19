package com.ss.android.ugc.aweme.teen.search.general.ui.widget;

import X.C0XNL;
import X.C1310450k64;
import X.C1972707hK;
import X.C2190108bI;
import X.C2203208dP;
import X.C874400YBv;
import X.C882420Ycn;
import X.InterfaceC1310660k6P;
import Y.ACListenerS18S0200000_4;
import Y.AConsumerS92S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.teen.base.ui.TeenAvatarImageWithVerify;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS15S0010000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class TeenSearchAuthorItemView extends ConstraintLayout implements InterfaceC1310660k6P<User> {
    public Map<Integer, View> a;
    public User b;
    public C1310450k64 c;
    public final Lazy d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeenSearchAuthorItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public final C1310450k64 getVhContext() {
        return this.c;
    }

    private final TeenSearchGeneralViewModel getSearchGeneralVM() {
        return (TeenSearchGeneralViewModel) this.d.getValue();
    }

    public final void setVhContext(C1310450k64 c1310450k64) {
        this.c = c1310450k64;
    }

    @Override // X.InterfaceC1310660k6P
    public final void LJJJI(User user) {
        User data = user;
        Intrinsics.checkNotNullParameter(data, "data");
        E1(data);
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.ui.w.TeenSearchAuthorItemView", "com_ss_android_ugc_aweme_teen_search_general_ui_widget_TeenSearchAuthorItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void H1(User user) {
        String str;
        String str2;
        String strAl1;
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", "general_search");
        map.put("enter_method", "follow_small_card_button");
        TeenSearchGeneralViewModel searchGeneralVM = getSearchGeneralVM();
        String str3 = null;
        if (searchGeneralVM != null) {
            str = searchGeneralVM.i;
        } else {
            str = null;
        }
        map.put("search_id", str);
        HashMap<String, String> mobParams = user.getMobParams();
        if (mobParams != null) {
            str2 = mobParams.get("search_attach_info");
        } else {
            str2 = null;
        }
        map.put("search_attach_info", str2);
        map.put("search_result_id", user.getUid());
        TeenSearchGeneralViewModel searchGeneralVM2 = getSearchGeneralVM();
        if (searchGeneralVM2 != null) {
            strAl1 = searchGeneralVM2.al1();
        } else {
            strAl1 = null;
        }
        map.put("search_keyword", strAl1);
        map.put("is_fullscreen", "0");
        map.put("is_teen_mode", ProfileManager.VERSION);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        TeenSearchGeneralViewModel searchGeneralVM3 = getSearchGeneralVM();
        if (searchGeneralVM3 != null) {
            str3 = searchGeneralVM3.i;
        }
        map.put("log_pb", c882420Ycn.LJFF(str3));
        map.put("to_user_id", user.getUid());
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.LJIIIZ(null, user, map, "teen_other_follow_button", new AConsumerS92S0100000_4(this, 50), new AConsumerS92S0100000_4(this, 51));
        }
    }

    public final void E1(User user) {
        String labelText;
        int i;
        int i2;
        String strLJIILJJIL;
        if (user == null) {
            return;
        }
        this.b = user;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS18S0200000_4(this, user, 342));
        View viewD1 = D1(R.id.z99);
        C2203208dP.LIZ(viewD1, C2203208dP.LIZJ(new ALambdaS888S0100000_4(user, 747)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, new ACListenerS18S0200000_4(this, user, 343));
        TeenAvatarImageWithVerify teenAvatarImageWithVerify = (TeenAvatarImageWithVerify) D1(R.id.z9y);
        teenAvatarImageWithVerify.setTeenOverstepSize(0);
        teenAvatarImageWithVerify.setUserData(ModelExtKt.LJFF(1, user));
        ((TextView) D1(R.id.z98)).setText(user.getNickname());
        String strLIZ = C874400YBv.LIZ(user.getMinorSubscribedCount());
        TextView textView = (TextView) D1(R.id.z9__res_0x7f0aaacb);
        String str = String.format(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a1d), Arrays.copyOf(new Object[]{strLIZ}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        UserCertInfo accountCertInfoStruct = user.getAccountCertInfoStruct();
        String labelText2 = null;
        if (accountCertInfoStruct != null) {
            labelText = accountCertInfoStruct.getLabelText();
        } else {
            labelText = null;
        }
        if (StringExtKt.isNotNullOrEmpty(labelText)) {
            TextView textView2 = (TextView) D1(R.id.z9_);
            UserCertInfo accountCertInfoStruct2 = user.getAccountCertInfoStruct();
            if (accountCertInfoStruct2 != null) {
                labelText2 = accountCertInfoStruct2.getLabelText();
            }
            textView2.setText(labelText2);
            D1(R.id.z9_).setVisibility(0);
        } else {
            D1(R.id.z9_).setVisibility(8);
        }
        boolean zLJIIIZ = ModelExtKt.LJIIIZ(user);
        DmtTextView dmtTextView = (DmtTextView) D1(R.id.z99);
        if (zLJIIIZ) {
            dmtTextView.setText(R.string.__res_0x7f118802);
            i = R.drawable.__res_0x7f085e7c;
        } else {
            C2190108bI.LIZ(dmtTextView);
            i = R.drawable.__res_0x7f085e7a;
        }
        dmtTextView.setBackgroundResource(i);
        if (zLJIIIZ) {
            i2 = R.color.TextPrimary;
        } else {
            i2 = R.color.white;
        }
        dmtTextView.setTextColor(UiExtKt.LJII(i2));
        C2203208dP.LIZ(dmtTextView, C2203208dP.LIZJ(new ALambdaS15S0010000_4(zLJIIIZ, 3)));
        TextView textView3 = (TextView) D1(R.id.z9__res_0x7f0aaacd);
        if (ModelExtKt.LJII(user)) {
            UiExtKt.LJJIFFI(textView3, true);
            strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f11896e);
        } else {
            UiExtKt.LJJIFFI(textView3, user.getMinorSearchTag());
            strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118a21);
        }
        textView3.setText(strLJIILJJIL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenSearchAuthorItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = new LinkedHashMap();
        this.d = UiExtKt.LJJI(new ALambdaS835S0100000_4(this, 686));
        View.inflate(ctx, R.layout.__res_0x7f0d36d6, this);
        setMinHeight(UnitUtils.dp2px(80));
        C2203208dP.LIZ(this, C2203208dP.LIZJ(new ALambdaS888S0100000_4(this, 746)));
    }

    public /* synthetic */ TeenSearchAuthorItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
