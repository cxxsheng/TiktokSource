package kotlin.jvm.internal;

import X.BinderC1113630eyc;
import X.C1110030eso;
import X.C1110340etJ;
import X.C1112560ewt;
import X.C1119010f7I;
import X.C1119050f7M;
import X.C1122580fD3;
import X.C1153140g0L;
import X.InterfaceC1118990f7G;
import X.InterfaceC1119070f7O;
import X.InterfaceC1377840lql;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.player.CutPlayerInterface;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS343S0300000_25 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS343S0300000_25 aLambdaS343S0300000_25, Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DesktopRequestData desktopRequestData = (DesktopRequestData) obj2;
        if (desktopRequestData == null) {
            DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
            DesktopGuideMonitorModel.LIZJ((DesktopRequestData) aLambdaS343S0300000_25.l1, null, null, "pitaya_null_callback_data");
            Function2 function2 = (Function2) aLambdaS343S0300000_25.l0;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(zBooleanValue), desktopRequestData);
            }
        } else {
            LoadResourceAbility.LIZLLL(desktopRequestData, (Function2) aLambdaS343S0300000_25.l0, (Long) aLambdaS343S0300000_25.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS343S0300000_25 aLambdaS343S0300000_25, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        ((ITaskService) aLambdaS343S0300000_25.l0).LIZJ((ITask) aLambdaS343S0300000_25.l1);
        ((ITaskService) aLambdaS343S0300000_25.l0).LJIILL((ITask) aLambdaS343S0300000_25.l1);
        Function1<? super Integer, Unit> function1 = ((TaskSubmitter) aLambdaS343S0300000_25.l2).LIZLLL;
        if (function1 != null) {
            function1.invoke(num);
        }
        ALog.e("TaskSubmitter", "task submit fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS343S0300000_25 aLambdaS343S0300000_25, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aLambdaS343S0300000_25.l0;
        eventMapBuilder.appendParam("status", "end");
        if (zBooleanValue) {
            str = "success";
        } else if (sceneStrategyData != null && sceneStrategyData.LIZJ()) {
            str = "server_failed";
        } else {
            str = "intelligence_refuse";
        }
        eventMapBuilder.appendParam("is_success", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("desktop_app_jsb_status_event", eventMapBuilder.builder(), "com.bytedance.android.ug.legacy.jsb.CheckDesktopGuideCanShowMethod", "com.bytedance.android.ug.legacy.jsb.CheckDesktopGuideCanShowMethod$handle$1", "invoke", "(ZLcom/bytedance/android/ug/legacy/api/desktopguide/SceneStrategyData;)V", "0");
        C1119050f7M c1119050f7M = (C1119050f7M) aLambdaS343S0300000_25.l2;
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS343S0300000_25.l1;
        final InterfaceC1119070f7O interfaceC1119070f7O = (InterfaceC1119070f7O) XBridgeKTXKt.createXModel(InterfaceC1119070f7O.class);
        interfaceC1119070f7O.setCanShow(Integer.valueOf(zBooleanValue ? 1 : 0));
        c1119050f7M.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CheckDesktopGuideCanShowMethod_finisJsbCallback");
        transmitHandler.post(new Runnable() { // from class: X.0f7Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1119070f7O, null, 2, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS343S0300000_25 aLambdaS343S0300000_25, Object obj, Object obj2) {
        MutableLiveData<String> mutableLiveData;
        String str = (String) obj;
        String str2 = (String) obj2;
        String str3 = null;
        if (str != null && str.length() > 0) {
            TextView textView = (TextView) aLambdaS343S0300000_25.l1;
            SchoolVerifyDialogFragment schoolVerifyDialogFragment = (SchoolVerifyDialogFragment) aLambdaS343S0300000_25.l2;
            if (textView != null) {
                textView.setText(str);
                textView.requestLayout();
            }
            C1153140g0L vm = schoolVerifyDialogFragment.getVm();
            if (vm != null) {
                vm.d = "rec";
            }
        }
        TextView textView2 = (TextView) aLambdaS343S0300000_25.l0;
        String str4 = "";
        if (textView2 != null) {
            if (str2 == null || str2.length() <= 0 || str2 == null) {
                str2 = "";
            }
            textView2.setText(str2);
        }
        C1153140g0L vm2 = ((SchoolVerifyDialogFragment) aLambdaS343S0300000_25.l2).getVm();
        if (vm2 != null && (mutableLiveData = vm2.b) != null) {
            if (str != null && str.length() > 0 && str != null) {
                str4 = str;
            }
            mutableLiveData.postValue(str4);
        }
        SchoolVerifyDialogFragment schoolVerifyDialogFragment2 = (SchoolVerifyDialogFragment) aLambdaS343S0300000_25.l2;
        C1153140g0L vm3 = schoolVerifyDialogFragment2.getVm();
        if (vm3 != null) {
            str3 = vm3.d;
        }
        schoolVerifyDialogFragment2.reportShowDialog(str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS343S0300000_25 aLambdaS343S0300000_25, Object obj, Object obj2) {
        String packageName;
        MediaItem item = (MediaItem) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        CutSameMaterialViewModel cutSameMaterialViewModel = (CutSameMaterialViewModel) aLambdaS343S0300000_25.l2;
        Fragment fragment = (Fragment) aLambdaS343S0300000_25.l0;
        Long l = (Long) aLambdaS343S0300000_25.l1;
        InterfaceC1377840lql interfaceC1377840lql = cutSameMaterialViewModel.e;
        if (interfaceC1377840lql != null) {
            interfaceC1377840lql.LJI(l);
        }
        Intent intent = new Intent("com.ss.android.ugc.cut_ui.CLIP");
        Context context = fragment.getContext();
        CutSource cutSource = null;
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }
        intent.setPackage(packageName);
        intent.putExtra("click_pos", iIntValue + 1);
        intent.addFlags(536870912);
        CutSource cutSource2 = cutSameMaterialViewModel.a;
        if (cutSource2 != null) {
            cutSource = cutSource2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("cutSource");
        }
        intent.putExtra("arg_cut_source", cutSource);
        intent.putExtras(cutSameMaterialViewModel.Zk1());
        new C1112560ewt(new ArrayList(CollectionsKt__CollectionsJVMKt.listOf(item)), new ArrayList(cutSameMaterialViewModel.g), 4).LIZ(intent);
        Context context2 = fragment.getContext();
        if (context2 != null) {
            CutPlayerInterface.LIZ(context2, intent);
        }
        final C1122580fD3 c1122580fD3 = new C1122580fD3(new ALambdaS550S0200000_25(cutSameMaterialViewModel, l, 0), new ALambdaS550S0200000_25(cutSameMaterialViewModel, l, 1), new ALambdaS550S0200000_25(cutSameMaterialViewModel, l, 2), new ALambdaS550S0200000_25(cutSameMaterialViewModel, l, 3), new ALambdaS550S0200000_25(cutSameMaterialViewModel, l, 4));
        new BinderC1113630eyc(c1122580fD3) { // from class: X.0fD2
            public final C1122580fD3 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("CutSameAccess");
                Intrinsics.checkNotNullParameter(c1122580fD3, "listeners");
                this.c = c1122580fD3;
            }

            @Override // X.BinderC1113630eyc, com.ss.android.ugc.cut_reportor_interface.ICutReporter
            public final void report(int i, String str, String str2, String str3, String str4, String str5, String str6) {
                switch (i) {
                    case 1017:
                        this.c.LIZIZ.invoke();
                        break;
                    case 1018:
                        this.c.LIZ.invoke();
                        break;
                    case 1019:
                        this.c.LIZJ.invoke();
                        break;
                    case 1020:
                        this.c.LIZLLL.invoke();
                        break;
                    case 1021:
                        this.c.LJ.invoke();
                        break;
                }
            }
        }.LIZ(intent);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 20012);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS343S0300000_25 aLambdaS343S0300000_25, Object obj, Object obj2) {
        String str;
        String strLIZIZ;
        String strLIZLLL;
        String strLIZJ;
        C1110030eso c1110030esoLIZ;
        String strLIZJ2;
        C1110030eso c1110030esoLIZ2;
        C1110340etJ c1110340etJLIZIZ;
        C1110030eso c1110030esoLIZ3;
        C1110340etJ c1110340etJLIZIZ2;
        C1110030eso c1110030esoLIZ4;
        C1110340etJ c1110340etJLIZIZ3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aLambdaS343S0300000_25.l0;
        eventMapBuilder.appendParam("status", "end");
        if (zBooleanValue) {
            str = "success";
        } else {
            str = "server_failed";
        }
        eventMapBuilder.appendParam("is_success", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("desktop_app_jsb_status_event", eventMapBuilder.builder(), "com.bytedance.android.ug.legacy.jsb.GetDesktopGuideDataMethod", "com.bytedance.android.ug.legacy.jsb.GetDesktopGuideDataMethod$handle$1", "invoke", "(ZLcom/bytedance/android/ug/legacy/api/desktopguide/SceneStrategyData;)V", "0");
        C1119010f7I c1119010f7I = (C1119010f7I) aLambdaS343S0300000_25.l2;
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS343S0300000_25.l1;
        final InterfaceC1118990f7G interfaceC1118990f7G = (InterfaceC1118990f7G) XBridgeKTXKt.createXModel(InterfaceC1118990f7G.class);
        interfaceC1118990f7G.setCode(Integer.valueOf(zBooleanValue ? 1 : 0));
        String str2 = "";
        if (sceneStrategyData == null || (c1110030esoLIZ4 = sceneStrategyData.LIZ()) == null || (c1110340etJLIZIZ3 = c1110030esoLIZ4.LIZIZ()) == null || (strLIZIZ = c1110340etJLIZIZ3.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        interfaceC1118990f7G.setInstallName(strLIZIZ);
        if (sceneStrategyData == null || (c1110030esoLIZ3 = sceneStrategyData.LIZ()) == null || (c1110340etJLIZIZ2 = c1110030esoLIZ3.LIZIZ()) == null || (strLIZLLL = c1110340etJLIZIZ2.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        interfaceC1118990f7G.setInstallType(strLIZLLL);
        if (sceneStrategyData == null || (c1110030esoLIZ2 = sceneStrategyData.LIZ()) == null || (c1110340etJLIZIZ = c1110030esoLIZ2.LIZIZ()) == null || (strLIZJ = c1110340etJLIZIZ.LIZJ()) == null) {
            strLIZJ = "";
        }
        interfaceC1118990f7G.setInstallStyleType(strLIZJ);
        if (sceneStrategyData != null && (c1110030esoLIZ = sceneStrategyData.LIZ()) != null && (strLIZJ2 = c1110030esoLIZ.LIZJ()) != null) {
            str2 = strLIZJ2;
        }
        interfaceC1118990f7G.setRawData(str2);
        c1119010f7I.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GetDesktopGuideDataMethod_finishJsbCallback");
        transmitHandler.post(new Runnable() { // from class: X.0f7K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1118990f7G, null, 2, null);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS343S0300000_25(CutSameMaterialViewModel cutSameMaterialViewModel, Fragment fragment, Long l, int i) {
        super(2);
        this.$t = i;
        this.l2 = cutSameMaterialViewModel;
        this.l0 = fragment;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS343S0300000_25(DesktopRequestData desktopRequestData, DesktopRequestData desktopRequestData2, Function2<? super Boolean, ? super SceneStrategyData, Unit> function2, Long l) {
        super(2);
        this.$t = l;
        this.l1 = desktopRequestData;
        this.l0 = desktopRequestData2;
        this.l2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS343S0300000_25(EventMapBuilder eventMapBuilder, EventMapBuilder eventMapBuilder2, C1119050f7M c1119050f7M, CompletionBlock<InterfaceC1119070f7O> completionBlock) {
        super(2);
        this.$t = completionBlock;
        this.l0 = eventMapBuilder;
        this.l2 = eventMapBuilder2;
        this.l1 = c1119050f7M;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS343S0300000_25(EventMapBuilder eventMapBuilder, EventMapBuilder eventMapBuilder2, C1119010f7I c1119010f7I, CompletionBlock<InterfaceC1118990f7G> completionBlock) {
        super(2);
        this.$t = completionBlock;
        this.l0 = eventMapBuilder;
        this.l2 = eventMapBuilder2;
        this.l1 = c1119010f7I;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS343S0300000_25(ITaskService iTaskService, ITask iTask, TaskSubmitter taskSubmitter, int i) {
        super(2);
        this.$t = i;
        this.l0 = iTaskService;
        this.l1 = iTask;
        this.l2 = taskSubmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS343S0300000_25(TextView textView, SchoolVerifyDialogFragment schoolVerifyDialogFragment, TextView textView2, int i) {
        super(2);
        this.$t = i;
        this.l0 = textView;
        this.l2 = schoolVerifyDialogFragment;
        this.l1 = textView2;
    }
}
