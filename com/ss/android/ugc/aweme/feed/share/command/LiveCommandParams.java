package com.ss.android.ugc.aweme.feed.share.command;

import X.C1027220cjF;
import X.C1094460eTh;
import X.C1440650nU4;
import X.C14NT;
import X.C20652115kq;
import X.C20655115lK;
import X.C20662215mT;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LiveCommandParams extends ShareCommandParams {
    public static final LiveCommandParams INSTANCE = new LiveCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final String LJIIJJI(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        String shareConfigId;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (sharePackage instanceof LiveSharePackage) {
            liveSharePackage = (LiveSharePackage) sharePackage;
        } else {
            liveSharePackage = null;
        }
        if (liveSharePackage == null || (shareConfigId = liveSharePackage.a.getShareConfigId()) == null) {
            return "";
        }
        return shareConfigId;
    }

    public final HashMap<String, String> LJIJI(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            HashMap<String, String> activityInfo = liveSharePackage.a.getActivityInfo();
            if (activityInfo == null) {
                return new HashMap<>();
            }
            return activityInfo;
        }
        return new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final Command LJIIL(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        Bundle extras;
        String string;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof LiveSharePackage) || (liveSharePackage = (LiveSharePackage) sharePackage) == null || (extras = liveSharePackage.a.getExtras()) == null || (string = extras.getString("downgrade_share_info")) == null) {
            return null;
        }
        return C20652115kq.LIZ(string).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final HashMap<String, String> LJIILJJIL(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            HashMap<String, String> extraParams = liveSharePackage.a.getExtraParams();
            if (extraParams == null) {
                return new HashMap<>();
            }
            return extraParams;
        }
        return new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommandShareParams commandShareParamsLIZ = C20655115lK.LIZ(sharePackage);
        if (commandShareParamsLIZ != null) {
            ArrayList<String> objectNames = commandShareParamsLIZ.getObjectNames();
            if (objectNames == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return objectNames;
        }
        String string = sharePackage.getExtras().getString("author_name");
        if (string == null) {
            string = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(string);
    }

    public final String LJIJJLI(SharePackage sharePackage) {
        CommandShareParams commandShareParamsLIZ = C20655115lK.LIZ(sharePackage);
        if (commandShareParamsLIZ != null) {
            String objectId = commandShareParamsLIZ.getObjectId();
            if (objectId == null) {
                return "";
            }
            return objectId;
        }
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        return String.valueOf(((LiveSharePackage) sharePackage).a.getRoomId());
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final boolean LJIILLIIL(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        Bundle extras;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (sharePackage instanceof LiveSharePackage) {
            liveSharePackage = (LiveSharePackage) sharePackage;
        } else {
            liveSharePackage = null;
        }
        if (liveSharePackage == null) {
            return false;
        }
        boolean z = sharePackage.getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue());
        if (!ABManager.getInstance().getBooleanValue(true, "sjb_match_live_room_qr_downgrade", 31744, false) || z || (extras = liveSharePackage.a.getExtras()) == null) {
            return false;
        }
        return extras.getBoolean("is_match_room", false);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        String strLJ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = null;
        try {
            if (C20655115lK.LIZ(sharePackage) != null) {
                CommandShareParams commandShareParamsLIZ = C20655115lK.LIZ(sharePackage);
                if (commandShareParamsLIZ != null) {
                    string = commandShareParamsLIZ.getShareScene();
                }
            } else {
                Bundle extras = sharePackage.getExtras();
                if (extras != null) {
                    string = extras.getString("share_scene");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.com9.liv559", "gshscefpac", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (string != null && string.length() != 0) {
            return new CommandMessageV2(LJIJJLI(sharePackage), LJIJI(sharePackage), string);
        }
        CommandShareParams commandShareParamsLIZ2 = C20655115lK.LIZ(sharePackage);
        if (commandShareParamsLIZ2 == null || (strLJ = commandShareParamsLIZ2.getShareUrl()) == null || strLJ.length() <= 0) {
            Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
            ShareParams shareParams = ((LiveSharePackage) sharePackage).a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://live?roomId=");
            sb.append(shareParams.getRoomId());
            sb.append("&user_id=");
            sb.append(shareParams.getOwnerId());
            sb.append("&liveId=");
            sb.append(shareParams.getRoomId());
            sb.append("&from=share&style=share&enter_method=click_share");
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject = new JSONObject(LJIJJ(sharePackage));
            C1440650nU4 c1440650nU4 = new C1440650nU4(strRelease);
            LiveCommandParams liveCommandParams = INSTANCE;
            Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType());
            liveCommandParams.getClass();
            C1094460eTh.LIZ(c1440650nU4, mapLIZ);
            c1440650nU4.LIZLLL("extra_params", String.valueOf(jSONObject));
            strLJ = c1440650nU4.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        }
        return new CommandMessageV1(LJIJJLI(sharePackage), LJIJI(sharePackage), strLJ);
    }

    public static Map LJIJJ(SharePackage sharePackage) {
        ShareParams shareParams;
        String requestId;
        String string;
        String str;
        String str2;
        String str3;
        String lifeExtraInfo;
        Boolean boolValueOf;
        Bundle extras;
        String string2;
        Serializable serializable;
        String str4;
        UrlModel urlModel;
        List<String> urlList;
        Bundle extras2;
        Bundle extras3;
        Bundle extras4;
        Bundle extras5;
        HashMap<String, String> extraParams;
        HashMap<String, String> extraParams2;
        HashMap<String, String> extraParams3;
        LiveSharePackage liveSharePackage;
        Object obj = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            shareParams = liveSharePackage.a;
        } else {
            shareParams = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (shareParams != null) {
            requestId = shareParams.getRequestId();
        } else {
            requestId = null;
        }
        linkedHashMap.put("from_request_id", requestId);
        if (shareParams != null) {
            string = Long.valueOf(shareParams.getInviteId()).toString();
        } else {
            string = null;
        }
        linkedHashMap.put("im_channel_invite_id", string);
        if (shareParams != null && (extraParams3 = shareParams.getExtraParams()) != null) {
            str = extraParams3.get("camera_id");
        } else {
            str = null;
        }
        linkedHashMap.put("camera_id", str);
        if (shareParams != null && (extraParams2 = shareParams.getExtraParams()) != null) {
            str2 = extraParams2.get("match_id");
        } else {
            str2 = null;
        }
        linkedHashMap.put("match_id", str2);
        if (shareParams != null && (extraParams = shareParams.getExtraParams()) != null) {
            str3 = extraParams.get("camera_type");
        } else {
            str3 = null;
        }
        linkedHashMap.put("camera_type", str3);
        if (sharePackage == null || (extras5 = sharePackage.getExtras()) == null || (lifeExtraInfo = extras5.getString("life_extra_info")) == null) {
            if (shareParams != null) {
                lifeExtraInfo = shareParams.getLifeExtraInfo();
            } else {
                lifeExtraInfo = null;
            }
        }
        linkedHashMap.put("life_extra_info", lifeExtraInfo);
        if (sharePackage != null && (extras4 = sharePackage.getExtras()) != null) {
            boolValueOf = Boolean.valueOf(extras4.getBoolean("is_multi_camera"));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && boolValueOf != null) {
            linkedHashMap.put("is_multi_camera", String.valueOf(boolValueOf.booleanValue()));
            if (sharePackage != null && (extras3 = sharePackage.getExtras()) != null) {
                string2 = extras3.getString("room_title");
            } else {
                string2 = null;
            }
            linkedHashMap.put("room_title", string2);
            if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
                serializable = extras2.getSerializable("video_cover");
            } else {
                serializable = null;
            }
            if (!(serializable instanceof UrlModel) || (urlModel = (UrlModel) serializable) == null || (urlList = urlModel.getUrlList()) == null || (str4 = urlList.get(0)) == null) {
                str4 = null;
            }
            linkedHashMap.put("cover_url", str4);
        }
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            obj = extras.get("life_reflux_info");
        }
        if ((obj instanceof String) && obj != null) {
            linkedHashMap.put("life_reflux_info", obj);
        }
        return linkedHashMap;
    }

    @Override // X.C1094460eTh
    public final void LJFF(SharePackage sharePackage, C20662215mT c20662215mT) {
        C14NT c14nt;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Object obj = null;
        if (c20662215mT != null) {
            obj = c20662215mT.LIZ;
        }
        if ((obj instanceof C14NT) && (c14nt = (C14NT) obj) != null) {
            c14nt.LIZ(new Throwable());
        }
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            String str = "";
            String string = sharePackage.getExtras().getString("click_button", "");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(liveSharePackage.a.getRoomId()));
            eventMapBuilderNewBuilder.appendParam("platform", string);
            String userIdStr = liveSharePackage.a.getUserIdStr();
            if (userIdStr != null) {
                str = userIdStr;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam("share_type", "token");
            eventMapBuilderNewBuilder.appendParam("panel_type", "one_level");
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveSharePackage.a.getLogExtraParams());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.LiveCommandParams", "com.ss.android.ugc.aweme.feed.share.command.LiveCommandParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final String LJIILIIL(SharePackage sharePackage, String str) throws JSONException {
        JSONObject jSONObject;
        String string;
        String ownerId;
        LiveSharePackage liveSharePackage;
        ShareParams shareParams;
        LiveSharePackage liveSharePackage2;
        ShareParams shareParams2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String strLJIILIIL = super.LJIILIIL(sharePackage, str);
        if (!TextUtils.isEmpty(strLJIILIIL)) {
            if (strLJIILIIL == null) {
                strLJIILIIL = "";
            }
            jSONObject = new JSONObject(strLJIILIIL);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put("extra_params", Uri.encode(FormatExtensionKtKt.toJSONString(LJIJJ(sharePackage))));
        jSONObject.put("share_platform", str);
        jSONObject.put("camera_title", sharePackage.getExtras().getString("room_title"));
        boolean z = sharePackage instanceof LiveSharePackage;
        String jSONString = null;
        if (z && (liveSharePackage2 = (LiveSharePackage) sharePackage) != null && (shareParams2 = liveSharePackage2.a) != null) {
            string = Long.valueOf(shareParams2.getRoomId()).toString();
        } else {
            string = null;
        }
        jSONObject.put("room_id", string);
        if (!z || (liveSharePackage = (LiveSharePackage) sharePackage) == null || (shareParams = liveSharePackage.a) == null || (ownerId = shareParams.getOwnerId()) == null) {
            ownerId = null;
        }
        jSONObject.put("user_id", ownerId);
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType());
        if (mapLIZ != null) {
            jSONString = FormatExtensionKtKt.toJSONString(mapLIZ);
        }
        jSONObject.put("ecom_share_track_params", Uri.encode(jSONString));
        Object obj = sharePackage.getExtras().get("life_reflux_info");
        if ((obj instanceof String) && obj != null) {
            jSONObject.put("life_reflux_info", obj);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // X.C1094460eTh
    public final void LIZLLL(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        C14NT c14nt;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Object obj = null;
        if (c20662215mT != null) {
            obj = c20662215mT.LIZ;
        }
        if ((obj instanceof C14NT) && (c14nt = (C14NT) obj) != null) {
            c14nt.LIZ(new Throwable());
        }
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Object obj;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C14NT c14nt = null;
        if (c20662215mT != null) {
            obj = c20662215mT.LIZ;
        } else {
            obj = null;
        }
        if (obj instanceof C14NT) {
            c14nt = (C14NT) obj;
        }
        String string = sharePackage.getExtras().getString("click_button", "");
        if (c14nt != null) {
            c14nt.onSuccess(string, MiPushCommandMessage.KEY_COMMAND);
        }
    }
}
