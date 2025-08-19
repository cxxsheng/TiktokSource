package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C10W7;
import X.C19460910yC;
import X.C19461010yD;
import X.C19461610yJ;
import X.C19463010yX;
import X.C19466210z3;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes33.dex */
public class UserTextLabelCellBlock extends AbstractC19460410y7<C19463010yX, C19461610yJ> {
    public final TextView LJIIIZ;

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "user_text_label_block";
    }

    public void LJIIJ() {
        C19463010yX c19463010yX = this.LJII;
        if (c19463010yX != null) {
            LJIIIZ(c19463010yX);
        }
    }

    @Override // X.AbstractC19460410y7
    public void LJ() {
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        if (lifecycleOwner != null) {
            C19461010yD c19461010yD = this.LJ;
            if (c19461010yD != null) {
                c19461010yD.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock$init$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LJ;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LJ = (Pair) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 394));
            }
            C19461010yD c19461010yD2 = this.LJ;
            if (c19461010yD2 != null) {
                c19461010yD2.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock$init$1$3
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LIZLLL;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LIZLLL = (C10W7) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 395));
            }
        }
    }

    @Override // X.AbstractC19460410y7
    public void LIZIZ(C19463010yX data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        LJIIIZ(data);
    }

    public void LJIIIZ(C19463010yX data) {
        boolean z;
        String second;
        String string;
        C19460910yC c19460910yCLIZ;
        Pair<Boolean, String> pair;
        C19460910yC c19460910yCLIZ2;
        Pair<Boolean, String> pair2;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.setVisibility(0);
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TextView textView = this.LJIIIZ;
        C19461610yJ c19461610yJ = (C19461610yJ) this.LIZIZ;
        if (c19461610yJ != null) {
            z = c19461610yJ.LIZ;
        } else {
            z = false;
        }
        C19466210z3.LIZIZ(0, context, this.LIZ, textView, z);
        C19461010yD c19461010yD = this.LJ;
        String second2 = null;
        if (c19461010yD != null && (c19460910yCLIZ2 = c19461010yD.LIZ()) != null && (pair2 = c19460910yCLIZ2.LJ) != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(second)) {
            TextView textView2 = this.LJIIIZ;
            C19461010yD c19461010yD2 = this.LJ;
            if (c19461010yD2 != null && (c19460910yCLIZ = c19461010yD2.LIZ()) != null && (pair = c19460910yCLIZ.LJ) != null) {
                second2 = pair.getSecond();
            }
            textView2.setText(second2);
        } else if (StringUtilsKt.isNonNullOrEmpty(data.LIZ.getSignature())) {
            this.LJIIIZ.setText(data.LIZ.getSignature());
        } else if (StringUtilsKt.isNonNullOrEmpty(data.LIZ.getNickname()) && UserNameUtils.LIZLLL(data.LIZ).length() > 0) {
            this.LJIIIZ.setText(this.LIZ.getContext().getResources().getString(R.string.__res_0x7f1131d6, data.LIZ.getNickname()));
        } else {
            this.LIZ.setVisibility(8);
        }
        if (data.LIZ.isUserCancelled()) {
            TextView textView3 = this.LJIIIZ;
            FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct = data.LIZ.getFollowingListSecondaryInfoStruct();
            if (followingListSecondaryInfoStruct == null || (string = followingListSecondaryInfoStruct.getSecondaryText()) == null) {
                string = this.LJIIIZ.getContext().getString(R.string.__res_0x7f113282);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView3.setText(string);
            this.LIZ.setVisibility(0);
            Context context2 = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C19466210z3.LIZIZ(0, context2, this.LIZ, this.LJIIIZ, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserTextLabelCellBlock(View view, C19461610yJ config) {
        super(view, config, 4);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.txt_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
