package com.ss.android.ugc.aweme.face2face.ui;

import X.C08CP;
import X.C10ZF;
import X.C1381680lwx;
import X.C556160Lkp;
import X.InterfaceC1381670lww;
import X.InterfaceC1382030lxW;
import X.InterfaceC1382050lxY;
import X.InterfaceC562290Lui;
import X.InterfaceC562310Luk;
import Y.ACListenerS14S0300000_13;
import Y.AObjectS320S0100000_29;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.face2face.F2fMob;
import com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowUserBlock;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;

/* loaded from: classes24.dex */
public final class Face2FaceFollowUserBlock implements Observer<FollowStatus> {
    public final InterfaceC1382030lxW a;
    public final FragmentActivity b;
    public final InterfaceC562290Lui c;
    public User d;
    public InterfaceC1381670lww e;
    public InterfaceC1382050lxY f;
    public String g = "face_to_face";
    public boolean h;
    public int i;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FollowStatus followStatus = (FollowStatus) obj;
        if (followStatus != null && TextUtils.equals(followStatus.getUserId(), this.d.getUid())) {
            InterfaceC1382030lxW interfaceC1382030lxW = this.a;
            if (interfaceC1382030lxW instanceof Face2FaceViewHolderFollowBtn) {
                ((Face2FaceViewHolderFollowBtn) interfaceC1382030lxW).setMFollowRequestStatus(followStatus.getFollowReqStatus());
            }
            this.a.LJIIIZ(followStatus.getFollowStatus(), followStatus.getFollowerStatus());
            this.d.setFollowStatus(followStatus.getFollowStatus());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Face2FaceFollowUserBlock(InterfaceC1382030lxW interfaceC1382030lxW, C1381680lwx c1381680lwx) {
        this.a = interfaceC1382030lxW;
        this.b = (FragmentActivity) ViewUtils.getActivity(interfaceC1382030lxW.getContext());
        this.c = c1381680lwx;
        if (interfaceC1382030lxW instanceof View) {
            ((View) interfaceC1382030lxW).addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0lxV
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    ((View) this.a.a).removeOnAttachStateChangeListener(this);
                    Face2FaceFollowUserBlock face2FaceFollowUserBlock = this.a;
                    if (face2FaceFollowUserBlock.d == null) {
                        return;
                    }
                    C556160Lkp.LIZ.LIZIZ(face2FaceFollowUserBlock);
                }
            });
        }
    }

    public final void LIZIZ(final User user, InterfaceC562310Luk interfaceC562310Luk) {
        final int iLIZ = interfaceC562310Luk.LIZ(user);
        boolean z = true;
        if (iLIZ != 0 && iLIZ != 1 && iLIZ != 2) {
            return;
        }
        InterfaceC1382050lxY interfaceC1382050lxY = this.f;
        if (interfaceC1382050lxY != null) {
            interfaceC1382050lxY.jf1(user);
        }
        C10ZF xPlanService = IMProxy.get().getXPlanService();
        FragmentActivity fragmentActivity = this.b;
        if (user.getFollowStatus() != 2) {
            z = false;
        }
        xPlanService.LIZLLL(fragmentActivity, z, new Runnable() { // from class: X.0mOb
            @Override // java.lang.Runnable
            public final void run() {
                int i;
                int i2;
                String enterMethod;
                String str;
                int i3;
                int iLIZ2;
                int i4;
                String enterFrom;
                int i5;
                Intent intent;
                final Face2FaceFollowUserBlock face2FaceFollowUserBlock = this.a;
                final User user2 = user;
                int i6 = iLIZ;
                face2FaceFollowUserBlock.getClass();
                if (!C19315810an.LJFF(user2) && !C19315810an.LJIIJJI(user2)) {
                    return;
                }
                if (user2.isSecret() && !C19315810an.LJ(user2)) {
                    i = 4;
                } else if (!C19315810an.LJIIJ(user2) && !C19315810an.LJIIJJI(user2)) {
                    i = 1;
                } else {
                    i = 2;
                }
                InterfaceC1382030lxW interfaceC1382030lxW = face2FaceFollowUserBlock.a;
                int iLIZ3 = 0;
                if (user2.getFollowerStatus() == 1) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                interfaceC1382030lxW.LJIIIZ(i, i2);
                user2.setFollowStatus(i);
                int followerStatus = user2.getFollowerStatus();
                String uid = user2.getUid();
                if (followerStatus == 0) {
                    str = "single";
                    enterMethod = "face_to_face_follow";
                } else {
                    InterfaceC562290Lui interfaceC562290Lui = face2FaceFollowUserBlock.c;
                    if (interfaceC562290Lui != null && !TextUtils.isEmpty(interfaceC562290Lui.getEnterMethod())) {
                        enterMethod = interfaceC562290Lui.getEnterMethod();
                    } else {
                        enterMethod = "face_to_face_follow_back";
                    }
                    str = "mutual";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("event_type", "spring_festival");
                eventMapBuilderNewBuilder.appendParam("enter_from", face2FaceFollowUserBlock.g);
                Map<Integer, String> map = F2fMob.LIZIZ;
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                int intExtra = 65280;
                if (currentActivity != null && (intent = currentActivity.getIntent()) != null) {
                    intExtra = intent.getIntExtra("FACE_TO_FACE_ENTRANCE_INTENT_KEY", 65280);
                }
                eventMapBuilderNewBuilder.appendParam("previous_page_position", map.get(Integer.valueOf(intExtra)));
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                eventMapBuilderNewBuilder.appendParam("follow_type", str);
                eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                if (face2FaceFollowUserBlock.i == 2) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                eventMapBuilderNewBuilder.appendParam("dou_history", i3);
                eventMapBuilderNewBuilder.appendParam("relation_from", "in_app ");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowUserBlock", "com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowUserBlock", "mobFollowUserEvent", "(ILjava/lang/String;)V", "0");
                C19471010zp c19471010zp = C19471010zp.LIZIZ;
                boolean zIsSecret = user2.isSecret();
                InterfaceC562290Lui interfaceC562290Lui2 = face2FaceFollowUserBlock.c;
                if (interfaceC562290Lui2 == null) {
                    iLIZ2 = 0;
                } else {
                    iLIZ2 = interfaceC562290Lui2.LIZ();
                }
                InterfaceC562290Lui interfaceC562290Lui3 = face2FaceFollowUserBlock.c;
                if (interfaceC562290Lui3 == null) {
                    i4 = 0;
                } else {
                    interfaceC562290Lui3.LIZIZ();
                    i4 = -1;
                }
                c19471010zp.LJJIIJZLJL(1, iLIZ2, i4, zIsSecret);
                final C19359110hm c19359110hm = new C19359110hm();
                C1398860mOf c1398860mOf = new C1398860mOf();
                c1398860mOf.LIZ.LIZ = user2.getUid();
                c1398860mOf.LIZ.LIZIZ = user2.getSecUid();
                int followerStatus2 = user2.getFollowerStatus();
                C19358710hi c19358710hi = c1398860mOf.LIZ;
                c19358710hi.LJIIJJI = followerStatus2;
                c19358710hi.LIZJ = i6;
                InterfaceC562290Lui interfaceC562290Lui4 = face2FaceFollowUserBlock.c;
                if (interfaceC562290Lui4 == null) {
                    enterFrom = "";
                } else {
                    enterFrom = interfaceC562290Lui4.getEnterFrom();
                }
                c1398860mOf.LIZ.LJI = enterFrom;
                InterfaceC562290Lui interfaceC562290Lui5 = face2FaceFollowUserBlock.c;
                if (interfaceC562290Lui5 == null) {
                    i5 = 0;
                } else {
                    interfaceC562290Lui5.LIZIZ();
                    i5 = -1;
                }
                c1398860mOf.LIZ.LJ = i5;
                InterfaceC562290Lui interfaceC562290Lui6 = face2FaceFollowUserBlock.c;
                if (interfaceC562290Lui6 != null) {
                    iLIZ3 = interfaceC562290Lui6.LIZ();
                }
                C19358710hi c19358710hi2 = c1398860mOf.LIZ;
                c19358710hi2.LIZLLL = iLIZ3;
                c19358710hi2.LJIILL = face2FaceFollowUserBlock.h;
                c19358710hi2.LJIILLIIL = face2FaceFollowUserBlock.i;
                int followerReqStatus = user2.getFollowerReqStatus();
                C19358710hi c19358710hi3 = c1398860mOf.LIZ;
                c19358710hi3.LJIJJ = followerReqStatus;
                if (c19358710hi3.LIZJ != -1) {
                    c19359110hm.LJIIZILJ(c19358710hi3);
                    face2FaceFollowUserBlock.a.getLifeCycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0mOd
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public void onDestroy() {
                            c19359110hm.unBindView();
                        }
                    });
                    final String uid2 = user2.getUid();
                    c19359110hm.LJJ(new InterfaceC19359610hr() { // from class: X.0lxZ
                        @Override // X.InterfaceC19359610hr
                        public final void onFollowFail(Exception exc) {
                            C819590Vyk.LJFF(face2FaceFollowUserBlock.b, exc, 0);
                            InterfaceC1382050lxY interfaceC1382050lxY2 = face2FaceFollowUserBlock.f;
                            if (interfaceC1382050lxY2 != null) {
                                interfaceC1382050lxY2.uG(uid2);
                            }
                        }

                        @Override // X.InterfaceC19359610hr
                        public final void onFollowSuccess(FollowStatus followStatus) {
                            if (followStatus.getFollowStatus() == 4) {
                                DuxToastV2.INSTANCE.LJIIIIZZ(face2FaceFollowUserBlock.b, "已请求");
                            }
                            if (user2 != null && TextUtils.equals(followStatus.getUserId(), user2.getUid())) {
                                user2.setFollowStatus(followStatus.getFollowStatus());
                            }
                            InterfaceC1381670lww interfaceC1381670lww = face2FaceFollowUserBlock.e;
                            if (interfaceC1381670lww != null) {
                                interfaceC1381670lww.LIZ(followStatus);
                            }
                            InterfaceC1382050lxY interfaceC1382050lxY2 = face2FaceFollowUserBlock.f;
                            if (interfaceC1382050lxY2 != null) {
                                interfaceC1382050lxY2.IM(uid2);
                            }
                        }
                    });
                    return;
                }
                throw new IllegalStateException("You must set an action.");
            }
        }, null);
    }

    public final void LIZ(User user, InterfaceC562310Luk interfaceC562310Luk) {
        this.d = user;
        int followStatus = user.getFollowStatus();
        int i = 0;
        if (TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId())) {
            InterfaceC1382030lxW interfaceC1382030lxW = this.a;
            if (user.getFollowerStatus() == 1) {
                i = 1;
            }
            interfaceC1382030lxW.LJIIIZ(3, i);
            return;
        }
        InterfaceC1382030lxW interfaceC1382030lxW2 = this.a;
        if (user.getFollowerStatus() == 1) {
            i = 1;
        }
        interfaceC1382030lxW2.LJIIIZ(followStatus, i);
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new AObjectS320S0100000_29(this, 5)), this);
        this.a.setOnClickListener(new ACListenerS14S0300000_13(interfaceC562310Luk, user, this, 6));
    }
}
