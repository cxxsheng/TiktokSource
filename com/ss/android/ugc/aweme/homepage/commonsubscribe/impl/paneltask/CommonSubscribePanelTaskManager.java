package com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask;

import X.C0FUU;
import X.C0FVB;
import X.C389800F9z;
import X.C395010FUa;
import X.C395020FUb;
import X.InterfaceC395110FUk;
import X.RunnableC395080FUh;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeDemotionConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTaskManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribePanelTaskManager {
    public static CommonSubscribePanelTask LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(171));
    public static final Lazy LIZJ = IMExtKt.LJIIIZ(AFLambdaS304S0000000_8.get$arr$(170));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(169));
    public static final RunnableC395080FUh LJ = RunnableC395080FUh.a;

    public static void LIZJ(final C0FVB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C395020FUb c395020FUb = C395020FUb.LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZIZ.getValue();
        Function1<SoftReference<InterfaceC395110FUk>, Boolean> function1 = new Function1<SoftReference<InterfaceC395110FUk>, Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTaskManager$removeTaskCancelObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(SoftReference<InterfaceC395110FUk> softReference) {
                boolean z;
                SoftReference<InterfaceC395110FUk> it = softReference;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!Intrinsics.areEqual(it.get(), listener) && it.get() != null) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        c395020FUb.getClass();
        C395020FUb.LIZLLL(copyOnWriteArrayList, function1);
    }

    public static void LIZ(final String popId, final C395010FUa cancelParams) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        Intrinsics.checkNotNullParameter(cancelParams, "cancelParams");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0FUg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                String str;
                Application application;
                CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask != null) {
                    numValueOf = Integer.valueOf(commonSubscribePanelTask.hashCode());
                } else {
                    numValueOf = null;
                }
                CommonSubscribePanelTask commonSubscribePanelTask2 = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask2 != null) {
                    str = commonSubscribePanelTask2.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(popId, str)) {
                    CommonSubscribePanelTask commonSubscribePanelTask3 = CommonSubscribePanelTaskManager.LIZ;
                    if (commonSubscribePanelTask3 != null && commonSubscribePanelTask3.LIZIZ()) {
                        return;
                    }
                    CommonSubscribePanelTask commonSubscribePanelTask4 = CommonSubscribePanelTaskManager.LIZ;
                    if (commonSubscribePanelTask4 != null) {
                        C395010FUa cancelParams2 = cancelParams;
                        Intrinsics.checkNotNullParameter(cancelParams2, "cancelParams");
                        if (!commonSubscribePanelTask4.LIZIZ()) {
                            commonSubscribePanelTask4.LIZJ = CommonSubscribePanelTask.Status.CANCELED;
                            commonSubscribePanelTask4.LJII = cancelParams2;
                            PopupToast popupToast = commonSubscribePanelTask4.LIZLLL;
                            if (popupToast != null) {
                                popupToast.dismiss();
                            }
                            commonSubscribePanelTask4.LIZLLL = null;
                            Context contextLIZJ = C840820Wrt.LIZJ();
                            if ((contextLIZJ instanceof Application) && (application = (Application) contextLIZJ) != null) {
                                application.unregisterActivityLifecycleCallbacks((C395190FUs) commonSubscribePanelTask4.LJIIIIZZ.getValue());
                            }
                            Disposable disposable = commonSubscribePanelTask4.LJFF;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            WeakReference<FragmentActivity> weakReference = commonSubscribePanelTask4.LJI;
                            if (weakReference != null) {
                                weakReference.clear();
                            }
                            commonSubscribePanelTask4.LJI = null;
                            Iterator it = ((List) commonSubscribePanelTask4.LJ.getValue()).iterator();
                            while (it.hasNext()) {
                                ((Function1) it.next()).invoke(cancelParams2);
                            }
                            ((List) commonSubscribePanelTask4.LJ.getValue()).clear();
                            Integer num = cancelParams2.LIZ;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                C0FUU c0fuu = commonSubscribePanelTask4.LIZIZ;
                                String str2 = cancelParams2.LIZIZ;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                c0fuu.LIZ(iIntValue, str2);
                            }
                            C0FV4.LIZIZ("CommonSubscribePanelTaskManager", "task cancel, popId: " + commonSubscribePanelTask4.LIZ + ", task: " + commonSubscribePanelTask4.hashCode() + ", code: " + cancelParams2.LIZ + ", msg: " + cancelParams2.LIZIZ);
                        }
                    }
                    CommonSubscribePanelTaskManager.LIZ = null;
                    if (((C0EQU) CommonSubscribeDemotionConfig.LIZIZ.getValue()).LIZJ() > 0) {
                        QmiHandler.removeCallbacks2((Handler) CommonSubscribePanelTaskManager.LIZLLL.getValue(), CommonSubscribePanelTaskManager.LJ);
                    }
                    String str3 = popId;
                    Iterator it2 = ((CopyOnWriteArrayList) CommonSubscribePanelTaskManager.LIZIZ.getValue()).iterator();
                    while (it2.hasNext()) {
                        InterfaceC395110FUk interfaceC395110FUk = (InterfaceC395110FUk) ((SoftReference) it2.next()).get();
                        if (interfaceC395110FUk != null) {
                            interfaceC395110FUk.onCancel(str3);
                        }
                    }
                    InterfaceC395120FUl interfaceC395120FUl = cancelParams.LJ;
                    if (interfaceC395120FUl != null) {
                        interfaceC395120FUl.onSuccess();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cancelTask success, from popId: ");
                    sb.append(popId);
                    sb.append(", toCancelTask: ");
                    sb.append(cancelParams.LIZJ);
                    sb.append(", popId: ");
                    sb.append(str);
                    sb.append(", task: ");
                    sb.append(numValueOf);
                    sb.append(", code: ");
                    sb.append(cancelParams.LIZ);
                    sb.append(", msg: ");
                    sb.append(cancelParams.LIZIZ);
                    C0FV4.LIZIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("无 popId = ");
                sb2.append(popId);
                sb2.append(" 的任务");
                String strRelease = StringBuilderCache.release(sb2);
                InterfaceC395120FUl interfaceC395120FUl2 = cancelParams.LJ;
                if (interfaceC395120FUl2 != null) {
                    interfaceC395120FUl2.onFailure(strRelease);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("cancelTask failure, from popId: ");
                sb3.append(popId);
                sb3.append(", toCancelTask: ");
                sb3.append(cancelParams.LIZJ);
                sb3.append(", popId: ");
                sb3.append(str);
                sb3.append(", task: ");
                sb3.append(numValueOf);
                sb3.append(", code: ");
                sb3.append(cancelParams.LIZ);
                sb3.append(", msg: ");
                sb3.append(cancelParams.LIZIZ);
                sb3.append(", ");
                sb3.append(strRelease);
                C0FV4.LIZIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb3));
            }
        });
    }

    public static void LIZIZ(int i, String str, C0FUU c0fuu) {
        long jLongValue;
        Long l = c0fuu.LJFF;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C389800F9z.LIZIZ(-1, SystemClock.elapsedRealtime() - jLongValue, i, str, c0fuu.LIZ, c0fuu.LIZIZ);
    }
}
