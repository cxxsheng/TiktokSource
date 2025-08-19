package com.ss.android.ugc.aweme.bizlogic.relationtag;

import X.C08CP;
import X.C0XNL;
import X.C103Q;
import X.C19315810an;
import X.C19362310iI;
import X.C19391710n2;
import X.C19426410sd;
import X.C19426510se;
import X.C19426810sh;
import X.C19426910si;
import X.C1DCZ;
import X.C382230Ery;
import X.C382760Esp;
import X.C556160Lkp;
import X.InterfaceC19305910Yc;
import X.InterfaceC19437710uS;
import Y.AObjectS148S0100000_8;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes33.dex */
public final class UserRelationTagWidget extends RadiusLayout implements InterfaceC19437710uS {
    public FrameLayout h;
    public final TextView i;
    public User j;
    public C19426910si k;
    public C19426410sd l;

    /* renamed from: m, reason: collision with root package name */
    public C19426410sd f8709m;
    public C19426410sd n;
    public boolean o;
    public InterfaceC19305910Yc p;
    public Job q;

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public TextView getTag() {
        return this.i;
    }

    public final void LJIIIZ() {
        Job job = this.q;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.q = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new UserRelationTagWidget$delayRefresh$1(this, null), 2, null);
    }

    @Override // X.InterfaceC19437710uS
    public void setupTheme(int i) {
        setupStyle(i);
    }

    @Override // com.bytedance.dux.widget.RadiusLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.biz1.rel35.use66", "com_ss_android_ugc_aweme_bizlogic_relationtag_UserRelationTagWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setupStyle(int i) {
        Pair pair;
        C19426410sd c19426410sdLIZIZ;
        C19426410sd c19426410sdLIZ;
        if (i != 0) {
            if (i != 2) {
                pair = TuplesKt.to("#99161823", "#0D161823");
            } else {
                pair = TuplesKt.to("#80FFFFFF", "#26FFFFFF");
            }
        } else {
            pair = TuplesKt.to(LJIIJ(R.color.__res_0x7f060198), LJIIJ(R.color.BGInput));
        }
        this.l = new C19426410sd(null, 10, 3.0f, 0.5f, (String) pair.getFirst(), (String) pair.getSecond(), 2);
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        if (c19362310iI.LJIIIIZZ()) {
            c19426410sdLIZIZ = C19426510se.LIZ().LIZIZ();
        } else {
            c19426410sdLIZIZ = this.l;
        }
        this.f8709m = c19426410sdLIZIZ;
        if (c19362310iI.LJIIIIZZ()) {
            c19426410sdLIZ = C19426510se.LIZ().LIZ();
        } else {
            c19426410sdLIZ = this.l;
        }
        this.n = c19426410sdLIZ;
    }

    public final String LJIIJ(int i) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
        String str = String.format("#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(Color.alpha(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2)), Integer.valueOf(Color.red(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2)), Integer.valueOf(Color.green(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2)), Integer.valueOf(Color.blue(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2))}, 4));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // X.InterfaceC19437710uS
    public final void LIZIZ(User user) {
        TagType tagType;
        TagType tagType2;
        boolean z;
        C19426810sh c19426810sh;
        boolean z2;
        String strLIZLLL;
        C19426410sd c19426410sd;
        String strLIZLLL2;
        C19426410sd c19426410sd2;
        this.j = user;
        if (!this.o) {
            return;
        }
        if (user != null && !AccountProxyService.userService().isMe(user.getUid())) {
            TagType tagType3 = null;
            if (!user.isBlock) {
                C19426910si c19426910si = this.k;
                if (c19426910si != null) {
                    tagType = c19426910si.LIZLLL;
                } else {
                    tagType = null;
                }
                TagType tagType4 = TagType.INVISIBLE;
                if (tagType != tagType4 && CloseFriendsDataService.INSTANCE.LJIILJJIL(user.getUid()).isMyCf()) {
                    C19426410sd c19426410sdLIZ = C19426510se.LIZ().LIZ();
                    if (c19426410sdLIZ == null || (strLIZLLL2 = c19426410sdLIZ.LIZLLL()) == null) {
                        strLIZLLL2 = "密友";
                    }
                    C19426910si c19426910si2 = this.k;
                    if (c19426910si2 != null) {
                        tagType3 = c19426910si2.LIZLLL;
                    }
                    if (tagType3 == TagType.COLORFUL) {
                        c19426410sd2 = this.n;
                    } else {
                        c19426410sd2 = this.l;
                    }
                    c19426810sh = new C19426810sh(strLIZLLL2, c19426410sd2);
                } else {
                    C19426910si c19426910si3 = this.k;
                    if (c19426910si3 != null) {
                        tagType2 = c19426910si3.LIZJ;
                    } else {
                        tagType2 = null;
                    }
                    if (tagType2 != tagType4) {
                        if (!AccountProxyService.userService().isBusinessAccount() && !user.isBusinessAccount()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
                            if (C1DCZ.LIZIZ.LIZ().LJI(user, "UserRelationTagWidget#bind")) {
                                C19426410sd c19426410sdLIZIZ = C19426510se.LIZ().LIZIZ();
                                if (c19426410sdLIZIZ == null || (strLIZLLL = c19426410sdLIZIZ.LIZLLL()) == null) {
                                    strLIZLLL = "朋友";
                                }
                                C19426910si c19426910si4 = this.k;
                                if (c19426910si4 != null) {
                                    tagType3 = c19426910si4.LIZJ;
                                }
                                if (tagType3 == TagType.COLORFUL) {
                                    c19426410sd = this.f8709m;
                                } else {
                                    c19426410sd = this.l;
                                }
                                c19426810sh = new C19426810sh(strLIZLLL, c19426410sd);
                            }
                        } else if ((C19391710n2.LIZIZ.LJJIIZI().LIZ(user.getUid()) || CloseFriendsDataService.INSTANCE.LJIILJJIL(user.getUid()).isMyCf()) && !z2) {
                            c19426810sh = new C19426810sh("互相关注", this.l);
                        }
                    }
                    C19426910si c19426910si5 = this.k;
                    if (c19426910si5 != null) {
                        tagType3 = c19426910si5.LIZIZ;
                    }
                    if (tagType3 != tagType4) {
                        if (!AccountProxyService.userService().isBusinessAccount() && !user.isBusinessAccount()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (C19315810an.LIZJ(user) && !z) {
                            c19426810sh = new C19426810sh("互相关注", this.l);
                        }
                    }
                }
                ViewExtentionKt.LIZIZ(this, true);
                FrameLayout frameLayout = this.h;
                if (frameLayout != null) {
                    ViewExtentionKt.LIZIZ(frameLayout, true);
                }
                TextView textView = this.i;
                if (textView != null) {
                    textView.setText(c19426810sh.LIZ);
                }
                C19426410sd c19426410sd3 = c19426810sh.LIZIZ;
                if (c19426410sd3 != null) {
                    try {
                        TextView textView2 = this.i;
                        if (textView2 != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c19426410sd3.LJ()));
                        }
                        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c19426410sd3.LIZ()));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.rel35.use66", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    TextView textView3 = this.i;
                    if (textView3 != null) {
                        textView3.setTextSize(c19426410sd3.LJFF());
                    }
                    setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19426410sd3.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19426410sd3.LJI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19426410sd3.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19426410sd3.LJI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19426410sd3.LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    return;
                }
                return;
            }
            ViewExtentionKt.LIZIZ(this, false);
            FrameLayout frameLayout2 = this.h;
            if (frameLayout2 != null) {
                ViewExtentionKt.LIZIZ(frameLayout2, false);
                return;
            }
            return;
        }
        ViewExtentionKt.LIZIZ(this, false);
        FrameLayout frameLayout3 = this.h;
        if (frameLayout3 != null) {
            ViewExtentionKt.LIZIZ(frameLayout3, false);
        }
    }

    public final void LJIIJJI(C19426910si config, FrameLayout frameLayout) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.o) {
            return;
        }
        this.o = true;
        this.h = frameLayout;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        if (frameLayout != null) {
            ViewParent parent = getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
            }
            frameLayout.addView(this, layoutParams);
        }
        final LifecycleOwner lifecycleOwner = config.LIZ;
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 70)), new AObjectS148S0100000_8(this, 1));
        iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 71)), new AObjectS175S0100000_38(this, 15));
        InterfaceC19305910Yc interfaceC19305910Yc = this.p;
        if (interfaceC19305910Yc != null) {
            interfaceC19305910Yc.cancel();
        }
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            this.p = C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(lifecycleOwner, "user_relation_tag"), new ALambdaS892S0100000_8(this, 119));
        } else {
            this.p = C1DCZ.LIZIZ.LIZIZ().LIZIZ().LIZ(new C382760Esp(lifecycleOwner) { // from class: X.103X
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(lifecycleOwner, "user_relation_tag");
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                }
            }, new ALambdaS922S0100000_38(this, 130));
        }
        CloseFriendsDataService.INSTANCE.LIZJ(C382230Ery.LIZ(new ALambdaS922S0100000_38(lifecycleOwner, 131)), new ALambdaS892S0100000_8(this, BuildConfig.VERSION_CODE));
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.10sf
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Job job = this.a.q;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                InterfaceC19305910Yc interfaceC19305910Yc2 = this.a.p;
                if (interfaceC19305910Yc2 != null) {
                    interfaceC19305910Yc2.cancel();
                }
                this.a.p = null;
            }
        });
        setupStyle(0);
        this.k = config;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRelationTagWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextView textView = new TextView(context);
        textView.setTextSize(10.0f);
        textView.setLines(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(textView, layoutParams);
        this.i = textView;
        float f = 6;
        float f2 = 1;
        setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ViewExtentionKt.LIZIZ(this, false);
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            ViewExtentionKt.LIZIZ(frameLayout, false);
        }
    }
}
