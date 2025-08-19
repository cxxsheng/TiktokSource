package kotlin.jvm.internal;

import X.C1817100xHF;
import X.C1842350xvy;
import X.InterfaceC1817150xHK;
import Y.ACListenerS247S0200000_12;
import Y.ACListenerS554S0100000_30;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.VoipRoomInfo;
import com.bytedance.android.xr.group.room.VoipRoomInfoManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.TraceInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.location.utils.LocationPermissionUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.utils.ShareAction;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes31.dex */
public class ALambdaS367S0300000_36 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS367S0300000_36(VoipRoomInfoManager voipRoomInfoManager, C1817100xHF c1817100xHF, RoomUpdateReason roomUpdateReason, int i) {
        super(3);
        this.$t = i;
        this.l2 = voipRoomInfoManager;
        this.l0 = c1817100xHF;
        this.l1 = roomUpdateReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS367S0300000_36(ShareParams shareParams, ShareParams shareParams2, IMContact iMContact, Function2<? super Boolean, ? super Aweme, Unit> function2) {
        super(3);
        this.$t = function2;
        this.l1 = shareParams;
        this.l0 = shareParams2;
        this.l2 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS367S0300000_36(Callback callback, Callback<Boolean> callback2, Activity activity, Function0<Unit> function0) {
        super(3);
        this.$t = function0;
        this.l0 = callback;
        this.l1 = callback2;
        this.l2 = activity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS367S0300000_36 aLambdaS367S0300000_36, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List grantedList = (List) obj2;
        List deniedList = (List) obj3;
        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        if (zBooleanValue) {
            ((Callback) aLambdaS367S0300000_36.l0).run(Boolean.TRUE);
        } else {
            ((Callback) aLambdaS367S0300000_36.l0).run(Boolean.FALSE);
            LocationPermissionUtil locationPermissionUtil = LocationPermissionUtil.LIZ;
            Activity activity = (Activity) aLambdaS367S0300000_36.l1;
            final Function0 function0 = (Function0) aLambdaS367S0300000_36.l2;
            locationPermissionUtil.getClass();
            DmtDialog.Builder builder = new DmtDialog.Builder(activity);
            builder.setTitle(R.string.__res_0x7f11440d);
            builder.setMessage(R.string.__res_0x7f11440c);
            builder.setNegativeButton(R.string.__res_0x7f113bee, new ACListenerS554S0100000_30(function0, 81));
            builder.setPositiveButton(R.string.__res_0x7f113d60, new ACListenerS247S0200000_12(activity, function0, 6));
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0jkt
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            DmtDialog dmtDialogCreate = builder.create();
            Intrinsics.checkNotNull(dmtDialogCreate);
            Intrinsics.checkNotNullParameter(dmtDialogCreate, "<this>");
            dmtDialogCreate.showDefaultDialog();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS367S0300000_36 aLambdaS367S0300000_36, Object obj, Object obj2, Object obj3) {
        int size;
        SharePackage sharePackage = (SharePackage) obj;
        BaseContent baseContent = (BaseContent) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if (sharePackage != null) {
            Bundle extras = sharePackage.getExtras();
            List<IMContact> list = ((ShareParams) aLambdaS367S0300000_36.l1).b;
            boolean z = false;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            extras.putInt("chat_cnt", size);
            C1842350xvy c1842350xvy = new C1842350xvy();
            c1842350xvy.LIZJ = sharePackage;
            c1842350xvy.LIZLLL = baseContent;
            c1842350xvy.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf((IMContact) aLambdaS367S0300000_36.l0);
            if (iIntValue == 0) {
                z = true;
            }
            IImShareCallback iImShareCallback = ((ShareParams) aLambdaS367S0300000_36.l1).f;
            if (!z) {
                iImShareCallback = null;
            }
            c1842350xvy.LJFF = iImShareCallback;
            ShareAction.LIZLLL(c1842350xvy.LIZ(), (Function2) aLambdaS367S0300000_36.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS367S0300000_36 aLambdaS367S0300000_36, Object obj, Object obj2, Object obj3) {
        Long lValueOf;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        InterfaceC1817150xHK interfaceC1817150xHK = ((VoipRoomInfoManager) aLambdaS367S0300000_36.l2).LIZ;
        Call call = ((C1817100xHF) aLambdaS367S0300000_36.l0).LIZLLL;
        if (call != null) {
            lValueOf = Long.valueOf(call.getCall_id());
        } else {
            lValueOf = null;
        }
        XrRoomInfo xrRoomInfoLIZJ = interfaceC1817150xHK.LIZJ(String.valueOf(lValueOf));
        if (zBooleanValue2 && zBooleanValue && xrRoomInfoLIZJ == null) {
            C1817100xHF c1817100xHF = (C1817100xHF) aLambdaS367S0300000_36.l0;
            VoipInfoV2 voipInfoV2 = new VoipInfoV2(c1817100xHF.LIZLLL, c1817100xHF.LJ, null, null, null, null, null, null);
            ((VoipRoomInfoManager) aLambdaS367S0300000_36.l2).getClass();
            VoipRoomInfo voipRoomInfoLJIIIZ = VoipRoomInfoManager.LJIIIZ(voipInfoV2, VoipRoomInfoManager.LJIIJ(voipInfoV2), ((C1817100xHF) aLambdaS367S0300000_36.l0).LIZJ, (RoomUpdateReason) aLambdaS367S0300000_36.l1, false);
            VoipRoomInfoManager voipRoomInfoManager = (VoipRoomInfoManager) aLambdaS367S0300000_36.l2;
            TraceInfo traceInfo = ((C1817100xHF) aLambdaS367S0300000_36.l0).LIZJ;
            voipRoomInfoManager.getClass();
            VoipRoomInfoManager.LJ(traceInfo, "duration_inner_push_can_show_receive");
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJJIIZI(String.valueOf(((C1817100xHF) aLambdaS367S0300000_36.l0).LIZ), "im_cmd", null, null, null, null, null, null, ((C1817100xHF) aLambdaS367S0300000_36.l0).LIZJ, 2044);
            ((VoipRoomInfoManager) aLambdaS367S0300000_36.l2).LIZLLL(voipRoomInfoLJIIIZ, (RoomUpdateReason) aLambdaS367S0300000_36.l1);
        }
        return Unit.INSTANCE;
    }
}
