package kotlin.jvm.internal;

import X.C1428350nAE;
import X.C1430760nE7;
import X.C1464410o6O;
import X.C1465630o8M;
import X.C1465760o8Z;
import X.C1471740oID;
import X.C1478410oSy;
import X.C1621630sBy;
import X.InterfaceC1447010neK;
import X.InterfaceC1478430oT0;
import Y.AConsumerS117S0100000_30;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.BroadcastAnnounceService;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModelHelper;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityServiceWidget;
import com.bytedance.android.live.broadcast.preview.ui.replay.ReplayToolbarVisibilitySettingBehavior;
import com.bytedance.android.live.broadcast.utils.ShareUtil;
import com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.business.stateservice.api.GamePromoteServiceApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS39S0200100_30 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0200100_30(StartLiveViewModelHelper startLiveViewModelHelper, long j, InterfaceC1447010neK interfaceC1447010neK, int i) {
        super(1);
        this.$t = i;
        this.l1 = startLiveViewModelHelper;
        this.j2 = j;
        this.l0 = interfaceC1447010neK;
    }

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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) {
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS39S0200100_30.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        ((C1465760o8Z) aLambdaS39S0200100_30.l1).LJ.remove(Long.valueOf(aLambdaS39S0200100_30.j2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) {
        InterfaceC1478430oT0 size = (InterfaceC1478430oT0) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.LIZJ(new ALambdaS39S0200100_30(aLambdaS39S0200100_30.j2, (C1478410oSy) aLambdaS39S0200100_30.l1, (C1471740oID) aLambdaS39S0200100_30.l0, 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) {
        Throwable th = (Throwable) obj;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS39S0200100_30.j2;
        AudienceMagicBoxBehavior audienceMagicBoxBehavior = (AudienceMagicBoxBehavior) aLambdaS39S0200100_30.l1;
        C1464410o6O c1464410o6OLIZIZ = audienceMagicBoxBehavior.LIZIZ(audienceMagicBoxBehavior.e);
        C1465630o8M c1465630o8MLIZJ = ((AudienceMagicBoxBehavior) aLambdaS39S0200100_30.l1).LIZJ();
        Intrinsics.checkNotNull(th);
        OpenPlatformMonitorUtils.LJIIIIZZ(c1464410o6OLIZIZ, c1465630o8MLIZJ, 1, false, jElapsedRealtime, Integer.valueOf(C1428350nAE.LIZ(th)), ErrorUtilsKt.errorMsg(th), null, 128);
        ((Function1) aLambdaS39S0200100_30.l0).invoke(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, io.reactivex.disposables.Disposable] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) {
        Object next;
        List<AnnouncementInfo> listLIZJ = ((AnnouncementAnchorGetResponseV2) ((C1430760nE7) obj).data).LIZJ();
        if (listLIZJ != null) {
            long j = aLambdaS39S0200100_30.j2;
            Iterator<T> it = listLIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Long l = ((AnnouncementInfo) next).announcementId;
                    if (l != null && l.longValue() == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnnouncementInfo announcementInfo = (AnnouncementInfo) next;
            if (announcementInfo != null) {
                BroadcastAnnounceService broadcastAnnounceService = (BroadcastAnnounceService) aLambdaS39S0200100_30.l1;
                ((Ref.ObjectRef) aLambdaS39S0200100_30.l0).element = ShareUtil.LIZ(broadcastAnnounceService.constructAnnounceShareInfo(announcementInfo));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) {
        ((Function1) aLambdaS39S0200100_30.l1).invoke(Boolean.TRUE);
        if (((ToolbarBroadcastFunction) aLambdaS39S0200100_30.l0) == ToolbarBroadcastFunction.GAME_PROMOTE) {
            ((GamePromoteServiceApi) LiveClient.get().getService(GamePromoteServiceApi.class)).setRoomStatus(String.valueOf(aLambdaS39S0200100_30.j2), "2").subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(288), 489), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(289), 489));
        }
        ToolbarBroadcastFunction toolbarBroadcastFunction = (ToolbarBroadcastFunction) aLambdaS39S0200100_30.l0;
        if (toolbarBroadcastFunction == ToolbarBroadcastFunction.MIX_MINI_APP || toolbarBroadcastFunction == ToolbarBroadcastFunction.MINI_GAME) {
            ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).stopRunningPlugin("user switch");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) {
        PreviewVisibilityServiceWidget previewVisibilityServiceWidget = (PreviewVisibilityServiceWidget) aLambdaS39S0200100_30.l1;
        boolean z = true;
        if (((IBaseUser) ((C1430760nE7) obj).data).getSecret() != 1) {
            z = false;
        }
        previewVisibilityServiceWidget.f5622t = z;
        ((Function0) aLambdaS39S0200100_30.l0).invoke();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLLIZ = ((PreviewVisibilityServiceWidget) aLambdaS39S0200100_30.l1).LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshSecretUser cost:[");
        sb.append(jCurrentTimeMillis - aLambdaS39S0200100_30.j2);
        sb.append("ms,isSecretAccount = ");
        sb.append(((PreviewVisibilityServiceWidget) aLambdaS39S0200100_30.l1).f5622t);
        sb.append(']');
        ALogger.w(strLLIZ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) {
        boolean z = true;
        if (((IBaseUser) ((C1430760nE7) obj).data).getSecret() != 1) {
            z = false;
        }
        ((Function1) aLambdaS39S0200100_30.l0).invoke(Boolean.valueOf(z));
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = ((ReplayToolbarVisibilitySettingBehavior) aLambdaS39S0200100_30.l1).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshSecretUser cost:[");
        sb.append(jCurrentTimeMillis - aLambdaS39S0200100_30.j2);
        sb.append("ms,isSecretAccount = ");
        sb.append(z);
        sb.append(']');
        ALogger.w(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) throws JSONException {
        HttpResponse httpResponse = (HttpResponse) obj;
        Function3 function3 = (Function3) aLambdaS39S0200100_30.l0;
        Integer numValueOf = Integer.valueOf(httpResponse.LIZIZ);
        C1465760o8Z c1465760o8Z = (C1465760o8Z) aLambdaS39S0200100_30.l1;
        List<NameValuePair> list = httpResponse.LIZJ;
        Intrinsics.checkNotNullExpressionValue(list, "getHeaders(...)");
        c1465760o8Z.getClass();
        JSONObject jSONObject = new JSONObject();
        for (NameValuePair nameValuePair : list) {
            jSONObject.put(nameValuePair.getName(), nameValuePair.getValue());
        }
        byte[] bArr = httpResponse.LJ;
        Intrinsics.checkNotNullExpressionValue(bArr, "getBody(...)");
        function3.invoke(numValueOf, jSONObject, new String(bArr, Charsets.UTF_8));
        ((C1465760o8Z) aLambdaS39S0200100_30.l1).LJ.remove(Long.valueOf(aLambdaS39S0200100_30.j2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS39S0200100_30 aLambdaS39S0200100_30, Object obj) {
        String strLJJIIJ;
        InterfaceC1478430oT0 bold = (InterfaceC1478430oT0) obj;
        Intrinsics.checkNotNullParameter(bold, "$this$bold");
        long j = aLambdaS39S0200100_30.j2;
        if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            ((C1478410oSy) aLambdaS39S0200100_30.l1).getClass();
            if (j >= 100000000) {
                DecimalFormat decimalFormat = new DecimalFormat("0.0");
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a673, decimalFormat.format(Float.valueOf(j / 1.0E8f)));
                Intrinsics.checkNotNull(strLJJIIJ);
            } else {
                DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a673, decimalFormat2.format(Float.valueOf(j / 10000.0f)));
                Intrinsics.checkNotNull(strLJJIIJ);
            }
        } else {
            strLJJIIJ = ((C1471740oID) aLambdaS39S0200100_30.l0).LIZIZ;
        }
        bold.append(strLJJIIJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x013c A[PHI: r0 r8
      0x013c: PHI (r0v20 java.lang.String) = (r0v16 java.lang.String), (r0v19 java.lang.String), (r0v55 java.lang.String) binds: [B:35:0x0138, B:30:0x0125, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r8v3 int) = (r8v1 int), (r8v2 int), (r8v5 int) binds: [B:35:0x0138, B:30:0x0125, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS39S0200100_30 r10, java.lang.Object r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS39S0200100_30.invoke$2(kotlin.jvm.internal.ALambdaS39S0200100_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0148 A[PHI: r11
      0x0148: PHI (r11v1 java.lang.Long) = (r11v0 java.lang.Long), (r11v5 java.lang.Long) binds: [B:38:0x0144, B:11:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS39S0200100_30 r12, java.lang.Object r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS39S0200100_30.invoke$1(kotlin.jvm.internal.ALambdaS39S0200100_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0200100_30(long j, C1478410oSy c1478410oSy, C1471740oID c1471740oID, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c1478410oSy;
        this.l0 = c1471740oID;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67305475) kotlin.jvm.internal.ALambdaS39S0200100_30.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67305477) kotlin.jvm.internal.ALambdaS39S0200100_30.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS39S0200100_30, kotlin.jvm.internal.Lambda] */
    public ALambdaS39S0200100_30(long j, long j2, BroadcastAnnounceService broadcastAnnounceService, Ref.ObjectRef<Disposable> objectRef) {
        long j3;
        Object obj;
        lambda.$t = objectRef;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = broadcastAnnounceService;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67371011) kotlin.jvm.internal.ALambdaS39S0200100_30.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67371013) kotlin.jvm.internal.ALambdaS39S0200100_30.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS39S0200100_30, kotlin.jvm.internal.Lambda] */
    public ALambdaS39S0200100_30(long j, long j2, AudienceMagicBoxBehavior audienceMagicBoxBehavior, Function1<? super Throwable, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = audienceMagicBoxBehavior;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67436544) kotlin.jvm.internal.ALambdaS39S0200100_30.$t int, block:B:2:0x0000 */
    public ALambdaS39S0200100_30(Function1 function1, Function1<? super Throwable, Unit> function12, C1465760o8Z c1465760o8Z, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.l1 = function12;
        this.j2 = c1465760o8Z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67502080) kotlin.jvm.internal.ALambdaS39S0200100_30.$t int, block:B:2:0x0000 */
    public ALambdaS39S0200100_30(Function1 function1, Function1<? super Boolean, Unit> function12, ToolbarBroadcastFunction toolbarBroadcastFunction, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = function1;
        this.l0 = function12;
        this.j2 = toolbarBroadcastFunction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67567616) kotlin.jvm.internal.ALambdaS39S0200100_30.$t int, block:B:2:0x0000 */
    public ALambdaS39S0200100_30(Function3 function3, Function3<? super Integer, ? super JSONObject, ? super String, Unit> function32, C1465760o8Z c1465760o8Z, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function3;
        this.l1 = function32;
        this.j2 = c1465760o8Z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67633152) kotlin.jvm.internal.ALambdaS39S0200100_30.$t int, block:B:2:0x0000 */
    public ALambdaS39S0200100_30(Function1 function1, Function1<? super Boolean, Unit> function12, ReplayToolbarVisibilitySettingBehavior replayToolbarVisibilitySettingBehavior, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.l1 = function12;
        this.j2 = replayToolbarVisibilitySettingBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS39S0200100_30) (LINE:67698688) kotlin.jvm.internal.ALambdaS39S0200100_30.$t int, block:B:2:0x0000 */
    public ALambdaS39S0200100_30(PreviewVisibilityServiceWidget previewVisibilityServiceWidget, PreviewVisibilityServiceWidget previewVisibilityServiceWidget2, Function0<Unit> function0, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = previewVisibilityServiceWidget;
        this.l0 = previewVisibilityServiceWidget2;
        this.j2 = function0;
    }
}
