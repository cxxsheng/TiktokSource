package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story;

import X.C0MZZ;
import X.C1707880uR5;
import X.C1753660vcv;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfoKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class WaitCollShootView {
    public final View LIZ;
    public LinearLayout LIZIZ;
    public ImageView LIZJ;
    public TextView LIZLLL;
    public LinearLayout LJ;
    public LinearLayout LJFF;

    public WaitCollShootView(View view) {
        this.LIZ = view;
    }

    public final void LJ(float f, Message currentMessage, BaseContent baseContent, Function1 onclickCollShoot) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(onclickCollShoot, "onclickCollShoot");
        LIZIZ(0, 0, f, currentMessage, baseContent, true, new ALambdaS865S0100000_34(this, 539), onclickCollShoot);
    }

    public final void LJFF(int i, int i2, BaseContent baseContent, Boolean bool, Message message) {
        EffectInfo socialEffectInfo = EffectInfoKt.getSocialEffectInfo(baseContent);
        if (ImSocialEffectSetting.LIZ().LJIIZILJ() || socialEffectInfo == null || !socialEffectInfo.canDuetTogether() || ((message != null && MsgExtKt.LIZIZ(message)) || bool == null)) {
            LinearLayout linearLayout = this.LIZIZ;
            if (linearLayout != null) {
                C1707880uR5.LIZLLL(linearLayout);
            }
            View view = this.LIZ;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
                return;
            }
            return;
        }
        LIZ(bool.booleanValue(), new ALambdaS865S0100000_34(this, 540), i, i2, 0.0f, baseContent, new C1753660vcv(9, UnitExtKt.getDp2px(16.0f), UnitExtKt.getDp2px(2.0f)), false, AFLambdaS392S0000000_34.get$arr$(BuildConfig.VERSION_CODE));
    }

    public final void LIZJ(int i, int i2, float f, Message currentMessage, BaseContent baseContent, boolean z, Function1<? super View, Unit> onclickCollShoot) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(onclickCollShoot, "onclickCollShoot");
        LIZIZ(i, i2, f, currentMessage, baseContent, z, new ALambdaS865S0100000_34(this, 538), onclickCollShoot);
    }

    public final void LIZIZ(int i, int i2, float f, Message currentMessage, BaseContent baseContent, boolean z, Function0<? extends LinearLayout> injectRootView, Function1<? super View, Unit> onclickCollShoot) {
        C1753660vcv c1753660vcv;
        boolean z2;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(injectRootView, "injectRootView");
        Intrinsics.checkNotNullParameter(onclickCollShoot, "onclickCollShoot");
        if (!C0MZZ.LIZIZ(currentMessage, baseContent)) {
            LinearLayout linearLayout = this.LIZIZ;
            if (linearLayout != null) {
                C1707880uR5.LIZLLL(linearLayout);
            }
            View view = this.LIZ;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
                return;
            }
            return;
        }
        boolean zIsSelf = currentMessage.isSelf();
        if (z) {
            c1753660vcv = new C1753660vcv(13, UnitExtKt.getDp2px(24.0f), UnitExtKt.getDp2px(4.0f));
        } else {
            c1753660vcv = new C1753660vcv(20, UnitExtKt.getDp2px(40.0f), UnitExtKt.getDp2px(12.0f));
        }
        if (zIsSelf || (z && !ImSocialEffectSetting.LIZ().LJJI())) {
            z2 = false;
        } else {
            z2 = true;
        }
        LIZ(zIsSelf, injectRootView, i, i2, f, baseContent, c1753660vcv, z2, onclickCollShoot);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r8, kotlin.jvm.functions.Function0<? extends android.widget.LinearLayout> r9, int r10, int r11, float r12, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r13, X.C1753660vcv r14, boolean r15, kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.WaitCollShootView.LIZ(boolean, kotlin.jvm.functions.Function0, int, int, float, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, X.0vcv, boolean, kotlin.jvm.functions.Function1):void");
    }
}
