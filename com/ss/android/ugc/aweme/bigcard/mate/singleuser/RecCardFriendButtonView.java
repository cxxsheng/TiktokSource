package com.ss.android.ugc.aweme.bigcard.mate.singleuser;

import X.C0G0D;
import X.C0XMA;
import X.C0XNL;
import X.C19325210cJ;
import X.C19338110eO;
import X.C19345910fe;
import X.C19357210hT;
import X.C19357310hU;
import X.C19358110hc;
import X.C19360110hw;
import X.C19360210hx;
import X.C19368510jI;
import X.InterfaceC19365210il;
import X.InterfaceC19367210j5;
import X.InterfaceC19371610jn;
import X.InterfaceC19374710kI;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.RecLargeCardUserExtra;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecCardFriendButtonView extends FrameLayout {
    public final int a;
    public final C0XMA b;
    public final boolean c;
    public InterfaceC19365210il d;
    public RelationItemViewMobParams e;
    public LifecycleOwner f;
    public C19360210hx g;
    public final View h;
    public final DuxButton i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    public void setAweme(Aweme aweme) {
    }

    public void setOrder(int i) {
    }

    public void setUser(User user) {
    }

    public final C0XMA getMob() {
        return this.b;
    }

    public RelationItemViewMobParams getMobParams() {
        return this.e;
    }

    public final boolean getNeedContact() {
        return this.c;
    }

    public LifecycleOwner getOwner() {
        return this.f;
    }

    public InterfaceC19365210il getScene() {
        return this.d;
    }

    public C19360210hx getStruct() {
        return this.g;
    }

    public final int getTheme() {
        return this.a;
    }

    private final InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> getAddMateComponent() {
        return (InterfaceC19374710kI) this.k.getValue();
    }

    private final InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> getDislikeComponent() {
        return (InterfaceC19374710kI) this.l.getValue();
    }

    public Aweme getAweme() {
        C19360210hx struct = getStruct();
        if (struct != null) {
            return struct.LIZJ;
        }
        return null;
    }

    public final C19368510jI getComponentContext() {
        return (C19368510jI) this.j.getValue();
    }

    public User getUser() {
        C19360210hx struct = getStruct();
        if (struct != null) {
            return struct.LIZ;
        }
        return null;
    }

    public final C19357210hT getMateMobParams() {
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 112);
        User user = getUser();
        if (user != null) {
            return C19325210cJ.LIZJ(getMobParams(), user, aLambdaS922S0100000_38);
        }
        return C19325210cJ.LIZLLL(getMobParams(), aLambdaS922S0100000_38);
    }

    public int getOrder() {
        Integer numValueOf;
        RecLargeCardUserExtra recLargeCardUserExtra;
        User user = getUser();
        if (user != null && (recLargeCardUserExtra = user.getRecLargeCardUserExtra()) != null) {
            numValueOf = Integer.valueOf(recLargeCardUserExtra.getOrder());
        } else {
            numValueOf = null;
        }
        return C0G0D.LJI(numValueOf);
    }

    public void setOwner(LifecycleOwner lifecycleOwner) {
        this.f = lifecycleOwner;
    }

    public void setStruct(C19360210hx c19360210hx) {
        this.g = c19360210hx;
    }

    public void setMobParams(RelationItemViewMobParams relationItemViewMobParams) {
        Intrinsics.checkNotNullParameter(relationItemViewMobParams, "<set-?>");
        this.e = relationItemViewMobParams;
    }

    public void setScene(InterfaceC19365210il interfaceC19365210il) {
        Intrinsics.checkNotNullParameter(interfaceC19365210il, "<set-?>");
        this.d = interfaceC19365210il;
    }

    public final void LIZ(C19360210hx struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        User user = struct.LIZ;
        if (user == null) {
            return;
        }
        setStruct(struct);
        getAddMateComponent().LIZIZ(new C19360110hw(user));
        getDislikeComponent().LIZIZ(new C19358110hc(user));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.singleuser.RecCardFriendButtonView", "com_ss_android_ugc_aweme_bigcard_mate_singleuser_RecCardFriendButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public RecCardFriendButtonView(Context context, C19338110eO scene) throws Throwable {
        C0XMA c0xma = new C0XMA();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        super(context, null, 0);
        this.a = 0;
        this.b = c0xma;
        this.c = true;
        this.d = scene;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cbd, this, true);
        this.e = getScene().getMobParams();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jbj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(context, 91));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 90));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 95));
    }
}
