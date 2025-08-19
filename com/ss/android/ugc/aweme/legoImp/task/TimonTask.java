package com.ss.android.ugc.aweme.legoImp.task;

import X.C1241610iJ2;
import X.C1242440iKN;
import X.C1243830iMc;
import X.C207498161l;
import X.C716602kD;
import X.InterfaceC1243850iMe;
import X.InterfaceC411510Fy6;
import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.app.Application;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.timon.bpea.IBpeaBusinessService;
import com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService;
import com.bytedance.timonbase.report.TimonCombineLog;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.bytedance.timonkit.Timon;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.exifpermission.ExifPermissionSettingManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ruler_adapter_impl.RulerServiceImpl;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class TimonTask implements LegoTask {
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public boolean a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    public TimonTask() {
        Keva.getRepo("forbidden_keep_alive");
        this.a = true;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1246));
    }

    public final void LIZ() {
        if (ComplianceBusinessServiceImpl.LIZ().isTimonInitOpt()) {
            C1243830iMc.LIZ.add(new InterfaceC1243850iMe() { // from class: X.0iMn
                @Override // X.InterfaceC1243850iMe
                public final C1243840iMd LIZ(CertContext certContext) {
                    Intrinsics.checkNotNullParameter(certContext, "certContext");
                    return new C1243840iMd(0, "ignore");
                }

                @Override // X.InterfaceC1243850iMe
                public final void LIZIZ(CertContext certContext) {
                    Intrinsics.checkNotNullParameter(certContext, "certContext");
                    this.LIZ.b.getValue();
                }

                @Override // X.InterfaceC1243850iMe
                public final C1243840iMd LIZJ(CertContext certContext) {
                    Intrinsics.checkNotNullParameter(certContext, "certContext");
                    return new C1243840iMd(0, "invokeSuccess");
                }
            });
            return;
        }
        boolean z = Timon.LIZ;
        IBpeaBusinessService iBpeaBusinessService = (IBpeaBusinessService) Timon.LIZJ(IBpeaBusinessService.class);
        JSONObject jSONObjectLIZ = C207498161l.LIZ();
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        iBpeaBusinessService.LJIILIIL(application, jSONObjectLIZ);
        JSONObject jSONObjectLIZ2 = C1242440iKN.LIZ();
        Application application2 = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
        iBpeaBusinessService.LJIJ(application2, jSONObjectLIZ2);
        C1241610iJ2.LIZ();
    }

    public final void LIZJ() {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        appMonitor.getActivityResumedOb().subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(this, 54), 56));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "null";
        final Map<String, String> mapLIZ = RulerServiceImpl.LJII().LIZ();
        appMonitor.getActivityResumedOb().subscribe(new AConsumerS114S0100000_27((Function1) new Function1<Activity, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.TimonTask$registerRulerParams$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
                Activity activity2 = activity;
                Ref.ObjectRef<String> objectRef2 = objectRef;
                String str = mapLIZ.get(activity2.getClass().getName());
                T t2 = str;
                if (str == null) {
                    String name = activity2.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    t2 = name;
                }
                objectRef2.element = t2;
                return Unit.INSTANCE;
            }
        }, 56));
        ((ArrayList) ExifPermissionSettingManager.LIZ).add(new InterfaceC411510Fy6() { // from class: X.0iNk
            @Override // X.InterfaceC411510Fy6
            public final void onChange(int i) {
                boolean z;
                String str;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                Lazy lazy = TimonCombineLog.LIZ;
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                TimonCombineLog.LIZ("enable_read_exif_location", str);
            }
        });
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(1247));
        boolean z = Timon.LIZ;
        ((IRulerBusinessService) Timon.LIZJ(IRulerBusinessService.class)).LJ(new C716602kD("enable_auto_read_clip_board", AFLambdaS325S0000000_27.get$arr$(1248)));
        ((IRulerBusinessService) Timon.LIZJ(IRulerBusinessService.class)).LJ(new C716602kD("enable_read_exif_location", AFLambdaS305S0000000_9.get$arr$(317)));
        ((IRulerBusinessService) Timon.LIZJ(IRulerBusinessService.class)).LJ(new C716602kD("is_in_splash", new ALambdaS858S0100000_27(this, 203)));
        ((IRulerBusinessService) Timon.LIZJ(IRulerBusinessService.class)).LJ(new C716602kD("current_page", new ALambdaS832S0100000_1(objectRef, (Ref.ObjectRef<String>) 325)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0719  */
    /* JADX WARN: Type inference failed for: r1v101, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v96, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v38, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(final android.content.Context r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.TimonTask.run(android.content.Context):void");
    }
}
