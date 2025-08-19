package com.ss.android.ugc.aweme.im.sdk.chat.model;

import O.O;
import X.C1740710vI2;
import X.C1848080y5D;
import X.C817760Vvn;
import X.InterfaceC1745800vQF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ShareLiveContent extends BaseContent implements Parcelable, ILiveContent {
    public static final Parcelable.Creator<ShareLiveContent> CREATOR = new Parcelable.Creator<ShareLiveContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShareLiveContent[] newArray(int i) {
            return new ShareLiveContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShareLiveContent createFromParcel(Parcel parcel) {
            return new ShareLiveContent(parcel);
        }
    };
    public static GetShopGuideInfoResponse shopGuideInfoRecord;

    @SerializedName("bottom_card_icon")
    public IMUrlModel bottomIcon;

    @SerializedName("bottom_card_title")
    public String bottomTitle;

    @SerializedName("camera_id")
    public String cameraId;

    @SerializedName("camera_type")
    public int cameraType;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("collection_id")
    public String collectionid;

    @SerializedName("cover_mask_msg")
    public String coverMaskMsg;

    @SerializedName("ecom_share_track_params")
    public String ecomShareTrackParams;

    @SerializedName("from_request_id")
    public String fromRequestId;

    @SerializedName("group_id_list")
    public List<String> groupIdList;

    @SerializedName("is_sub_camera")
    public Boolean isSubCamera;

    @SerializedName("is_subscribe_room")
    public boolean isSubScribeRoom;

    @SerializedName("life_extra_info")
    public String lifeExtraInfo;

    @SerializedName("live_common_share_params")
    public String liveCommonShareParams;

    @SerializedName("match_id")
    public String matchId;

    @SerializedName("android_filter_min_version")
    public String minVersion;

    @SerializedName("paid_type")
    public int paidType;

    @SerializedName("pk_id")
    public long pkId;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("cover_url")
    public IMUrlModel roomCover;

    @SerializedName("room_description")
    public String roomDesc;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName("room_owner_avatar")
    public IMUrlModel roomOwnerAvatar;

    @SerializedName("room_owner_id")
    public String roomOwnerId;

    @SerializedName("room_owner_name")
    public String roomOwnerName;

    @SerializedName("room_owner_sec_id")
    public String roomSecOwnerId;

    @SerializedName("room_type")
    public int roomType;

    @SerializedName("schema")
    public String schema;

    @SerializedName("stream_url")
    public String streamUrl;

    @SerializedName("subscribe_paid_status")
    public String subScribePaidStatus;

    @SerializedName("tab_id")
    public String tabId;

    @SerializedName("to_room_id")
    public long toRoomId;

    @SerializedName("view_right")
    public int viewRight;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UrlModel getBottomIcon() {
        return this.bottomIcon;
    }

    public String getBottomTitle() {
        return this.bottomTitle;
    }

    public String getCameraId() {
        return this.cameraId;
    }

    public int getCameraType() {
        return this.cameraType;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public String getCollectionid() {
        return this.collectionid;
    }

    public String getCoverMaskMsg() {
        return this.coverMaskMsg;
    }

    public String getEcomShareTrackParams() {
        return this.ecomShareTrackParams;
    }

    public String getFromRequestId() {
        return this.fromRequestId;
    }

    public List<String> getGroupIdList() {
        return this.groupIdList;
    }

    public String getLifeExtraInfo() {
        return this.lifeExtraInfo;
    }

    public String getLiveCommonShareParams() {
        return this.liveCommonShareParams;
    }

    public String getMatchId() {
        return this.matchId;
    }

    public int getPaidType() {
        return this.paidType;
    }

    public long getPkId() {
        return this.pkId;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    public UrlModel getRoomCover() {
        return this.roomCover;
    }

    public String getRoomDesc() {
        return this.roomDesc;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public UrlModel getRoomOwnerAvatar() {
        return this.roomOwnerAvatar;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent
    public String getRoomOwnerId() {
        return this.roomOwnerId;
    }

    public String getRoomOwnerName() {
        return this.roomOwnerName;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent
    public String getRoomSecOwnerId() {
        return this.roomSecOwnerId;
    }

    public int getRoomType() {
        return this.roomType;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getStreamUrl() {
        return this.streamUrl;
    }

    public String getSubScribePaidStatus() {
        return this.subScribePaidStatus;
    }

    public String getTabId() {
        return this.tabId;
    }

    public long getToRoomId() {
        return this.toRoomId;
    }

    public int getViewRight() {
        return this.viewRight;
    }

    public Boolean isSubCamera() {
        return this.isSubCamera;
    }

    public boolean isSubScribeRoom() {
        return this.isSubScribeRoom;
    }

    public ShareLiveContent() {
        this.isSubCamera = Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return getRoomOwnerName();
    }

    public Long getMinVersion() {
        return Long.valueOf(BaseContent.safelyReturnLong(this.minVersion));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (ContentParseSetting.LIZJ().LJIIJ() + ContentParseSetting.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isAutoMessageAweType() {
        int i = this.type;
        if (i != 2106 && i != 2105) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent
    public boolean isGroupLive() {
        List<String> list = this.groupIdList;
        if (list != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent
    public boolean isShowBottomCardFix() {
        if (!TextUtils.isEmpty(this.bottomTitle) && this.bottomIcon != null && this.type != 2104) {
            return true;
        }
        return false;
    }

    public String getShopGuideId() {
        String ecomShareTrackParams = getEcomShareTrackParams();
        try {
            if (TextUtils.isEmpty(ecomShareTrackParams)) {
                return null;
            }
            return new JSONObject(ecomShareTrackParams).optString("shop_guide_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha15", "gsho1guid", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() throws JSONException {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("live");
        builder.LIZIZ = getRoomId();
        SharePackage sharePackage = new SharePackage(builder);
        Bundle extras = sharePackage.getExtras();
        extras.putString("live_id", getRoomOwnerId());
        extras.putSerializable("video_cover", getRoomCover());
        extras.putString("key_share_pk_cover_mask_msg", getCoverMaskMsg());
        extras.putLong("key_share_pk_channel_id", getChannelId());
        extras.putLong("key_share_pk_to_room_id", getToRoomId());
        extras.putLong("key_share_pk_pkid", getPkId());
        extras.putString("author_name", getRoomOwnerName());
        extras.putSerializable("thumb_for_share", getRoomOwnerAvatar());
        extras.putInt("live_view_right", getViewRight());
        extras.putInt("live_paid_type", getPaidType());
        extras.putBoolean("key_is_subscribe_room", isSubScribeRoom());
        extras.putString("key_subscribe_room_view_right", getSubScribePaidStatus());
        String strOverrideEcomSHareTrackParams = overrideEcomSHareTrackParams(shopGuideInfoRecord);
        if (strOverrideEcomSHareTrackParams != null) {
            PlatformAbility.LIZIZ.getShopping().LJJ();
            extras.putString("ecom_share_track_params", strOverrideEcomSHareTrackParams);
        }
        if (!TextUtils.isEmpty(getRoomDesc())) {
            extras.putString("room_title", getRoomDesc());
        }
        return sharePackage;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        int i = this.type;
        String str = "";
        if (i == 2104) {
            if (this.roomType == 2) {
                String str2 = this.roomOwnerName;
                if (str2 != null) {
                    str = str2;
                }
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143c4, str);
            }
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143e1);
        }
        if (i == 2105) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143e0);
        }
        if (isAutoMessage()) {
            List<String> list = this.groupIdList;
            if (list != null && !list.isEmpty()) {
                str = this.pushDetail;
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b77);
        }
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143df));
            sb.append(" ");
            sb.append(getRoomOwnerName());
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143df);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143de, getRoomOwnerName());
    }

    public void setBottomTitle(String str) {
        this.bottomTitle = str;
    }

    public void setCameraId(String str) {
        this.cameraId = str;
    }

    public void setCameraType(int i) {
        this.cameraType = i;
    }

    public void setChannelId(long j) {
        this.channelId = j;
    }

    public void setCollectionid(String str) {
        this.collectionid = str;
    }

    public void setCoverMaskMsg(String str) {
        this.coverMaskMsg = str;
    }

    public void setEcomShareTrackParams(String str) {
        this.ecomShareTrackParams = str;
    }

    public void setFromRequestId(String str) {
        this.fromRequestId = str;
    }

    public void setGroupIdList(List<String> list) {
        this.groupIdList = list;
    }

    public void setIsSubCamera(Boolean bool) {
        this.isSubCamera = bool;
    }

    public void setLifeExtraInfo(String str) {
        this.lifeExtraInfo = str;
    }

    public void setLiveCommonShareParams(String str) {
        this.liveCommonShareParams = str;
    }

    public void setMatchId(String str) {
        this.matchId = str;
    }

    public void setPaidType(int i) {
        this.paidType = i;
    }

    public void setPkId(long j) {
        this.pkId = j;
    }

    public void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public void setRoomDesc(String str) {
        this.roomDesc = str;
    }

    public void setRoomId(String str) {
        this.roomId = str;
    }

    public void setRoomOwnerId(String str) {
        this.roomOwnerId = str;
    }

    public void setRoomOwnerName(String str) {
        this.roomOwnerName = str;
    }

    public void setRoomSecOwnerId(String str) {
        this.roomSecOwnerId = str;
    }

    public void setRoomType(int i) {
        this.roomType = i;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setStreamUrl(String str) {
        this.streamUrl = str;
    }

    public void setSubScribePaidStatus(String str) {
        this.subScribePaidStatus = str;
    }

    public void setSubScribeRoom(boolean z) {
        this.isSubScribeRoom = z;
    }

    public void setTabId(String str) {
        this.tabId = str;
    }

    public void setToRoomId(long j) {
        this.toRoomId = j;
    }

    public void setViewRight(int i) {
        this.viewRight = i;
    }

    public void setBottomIcon(UrlModel urlModel) {
        this.bottomIcon = new IMUrlModel(urlModel);
    }

    public void setRoomCover(UrlModel urlModel) {
        this.roomCover = new IMUrlModel(urlModel);
    }

    public void setRoomOwnerAvatar(UrlModel urlModel) {
        this.roomOwnerAvatar = new IMUrlModel(urlModel);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143df));
            sb.append(" ");
            sb.append(getRoomOwnerName());
            return StringBuilderCache.release(sb);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143df);
    }

    public void requestShopGuideId(final InterfaceC1745800vQF interfaceC1745800vQF) {
        CommonNetApiUtil.LIZ.requestShopGuideInfo().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<GetShopGuideInfoResponse>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent.2
            @Override // io.reactivex.functions.Consumer
            public void accept(GetShopGuideInfoResponse getShopGuideInfoResponse) {
                int i = getShopGuideInfoResponse.status_code;
                if (i == 0) {
                    ShareLiveContent.shopGuideInfoRecord = getShopGuideInfoResponse;
                    interfaceC1745800vQF.LIZ(getShopGuideInfoResponse, 0, null);
                } else {
                    interfaceC1745800vQF.LIZ(null, Integer.valueOf(i), null);
                }
            }
        }, new Consumer<Throwable>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent.3
            @Override // io.reactivex.functions.Consumer
            public void accept(Throwable th) {
                interfaceC1745800vQF.LIZ(null, null, th);
            }
        });
    }

    public String overrideEcomSHareTrackParams(GetShopGuideInfoResponse getShopGuideInfoResponse) throws JSONException {
        if (getShopGuideInfoResponse != null && !TextUtils.isEmpty(getShopGuideInfoResponse.getShopGuideId())) {
            JSONObject jSONObject = null;
            try {
                if (!TextUtils.isEmpty(this.ecomShareTrackParams)) {
                    jSONObject = new JSONObject(this.ecomShareTrackParams);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha15", "ovecshar2trap", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZJ("ShareLiveContent parse EcomShareTrackParams fail when sharing message!");
            }
            if (jSONObject == null) {
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.mo.sha15", "ovecshar2trap", "org/json/JSONException", ProfileManager.VERSION);
                    IMLog.LIZJ("ShareLiveContent jo put KEY_SHOP_GUIDE_ID fail");
                    return this.ecomShareTrackParams;
                }
            }
            jSONObject.put("shop_guide_id", getShopGuideInfoResponse.getShopGuideId());
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return this.ecomShareTrackParams;
    }

    public ShareLiveContent(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        super(parcel);
        this.isSubCamera = Boolean.FALSE;
        this.roomId = parcel.readString();
        this.minVersion = parcel.readString();
        this.roomOwnerId = parcel.readString();
        this.roomSecOwnerId = parcel.readString();
        this.roomOwnerName = parcel.readString();
        this.roomOwnerAvatar = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.roomCover = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.coverMaskMsg = parcel.readString();
        this.pkId = parcel.readLong();
        this.channelId = parcel.readLong();
        this.toRoomId = parcel.readLong();
        this.roomDesc = parcel.readString();
        this.pushDetail = parcel.readString();
        this.paidType = parcel.readInt();
        this.viewRight = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isSubScribeRoom = z;
        this.subScribePaidStatus = parcel.readString();
        this.ecomShareTrackParams = parcel.readString();
        this.fromRequestId = parcel.readString();
        this.cameraId = parcel.readString();
        this.matchId = parcel.readString();
        this.streamUrl = parcel.readString();
        this.cameraType = parcel.readInt();
        byte b = parcel.readByte();
        if (b == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(b == 1);
        }
        this.isSubCamera = boolValueOf;
        this.schema = parcel.readString();
        this.bottomIcon = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.bottomTitle = parcel.readString();
        this.collectionid = parcel.readString();
        this.tabId = parcel.readString();
        this.roomType = parcel.readInt();
        this.liveCommonShareParams = parcel.readString();
        this.lifeExtraInfo = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.groupIdList = arrayList;
        parcel.readStringList(arrayList);
    }

    public static ShareLiveContent fromSharePackage(SharePackage sharePackage) {
        ShareLiveContent shareLiveContent = new ShareLiveContent();
        shareLiveContent.setRoomId(sharePackage.getIdentifier());
        shareLiveContent.setRoomOwnerId(sharePackage.getExtras().getString("live_id"));
        shareLiveContent.setRoomSecOwnerId(sharePackage.getExtras().getString("sec_user_id"));
        shareLiveContent.setCoverMaskMsg(sharePackage.getExtras().getString("key_share_pk_cover_mask_msg"));
        shareLiveContent.setChannelId(sharePackage.getExtras().getLong("key_share_pk_channel_id"));
        shareLiveContent.setPkId(sharePackage.getExtras().getLong("key_share_pk_pkid"));
        shareLiveContent.setToRoomId(sharePackage.getExtras().getLong("key_share_pk_to_room_id"));
        shareLiveContent.setRoomOwnerName(sharePackage.getExtras().getString("author_name"));
        shareLiveContent.setPaidType(sharePackage.getExtras().getInt("live_paid_type"));
        shareLiveContent.setViewRight(sharePackage.getExtras().getInt("live_view_right"));
        shareLiveContent.setSubScribeRoom(sharePackage.getExtras().getBoolean("key_is_subscribe_room"));
        shareLiveContent.setSubScribePaidStatus(sharePackage.getExtras().getString("key_subscribe_room_view_right"));
        shareLiveContent.setFromRequestId(sharePackage.getExtras().getString("from_request_id", ""));
        shareLiveContent.setMatchId(sharePackage.getExtras().getString("match_id", ""));
        shareLiveContent.setCameraId(sharePackage.getExtras().getString("camera_id", ""));
        shareLiveContent.setCameraType(sharePackage.getExtras().getInt("camera_type", 0));
        shareLiveContent.setIsSubCamera(Boolean.valueOf(sharePackage.getExtras().getBoolean("is_sub_camera", false)));
        shareLiveContent.setSchema(sharePackage.getExtras().getString("key_live_channel_share_schema", ""));
        Serializable serializable = sharePackage.getExtras().getSerializable("thumb_for_share");
        boolean z = serializable instanceof UrlModel;
        if (z) {
            shareLiveContent.setRoomOwnerAvatar((UrlModel) serializable);
        }
        shareLiveContent.setPushDetail(sharePackage.getExtras().getString("author_name"));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1848080y5D c1848080y5DExtractLiveFromSharePackage = platformAbility.getShare().extractLiveFromSharePackage(sharePackage);
        if (c1848080y5DExtractLiveFromSharePackage != null) {
            shareLiveContent.setCollectionid(c1848080y5DExtractLiveFromSharePackage.LIZ.get(platformAbility.getShare().getKEY_COLLECTION_ID()));
            shareLiveContent.setTabId(c1848080y5DExtractLiveFromSharePackage.LIZ.get(platformAbility.getShare().getKEY_TAB_ID()));
        }
        if (sharePackage.getExtras().containsKey("room_title")) {
            shareLiveContent.setRoomDesc(sharePackage.getExtras().getString("room_title"));
        }
        if (sharePackage.getExtras().getLong("room_id", 0L) == 0) {
            shareLiveContent.setRoomDesc(C817760Vvn.LJFF(R.string.__res_0x7f11802a));
        }
        Serializable serializable2 = sharePackage.getExtras().getSerializable("video_cover");
        boolean z2 = serializable2 instanceof UrlModel;
        if (z2) {
            shareLiveContent.setRoomCover((UrlModel) serializable2);
        } else if (z) {
            shareLiveContent.setRoomCover((UrlModel) serializable);
        } else {
            shareLiveContent.setRoomCover(null);
        }
        if (sharePackage.getExtras().getBoolean("is_multi_camera", false) && z2) {
            shareLiveContent.setRoomCover((UrlModel) serializable2);
        }
        int i = sharePackage.getExtras().getInt("aweType", -1);
        if (i > 0) {
            shareLiveContent.setType(i);
        }
        int i2 = sharePackage.getExtras().getInt("room_type", -1);
        if (i2 > -1) {
            shareLiveContent.setRoomType(i2);
        }
        Bundle extras = sharePackage.getExtras();
        platformAbility.getShopping().LJJ();
        shareLiveContent.ecomShareTrackParams = extras.getString("ecom_share_track_params");
        shareLiveContent.lifeExtraInfo = sharePackage.getExtras().getString("life_extra_info");
        String string = sharePackage.getExtras().getString(platformAbility.getLive().LJIIZILJ());
        shareLiveContent.liveCommonShareParams = string;
        if (string != null) {
            try {
                String strOptString = new JSONObject(shareLiveContent.liveCommonShareParams).optString("group_id_list");
                if (!TextUtils.isEmpty(strOptString)) {
                    shareLiveContent.groupIdList = Arrays.asList(strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
                    return shareLiveContent;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha15", "fshpac", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZJ(IMModuleTag.SHARE, O.C("parse liveCommonShareParams error: [params=", shareLiveContent.liveCommonShareParams, ", error=", e.getMessage(), "]"));
            }
        }
        return shareLiveContent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        super.writeBaseToParcel(parcel, i);
        parcel.writeString(this.roomId);
        parcel.writeString(this.minVersion);
        parcel.writeString(this.roomOwnerId);
        parcel.writeString(this.roomSecOwnerId);
        parcel.writeString(this.roomOwnerName);
        parcel.writeParcelable(this.roomOwnerAvatar, i);
        parcel.writeParcelable(this.roomCover, i);
        parcel.writeString(this.coverMaskMsg);
        parcel.writeLong(this.pkId);
        parcel.writeLong(this.channelId);
        parcel.writeLong(this.toRoomId);
        parcel.writeString(this.roomDesc);
        parcel.writeString(this.pushDetail);
        parcel.writeInt(this.paidType);
        parcel.writeInt(this.viewRight);
        parcel.writeByte(this.isSubScribeRoom ? (byte) 1 : (byte) 0);
        parcel.writeString(this.subScribePaidStatus);
        parcel.writeString(this.ecomShareTrackParams);
        parcel.writeString(this.fromRequestId);
        parcel.writeString(this.cameraId);
        parcel.writeString(this.matchId);
        parcel.writeString(this.streamUrl);
        parcel.writeInt(this.cameraType);
        Boolean bool = this.isSubCamera;
        if (bool == null) {
            i2 = 0;
        } else if (bool.booleanValue()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        parcel.writeByte((byte) i2);
        parcel.writeString(this.schema);
        parcel.writeParcelable(this.bottomIcon, i);
        parcel.writeString(this.bottomTitle);
        parcel.writeString(this.collectionid);
        parcel.writeString(this.tabId);
        parcel.writeInt(this.roomType);
        parcel.writeString(this.liveCommonShareParams);
        parcel.writeString(this.lifeExtraInfo);
        parcel.writeStringList(this.groupIdList);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return getSearchContent();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (this.type == 2105) {
            if (z && z2) {
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143e5);
            }
            return super.wrapMsgHint(z, z2, str, i, message);
        }
        return super.wrapMsgHint(z, z2, str, i, message);
    }
}
