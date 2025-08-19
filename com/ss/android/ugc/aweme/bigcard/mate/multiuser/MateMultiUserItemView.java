package com.ss.android.ugc.aweme.bigcard.mate.multiuser;

import X.C08CP;
import X.C0XNL;
import X.C19325210cJ;
import X.C19345910fe;
import X.C19357210hT;
import X.C19357310hU;
import X.C19358110hc;
import X.C19360110hw;
import X.C19368510jI;
import X.C556160Lkp;
import X.InterfaceC19367210j5;
import X.InterfaceC19371610jn;
import X.InterfaceC19374710kI;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateMultiUserItemView extends FrameLayout {
    public final RelationItemViewMobParams a;
    public final Function0<Aweme> b;
    public final View c;
    public final TextView d;
    public final AvatarImageWithVerify e;
    public final TextView f;
    public final TextView g;
    public final View h;
    public Function0<Unit> i;
    public Function1<? super String, Unit> j;
    public User k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8690m;
    public final Lazy n;

    public final Function1<String, Unit> getFollowSwapListener() {
        return this.j;
    }

    public final Function0<Unit> getLongPressListener() {
        return this.i;
    }

    private final InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> getDislikeComponent() {
        return (InterfaceC19374710kI) this.n.getValue();
    }

    private final InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> getMateComponent() {
        return (InterfaceC19374710kI) this.f8690m.getValue();
    }

    public final C19368510jI getComponentContext() {
        return (C19368510jI) this.l.getValue();
    }

    public final C19357210hT getMateMobParams() {
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 84);
        User user = this.k;
        if (user != null) {
            return C19325210cJ.LIZJ(this.a, user, aLambdaS922S0100000_38);
        }
        return C19325210cJ.LIZLLL(this.a, aLambdaS922S0100000_38);
    }

    public final void setFollowSwapListener(Function1<? super String, Unit> function1) {
        this.j = function1;
    }

    public final void setLongPressListener(Function0<Unit> function0) {
        this.i = function0;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.mul22.mat17", "com_ss_android_ugc_aweme_bigcard_mate_multiuser_MateMultiUserItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(User user) {
        String signature;
        Intrinsics.checkNotNullParameter(user, "user");
        this.k = user;
        setContentDescription(user.getNickname());
        this.e.LJI(new UserVerify(user.getAvatarMedium(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), null), new DummyImageDisplayListener() { // from class: X.10fV
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                C19345510fa.LIZIZ.LIZ(this.LIZIZ.a.LIZ, false);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                C19345510fa.LIZIZ.LIZ(this.LIZIZ.a.LIZ, true);
            }
        }, false);
        this.f.setText(UserNameUtils.LIZIZ(user, ""));
        TextView textView = this.g;
        if (!TextUtils.isEmpty(user.getRecommendReason())) {
            signature = user.getRecommendReason();
        } else if (!TextUtils.isEmpty(user.getSignature())) {
            signature = user.getSignature();
        } else {
            signature = "可能是你朋友";
        }
        textView.setText(signature);
        getMateComponent().LIZIZ(new C19360110hw(user));
        getDislikeComponent().LIZIZ(new C19358110hc(user));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MateMultiUserItemView(Context context, RelationItemViewMobParams mobParams, Function0<? extends Aweme> awemeGetter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(awemeGetter, "awemeGetter");
        this.a = mobParams;
        this.b = awemeGetter;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2cb4, this);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.er__res_0x7f0a2345);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jbj);
        this.e = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_5_res_0x7f0a7879);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vmj);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(context, 44));
        this.f8690m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 50));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 48));
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS922S0100000_38(this, 80));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.051X
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051X.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051X c051x, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051x.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.mul22.MateMultiUserItemView$initRootView$2", "com_ss_android_ugc_aweme_bigcard_mate_multiuser_MateMultiUserItemView$initRootView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Function0<Unit> longPressListener = c051x.a.getLongPressListener();
                if (longPressListener != null) {
                    longPressListener.invoke();
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS897S0100000_13(context, 69)), new AObjectS175S0100000_38(this, 10));
    }
}
