package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C08CP;
import X.C10W7;
import X.C1830110xcE;
import X.C19319210bL;
import X.C19319310bM;
import X.C19460810yB;
import X.C19460910yC;
import X.C19461010yD;
import X.C19463010yX;
import X.C556160Lkp;
import X.C854750XYg;
import Y.AObjectS175S0100000_38;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tag.DuxTagNew;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes33.dex */
public final class UserNameCellBlock extends AbstractC19460410y7<C19463010yX, C19460810yB> {
    public final String LJIIIZ;
    public final TextView LJIIJ;
    public final RemarkEditViewV2 LJIIJJI;
    public final ImageView LJIIL;
    public final Lazy LJIILIIL;
    public final DuxTagNew LJIILJJIL;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC19460410y7
    public final void LJ() {
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        if (lifecycleOwner != null) {
            C19461010yD c19461010yD = this.LJ;
            if (c19461010yD != null) {
                c19461010yD.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.UserNameCellBlock$init$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LIZIZ;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LIZIZ = (FollowStatus) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 392));
            }
            C19461010yD c19461010yD2 = this.LJ;
            if (c19461010yD2 != null) {
                c19461010yD2.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.UserNameCellBlock$init$1$3
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LIZLLL;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LIZLLL = (C10W7) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 393));
            }
            C19460810yB c19460810yB = (C19460810yB) this.LIZIZ;
            if (c19460810yB != null && c19460810yB.LJII) {
                C556160Lkp.LIZ.LJJJI(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 167)), new AObjectS175S0100000_38(this, 41));
            }
        }
    }

    @Override // X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        LJIIJ(data);
    }

    public final void LJIIIZ(User user) {
        C19460810yB c19460810yB = (C19460810yB) this.LIZIZ;
        boolean z = true;
        int i = 0;
        if (c19460810yB != null && c19460810yB.LJII) {
            if (user == null || user.specialFollowStatus != 1 || this.LIZ.getContext().getResources().getDisplayMetrics().density > 3.5d) {
                z = false;
            }
            DuxTagNew duxTagNew = this.LJIILJJIL;
            if (duxTagNew != null) {
                if (!z) {
                    i = 8;
                }
                duxTagNew.setVisibility(i);
            }
        }
    }

    public final void LJIIJ(C19463010yX c19463010yX) {
        User user;
        String strLIZIZ;
        C19460810yB c19460810yB;
        String str;
        String str2;
        if (c19463010yX != null && (user = c19463010yX.LIZ) != null) {
            TextView textView = this.LJIIJ;
            C19460810yB c19460810yB2 = (C19460810yB) this.LIZIZ;
            String str3 = null;
            if (c19460810yB2 != null) {
                str3 = c19460810yB2.LJFF;
            }
            String str4 = "";
            if (!Intrinsics.areEqual(str3, "") && (c19460810yB = (C19460810yB) this.LIZIZ) != null && (str = c19460810yB.LJFF) != null && str.length() != 0) {
                C19460810yB c19460810yB3 = (C19460810yB) this.LIZIZ;
                if (c19460810yB3 != null && (str2 = c19460810yB3.LJFF) != null) {
                    str4 = str2;
                }
                strLIZIZ = UserNameUtils.LIZIZ(user, str4);
            } else {
                strLIZIZ = UserNameUtils.LIZIZ(user, "");
            }
            textView.setText(strLIZIZ);
            C19461010yD c19461010yD = this.LJ;
            if (c19461010yD != null) {
                c19461010yD.LIZJ(AFLambdaS396S0000000_38.get$arr$(196));
            }
            this.LJIIJJI.LIZ(user);
            C19460810yB c19460810yB4 = (C19460810yB) this.LIZIZ;
            if (c19460810yB4 != null && c19460810yB4.LJI) {
                this.LIZ.getContext();
                C1830110xcE.LIZ(this.LJIIL, user, false);
            } else {
                this.LJIIL.setVisibility(8);
            }
            LJIIIZ(user);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserNameCellBlock(View view, C19460810yB config) {
        String str;
        super(view, config, 4);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIIZ = "user_name_block";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._3pz_res_0x7f0ac0e0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIJ = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.mxc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RemarkEditViewV2 remarkEditViewV2 = (RemarkEditViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIJJI = remarkEditViewV2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lnb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 284));
        DuxTagNew duxTagNew = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.yrr);
        if (duxTagNew != null) {
            duxTagNew.setEnabled(false);
        } else {
            duxTagNew = null;
        }
        this.LJIILJJIL = duxTagNew;
        C19460810yB c19460810yB = (C19460810yB) this.LIZIZ;
        if (c19460810yB != null && c19460810yB.LIZJ) {
            textView.setTypeface(null, 1);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setFallbackLineSpacing(false);
        }
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(textView.getContext());
        if (fragmentActivityTryAsFragmentActivity != null) {
            C19319310bM c19319310bM = new C19319310bM();
            c19319310bM.LIZ = config.LIZ;
            c19319310bM.LIZIZ = false;
            c19319310bM.LIZLLL = config.LIZIZ;
            Map<String, Boolean> map = config.LJ;
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            c19319310bM.LIZJ = map;
            C19319210bL c19319210bL = new C19319210bL(c19319310bM);
            FragmentManager supportFragmentManager = fragmentActivityTryAsFragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            RemarkEditDialogConfig remarkEditDialogConfigLIZ = new RemarkEditDialogConfig.Builder().LIZ();
            C854750XYg c854750XYg = new C854750XYg();
            if (TextUtils.isEmpty(config.LIZLLL)) {
                str = "find_friends";
            } else {
                str = config.LIZLLL;
            }
            c854750XYg.LIZ = str;
            remarkEditViewV2.LIZIZ(c19319210bL, supportFragmentManager, remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        }
    }
}
