package com.bytedance.android.shopping.slice.preload;

import X.C337140D3l;
import X.C337150D3m;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.ECBaseContext;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.common.jato.jit.JitCompiler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNodeFactory;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class SlcCodeWarmUp {
    public static final SlcCodeWarmUp INSTANCE = new SlcCodeWarmUp();
    public static boolean hasWarmUp;

    public final long getCurrTime() {
        return SystemClock.elapsedRealtime();
    }

    private final void asyncRender() {
        asyncMustBeExecuted(AFLambdaS303S0000000_7.get$arr$(706));
    }

    private final boolean enableAsyncRender() {
        if ((C337140D3l.LIZ.LJI() & 1) == 1) {
            return true;
        }
        return false;
    }

    private final boolean enableJitMethods() {
        if ((C337140D3l.LIZ.LJI() & 2) == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void warmUp() {
        if (hasWarmUp) {
            return;
        }
        hasWarmUp = true;
        SlcCodeWarmUp slcCodeWarmUp = INSTANCE;
        if (slcCodeWarmUp.enableAsyncRender()) {
            slcCodeWarmUp.asyncRender();
        }
        if (slcCodeWarmUp.enableJitMethods()) {
            slcCodeWarmUp.asyncMustBeExecuted(AFLambdaS303S0000000_7.get$arr$(707));
        }
    }

    public final void loadYogaLib() {
        ECLogService.INSTANCE.tag("SlcCodeWarmUp").i("begin loadYogaLib");
        long currTime = getCurrTime();
        try {
            YogaNodeFactory.create().isDirty();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.pre1.slc", "loyolib1", "java/lang/Throwable", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("SlcCodeWarmUp").e("loadYogaLib happen error", th);
            ECExceptionMonitor.ensureNotReachHere(th, "loadYogaLib happen error");
        }
        long currTime2 = getCurrTime() - currTime;
        ECLogService.INSTANCE.tag("SlcCodeWarmUp").i("end loadYogaLib,duration:" + currTime2);
    }

    public final void jitMethods() {
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("SlcCodeWarmUp").i("begin jitMethods");
        try {
            Application application = ECBaseContext.INSTANCE.getApplication();
            try {
                if (application != null) {
                    long currTime = getCurrTime();
                    int i = 0;
                    SnapBoost.init(application, false);
                    long currTime2 = getCurrTime() - currTime;
                    long currTime3 = getCurrTime();
                    ClassList classListFindClassList = SnapBoost.findClassList("snapboost_slice_sdk.txt");
                    Intrinsics.checkNotNullExpressionValue(classListFindClassList, "findClassList(...)");
                    List<String> classNames = classListFindClassList.getClassNames();
                    final ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(classNames);
                    for (String str : classNames) {
                        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                            try {
                                Method[] declaredMethods = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getDeclaredMethods();
                                if (declaredMethods != null) {
                                    int length = declaredMethods.length;
                                    while (i < length) {
                                        Method method = declaredMethods[i];
                                        Intrinsics.checkNotNull(method);
                                        arrayList.add(method);
                                        i++;
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.pre1.slc", "jitmet5", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        i = 0;
                    }
                    long currTime4 = getCurrTime() - currTime3;
                    ECLogService eCLogService2 = ECLogService.INSTANCE;
                    ECLogService.ECLogger eCLoggerTag = eCLogService2.tag("SlcCodeWarmUp");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("snapBoostInitDuration:");
                    sb.append(currTime2);
                    sb.append(",findClassDuration:");
                    sb.append(currTime4);
                    eCLoggerTag.i(StringBuilderCache.release(sb));
                    ECLogService.ECLogger eCLoggerTag2 = eCLogService2.tag("SlcCodeWarmUp");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("snapBoostInitDuration,classSize:");
                    sb2.append(classNames.size());
                    sb2.append(",methodSize:");
                    sb2.append(arrayList.size());
                    eCLoggerTag2.i(StringBuilderCache.release(sb2));
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 != 24 && i2 != 25) {
                        C337150D3m c337150D3m = C337140D3l.LIZ;
                        final int iLIZLLL = c337150D3m.LIZLLL();
                        final long jLJIIJ = c337150D3m.LJIIJ();
                        Thread.sleep(jLJIIJ);
                        asyncMustBeExecuted(new Function0<Unit>() { // from class: com.bytedance.android.shopping.slice.preload.SlcCodeWarmUp.jitMethods.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
                                SlcCodeWarmUp.INSTANCE.batchJitCompiler(0, iLIZLLL, arrayList, jLJIIJ);
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    return;
                }
                ILogger.DefaultImpls.w$default(eCLogService.tag("SlcCodeWarmUp"), "application为null", null, 2, null);
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.pre1.slc", "jitmet5", "java/lang/Throwable", ProfileManager.VERSION);
                ECLogService.INSTANCE.tag("SlcCodeWarmUp").e("jitMethods happen error", th);
                ECExceptionMonitor.ensureNotReachHere(th, "jitMethods happen error");
            }
        } catch (Throwable th3) {
            th = th3;
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.pre1.slc", "jitmet5", "java/lang/Throwable", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("SlcCodeWarmUp").e("jitMethods happen error", th);
            ECExceptionMonitor.ensureNotReachHere(th, "jitMethods happen error");
        }
    }

    public final void asyncMustBeExecuted(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0Dcw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                action.invoke();
            }

            @Override // com.bytedance.android.ec.opt.asynctask.Task
            public final IReady policy() {
                return Policy.Companion.get().nonTimeliness().mustBeExecuted().heavy();
            }
        });
    }

    private final void jitCompilerWrapper(Member member) {
        try {
            JitCompiler.compile(member);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.pre1.slc", "jitcom24wra1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final SlcWarmUpModel generateMockData(String str, Context context) throws Throwable {
        InputStream inputStreamOpen = context.getAssets().open(str);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen);
        try {
            SlcWarmUpModel slcWarmUpModel = (SlcWarmUpModel) GsonUtil.fromJson(TextStreamsKt.readText(inputStreamReader), SlcWarmUpModel.class);
            CloseableKt.closeFinally(inputStreamReader, null);
            return slcWarmUpModel;
        } catch (Throwable th) {
            th = th;
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.pre1.slc", "gemocd", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    CloseableKt.closeFinally(inputStreamReader, th);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = null;
            }
        }
    }

    public final void doExecuteOnce(SlcTemplateViewInfo slcTemplateViewInfo, List<?> list) {
        Map<String, ? extends Object> map;
        try {
            for (Object obj : list) {
                if ((obj instanceof Map) && (map = (Map) obj) != null) {
                    slcTemplateViewInfo.bindData(map, String.valueOf(System.currentTimeMillis()));
                }
            }
            slcTemplateViewInfo.getView().measure(View.MeasureSpec.makeMeasureSpec(LivePhotoEditExperiments.DEFAULT, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            slcTemplateViewInfo.getView().layout(0, 0, LivePhotoEditExperiments.DEFAULT, 100);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.pre1.slc", "doexeonc", "java/lang/Throwable", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("SlcCodeWarmUp").e("asyncRender,doExecuteOnce happen error", th);
        }
    }

    public final void batchJitCompiler(final int i, final int i2, final List<? extends Member> list, final long j) throws InterruptedException {
        int i3 = i * i2;
        int i4 = i3 + i2;
        long currTime = getCurrTime();
        int i5 = 0;
        int i6 = 0;
        while (i3 < i4) {
            Member member = (Member) CollectionsKt___CollectionsKt.getOrNull(list, i3);
            if (member != null) {
                i5++;
                jitCompilerWrapper(member);
                i6++;
            }
            i3++;
        }
        long currTime2 = getCurrTime() - currTime;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("SlcCodeWarmUp");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batchJitCompiler,batch:");
        sb.append(i);
        sb.append(",batchJitDuration:");
        sb.append(currTime2);
        sb.append(",jitExecuteCount:");
        sb.append(i5);
        sb.append(",jitSuccessCount:");
        sb.append(i6);
        sb.append(",jitNumber:");
        sb.append(i2);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        Thread.sleep(j);
        if (i5 >= i2) {
            asyncMustBeExecuted(new Function0<Unit>() { // from class: com.bytedance.android.shopping.slice.preload.SlcCodeWarmUp.batchJitCompiler.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws InterruptedException {
                    SlcCodeWarmUp.INSTANCE.batchJitCompiler(i + 1, i2, list, j);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
