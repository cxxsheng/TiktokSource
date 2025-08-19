package com.bytedance.android.livesdkapi.depend.model.wallet;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class DetailChargeDeal {
    public JSONObject bizExtra;
    public int chargeOrderBusinessScene;
    public int chargeOrderSource;
    public String chargeReason;
    public String chargeScene;
    public String chargeStyle;
    public int combineAmount;
    public long customPrice;
    public long diamondId;
    public HashMap<String, String> extra;
    public Map<String, String> extraMap;
    public String functionType;
    public boolean hideStatusBar;
    public boolean iapPay;
    public String iapProductId;
    public String idStr;
    public boolean isFisrtCharge;
    public String liveType;
    public int noPasswordType;
    public String oneStepScene;
    public boolean openCombinePay;
    public long ownerUserId;
    public int price;
    public Map<String, String> queriesMap;
    public int rechargeDialogHeight;
    public String requestPage;
    public long roomId;
    public boolean selectCombinePay;
    public boolean showFastPay;
    public int totalDiamond;
    public String tradeName;
    public int tradeType;

    public JSONObject getBizExtra() {
        return this.bizExtra;
    }

    public int getChargeOrderBusinessScene() {
        return this.chargeOrderBusinessScene;
    }

    public int getChargeOrderSource() {
        return this.chargeOrderSource;
    }

    public String getChargeReason() {
        return this.chargeReason;
    }

    public String getChargeScene() {
        return this.chargeScene;
    }

    public String getChargeStyle() {
        return this.chargeStyle;
    }

    public int getCombineAmount() {
        return this.combineAmount;
    }

    public long getCustomPrice() {
        return this.customPrice;
    }

    public long getDiamondId() {
        return this.diamondId;
    }

    public HashMap<String, String> getExtra() {
        return this.extra;
    }

    public Map<String, String> getExtraMap() {
        return this.extraMap;
    }

    public String getFunctionType() {
        return this.functionType;
    }

    public String getIapProductId() {
        return this.iapProductId;
    }

    public String getIdStr() {
        return this.idStr;
    }

    public String getLiveType() {
        return this.liveType;
    }

    public int getNoPasswordType() {
        return this.noPasswordType;
    }

    public boolean getOpenCombinePay() {
        return this.openCombinePay;
    }

    public long getOwnerUserId() {
        return this.ownerUserId;
    }

    public int getPrice() {
        return this.price;
    }

    public Map<String, String> getQueriesMap() {
        return this.queriesMap;
    }

    public int getRechargeDialogHeight() {
        return this.rechargeDialogHeight;
    }

    public String getRequestPage() {
        return this.requestPage;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public boolean getSelectCombinePay() {
        return this.selectCombinePay;
    }

    public boolean getShowFastPay() {
        return this.showFastPay;
    }

    public int getTotalDiamond() {
        return this.totalDiamond;
    }

    public String getTradeName() {
        return this.tradeName;
    }

    public int getTradeType() {
        return this.tradeType;
    }

    public boolean isFirstCharge() {
        return this.isFisrtCharge;
    }

    public boolean isHideStatusBar() {
        return this.hideStatusBar;
    }

    public boolean isIapPay() {
        return this.iapPay;
    }

    public String oneStepScene() {
        return this.oneStepScene;
    }

    public DetailChargeDeal() {
    }

    public void setBizExtra(JSONObject jSONObject) {
        this.bizExtra = jSONObject;
    }

    public void setChargeOrderBusinessScene(int i) {
        this.chargeOrderBusinessScene = i;
    }

    public void setChargeOrderSource(int i) {
        this.chargeOrderSource = i;
    }

    public void setChargeReason(String str) {
        this.chargeReason = str;
    }

    public void setChargeScene(String str) {
        this.chargeScene = str;
    }

    public void setChargeStyle(String str) {
        this.chargeStyle = str;
    }

    public void setCombineAmount(int i) {
        this.combineAmount = i;
    }

    public void setCustomPrice(long j) {
        this.customPrice = j;
    }

    public void setDiamondId(long j) {
        this.diamondId = j;
    }

    public void setExtra(HashMap<String, String> map) {
        this.extra = map;
    }

    public void setExtraMap(Map<String, String> map) {
        this.extraMap = map;
    }

    public void setFunctionType(String str) {
        this.functionType = str;
    }

    public void setHideStatusBar(boolean z) {
        this.hideStatusBar = z;
    }

    public void setIapPay(boolean z) {
        this.iapPay = z;
    }

    public void setIapProductId(String str) {
        this.iapProductId = str;
    }

    public void setIdStr(String str) {
        this.idStr = str;
    }

    public void setIsFirstCharge(boolean z) {
        this.isFisrtCharge = z;
    }

    public void setLiveType(String str) {
        this.liveType = str;
    }

    public void setNoPasswordType(int i) {
        this.noPasswordType = i;
    }

    public void setOneStepScene(String str) {
        this.oneStepScene = str;
    }

    public void setOpenCombinePay(boolean z) {
        this.openCombinePay = z;
    }

    public void setOwnerUserId(long j) {
        this.ownerUserId = j;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public void setQueriesMap(Map<String, String> map) {
        this.queriesMap = map;
    }

    public void setRechargeDialogHeight(int i) {
        this.rechargeDialogHeight = i;
    }

    public void setRequestPage(String str) {
        this.requestPage = str;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public void setSelectCombinePay(boolean z) {
        this.selectCombinePay = z;
    }

    public void setShowFastPay(boolean z) {
        this.showFastPay = z;
    }

    public void setTotalDiamond(int i) {
        this.totalDiamond = i;
    }

    public void setTradeName(String str) {
        this.tradeName = str;
    }

    public void setTradeType(int i) {
        this.tradeType = i;
    }
}
