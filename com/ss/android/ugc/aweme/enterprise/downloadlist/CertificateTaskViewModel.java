package com.ss.android.ugc.aweme.enterprise.downloadlist;

import X.C09CS;
import X.C0H2Z;
import Y.AConsumerS92S0100000_4;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.common.base.Joiner;
import com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadFileService;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import com.ss.android.ugc.aweme.enterprise.downloadlist.network.CertificateTaskService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS22S0500000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS582S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public final class CertificateTaskViewModel extends ViewModel {
    public final String a;
    public final String b;
    public final C0H2Z c;
    public final CopyOnWriteArrayList<CertificateTaskStruct> d;
    public final MutableLiveData<String> e;
    public final MutableLiveData<String> f;
    public final MutableLiveData<C09CS> g;
    public boolean h;
    public final Lazy i;
    public final int j;
    public final Lazy k;
    public final Lazy l;

    public final void dl1() {
        this.e.setValue("");
    }

    public final CertificateTaskService al1() {
        return (CertificateTaskService) this.k.getValue();
    }

    public final Handler bl1() {
        return (Handler) this.l.getValue();
    }

    public final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.i.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        QmiHandler.removeCallbacksAndMessages2(bl1(), null);
        this.h = true;
        getCompositeDisposable().dispose();
    }

    public final void Yk1(CertificateTaskStruct certificateTaskStruct) {
        Iterator<CertificateTaskStruct> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            CertificateTaskStruct next = it.next();
            if (Intrinsics.areEqual(next.getDownloadId(), certificateTaskStruct.getDownloadId())) {
                this.d.remove(next);
                return;
            }
        }
    }

    public final void cl1(final List<CertificateTaskStruct> list) {
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = Long.MAX_VALUE;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                List<CertificateTaskStruct> list2 = list;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (((CertificateTaskStruct) obj).getStatus() == 1) {
                        arrayList.add(obj);
                    }
                }
                Ref.LongRef longRef2 = longRef;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    CertificateTaskStruct certificateTaskStruct = (CertificateTaskStruct) it.next();
                    copyOnWriteArrayList.add(certificateTaskStruct.getDownloadId());
                    longRef2.element = Math.min(longRef2.element, certificateTaskStruct.getPollTime() * 1000);
                    arrayList2.add(Unit.INSTANCE);
                }
                Ref.LongRef longRef3 = longRef;
                longRef3.element = Math.max(PageSessionHandleDelay.DEFAULT, longRef3.element);
                if (copyOnWriteArrayList.isEmpty()) {
                    QmiHandler.removeCallbacks2(this.bl1(), this);
                    return;
                }
                String strJoin = Joiner.on(Constants.ACCEPT_TIME_SEPARATOR_SP).join(copyOnWriteArrayList);
                CertificateTaskService certificateTaskServiceAl1 = this.al1();
                Intrinsics.checkNotNull(strJoin);
                this.getCompositeDisposable().add(certificateTaskServiceAl1.pollingCertificateTaskList(strJoin).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS22S0500000_4(this, (CertificateTaskViewModel) this, (CertificateTaskViewModel$pollingCertificateTaskInfos$mTimerRunnable$1) booleanRef, (Ref.BooleanRef) list, (List<CertificateTaskStruct>) longRef, (Ref.LongRef) 1), 14), new AConsumerS92S0100000_4((Function1) new ALambdaS227S0300000_4(this, this, booleanRef, 15), 14)));
            }
        };
        if (!this.h && !booleanRef.element) {
            bl1().postDelayed(runnable, longRef.element);
        }
    }

    public final void Zk1(CertificateTaskStruct certificateTaskInfo) {
        Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
        String fileUrl = certificateTaskInfo.getFileUrl();
        if (fileUrl != null && fileUrl.length() != 0) {
            DownloadFileService.RealApi realApi = DownloadFileService.LIZ;
            final String fileName = certificateTaskInfo.getFileName();
            final String downloadUrl = certificateTaskInfo.getFileUrl();
            Intrinsics.checkNotNull(downloadUrl);
            final String str = this.a;
            final String str2 = this.b;
            final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(certificateTaskInfo, this, 24);
            final ALambdaS582S0200000_4 aLambdaS582S0200000_4 = new ALambdaS582S0200000_4(this, certificateTaskInfo, 3);
            final ALambdaS582S0200000_4 aLambdaS582S0200000_42 = new ALambdaS582S0200000_4(this, certificateTaskInfo, 4);
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            Task.callInBackground(new Callable() { // from class: X.0jaz
                /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:4)|5|52|6|(6:18|(1:20)|27|(1:29)(2:54|49)|(2:31|(1:33))(2:35|(2:45|(2:47|48))(2:41|(2:43|44)))|34)(1:10)|11|(4:27|(0)(0)|(0)(0)|34)(1:17)|54|49|(0)(0)|34|(1:(0))) */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.en.dow6.DownloadFileService$downloadFile$4", "cal", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                    r0 = r6;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
                
                    if (r0 != null) goto L25;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
                
                    r0.invoke(r5, null);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
                
                    return null;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:50:0x00c5, code lost:
                
                    r4 = e;
                 */
                /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
                /* JADX WARN: Type inference failed for: r12v0, types: [X.0jb2] */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() {
                    /*
                        r13 = this;
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5
                        if (r0 == 0) goto L7
                        r0.invoke()
                    L7:
                        r6 = 0
                        com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadFileService$RealApi r2 = com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadFileService.LIZ     // Catch: java.lang.Exception -> L46
                        java.lang.String r1 = r1     // Catch: java.lang.Exception -> L46
                        java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> L46
                        r0.<init>()     // Catch: java.lang.Exception -> L46
                        com.bytedance.retrofit2.Call r0 = r2.downloadFile(r1, r0)     // Catch: java.lang.Exception -> L46
                        com.bytedance.retrofit2.SsResponse r9 = r0.execute()     // Catch: java.lang.Exception -> L46
                        if (r9 == 0) goto L42
                        com.bytedance.retrofit2.client.Response r0 = r9.raw()     // Catch: java.lang.Exception -> L46
                        if (r0 == 0) goto L42
                        com.bytedance.retrofit2.mime.TypedInput r8 = r0.getBody()     // Catch: java.lang.Exception -> L46
                    L25:
                        com.bytedance.retrofit2.client.Response r1 = r9.raw()     // Catch: java.lang.Exception -> L46
                        if (r1 == 0) goto L5b
                        java.lang.String r0 = "Content-Length"
                        com.bytedance.retrofit2.client.Header r0 = r1.getFirstHeader(r0)     // Catch: java.lang.Exception -> L46
                        if (r0 == 0) goto L5b
                        java.lang.String r0 = r0.getValue()     // Catch: java.lang.Exception -> L46
                        if (r0 == 0) goto L5b
                        long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L46
                        java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L46
                        goto Lbc
                    L42:
                        r8 = r6
                        if (r9 == 0) goto L5b
                        goto L25
                    L46:
                        r4 = move-exception
                        r5 = r6
                    L48:
                        java.lang.String r3 = "java/lang/Exception"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.en.dow6.DownloadFileService$downloadFile$4"
                        java.lang.String r0 = "cal"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        kotlin.jvm.functions.Function2<java.lang.Long, java.lang.Integer, kotlin.Unit> r0 = r6
                        if (r0 == 0) goto L68
                        r0.invoke(r5, r6)
                        return r6
                    L5b:
                        r5 = r6
                        if (r9 != 0) goto Lbc
                        r1 = r6
                    L5f:
                        if (r8 != 0) goto L69
                        kotlin.jvm.functions.Function2<java.lang.Long, java.lang.Integer, kotlin.Unit> r0 = r6
                        if (r0 == 0) goto L68
                        r0.invoke(r5, r1)
                    L68:
                        return r6
                    L69:
                        java.lang.String r7 = r8.mimeType()
                        r4 = 2
                        r3 = 1
                        r2 = 0
                        if (r7 == 0) goto L9a
                        java.lang.String r0 = "application/json"
                        boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r0, r2, r4, r6)
                        if (r0 == r3) goto L82
                        java.lang.String r0 = "text/plain"
                        boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r0, r2, r4, r6)
                        if (r0 != r3) goto L9a
                    L82:
                        X.0jb5 r3 = com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadFileService.LIZ(r8)
                        Y.ACallableS414S0100000_27 r2 = new Y.ACallableS414S0100000_27
                        r0 = 9
                        r2.<init>(r3, r0)
                        java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
                        bolts.Task.call(r2, r0)
                        kotlin.jvm.functions.Function2<java.lang.Long, java.lang.Integer, kotlin.Unit> r0 = r6
                        if (r0 == 0) goto L68
                        r0.invoke(r5, r1)
                        return r6
                    L9a:
                        java.lang.String r8 = r2
                        java.lang.String r10 = r3
                        java.lang.String r11 = r4
                        kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
                        r0.<init>()
                        X.0jb2 r12 = new X.0jb2
                        r12.<init>()
                        X.0jb0 r7 = new X.0jb0
                        r7.<init>()
                        java.util.concurrent.ExecutorService r0 = bolts.Task.BACKGROUND_EXECUTOR
                        bolts.Task.call(r7, r0)
                        kotlin.jvm.functions.Function2<java.lang.Long, java.lang.Integer, kotlin.Unit> r0 = r7
                        if (r0 == 0) goto L68
                        r0.invoke(r5, r1)
                        return r6
                    Lbc:
                        int r0 = r9.code()     // Catch: java.lang.Exception -> Lc5
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> Lc5
                        goto L5f
                    Lc5:
                        r4 = move-exception
                        goto L48
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1291180jaz.call():java.lang.Object");
                }
            });
        }
    }

    public CertificateTaskViewModel(String parentDirName, String childDirName, C0H2Z dbHelper) {
        int i;
        Intrinsics.checkNotNullParameter(parentDirName, "parentDirName");
        Intrinsics.checkNotNullParameter(childDirName, "childDirName");
        Intrinsics.checkNotNullParameter(dbHelper, "dbHelper");
        this.a = parentDirName;
        this.b = childDirName;
        this.c = dbHelper;
        this.d = new CopyOnWriteArrayList<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(302));
        if (Intrinsics.areEqual(childDirName, "TransactionHistory")) {
            i = 1;
        } else {
            i = 2;
        }
        this.j = i;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(301));
        this.l = LazyKt__LazyJVMKt.lazy((CertificateTaskViewModel$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CertificateTaskViewModel$mHandler$2_invoke");
                return transmitHandler;
            }
        });
    }
}
