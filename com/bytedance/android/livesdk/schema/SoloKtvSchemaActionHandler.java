package com.bytedance.android.livesdk.schema;

import X.C04YG;
import X.C1621630sBy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.soloktv.ISoloKtvService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.SoloKtvSchemaModel;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class SoloKtvSchemaActionHandler implements IBaseSchemaHandler<SoloKtvSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_enter_solo_ktv");
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, SoloKtvSchemaModel soloKtvSchemaModel) {
        boolean zIsLogin;
        String source;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        if (context == null) {
            return false;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null) {
            zIsLogin = interfaceC1485280oe3User2.isLogin();
        } else {
            zIsLogin = false;
        }
        if (!zIsLogin) {
            IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null) {
                ActivityUtil.LIZ.getClass();
                interfaceC1485280oe3User.login(ActivityUtil.LIZLLL(), MiddlewareLoginParams.builder().build());
            }
            return true;
        }
        Long songId = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11af83));
            return true;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (soloKtvSchemaModel != null) {
            try {
                String sourceParams = soloKtvSchemaModel.getSourceParams();
                if (sourceParams != null && (!TextUtils.isEmpty(sourceParams))) {
                    JSONObject jSONObject = new JSONObject(sourceParams);
                    String strOptString = jSONObject.optString("first_level_tab_ser", "");
                    if ((!TextUtils.isEmpty(strOptString)) && strOptString != null) {
                        linkedHashMap.put("first_level_tab_ser", strOptString);
                    }
                    String strOptString2 = jSONObject.optString("ktv_order_label_name", "");
                    if ((!TextUtils.isEmpty(strOptString2)) && strOptString2 != null) {
                        linkedHashMap.put("tab_name", strOptString2);
                    }
                    String strOptString3 = jSONObject.optString("inplace_song_collection_id", "");
                    if ((!TextUtils.isEmpty(strOptString3)) && strOptString3 != null) {
                        linkedHashMap.put("inplace_song_collection_id", strOptString3);
                    }
                    String strOptString4 = jSONObject.optString("jump_music_id", "");
                    if ((!TextUtils.isEmpty(strOptString4)) && strOptString4 != null) {
                        linkedHashMap.put("jump_music_id", strOptString4);
                    }
                    String strOptString5 = jSONObject.optString("live_type", "");
                    if ((!TextUtils.isEmpty(strOptString5)) && strOptString5 != null) {
                        linkedHashMap.put("live_type", strOptString5);
                    }
                    String strOptString6 = jSONObject.optString("function_type", "");
                    if ((!TextUtils.isEmpty(strOptString6)) && strOptString6 != null) {
                        linkedHashMap.put("function_type", strOptString6);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.sol8", "h", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ISoloKtvService iSoloKtvService = (ISoloKtvService) ServiceManager.getService(ISoloKtvService.class);
        if (iSoloKtvService != null) {
            if (soloKtvSchemaModel != null) {
                source = soloKtvSchemaModel.getSource();
                songId = soloKtvSchemaModel.getSongId();
            } else {
                source = null;
            }
            iSoloKtvService.enterSoloKtvMainActivity(context, source, songId, linkedHashMap);
        }
        return true;
    }
}
