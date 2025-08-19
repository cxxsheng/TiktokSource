package com.ss.android.ugc.aweme.profile.ui.header;

import X.C1032020cqz;
import X.C1328290kYq;
import X.C1328330kYu;
import X.C16EO;
import X.C19348710g6;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS516S0100000_38;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.VisitorViewModel;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS97S0110000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class VisitorModeButtonHandler {
    public final Fragment LIZ;
    public final Function0<Unit> LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public User LJFF;
    public C19348710g6 LJI;
    public final VisitorViewModel LJII;

    public final void LIZJ(boolean z) {
        User user = this.LJFF;
        if (user == null || this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        C1328330kYu.LIZIZ.LJFF(this.LIZ, new C1032020cqz(user, this.LIZLLL, this.LJ, z), new ALambdaS97S0110000_28(this, z, 3));
    }

    public static String LIZ(C19348710g6 c19348710g6) {
        String requestId;
        if (c19348710g6 == null) {
            return null;
        }
        User user = c19348710g6.LJJLL;
        if (!TextUtils.isEmpty(c19348710g6.LJJIII)) {
            return c19348710g6.LJJIII;
        }
        if (user != null) {
            requestId = user.getRequestId();
        } else {
            requestId = "";
        }
        Aweme aweme = c19348710g6.LIZIZ;
        if (TextUtils.isEmpty(requestId)) {
            if ((TextUtils.equals("homepage_hot", c19348710g6.LJFF) || TextUtils.equals("homepage_familiar", c19348710g6.LJFF) || TextUtils.equals("homepage_square", c19348710g6.LJFF) || C16EO.LJJJI(c19348710g6.LJFF)) && aweme != null) {
                return aweme.getRequestId();
            }
            return requestId;
        }
        return requestId;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r15) {
        /*
            r14 = this;
            if (r15 == 0) goto L3
            goto L6
        L3:
            java.lang.String r7 = "follow_cancel"
            goto L8
        L6:
            java.lang.String r7 = "follow"
        L8:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder     // Catch: java.lang.Throwable -> La4
            r3.<init>()     // Catch: java.lang.Throwable -> La4
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "others_homepage"
            r3.appendParam(r1, r0)     // Catch: java.lang.Throwable -> La4
            java.lang.String r1 = "group_id"
            java.lang.String r0 = r14.LJ     // Catch: java.lang.Throwable -> La4
            java.lang.String r4 = ""
            if (r0 != 0) goto L1d
            r0 = r4
        L1d:
            r3.appendParam(r1, r0)     // Catch: java.lang.Throwable -> La4
            java.lang.String r1 = "author_id"
            com.ss.android.ugc.aweme.profile.model.User r0 = r14.LJFF     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.getUid()     // Catch: java.lang.Throwable -> La4
            if (r0 != 0) goto L2d
        L2c:
            r0 = r4
        L2d:
            r3.appendParam(r1, r0)     // Catch: java.lang.Throwable -> La4
            java.lang.String r1 = "to_user_id"
            com.ss.android.ugc.aweme.profile.model.User r0 = r14.LJFF     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L3c
            java.lang.String r0 = r0.getUid()     // Catch: java.lang.Throwable -> La4
            if (r0 != 0) goto L3d
        L3c:
            r0 = r4
        L3d:
            r3.appendParam(r1, r0)     // Catch: java.lang.Throwable -> La4
            java.lang.String r5 = "previous_page"
            X.10g6 r6 = r14.LJI     // Catch: java.lang.Throwable -> La4
            if (r6 == 0) goto L75
            java.lang.String r2 = r6.LJIJJ     // Catch: java.lang.Throwable -> La4
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> La4
            if (r0 != 0) goto L5c
            java.lang.String r1 = r6.LJIJJ     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = "comment"
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> La4
            if (r0 != 0) goto L5c
            r6.LJFF = r2     // Catch: java.lang.Throwable -> La4
            r6.LJI = r2     // Catch: java.lang.Throwable -> La4
        L5c:
            java.lang.String r0 = r6.LJII     // Catch: java.lang.Throwable -> La4
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La4
            if (r0 != 0) goto L71
            java.lang.String r1 = r6.LJII     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = "familiar_scan"
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L71
            java.lang.String r0 = r6.LJII     // Catch: java.lang.Throwable -> La4
            goto L73
        L71:
            java.lang.String r0 = r6.LJI     // Catch: java.lang.Throwable -> La4
        L73:
            if (r0 != 0) goto L76
        L75:
            r0 = r4
        L76:
            r3.appendParam(r5, r0)     // Catch: java.lang.Throwable -> La4
            java.lang.String r2 = "log_pb"
            X.0Ycn r1 = X.C1972707hK.LIZ     // Catch: java.lang.Throwable -> La4
            X.10g6 r0 = r14.LJI     // Catch: java.lang.Throwable -> La4
            java.lang.String r0 = LIZ(r0)     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L86
            r4 = r0
        L86:
            java.lang.String r0 = r1.LIZIZ(r4)     // Catch: java.lang.Throwable -> La4
            r3.appendParam(r2, r0)     // Catch: java.lang.Throwable -> La4
            java.util.Map r8 = r3.builder()     // Catch: java.lang.Throwable -> La4
            java.lang.String r9 = "com.ss.android.ugc.aweme.profile.ui.header.VisitorModeButtonHandler"
            java.lang.String r10 = "com.ss.android.ugc.aweme.profile.ui.header.VisitorModeButtonHandler"
            java.lang.String r11 = "mobFollowButtonClick"
            java.lang.String r12 = "(Z)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> La4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La4
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> La4
            return
        La4:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pr.ui.he.vis25"
            java.lang.String r2 = "mfolbutcl"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.header.VisitorModeButtonHandler.LIZIZ(boolean):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVisitorEvent(C1328290kYq event) {
        MutableLiveData<Boolean> mutableLiveDataYk1;
        MutableLiveData<Boolean> mutableLiveDataYk12;
        MutableLiveData<Boolean> mutableLiveDataYk13;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i == 5) {
            User user = this.LJFF;
            if (user != null && user.getFollowStatus() == 1) {
                user.setFollowStatus(0);
                user.setFollowerCount(RangesKt___RangesKt.coerceAtLeast(user.getFollowerCount() - 1, 0));
                user.setFansCount(RangesKt___RangesKt.coerceAtLeast(user.getFansCount() - 1, 0));
                this.LIZIZ.invoke();
                VisitorViewModel visitorViewModel = this.LJII;
                if (visitorViewModel != null && (mutableLiveDataYk13 = visitorViewModel.Yk1()) != null) {
                    mutableLiveDataYk13.postValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            return;
        }
        String uid = null;
        if (i == 3) {
            Object obj = event.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            User user2 = (User) obj;
            if (Intrinsics.areEqual(user2, this.LJFF)) {
                return;
            }
            String uid2 = user2.getUid();
            User user3 = this.LJFF;
            if (user3 != null) {
                uid = user3.getUid();
            }
            if (!TextUtils.equals(uid2, uid)) {
                return;
            }
            User user4 = this.LJFF;
            if (user4 != null) {
                user4.setFollowStatus(1);
                user4.setFollowerCount(RangesKt___RangesKt.coerceAtLeast(user4.getFollowerCount() + 1, 0));
                user4.setFansCount(RangesKt___RangesKt.coerceAtLeast(user4.getFansCount() + 1, 0));
            }
            this.LIZIZ.invoke();
            VisitorViewModel visitorViewModel2 = this.LJII;
            if (visitorViewModel2 == null || (mutableLiveDataYk12 = visitorViewModel2.Yk1()) == null) {
                return;
            }
            mutableLiveDataYk12.postValue(Boolean.TRUE);
            return;
        }
        if (i != 4) {
            return;
        }
        Object obj2 = event.LIZIZ;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
        User user5 = (User) obj2;
        if (Intrinsics.areEqual(user5, this.LJFF)) {
            return;
        }
        String uid3 = user5.getUid();
        User user6 = this.LJFF;
        if (user6 != null) {
            uid = user6.getUid();
        }
        if (!TextUtils.equals(uid3, uid)) {
            return;
        }
        User user7 = this.LJFF;
        if (user7 != null) {
            user7.setFollowStatus(0);
            user7.setFollowerCount(RangesKt___RangesKt.coerceAtLeast(user7.getFollowerCount() - 1, 0));
            user7.setFansCount(RangesKt___RangesKt.coerceAtLeast(user7.getFansCount() - 1, 0));
        }
        this.LIZIZ.invoke();
        VisitorViewModel visitorViewModel3 = this.LJII;
        if (visitorViewModel3 == null || (mutableLiveDataYk1 = visitorViewModel3.Yk1()) == null) {
            return;
        }
        mutableLiveDataYk1.postValue(Boolean.TRUE);
    }

    public VisitorModeButtonHandler(DuxTextView followBtn, DuxTextView cancelFollowBtn, BasePandaFragment basePandaFragment, AObjectS516S0100000_38 onRefreshBtns) {
        VisitorViewModel visitorViewModelLIZ;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(followBtn, "followBtn");
        Intrinsics.checkNotNullParameter(cancelFollowBtn, "cancelFollowBtn");
        Intrinsics.checkNotNullParameter(onRefreshBtns, "onRefreshBtns");
        this.LIZ = basePandaFragment;
        this.LIZIZ = onRefreshBtns;
        if (basePandaFragment != null) {
            VisitorViewModel.Companion.getClass();
            visitorViewModelLIZ = VisitorViewModel.Companion.LIZ(basePandaFragment);
        } else {
            visitorViewModelLIZ = null;
        }
        this.LJII = visitorViewModelLIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(followBtn, new ACListenerS40S0100000_2(this, 3568));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelFollowBtn, new ACListenerS40S0100000_2(this, 3569));
        EventBusWrapper.register(this);
        if (basePandaFragment != null && (lifecycle = basePandaFragment.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.05NK
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Lifecycle lifecycle2;
                    Fragment fragment = this.a.LIZ;
                    if (fragment != null && (lifecycle2 = fragment.getLifecycle()) != null) {
                        lifecycle2.removeObserver(this);
                    }
                    EventBusWrapper.unregister(this.a);
                }
            });
        }
    }
}
