package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C0C5U;
import X.C1944207cj;
import X.C309360Bxj;
import X.C455701jE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import Y.ACListenerS56S1200000_3;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.schema.model.MultiLinkBroadcastOrSwtSceneSchemaModel;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class MultiLinkBroadcastOrSwtSceneActionHandler implements IBaseSchemaHandler<MultiLinkBroadcastOrSwtSceneSchemaModel> {
    public static final C1944207cj Companion = new Object() { // from class: X.07cj
    };

    private final void updateSwitchSceneSource(String str) {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource(str);
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_switch_scene");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, MultiLinkBroadcastOrSwtSceneSchemaModel multiLinkBroadcastOrSwtSceneSchemaModel) {
        String sourceParams;
        if (context == null || multiLinkBroadcastOrSwtSceneSchemaModel == null || (sourceParams = multiLinkBroadcastOrSwtSceneSchemaModel.getSourceParams()) == null) {
            return false;
        }
        return handleSourceParams(context, sourceParams);
    }

    private final void handleGuestStartLive(Context context, String str) {
        Activity activityLIZLLL;
        if (context instanceof Activity) {
            activityLIZLLL = (Activity) context;
        } else {
            ActivityUtil.LIZ.getClass();
            activityLIZLLL = ActivityUtil.LIZLLL();
        }
        if (activityLIZLLL == null) {
            return;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(activityLIZLLL, 5);
        builder.LIZ.LJIIJ = false;
        builder.LJI(R.string.__res_0x7f119fca);
        builder.LJFF(R.string.__res_0x7f119fc9);
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.07ci
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZIZ(0, R.string.__res_0x7f11b127, new ACListenerS56S1200000_3(this, str, activityLIZLLL, 1));
        builder.LJII();
    }

    public final boolean handleMultiBroadcast(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://video_record?record_type=live&source_params=");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleMultiBroadcast ");
        sb2.append(uri);
        ALogger.i("MultiLinkBroadcastOrSwtSceneActionHandler", StringBuilderCache.release(sb2));
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            if (!(context instanceof Activity)) {
                ActivityUtil.LIZ.getClass();
                context = ActivityUtil.LIZLLL();
            }
            return iBaseLiveActionHandler.handle(context, uri);
        }
        return false;
    }

    private final boolean handleSourceParams(Context context, String str) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection<ILinkPlayerInfoBridge> onlineUserList;
        String idString;
        String idString2;
        String idString3;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        Collection<ILinkPlayerInfoBridge> onlineUserList2;
        String idString4;
        String idString5;
        String idString6;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        IUser currentUser2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor2;
        try {
            JSONObject jsonObject = JsonUtilsKt.toJsonObject(str);
            String strOptString = jsonObject.optString("live_scene");
            try {
                if (Intrinsics.areEqual(strOptString, "audio")) {
                    if (jsonObject.optInt(Scene.SCENE_SERVICE) != 5) {
                        return false;
                    }
                    int iOptInt = jsonObject.optInt("uilayout", 0);
                    if (iOptInt != 0 && iOptInt != 30 && iOptInt != 21 && iOptInt != 22 && iOptInt != 26 && iOptInt != 27) {
                        return false;
                    }
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor2 = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor2.getValue().booleanValue()) {
                        String strOptString2 = jsonObject.optString("enter_from_merge");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String strOptString3 = jsonObject.optString("enter_method");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        handleMultiVoiceChatSwitchScene(context, iOptInt, strOptString2, strOptString3);
                        return true;
                    }
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null && (linkUserInfoCenter2 = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList2 = linkUserInfoCenter2.getOnlineUserList()) != null && (!(onlineUserList2 instanceof Collection) || !onlineUserList2.isEmpty())) {
                        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList2) {
                            IBaseUser user = iLinkPlayerInfoBridge.getUser();
                            if (user != null && (idString4 = user.getIdString()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(idString4)) {
                                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                                if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && (currentUser2 = interfaceC1485280oe3User2.getCurrentUser()) != null) {
                                    idString5 = currentUser2.getIdString();
                                } else {
                                    idString5 = null;
                                }
                                IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
                                if (user2 != null) {
                                    idString6 = user2.getIdString();
                                } else {
                                    idString6 = null;
                                }
                                if (Intrinsics.areEqual(idString5, idString6)) {
                                    handleGuestStartLive(context, str);
                                    return true;
                                }
                            }
                        }
                    }
                    handleMultiBroadcast(context, str);
                    return true;
                }
                if (Intrinsics.areEqual(strOptString, UGCMonitor.TYPE_VIDEO)) {
                    int iOptInt2 = jsonObject.optInt(Scene.SCENE_SERVICE);
                    int iOptInt3 = jsonObject.optInt("uilayout", 0);
                    if (C455701jE.LIZ.getValue().contains(Integer.valueOf(iOptInt3))) {
                        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL2 != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                            String strOptString4 = jsonObject.optString("enter_from_merge");
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                            String strOptString5 = jsonObject.optString("enter_method");
                            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                            handleMultiVideoChatSwitchScene(context, iOptInt2, iOptInt3, strOptString4, strOptString5);
                            return true;
                        }
                        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService2 != null && (linkUserInfoCenter = iInteractService2.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null && (!(onlineUserList instanceof Collection) || !onlineUserList.isEmpty())) {
                            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 : onlineUserList) {
                                IBaseUser user3 = iLinkPlayerInfoBridge2.getUser();
                                if (user3 != null && (idString = user3.getIdString()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(idString)) {
                                    IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                                    if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                                        idString2 = currentUser.getIdString();
                                    } else {
                                        idString2 = null;
                                    }
                                    IBaseUser user4 = iLinkPlayerInfoBridge2.getUser();
                                    if (user4 != null) {
                                        idString3 = user4.getIdString();
                                    } else {
                                        idString3 = null;
                                    }
                                    if (Intrinsics.areEqual(idString2, idString3)) {
                                        handleGuestStartLive(context, str);
                                        return true;
                                    }
                                }
                            }
                        }
                        handleMultiBroadcast(context, str);
                        return true;
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f119fd0);
                }
                return false;
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.mul127", "hsop", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean handleMultiVoiceChatSwitchScene(android.content.Context r14, int r15, java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.MultiLinkBroadcastOrSwtSceneActionHandler.handleMultiVoiceChatSwitchScene(android.content.Context, int, java.lang.String, java.lang.String):boolean");
    }

    private final boolean handleMultiVideoChatSwitchScene(Context context, int i, int i2, String str, String str2) {
        IRoom value;
        int iIntValue;
        int currentScene;
        C0C5U pkServiceExternal;
        Integer numValueOf;
        Context contextLIZLLL = context;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && !value.isLiveTypeAudio()) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (numValueOf = Integer.valueOf(iInteractService.getCurrentUiLayout())) != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null) {
                currentScene = iInteractService2.getCurrentScene();
                if (currentScene == 1 || currentScene == 2 || currentScene == 7 || currentScene == 14 || currentScene == 17) {
                    ToastUtil.centerToast(R.string.__res_0x7f119fd0);
                }
            } else {
                currentScene = 0;
            }
            IMultiLinkServiceExternal iMultiLinkServiceExternal = (IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class);
            if (iMultiLinkServiceExternal != null && (pkServiceExternal = iMultiLinkServiceExternal.getPkServiceExternal()) != null && pkServiceExternal.isMatching()) {
                ToastUtil.centerToast(R.string.__res_0x7f119fe0);
            } else {
                if (iIntValue != 0) {
                    if (i2 == 0) {
                        ToastUtil.centerToast(R.string.__res_0x7f119fc3);
                    } else if (iIntValue == i2) {
                        ToastUtil.centerToast(R.string.__res_0x7f119fc2);
                    }
                }
                updateSwitchSceneSource(str2);
                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService3 == null) {
                    return true;
                }
                if (!(contextLIZLLL instanceof Activity)) {
                    ActivityUtil.LIZ.getClass();
                    contextLIZLLL = ActivityUtil.LIZLLL();
                }
                iInteractService3.switchSceneWithConfirmCheck(contextLIZLLL, currentScene, i, str, Integer.valueOf(i2), 8);
                return true;
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119fd4);
        }
        return false;
    }
}
