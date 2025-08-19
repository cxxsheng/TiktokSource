package com.ss.android.ugc.cut_ui_impl.core;

import X.AbstractBinderC1099270ebS;
import X.AbstractBinderC1112430ewg;
import X.BinderC1099250ebQ;
import X.C1787100wUr;
import X.C1787160wUx;
import X.InterfaceC1113720eyl;
import Y.ARunnableS361S0100000_25;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.cutsame.cut_android.PrepareListener;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.cut_reportor_interface.ICutReporter;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.cut_ui_impl.core.TemplateService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.ALambdaS30S0100001_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class TemplateService extends Service {
    public BinderC1099250ebQ a;

    /* loaded from: classes19.dex */
    public enum TemplateSourceStatus {
        IDLE,
        RUNNING,
        PRE_SUCCESS,
        SUCCESS,
        ERROR
    }

    /* loaded from: classes19.dex */
    public static final class TemplateSourceBinder extends AbstractBinderC1112430ewg {
        public final Context a;
        public final CutSource b;
        public final String c;
        public final ICutReporter d;
        public TemplateSource e;
        public StickyPrepareListener f;
        public C1787160wUx g;
        public final TransmitHandler h;

        public final void LLJJI() {
            LLJJIII(new ALambdaS856S0100000_25(this, 430));
        }

        public final class StickyPrepareListener implements PrepareListener {
            public ArrayList<MediaItem> LIZ;
            public ArrayList<TextItem> LIZIZ;
            public int LIZJ;
            public String LIZLLL;
            public String LJ;
            public int LJFF;
            public int LJI;
            public final List<InterfaceC1113720eyl> LJII;
            public TemplateSourceStatus LJIIIIZZ;
            public final /* synthetic */ TemplateSourceBinder LJIIIZ;

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onPreSuccess(TemplateModel templateModel) {
                TemplateSourceBinder templateSourceBinder = this.LJIIIZ;
                templateSourceBinder.LLJJIII(new ALambdaS299S0300000_25(templateSourceBinder, this, templateModel, 12));
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onSuccess(TemplateModel templateModel) {
                TemplateSourceBinder templateSourceBinder = this.LJIIIZ;
                templateSourceBinder.LLJJIII(new ALambdaS550S0200000_25(templateSourceBinder, this, 79));
            }

            public StickyPrepareListener(TemplateSourceBinder this$0) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this.LJIIIZ = this$0;
                this.LJ = "";
                this.LJII = new ArrayList();
                this.LJIIIIZZ = TemplateSourceStatus.IDLE;
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onError(final int i, final String str) {
                this.LJIIIZ.LLJJIII(new Function0<Unit>() { // from class: com.ss.android.ugc.cut_ui_impl.core.TemplateService$TemplateSourceBinder$StickyPrepareListener$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener = this.this$0;
                        TemplateService.TemplateSourceStatus templateSourceStatus = TemplateService.TemplateSourceStatus.ERROR;
                        stickyPrepareListener.getClass();
                        Intrinsics.checkNotNullParameter(templateSourceStatus, "<set-?>");
                        stickyPrepareListener.LJIIIIZZ = templateSourceStatus;
                        TemplateService.TemplateSourceBinder.StickyPrepareListener stickyPrepareListener2 = this.this$0;
                        int i2 = i;
                        stickyPrepareListener2.LIZJ = i2;
                        String str2 = str;
                        stickyPrepareListener2.LIZLLL = str2;
                        Iterator it = ((ArrayList) stickyPrepareListener2.LJII).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1113720eyl) it.next()).onError(i2, str2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
            public final void onProgress(float f, String str) {
                this.LJIIIZ.LLJJIII(new ALambdaS30S0100001_25(this, f, 4));
            }
        }

        public final void LLJJ(AbstractBinderC1099270ebS listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            LLJJIII(new ALambdaS550S0200000_25(this, listener, 80));
        }

        public final void LLJJIII(Function0<Unit> function0) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                function0.invoke();
            } else {
                this.h.post(new ARunnableS361S0100000_25(function0, 20));
            }
        }

        public TemplateSourceBinder(Context context, CutSource source, String str, ICutReporter iCutReporter) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(source, "source");
            this.a = context;
            this.b = source;
            this.c = str;
            this.d = iCutReporter;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TemplateService$TemplateSourceBinder_<init>_mainHandler");
            this.h = transmitHandler;
            TemplateSource templateSource = new TemplateSource(this.a, this.b, null, this.c);
            this.e = templateSource;
            templateSource.LLJJJJLIIL(iCutReporter);
            C1787160wUx c1787160wUx = new C1787160wUx(context, null);
            this.g = c1787160wUx;
            c1787160wUx.LIZIZ();
            templateSource.LLJJJJJIL(new C1787100wUr(c1787160wUx));
            StickyPrepareListener stickyPrepareListener = new StickyPrepareListener(this);
            this.f = stickyPrepareListener;
            templateSource.LLJJ(stickyPrepareListener);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        BinderC1099250ebQ binderC1099250ebQ = this.a;
        if (binderC1099250ebQ != null) {
            Iterator it = ((LinkedHashMap) binderC1099250ebQ.d).entrySet().iterator();
            while (it.hasNext()) {
                TemplateSourceBinder templateSourceBinder = (TemplateSourceBinder) ((Map.Entry) it.next()).getValue();
                templateSourceBinder.getClass();
                templateSourceBinder.LLJJIII(new ALambdaS856S0100000_25(templateSourceBinder, 431));
            }
            ((LinkedHashMap) binderC1099250ebQ.d).clear();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        BinderC1099250ebQ binderC1099250ebQ = this.a;
        if (binderC1099250ebQ == null) {
            BinderC1099250ebQ binderC1099250ebQ2 = new BinderC1099250ebQ(this);
            this.a = binderC1099250ebQ2;
            return binderC1099250ebQ2;
        }
        return binderC1099250ebQ;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(TemplateService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(TemplateService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(TemplateService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
