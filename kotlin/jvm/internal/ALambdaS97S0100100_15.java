package kotlin.jvm.internal;

import X.C0PKN;
import X.C0PKO;
import X.C0PKP;
import X.C0Q6W;
import X.C19701811vx;
import X.C646030PFm;
import X.C647790PMg;
import X.C647840PMl;
import X.C647880PMp;
import X.C648110PNm;
import X.InterfaceC19606011gV;
import X.InterfaceC647870PMo;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.live.browser.jsbridge.base.GameGetExplainCardEnterDataResultModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.hamlet.HamletAvatarWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS97S0100100_15 extends Lambda implements Function2 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S0100100_15(HamletAvatarWidget hamletAvatarWidget, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = hamletAvatarWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S0100100_15(C0PKO c0pko, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0pko;
        this.j1 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.0PKQ] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS97S0100100_15 aLambdaS97S0100100_15, Object obj, Object obj2) throws NumberFormatException {
        long j;
        List<String> pendingIntroduceCardMessage;
        C19701811vx c19701811vx = (C19701811vx) obj;
        ((Boolean) obj2).booleanValue();
        if (c19701811vx == null) {
            ((C0PKO) aLambdaS97S0100100_15.l0).LJIIIIZZ(aLambdaS97S0100100_15.j1, "card data is null");
        } else {
            C0PKO c0pko = (C0PKO) aLambdaS97S0100100_15.l0;
            GameGetExplainCardEnterDataResultModel gameGetExplainCardEnterDataResultModel = new GameGetExplainCardEnterDataResultModel();
            long j2 = aLambdaS97S0100100_15.j1;
            gameGetExplainCardEnterDataResultModel.LIZ(GameGetExplainCardEnterDataResultModel.Code.Success);
            C0PKP c0pkp = new C0PKP();
            c0pkp.LIZIZ(Boolean.valueOf(c19701811vx.LJFF));
            c0pkp.LIZJ(GsonProtectorUtils.parse(new JsonParser(), C0PKN.LIZ(c19701811vx)).getAsJsonObject());
            ?? r9 = new Object() { // from class: X.0PKQ

                @SerializedName("uniqueKey")
                public String LIZ;

                @SerializedName("enterRoomTimestamp")
                public String LIZIZ;

                public final void LIZ(String str) {
                    this.LIZIZ = str;
                }

                public final void LIZIZ(String str) {
                    this.LIZ = str;
                }
            };
            r9.LIZIZ(c19701811vx.LJI);
            String str = c19701811vx.LJII;
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            r9.LIZ(String.valueOf(((System.currentTimeMillis() - SystemClock.elapsedRealtime()) + j) / 1000));
            c0pkp.LIZLLL(r9);
            IGameCpLiveOuterService iGameCpLiveOuterService = (IGameCpLiveOuterService) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (iGameCpLiveOuterService != null) {
                pendingIntroduceCardMessage = iGameCpLiveOuterService.getPendingIntroduceCardMessage();
            } else {
                pendingIntroduceCardMessage = null;
            }
            c0pkp.LIZ(pendingIntroduceCardMessage);
            gameGetExplainCardEnterDataResultModel.LIZIZ(c0pkp);
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null) {
                interfaceC19606011gV.reportJsbInvokeEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("jsbName", "game.getExplainCardEnterData"), TuplesKt.to("status", "success"), TuplesKt.to("jsbDuration", String.valueOf(SystemClock.elapsedRealtime() - j2))));
            }
            c0pko.finishWithResult(gameGetExplainCardEnterDataResultModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS97S0100100_15 aLambdaS97S0100100_15, Object obj, Object obj2) throws JSONException {
        ViewGroup viewGroup;
        boolean z;
        Sequence<View> sequenceLJII;
        Sequence<View> sequenceLJII2;
        View view = (View) obj;
        String str = (String) obj2;
        HamletAvatarWidget hamletAvatarWidget = (HamletAvatarWidget) aLambdaS97S0100100_15.l0;
        hamletAvatarWidget.z = str;
        ViewGroup viewGroup2 = hamletAvatarWidget.a;
        if ((viewGroup2 == null || (sequenceLJII2 = UtilityKotlinExtentionsKt.LJII(viewGroup2)) == null || !SequencesKt___SequencesKt.contains(sequenceLJII2, view)) && (viewGroup = ((HamletAvatarWidget) aLambdaS97S0100100_15.l0).a) != null) {
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
        ViewGroup viewGroup3 = ((HamletAvatarWidget) aLambdaS97S0100100_15.l0).a;
        if (viewGroup3 != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup3)) != null) {
            for (View view2 : sequenceLJII) {
                if (Intrinsics.areEqual(view2, view)) {
                    view2.setVisibility(0);
                } else {
                    view2.setVisibility(8);
                }
            }
        }
        ((HamletAvatarWidget) aLambdaS97S0100100_15.l0).Nh();
        boolean z2 = C648110PNm.LIZ;
        C647840PMl c647840PMlLJJJI = C0Q6W.LJJJI();
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "main", false, 2, (Object) null)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (C0Q6W.LJJJI().LIZJ()) {
                C647790PMg.LIZ.LIZ("set_video_exteral_config", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sharpness", String.valueOf(c647840PMlLJJJI.LIZLLL())), TuplesKt.to("contrast", String.valueOf(c647840PMlLJJJI.LIZIZ())), TuplesKt.to("brightness", String.valueOf(c647840PMlLJJJI.LIZ()))));
                InterfaceC647870PMo interfaceC647870PMo = ((HamletAvatarWidget) aLambdaS97S0100100_15.l0).f;
                if (interfaceC647870PMo != null) {
                    interfaceC647870PMo.LIZJ(c647840PMlLJJJI.LIZLLL(), c647840PMlLJJJI.LIZIZ(), c647840PMlLJJJI.LIZ());
                }
            }
        } else {
            if (C0Q6W.LJJJI().LIZJ()) {
                C647790PMg.LIZ.LIZ("set_video_exteral_config", 1, 0, "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sharpness", String.valueOf(c647840PMlLJJJI.LIZLLL())), TuplesKt.to("contrast", String.valueOf(c647840PMlLJJJI.LIZIZ())), TuplesKt.to("brightness", String.valueOf(c647840PMlLJJJI.LIZ()))));
            }
            InterfaceC647870PMo interfaceC647870PMo2 = ((HamletAvatarWidget) aLambdaS97S0100100_15.l0).f;
            if (interfaceC647870PMo2 != null) {
                interfaceC647870PMo2.LIZIZ(str, c647840PMlLJJJI.LIZLLL(), c647840PMlLJJJI.LIZIZ(), c647840PMlLJJJI.LIZ(), C0Q6W.LJJJI().LIZJ());
            }
        }
        C647880PMp c647880PMp = C647880PMp.LIZ;
        long j = aLambdaS97S0100100_15.j1;
        c647880PMp.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        try {
            LinkMonitorData linkMonitorData = LinkMonitorData.HamletAvatarSwitchCameraSuccess;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jCurrentTimeMillis);
            C647880PMp.LJIIZILJ(linkMonitorData, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.ful8.HamletAvatarFullMonitor", "monitorCameraSwitchSuccess", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
