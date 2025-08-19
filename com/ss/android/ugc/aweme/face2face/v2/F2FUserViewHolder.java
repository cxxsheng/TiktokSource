package com.ss.android.ugc.aweme.face2face.v2;

import X.C19315810an;
import X.C782010UfE;
import X.InterfaceC562310Luk;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowUserBlock;
import com.ss.android.ugc.aweme.face2face.viewmodel.F2fFollowWaitViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2FUserViewHolder extends BaseF2FUserViewHolder {
    public final Lazy c;
    public final Lazy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FUserViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(itemView, 292));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 293));
    }

    @Override // com.ss.android.ugc.aweme.face2face.v2.BaseF2FUserViewHolder
    public final void h2(Face2FaceUser face2FaceUser) {
        User user;
        String uid;
        FragmentActivity fragmentActivity;
        super.h2(face2FaceUser);
        if (face2FaceUser != null && (user = face2FaceUser.user) != null && (uid = user.getUid()) != null && uid.length() != 0 && true && uid != null) {
            if (C19315810an.LJFF(user) && !Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.c.getValue();
                if (lottieAnimationView != null) {
                    lottieAnimationView.setProgress(0.0f);
                }
                ImageView imageView = (ImageView) this.c.getValue();
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            } else {
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.c.getValue();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setProgress(1.0f);
                }
                ImageView imageView2 = (ImageView) this.c.getValue();
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
            ((Face2FaceFollowUserBlock) this.d.getValue()).g = "f2f";
            Context context = this.itemView.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                F2fFollowWaitViewModel f2fFollowWaitViewModelLIZ = C782010UfE.LIZ(fragmentActivity);
                ((Face2FaceFollowUserBlock) this.d.getValue()).f = f2fFollowWaitViewModelLIZ;
                User userYk1 = f2fFollowWaitViewModelLIZ.Yk1(uid);
                if (userYk1 != null) {
                    user = userYk1;
                }
                ((Face2FaceFollowUserBlock) this.d.getValue()).LIZ(user, new InterfaceC562310Luk() { // from class: X.0lx4
                    @Override // X.InterfaceC562310Luk
                    public final int LIZ(User user2) {
                        return 0;
                    }
                });
            }
        }
    }
}
