package com.ss.android.ugc.aweme.top.right;

import X.C0XW1;
import X.C1138830fdG;
import X.C20517915Ag;
import X.C20524115Cq;
import X.InterfaceC853660XUb;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageOptimize;
import com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyMobHelperService;
import com.ss.android.ugc.aweme.goldbooster_api.LuckyMobHelperServiceDowngradeImpl;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LuckyBagEntrance extends C20517915Ag {
    public final Lazy c;

    @Override // X.C20517915Ag
    public final String LJ() {
        return "福袋";
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final C20524115Cq LIZ() {
        return new C20524115Cq(R.drawable.__res_0x7f08493c, R.drawable.__res_0x7f08493c, false, false, 12);
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        ILuckyMobHelperService iLuckyMobHelperServiceLIZ;
        View viewZ1;
        ImageView imageViewKG;
        String value;
        BehaviorSubject<String> behaviorSubjectSkyChangeSubject;
        ITopRightEntranceService iTopRightEntranceServiceLIZ = TopRightEntranceServiceDummy.LIZ();
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility != null && (imageViewKG = topCornerAbility.kG(LJI())) != null) {
            if (iTopRightEntranceServiceLIZ != null && (behaviorSubjectSkyChangeSubject = iTopRightEntranceServiceLIZ.skyChangeSubject()) != null) {
                value = behaviorSubjectSkyChangeSubject.getValue();
            } else {
                value = null;
            }
            C1138830fdG.LIZ(imageViewKG, value);
            iTopRightEntranceServiceLIZ.setEntranceBtnView(imageViewKG);
        }
        InterfaceC853660XUb topCornerAbility2 = EzHomePage.getTopCornerAbility();
        if (topCornerAbility2 != null && (viewZ1 = topCornerAbility2.z1(LJI())) != null) {
            TaskPageOptimize taskPageOptimize = TaskPageOptimize.a;
            TaskPageOptimize.LIZIZ(viewZ1);
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILuckyMobHelperService.class, false);
        if (serviceFromMap != null) {
            iLuckyMobHelperServiceLIZ = (ILuckyMobHelperService) serviceFromMap;
        } else {
            iLuckyMobHelperServiceLIZ = LuckyMobHelperServiceDowngradeImpl.LIZ();
        }
        iLuckyMobHelperServiceLIZ.sendLuckyBagShowIconMob();
        ((IHomeEntranceMobService) this.c.getValue()).mobEntranceTopRightEvent("home_page_lucky_bag");
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GoldBoosterDowngradeImpl.LIZ().onMoneyEntranceClick(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuckyBagEntrance(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(527));
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        ObjectAnimator objectAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(view, "view");
        Integer numValueOf = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.5f);
            } else {
                if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                    return false;
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.5f, 1.0f);
            }
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat.start();
                return false;
            }
            return false;
        }
        return false;
    }
}
