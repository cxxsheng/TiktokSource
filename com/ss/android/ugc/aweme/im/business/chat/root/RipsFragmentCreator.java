package com.ss.android.ugc.aweme.im.business.chat.root;

import X.AbstractC1733740v6n;
import X.C1738310vEA;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.bullet.abmock.ABImBulletHunterRefactorExp;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsFragmentCreator;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RipsFragmentCreator {
    public static RipsChatRoomFragment LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(402));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(416));

    public static List LIZ() {
        final int i;
        ArrayList arrayList = new ArrayList();
        if (PlatformAbility.LIZIZ.getFont().LJII()) {
            return arrayList;
        }
        final int i2 = R.layout.__res_0x7f0d1801;
        arrayList.add(new AbstractC1733740v6n(i2) { // from class: X.0v6p
            public final int LIZIZ;

            {
                super(String.valueOf(i2));
                this.LIZIZ = i2;
            }

            @Override // X.AbstractC1733740v6n
            public final void LIZ(Context context, C2279821E5h injection) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(injection, "injection");
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), this.LIZIZ, new FrameLayout(context), false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    injection.LJIILIIL(View.class, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.pre189", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        if (ABImBulletHunterRefactorExp.LIZ()) {
            i = R.layout.__res_0x7f0d18d9;
        } else {
            i = R.layout.__res_0x7f0d18d8;
        }
        arrayList.add(new AbstractC1733740v6n(i) { // from class: X.0v6p
            public final int LIZIZ;

            {
                super(String.valueOf(i));
                this.LIZIZ = i;
            }

            @Override // X.AbstractC1733740v6n
            public final void LIZ(Context context, C2279821E5h injection) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(injection, "injection");
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), this.LIZIZ, new FrameLayout(context), false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    injection.LJIILIIL(View.class, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.pre189", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        final int i3 = R.layout.__res_0x7f0d1cae;
        arrayList.add(new AbstractC1733740v6n(i3) { // from class: X.0v6p
            public final int LIZIZ;

            {
                super(String.valueOf(i3));
                this.LIZIZ = i3;
            }

            @Override // X.AbstractC1733740v6n
            public final void LIZ(Context context, C2279821E5h injection) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(injection, "injection");
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), this.LIZIZ, new FrameLayout(context), false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    injection.LJIILIIL(View.class, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.pre189", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        final int i4 = R.layout.__res_0x7f0d1ace;
        arrayList.add(new AbstractC1733740v6n(i4) { // from class: X.0v6p
            public final int LIZIZ;

            {
                super(String.valueOf(i4));
                this.LIZIZ = i4;
            }

            @Override // X.AbstractC1733740v6n
            public final void LIZ(Context context, C2279821E5h injection) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(injection, "injection");
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), this.LIZIZ, new FrameLayout(context), false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    injection.LJIILIIL(View.class, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.pre189", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.layout.__res_0x7f0d066b), Integer.valueOf(R.layout.__res_0x7f0d2188), Integer.valueOf(R.layout.__res_0x7f0d4411), Integer.valueOf(R.layout.__res_0x7f0d066c), Integer.valueOf(R.layout.__res_0x7f0d066e), Integer.valueOf(R.layout.__res_0x7f0d066d)});
        arrayList.add(new AbstractC1733740v6n(listListOf) { // from class: X.0v6q
            public final List<Integer> LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("");
                Intrinsics.checkNotNullParameter(listListOf, "ids");
                this.LIZIZ = listListOf;
            }

            @Override // X.AbstractC1733740v6n
            public final void LIZ(Context context, C2279821E5h injection) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(injection, "injection");
                Iterator<T> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), iIntValue, new FrameLayout(context), false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    injection.LJIILIIL(View.class, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, String.valueOf(iIntValue));
                }
            }
        });
        return arrayList;
    }

    public static void LIZIZ(final Context context) {
        RipsChatRoomFragment ripsChatRoomFragment;
        final RipsChatRoomFragment ripsChatRoomFragment2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ != null) {
            return;
        }
        if (ImEnterChatFragmentExp.LIZ()) {
            ripsChatRoomFragment = new C1738310vEA();
        } else {
            ripsChatRoomFragment = new RipsChatRoomFragment();
        }
        LIZ = ripsChatRoomFragment;
        if (((Boolean) ImEnterChatRipsOptExp.LIZJ.getValue()).booleanValue() && (ripsChatRoomFragment2 = LIZ) != null) {
            ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0v6t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        RipsChatRoomFragment ripsChatRoomFragment3 = ripsChatRoomFragment2;
                        Context context2 = context;
                        List listLIZ = RipsFragmentCreator.LIZ();
                        ripsChatRoomFragment3.getClass();
                        C1728470uyI.LIZIZ(ripsChatRoomFragment3, context2, listLIZ);
                    } catch (ArrayIndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.RipsFragmentCreator$onCreateInstance$1$1", "ru", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
                        IMLog2.LJI(e);
                    }
                }
            });
            ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0v6s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        RipsChatRoomFragment ripsChatRoomFragment3 = ripsChatRoomFragment2;
                        Context context2 = context;
                        RipsChatRoomFragment ripsChatRoomFragment4 = RipsFragmentCreator.LIZ;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new AbstractC1733740v6n(C1751100vYn.class, AFLambdaS332S0000000_34.get$arr$(401)) { // from class: X.0v6o
                            public static final /* synthetic */ int LIZLLL = 0;
                            public final Function0<T> LIZIZ;
                            public final Class<T> LIZJ;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super("AudioHelper");
                                Intrinsics.checkNotNullParameter(block, "block");
                                Intrinsics.checkNotNullParameter(type, "type");
                                this.LIZIZ = block;
                                this.LIZJ = type;
                            }

                            @Override // X.AbstractC1733740v6n
                            public final void LIZ(Context context3, C2279821E5h injection) {
                                Intrinsics.checkNotNullParameter(context3, "context");
                                Intrinsics.checkNotNullParameter(injection, "injection");
                                injection.LJIILIIL(this.LIZJ, this.LIZIZ.invoke(), this.LIZ);
                            }
                        });
                        ripsChatRoomFragment3.getClass();
                        C1728470uyI.LIZIZ(ripsChatRoomFragment3, context2, arrayList);
                    } catch (ArrayIndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.RipsFragmentCreator$onCreateInstance$1$2", "ru", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
                        IMLog2.LJI(e);
                    }
                }
            });
        }
    }
}
