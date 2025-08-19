package com.ss.android.ugc.aweme.basic.utils;

import X.C04EM;
import X.C0ULZ;
import X.C1002310c54;
import X.C1002490c5M;
import X.C1002510c5O;
import X.C1002520c5P;
import X.C1002540c5R;
import X.C995620buH;
import X.C995640buJ;
import X.InterfaceC996750bw6;
import X.RunnableC1002480c5L;
import X.RunnableC1002530c5Q;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class NLynxShotHelper {
    public static volatile int LIZJ;
    public static NearbyPageType LIZLLL;
    public static final ConcurrentHashMap<String, Bitmap> LJII;
    public static final WeakHashMap<InterfaceC996750bw6, C1002510c5O> LJIIIIZZ;
    public static final TransmitHandler LJIIIZ;
    public static final Keva LJIIJ;
    public static boolean LJIIJJI;
    public static final RunnableC1002480c5L LJIIL;
    public static final Function0<Unit> LJIILIIL;
    public static final C1002540c5R LJIILJJIL;
    public static final C1002540c5R LJIILL;
    public static C1002490c5M LIZ = new C1002490c5M(0);
    public static boolean LIZIZ = true;
    public static final HashMap<NLynxShotScene, HashSet<String>> LJ = new HashMap<>();
    public static final HashMap<NLynxShotScene, HashSet<String>> LJFF = new HashMap<>();
    public static final HashSet<NLynxShotScene> LJI = new HashSet<>();

    public static void LIZIZ() {
        C1002540c5R c1002540c5R = LJIILJJIL;
        Function0<Unit> function0 = LJIILIIL;
        synchronized (c1002540c5R) {
            if (!c1002540c5R.LIZ) {
                c1002540c5R.LIZ = true;
                LJIIIZ.postDelayed(new RunnableC1002530c5Q(c1002540c5R, function0), 0L);
            }
        }
    }

    public static String LJII() {
        DisplayMetrics displayMetrics = AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(i2);
        sb.append('-');
        sb.append(f);
        return StringBuilderCache.release(sb);
    }

    static {
        new ArrayList();
        LJII = new ConcurrentHashMap<>();
        LJIIIIZZ = new WeakHashMap<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NLynxShotHelper_<clinit>_handler");
        LJIIIZ = transmitHandler;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("NLynxShotHelper", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LJIIJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LJIIL = RunnableC1002480c5L.a;
        LJIILIIL = AFLambdaS321S0000000_23.get$arr$(214);
        LJIILJJIL = new C1002540c5R();
        LJIILL = new C1002540c5R();
    }

    public static void LJIILIIL(NLynxShotScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJI.add(scene);
    }

    public static void LJIIIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        LIZJ = 1;
        LIZLLL = pageType;
        LJIIJJI(AFLambdaS321S0000000_23.get$arr$(215));
    }

    public static String LJIIJ(String cacheData) {
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        return new Regex("\"url_list\":\\[(.*?)\\]").replace(cacheData, AFLambdaS364S0000000_11.get$arr$(72));
    }

    public static LynxView LJFF(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof LynxView) {
            return (LynxView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                LynxView lynxViewLJFF = LJFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                if (lynxViewLJFF != null) {
                    return lynxViewLJFF;
                }
            }
        }
        return null;
    }

    public static int LJI(NLynxShotScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        List<NLynxShotScene> list = C1002490c5M.LJI;
        int i = 0;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next() == scene && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public static void LJIIJJI(Function0 function0) {
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            function0.invoke();
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new NLynxShotHelper$runOnBackgroundThread$1(function0, null), 3, null);
        }
    }

    public static void LJIILJJIL(int i, String str) {
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("code", String.valueOf(i));
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("message", str);
        C1002310c54.LIZJ("nearby_mall_lynx_screenshot_error", MapsKt__MapsKt.mapOf(pairArr));
    }

    public static void LIZ(NLynxShotScene scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str == null) {
            return;
        }
        HashMap<NLynxShotScene, HashSet<String>> map = LJFF;
        HashSet<String> hashSet = map.get(scene);
        if (hashSet == null) {
            map.put(scene, SetsKt__SetsKt.hashSetOf(str));
        } else {
            hashSet.add(str);
        }
        C1002540c5R c1002540c5R = LJIILL;
        synchronized (c1002540c5R) {
            if (!c1002540c5R.LIZ) {
                c1002540c5R.LIZ = true;
                LJIIIZ.postDelayed(new RunnableC1002530c5Q(c1002540c5R, null), 50L);
                LIZIZ();
            }
        }
        HashSet<String> hashSetRemove = LJ.remove(scene);
        if (hashSetRemove != null) {
            LJIIJJI(new ALambdaS854S0100000_23(hashSetRemove, (HashSet<String>) 180));
        }
    }

    public static void LJIIL(Bitmap bitmap, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".webp");
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()), "nearby_mall_lynx_image");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(file, strRelease)));
            Throwable th = null;
            try {
                bitmap.compress(Bitmap.CompressFormat.WEBP, 50, bufferedOutputStream);
                bufferedOutputStream.flush();
                CloseableKt.closeFinally(bufferedOutputStream, null);
            } finally {
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ut.nly", "sabittint1sto2", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIILJJIL(3, e.getMessage());
        }
    }

    public static void LJIIIIZZ(View view, final Function1 function1) {
        Activity activity;
        Window window;
        if (!LJIIJJI) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
            Intrinsics.checkNotNullParameter(view, "<this>");
            Context context = view.getContext();
            if (context instanceof Activity) {
                window = ((Activity) context).getWindow();
            } else {
                if (!(context instanceof ContextWrapper)) {
                    return;
                }
                Context baseContext = ((ContextWrapper) context).getBaseContext();
                if (!(baseContext instanceof Activity) || (activity = (Activity) baseContext) == null) {
                    return;
                } else {
                    window = activity.getWindow();
                }
            }
            if (window != null) {
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                int i = iArr[0];
                Rect rect = new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
                PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.069D
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i2) {
                        if (i2 == 0) {
                            function1.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        } else {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        }
                    }
                };
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NLynxShotHelper_getViewPixelCopy");
                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                    Object[] objArr = {window, rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler};
                    if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                        extraInfo.setHashTokenValue(8467306);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                PixelCopy.request(window, rect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, transmitHandler);
            }
        }
    }

    public static boolean LJ(final Object obj, NLynxShotScene scene, boolean z) {
        HashSet<String> hashSet;
        C04EM cacheMockImageView;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LJI.contains(scene) || (((hashSet = LJFF.get(scene)) != null && (!hashSet.isEmpty())) || z)) {
            return true;
        }
        if (!(obj instanceof InterfaceC996750bw6) || (cacheMockImageView = ((InterfaceC996750bw6) obj).getCacheMockImageView()) == null || cacheMockImageView.getVisibility() != 0) {
            return false;
        }
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0bwC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMExtKt.LJI(((InterfaceC996750bw6) obj).getCacheMockImageView());
            }
        });
        return false;
    }

    public static boolean LIZJ(Object obj, NLynxShotScene scene, C1002520c5P param, final boolean z, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(param, "param");
        boolean z2 = param.LIZ;
        String str = param.LIZIZ;
        String str2 = param.LIZJ;
        boolean z3 = false;
        if (!C995620buH.LIZLLL()) {
            return false;
        }
        Integer numValueOf = null;
        bitmap = null;
        bitmap = null;
        final Bitmap bitmap = null;
        if (obj != null && (obj instanceof InterfaceC996750bw6) && str != null && str2 != null) {
            final InterfaceC996750bw6 interfaceC996750bw6 = (InterfaceC996750bw6) obj;
            final C04EM cacheMockImageView = interfaceC996750bw6.getCacheMockImageView();
            if (cacheMockImageView == null) {
                return false;
            }
            if (z2) {
                LIZ.LIZLLL++;
                ((ArrayList) C1002490c5M.LJI).add(scene);
                ConcurrentHashMap<String, Bitmap> concurrentHashMap = LJII;
                if (!concurrentHashMap.isEmpty()) {
                    String strLJII = LJII();
                    String string = LJIIJ.getString("nearby_mall_lynx_image_screen_info", "");
                    if (!Intrinsics.areEqual(strLJII, string)) {
                        concurrentHashMap.clear();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("origin:");
                        sb.append(strLJII);
                        sb.append(" current:");
                        sb.append(string);
                        LJIILJJIL(4, StringBuilderCache.release(sb));
                    } else {
                        Bitmap bitmap2 = concurrentHashMap.get(str2);
                        if (bitmap2 != null) {
                            bitmap = bitmap2;
                            LIZ.LIZIZ++;
                            z3 = true;
                        }
                    }
                }
                MainThreadPostUtils.LJ(new Runnable() { // from class: X.0bw8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cacheMockImageView, new FrameLayout.LayoutParams(-2, -2));
                        Bitmap bitmap3 = bitmap;
                        if (bitmap3 != null) {
                            C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                            InterfaceC996750bw6 interfaceC996750bw62 = interfaceC996750bw6;
                            C04EM c04em = cacheMockImageView;
                            int i3 = i;
                            int i4 = i2;
                            RunnableC996780bw9 runnableC996780bw9 = new RunnableC996780bw9(c04em, bitmap3, i3);
                            if (i4 > 0) {
                                interfaceC996750bw62.LJIIIIZZ(i4, runnableC996780bw9);
                            } else {
                                runnableC996780bw9.run();
                            }
                        } else {
                            IMExtKt.LJI(cacheMockImageView);
                        }
                        interfaceC996750bw6.LIZJ();
                    }
                });
            } else {
                if (LJ(obj, scene, false)) {
                    C1002540c5R c1002540c5R = LJIILJJIL;
                    Function0<Unit> function0 = LJIILIIL;
                    synchronized (c1002540c5R) {
                        if (!c1002540c5R.LIZ) {
                            c1002540c5R.LIZ = true;
                            LJIIIZ.postDelayed(new RunnableC1002530c5Q(c1002540c5R, function0), 0L);
                        }
                    }
                    LJIIIIZZ.put(obj, new C1002510c5O(scene, str, str2));
                }
                MainThreadPostUtils.LJ(new Runnable() { // from class: com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper$hideBitmap$1
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0bw7, java.lang.Runnable] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        int iIntValue;
                        Integer numLIZIZ;
                        interfaceC996750bw6.LIZJ();
                        C04EM c04em = cacheMockImageView;
                        if (c04em != null && c04em.getVisibility() == 0) {
                            final Ref.IntRef intRef = new Ref.IntRef();
                            C995640buJ c995640buJ = C995620buH.LIZ;
                            C995640buJ c995640buJ2 = C995620buH.LIZ;
                            if (c995640buJ2 != null && (numLIZIZ = c995640buJ2.LIZIZ()) != null && numLIZIZ.intValue() != 0) {
                                iIntValue = numLIZIZ.intValue();
                            } else {
                                iIntValue = 5;
                            }
                            intRef.element = iIntValue;
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            final InterfaceC996750bw6 interfaceC996750bw62 = interfaceC996750bw6;
                            final C04EM c04em2 = cacheMockImageView;
                            ?? r2 = new Runnable() { // from class: X.0bw7
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    View view;
                                    Integer numValueOf2;
                                    Integer numValueOf3;
                                    Integer numValueOf4;
                                    C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                                    Object obj2 = interfaceC996750bw62;
                                    Integer numValueOf5 = null;
                                    if (obj2 instanceof ViewGroup) {
                                        view = (View) obj2;
                                    } else {
                                        view = null;
                                    }
                                    LynxView lynxViewLJFF = NLynxShotHelper.LJFF(view);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("准备隐藏贴图 view(");
                                    sb2.append(interfaceC996750bw62.hashCode());
                                    sb2.append(") innerLynxView(");
                                    if (lynxViewLJFF != null) {
                                        numValueOf2 = Integer.valueOf(lynxViewLJFF.getWidth());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    sb2.append(numValueOf2);
                                    sb2.append(' ');
                                    if (lynxViewLJFF != null) {
                                        numValueOf3 = Integer.valueOf(lynxViewLJFF.getHeight());
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    sb2.append(numValueOf3);
                                    sb2.append(')');
                                    StringBuilderCache.release(sb2);
                                    if ((lynxViewLJFF == null || lynxViewLJFF.getHeight() == 0) && intRef.element != 0) {
                                        MainThreadPostUtils.LIZJ(objectRef.element, 16L);
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("最终隐藏 view(");
                                        sb3.append(interfaceC996750bw62.hashCode());
                                        sb3.append(") innerLynxView(");
                                        if (lynxViewLJFF != null) {
                                            numValueOf4 = Integer.valueOf(lynxViewLJFF.getWidth());
                                        } else {
                                            numValueOf4 = null;
                                        }
                                        sb3.append(numValueOf4);
                                        sb3.append(' ');
                                        if (lynxViewLJFF != null) {
                                            numValueOf5 = Integer.valueOf(lynxViewLJFF.getHeight());
                                        }
                                        sb3.append(numValueOf5);
                                        sb3.append(')');
                                        StringBuilderCache.release(sb3);
                                        IMExtKt.LJI(c04em2);
                                        interfaceC996750bw62.LJII();
                                    }
                                    Ref.IntRef intRef2 = intRef;
                                    intRef2.element--;
                                }
                            };
                            objectRef.element = r2;
                            if (z) {
                                interfaceC996750bw62.setHideAction(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper$hideBitmap$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        objectRef.element.run();
                                        return Unit.INSTANCE;
                                    }
                                });
                            } else {
                                r2.run();
                            }
                        }
                    }
                });
            }
            interfaceC996750bw6.setIsOverlayMockImage(z3);
            return z3;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("跳过checkImage isViewShot(");
        sb2.append(!(obj instanceof InterfaceC996750bw6));
        sb2.append(")  view(");
        if (obj != null) {
            numValueOf = Integer.valueOf(obj.hashCode());
        }
        sb2.append(numValueOf);
        sb2.append(") dataId(");
        sb2.append(str);
        sb2.append(") fileName(");
        sb2.append(str2);
        sb2.append(')');
        StringBuilderCache.release(sb2);
        return false;
    }

    public static boolean LJIILL(ViewGroup viewGroup, NLynxShotScene scene, boolean z, String str, boolean z2, int i, int i2) {
        boolean zLJ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i3 = C0ULZ.LIZ[scene.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                zLJ = C995620buH.LJI();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            zLJ = C995620buH.LJ();
        }
        if (zLJ && LJ(viewGroup, scene, z)) {
            String strHexDigest = Md5Utils.hexDigest(str);
            if (LIZJ(viewGroup, scene, new C1002520c5P(z, strHexDigest, strHexDigest), z2, i, i2)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
