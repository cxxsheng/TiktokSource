package com.bytedance.qss.module.move_event.business;

import X.AbstractC2337061GTl;
import X.C03ID;
import X.C0WT1;
import X.C1G2G;
import X.C1G2H;
import X.C1GTK;
import X.C2220481Boh;
import X.C2335061GLt;
import X.C2337121GTr;
import X.C2337161GTv;
import X.InterfaceC2337071GTm;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.foreground.AppForegroundMgr;
import com.bytedance.qss.logger.LLog;
import com.bytedance.qss.module.move_event.data.ViewListRecord;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class MoveEventModule extends AbstractC2337061GTl implements C03ID {
    public static final C2220481Boh Companion = new Object() { // from class: X.1Boh
    };
    public boolean mIsInit;

    @Override // X.C03ID
    public boolean JudgeFreezeScreenDectorIsEnable() {
        return this.mIsInit;
    }

    @Override // X.C03ID
    public void getCurrentPosition(Function0<Integer> function0) {
        if (this.mIsInit) {
            Map<String, Function0<Boolean>> map = C1GTK.LIZ;
            C1GTK.LIZLLL = function0;
        }
    }

    @Override // X.C03ID
    public void setIsCleanModeOn(Function0<Boolean> function0) {
        if (this.mIsInit) {
            Map<String, Function0<Boolean>> map = C1GTK.LIZ;
            C1GTK.LJ = function0;
        }
    }

    public void addFreezeDetectorCallback(Function2<? super String, ? super String, Unit> function2) {
        if (this.mIsInit) {
            synchronized (Companion) {
                Map<String, Function0<Boolean>> map = C1GTK.LIZ;
                List<Function2<String, String, Unit>> list = C1GTK.LJI;
                if (!list.contains(function2)) {
                    list.add(function2);
                }
            }
        }
    }

    public void removeFreezeDetectorCallback(Function2<? super String, ? super String, Unit> function2) {
        if (this.mIsInit) {
            synchronized (Companion) {
                Map<String, Function0<Boolean>> map = C1GTK.LIZ;
                List<Function2<String, String, Unit>> list = C1GTK.LJI;
                if (list.contains(function2)) {
                    list.remove(function2);
                }
            }
        }
    }

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public void install(int i) {
        Context applicationContext;
        super.install(i);
        LLog.LIZ("MoveEventModule", "MoveEventModule install", new Object[0]);
        this.mIsInit = true;
        Context context = C0WT1.LIZIZ;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1GTa
                public final String a = "com.ss.android.ugc.aweme.main.MainActivity";
                public WindowCallbackC2337301GUj b;
                public Window c;

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    if (this.a.length() > 0) {
                        if (!this.a.equals(activity.getClass().getName())) {
                            String str = this.a;
                            String name = activity.getClass().getName();
                            Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
                            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) name, false, 2, (Object) null)) {
                                String name2 = activity.getClass().getName();
                                Intrinsics.checkExpressionValueIsNotNull(name2, "activity.javaClass.name");
                                if (!StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) this.a, false, 2, (Object) null)) {
                                    return;
                                }
                            }
                        }
                        Window window = activity.getWindow();
                        this.c = window;
                        if (window == null) {
                            Intrinsics.throwNpe();
                        }
                        Window.Callback originalCallback = window.getCallback();
                        Window window2 = this.c;
                        if (window2 == null) {
                            Intrinsics.throwNpe();
                        }
                        Intrinsics.checkExpressionValueIsNotNull(originalCallback, "originalCallback");
                        Object valueSafely = SettingsManager.getInstance().getValueSafely("freeze_screen_detector", C2336971GTc.class, C2336961GTb.LIZ);
                        if (valueSafely == null) {
                            Intrinsics.throwNpe();
                        }
                        Intrinsics.checkExpressionValueIsNotNull(valueSafely, "SettingsManager.getInsta…DetectorAB::class.java)!!");
                        this.b = new WindowCallbackC2337301GUj(window2, originalCallback, (C2336971GTc) valueSafely);
                        Window window3 = this.c;
                        if (window3 == null) {
                            Intrinsics.throwNpe();
                        }
                        window3.setCallback(this.b);
                        Lazy lazy = AppForegroundMgr.a;
                        AppForegroundMgr.LIZ("RigDetector", new C0WT3(this.b) { // from class: X.1GTL
                            public boolean a;
                            public final WindowCallbackC2337301GUj b;

                            @Override // X.C0WT3
                            public final void LIZJ(String str2) {
                            }

                            {
                                this.b = windowCallbackC2337301GUj;
                            }

                            @Override // X.C0WT3
                            public final void LIZLLL(String str2) {
                                WindowCallbackC2337301GUj windowCallbackC2337301GUj = this.b;
                                if (windowCallbackC2337301GUj != null && windowCallbackC2337301GUj.n != 0) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    WindowCallbackC2337301GUj windowCallbackC2337301GUj2 = this.b;
                                    if (windowCallbackC2337301GUj2 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    long j = jCurrentTimeMillis - windowCallbackC2337301GUj2.n;
                                    if (j <= 30000 && !this.a) {
                                        this.a = true;
                                        List<View> list = ViewListRecord.LIZ;
                                        String str3 = ViewListRecord.LIZJ;
                                        Map<String, Function0<Boolean>> map = C1GTK.LIZ;
                                        Iterator<T> it = C1GTK.LJI.iterator();
                                        while (it.hasNext()) {
                                            ((Function2) it.next()).invoke("freeze", str3);
                                        }
                                        List<View> list2 = ViewListRecord.LIZ;
                                        if (ViewListRecord.LIZLLL) {
                                            Map<String, Function0<Boolean>> map2 = C1GTK.LIZ;
                                            Function3<? super String, ? super String, ? super String, Unit> function3 = C1GTK.LJFF;
                                            if (function3 != null) {
                                                function3.invoke("detectFreeze_onStop", "MostSame", str3);
                                                return;
                                            }
                                            return;
                                        }
                                        Map<String, Function0<Boolean>> map3 = C1GTK.LIZ;
                                        Function3<? super String, ? super String, ? super String, Unit> function32 = C1GTK.LJFF;
                                        if (function32 == null) {
                                            return;
                                        }
                                        function32.invoke("detectFreeze_onStop", String.valueOf(j), str3);
                                    }
                                }
                            }
                        });
                    }
                }
            });
            Map<String, Function0<Boolean>> map = C1GTK.LIZ;
            C1GTK.LJFF = new AnonymousClass1(this);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
    }

    @Override // X.C03ID
    public void getKeyViewLocation(String str, Function0<Rect> function0) {
        if (this.mIsInit) {
            Map<String, Function0<Boolean>> map = C1GTK.LIZ;
            C1GTK.LIZIZ.put(str, function0);
        }
    }

    @Override // X.C03ID
    public void setFreezeDetectorLocationChecker(String str, Function0<Boolean> function0) {
        if (this.mIsInit) {
            Map<String, Function0<Boolean>> map = C1GTK.LIZ;
            C1GTK.LIZ.put(str, function0);
        }
    }

    @Override // X.C03ID
    public void setFreezeScreenRectValue(String str, Rect rect) {
        if (this.mIsInit) {
            C2335061GLt.LIZJ.put(str, rect);
        }
    }

    @Override // X.C03ID
    public void setIsFreezeDetectorCanCheck(String str, Function0<Boolean> function0) {
        if (this.mIsInit) {
            Map<String, Function0<Boolean>> map = C1GTK.LIZ;
            C1GTK.LIZJ.put(str, function0);
        }
    }

    /* renamed from: com.bytedance.qss.module.move_event.business.MoveEventModule$install$1, reason: invalid class name */
    /* loaded from: classes43.dex */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function3<String, String, String, Unit> {
        public AnonymousClass1(MoveEventModule moveEventModule) {
            super(3, moveEventModule);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "reportInfo";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(MoveEventModule.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "reportInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V";
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str, String str2, String str3) {
            ((MoveEventModule) this.receiver).reportInfo(str, str2, str3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3) {
            invoke2(str, str2, str3);
            return Unit.INSTANCE;
        }
    }

    public void reportInfo(String str, String str2, String str3) {
        if (this.mIsInit) {
            C2337161GTv c2337161GTv = AbstractC2337061GTl.Companion;
            int sampleRate = getSampleRate();
            c2337161GTv.getClass();
            if (C2337161GTv.LIZ(sampleRate)) {
                C1G2H commonInfo = getCommonInfo();
                C1G2G c1g2g = new C1G2G();
                c1g2g.LJII("FreezeDetector");
                c1g2g.LIZLLL = str;
                c1g2g.LJ = str2;
                c1g2g.LJFF = str3;
                c1g2g.LJ(commonInfo);
                InterfaceC2337071GTm interfaceC2337071GTm = C2337121GTr.LIZ;
                if (interfaceC2337071GTm != null) {
                    interfaceC2337071GTm.LIZLLL(c1g2g);
                }
            }
        }
    }
}
