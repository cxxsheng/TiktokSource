package com.bytedance.android.livesdk.schema;

import X.C1408630meQ;
import X.C1486070ofK;
import X.C14ON;
import X.C1IE6;
import X.C2359291HGy;
import X.C278470Ap0;
import X.C278530Ap6;
import X.C285720B1r;
import X.C289910BHu;
import X.C918490Zts;
import X.C941030aUE;
import Y.AConsumerS150S0300000_52;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.microom.api.MicRoomApi;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IRoomActionHandler;
import com.bytedance.android.livesdk.schema.model.OfficialRoomSchemaModel;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;

/* loaded from: classes49.dex */
public class OfficialChannelRoomActionHandler implements IRoomActionHandler<OfficialRoomSchemaModel> {
    public boolean isNewFeedStyle;

    private boolean shouldConfirmAndNeverAlert() {
        if (C278530Ap6.LIZ.getValue().LIZ() && !this.isNewFeedStyle) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        this.isNewFeedStyle = uri.getBooleanQueryParameter("data_live_new_feed_style", false);
        return TextUtils.equals("webcast_official_channel_live", uri.getHost());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handle$1(Context context, Throwable th) {
        showHostAppToast(context, ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context().getString(R.string.__res_0x7f11a31c), 1);
    }

    private void toastClickLog(C1IE6 c1ie6, boolean z) {
        String str;
        if (c1ie6.LJ == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("toast_type", c1ie6.LJ);
        if (z) {
            str = "cancel";
        } else {
            str = "yes_never";
        }
        map.put("choose_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_toast_click", map, Room.class);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(final Context context, OfficialRoomSchemaModel officialRoomSchemaModel) {
        String userId = officialRoomSchemaModel.getUserId();
        if (TextUtils.isEmpty(userId)) {
            return false;
        }
        ((MicRoomApi) LiveClient.get().getService(MicRoomApi.class)).getCurrentOfficialRoomInfo(C918490Zts.LJFF(userId)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS150S0300000_52(officialRoomSchemaModel, this, context, 1), new Consumer() { // from class: X.1IE7
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.a.lambda$handle$1(context, (Throwable) obj);
            }
        });
        return true;
    }

    private void jumpToOtherRoom(Room room, C1IE6 c1ie6) {
        C285720B1r c285720B1r = new C285720B1r(c1ie6.LIZ);
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", c1ie6.LJFF);
        bundle.putString("source", c1ie6.LJII);
        bundle.putString("enter_from_merge", c1ie6.LJI);
        bundle.putString("enter_method", c1ie6.LJIIIIZZ);
        bundle.putBoolean("live.intent.extra.OPEN_FOLLOW_GUIDE", c1ie6.LJIILLIIL);
        bundle.putBoolean("live.intent.extra.OPEN_FANS_CLUB_GUIDE", c1ie6.LJIIZILJ);
        bundle.putString("live.intent.extra.FANS_CLUB_GUIDE_MSG", c1ie6.LJIJJ);
        bundle.putString("live.intent.extra.FANS_CLUB_GUIDE_SOURCE", c1ie6.LJIJJLI);
        if (C1408630meQ.LIZ.getValue().booleanValue()) {
            bundle.putString("anchor_id", c1ie6.LJJIIZI);
        } else {
            bundle.putLong("anchor_id", c1ie6.LJJII);
        }
        bundle.putString("top_message_type", c1ie6.LJJIJ);
        bundle.putString(PushMessageHelper.MESSAGE_TYPE, c1ie6.LJIIIZ);
        bundle.putLong("live.intent.extra.FROM_ROOM_ID", room.getId());
        bundle.putInt("orientation", c1ie6.LJJIIJZLJL);
        if (!StringUtils.isEmpty(c1ie6.LJIIJ)) {
            bundle.putString("gift_id", c1ie6.LJIIJ);
        }
        Bundle bundle2 = c1ie6.LJIL;
        if (bundle2 != null) {
            if (bundle2.containsKey("from_lable")) {
                bundle.putString("from_lable", c1ie6.LJIL.getString("from_lable"));
            }
            if (c1ie6.LJIL.containsKey("previous_enter_method")) {
                bundle.putString("previous_enter_method", c1ie6.LJIL.getString("previous_enter_method"));
            }
            if (c1ie6.LJIL.containsKey("previous_enter_from_merge")) {
                bundle.putString("previous_enter_from_merge", c1ie6.LJIL.getString("previous_enter_from_merge"));
            }
        }
        if (!TextUtils.isEmpty(c1ie6.LJJIJIIJIL)) {
            bundle.putString("pop_type", c1ie6.LJJIJIIJIL);
        }
        c285720B1r.LIZLLL = bundle;
        c285720B1r.LIZIZ = c1ie6.LJ;
        bundle.putBoolean("live.intent.extra.OPEN_PICK_PROFILE_PANEL", c1ie6.LJJIJIL);
        bundle.putBoolean("live.intent.extra.OPEN_PICK_TOP", c1ie6.LJJIJL);
        String str = c1ie6.LJJJJI;
        if (str != null) {
            bundle.putString("enable_feed_drawer", str);
        }
        if ("true".equals(c1ie6.LJJIIZ)) {
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherOfficialChannelRoomActionHBack2";
            RxBus.LIZJ().LIZ(new C278470Ap0(c285720B1r));
        } else {
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherOfficialChannelRoomActionH2";
            RxBus.LIZJ().LIZ(c285720B1r);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0280  */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IRoomActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleEnterRoom(android.content.Context r36, X.C1IE6 r37) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.OfficialChannelRoomActionHandler.handleEnterRoom(android.content.Context, X.1IE6):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEnterRoom$5(C1IE6 c1ie6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        toastClickLog(c1ie6, true);
    }

    private void showHostAppToast(Context context, String str, int i) {
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJFF().centerToast(context, str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void lambda$handle$0(Context context, OfficialRoomSchemaModel officialRoomSchemaModel, C941030aUE c941030aUE) {
        T t2;
        HashMap map;
        if (c941030aUE != null && (t2 = c941030aUE.data) != 0 && ((C14ON) t2).LIZ != 0) {
            long j = ((C14ON) t2).LIZ;
            if (LiveFlavorUtils.isDouyin && officialRoomSchemaModel.getCreativeId() != null && officialRoomSchemaModel.getLogExtra() != null) {
                map = new HashMap();
                map.put("value", officialRoomSchemaModel.getCreativeId());
                map.put("log_extra", officialRoomSchemaModel.getLogExtra());
            } else {
                map = null;
            }
            C1IE6 c1ie6 = new C1IE6();
            c1ie6.LIZ = j;
            c1ie6.LJ = officialRoomSchemaModel.getEnterLiveSource();
            c1ie6.LJFF = officialRoomSchemaModel.getEnterFromV3();
            c1ie6.LJIIIIZZ = officialRoomSchemaModel.getEnterMethod();
            c1ie6.LJI = officialRoomSchemaModel.getEnterFromMerge();
            c1ie6.LJII = officialRoomSchemaModel.getEnterFromModule();
            c1ie6.LJIIIZ = officialRoomSchemaModel.getMsgType();
            c1ie6.LJIIJ = officialRoomSchemaModel.getGiftId();
            c1ie6.LJIIL = officialRoomSchemaModel.getTip();
            c1ie6.LJJIZ = officialRoomSchemaModel.getVideoId();
            c1ie6.LJIILIIL = officialRoomSchemaModel.getTipI18n();
            c1ie6.LJJJIL = map;
            handleEnterRoom(context, c1ie6);
            return;
        }
        showHostAppToast(context, ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context().getString(R.string.__res_0x7f11a31c), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleEnterRoom$4(Room room, C1IE6 c1ie6, DialogInterface dialogInterface, int i) {
        jumpToOtherRoom(room, c1ie6.LIZ, c1ie6.LJI, c1ie6.LJIIIIZZ, c1ie6.LJFF, c1ie6.LJII, c1ie6.LJIIIZ, c1ie6.LJIIJ, c1ie6.LJ, c1ie6.LJJIIJZLJL, c1ie6.LJJIIZ, c1ie6.LJJII, c1ie6.LJJIIZI, c1ie6.LJJIJ, c1ie6.LJJIJIIJIL);
        if (shouldConfirmAndNeverAlert()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.SHOW_ENTER_OTHER_LIVE_ROOM_DIALOG;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        dialogInterface.dismiss();
        toastClickLog(c1ie6, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleEnterRoom$6(Room room, C1IE6 c1ie6, DialogInterface dialogInterface, int i) {
        jumpToOtherRoom(room, c1ie6.LIZ, c1ie6.LJI, c1ie6.LJIIIIZZ, c1ie6.LJFF, c1ie6.LJII, c1ie6.LJIIIZ, c1ie6.LJIIJ, c1ie6.LJ, c1ie6.LJJIIJZLJL, c1ie6.LJJIIZ, c1ie6.LJJII, c1ie6.LJJIIZI, c1ie6.LJJIJ, c1ie6.LJJIJIIJIL);
        if (shouldConfirmAndNeverAlert()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.SHOW_ENTER_OTHER_LIVE_ROOM_DIALOG;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.SHOW_ENTER_OTHER_LIVE_ROOM_DIALOG;
        Boolean bool2 = Boolean.FALSE;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool2);
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEnterRoom$7(Room room, C1IE6 c1ie6, DialogInterface dialogInterface, int i) {
        jumpToOtherRoom(room, c1ie6.LIZ, c1ie6.LJI, c1ie6.LJIIIIZZ, c1ie6.LJFF, c1ie6.LJII, c1ie6.LJIIIZ, c1ie6.LJIIJ, c1ie6.LJ, c1ie6.LJJIIJZLJL, c1ie6.LJJIIZ, c1ie6.LJJII, c1ie6.LJJIIZI, c1ie6.LJJIJ, c1ie6.LJJIJIIJIL);
        dialogInterface.dismiss();
    }

    private void jumpToOtherRoom(Room room, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, long j2, String str9, String str10, String str11) {
        C285720B1r c285720B1r = new C285720B1r(j);
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", str3);
        bundle.putString("source", str4);
        bundle.putString("enter_from_merge", str);
        bundle.putString("enter_method", str2);
        if (C1408630meQ.LIZ.getValue().booleanValue()) {
            bundle.putString("anchor_id", str9);
        } else {
            bundle.putLong("anchor_id", j2);
        }
        bundle.putString("top_message_type", str10);
        if (!TextUtils.isEmpty(str11)) {
            bundle.putString("pop_type", str11);
        }
        bundle.putString(PushMessageHelper.MESSAGE_TYPE, str5);
        bundle.putLong("live.intent.extra.FROM_ROOM_ID", room.getId());
        bundle.putInt("orientation", i);
        if (!StringUtils.isEmpty(str6)) {
            bundle.putString("gift_id", str6);
        }
        c285720B1r.LIZLLL = bundle;
        c285720B1r.LIZIZ = str7;
        if ("true".equals(str8)) {
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherOfficialChannelRoomActionHBack";
            RxBus.LIZJ().LIZ(new C278470Ap0(c285720B1r));
        } else {
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherOfficialChannelRoomActionH";
            RxBus.LIZJ().LIZ(c285720B1r);
        }
    }
}
