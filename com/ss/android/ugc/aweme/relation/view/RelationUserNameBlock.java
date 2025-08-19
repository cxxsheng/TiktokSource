package com.ss.android.ugc.aweme.relation.view;

import X.C08CP;
import X.C08CQ;
import X.C19319210bL;
import X.C19319310bM;
import X.C19439710um;
import X.C556160Lkp;
import X.C854750XYg;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS175S0100000_38;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationUserNameBlock {
    public final TextView LIZ;
    public final RemarkEditViewV2 LIZIZ;
    public final C19439710um LIZJ;
    public User LIZLLL;

    public final void LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZLLL = user.m949clone();
        LIZIZ(user);
        RemarkEditViewV2 remarkEditViewV2 = this.LIZIZ;
        if (remarkEditViewV2 != null) {
            remarkEditViewV2.LIZ(user);
        }
    }

    public final void LIZIZ(User user) {
        String strLIZIZ;
        String str;
        if (!Intrinsics.areEqual(this.LIZJ.LJFF, "") && (str = this.LIZJ.LJFF) != null && str.length() != 0) {
            strLIZIZ = UserNameUtils.LIZIZ(user, this.LIZJ.LJFF);
        } else {
            strLIZIZ = UserNameUtils.LIZIZ(user, "");
        }
        if (StringUtilsKt.isNonNullOrEmpty(this.LIZJ.LJI)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append(this.LIZJ.LJI);
            strLIZIZ = StringBuilderCache.release(sb);
        }
        this.LIZ.setText(strLIZIZ);
    }

    public RelationUserNameBlock(TextView mUsername, RemarkEditViewV2 remarkEditViewV2, C19439710um config) {
        String str;
        Intrinsics.checkNotNullParameter(mUsername, "mUsername");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = mUsername;
        this.LIZIZ = remarkEditViewV2;
        this.LIZJ = config;
        AObjectS175S0100000_38 aObjectS175S0100000_38 = new AObjectS175S0100000_38(this, 205);
        AObjectS175S0100000_38 aObjectS175S0100000_382 = new AObjectS175S0100000_38(this, 206);
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 850));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, aObjectS175S0100000_38);
        iUserService.LJJIIJ(c08cqLIZ, aObjectS175S0100000_382);
        if (config.LIZLLL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mUsername, new ACListenerS41S0100000_3(this, 398));
        }
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(mUsername.getContext());
        if (fragmentActivityTryAsFragmentActivity != null && remarkEditViewV2 != null) {
            C19319310bM c19319310bM = new C19319310bM();
            Map<String, Boolean> map = config.LIZIZ;
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            c19319310bM.LIZJ = map;
            c19319310bM.LIZ = config.LIZ;
            C19319210bL c19319210bL = new C19319210bL(c19319310bM);
            FragmentManager supportFragmentManager = fragmentActivityTryAsFragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            RemarkEditDialogConfig remarkEditDialogConfigLIZ = new RemarkEditDialogConfig.Builder().LIZ();
            C854750XYg c854750XYg = new C854750XYg();
            if (TextUtils.isEmpty(config.LIZJ)) {
                str = "find_friends";
            } else {
                str = config.LIZJ;
            }
            c854750XYg.LIZ = str;
            remarkEditViewV2.LIZIZ(c19319210bL, supportFragmentManager, remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        }
    }
}
