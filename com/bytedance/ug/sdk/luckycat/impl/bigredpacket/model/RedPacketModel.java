package com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.io.Serializable;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class RedPacketModel implements Serializable {
    public String mConfirmUrl;
    public RedPacketModelDataSource mDataSource = RedPacketModelDataSource.SERVER;
    public String mFrom;
    public boolean mIsPop;
    public String mRawData;
    public int mRewardAmount;
    public int mTaskStatus;

    public String getConfirmUrl() {
        return this.mConfirmUrl;
    }

    public RedPacketModelDataSource getDataSource() {
        return this.mDataSource;
    }

    public String getFrom() {
        return this.mFrom;
    }

    public String getRawData() {
        return this.mRawData;
    }

    public int getRewardAmount() {
        return this.mRewardAmount;
    }

    public int getTaskStatus() {
        return this.mTaskStatus;
    }

    public boolean isPop() {
        return this.mIsPop;
    }

    public static RedPacketModel getDefaultModel() {
        String redPacketDialogDefaultData = LuckyCatConfigManager.getInstance().getRedPacketDialogDefaultData();
        RedPacketModel redPacketModel = new RedPacketModel();
        if (TextUtils.isEmpty(redPacketDialogDefaultData)) {
            return redPacketModel;
        }
        try {
            RedPacketModel redPacketModelExtract = extract(new JSONObject(redPacketDialogDefaultData));
            redPacketModelExtract.setDataSource(RedPacketModelDataSource.LOCAL);
            return redPacketModelExtract;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bigredpacket.mo.RedPacketModel", "getDefaultModel", "org/json/JSONException", ProfileManager.VERSION);
            return redPacketModel;
        }
    }

    public void setConfirmUrl(String str) {
        this.mConfirmUrl = str;
    }

    public void setDataSource(RedPacketModelDataSource redPacketModelDataSource) {
        this.mDataSource = redPacketModelDataSource;
    }

    public void setFrom(String str) {
        this.mFrom = str;
    }

    public void setIsPop(boolean z) {
        this.mIsPop = z;
    }

    public void setRawData(String str) {
        this.mRawData = str;
    }

    public void setRewardAmount(int i) {
        this.mRewardAmount = i;
    }

    public void setTaskStatus(int i) {
        this.mTaskStatus = i;
    }

    public static RedPacketModel extract(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return extract(new JSONObject(str));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bigredpacket.mo.RedPacketModel", "ext", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static RedPacketModel extract(JSONObject jSONObject) {
        if (jSONObject == null) {
            return getDefaultModel();
        }
        RedPacketModel redPacketModel = new RedPacketModel();
        redPacketModel.mIsPop = jSONObject.optBoolean("is_pop", false);
        redPacketModel.mRewardAmount = jSONObject.optInt("amount", 3200);
        redPacketModel.mTaskStatus = jSONObject.optInt("task_status", 0);
        redPacketModel.mConfirmUrl = jSONObject.optString("confirm_url", LuckyCatConfigManager.getInstance().getRedPacketConfirmUrl());
        redPacketModel.mRawData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        return redPacketModel;
    }

    public static String getFormatPrice(int i) {
        if (i % 100 == 0) {
            return String.valueOf(i / 100);
        }
        if (i % 10 == 0) {
            return new DecimalFormat("0.0").format(i / 100.0f);
        }
        return new DecimalFormat("0.00").format(i / 100.0f);
    }
}
