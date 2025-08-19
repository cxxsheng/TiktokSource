package com.ss.android.ugc.aweme.face2face.ui;

import X.C08CP;
import X.C0XNL;
import X.C1235940i9t;
import X.C1361020lPd;
import X.C1361260lQ1;
import X.C1381760lx5;
import X.C1382170lxk;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C556160Lkp;
import X.InterfaceC1361150lPq;
import X.InterfaceC1381720lx1;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.face2face.Face2Face;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.setting.F2fShowLightInteractionSettings;
import com.ss.android.ugc.aweme.face2face.viewmodel.F2fLightInteractionsViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fNearbyUserItemView extends RoundCornerFrameLayout implements Observer<FollowStatus>, InterfaceC1361150lPq, InterfaceC1381720lx1 {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public boolean j;
    public Function1<? super Face2FaceUser, Unit> k;
    public Face2FaceUser l;

    /* renamed from: m, reason: collision with root package name */
    public String f9721m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final C1361020lPd q;
    public final Lazy r;

    public final Function1<Face2FaceUser, Unit> getOnUserClick() {
        return this.k;
    }

    private final FragmentActivity getActivity() {
        return (FragmentActivity) this.n.getValue();
    }

    private final View getAvatarView() {
        return (View) this.e.getValue();
    }

    private final View getBgRootView() {
        return (View) this.d.getValue();
    }

    private final String getEnterFrom() {
        if (this.j) {
            return "group_chat";
        }
        return "face_to_face";
    }

    private final Face2FaceFollowUserBlock getFollowUserBlock() {
        return (Face2FaceFollowUserBlock) this.r.getValue();
    }

    private final AvatarImageView getIvAvatar() {
        return (AvatarImageView) this.f.getValue();
    }

    private final C1361260lQ1 getMobViewModel() {
        return (C1361260lQ1) this.o.getValue();
    }

    private final C1235940i9t getNoticeViewModel() {
        return (C1235940i9t) this.p.getValue();
    }

    private final View getRootContainer() {
        return (View) this.c.getValue();
    }

    private final TextView getTvDesc() {
        return (TextView) this.h.getValue();
    }

    private final TextView getTvName() {
        return (TextView) this.g.getValue();
    }

    public final Face2FaceViewHolderFollowBtn getBtnFollow() {
        return (Face2FaceViewHolderFollowBtn) this.i.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1361020lPd c1361020lPd = this.q;
        if (c1361020lPd != null) {
            c1361020lPd.LIZ();
        }
        C556160Lkp.LIZ.LIZIZ(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS913S0100000_29(this, 308)), this);
    }

    @Override // X.InterfaceC1381720lx1
    public final boolean LIZ() {
        F2fLightInteractionsViewModel f2fLightInteractionsViewModel;
        String str;
        User user;
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ;
        FragmentActivity activity = getActivity();
        if ((activity instanceof FragmentActivity) && activity != null) {
            f2fLightInteractionsViewModel = (F2fLightInteractionsViewModel) ViewModelProviders.of(activity).get(F2fLightInteractionsViewModel.class);
        } else {
            f2fLightInteractionsViewModel = null;
        }
        if (f2fLightInteractionsViewModel == null || !((Boolean) F2fShowLightInteractionSettings.LIZ.getValue()).booleanValue() || f2fLightInteractionsViewModel.a.getValue() == null) {
            return false;
        }
        if (!this.j) {
            str = "face_to_face";
        } else {
            str = "create_cell";
        }
        FragmentActivity activity2 = getActivity();
        Face2FaceUser face2FaceUser = this.l;
        if (face2FaceUser != null) {
            user = face2FaceUser.user;
        } else {
            user = null;
        }
        Face2FaceViewHolderFollowBtn btnFollow = getBtnFollow();
        AvatarImageView ivAvatar = getIvAvatar();
        if (activity2 != null && user != null && (entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("face_to_face", null)) != null) {
            ALog.i("f2f_log", "face_to_face trigger lightInteraction");
            ILightInteractionService interactionService = IMProxy.get().getInteractionService();
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJFF(entryLightInteractionConfLJIIIIZZ);
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            c1735060v8v.LJIILIIL(uid);
            c1735060v8v.LJI(new C1734970v8m("face_to_face_button", str, 4));
            c1735060v8v.LIZIZ(new C1737590vD0(btnFollow, ivAvatar));
            c1735060v8v.LJII(new C1382170lxk(true, 2));
            interactionService.LIZJ(c1735060v8v.LIZ());
        }
        return true;
    }

    public final void setInEnterGroup(boolean z) {
        this.j = z;
    }

    public final void setOnUserClick(Function1<? super Face2FaceUser, Unit> function1) {
        this.k = function1;
    }

    @Override // com.ss.android.ugc.aweme.widget.RoundCornerFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.ui.F2fNearbyUserItemView", "com_ss_android_ugc_aweme_face2face_ui_F2fNearbyUserItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(User user) {
        int i;
        int i2;
        if (user == null || Intrinsics.areEqual(user.getUid(), AccountProxyService.userService().getCurUserId())) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("event_type", "spring_festival");
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("head_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.ui.F2fNearbyUserItemView", "com.ss.android.ugc.aweme.face2face.ui.F2fNearbyUserItemView", "onClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        if (this.j) {
            i = 201902;
        } else {
            i = 201903;
        }
        Context context = getContext();
        String uid = user.getUid();
        String secUid = user.getSecUid();
        int followStatus = user.getFollowStatus();
        String enterFrom = getEnterFrom();
        Face2FaceUser face2FaceUser = this.l;
        if (face2FaceUser != null) {
            i2 = face2FaceUser.userType;
        } else {
            i2 = 0;
        }
        Face2Face.LIZ(context, uid, secUid, followStatus, enterFrom, i, i2, getEnterFrom(), C1381760lx5.LIZ(user));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        User user;
        String str;
        boolean z;
        FollowStatus status = (FollowStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        Face2FaceUser face2FaceUser = this.l;
        if (face2FaceUser != null && (user = face2FaceUser.user) != null && Intrinsics.areEqual(status.getUserId(), user.getUid())) {
            if (status.getFollowStatus() >= 0) {
                user.setFollowStatus(status.getFollowStatus());
            }
            if (status.getFollowerStatus() >= 0) {
                user.setFollowerStatus(status.getFollowerStatus());
            }
            int followStatus = status.getFollowStatus();
            int followerStatus = status.getFollowerStatus();
            Face2FaceUser face2FaceUser2 = this.l;
            String str2 = null;
            if (face2FaceUser2 != null) {
                str = face2FaceUser2.userType24hDesc;
                str2 = face2FaceUser2.labelText;
            } else {
                str = null;
            }
            String strLIZJ = LIZJ(followStatus, followerStatus, str, str2);
            TextView tvDesc = getTvDesc();
            if (tvDesc != null) {
                tvDesc.setText(strLIZJ);
            }
            TextView tvDesc2 = getTvDesc();
            if (tvDesc2 != null) {
                if (strLIZJ.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                ViewExtentionKt.LIZIZ(tvDesc2, z);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2fNearbyUserItemView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 280));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 275));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 274));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 278));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 282));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 281));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 276));
        this.f9721m = "";
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 273));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(context, 279));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS858S0100000_27(context, 139));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 277));
        View.inflate(context, R.layout.__res_0x7f0d131b, this);
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS913S0100000_29(this, 307));
        this.q = new C1361020lPd(getBgRootView(), getAvatarView(), getTvName(), getTvDesc());
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    @Override // X.InterfaceC1361150lPq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1361530lQS r20, int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.face2face.ui.F2fNearbyUserItemView.LIZIZ(X.0lQS, int):void");
    }

    public final String LIZJ(int i, int i2, String str, String str2) throws Resources.NotFoundException {
        if (i == 2) {
            String string = getResources().getString(R.string.__res_0x7f1133ca);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (i2 == 1) {
            String string2 = getResources().getString(R.string.__res_0x7f1133cb);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (str2 != null && str2.length() != 0 && !this.j) {
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        if (!TextUtils.isEmpty(str) && !this.j) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (!this.j) {
            String string3 = getResources().getString(R.string.__res_0x7f1133ab);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        return "";
    }
}
