package com.ss.android.ugc.aweme.userview.avatar;

import X.AbstractC19373610k7;
import X.AbstractC19374210kD;
import X.C0G0D;
import X.C1856900yJR;
import X.C1856920yJT;
import X.C19368510jI;
import X.C19372910k0;
import X.C19373010k1;
import X.C19373210k3;
import X.C19373310k4;
import X.C19373710k8;
import X.C19373810k9;
import X.C19373910kA;
import X.C19374010kB;
import X.C19374410kF;
import X.C1FIV;
import X.C556800Llr;
import X.C939730aS8;
import X.InterfaceC19370910jg;
import X.InterfaceC19372810jz;
import X.InterfaceC19373110k2;
import X.InterfaceC19374110kC;
import X.InterfaceC880170YYa;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class UserAvatarUI extends AbstractC19374210kD<InterfaceC19372810jz, C19373010k1, InterfaceC19373110k2, C19373210k3, InterfaceC19370910jg> {
    public final Lazy d;

    @Override // X.AbstractC19374210kD, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJ() {
        User userLIZ;
        int i;
        if (LIZ().LIZJ != null) {
            InterfaceC19373110k2 interfaceC19373110k2LIZIZ = LIZIZ();
            if (interfaceC19373110k2LIZIZ != null) {
                userLIZ = C19372910k0.LIZ(interfaceC19373110k2LIZIZ);
            } else {
                userLIZ = null;
            }
            C1FIV c1fiv = (C1FIV) this.d.getValue();
            if (c1fiv != null) {
                c1fiv.LIZ(userLIZ);
            }
            C939730aS8.LIZIZ(userLIZ, ((InterfaceC19372810jz) this.b).getLiveBorder());
            DuxImageView liveTag = ((InterfaceC19372810jz) this.b).getLiveTag();
            if (liveTag != null) {
                if (C939730aS8.LIZ(userLIZ)) {
                    i = R.drawable.__res_0x7f08520d;
                } else {
                    i = R.drawable.__res_0x7f085207;
                }
                liveTag.setBackgroundResource(i);
                return;
            }
            return;
        }
        LiveCircleView liveBorder = ((InterfaceC19372810jz) this.b).getLiveBorder();
        if (liveBorder != null) {
            liveBorder.setVisibility(8);
        }
        DuxImageView liveTag2 = ((InterfaceC19372810jz) this.b).getLiveTag();
        if (liveTag2 == null) {
            return;
        }
        liveTag2.setVisibility(8);
    }

    public final UserVerify LJI() {
        UrlModel avatarMedium;
        InterfaceC19373110k2 interfaceC19373110k2LIZIZ = LIZIZ();
        if (interfaceC19373110k2LIZIZ == null) {
            return null;
        }
        AbstractC19373610k7 abstractC19373610k7 = LIZ().LIZ;
        if (Intrinsics.areEqual(abstractC19373610k7, C19373810k9.LIZ)) {
            avatarMedium = interfaceC19373110k2LIZIZ.getAvatarThumb();
        } else if (Intrinsics.areEqual(abstractC19373610k7, C19373710k8.LIZ)) {
            avatarMedium = interfaceC19373110k2LIZIZ.getAvatarMedium();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return new UserVerify(avatarMedium, interfaceC19373110k2LIZIZ.getCustomVerify(), interfaceC19373110k2LIZIZ.getEnterpriseVerifyReason(), Integer.valueOf(interfaceC19373110k2LIZIZ.LIZ()), interfaceC19373110k2LIZIZ.LIZLLL(), interfaceC19373110k2LIZIZ.LIZIZ());
    }

    public final InterfaceC19374110kC LJII() {
        Iterator<T> it = LIZ().LIZIZ.iterator();
        while (true) {
            Boolean boolValueOf = null;
            if (!it.hasNext()) {
                return null;
            }
            Object next = it.next();
            if (next instanceof C1856920yJT) {
                AvatarImageWithVerify avatarImageWithVerify = ((InterfaceC19372810jz) this.b).getAvatarImageWithVerify();
                if (avatarImageWithVerify != null) {
                    UserVerify userVerifyLJI = LJI();
                    boolean z = false;
                    if (userVerifyLJI != null) {
                        InterfaceC880170YYa[] interfaceC880170YYaArr = AvatarImageWithVerify.f8666m;
                        int i = 0;
                        while (true) {
                            if (interfaceC880170YYaArr[i].LIZIZ(avatarImageWithVerify, userVerifyLJI)) {
                                z = true;
                                break;
                            }
                            i++;
                            if (i >= 6) {
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    return C19374010kB.LIZ;
                }
            } else if (next instanceof C1856900yJR) {
                C19373310k4 c19373310k4 = LIZJ().LIZIZ;
                if (c19373310k4 != null) {
                    boolValueOf = Boolean.valueOf(c19373310k4.LIZ);
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    return C19373910kA.LIZ;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // X.AbstractC19374210kD
    public final void onCreate() {
        super.onCreate();
        C556800Llr.LIZ(this.c.LJFF(), this.a.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.userview.avatar.UserAvatarUI$observeConfigChanged$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19373010k1) obj).LIZIZ;
            }
        }, new ALambdaS922S0100000_38(this, 964));
        C556800Llr.LIZ(this.c.LJFF(), this.a.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.userview.avatar.UserAvatarUI$observeConfigChanged$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19373010k1) obj).LIZJ;
            }
        }, new ALambdaS922S0100000_38(this, 965));
        C556800Llr.LIZ(LIZLLL(), this.a.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.userview.avatar.UserAvatarUI$observeStateChanged$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19373210k3) obj).LIZ;
            }
        }, new ALambdaS922S0100000_38(this, 966));
        C556800Llr.LIZ(LIZLLL(), this.a.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.userview.avatar.UserAvatarUI$observeStateChanged$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19373210k3) obj).LIZIZ;
            }
        }, new ALambdaS922S0100000_38(this, 967));
        AvatarImageWithVerify avatarImageWithVerify = ((InterfaceC19372810jz) this.b).getAvatarImageWithVerify();
        if (avatarImageWithVerify != null) {
            avatarImageWithVerify.LJ();
        }
        Function1<C19374410kF<C19373210k3, InterfaceC19373110k2, C19373010k1>, Unit> function1LIZ = this.c.LIZ();
        if (function1LIZ != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, this.b.asView(), new ALambdaS511S0200000_38((Function1) function1LIZ, (Function1<? super C19374410kF<C19373210k3, InterfaceC19373110k2, C19373010k1>, Unit>) this, (UserAvatarUI) 164));
        }
    }

    public final void LJFF(boolean z) {
        AvatarImageWithVerify avatarImageWithVerify;
        AvatarImageWithVerify avatarImageWithVerify2 = ((InterfaceC19372810jz) this.b).getAvatarImageWithVerify();
        if (avatarImageWithVerify2 != null) {
            avatarImageWithVerify2.setUserData(LJI());
        }
        if (!z && (avatarImageWithVerify = ((InterfaceC19372810jz) this.b).getAvatarImageWithVerify()) != null) {
            avatarImageWithVerify.LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAvatarUI(C19368510jI context, InterfaceC19372810jz view, InterfaceC19370910jg logic) {
        super(context, view, logic);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 1027));
    }
}
