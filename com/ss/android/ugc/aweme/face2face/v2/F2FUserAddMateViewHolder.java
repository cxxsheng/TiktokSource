package com.ss.android.ugc.aweme.face2face.v2;

import X.C08CP;
import X.C103Q;
import X.C19315810an;
import X.C19345910fe;
import X.C19360110hw;
import X.C19366610iz;
import X.C19368510jI;
import X.C19512111Fk;
import X.C1DCZ;
import X.C382720Esl;
import X.C556160Lkp;
import X.C782010UfE;
import X.InterfaceC19312310aE;
import X.InterfaceC19367210j5;
import X.InterfaceC19374710kI;
import X.InterfaceC562310Luk;
import Y.AObjectS166S0100000_29;
import Y.AObjectS320S0100000_29;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowUserBlock;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.face2face.v2.experiment.F2FAddMateExperiment;
import com.ss.android.ugc.aweme.face2face.viewmodel.F2fFollowWaitViewModel;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userview.mate.AddMateStateType;
import com.ss.ugc.aweme.MateRelationStructData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes24.dex */
public final class F2FUserAddMateViewHolder extends BaseF2FUserViewHolder {
    public final View c;
    public final LifecycleOwner d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public AddMateStateType j;
    public final Function1<? super List<? extends Face2FaceUser>, Unit> k;
    public MateRelationStructData l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f9725m;
    public Integer n;
    public final InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> o;

    @Override // com.ss.android.ugc.aweme.face2face.v2.BaseF2FUserViewHolder
    public final Function1<List<? extends Face2FaceUser>, Unit> i2() {
        return this.k;
    }

    public final MateButton j2() {
        return (MateButton) this.h.getValue();
    }

    public final F2FUserViewModel k2() {
        return (F2FUserViewModel) this.e.getValue();
    }

    public final F2FUserViewHolderFollowButton l2() {
        return (F2FUserViewHolderFollowButton) this.f.getValue();
    }

    public final void o2() {
        j2().setVisibility(8);
        ((View) this.i.getValue()).setVisibility(8);
    }

    public final float m2() {
        String uid;
        MateButton mateButtonJ2;
        User user;
        User userCl1;
        F2FUserViewModel f2FUserViewModelK2 = k2();
        String uid2 = null;
        if (f2FUserViewModelK2 != null && (userCl1 = f2FUserViewModelK2.cl1()) != null) {
            uid = userCl1.getUid();
        } else {
            uid = null;
        }
        Face2FaceUser face2FaceUser = this.a;
        if (face2FaceUser != null && (user = face2FaceUser.user) != null) {
            uid2 = user.getUid();
        }
        if (Intrinsics.areEqual(uid, uid2) && (mateButtonJ2 = j2()) != null && mateButtonJ2.getVisibility() == 0) {
            return 1.0f;
        }
        return 0.0f;
    }

    public final void p2() {
        User user;
        boolean zNeedShowAddMateButton;
        User user2;
        FragmentActivity fragmentActivity;
        Face2FaceUser face2FaceUser = this.a;
        User user3 = null;
        if (face2FaceUser != null) {
            user = face2FaceUser.user;
        } else {
            user = null;
        }
        if (!((Boolean) F2FAddMateExperiment.LIZ.getValue()).booleanValue()) {
            zNeedShowAddMateButton = false;
        } else {
            zNeedShowAddMateButton = C19512111Fk.LIZIZ.needShowAddMateButton(user);
        }
        if (zNeedShowAddMateButton) {
            Face2FaceUser face2FaceUser2 = this.a;
            if (face2FaceUser2 != null) {
                user3 = face2FaceUser2.user;
            }
            F2FUserViewHolderFollowButton f2FUserViewHolderFollowButtonL2 = l2();
            if (f2FUserViewHolderFollowButtonL2 != null) {
                f2FUserViewHolderFollowButtonL2.setVisibility(8);
            }
            if (C1DCZ.LIZIZ.LIZ().LJI(user3, "f2f_add_mate")) {
                o2();
                return;
            }
            InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> interfaceC19374710kI = this.o;
            if (interfaceC19374710kI != null) {
                interfaceC19374710kI.LIZIZ(new C19360110hw(user3));
            }
            j2().setAlpha(m2());
            ((View) this.i.getValue()).setAlpha(m2());
            return;
        }
        Face2FaceUser face2FaceUser3 = this.a;
        if (face2FaceUser3 == null || (user2 = face2FaceUser3.user) == null) {
            return;
        }
        o2();
        String uid = user2.getUid();
        if (uid == null || uid.length() == 0) {
            return;
        }
        if (C19315810an.LJFF(user2) && !Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
            F2FUserViewHolderFollowButton f2FUserViewHolderFollowButtonL22 = l2();
            if (f2FUserViewHolderFollowButtonL22 != null) {
                f2FUserViewHolderFollowButtonL22.setProgress(0.0f);
            }
            F2FUserViewHolderFollowButton f2FUserViewHolderFollowButtonL23 = l2();
            if (f2FUserViewHolderFollowButtonL23 != null) {
                f2FUserViewHolderFollowButtonL23.setVisibility(0);
            }
        } else {
            F2FUserViewHolderFollowButton f2FUserViewHolderFollowButtonL24 = l2();
            if (f2FUserViewHolderFollowButtonL24 != null) {
                f2FUserViewHolderFollowButtonL24.setProgress(1.0f);
            }
            F2FUserViewHolderFollowButton f2FUserViewHolderFollowButtonL25 = l2();
            if (f2FUserViewHolderFollowButtonL25 != null) {
                f2FUserViewHolderFollowButtonL25.setVisibility(8);
            }
        }
        ((Face2FaceFollowUserBlock) this.g.getValue()).g = "f2f";
        Context context = this.c.getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return;
        }
        F2fFollowWaitViewModel f2fFollowWaitViewModelLIZ = C782010UfE.LIZ(fragmentActivity);
        ((Face2FaceFollowUserBlock) this.g.getValue()).f = f2fFollowWaitViewModelLIZ;
        User userYk1 = f2fFollowWaitViewModelLIZ.Yk1(uid);
        if (userYk1 != null) {
            user2 = userYk1;
        }
        ((Face2FaceFollowUserBlock) this.g.getValue()).LIZ(user2, new InterfaceC562310Luk() { // from class: X.0mab
            @Override // X.InterfaceC562310Luk
            public final int LIZ(User user4) {
                return 0;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.face2face.v2.BaseF2FUserViewHolder
    public final void h2(Face2FaceUser face2FaceUser) {
        int mateStatus;
        int mateApplyForward;
        Integer numValueOf;
        User user;
        User user2;
        User user3;
        MateRelationStructData mateRelation;
        User user4;
        MateRelationStructData mateRelation2;
        User user5;
        MateRelationStructData mateRelation3;
        super.h2(face2FaceUser);
        MateRelationStructData mateRelationStructData = new MateRelationStructData();
        int mateApplyReverse = 0;
        if (face2FaceUser != null && (user5 = face2FaceUser.user) != null && (mateRelation3 = user5.getMateRelation()) != null) {
            mateStatus = mateRelation3.getMateStatus();
        } else {
            mateStatus = 0;
        }
        mateRelationStructData.setMateStatus(mateStatus);
        if (face2FaceUser != null && (user4 = face2FaceUser.user) != null && (mateRelation2 = user4.getMateRelation()) != null) {
            mateApplyForward = mateRelation2.getMateApplyForward();
        } else {
            mateApplyForward = 0;
        }
        mateRelationStructData.setMateApplyForward(mateApplyForward);
        if (face2FaceUser != null && (user3 = face2FaceUser.user) != null && (mateRelation = user3.getMateRelation()) != null) {
            mateApplyReverse = mateRelation.getMateApplyReverse();
        }
        mateRelationStructData.setMateApplyReverse(mateApplyReverse);
        this.l = mateRelationStructData;
        Integer numValueOf2 = null;
        if (face2FaceUser != null && (user2 = face2FaceUser.user) != null) {
            numValueOf = Integer.valueOf(user2.getFollowStatus());
        } else {
            numValueOf = null;
        }
        this.f9725m = numValueOf;
        if (face2FaceUser != null && (user = face2FaceUser.user) != null) {
            numValueOf2 = Integer.valueOf(user.getFollowerStatus());
        }
        this.n = numValueOf2;
        p2();
    }

    @Override // com.ss.android.ugc.aweme.face2face.v2.BaseF2FUserViewHolder
    public final void onPageSelected(int i) {
        String uid;
        MateButton mateButtonJ2;
        AddMateStateType addMateStateType;
        String uid2;
        User user;
        User user2;
        User userCl1;
        F2FUserViewModel f2FUserViewModelK2 = k2();
        String uid3 = null;
        if (f2FUserViewModelK2 != null && (userCl1 = f2FUserViewModelK2.cl1()) != null) {
            uid = userCl1.getUid();
        } else {
            uid = null;
        }
        Face2FaceUser face2FaceUser = this.a;
        if (face2FaceUser != null && (user2 = face2FaceUser.user) != null) {
            uid3 = user2.getUid();
        }
        if (Intrinsics.areEqual(uid, uid3) && (mateButtonJ2 = j2()) != null && mateButtonJ2.getVisibility() == 0 && (addMateStateType = this.j) != null) {
            int i2 = C19366610iz.LIZ;
            Face2FaceUser face2FaceUser2 = this.a;
            if (face2FaceUser2 == null || (user = face2FaceUser2.user) == null || (uid2 = user.getUid()) == null) {
                uid2 = "";
            }
            C19366610iz.LIZIZ(addMateStateType, uid2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0lxp] */
    public F2FUserAddMateViewHolder(View rootView, LifecycleOwner lifecycleOwner, String str) {
        CoroutineScope viewModelScope;
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.c = rootView;
        this.d = lifecycleOwner;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 251));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 290));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 291));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 288));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 289));
        this.k = new ALambdaS913S0100000_29(this, 318);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS897S0100000_13(this, 140)), new AObjectS166S0100000_29(this, 125));
        iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS897S0100000_13(this, 141)), new AObjectS166S0100000_29(this, 126));
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(this, 142)), new AObjectS166S0100000_29(this, NitaOptAB.OPEN_ALL));
        C382720Esl c382720EslLIZ = C1DCZ.LIZIZ.LIZIZ().LIZ();
        C103Q c103q = new C103Q(lifecycleOwner, "F2FUserAddMateViewHolder");
        c103q.LIZJ = true;
        c382720EslLIZ.LIZ(c103q, new AObjectS320S0100000_29(this, 6));
        F2FUserViewModel f2FUserViewModelK2 = k2();
        if (f2FUserViewModelK2 != null && (viewModelScope = ViewModelKt.getViewModelScope(f2FUserViewModelK2)) != null) {
            BuildersKt__Builders_commonKt.launch$default(viewModelScope, null, null, new F2FUserAddMateViewHolder$initObserver$9(this, null), 3, null);
        }
        Context context = rootView.getContext();
        Intrinsics.checkNotNull(context);
        C19368510jI c19368510jI = new C19368510jI(context, lifecycleOwner);
        AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
        addMateExtraParams.LJIIIIZZ = "face_to_face";
        addMateExtraParams.LJIIIZ = "face_to_face";
        addMateExtraParams.LJIIJ = str;
        int i = C19366610iz.LIZ;
        MateButton mateButtonJ2 = j2();
        Intrinsics.checkNotNullExpressionValue(mateButtonJ2, "<get-addMateBtn>(...)");
        this.o = C19366610iz.LIZ(c19368510jI, mateButtonJ2, addMateExtraParams, new InterfaceC19312310aE() { // from class: X.0lxp
            @Override // X.InterfaceC19312310aE
            public final void onDialogDismiss() {
                F2FUserViewModel f2FUserViewModelK22 = this.LIZ.k2();
                if (f2FUserViewModelK22 != null) {
                    f2FUserViewModelK22.f9726m.setValue(Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC19312310aE
            public final void onDialogShow() {
                F2FUserViewModel f2FUserViewModelK22 = this.LIZ.k2();
                if (f2FUserViewModelK22 != null) {
                    f2FUserViewModelK22.f9726m.setValue(Boolean.TRUE);
                }
            }
        }, new ALambdaS913S0100000_29(this, 317), new ALambdaS844S0100000_13(this, 250));
    }
}
