package com.bytedance.oscar.channel;

import X.C0G0J;
import X.C0WE2;
import X.C0WNU;
import X.C0WST;
import X.C0WTJ;
import X.C0WTS;
import X.C0WZS;
import X.C823930WDs;
import X.C857760Xe7;
import X.InterfaceC857830XeE;
import X.RunnableC858070Xec;
import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.AppGraphResponse;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.model.BDRRUIElement;
import com.bytedance.oscar.channel.model.BDRRUIGesture;
import com.bytedance.oscar.channel.model.BDRRUIGestureTouchDirections;
import com.bytedance.oscar.channel.model.BDRRUITouch;
import com.bytedance.oscar.channel.model.ClientCmd;
import com.bytedance.oscar.channel.model.GraphData;
import com.bytedance.oscar.channel.model.NewBDRRUIElement;
import com.bytedance.oscar.channel.model.OptionModel;
import com.bytedance.oscar.channel.model.OscarFinalNetResponse;
import com.bytedance.oscar.channel.model.OscarNetRequest;
import com.bytedance.oscar.channel.model.ServerCmd;
import com.bytedance.oscar.channel.model.ServerCmdData;
import com.bytedance.oscar.channel.model.UIElementCodeInfo;
import com.bytedance.oscar.channel.model.UIElementFrameRoot;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.bytedance.oscar.common.view.FWindow;
import com.bytedance.oscar.common.view.FloatingWindowManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.DispatchType;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import okhttp3.WebSocket;

/* loaded from: classes14.dex */
public final class CmdManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static ServerCmd LIZIZ;
    public static final Map<Long, BDRRUIGesture> LIZJ;
    public static final Map<Long, GraphData> LIZLLL;
    public static boolean LJ;
    public static final HashMap<String, BDRRUIElement> LJFF;
    public static final OscarGestureCopyOnWriteArrayList LJI;
    public static int LJII;
    public static double LJIIIIZZ;
    public static int LJIIIZ;
    public static final OscarNetCopyOnWriteArrayList LJIIJ;
    public static OscarFinalNetResponse LJIIJJI;
    public static final Map<String, Map<String, List<OscarNetRequest>>> LJIIL;
    public static final OscarOptionCopyOnWriteArrayList LJIILIIL;
    public static InterfaceC857830XeE LJIILJJIL;
    public static WebSocket LJIILL;
    public static final Lazy LJIILLIIL;
    public static boolean LJIIZILJ;
    public static double LJIJ;
    public static int LJIJI;
    public static String LJIJJ;
    public static int LJIJJLI;
    public static String LJIL;
    public static JsonObject LJJ;
    public static final CmdManager LJJI;

    public enum ClickType {
        MOVE,
        CLICK,
        LONG_CLICK
    }

    public static C0WNU LJIJJLI() {
        Lazy lazy = LJIILLIIL;
        KProperty[] kPropertyArr = LIZ;
        return (C0WNU) lazy.getValue();
    }

    public static void LJJIJIIJI() {
        LJIJI = 0;
    }

    public static ServerCmd LJIIL() {
        return LIZIZ;
    }

    public static String LJIILIIL() {
        return LJIJJ;
    }

    public static String LJIILL() {
        return LJIL;
    }

    public static OscarNetCopyOnWriteArrayList LJIILLIIL() {
        return LJIIJ;
    }

    public static OscarFinalNetResponse LJIJI() {
        return LJIIJJI;
    }

    public static Map LJIJJ() {
        return LJIIL;
    }

    public static boolean LJJII() {
        return LJIIZILJ;
    }

    public static final class OscarGestureCopyOnWriteArrayList extends CopyOnWriteArrayList<BDRRUIGesture> {
        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        public /* bridge */ boolean contains(BDRRUIGesture bDRRUIGesture) {
            return super.contains((Object) bDRRUIGesture);
        }

        public /* bridge */ int indexOf(BDRRUIGesture bDRRUIGesture) {
            return super.indexOf((Object) bDRRUIGesture);
        }

        public /* bridge */ int lastIndexOf(BDRRUIGesture bDRRUIGesture) {
            return super.lastIndexOf((Object) bDRRUIGesture);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ BDRRUIGesture remove(int i) {
            return removeAt(i);
        }

        public /* bridge */ BDRRUIGesture removeAt(int i) {
            return remove(i);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj != null && !(obj instanceof BDRRUIGesture)) {
                return false;
            }
            return contains((BDRRUIGesture) obj);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj != null && !(obj instanceof BDRRUIGesture)) {
                return -1;
            }
            return indexOf((BDRRUIGesture) obj);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj != null && !(obj instanceof BDRRUIGesture)) {
                return -1;
            }
            return lastIndexOf((BDRRUIGesture) obj);
        }

        public /* bridge */ boolean remove(BDRRUIGesture bDRRUIGesture) {
            return super.remove((Object) bDRRUIGesture);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean remove(Object obj) {
            if (obj != null && !(obj instanceof BDRRUIGesture)) {
                return false;
            }
            return remove((BDRRUIGesture) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public boolean add(BDRRUIGesture bDRRUIGesture) {
            Object objInvoke;
            DirectorModuleApi directorModuleApiInvoke;
            DirectorModuleApi directorModuleApi = null;
            if (C0WE2.LIZ) {
                Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                if (function0 != null) {
                    directorModuleApiInvoke = function0.invoke();
                } else {
                    directorModuleApiInvoke = null;
                }
                if (directorModuleApiInvoke instanceof DirectorModuleApi) {
                    directorModuleApi = directorModuleApiInvoke;
                }
                directorModuleApi = directorModuleApi;
                if (directorModuleApi == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get ");
                    sb.append(DirectorModuleApi.class.getName());
                    sb.append(" before init, ");
                    sb.append("please check your init logic, and ensure deploy by reflect in SpearCollector");
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } else {
                try {
                    Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                    if (function02 != null) {
                        objInvoke = function02.invoke();
                    } else {
                        objInvoke = null;
                    }
                    if (!(objInvoke instanceof DirectorModuleApi)) {
                        objInvoke = null;
                    }
                    directorModuleApi = (DirectorModuleApi) objInvoke;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.cha1.CmdManager$OscarGestureCopyOnWriteArrayList", "a", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (directorModuleApi != null && !directorModuleApi.isCapturing()) {
                return false;
            }
            if (bDRRUIGesture.isHistory()) {
                LLog.LIZIZ("CmdManager", "history gestureArr add element:" + bDRRUIGesture, new Object[0]);
                return super.add((OscarGestureCopyOnWriteArrayList) bDRRUIGesture);
            }
            double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
            CmdManager cmdManager = CmdManager.LJJI;
            cmdManager.getClass();
            if (CmdManager.LJIJ == 0.0d) {
                LLog.LIZJ("CmdManager", "startCaptureTime is 0!!!!!!!!!!", new Object[0]);
                cmdManager.getClass();
                double d = CmdManager.LJIIIIZZ;
                cmdManager.getClass();
                CmdManager.LJIJ = d;
            }
            cmdManager.getClass();
            bDRRUIGesture.setBeginTime(dCurrentTimeMillis - CmdManager.LJIJ);
            if (bDRRUIGesture.getAbsoluteTimeMs() == 0) {
                bDRRUIGesture.setAbsoluteTimeMs(System.currentTimeMillis());
            }
            if (size() >= 1) {
                bDRRUIGesture.setGestureDelay(bDRRUIGesture.getBeginTime() - get(size() - 1).getBeginTime());
            } else {
                bDRRUIGesture.setGestureDelay(0.0d);
            }
            StringBuilder sb2 = new StringBuilder("gesture add element:");
            sb2.append(bDRRUIGesture);
            sb2.append(", cutTimeSeconds:");
            sb2.append(dCurrentTimeMillis);
            sb2.append(", startCaptureTime=");
            cmdManager.getClass();
            sb2.append(CmdManager.LJIJ);
            LLog.LIZIZ("CmdManager", sb2.toString(), new Object[0]);
            return super.add((OscarGestureCopyOnWriteArrayList) bDRRUIGesture);
        }
    }

    public static final class OscarNetCopyOnWriteArrayList extends CopyOnWriteArrayList<OscarNetRequest> {
        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        public /* bridge */ boolean contains(OscarNetRequest oscarNetRequest) {
            return super.contains((Object) oscarNetRequest);
        }

        public /* bridge */ int indexOf(OscarNetRequest oscarNetRequest) {
            return super.indexOf((Object) oscarNetRequest);
        }

        public /* bridge */ int lastIndexOf(OscarNetRequest oscarNetRequest) {
            return super.lastIndexOf((Object) oscarNetRequest);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ OscarNetRequest remove(int i) {
            return removeAt(i);
        }

        public /* bridge */ OscarNetRequest removeAt(int i) {
            return remove(i);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj != null && !(obj instanceof OscarNetRequest)) {
                return false;
            }
            return contains((OscarNetRequest) obj);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj != null && !(obj instanceof OscarNetRequest)) {
                return -1;
            }
            return indexOf((OscarNetRequest) obj);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj != null && !(obj instanceof OscarNetRequest)) {
                return -1;
            }
            return lastIndexOf((OscarNetRequest) obj);
        }

        public /* bridge */ boolean remove(OscarNetRequest oscarNetRequest) {
            return super.remove((Object) oscarNetRequest);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean remove(Object obj) {
            if (obj != null && !(obj instanceof OscarNetRequest)) {
                return false;
            }
            return remove((OscarNetRequest) obj);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public boolean add(OscarNetRequest oscarNetRequest) {
            DirectorModuleApi directorModuleApi;
            Object objInvoke;
            Object objInvoke2;
            String path = null;
            if (C0WE2.LIZ) {
                Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                if (function0 != null) {
                    objInvoke2 = function0.invoke();
                } else {
                    objInvoke2 = null;
                }
                if (!(objInvoke2 instanceof DirectorModuleApi)) {
                    objInvoke2 = null;
                }
                directorModuleApi = (DirectorModuleApi) objInvoke2;
                if (directorModuleApi == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get ");
                    sb.append(DirectorModuleApi.class.getName());
                    sb.append(" before init, ");
                    sb.append("please check your init logic, and ensure deploy by reflect in SpearCollector");
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } else {
                try {
                    Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                    if (function02 != null) {
                        objInvoke = function02.invoke();
                    } else {
                        objInvoke = null;
                    }
                    if (!(objInvoke instanceof DirectorModuleApi)) {
                        objInvoke = null;
                    }
                    directorModuleApi = (DirectorModuleApi) objInvoke;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.cha1.CmdManager$OscarNetCopyOnWriteArrayList", "a", "java/lang/Throwable", ProfileManager.VERSION);
                    directorModuleApi = null;
                }
            }
            if (directorModuleApi == null || !directorModuleApi.isCapturing()) {
                CmdManager.LJJI.getClass();
                if (!CmdManager.LJIIZILJ) {
                    LLog.LIZIZ("CmdManager", "并没有开启录制或者回放，不会记录网络信息", new Object[0]);
                    return false;
                }
            }
            if (oscarNetRequest != null && oscarNetRequest.isHistory()) {
                LLog.LIZIZ("CmdManager", "history netArr add element:" + oscarNetRequest, new Object[0]);
                return super.add((OscarNetCopyOnWriteArrayList) oscarNetRequest);
            }
            StringBuilder sb2 = new StringBuilder("添加了第");
            sb2.append(size() + 1);
            sb2.append("个网络,action=");
            if (oscarNetRequest != null) {
                path = oscarNetRequest.getPath();
            }
            sb2.append(path);
            LLog.LIZJ("CmdManager", sb2.toString(), new Object[0]);
            double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
            CmdManager cmdManager = CmdManager.LJJI;
            cmdManager.getClass();
            if (CmdManager.LJIJ == 0.0d) {
                cmdManager.getClass();
                double d = CmdManager.LJIIIIZZ;
                cmdManager.getClass();
                CmdManager.LJIJ = d;
            }
            if (oscarNetRequest != null) {
                cmdManager.getClass();
                oscarNetRequest.setRecordTime(dCurrentTimeMillis - CmdManager.LJIJ);
            }
            return super.add((OscarNetCopyOnWriteArrayList) oscarNetRequest);
        }
    }

    public static final class OscarOptionCopyOnWriteArrayList extends CopyOnWriteArrayList<OptionModel> {
        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        public /* bridge */ boolean contains(OptionModel optionModel) {
            return super.contains((Object) optionModel);
        }

        public /* bridge */ int indexOf(OptionModel optionModel) {
            return super.indexOf((Object) optionModel);
        }

        public /* bridge */ int lastIndexOf(OptionModel optionModel) {
            return super.lastIndexOf((Object) optionModel);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ OptionModel remove(int i) {
            return removeAt(i);
        }

        public /* bridge */ OptionModel removeAt(int i) {
            return remove(i);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj != null && !(obj instanceof OptionModel)) {
                return false;
            }
            return contains((OptionModel) obj);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj != null && !(obj instanceof OptionModel)) {
                return -1;
            }
            return indexOf((OptionModel) obj);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj != null && !(obj instanceof OptionModel)) {
                return -1;
            }
            return lastIndexOf((OptionModel) obj);
        }

        public /* bridge */ boolean remove(OptionModel optionModel) {
            return super.remove((Object) optionModel);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public final /* bridge */ boolean remove(Object obj) {
            if (obj != null && !(obj instanceof OptionModel)) {
                return false;
            }
            return remove((OptionModel) obj);
        }

        @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
        public boolean add(OptionModel optionModel) {
            DirectorModuleApi directorModuleApi;
            Object objInvoke;
            String operationType;
            Object objInvoke2;
            Integer numValueOf = null;
            if (C0WE2.LIZ) {
                Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                if (function0 != null) {
                    objInvoke2 = function0.invoke();
                } else {
                    objInvoke2 = null;
                }
                if (!(objInvoke2 instanceof DirectorModuleApi)) {
                    objInvoke2 = null;
                }
                directorModuleApi = (DirectorModuleApi) objInvoke2;
                if (directorModuleApi == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get ");
                    sb.append(DirectorModuleApi.class.getName());
                    sb.append(" before init, ");
                    sb.append("please check your init logic, and ensure deploy by reflect in SpearCollector");
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } else {
                try {
                    Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                    if (function02 != null) {
                        objInvoke = function02.invoke();
                    } else {
                        objInvoke = null;
                    }
                    if (!(objInvoke instanceof DirectorModuleApi)) {
                        objInvoke = null;
                    }
                    directorModuleApi = (DirectorModuleApi) objInvoke;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.cha1.CmdManager$OscarOptionCopyOnWriteArrayList", "a", "java/lang/Throwable", ProfileManager.VERSION);
                    directorModuleApi = null;
                }
            }
            if (directorModuleApi != null && !directorModuleApi.isCapturing()) {
                return false;
            }
            if (optionModel != null && optionModel.isHistory()) {
                LLog.LIZIZ("CmdManager", "history optionArr add element:" + optionModel, new Object[0]);
                return super.add((OscarOptionCopyOnWriteArrayList) optionModel);
            }
            double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
            CmdManager cmdManager = CmdManager.LJJI;
            cmdManager.getClass();
            if (CmdManager.LJIJ == 0.0d) {
                cmdManager.getClass();
                double d = CmdManager.LJIIIIZZ;
                cmdManager.getClass();
                CmdManager.LJIJ = d;
            }
            if (optionModel != null) {
                cmdManager.getClass();
                optionModel.setTimestamp(dCurrentTimeMillis - CmdManager.LJIJ);
            }
            StringBuilder sb2 = new StringBuilder("添加了第");
            sb2.append(size() + 1);
            sb2.append("个操作,action=");
            if (optionModel != null) {
                operationType = optionModel.getOperationType();
            } else {
                operationType = null;
            }
            sb2.append(operationType);
            sb2.append(",delay=");
            if (optionModel != null) {
                numValueOf = Integer.valueOf(optionModel.getDelay());
            }
            sb2.append(numValueOf);
            sb2.append(",timestamp=");
            sb2.append(System.currentTimeMillis() / 1000.0f);
            sb2.append('-');
            cmdManager.getClass();
            sb2.append(CmdManager.LJIJ);
            LLog.LIZJ("CmdManager", sb2.toString(), new Object[0]);
            return super.add((OscarOptionCopyOnWriteArrayList) optionModel);
        }
    }

    public static boolean LJ() {
        if (!LJJIFFI() && !LJIIZILJ) {
            return true;
        }
        return false;
    }

    public static InterfaceC857830XeE LJIIJJI() {
        InterfaceC857830XeE interfaceC857830XeE = LJIILJJIL;
        if (interfaceC857830XeE == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
        }
        return interfaceC857830XeE;
    }

    public static NetFilterList LJIILJJIL() {
        InterfaceC857830XeE interfaceC857830XeE = LJIILJJIL;
        if (interfaceC857830XeE == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
        }
        return interfaceC857830XeE.LJIIIIZZ();
    }

    public static boolean LJJIFFI() {
        ServerCmdData data;
        ServerCmd serverCmd = LIZIZ;
        if (serverCmd != null && (data = serverCmd.getData()) != null && data.getSessionType() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap LJIIJ() throws InterruptedException {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        LJIJJLI().post(new RunnableC858070Xec(objectRef, countDownLatch));
        countDownLatch.await(10L, TimeUnit.SECONDS);
        return (Bitmap) objectRef.element;
    }

    public static ArrayList LJIIZILJ() throws InterruptedException {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        final ArrayList arrayList = new ArrayList();
        Intrinsics.checkExpressionValueIsNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), "Looper.getMainLooper()");
        if (!Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(r1))) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            LJIJJLI().post(new Runnable() { // from class: X.0Xeb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CmdManager cmdManager = CmdManager.LJJI;
                    ArrayList arrayList2 = arrayList;
                    cmdManager.getClass();
                    CmdManager.LJIJ(arrayList2);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(10L, TimeUnit.SECONDS);
            return arrayList;
        }
        LJIJ(arrayList);
        return arrayList;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CmdManager.class), "uiHandler", "getUiHandler()Lcom/bytedance/oscar/threads/OscarHandler;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJJI = new CmdManager();
        LIZJ = new LinkedHashMap();
        LIZLLL = new LinkedHashMap();
        LJFF = new HashMap<>();
        LJI = new OscarGestureCopyOnWriteArrayList();
        LJIIJ = new OscarNetCopyOnWriteArrayList();
        LJIIL = new LinkedHashMap();
        LJIILIIL = new OscarOptionCopyOnWriteArrayList();
        LJIILLIIL = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(100));
        LJIJJ = "";
        LJIJJLI = -1;
        LJIL = "";
    }

    public static void LJJIIZI(boolean z) {
        LJIIZILJ = z;
    }

    public static void LJJIJ(ServerCmd serverCmd) {
        LIZIZ = serverCmd;
    }

    public static void LJJIJIIJIL(String str) {
        LJIJJ = str;
    }

    public static void LJJIJL(JsonObject jsonObject) {
        LJJ = jsonObject;
    }

    public static void LJJIJLIJ(OscarFinalNetResponse oscarFinalNetResponse) {
        LJIIJJI = oscarFinalNetResponse;
    }

    public static String LJIL(View view) {
        int iIdentityHashCode = System.identityHashCode(view);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(view.getClass().getName());
        sb.append('|');
        sb.append(view.getId());
        sb.append('|');
        sb.append(iIdentityHashCode);
        sb.append('|');
        sb.append(view.getWidth());
        sb.append('|');
        sb.append(view.getHeight());
        return StringBuilderCache.release(sb);
    }

    public static void LJJ(final View view) {
        Object systemService = view.getContext().getSystemService("input_method");
        if (!(systemService instanceof InputMethodManager)) {
            systemService = null;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (inputMethodManager != null && inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0)) {
            return;
        }
        int i = LJIJI + 1;
        LJIJI = i;
        if (i > 1) {
            return;
        }
        LJIJJLI().postDelayed(new Runnable() { // from class: X.0Xef
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CmdManager cmdManager = CmdManager.LJJI;
                View view2 = view;
                cmdManager.getClass();
                CmdManager.LJJ(view2);
            }
        }, 1000L);
    }

    public static void LJJI(Application application) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "oscar_sp_file", 0);
        String string = sharedPreferences.getString("caseaiRecord", "");
        String string2 = sharedPreferences.getString("caseaiAB_settings", "");
        if (string2 == null) {
            Intrinsics.throwNpe();
        }
        LJIL = string2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPrepareCaseRecordData prepareCaseCmd:");
        sb.append(string);
        LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb), new Object[0]);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0WST.LIZ(DispatchType.IO), null, new CmdManager$initPrepareCaseRecordData$1(string, null), 2, null);
    }

    public static boolean LJJIII(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BDRRUIElement bDRRUIElement = (BDRRUIElement) it.next();
            InterfaceC857830XeE interfaceC857830XeE = LJIILJJIL;
            if (interfaceC857830XeE == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
            }
            if (interfaceC857830XeE.LJJIIZ().contains(bDRRUIElement.getCodeInfo().getFullCls()) && bDRRUIElement.getCodeInfo().isVisible()) {
                LLog.LIZJ("CmdManager", "page is loading,GetState failed!", new Object[0]);
                return true;
            }
        }
        return false;
    }

    public static void LJJJ(ClientCmd clientCmd) throws InterruptedException {
        WebSocket webSocket;
        String strLIZIZ = C857760Xe7.LIZIZ(clientCmd);
        if (strLIZIZ != null && (webSocket = LJIILL) != null) {
            Boolean boolValueOf = Boolean.valueOf(webSocket.send(strLIZIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("client cmd consume:");
            sb.append(boolValueOf);
            sb.append(": ");
            sb.append(strLIZIZ);
            LLog.LIZIZ("OSCAR_TAG", StringBuilderCache.release(sb), new Object[0]);
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                int i = LJII + 1;
                LJII = i;
                if (i == 3) {
                    InterfaceC857830XeE interfaceC857830XeE = LJIILJJIL;
                    if (interfaceC857830XeE == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
                    }
                    String strLJJII = interfaceC857830XeE.LJJII();
                    InterfaceC857830XeE interfaceC857830XeE2 = LJIILJJIL;
                    if (interfaceC857830XeE2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
                    }
                    LJI(strLJJII, interfaceC857830XeE2.LJJIIJZLJL());
                    LJII = 0;
                }
                Thread.sleep(PageSessionHandleDelay.DEFAULT);
                LJJJ(clientCmd);
                return;
            }
            LJII = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071 A[PHI: r6
      0x0071: PHI (r6v14 android.view.View) = (r6v1 android.view.View), (r6v16 android.view.View) binds: [B:33:0x006f, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092 A[PHI: r6
      0x0092: PHI (r6v13 android.view.View) = (r6v3 android.view.View), (r6v14 android.view.View) binds: [B:43:0x0090, B:37:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d A[PHI: r6
      0x011d: PHI (r6v12 android.view.View) = (r6v6 android.view.View), (r6v5 android.view.View) binds: [B:78:0x011b, B:63:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0127 A[PHI: r6
      0x0127: PHI (r6v8 android.view.View) = (r6v6 android.view.View), (r6v12 android.view.View), (r6v12 android.view.View) binds: [B:78:0x011b, B:80:0x011f, B:82:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View LJIIIIZZ(com.bytedance.oscar.channel.model.ServerCmd r9) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.oscar.channel.CmdManager.LJIIIIZZ(com.bytedance.oscar.channel.model.ServerCmd):android.view.View");
    }

    public static void LJIJ(ArrayList arrayList) {
        Window window;
        Window window2;
        LJFF.clear();
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        if (topActivity != null) {
            if (FloatingWindowManager.LIZ(topActivity)) {
                LLog.LIZIZ("CmdManager", "activity + dialog uiTree", new Object[0]);
                Activity topActivity2 = AppLifeCircleMgr.getTopActivity();
                if (topActivity2 != null && (window2 = topActivity2.getWindow()) != null) {
                    LLog.LIZIZ("CmdManager", "createUIApplication", new Object[0]);
                    AtomicInteger atomicInteger = new AtomicInteger(0);
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                    Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "activityWindow.decorView");
                    View rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView();
                    Intrinsics.checkExpressionValueIsNotNull(rootView, "activityWindow.decorView.rootView");
                    arrayList.add(LJFF(rootView, atomicInteger));
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                    Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, "activityWindow.decorView");
                    View rootView2 = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getRootView();
                    Intrinsics.checkExpressionValueIsNotNull(rootView2, "activityWindow.decorView.rootView");
                    arrayList.addAll(LJJJI(rootView2, 0, atomicInteger));
                    Activity topActivity3 = AppLifeCircleMgr.getTopActivity();
                    if (topActivity3 == null) {
                        Intrinsics.throwNpe();
                    }
                    Window window3 = topActivity3.getWindow();
                    Intrinsics.checkExpressionValueIsNotNull(window3, "activity.window");
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3);
                    Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3, "activity.window.decorView");
                    IBinder windowToken = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3.getWindowToken();
                    FWindow.LJI.getClass();
                    List listLIZIZ = FWindow.LIZIZ();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                    Iterator it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(it.next());
                    }
                    List list = CollectionsKt___CollectionsKt.toList(arrayList2);
                    Iterator it2 = list.iterator();
                    int i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            if (Intrinsics.areEqual(it2.next(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3)) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    FWindow.LJI.getClass();
                    List listLIZ = FWindow.LIZ();
                    IBinder iBinder = ((WindowManager.LayoutParams) listLIZ.get(i)).token;
                    ArrayList arrayList3 = new ArrayList();
                    int i2 = 0;
                    for (Object obj : listLIZ) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        IBinder iBinder2 = ((WindowManager.LayoutParams) obj).token;
                        if (i2 != i && (Intrinsics.areEqual(iBinder2, windowToken) || iBinder2 == null || Intrinsics.areEqual(iBinder2, iBinder))) {
                            arrayList3.add(list.get(i2));
                        }
                        i2 = i3;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dialogRootView.size=");
                    sb.append(arrayList3.size());
                    LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb), new Object[0]);
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        View view = (View) it3.next();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("element cls: ");
                        sb2.append(view);
                        LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb2), new Object[0]);
                        View rootView3 = view.getRootView();
                        Intrinsics.checkExpressionValueIsNotNull(rootView3, "floatElement.rootView");
                        arrayList.addAll(LJJJI(rootView3, 0, atomicInteger));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("traverseViewTree, total idx=");
                    sb3.append(atomicInteger.get());
                    LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb3), new Object[0]);
                    return;
                }
                return;
            }
            LLog.LIZIZ("CmdManager", "activity uiTree", new Object[0]);
            Activity topActivity4 = AppLifeCircleMgr.getTopActivity();
            if (topActivity4 != null && (window = topActivity4.getWindow()) != null) {
                LLog.LIZIZ("CmdManager", "createUIApplication", new Object[0]);
                AtomicInteger atomicInteger2 = new AtomicInteger(0);
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4, "activityWindow.decorView");
                View rootView4 = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView4.getRootView();
                Intrinsics.checkExpressionValueIsNotNull(rootView4, "activityWindow.decorView.rootView");
                arrayList.add(LJFF(rootView4, atomicInteger2));
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView5, "activityWindow.decorView");
                View rootView5 = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView5.getRootView();
                Intrinsics.checkExpressionValueIsNotNull(rootView5, "activityWindow.decorView.rootView");
                arrayList.addAll(LJJJI(rootView5, 0, atomicInteger2));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("traverseViewTree, total idx=");
                sb4.append(atomicInteger2.get());
                LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb4), new Object[0]);
            }
        }
    }

    public static void LJI(String str, String str2) {
        InterfaceC857830XeE interfaceC857830XeE = LJIILJJIL;
        if (interfaceC857830XeE == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
        }
        LJIILL = interfaceC857830XeE.LIZJ(str, str2);
    }

    public static String LJJIIZ(String str, String str2) {
        InterfaceC857830XeE interfaceC857830XeE = LJIILJJIL;
        if (interfaceC857830XeE == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
        }
        return interfaceC857830XeE.LJ(str, str2);
    }

    public static void LJJIJIL(Context context, String str) {
        Object systemService = context.getSystemService("clipboard");
        if (systemService != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((ClipboardManager) systemService, ClipData.newPlainText("text", str));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
    }

    public static BDRRUIElement LJFF(View view, AtomicInteger atomicInteger) {
        BDRRUIElement bDRRUIElement = new BDRRUIElement();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        UIElementCodeInfo uIElementCodeInfo = new UIElementCodeInfo();
        uIElementCodeInfo.setCls("UIApplication");
        uIElementCodeInfo.setFullCls("UIApplication");
        uIElementCodeInfo.getPresentation().setAlpha(view.getAlpha());
        UIElementFrameRoot uIElementFrameRoot = new UIElementFrameRoot();
        uIElementFrameRoot.setX(i);
        uIElementFrameRoot.setY(i2);
        uIElementFrameRoot.setWidth(ScreenUtils.LJ());
        uIElementFrameRoot.setHeight(ScreenUtils.LIZIZ());
        bDRRUIElement.setIdx(atomicInteger.getAndIncrement());
        bDRRUIElement.setParent(-1);
        bDRRUIElement.setCodeInfo(uIElementCodeInfo);
        bDRRUIElement.setFrameRoot(uIElementFrameRoot);
        bDRRUIElement.setUserInteractionEnabled(true);
        return bDRRUIElement;
    }

    public static void LJJIIJZLJL(int i, MotionEvent motionEvent) {
        String str;
        if (LJ()) {
            Map<Long, GraphData> map = LIZLLL;
            final GraphData graphData = (GraphData) ((LinkedHashMap) map).get(Long.valueOf(motionEvent.getDownTime()));
            if (graphData == null) {
                LLog.LIZJ("CmdManager", "collectGraphOnTouchUp can't find currentGestureGraph", new Object[0]);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentAppGraphMap size: ");
            sb.append(map.size());
            LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb), new Object[0]);
            map.remove(Long.valueOf(motionEvent.getDownTime()));
            if (i == 0) {
                graphData.getInfo().setActionType("tap");
            } else if (i != 1) {
                return;
            } else {
                graphData.getInfo().setActionType("drag");
            }
            OscarDispatcher.LJI.getClass();
            OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0XeI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String text;
                    AppGraphResponse.Data data;
                    CmdManager cmdManager = CmdManager.LJJI;
                    int i2 = CmdManager.LJIIIZ;
                    if (i2 != 0) {
                        graphData.setPreId(i2);
                    }
                    GraphData graphData2 = graphData;
                    cmdManager.getClass();
                    final String strLIZIZ = C857760Xe7.LIZIZ(graphData2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("uploadGraphData:type=");
                    sb2.append(graphData2.getInfo().getActionType());
                    sb2.append(", ");
                    sb2.append("pre_id=");
                    sb2.append(graphData2.getPreId());
                    sb2.append(", ");
                    sb2.append("text=");
                    NewBDRRUIElement component = graphData2.getInfo().getComponent();
                    String cls = null;
                    if (component != null) {
                        text = component.getText();
                    } else {
                        text = null;
                    }
                    sb2.append(text);
                    sb2.append(", ");
                    sb2.append("view_id=");
                    NewBDRRUIElement component2 = graphData2.getInfo().getComponent();
                    if (component2 != null) {
                        cls = component2.getCls();
                    }
                    sb2.append(cls);
                    int id = 0;
                    LLog.LIZJ("CmdManager", StringBuilderCache.release(sb2), new Object[0]);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("uploadGraphData json: ");
                    sb3.append(strLIZIZ);
                    LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb3), new Object[0]);
                    OscarDispatcher.LJI.getClass();
                    OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0I0Y
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws IOException {
                            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
                            Context context = C0WE2.LIZIZ;
                            if (context != null) {
                                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
                            } else {
                                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = null;
                            }
                            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "graph_data.json");
                            if (file.exists()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            }
                            file.createNewFile();
                            String str2 = strLIZIZ;
                            if (str2 == null) {
                                Intrinsics.throwNpe();
                            }
                            FilesKt__FileReadWriteKt.writeText$default(file, str2, null, 2, null);
                        }
                    });
                    LLog.LIZIZ("CmdManager", "uploadGraphData begin", new Object[0]);
                    InterfaceC857830XeE interfaceC857830XeE = CmdManager.LJIILJJIL;
                    if (interfaceC857830XeE == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cmdCallback");
                    }
                    AppGraphResponse appGraphResponseLJI = interfaceC857830XeE.LJI(strLIZIZ);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("uploadGraphData resp: ");
                    sb4.append(appGraphResponseLJI);
                    LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb4), new Object[0]);
                    if (appGraphResponseLJI != null && (data = appGraphResponseLJI.getData()) != null) {
                        id = data.getId();
                    }
                    CmdManager.LJIIIZ = id;
                }
            });
            return;
        }
        if (!LJJIFFI()) {
            return;
        }
        Map<Long, BDRRUIGesture> map2 = LIZJ;
        BDRRUIGesture bDRRUIGesture = (BDRRUIGesture) ((LinkedHashMap) map2).get(Long.valueOf(motionEvent.getDownTime()));
        if (bDRRUIGesture == null) {
            LLog.LIZJ("CmdManager", "onViewTouchUp not find gesture", new Object[0]);
            return;
        }
        bDRRUIGesture.setType(i);
        map2.remove(Long.valueOf(motionEvent.getDownTime()));
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "UnKnown";
                    } else {
                        str = "结束事件";
                    }
                } else {
                    str = "开始事件";
                }
            } else {
                str = "拖拽事件";
            }
        } else {
            str = "点击";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("添加了第");
        OscarGestureCopyOnWriteArrayList oscarGestureCopyOnWriteArrayList = LJI;
        sb2.append(oscarGestureCopyOnWriteArrayList.size());
        sb2.append("个手势,action=");
        sb2.append(str);
        LLog.LIZJ("CmdManager", StringBuilderCache.release(sb2), new Object[0]);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateElement size: ");
        sb3.append(oscarGestureCopyOnWriteArrayList.size());
        sb3.append("， currentGestureMap size: ");
        sb3.append(map2.size());
        LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb3), new Object[0]);
    }

    public static String LJII(String str, boolean z, boolean z2) throws InterruptedException {
        Boolean boolValueOf;
        SharedPreferences sharedPreferences;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ClientCmd clientCmd = new ClientCmd();
        OscarDispatcher.LJI.getClass();
        OscarDispatcher.LIZ().execute(new CmdManager$dealWithServerCmd$1(z2, str, clientCmd, z, countDownLatch));
        countDownLatch.await(60L, TimeUnit.SECONDS);
        Context context = C0WE2.LIZIZ;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "oscar_sp_file", 0)) != null) {
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("replay_restart", false));
        } else {
            boolValueOf = null;
        }
        if (z && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            LJJJ(clientCmd);
        }
        return C857760Xe7.LIZIZ(clientCmd);
    }

    public static void LJIIIZ(View view, int i, final C0WTJ c0wtj) throws InterruptedException {
        final BDRRUIGesture bDRRUIGesture = new BDRRUIGesture();
        final BDRRUITouch bDRRUITouch = new BDRRUITouch();
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        if (topActivity == null) {
            Intrinsics.throwNpe();
        }
        Window window = topActivity.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "AppLifeCircleMgr.topActivity!!.window");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "AppLifeCircleMgr.topActivity!!.window.decorView");
        View rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView();
        Intrinsics.checkExpressionValueIsNotNull(rootView, "AppLifeCircleMgr.topActi…window.decorView.rootView");
        int width = rootView.getWidth();
        Activity topActivity2 = AppLifeCircleMgr.getTopActivity();
        if (topActivity2 == null) {
            Intrinsics.throwNpe();
        }
        Window window2 = topActivity2.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window2, "AppLifeCircleMgr.topActivity!!.window");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, "AppLifeCircleMgr.topActivity!!.window.decorView");
        View rootView2 = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getRootView();
        Intrinsics.checkExpressionValueIsNotNull(rootView2, "AppLifeCircleMgr.topActi…window.decorView.rootView");
        int height = rootView2.getHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{{0, 0},{");
        sb.append(width);
        sb.append(", ");
        sb.append(height);
        sb.append("}}");
        bDRRUITouch.setWindowFrame(StringBuilderCache.release(sb));
        ArrayList<BDRRUIElement> arrayListLJIIZILJ = LJIIZILJ();
        BDRRUIElement bDRRUIElement = LJFF.get(LJIL(view));
        if (bDRRUIElement == null) {
            bDRRUIElement = new BDRRUIElement();
        }
        bDRRUITouch.setUiElements(arrayListLJIIZILJ);
        bDRRUIGesture.setType(i);
        BDRRUITouch beginTouch = bDRRUIGesture.getBeginTouch();
        if (beginTouch != null) {
            beginTouch.setTargetElement(bDRRUIElement);
        }
        C0WZS.LIZ(new Function2<Bitmap, Long, Unit>() { // from class: X.0WTP
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(Bitmap bitmap, Long l) {
                Bitmap bitmap2 = bitmap;
                l.longValue();
                if (bitmap2 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap2.compress(Bitmap.CompressFormat.WEBP, 20, byteArrayOutputStream);
                    bitmap2.recycle();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    BDRRUITouch bDRRUITouch2 = bDRRUITouch;
                    String strEncodeToString = Base64.encodeToString(byteArray, 0);
                    Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(byteArray, Base64.DEFAULT)");
                    bDRRUITouch2.setWindowSnapShot(strEncodeToString);
                }
                bDRRUIGesture.setBeginTouch(bDRRUITouch);
                c0wtj.onGestureEvent(bDRRUIGesture);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJJIZ(ClientCmd clientCmd, float f, float f2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("模拟点击屏幕 x:");
        sb.append(f);
        sb.append(" y:");
        sb.append(f2);
        LLog.LIZJ("CmdManager", StringBuilderCache.release(sb), new Object[0]);
        Instrumentation instrumentation = new Instrumentation();
        long jUptimeMillis = SystemClock.uptimeMillis();
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(ScreenUtils.LJ(), f);
        float fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(ScreenUtils.LIZIZ(), f2);
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCoerceAtMost, fCoerceAtMost2, 0);
        MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis, jUptimeMillis + 100, 1, fCoerceAtMost, fCoerceAtMost2, 0);
        try {
            instrumentation.sendPointerSync(motionEventObtain);
            instrumentation.sendPointerSync(motionEventObtain2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.os.cha1.CmdManager", "simulateTapTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("CmdManager", e, "sendPointerSync failed", new Object[0]);
            clientCmd.setErrorCode(-100);
            clientCmd.setErrorMessage("sendPointerSync failed  java.lang.SecurityException: Injecting input events requires the caller (or the source of the instrumentation, if any) to have the INJECT_EVENTS permission.");
        }
        motionEventObtain.recycle();
        motionEventObtain2.recycle();
    }

    public static ArrayList LJJJI(View view, int i, AtomicInteger atomicInteger) {
        String string;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        UIElementCodeInfo uIElementCodeInfo = new UIElementCodeInfo();
        String viewClassname = view.getClass().getSimpleName();
        if (TextUtils.isEmpty(viewClassname)) {
            viewClassname = "AnonymousViewClass";
        }
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription == null || (string = contentDescription.toString()) == null) {
            string = "";
        }
        uIElementCodeInfo.setLabel(string);
        Intrinsics.checkExpressionValueIsNotNull(viewClassname, "viewClassname");
        uIElementCodeInfo.setCls(viewClassname);
        String name = view.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "view.javaClass.name");
        uIElementCodeInfo.setFullCls(name);
        uIElementCodeInfo.setVisible(C0WTS.LIZ(view));
        uIElementCodeInfo.getPresentation().setAlpha(view.getAlpha());
        if (view instanceof TextView) {
            uIElementCodeInfo.setText(((TextView) view).getText().toString());
            uIElementCodeInfo.getPresentation().setContents(true);
        }
        UIElementFrameRoot uIElementFrameRoot = new UIElementFrameRoot();
        uIElementFrameRoot.setX(i2);
        uIElementFrameRoot.setY(i3);
        uIElementFrameRoot.setWidth(view.getWidth());
        uIElementFrameRoot.setHeight(view.getHeight());
        BDRRUIElement bDRRUIElement = new BDRRUIElement();
        bDRRUIElement.setIdx(atomicInteger.getAndIncrement());
        bDRRUIElement.setParent(i);
        bDRRUIElement.setCodeInfo(uIElementCodeInfo);
        bDRRUIElement.setFrameRoot(uIElementFrameRoot);
        bDRRUIElement.setUserInteractionEnabled(true);
        LJFF.put(LJIL(view), bDRRUIElement);
        ArrayList arrayList = new ArrayList();
        arrayList.add(bDRRUIElement);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childView = viewGroup.getChildAt(i4);
                if (childView != null && childView.isShown()) {
                    Rect rect = new Rect();
                    childView.getGlobalVisibleRect(rect);
                    Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
                    Intrinsics.checkExpressionValueIsNotNull(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "Resources.getSystem()");
                    int i5 = resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics().widthPixels;
                    Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
                    Intrinsics.checkExpressionValueIsNotNull(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2, "Resources.getSystem()");
                    if (rect.intersect(new Rect(0, 0, i5, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem2.getDisplayMetrics().heightPixels))) {
                        Intrinsics.checkExpressionValueIsNotNull(childView, "childView");
                        arrayList.addAll(LJJJI(childView, bDRRUIElement.getIdx(), atomicInteger));
                        if ((childView instanceof TextView) && !uIElementCodeInfo.getPresentation().getContents() && uIElementCodeInfo.getText().length() == 0) {
                            uIElementCodeInfo.setText(((TextView) childView).getText().toString());
                            uIElementCodeInfo.getPresentation().setContents(true);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static void LJJIL(ClientCmd clientCmd, double d, double d2, double d3, double d4, double d5) {
        double d6 = d4;
        double d7 = d3;
        double d8 = d2;
        double d9 = d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("模拟拖拽屏幕 x:");
        sb.append(d9);
        sb.append("->");
        sb.append(d7);
        sb.append(" y:");
        sb.append(d8);
        sb.append("->");
        sb.append(d6);
        sb.append(" duration:");
        sb.append(d5);
        LLog.LIZJ("CmdManager", StringBuilderCache.release(sb), new Object[0]);
        double d10 = 0;
        if (d9 < d10) {
            d9 = 0.0d;
        }
        if (d8 < d10) {
            d8 = 0.0d;
        }
        int iLJ = ScreenUtils.LJ();
        int iLIZIZ = ScreenUtils.LIZIZ();
        double d11 = iLJ;
        if (d7 > d11) {
            d7 = d11;
        }
        if (d6 > ScreenUtils.LIZIZ()) {
            d6 = iLIZIZ;
        }
        Instrumentation instrumentation = new Instrumentation();
        double d12 = 100;
        double d13 = (d7 - d9) / d12;
        double d14 = (d6 - d8) / d12;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            instrumentation.sendPointerSync(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, (float) d9, (float) d8, 0));
            long j = jUptimeMillis;
            int i = 0;
            while (true) {
                instrumentation.sendPointerSync(MotionEvent.obtain(jUptimeMillis, j, 2, (float) d9, (float) d8, 0));
                d9 += d13;
                d8 += d14;
                j += (long) ((1000 * d5) / d12);
                if (i != 100) {
                    i++;
                } else {
                    instrumentation.sendPointerSync(MotionEvent.obtain(jUptimeMillis, j, 1, (float) d9, (float) d8, 0));
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.os.cha1.CmdManager", "simulateDragEvent", "java/lang/Exception", ProfileManager.VERSION);
            clientCmd.setErrorCode(-100);
            clientCmd.setErrorMessage("sendPointerSync failed  java.lang.SecurityException: Injecting input events requires the caller (or the source of the instrumentation, if any) to have the INJECT_EVENTS permission.");
        }
    }

    public static void LJJIIJ(ClickType clickType, Float f, Float f2, MotionEvent motionEvent, Float f3, Float f4, Float f5, Float f6) {
        if (LJ()) {
            GraphData graphData = (GraphData) ((LinkedHashMap) LIZLLL).get(Long.valueOf(motionEvent.getDownTime()));
            if (graphData == null) {
                LLog.LIZJ("CmdManager", "collectGraphOnTouchMove can't find currentGestureGraph", new Object[0]);
                return;
            }
            if (clickType != ClickType.CLICK && clickType != ClickType.LONG_CLICK) {
                if (clickType != ClickType.MOVE) {
                    return;
                }
                graphData.getInfo().setActionType("drag");
                graphData.getInfo().setActionData(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("points", CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{f3, f4, f5, f6}))));
                return;
            }
            graphData.getInfo().setActionType("tap");
            return;
        }
        if (!LJJIFFI()) {
            return;
        }
        BDRRUIGesture bDRRUIGesture = (BDRRUIGesture) ((LinkedHashMap) LIZJ).get(Long.valueOf(motionEvent.getDownTime()));
        if (bDRRUIGesture == null) {
            LLog.LIZJ("CmdManager", "onViewTouchMove not find gesture", new Object[0]);
            return;
        }
        ArrayList<BDRRUIGestureTouchDirections> touchDirections = bDRRUIGesture.getTouchDirections();
        BDRRUIGestureTouchDirections bDRRUIGestureTouchDirections = new BDRRUIGestureTouchDirections();
        if (f != null && f2 != null) {
            bDRRUIGestureTouchDirections.setX(f.floatValue());
            bDRRUIGestureTouchDirections.setY(f2.floatValue());
        } else if (clickType == ClickType.CLICK) {
            bDRRUIGestureTouchDirections.setClickGap(bDRRUIGesture.getBeginTime() + 0.1d);
        } else if (clickType == ClickType.LONG_CLICK) {
            bDRRUIGestureTouchDirections.setClickGap(bDRRUIGesture.getBeginTime() + 1);
        }
        touchDirections.add(bDRRUIGestureTouchDirections);
    }
}
