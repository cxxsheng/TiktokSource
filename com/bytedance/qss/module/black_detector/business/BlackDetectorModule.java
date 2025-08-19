package com.bytedance.qss.module.black_detector.business;

import X.AbstractC2337061GTl;
import X.C02HI;
import X.C0WT1;
import X.C0WT3;
import X.C1255290if6;
import X.C1G2G;
import X.C1G2H;
import X.C1GTT;
import X.C1GTW;
import X.C1GTY;
import X.C2337011GTg;
import X.C2337021GTh;
import X.C2337121GTr;
import X.C2337161GTv;
import X.C2337291GUi;
import X.InterfaceC1671830tUw;
import X.InterfaceC2337071GTm;
import X.InterfaceC856650XcK;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.blackinfodata.BlackInfoData;
import com.bytedance.qss.common.foreground.AppForegroundMgr;
import com.bytedance.qss.logger.LLog;
import com.bytedance.qss.module.black_detector.mainwork.TakeScreenShotBlackDetector$startTakeScreen$1;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes48.dex */
public final class BlackDetectorModule extends AbstractC2337061GTl implements InterfaceC1671830tUw {
    public static final C2337021GTh Companion = new Object() { // from class: X.1GTh
    };
    public boolean mIsInit;
    public C2337291GUi takeScreenShotAndDetector = new C2337291GUi();
    public C2337011GTg checkBlackByPath = new C2337011GTg();

    @Override // X.InterfaceC1671830tUw
    public boolean isBlackDetectorEnable() {
        return this.mIsInit;
    }

    @Override // X.AbstractC2337061GTl, X.InterfaceC2337141GTt
    public InterfaceC856650XcK taskFactory() {
        return new InterfaceC856650XcK() { // from class: X.1GUL
            public final C827900WSz LIZ = new C827900WSz("BlackDetector", 1);

            @Override // X.C0WT5
            public final C827900WSz getProperty() {
                return this.LIZ;
            }

            @Override // X.InterfaceC856650XcK
            public final InterfaceC856670XcM LJFF() {
                final C827900WSz c827900WSz = this.LIZ;
                return new AbstractC2337221GUb(c827900WSz) { // from class: X.1GUW
                    @Override // X.InterfaceC856680XcN
                    public final Unit run() {
                        LLog.LIZ("BlackDetectorTask", "BlackDetectorTask load success", new Object[0]);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    public void takeScreenShotAndBlackDetector() {
        if (this.mIsInit) {
            C2337291GUi c2337291GUi = this.takeScreenShotAndDetector;
            c2337291GUi.getClass();
            Rect rect = C1GTT.LIZ;
            int i = rect.left;
            if (i == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == 0) {
                return;
            }
            try {
                if (c2337291GUi.LIZ == null) {
                    c2337291GUi.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(rect.right - i, rect.bottom - rect.top, Bitmap.Config.ARGB_8888);
                }
                TransmitHandler transmitHandler = C02HI.LIZ;
                if (transmitHandler == null) {
                    return;
                }
                transmitHandler.post(new TakeScreenShotBlackDetector$startTakeScreen$1(c2337291GUi));
            } catch (Exception unused) {
            }
        }
    }

    @Override // X.InterfaceC1671830tUw
    public void setBlackDetectorRect(Rect rect) {
        if (this.mIsInit) {
            Rect rect2 = C1GTT.LIZ;
            C1GTT.LIZ = rect;
        }
    }

    @Override // X.InterfaceC1671830tUw
    public void setGetBlackDetectorInfos(Function0<BlackInfoData> function0) {
        if (this.mIsInit) {
            Rect rect = C1GTT.LIZ;
            C1GTT.LIZIZ = function0;
        }
    }

    @Override // X.InterfaceC1671830tUw
    public void setGetSurfaceInfos(Function0<BlackInfoData> function0) {
        if (this.mIsInit) {
            Rect rect = C1GTT.LIZ;
            C1GTT.LIZJ = function0;
        }
    }

    public void addBlackDetectorCallback(Function2<? super String, ? super String, Unit> function2) {
        if (this.mIsInit) {
            synchronized (Companion) {
                Rect rect = C1GTT.LIZ;
                List<Function2<String, String, Unit>> list = C1GTT.LJ;
                if (!list.contains(function2)) {
                    list.add(function2);
                }
            }
        }
    }

    public void removeBlackDetectorCallback(Function2<? super String, ? super String, Unit> function2) {
        if (this.mIsInit) {
            synchronized (Companion) {
                Rect rect = C1GTT.LIZ;
                List<Function2<String, String, Unit>> list = C1GTT.LJ;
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
        LLog.LIZ("BlackDetectorModule", "BlackDetectorModule install", new Object[0]);
        this.mIsInit = true;
        Context context = C0WT1.LIZIZ;
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C1255290if6());
            Rect rect = C1GTT.LIZ;
            C1GTT.LIZLLL = new AnonymousClass1(this);
            Lazy lazy = AppForegroundMgr.a;
            AppForegroundMgr.LIZ("BlackDetectorModule", new C0WT3() { // from class: X.1GTU
                public boolean a;

                @Override // X.C0WT3
                public final void LIZJ(String str) {
                }

                @Override // X.C0WT3
                public final void LIZLLL(String str) {
                    if (C1GTV.LIZ != 0 && System.currentTimeMillis() - C1GTV.LIZ <= 30000 && !this.a) {
                        this.a = true;
                        Rect rect2 = C1GTT.LIZ;
                        Function4<? super String, ? super String, ? super String, ? super String, Unit> function4 = C1GTT.LIZLLL;
                        if (function4 != null) {
                            function4.invoke("detectBlack_onStop", C1GTV.LIZIZ, C1GTV.LIZJ, C1GTV.LIZLLL);
                        }
                        Iterator<T> it = C1GTT.LJ.iterator();
                        while (it.hasNext()) {
                            ((Function2) it.next()).invoke("black", C1GTV.LIZLLL);
                        }
                    }
                }
            });
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
    }

    public void checkResAndReport(String str, BlackInfoData blackInfoData) {
        if (this.mIsInit) {
            C1GTW.LIZ(str, blackInfoData);
        }
    }

    @Override // X.InterfaceC1671830tUw
    public void checkBlackBitmap(Bitmap bitmap, int i) {
        TransmitHandler transmitHandler;
        if (this.mIsInit) {
            C2337291GUi c2337291GUi = this.takeScreenShotAndDetector;
            c2337291GUi.getClass();
            if (bitmap != null && !bitmap.isRecycled() && (transmitHandler = C02HI.LIZ) != null) {
                transmitHandler.post(new C1GTY(c2337291GUi, i, bitmap));
            }
        }
    }

    /* renamed from: com.bytedance.qss.module.black_detector.business.BlackDetectorModule$install$1, reason: invalid class name */
    /* loaded from: classes43.dex */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function4<String, String, String, String, Unit> {
        public AnonymousClass1(BlackDetectorModule blackDetectorModule) {
            super(4, blackDetectorModule);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "reportInfo";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(BlackDetectorModule.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "reportInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V";
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str, String str2, String str3, String str4) {
            ((BlackDetectorModule) this.receiver).reportInfo(str, str2, str3, str4);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, String str4) {
            invoke2(str, str2, str3, str4);
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1671830tUw
    public void CheckBlackByPath(final String str, String str2, long j, int i) {
        if (this.mIsInit) {
            final C2337011GTg c2337011GTg = this.checkBlackByPath;
            c2337011GTg.getClass();
            final Rect rect = C1GTT.LIZ;
            if (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == 0) {
                LLog.LIZIZ("BlackDetector", "rect is 0", new Object[0]);
                return;
            }
            TransmitHandler transmitHandler = C02HI.LIZ;
            if (transmitHandler == null) {
                return;
            }
            transmitHandler.post(new Runnable() { // from class: X.1GTf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    C2337011GTg c2337011GTg2 = c2337011GTg;
                    String str3 = str;
                    c2337011GTg2.getClass();
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str3);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                            try {
                                Rect rect2 = rect;
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, rect2.left, rect2.top, rect2.width(), rect.height());
                            } catch (Exception e) {
                                c2337011GTg.getClass();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("裁剪区域失败: ");
                                sb.append(e.getMessage());
                                LLog.LIZIZ("BlackDetector", StringBuilderCache.release(sb), new Object[0]);
                            }
                            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                                C2337011GTg c2337011GTg3 = c2337011GTg;
                                LLog lLog = LLog.LJ;
                                c2337011GTg3.getClass();
                                lLog.getClass();
                                LLog.LJ("BlackDetector", "无法创建裁剪后的Bitmap，跳过黑屏检测", new Object[0]);
                            } else {
                                if (C1776900wEP.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap)) {
                                    c2337011GTg.getClass();
                                    LLog.LIZ("BlackDetector", "指定区域发生黑屏", new Object[0]);
                                    c2337011GTg.LIZ.getClass();
                                    C1GTW.LIZ("user_screenshot_detector_black", null);
                                } else {
                                    c2337011GTg.getClass();
                                    LLog.LIZ("BlackDetector", "指定区域未发生黑屏", new Object[0]);
                                    c2337011GTg.LIZ.getClass();
                                    C1GTW.LIZ("user_screenshot_no_black", null);
                                }
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                            }
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                            return;
                        }
                    } catch (Exception e2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getBitmapFromPath error: ");
                        sb2.append(e2.getMessage());
                        LLog.LIZIZ("BlackDetector", StringBuilderCache.release(sb2), new Object[0]);
                    }
                    c2337011GTg.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("无法加载原始图片，路径: ");
                    sb3.append(str);
                    LLog.LIZIZ("BlackDetector", StringBuilderCache.release(sb3), new Object[0]);
                }
            });
        }
    }

    public void reportInfo(String str, String str2, String str3, String str4) {
        if (this.mIsInit) {
            C2337161GTv c2337161GTv = AbstractC2337061GTl.Companion;
            int sampleRate = getSampleRate();
            c2337161GTv.getClass();
            if (C2337161GTv.LIZ(sampleRate)) {
                C1G2H commonInfo = getCommonInfo();
                C1G2G c1g2g = new C1G2G();
                c1g2g.LJII("black_detector");
                c1g2g.LIZLLL = str2;
                c1g2g.LJ = str3;
                c1g2g.LJFF = str;
                c1g2g.LJI = str4;
                c1g2g.LJ(commonInfo);
                InterfaceC2337071GTm interfaceC2337071GTm = C2337121GTr.LIZ;
                if (interfaceC2337071GTm != null) {
                    interfaceC2337071GTm.LIZLLL(c1g2g);
                }
            }
        }
    }
}
