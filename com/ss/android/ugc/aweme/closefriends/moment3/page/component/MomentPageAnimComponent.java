package com.ss.android.ugc.aweme.closefriends.moment3.page.component;

import X.AbstractC1403370mVw;
import X.C1402540mUb;
import X.C1403900mWn;
import X.C1404120mX9;
import X.C1404380mXZ;
import X.C1405340mZ7;
import X.C1853500yDx;
import X.C194921117s;
import X.C1I30;
import X.C979603lX;
import X.C982903m4;
import X.C983003m5;
import X.InterfaceC1400690mRc;
import X.InterfaceC1402750mUw;
import X.InterfaceC1403310mVq;
import X.InterfaceC1403340mVt;
import X.InterfaceC1403940mWr;
import X.InterfaceC1404130mXA;
import X.InterfaceC1404230mXK;
import X.InterfaceC1404480mXj;
import X.InterfaceC2381091I2u;
import Y.AObjectS132S0300000_29;
import Y.AObjectS84S0200000_29;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService;
import com.ss.android.ugc.aweme.closefriends.experiment.ImChatColorRingAnimOptimizeSetting;
import com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageStatus;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public final class MomentPageAnimComponent extends AbstractC1403370mVw implements InterfaceC2381091I2u, InterfaceC1404480mXj {
    public InterfaceC1404130mXA e;
    public SmartImageView f;
    public final Lazy g;

    @Override // X.InterfaceC2381091I2u
    public final void LJJLIIIJLLLLLLLZ() {
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.InterfaceC1404480mXj
    public final void onActivityFinish() {
        InterfaceC1404130mXA interfaceC1404130mXA = this.e;
        if (interfaceC1404130mXA != null) {
            interfaceC1404130mXA.onActivityFinish();
        }
    }

    @Override // X.InterfaceC2381091I2u
    public final Completable LJJJJIZL() {
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: X.0mX8
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter emt) {
                Intrinsics.checkNotNullParameter(emt, "emt");
                if (!Intrinsics.areEqual(this.LIZ.LJJLI().LIZIZ().getValue(), Boolean.TRUE)) {
                    if (!emt.isDisposed()) {
                        emt.onError(new Exception());
                    }
                } else if (!emt.isDisposed()) {
                    emt.onComplete();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    @Override // X.InterfaceC2381091I2u
    public final void LJLIIL() {
        InterfaceC1403310mVq interfaceC1403310mVqLLII = LLII();
        if (interfaceC1403310mVqLLII != null) {
            interfaceC1403310mVqLLII.LL();
        }
    }

    @Override // X.InterfaceC2381091I2u
    public final Completable LLD() {
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.page.component.MomentPageAnimComponent$loadFirstFrameToCover$1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter emt) {
                Intrinsics.checkNotNullParameter(emt, "emt");
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                C982903m4<MomentPageStatus> c982903m4LJJJI = this.LIZ.LJJLI().LJJJI();
                LifecycleOwner lifecycleOwner = this.LIZ.lifecycleOwner();
                AObjectS84S0200000_29 aObjectS84S0200000_29 = new AObjectS84S0200000_29(booleanRef, emt, 0);
                final MomentPageAnimComponent momentPageAnimComponent = this.LIZ;
                InterfaceC1404230mXK interfaceC1404230mXK = new InterfaceC1404230mXK() { // from class: X.0mWb
                    @Override // X.InterfaceC1404230mXK
                    public final boolean LIZ() {
                        MomentPageStatus value = momentPageAnimComponent.LJJLI().LJJJI().getValue();
                        if (value == null || value == MomentPageStatus.NONE) {
                            return true;
                        }
                        return false;
                    }
                };
                Intrinsics.checkNotNullParameter(c982903m4LJJJI, "<this>");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                c982903m4LJJJI.observe(lifecycleOwner, new AObjectS132S0300000_29(aObjectS84S0200000_29, interfaceC1404230mXK, c982903m4LJJJI, 0));
                this.LIZ.LJJLI().LJFF().observe(this.LIZ.lifecycleOwner(), new C1404120mX9(new ALambdaS252S0300000_29(this.LIZ, booleanRef, emt, 2)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        C1I30 c1i30 = C1I30.LIZIZ;
        c1i30.LJFF();
        c1i30.LIZJ();
    }

    @Override // X.InterfaceC2381091I2u
    public final void LJJLJ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MomentPageAnimComponent_onAnimFail");
        transmitHandler.post(new Runnable() { // from class: X.0mXF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLIFFJFJJ();
            }
        });
    }

    public final void LLIFFJFJJ() {
        C1403900mWn c1403900mWn;
        C983003m5<Object> c983003m5;
        C983003m5<Object> c983003m52;
        C1403900mWn c1403900mWn2 = (C1403900mWn) this.g.getValue();
        if ((c1403900mWn2 == null || (c983003m52 = c1403900mWn2.a) == null || c983003m52.getValue() == null) && (c1403900mWn = (C1403900mWn) this.g.getValue()) != null && (c983003m5 = c1403900mWn.a) != null) {
            c983003m5.setValue(new Object());
        }
        C194921117s.LIZIZ.LJIILJJIL();
    }

    public final InterfaceC1403310mVq LLII() {
        InterfaceC1403940mWr interfaceC1403940mWrAH;
        InterfaceC1403340mVt interfaceC1403340mVtLIZJ = LJIILJJIL().LIZIZ().LIZJ(this.c);
        if (interfaceC1403340mVtLIZJ != null && (interfaceC1403940mWrAH = interfaceC1403340mVtLIZJ.AH()) != null) {
            return (InterfaceC1403310mVq) interfaceC1403940mWrAH.LJLLLL(InterfaceC1403310mVq.class);
        }
        return null;
    }

    public final C1404380mXZ LLIIII() {
        Pair<View, View> pairLJJZZIII;
        InterfaceC1403310mVq interfaceC1403310mVqLLII = LLII();
        if (interfaceC1403310mVqLLII != null && (pairLJJZZIII = interfaceC1403310mVqLLII.LJJZZIII()) != null) {
            return new C1404380mXZ(pairLJJZZIII.getFirst(), pairLJJZZIII.getSecond(), null);
        }
        return new C1404380mXZ(null, null, null);
    }

    @Override // X.InterfaceC2381091I2u
    @Deprecated(message = "目前无发布内流动画")
    public final void LJI() {
        View viewFindViewById = getActivity().findViewById(R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewFindViewById.getWidth(), viewFindViewById.getHeight(), Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setDensity(viewFindViewById.getContext().getResources().getDisplayMetrics().densityDpi);
            if (viewFindViewById.getDrawingCacheBackgroundColor() != 0) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(viewFindViewById.getDrawingCacheBackgroundColor());
            }
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.translate(-viewFindViewById.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewFindViewById));
            viewFindViewById.draw(canvas);
            SmartImageView smartImageView = this.f;
            if (smartImageView != null) {
                smartImageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.pag.com3.mom18", "gbitfotv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC1404480mXj
    public final void LJLLLLLL() {
        InterfaceC1400690mRc value;
        IMomentPageShareAnimService.TransitionScene transitionScene;
        String curUserId;
        IMomentPost iMomentPostLIZLLL;
        User userAuthor;
        if (LJIIJ().getShowShareAnimExit() && LJIILIIL().d41().getValue() == MomentPageFloorFloorType.FEED && (value = LJJLI().Ek0().getValue()) != null && (value instanceof InterfaceC1402750mUw)) {
            String previousPage = LJIIJ().getPreviousPage();
            Integer numValueOf = Integer.valueOf(LJIIJ().getTransitionScene());
            if (Intrinsics.areEqual(previousPage, "message") && numValueOf != null && numValueOf.intValue() == 0) {
                transitionScene = IMomentPageShareAnimService.TransitionScene.IM_SKYLINE;
            } else if (Intrinsics.areEqual(previousPage, "homepage_familiar") && numValueOf != null && numValueOf.intValue() == 0) {
                transitionScene = IMomentPageShareAnimService.TransitionScene.FAMILIAR_SKYLINE;
            } else if (((Boolean) ImChatColorRingAnimOptimizeSetting.LIZ.getValue()).booleanValue() && CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"chat", "message"}), previousPage) && numValueOf != null && numValueOf.intValue() == 1) {
                transitionScene = IMomentPageShareAnimService.TransitionScene.IM_SESSION_AND_CHAT;
            } else {
                if (C1853500yDx.LIZIZ.LJIIIIZZ() && Intrinsics.areEqual(previousPage, "notification_notice") && numValueOf != null && numValueOf.intValue() == 2) {
                    transitionScene = IMomentPageShareAnimService.TransitionScene.NOTIFICATION;
                }
                LJZ().finish();
                return;
            }
            if (transitionScene != null) {
                String previousPage2 = LJIIJ().getPreviousPage();
                if (!Intrinsics.areEqual(previousPage2, "chat") && !Intrinsics.areEqual(previousPage2, "message") && !Intrinsics.areEqual(previousPage2, "homepage_familiar") && !Intrinsics.areEqual(previousPage2, "notification_notice")) {
                    LJZ().finish();
                    return;
                }
                InterfaceC1404130mXA interfaceC1404130mXA = this.e;
                if (interfaceC1404130mXA == null) {
                    LJZ().finish();
                    return;
                }
                AppCompatActivity appCompatActivityLLFII = LLFII();
                String userId = LJIIJ().getUserId();
                InterfaceC1400690mRc value2 = LJJLI().Ek0().getValue();
                if (value2 == null || (iMomentPostLIZLLL = C1402540mUb.LIZLLL(value2)) == null || (userAuthor = iMomentPostLIZLLL.author()) == null || (curUserId = userAuthor.getUid()) == null) {
                    curUserId = AccountProxyService.userService().getCurUserId();
                }
                Intrinsics.checkNotNull(curUserId);
                interfaceC1404130mXA.LIZJ(appCompatActivityLLFII, curUserId, userId, transitionScene, LJIIJ().getTransitionScene());
                return;
            }
            LJZ().finish();
            return;
        }
        LJZ().finish();
    }

    @Override // X.InterfaceC2381091I2u
    public final void LJJJIL(MomentPageShareAnimServiceImp.MomentPageEventHandler callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e = callback;
    }

    @Override // X.InterfaceC2381091I2u
    public final void LJJIII(MomentPageShareAnimServiceImp.MomentPageEventHandler callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e = null;
    }

    @Override // X.InterfaceC2381091I2u
    public final C1404380mXZ LJJJLZIJ(boolean z) {
        if (z) {
            return new C1404380mXZ(null, null, this.f);
        }
        return LLIIII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPageAnimComponent(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 186));
    }

    @Override // X.InterfaceC2381091I2u
    public final void LJJLIIIIJ(boolean z) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MomentPageAnimComponent_onAnimEnd");
        transmitHandler.post(new Runnable() { // from class: X.0mXE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLIFFJFJJ();
            }
        });
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        C983003m5<C979603lX<IMomentPageShareAnimService.TransitionScene>> c983003m5;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1403900mWn c1403900mWn = (C1403900mWn) this.g.getValue();
        if (c1403900mWn != null && (c983003m5 = c1403900mWn.b) != null) {
            c983003m5.observe(lifecycleOwner, new C1404120mX9(new ALambdaS913S0100000_29(this, 226)));
        }
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._05l_res_0x7f0ab071);
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onAttach(Activity activity, Fragment fragment) {
        super.onAttach(activity, fragment);
        C1I30.LIZIZ.LJII(this);
        InterfaceC1404130mXA interfaceC1404130mXA = this.e;
        if (interfaceC1404130mXA != null) {
            interfaceC1404130mXA.LIZ(LLFII(), LJIIJ().getShowShareAnimEnter(), LJIIJ().getShowShareAnimExit(), LJIIJ().getShowDefaultEnterAnim(), LJIIJ().getCustomAnim());
        }
    }
}
