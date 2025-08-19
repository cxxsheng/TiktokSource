package com.ss.android.ugc.aweme.im.face2face.group.tools;

import X.C1381790lx8;
import X.InterfaceC1382030lxW;
import X.InterfaceC1382070lxa;
import X.InterfaceC1382080lxb;
import X.InterfaceC562330Lum;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock;
import com.ss.android.ugc.aweme.im.face2face.group.ui.Face2FaceViewHolderFollowBtn;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Face2FaceFollowUserBlock implements Observer<FollowStatus> {
    public final InterfaceC1382030lxW a;
    public final InterfaceC562330Lum b;
    public final FragmentActivity c;
    public User d;
    public InterfaceC1382070lxa e;
    public InterfaceC1382080lxb f;
    public String g;
    public boolean h;
    public int i;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FollowStatus followStatus = (FollowStatus) obj;
        if (followStatus != null) {
            String userId = followStatus.getUserId();
            User user = this.d;
            Intrinsics.checkNotNull(user);
            if (TextUtils.equals(userId, user.getUid())) {
                InterfaceC1382030lxW interfaceC1382030lxW = this.a;
                if (interfaceC1382030lxW instanceof Face2FaceViewHolderFollowBtn) {
                    ((Face2FaceViewHolderFollowBtn) interfaceC1382030lxW).setMFollowRequestStatus(followStatus.getFollowReqStatus());
                }
                this.a.LJIIIZ(followStatus.getFollowStatus(), followStatus.getFollowerStatus());
                User user2 = this.d;
                Intrinsics.checkNotNull(user2);
                user2.setFollowStatus(followStatus.getFollowStatus());
            }
        }
    }

    public Face2FaceFollowUserBlock(Face2FaceViewHolderFollowBtn mView, C1381790lx8 c1381790lx8) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.a = mView;
        this.b = c1381790lx8;
        this.g = "face_to_face";
        Activity activity = ViewUtils.getActivity(mView.getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.c = (FragmentActivity) activity;
        Intrinsics.checkNotNull(mView, "null cannot be cast to non-null type android.view.View");
        mView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0lxU
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Object obj = this.a.a;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
                ((View) obj).removeOnAttachStateChangeListener(this);
                Face2FaceFollowUserBlock face2FaceFollowUserBlock = this.a;
                if (face2FaceFollowUserBlock.d == null) {
                    return;
                }
                C556160Lkp.LIZ.LIZIZ(face2FaceFollowUserBlock);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final com.ss.android.ugc.aweme.profile.model.User r8, X.InterfaceC562340Lun r9) {
        /*
            r7 = this;
            X.0lxS r9 = (X.C1381990lxS) r9
            androidx.fragment.app.FragmentActivity r3 = r9.LIZ
            X.0lxc r6 = r9.LIZIZ
            r2 = 0
            r5 = 2
            r0 = 1
            if (r8 == 0) goto L8b
            int r4 = r8.getFollowStatus()
            if (r4 == 0) goto L7d
            r1 = 2131833787(0x7f1133bb, float:1.9300666E38)
            if (r4 == r0) goto L6b
            if (r4 == r5) goto L55
            r0 = 4
            if (r4 != r0) goto L8b
            boolean r0 = X.C19315810an.LJIIIIZZ(r8)
            if (r0 == 0) goto L8d
            boolean r0 = X.C19315810an.LJIIJ(r8)
            if (r0 != 0) goto L8d
            boolean r0 = X.C19315810an.LJIIJJI(r8)
            if (r0 == 0) goto L8d
        L2d:
            r6 = 2
        L2e:
            X.0lxb r0 = r7.f
            if (r0 == 0) goto L3a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel r0 = (com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel) r0
            r0.jf1(r8)
        L3a:
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            X.10ZF r4 = r0.getXPlanService()
            androidx.fragment.app.FragmentActivity r3 = r7.c
            int r0 = r8.getFollowStatus()
            if (r0 != r5) goto L4b
            r2 = 1
        L4b:
            X.0mOc r1 = new X.0mOc
            r1.<init>()
            r0 = 0
            r4.LIZLLL(r3, r2, r1, r0)
        L54:
            return
        L55:
            if (r6 == 0) goto L5d
            boolean r0 = r6.LIZ()
            if (r0 != 0) goto L54
        L5d:
            if (r3 == 0) goto L54
            java.lang.String r0 = r3.getString(r1)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r3, r0, r2)
            r0.show()
            return
        L6b:
            boolean r0 = X.C19315810an.LJ(r8)
            if (r0 != 0) goto L2d
            java.lang.String r0 = r3.getString(r1)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r3, r0, r2)
            r0.show()
            return
        L7d:
            boolean r0 = X.C19315810an.LJFF(r8)
            if (r0 == 0) goto L8b
            boolean r0 = X.C19315810an.LJIIJJI(r8)
            if (r0 == 0) goto L8b
            r6 = 1
            goto L2e
        L8b:
            r6 = 0
            goto L2e
        L8d:
            r0 = 2131833790(0x7f1133be, float:1.9300672E38)
            java.lang.String r0 = r3.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r3, r0, r2)
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock.LIZ(com.ss.android.ugc.aweme.profile.model.User, X.0Lun):void");
    }
}
