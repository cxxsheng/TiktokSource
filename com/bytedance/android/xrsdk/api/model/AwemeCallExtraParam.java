package com.bytedance.android.xrsdk.api.model;

import com.bd.im.model.xr.StartCallPointer;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AwemeCallExtraParam implements Serializable {
    public final boolean autoOpenCastVideoPanel;
    public final int autoStickerPanel;
    public final Integer backToPageType;
    public final Integer bizId;
    public final String callEndAppendParams;
    public final StartCallPointer callPointer;
    public final Integer cameraOffStatus;
    public final String clickFrom;
    public final Long convShortId;
    public final CustomerCallParams customerCallParams;
    public final ApplyEffectParams effectParams;
    public final String enterFrom;
    public final HashMap<String, Object> eventExt;
    public final XrFlowerTaskParam flowerTaskParam;
    public GameCallParams gameCallParams;
    public final String initAwemeId;
    public final String invokeSource;
    public boolean isGameCall;
    public final boolean isInDialogFragment;
    public boolean isSwitchToAvCall;
    public final XrFeedShareLiveParams liveParams;
    public final boolean micInitOpen;
    public final Integer onlineDot;
    public final String onlineStatus;
    public String roomId;
    public final int screenOrientation;
    public final String source;
    public final String subEventPage;
    public final String toSecUid;
    public final XrFromPage xrFromPage;
    public final XrMobParams xrMobParams;

    public final AwemeCallExtraParam copy(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, int i, String str6, HashMap<String, Object> map, XrFlowerTaskParam xrFlowerTaskParam, boolean z, GameCallParams gameCallParams, boolean z2, ApplyEffectParams applyEffectParams, XrFeedShareLiveParams xrFeedShareLiveParams, Integer num3, CustomerCallParams customerCallParams, boolean z3, String str7, int i2, String str8, Integer num4, boolean z4, boolean z5, String str9, StartCallPointer startCallPointer, XrFromPage xrFromPage, Long l, String str10, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        return new AwemeCallExtraParam(str, num, str2, str3, str4, str5, num2, i, str6, map, xrFlowerTaskParam, z, gameCallParams, z2, applyEffectParams, xrFeedShareLiveParams, num3, customerCallParams, z3, str7, i2, str8, num4, z4, z5, str9, startCallPointer, xrFromPage, l, str10, xrMobParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeCallExtraParam)) {
            return false;
        }
        AwemeCallExtraParam awemeCallExtraParam = (AwemeCallExtraParam) obj;
        return Intrinsics.areEqual(this.onlineStatus, awemeCallExtraParam.onlineStatus) && Intrinsics.areEqual(this.onlineDot, awemeCallExtraParam.onlineDot) && Intrinsics.areEqual(this.callEndAppendParams, awemeCallExtraParam.callEndAppendParams) && Intrinsics.areEqual(this.enterFrom, awemeCallExtraParam.enterFrom) && Intrinsics.areEqual(this.clickFrom, awemeCallExtraParam.clickFrom) && Intrinsics.areEqual(this.invokeSource, awemeCallExtraParam.invokeSource) && Intrinsics.areEqual(this.cameraOffStatus, awemeCallExtraParam.cameraOffStatus) && this.autoStickerPanel == awemeCallExtraParam.autoStickerPanel && Intrinsics.areEqual(this.subEventPage, awemeCallExtraParam.subEventPage) && Intrinsics.areEqual(this.eventExt, awemeCallExtraParam.eventExt) && Intrinsics.areEqual(this.flowerTaskParam, awemeCallExtraParam.flowerTaskParam) && this.isGameCall == awemeCallExtraParam.isGameCall && Intrinsics.areEqual(this.gameCallParams, awemeCallExtraParam.gameCallParams) && this.isSwitchToAvCall == awemeCallExtraParam.isSwitchToAvCall && Intrinsics.areEqual(this.effectParams, awemeCallExtraParam.effectParams) && Intrinsics.areEqual(this.liveParams, awemeCallExtraParam.liveParams) && Intrinsics.areEqual(this.bizId, awemeCallExtraParam.bizId) && Intrinsics.areEqual(this.customerCallParams, awemeCallExtraParam.customerCallParams) && this.micInitOpen == awemeCallExtraParam.micInitOpen && Intrinsics.areEqual(this.source, awemeCallExtraParam.source) && this.screenOrientation == awemeCallExtraParam.screenOrientation && Intrinsics.areEqual(this.initAwemeId, awemeCallExtraParam.initAwemeId) && Intrinsics.areEqual(this.backToPageType, awemeCallExtraParam.backToPageType) && this.autoOpenCastVideoPanel == awemeCallExtraParam.autoOpenCastVideoPanel && this.isInDialogFragment == awemeCallExtraParam.isInDialogFragment && Intrinsics.areEqual(this.roomId, awemeCallExtraParam.roomId) && Intrinsics.areEqual(this.callPointer, awemeCallExtraParam.callPointer) && this.xrFromPage == awemeCallExtraParam.xrFromPage && Intrinsics.areEqual(this.convShortId, awemeCallExtraParam.convShortId) && Intrinsics.areEqual(this.toSecUid, awemeCallExtraParam.toSecUid) && Intrinsics.areEqual(this.xrMobParams, awemeCallExtraParam.xrMobParams);
    }

    public int hashCode() {
        String str = this.onlineStatus;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.onlineDot;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.callEndAppendParams;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clickFrom;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.invokeSource;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.cameraOffStatus;
        int iHashCode7 = (((iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.autoStickerPanel) * 31;
        String str6 = this.subEventPage;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        HashMap<String, Object> map = this.eventExt;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        XrFlowerTaskParam xrFlowerTaskParam = this.flowerTaskParam;
        int iHashCode10 = (((iHashCode9 + (xrFlowerTaskParam == null ? 0 : xrFlowerTaskParam.hashCode())) * 31) + (this.isGameCall ? 1231 : 1237)) * 31;
        GameCallParams gameCallParams = this.gameCallParams;
        int iHashCode11 = (((iHashCode10 + (gameCallParams == null ? 0 : gameCallParams.hashCode())) * 31) + (this.isSwitchToAvCall ? 1231 : 1237)) * 31;
        ApplyEffectParams applyEffectParams = this.effectParams;
        int iHashCode12 = (iHashCode11 + (applyEffectParams == null ? 0 : applyEffectParams.hashCode())) * 31;
        XrFeedShareLiveParams xrFeedShareLiveParams = this.liveParams;
        int iHashCode13 = (iHashCode12 + (xrFeedShareLiveParams == null ? 0 : xrFeedShareLiveParams.hashCode())) * 31;
        Integer num3 = this.bizId;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        CustomerCallParams customerCallParams = this.customerCallParams;
        int iHashCode15 = (((iHashCode14 + (customerCallParams == null ? 0 : customerCallParams.hashCode())) * 31) + (this.micInitOpen ? 1231 : 1237)) * 31;
        String str7 = this.source;
        int iHashCode16 = (((iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.screenOrientation) * 31;
        String str8 = this.initAwemeId;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num4 = this.backToPageType;
        int iHashCode18 = (((((iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31) + (this.autoOpenCastVideoPanel ? 1231 : 1237)) * 31) + (this.isInDialogFragment ? 1231 : 1237)) * 31;
        String str9 = this.roomId;
        int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        StartCallPointer startCallPointer = this.callPointer;
        int iHashCode20 = (iHashCode19 + (startCallPointer == null ? 0 : startCallPointer.hashCode())) * 31;
        XrFromPage xrFromPage = this.xrFromPage;
        int iHashCode21 = (iHashCode20 + (xrFromPage == null ? 0 : xrFromPage.hashCode())) * 31;
        Long l = this.convShortId;
        int iHashCode22 = (iHashCode21 + (l == null ? 0 : l.hashCode())) * 31;
        String str10 = this.toSecUid;
        return ((iHashCode22 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.xrMobParams.hashCode();
    }

    public String toString() {
        return "AwemeCallExtraParam(onlineStatus=" + this.onlineStatus + ", onlineDot=" + this.onlineDot + ", callEndAppendParams=" + this.callEndAppendParams + ", enterFrom=" + this.enterFrom + ", clickFrom=" + this.clickFrom + ", invokeSource=" + this.invokeSource + ", cameraOffStatus=" + this.cameraOffStatus + ", autoStickerPanel=" + this.autoStickerPanel + ", subEventPage=" + this.subEventPage + ", eventExt=" + this.eventExt + ", flowerTaskParam=" + this.flowerTaskParam + ", isGameCall=" + this.isGameCall + ", gameCallParams=" + this.gameCallParams + ", isSwitchToAvCall=" + this.isSwitchToAvCall + ", effectParams=" + this.effectParams + ", liveParams=" + this.liveParams + ", bizId=" + this.bizId + ", customerCallParams=" + this.customerCallParams + ", micInitOpen=" + this.micInitOpen + ", source=" + this.source + ", screenOrientation=" + this.screenOrientation + ", initAwemeId=" + this.initAwemeId + ", backToPageType=" + this.backToPageType + ", autoOpenCastVideoPanel=" + this.autoOpenCastVideoPanel + ", isInDialogFragment=" + this.isInDialogFragment + ", roomId=" + this.roomId + ", callPointer=" + this.callPointer + ", xrFromPage=" + this.xrFromPage + ", convShortId=" + this.convShortId + ", toSecUid=" + this.toSecUid + ", xrMobParams=" + this.xrMobParams + ')';
    }

    public static final class ApplyEffectParams {
        public final int autoStickerPanel;
        public final String othersApplyEffect;
        public final String selfApplyEffect;

        public final int getAutoStickerPanel() {
            return this.autoStickerPanel;
        }

        public final String getOthersApplyEffect() {
            return this.othersApplyEffect;
        }

        public final String getSelfApplyEffect() {
            return this.selfApplyEffect;
        }

        public ApplyEffectParams() {
            this(0, null, null);
        }

        public ApplyEffectParams(int i, String str, String str2) {
            this.autoStickerPanel = i;
            this.selfApplyEffect = str;
            this.othersApplyEffect = str2;
        }
    }

    public static final class CustomerCallParams {
        public final String callPageSchema;
        public final String defaultFloatIconUrl;
        public final String extra;
        public final String imSchema;
        public final boolean isKefuCallV2Entrance;
        public final String numPadSchema;
        public final String uuid;

        public final String getCallPageSchema() {
            return this.callPageSchema;
        }

        public final String getDefaultFloatIconUrl() {
            return this.defaultFloatIconUrl;
        }

        public final String getExtra() {
            return this.extra;
        }

        public final String getImSchema() {
            return this.imSchema;
        }

        public final String getNumPadSchema() {
            return this.numPadSchema;
        }

        public final String getUuid() {
            return this.uuid;
        }

        public final boolean isKefuCallV2Entrance() {
            return this.isKefuCallV2Entrance;
        }

        public CustomerCallParams() {
            this(null, null, false, null, null, null, null);
        }

        public CustomerCallParams(String str, String str2, boolean z, String str3, String str4, String str5, String str6) {
            this.imSchema = str;
            this.callPageSchema = str2;
            this.isKefuCallV2Entrance = z;
            this.extra = str3;
            this.uuid = str4;
            this.defaultFloatIconUrl = str5;
            this.numPadSchema = str6;
        }
    }

    public static final class GameCallParams {
        public final boolean isGameCall;
        public final boolean supportBackToCall;

        public final boolean getSupportBackToCall() {
            return this.supportBackToCall;
        }

        public final boolean isGameCall() {
            return this.isGameCall;
        }

        public GameCallParams() {
            this(true, true);
        }

        public GameCallParams(boolean z, boolean z2) {
            this.isGameCall = z;
            this.supportBackToCall = z2;
        }
    }

    public static final class XrFeedShareLiveParams {
        public final long authorId;
        public final boolean enterFromLive;
        public final boolean forceInsertLive;
        public final String roomId;
        public final boolean smoothEnter;

        public final long getAuthorId() {
            return this.authorId;
        }

        public final boolean getEnterFromLive() {
            return this.enterFromLive;
        }

        public final boolean getForceInsertLive() {
            return this.forceInsertLive;
        }

        public final String getRoomId() {
            return this.roomId;
        }

        public final boolean getSmoothEnter() {
            return this.smoothEnter;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterFromLive=");
            sb.append(this.enterFromLive);
            sb.append(", roomId=");
            sb.append(this.roomId);
            sb.append(", forceInsertLive=");
            sb.append(this.forceInsertLive);
            sb.append(", smoothEnter=");
            sb.append(this.smoothEnter);
            return StringBuilderCache.release(sb);
        }

        public XrFeedShareLiveParams(boolean z, String roomId, boolean z2, boolean z3, long j) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            this.enterFromLive = z;
            this.roomId = roomId;
            this.forceInsertLive = z2;
            this.smoothEnter = z3;
            this.authorId = j;
        }
    }

    public final boolean getAutoOpenCastVideoPanel() {
        return this.autoOpenCastVideoPanel;
    }

    public final int getAutoStickerPanel() {
        return this.autoStickerPanel;
    }

    public final Integer getBackToPageType() {
        return this.backToPageType;
    }

    public final Integer getBizId() {
        return this.bizId;
    }

    public final String getCallEndAppendParams() {
        return this.callEndAppendParams;
    }

    public final StartCallPointer getCallPointer() {
        return this.callPointer;
    }

    public final Integer getCameraOffStatus() {
        return this.cameraOffStatus;
    }

    public final String getClickFrom() {
        return this.clickFrom;
    }

    public final Long getConvShortId() {
        return this.convShortId;
    }

    public final CustomerCallParams getCustomerCallParams() {
        return this.customerCallParams;
    }

    public final ApplyEffectParams getEffectParams() {
        return this.effectParams;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final HashMap<String, Object> getEventExt() {
        return this.eventExt;
    }

    public final XrFlowerTaskParam getFlowerTaskParam() {
        return this.flowerTaskParam;
    }

    public final GameCallParams getGameCallParams() {
        return this.gameCallParams;
    }

    public final String getInitAwemeId() {
        return this.initAwemeId;
    }

    public final String getInvokeSource() {
        return this.invokeSource;
    }

    public final XrFeedShareLiveParams getLiveParams() {
        return this.liveParams;
    }

    public final boolean getMicInitOpen() {
        return this.micInitOpen;
    }

    public final Integer getOnlineDot() {
        return this.onlineDot;
    }

    public final String getOnlineStatus() {
        return this.onlineStatus;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final int getScreenOrientation() {
        return this.screenOrientation;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSubEventPage() {
        return this.subEventPage;
    }

    public final String getToSecUid() {
        return this.toSecUid;
    }

    public final XrFromPage getXrFromPage() {
        return this.xrFromPage;
    }

    public final XrMobParams getXrMobParams() {
        return this.xrMobParams;
    }

    public final boolean isGameCall() {
        return this.isGameCall;
    }

    public final boolean isInDialogFragment() {
        return this.isInDialogFragment;
    }

    public final boolean isSwitchToAvCall() {
        return this.isSwitchToAvCall;
    }

    public final void setGameCall(boolean z) {
        this.isGameCall = z;
    }

    public final void setGameCallParams(GameCallParams gameCallParams) {
        this.gameCallParams = gameCallParams;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setSwitchToAvCall(boolean z) {
        this.isSwitchToAvCall = z;
    }

    public AwemeCallExtraParam(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, int i, String str6, HashMap<String, Object> map, XrFlowerTaskParam xrFlowerTaskParam, boolean z, GameCallParams gameCallParams, boolean z2, ApplyEffectParams applyEffectParams, XrFeedShareLiveParams xrFeedShareLiveParams, Integer num3, CustomerCallParams customerCallParams, boolean z3, String str7, int i2, String str8, Integer num4, boolean z4, boolean z5, String str9, StartCallPointer startCallPointer, XrFromPage xrFromPage, Long l, String str10, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        this.onlineStatus = str;
        this.onlineDot = num;
        this.callEndAppendParams = str2;
        this.enterFrom = str3;
        this.clickFrom = str4;
        this.invokeSource = str5;
        this.cameraOffStatus = num2;
        this.autoStickerPanel = i;
        this.subEventPage = str6;
        this.eventExt = map;
        this.flowerTaskParam = xrFlowerTaskParam;
        this.isGameCall = z;
        this.gameCallParams = gameCallParams;
        this.isSwitchToAvCall = z2;
        this.effectParams = applyEffectParams;
        this.liveParams = xrFeedShareLiveParams;
        this.bizId = num3;
        this.customerCallParams = customerCallParams;
        this.micInitOpen = z3;
        this.source = str7;
        this.screenOrientation = i2;
        this.initAwemeId = str8;
        this.backToPageType = num4;
        this.autoOpenCastVideoPanel = z4;
        this.isInDialogFragment = z5;
        this.roomId = str9;
        this.callPointer = startCallPointer;
        this.xrFromPage = xrFromPage;
        this.convShortId = l;
        this.toSecUid = str10;
        this.xrMobParams = xrMobParams;
    }
}
