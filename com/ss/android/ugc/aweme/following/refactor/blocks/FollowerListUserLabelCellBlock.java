package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AnonymousClass1164;
import X.C103O;
import X.C10X0;
import X.C192188100p;
import X.C19460210y5;
import X.C19460910yC;
import X.C19461010yD;
import X.C19461610yJ;
import X.C19463010yX;
import X.C845903Cc;
import X.C968130bBw;
import X.InterfaceC19301810Wn;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class FollowerListUserLabelCellBlock extends UserTextLabelCellBlock {
    @Override // com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock
    public final void LJIIJ() {
    }

    @Override // X.AbstractC19460410y7
    public final void LJI() {
        LJIIL();
    }

    public final void LJIIL() {
        User user;
        Function0<Integer> function0;
        C19461610yJ c19461610yJ = (C19461610yJ) this.LIZIZ;
        if (c19461610yJ != null && (function0 = c19461610yJ.LIZJ) != null && function0.invoke().intValue() < 0) {
            return;
        }
        InterfaceC19301810Wn interfaceC19301810WnLJIJI = AnonymousClass1164.LIZIZ.LJIJI();
        String strLJIIJJI = LJIIJJI();
        T t2 = this.LJII;
        String str = null;
        if (t2 != 0) {
            user = t2.LIZ;
        } else {
            user = null;
        }
        C19460210y5 c19460210y5 = this.LJFF;
        if (c19460210y5 != null) {
            str = c19460210y5.LIZ;
        }
        interfaceC19301810WnLJIJI.LJIJ(new C10X0(user, strLJIIJJI, str));
    }

    @Override // com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock, X.AbstractC19460410y7
    public final void LJ() {
        super.LJ();
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        if (lifecycleOwner != null) {
            C19461010yD c19461010yD = this.LJ;
            if (c19461010yD != null) {
                c19461010yD.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.FollowerListUserLabelCellBlock$init$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LJI;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LJI = (C968130bBw) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 386));
            }
            C19461010yD c19461010yD2 = this.LJ;
            if (c19461010yD2 != null) {
                c19461010yD2.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.FollowerListUserLabelCellBlock$init$1$3
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LJFF;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LJFF = (C968130bBw) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 387));
            }
            C19461010yD c19461010yD3 = this.LJ;
            if (c19461010yD3 != null) {
                c19461010yD3.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.FollowerListUserLabelCellBlock$init$1$5
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LJII;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LJII = (C845903Cc) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 388));
            }
            C19461010yD c19461010yD4 = this.LJ;
            if (c19461010yD4 != null) {
                c19461010yD4.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.FollowerListUserLabelCellBlock$init$1$7
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LJIIIIZZ;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LJIIIIZZ = (C845903Cc) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 389));
            }
            C19461010yD c19461010yD5 = this.LJ;
            if (c19461010yD5 != null) {
                c19461010yD5.LIZIZ(lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.FollowerListUserLabelCellBlock$init$1$9
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C19460910yC) obj).LJIIIZ;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C19460910yC) obj).LJIIIZ = (C103O) obj2;
                    }
                }, new ALambdaS922S0100000_38(this, 385));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIJJI() {
        /*
            r7 = this;
            T extends X.10yX r0 = r7.LJII
            r2 = 0
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.profile.model.User r3 = r0.LIZ
            if (r3 == 0) goto Lbb
            int r4 = r3.getFollowStatus()
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.0i3n r1 = r0.LJIIIZ()
            java.lang.String r0 = "fans"
            java.lang.String r0 = r1.LIZIZ(r3, r0)
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L23
            boolean r5 = kotlin.text.StringsKt.isBlank(r0)
            if (r5 == 0) goto L5c
        L23:
            int r0 = r3.getFollowStatus()
            r5 = 2
            if (r0 != r5) goto L5f
            X.10yD r0 = r7.LJ
            if (r0 == 0) goto L5d
            X.10yC r0 = r0.LIZ()
            if (r0 == 0) goto L5d
            kotlin.Pair<java.lang.Boolean, java.lang.String> r0 = r0.LJ
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
        L3e:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5f
            X.10yD r0 = r7.LJ
            if (r0 == 0) goto L5a
            X.10yC r0 = r0.LIZ()
            if (r0 == 0) goto L5a
            kotlin.Pair<java.lang.Boolean, java.lang.String> r0 = r0.LJ
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L5c
        L5a:
            java.lang.String r0 = ""
        L5c:
            return r0
        L5d:
            r0 = r2
            goto L3e
        L5f:
            if (r4 == r1) goto L63
            if (r4 != r5) goto L87
        L63:
            java.lang.String r0 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZLLL(r3)
            int r0 = r0.length()
            if (r0 <= 0) goto L87
            android.view.View r0 = r7.LIZ
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r2 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r0 = r3.getNickname()
            r1[r6] = r0
            r0 = 2131833302(0x7f1131d6, float:1.9299682E38)
            java.lang.String r0 = r2.getString(r0, r1)
            return r0
        L87:
            M extends X.10xs r0 = r7.LIZIZ
            X.10yJ r0 = (X.C19461610yJ) r0
            if (r0 == 0) goto Laa
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LIZIZ
        L8f:
            java.lang.String r0 = X.AbstractC19460410y7.LIZLLL(r3, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lac
            if (r4 == r1) goto Lac
            if (r4 == r5) goto Lac
            M extends X.10xs r0 = r7.LIZIZ
            X.10yJ r0 = (X.C19461610yJ) r0
            if (r0 == 0) goto La5
            java.util.Map<java.lang.String, java.lang.String> r2 = r0.LIZIZ
        La5:
            java.lang.String r0 = X.AbstractC19460410y7.LIZLLL(r3, r2)
            return r0
        Laa:
            r0 = r2
            goto L8f
        Lac:
            java.lang.String r0 = r3.getSignature()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5a
            java.lang.String r0 = r3.getSignature()
            return r0
        Lbb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.refactor.blocks.FollowerListUserLabelCellBlock.LJIIJJI():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock
    public final void LJIIIZ(C19463010yX data) {
        User user;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(data, "data");
        String strLJIIJJI = LJIIJJI();
        TextView textView = this.LJIIIZ;
        T t2 = this.LJII;
        if (t2 != 0) {
            user = t2.LIZ;
        } else {
            user = null;
        }
        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
        String strLIZIZ = anonymousClass1164.LJIIIZ().LIZIZ(user, "fans");
        boolean z = false;
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = anonymousClass1164.LJIJI().LJII();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f060198);
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.LJIIIZ.setText(strLJIIJJI);
        TextView textView2 = this.LJIIIZ;
        if (strLJIIJJI == null || StringsKt__StringsKt.isBlank(strLJIIJJI)) {
            z = true;
        }
        ViewExtentionKt.LIZIZ(textView2, !z);
        C19461010yD c19461010yD = this.LJ;
        if (c19461010yD != null) {
            c19461010yD.LIZJ(AFLambdaS396S0000000_38.get$arr$(195));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowerListUserLabelCellBlock(View view, C19461610yJ config) {
        super(view, config);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public final void LJIILIIL(String str, C845903Cc c845903Cc) {
        C19463010yX c19463010yX;
        if (c845903Cc == null || (c19463010yX = this.LJII) == null || !Intrinsics.areEqual(c845903Cc.LIZ, c19463010yX.LIZ.getUid())) {
            return;
        }
        if (Intrinsics.areEqual(str, "not_see_daily")) {
            C192188100p.LIZIZ(c19463010yX.LIZ, 2, c845903Cc.LIZIZ);
        } else if (!Intrinsics.areEqual(str, "not_show_daily")) {
            return;
        } else {
            C192188100p.LIZIZ(c19463010yX.LIZ, 1, c845903Cc.LIZIZ);
        }
        if (!Intrinsics.areEqual(this.LJIIIZ.getText(), LJIIJJI())) {
            LJIIL();
        }
        LJIIIZ(c19463010yX);
    }

    public final void LJIILJJIL(String str, C968130bBw c968130bBw) {
        C19463010yX c19463010yX;
        if (c968130bBw == null || (c19463010yX = this.LJII) == null || !Intrinsics.areEqual(c968130bBw.LIZ, c19463010yX.LIZ.getUid())) {
            return;
        }
        if (Intrinsics.areEqual(str, "user_not_see")) {
            c19463010yX.LIZ.userNotSee = c968130bBw.LIZIZ;
        } else if (!Intrinsics.areEqual(str, "user_not_show")) {
            return;
        } else {
            c19463010yX.LIZ.userNotShow = c968130bBw.LIZIZ;
        }
        if (!Intrinsics.areEqual(this.LJIIIZ.getText(), LJIIJJI())) {
            LJIIL();
        }
        LJIIIZ(c19463010yX);
    }
}
