package kotlin.jvm.internal;

import X.C1817500xHt;
import android.app.Dialog;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.xr.business.helper.XRtcBackgroundIncomingNotificationHelper;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.sdk.XrtcSdkServiceImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS6S1301000_36 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS6S1301000_36 aLambdaS6S1301000_36) {
        final XrLiveHelper.ExitLiveScene exitLiveScene = (XrLiveHelper.ExitLiveScene) aLambdaS6S1301000_36.l3;
        final Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS6S1301000_36.l1;
        final String str = aLambdaS6S1301000_36.s0;
        final int i = aLambdaS6S1301000_36.i4;
        final Function0 function0 = (Function0) aLambdaS6S1301000_36.l2;
        return new Runnable() { // from class: X.0xMG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AbstractC1814990xDq abstractC1814990xDq;
                Dialog dialog;
                int i2;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exitWatchLiveForVoip timeout, scene=");
                sb.append(exitLiveScene);
                sb.append(", isWatchLiveScene=");
                Lazy lazy = RoomInfoUtils.LIZ;
                sb.append(RoomInfoUtils.LJ());
                xrRtcLogger.LJI("XrLiveHelper", StringBuilderCache.release(sb));
                XrLiveHelper xrLiveHelper = XrLiveHelper.LIZ;
                XrLiveHelper.LIZIZ = XrLiveHelper.ExitWatchLiveStats.IDLE;
                if (RoomInfoUtils.LJ()) {
                    int i3 = C1820200xMF.LIZ[exitLiveScene.ordinal()];
                    if (i3 != 1 && i3 != 2) {
                        if (i3 != 3) {
                            i2 = R.string.__res_0x7f11ba48;
                        } else {
                            i2 = R.string.__res_0x7f11ba4a;
                        }
                    } else {
                        i2 = R.string.__res_0x7f11ba49;
                    }
                    XrToast.LIZLLL(XrToast.a, null, i2, ToastType.TYPE_END, null, 9);
                }
                WeakReference<Dialog> weakReference = XrLiveHelper.LIZJ;
                if (weakReference != null && (dialog = weakReference.get()) != null) {
                    dialog.dismiss();
                }
                XrLiveHelper.LIZJ = null;
                booleanRef.element = true;
                XrLiveHelper xrLiveHelper2 = XrLiveHelper.LIZ;
                XrLiveHelper.LIZLLL(i, ((Number) XrLiveHelper.LJ.getValue()).longValue(), str, false);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.OCCUPIED.getValue()), "313", "end_live_failed", 3);
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ != null && (abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ) != null) {
                    abstractC1814990xDq.LIZIZ(c1814420xCv);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1301000_36 aLambdaS6S1301000_36) throws JSONException {
        IMLog.i("xr/background, showIncomingCallNotification use notify when launch activity failed");
        XRtcBackgroundIncomingNotificationHelper.LIZLLL(aLambdaS6S1301000_36.i4, (Notification) aLambdaS6S1301000_36.l2, (Context) aLambdaS6S1301000_36.l1, (Intent) aLambdaS6S1301000_36.l3, aLambdaS6S1301000_36.s0);
        String str = C1817500xHt.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "downgrade_nofify");
        C1817500xHt.LJJIIZI("xr_av_call_background_enter_full_screen", jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1301000_36 aLambdaS6S1301000_36) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = ((XrtcSdkServiceImpl) aLambdaS6S1301000_36.l3).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canceled startAvCall1v1 toUid=");
        sb.append((Long) aLambdaS6S1301000_36.l2);
        sb.append(", toSecUid=");
        sb.append(aLambdaS6S1301000_36.s0);
        sb.append(", realType=");
        sb.append((VoipType) aLambdaS6S1301000_36.l1);
        sb.append(", cameraOffStatus=");
        sb.append(aLambdaS6S1301000_36.i4);
        xrRtcLogger.LJI(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1301000_36(XrLiveHelper.ExitLiveScene exitLiveScene, XrLiveHelper.ExitLiveScene exitLiveScene2, Ref.BooleanRef booleanRef, String str, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = exitLiveScene;
        this.l1 = exitLiveScene2;
        this.s0 = booleanRef;
        this.i4 = str;
        this.l2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1301000_36(XrtcSdkServiceImpl xrtcSdkServiceImpl, Long l, String str, VoipType voipType, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l3 = xrtcSdkServiceImpl;
        this.l2 = l;
        this.s0 = str;
        this.l1 = voipType;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S1301000_36(int i, Notification notification, Context context, Intent intent, String str, int i2) {
        super(0);
        this.$t = i2;
        this.i4 = i;
        this.l2 = notification;
        this.l1 = context;
        this.l3 = intent;
        this.s0 = str;
    }
}
