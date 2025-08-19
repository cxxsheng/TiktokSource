package com.bytedance.android.livesdk.schema;

import X.C04QC;
import X.C04R3;
import X.C04YG;
import X.C1295704vQ;
import X.C1452920nnr;
import X.C1461740o25;
import X.C14NT;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1748406mF;
import X.C1748506mG;
import X.C18452074l;
import X.C1873907Fm;
import X.C1HO5;
import X.C20675715oe;
import X.C2320471Fla;
import X.C2359291HGy;
import X.C2572909vw;
import X.C274780Aj3;
import X.C5790027l;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1430650nDw;
import X.InterfaceC1485280oe3;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.schema.LiveInRoomShareActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.ShareSchemaModel;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LiveInRoomShareActionHandler implements IBaseSchemaHandler<ShareSchemaModel> {
    public static final C1748506mG Companion = new Object() { // from class: X.06mG
    };
    public boolean isAnchor;
    public IUser mCurrentUser;
    public Room mRoom;

    public final IUser getMCurrentUser() {
        IUser iUser = this.mCurrentUser;
        if (iUser != null) {
            return iUser;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCurrentUser");
        return null;
    }

    public final Room getMRoom() {
        Room room = this.mRoom;
        if (room != null) {
            return room;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoom");
        return null;
    }

    private final String getRoomMemberCount() {
        String str;
        String strLJJIIJ;
        RoomStats stats = getMRoom().getStats();
        if (stats == null || (str = stats.userCountStr) == null || str.length() <= 0 || (strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11af41, str)) == null) {
            return "";
        }
        return strLJJIIJ;
    }

    public final void setMCurrentUser(IUser iUser) {
        Intrinsics.checkNotNullParameter(iUser, "<set-?>");
        this.mCurrentUser = iUser;
    }

    public final void setMRoom(Room room) {
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        this.mRoom = room;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_inroom_share");
        }
        return false;
    }

    public final void handleMiddleGroundShareMessage(ShareReportResult shareReportResult) {
        IMessageManager iMessageManagerLIZJ;
        if (shareReportResult != null && shareReportResult.getDeltaIntimacy() > 0 && (iMessageManagerLIZJ = C1461740o25.LIZJ(getMRoom().getId())) != null) {
            iMessageManagerLIZJ.insertMessage(C2572909vw.LJ(getMRoom().getId(), shareReportResult.getDisplayText(), (User) getMCurrentUser()), true);
        }
    }

    private final boolean isBroadcastAudio(boolean z, Room room) {
        LiveMode liveMode;
        if (room.isLiveTypeAudio()) {
            liveMode = LiveMode.AUDIO;
        } else {
            liveMode = LiveMode.VIDEO;
        }
        if (z && liveMode == LiveMode.AUDIO) {
            return true;
        }
        return false;
    }

    private final boolean isBroadcastVideo(boolean z, Room room) {
        LiveMode liveMode;
        if (room.isLiveTypeAudio()) {
            liveMode = LiveMode.AUDIO;
        } else {
            liveMode = LiveMode.VIDEO;
        }
        if (z && liveMode == LiveMode.VIDEO) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, ShareSchemaModel model) {
        ILiveRoomService iLiveRoomService;
        Room currentRoom;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        String userShareText;
        Boolean value;
        Intrinsics.checkNotNullParameter(model, "model");
        final Map<String, String> mapLIZ = C5790027l.LIZ(model.getUri());
        Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ != null && (iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class)) != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
            setMRoom(currentRoom);
            String ownerUserIdString = getMRoom().getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                setMCurrentUser(currentUser);
                String idString = getMCurrentUser().getIdString();
                boolean zCompareEqual = UserIdCompat.Companion.compareEqual(ownerUserIdString, idString);
                this.isAnchor = zCompareEqual;
                if (isBroadcastVideo(zCompareEqual, getMRoom()) || isBroadcastAudio(this.isAnchor, getMRoom())) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_share_click", Room.class);
                }
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("position", "schema"));
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (filter != null) {
                    mapHashMapOf.putAll(filter.getMap());
                }
                ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
                if (filter2 != null) {
                    mapHashMapOf.putAll(filter2.getMap());
                }
                C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(getMRoom());
                if (Intrinsics.areEqual(((HashMap) mapLIZ).get("enter_from"), "newbie_task")) {
                    if (NewBroadcastSharedConfig.LIZ()) {
                        BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        InterfaceC1430650nDw interfaceC1430650nDw = (InterfaceC1430650nDw) ScopeManager.LJFF(companion, InterfaceC1430650nDw.class);
                        if (interfaceC1430650nDw == null) {
                            return false;
                        }
                        interfaceC1430650nDw.markEnterSceneFromJsb(16);
                    } else {
                        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                        if (iBroadcastService == null) {
                            return false;
                        }
                        iBroadcastService.markEnterSceneFromJsb(16);
                    }
                }
                String roomMemberCount = getRoomMemberCount();
                if (roomMemberCount.length() > 0) {
                    c20675715oeBuildUponRoom.LJJIJIIJIL = roomMemberCount;
                }
                c20675715oeBuildUponRoom.LIZJ(idString);
                if (c20675715oeBuildUponRoom.LJIJJLI == null && C2359291HGy.LIZLLL().getFilter(Room.class) != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap() != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") != null) {
                    c20675715oeBuildUponRoom.LJIJJLI = C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id");
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, getMRoom().getRoomId(), 1);
                Intrinsics.checkNotNull(c20675715oeBuildUponRoom);
                C1452920nnr.LIZ(roomContextLIZLLL, c20675715oeBuildUponRoom);
                ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
                C1873907Fm c1873907Fm = new C1873907Fm(null);
                if (this.isAnchor) {
                    userShareText = getMRoom().getAnchorShareText();
                } else {
                    userShareText = getMRoom().getUserShareText();
                }
                c20675715oeBuildUponRoom.LJIIZILJ = userShareText;
                c20675715oeBuildUponRoom.LJIJJ = this.isAnchor;
                if (C04R3.LIZ[getMRoom().getStreamType().ordinal()] == 1) {
                    value = C1748406mF.LIZ.getValue();
                } else {
                    value = Boolean.TRUE;
                }
                Intrinsics.checkNotNull(value);
                c20675715oeBuildUponRoom.LJJIJIL = value.booleanValue();
                c20675715oeBuildUponRoom.LJJIIZ = mapHashMapOf;
                c20675715oeBuildUponRoom.LJIL = C18452074l.LIZIZ();
                try {
                    c20675715oeBuildUponRoom.LIZIZ().putString("inroom_share_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapLIZ)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.sc.liv325", "h", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("LiveInRoomShareActionHandler", e);
                }
                c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
                c1873907Fm.LIZIZ = activityLIZ;
                iLiveShareService.share(c1873907Fm.LIZ(), "LiveInRoomShareActionHandler", LiveShareType.SHARE_DIALOG, new C14NT() { // from class: X.06mD
                    @Override // X.C14NT
                    public final void LIZ(Throwable th) {
                    }

                    @Override // X.C14NT
                    public final boolean LIZJ(ShareParams shareParams) {
                        String secUid;
                        if (LiveFlavorUtils.isDouyin && !TextUtils.isEmpty(C1956907em.LIZ.getValue())) {
                            User owner = this.LIZ.getMRoom().getOwner();
                            if (owner != null) {
                                secUid = owner.getSecUid();
                            } else {
                                secUid = null;
                            }
                            C1954907eS c1954907eS = new C1954907eS(secUid, this.LIZ.getMRoom().getId(), this.LIZ.getMCurrentUser().getSecUid());
                            IReportService iReportService = (IReportService) ServiceManager.getService(IReportService.class);
                            if (iReportService != null) {
                                iReportService.reportWithReportAnchorEvent(ReportConstant$BusinessSource.ShareAction, c1954907eS, this.LIZ.getMRoom());
                                return true;
                            }
                            return true;
                        }
                        return false;
                    }

                    @Override // X.C14NT
                    public final void onSuccess(String str, String str2) throws JSONException {
                        this.LIZ.logLiveShare(mapLIZ, str, str2);
                        if (this.LIZ.getMRoom() != null) {
                            LiveInRoomShareActionHandler liveInRoomShareActionHandler = this.LIZ;
                            liveInRoomShareActionHandler.reportShare(liveInRoomShareActionHandler.getMRoom().getId(), str, 1, this.LIZ.getMRoom().getLabels());
                        }
                    }
                });
                return true;
            }
        }
        return false;
    }

    public final void logLiveShare(Map<String, String> map, String str, String str2) throws JSONException {
        String str3;
        String str4;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_platform", str), TuplesKt.to("is_pyramid_sale", "0"), TuplesKt.to("type", str2), TuplesKt.to("share_type", str2));
        try {
            if (map == null || (str3 = map.get("track_info")) == null) {
                str3 = "";
            }
            JSONObject jSONObject = new JSONObject(str3);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    str4 = (String) obj;
                } else {
                    str4 = null;
                }
                mapMutableMapOf.put(next, str4);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.liv325", "llivsh", "java/lang/Exception", ProfileManager.VERSION);
        }
        C2359291HGy.LIZLLL().sendLog("share", mapMutableMapOf, new C274780Aj3(), Room.class);
    }

    public final void reportShare(long j, String str, int i, String str2) {
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull("target_id", String.valueOf(C1HO5.LIZ(str)));
        generateApiMap.putIfNotNull("share_type", String.valueOf(i));
        generateApiMap.putIfNotNull("common_label_list", String.valueOf(str2));
        HashMap<String, String> map = generateApiMap.getMap();
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<ShareReportResult>> observableSendShare = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).sendShare(j, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableSendShare.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 846), 549), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(512), 549));
        if (!this.isAnchor) {
            return;
        }
        LivePluginSPIManager.LJFF.getClass();
        C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IBroadcastService.class);
        c2320471Fla.LJ(new C04QC<IBroadcastService>() { // from class: X.0795
            @Override // X.C04QC
            public final void onSuccess(IBroadcastService iBroadcastService, String track) {
                IBroadcastService s = iBroadcastService;
                Intrinsics.checkNotNullParameter(s, "s");
                Intrinsics.checkNotNullParameter(track, "track");
                s.justReportRoomEvent(9, 0L, 16, "");
                if (s.shouldShowGuidePromptBubble(16)) {
                    IconBubbleCommand.Companion companion = IconBubbleCommand.LJIILJJIL;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a6dc);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    companion.getClass();
                    IconBubbleCommand iconBubbleCommandLIZ = IconBubbleCommand.Companion.LIZ(strLJJIII);
                    HashMap map2 = new HashMap();
                    map2.put("from", "new_task");
                    map2.put("button", "BROADCAST_SHARE");
                    iconBubbleCommandLIZ.LJIIIIZZ = map2;
                    C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, iconBubbleCommandLIZ);
                    s.markPopupShown(16);
                }
            }
        });
        c2320471Fla.LIZ.LIZ();
        c2320471Fla.LJI();
        c2320471Fla.requireByUser("LiveInRoomShareActionHandler");
    }
}
