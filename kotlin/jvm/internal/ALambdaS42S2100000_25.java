package kotlin.jvm.internal;

import X.C1132960fTn;
import X.C1132970fTo;
import X.C1132990fTq;
import X.C1133010fTs;
import X.C1133120fU3;
import X.C1139710feg;
import X.C1141870fiA;
import X.C1145950fok;
import X.C1150310fvm;
import X.C943430aY6;
import X.InterfaceC1132230fSc;
import Y.ACallableS412S0100000_25;
import android.app.Activity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog;
import com.ss.android.ugc.aweme.tools.cutsamemv.utils.TemplateInfoTestActivity;
import com.ss.android.ugc.gamora.editor.cutsame.scene.SmartVideoTestActivity;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS42S2100000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S2100000_25 aLambdaS42S2100000_25, Object obj) {
        String str;
        TemplateInfoTestActivity.UploadFileResponse it = (TemplateInfoTestActivity.UploadFileResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TemplateInfoTestActivity.NetApi netApi = (TemplateInfoTestActivity.NetApi) ((TemplateInfoTestActivity) aLambdaS42S2100000_25.l2).c.getValue();
        String str2 = aLambdaS42S2100000_25.s1;
        List<String> data = it.getData();
        if (data != null) {
            str = (String) CollectionsKt___CollectionsKt.first((List) data);
        } else {
            str = null;
        }
        return netApi.sendMessageToUser(new TemplateInfoTestActivity.SendMessageToUserBean(str2, str, aLambdaS42S2100000_25.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS42S2100000_25 aLambdaS42S2100000_25, Object obj) {
        String str;
        SmartVideoTestActivity.UploadFileResponse it = (SmartVideoTestActivity.UploadFileResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartVideoTestActivity.NetApi netApi = (SmartVideoTestActivity.NetApi) ((SmartVideoTestActivity) aLambdaS42S2100000_25.l2).c.getValue();
        String str2 = aLambdaS42S2100000_25.s1;
        List<String> data = it.getData();
        if (data != null) {
            str = (String) CollectionsKt___CollectionsKt.first((List) data);
        } else {
            str = null;
        }
        return netApi.sendMessageToUser(new SmartVideoTestActivity.SendMessageToUserBean(str2, str, aLambdaS42S2100000_25.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS42S2100000_25 aLambdaS42S2100000_25, Object obj) {
        Map<String, String> mapEmptyMap;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        C1133120fU3 c1133120fU3LIZLLL = null;
        if (interfaceC1132230fSc == null) {
            return null;
        }
        String str = aLambdaS42S2100000_25.s0;
        String str2 = aLambdaS42S2100000_25.s1;
        C1132960fTn c1132960fTn = (C1132960fTn) aLambdaS42S2100000_25.l2;
        if (c1132960fTn != null) {
            c1133120fU3LIZLLL = c1132960fTn.LIZLLL();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1132960fTn c1132960fTn2 = (C1132960fTn) aLambdaS42S2100000_25.l2;
        if (c1132960fTn2 == null || (mapEmptyMap = c1132960fTn2.LJI()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        linkedHashMap.put("click_position", it);
        return interfaceC1132230fSc.LLLI(str, str2, c1133120fU3LIZLLL, linkedHashMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS42S2100000_25 aLambdaS42S2100000_25, Object obj) {
        Map<String, String> mapEmptyMap;
        C1133010fTs c1133010fTsLJI;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        C1133120fU3 c1133120fU3LIZ = null;
        if (interfaceC1132230fSc == null) {
            return null;
        }
        String str = aLambdaS42S2100000_25.s0;
        String str2 = aLambdaS42S2100000_25.s1;
        C1132970fTo c1132970fTo = (C1132970fTo) aLambdaS42S2100000_25.l2;
        if (c1132970fTo != null && (c1133010fTsLJI = c1132970fTo.LJI()) != null) {
            c1133120fU3LIZ = c1133010fTsLJI.LIZ();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1132970fTo c1132970fTo2 = (C1132970fTo) aLambdaS42S2100000_25.l2;
        if (c1132970fTo2 == null || (mapEmptyMap = c1132970fTo2.LIZLLL()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        linkedHashMap.put("click_position", it);
        return interfaceC1132230fSc.LLLI(str, str2, c1133120fU3LIZ, linkedHashMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS42S2100000_25 aLambdaS42S2100000_25, Object obj) {
        Map<String, String> mapEmptyMap;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        C1133120fU3 c1133120fU3LIZLLL = null;
        if (interfaceC1132230fSc == null) {
            return null;
        }
        String str = aLambdaS42S2100000_25.s0;
        String str2 = aLambdaS42S2100000_25.s1;
        C1132960fTn c1132960fTn = (C1132960fTn) aLambdaS42S2100000_25.l2;
        if (c1132960fTn != null) {
            c1133120fU3LIZLLL = c1132960fTn.LIZLLL();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1132960fTn c1132960fTn2 = (C1132960fTn) aLambdaS42S2100000_25.l2;
        if (c1132960fTn2 == null || (mapEmptyMap = c1132960fTn2.LJI()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        linkedHashMap.put("click_position", it);
        return interfaceC1132230fSc.LLLI(str, str2, c1133120fU3LIZLLL, linkedHashMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS42S2100000_25 aLambdaS42S2100000_25, Object obj) {
        C1139710feg it = (C1139710feg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.LIZLLL()) {
            C943430aY6.LIZIZ.set(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS42S2100000_25.s1);
            sb.append(" request is called, res=");
            sb.append(it);
            sb.append("}.");
            ALog.i("NormalizedNet", StringBuilderCache.release(sb));
            Task.call(new ACallableS412S0100000_25((Function1) aLambdaS42S2100000_25.l2, 36), Task.UI_THREAD_EXECUTOR);
            return null;
        }
        return C943430aY6.LIZ.doPost("/aweme/ug/lite/read/get_pendant", C943430aY6.LIZ(aLambdaS42S2100000_25.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S2100000_25 aLambdaS42S2100000_25, Object obj) throws JSONException {
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZ() == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("back_code", -3);
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "Response is null");
            ((IBridgeContext) aLambdaS42S2100000_25.l2).callback(C1145950fok.LIZIZ(0, jSONObject, "Response is null"));
            ALog.d("OpenRedPacket", "return by step 3");
        } else if (c1139710feg.LIZIZ() != 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("back_code", -4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request failed: ");
            sb.append(c1139710feg);
            jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb));
            IBridgeContext iBridgeContext = (IBridgeContext) aLambdaS42S2100000_25.l2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request failed: ");
            sb2.append(c1139710feg);
            iBridgeContext.callback(C1145950fok.LIZIZ(0, jSONObject2, StringBuilderCache.release(sb2)));
            ALog.d("OpenRedPacket", "return by step 4");
        } else {
            C1141870fiA c1141870fiA = (C1141870fiA) c1139710feg.LIZ();
            if (c1141870fiA != null) {
                IBridgeContext iBridgeContext2 = (IBridgeContext) aLambdaS42S2100000_25.l2;
                String str = aLambdaS42S2100000_25.s0;
                String str2 = aLambdaS42S2100000_25.s1;
                c1141870fiA.LJJIIZI();
                Activity activity = iBridgeContext2.getActivity();
                if (activity != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BigRedPacketDialog(activity, str, c1141870fiA, new ALambdaS856S0100000_25(iBridgeContext2, 206), new ALambdaS856S0100000_25(iBridgeContext2, 207), null, true, false, 0L, 0L));
                    C1150310fvm.LIZ().LJII(str2, true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2100000_25(TemplateInfoTestActivity templateInfoTestActivity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = templateInfoTestActivity;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2100000_25(SmartVideoTestActivity smartVideoTestActivity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = smartVideoTestActivity;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2100000_25(String str, String str2, C1132960fTn c1132960fTn, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = c1132960fTn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS42S2100000_25(String str, String str2, String str3, Function1<? super C1139710feg<C1132990fTq>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2100000_25(String str, String str2, C1132970fTo c1132970fTo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = c1132970fTo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S2100000_25(IBridgeContext iBridgeContext, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = iBridgeContext;
        this.s0 = str;
        this.s1 = str2;
    }
}
