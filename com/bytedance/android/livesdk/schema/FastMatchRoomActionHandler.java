package com.bytedance.android.livesdk.schema;

import X.C0B0C;
import X.C0C7H;
import X.C1486070ofK;
import X.C1713006gX;
import X.C1IE6;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS228S0300000_5;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class FastMatchRoomActionHandler implements IBaseSchemaHandler<C0B0C> {
    public Disposable mDisposable;

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        String path;
        String path2 = null;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (TextUtils.equals("webcast_fast_match", host)) {
            if (uri != null) {
                path = uri.getPath();
            } else {
                path = null;
            }
            if (!TextUtils.equals("/", path)) {
                if (uri != null) {
                    path2 = uri.getPath();
                }
                if (TextUtils.equals("", path2)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, C0B0C c0b0c) {
        int iIntValue;
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            ToastUtil.systemToast(context, R.string.__res_0x7f11963f);
            return true;
        }
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null && iHostContext.isNeedProtectUnderage()) {
            ToastUtil.systemToast(context, R.string.__res_0x7f119641);
            return true;
        }
        if (c0b0c != null) {
            String roomId = c0b0c.getRoomId();
            Integer numLIZ = c0b0c.LIZ();
            if (numLIZ != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 0;
            }
            Uri uri = c0b0c.getUri();
            if (uri != null) {
                if (roomId != null && !StringsKt__StringsKt.isBlank(roomId) && !Intrinsics.areEqual(roomId, "0")) {
                    handleEnterRoom(context, Long.parseLong(roomId), uri, null);
                } else {
                    C1713006gX.LIZLLL().getClass();
                    this.mDisposable = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).roomFastMatch(iIntValue).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS228S0300000_5(this, context, uri, 7), 408), new AConsumerS94S0100000_6((Function1) new ALambdaS478S0200000_5(context, this, 45), 408));
                    return true;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleEnterRoom(Context context, long j, Uri uri, MicPosTagInfo micPosTagInfo) {
        String idStr;
        Bundle bundle;
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        Bundle bundle2 = new Bundle();
        C1IE6 c1ie6 = new C1IE6();
        Bundle bundle3 = new Bundle();
        c1ie6.LJJIIJ = bundle3;
        String queryParameter = uri.getQueryParameter("enter_from_v3");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        bundle3.putString("enter_from", queryParameter);
        Bundle bundle4 = c1ie6.LJJIIJ;
        if (bundle4 != null) {
            String queryParameter2 = uri.getQueryParameter("enter_from_merge");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            bundle4.putString("enter_from_merge", queryParameter2);
        }
        Bundle bundle5 = c1ie6.LJJIIJ;
        if (bundle5 != null) {
            String queryParameter3 = uri.getQueryParameter("enter_method");
            if (queryParameter3 != null) {
                str = queryParameter3;
            }
            bundle5.putString("enter_method", str);
        }
        if (micPosTagInfo != null && (bundle = c1ie6.LJJIIJ) != null) {
            bundle.putSerializable("link_mic_host_info", micPosTagInfo);
        }
        ArgumentsBuilder.buildCustomizeAudioRoomArgs(currentRoom, bundle2);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", c1ie6.LJJIIJ);
        if (currentRoom == null) {
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().startLive(context, j, bundle2);
            return;
        }
        if (currentRoom.getOwner() != null) {
            User owner = currentRoom.getOwner();
            if (owner != null) {
                idStr = owner.getIdStr();
            } else {
                idStr = null;
            }
            if (Intrinsics.areEqual(idStr, ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr())) {
                if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                    return;
                }
                LiveDialog.Builder builder = new LiveDialog.Builder(context, 0);
                builder.LIZ.LJIIJ = false;
                builder.LJFF(R.string.__res_0x7f11a4a1);
                builder.LIZIZ(0, R.string.__res_0x7f11a4a4, new DialogInterface.OnClickListener() { // from class: X.0B0D
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.LJII();
                return;
            }
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && 2 == num.intValue()) {
            LiveDialog.Builder builder2 = new LiveDialog.Builder(context, 0);
            builder2.LIZ.LJIIJ = false;
            builder2.LJFF(R.string.__res_0x7f11a4a5);
            builder2.LIZIZ(0, R.string.__res_0x7f11a4a4, new DialogInterface.OnClickListener() { // from class: X.0B0E
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder2.LJII();
            return;
        }
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().startLive(context, j, bundle2);
    }
}
