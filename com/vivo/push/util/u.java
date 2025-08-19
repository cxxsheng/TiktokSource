package com.vivo.push.util;

import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class u {
    public static UPSNotificationMessage a(InsideNotificationItem insideNotificationItem) {
        UPSNotificationMessage uPSNotificationMessage = new UPSNotificationMessage();
        uPSNotificationMessage.setTargetType(insideNotificationItem.getTargetType());
        uPSNotificationMessage.setTragetContext(insideNotificationItem.getTargetContent());
        uPSNotificationMessage.setTitle(insideNotificationItem.getTitle());
        uPSNotificationMessage.setContent(insideNotificationItem.getContent());
        uPSNotificationMessage.setNotifyType(insideNotificationItem.getNotifyType());
        uPSNotificationMessage.setPurePicUrl(insideNotificationItem.getPurePicUrl());
        uPSNotificationMessage.setIconUrl(insideNotificationItem.getIconUrl());
        uPSNotificationMessage.setCoverUrl(insideNotificationItem.getCoverUrl());
        uPSNotificationMessage.setSkipContent(insideNotificationItem.getSkipContent());
        uPSNotificationMessage.setSkipType(insideNotificationItem.getSkipType());
        uPSNotificationMessage.setShowTime(insideNotificationItem.isShowTime());
        uPSNotificationMessage.setMsgId(insideNotificationItem.getMsgId());
        uPSNotificationMessage.setParams(insideNotificationItem.getParams());
        uPSNotificationMessage.setExtentStatus(insideNotificationItem.getExtentStatus());
        uPSNotificationMessage.setCustomValue(insideNotificationItem.getCustomValue());
        return uPSNotificationMessage;
    }

    public static String b(InsideNotificationItem insideNotificationItem) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(insideNotificationItem.getTargetType());
        jSONArray.put(insideNotificationItem.getTargetContent());
        jSONArray.put(insideNotificationItem.getTitle());
        jSONArray.put(insideNotificationItem.getContent());
        jSONArray.put(insideNotificationItem.getNotifyType());
        jSONArray.put(insideNotificationItem.getPurePicUrl());
        jSONArray.put(insideNotificationItem.getIconUrl());
        jSONArray.put(insideNotificationItem.getCoverUrl());
        jSONArray.put(insideNotificationItem.getSkipContent());
        jSONArray.put(insideNotificationItem.getSkipType());
        jSONArray.put(insideNotificationItem.isShowTime());
        if (insideNotificationItem.getParams() != null) {
            jSONArray.put(new JSONObject(insideNotificationItem.getParams()));
        } else {
            jSONArray.put("{}");
        }
        jSONArray.put(insideNotificationItem.getAppType());
        jSONArray.put(insideNotificationItem.getReactPackage());
        jSONArray.put(insideNotificationItem.isShowBigPicOnMobileNet());
        jSONArray.put(insideNotificationItem.getSuitReactVersion());
        jSONArray.put(insideNotificationItem.getMessageType());
        jSONArray.put(insideNotificationItem.getIsMacroReplace());
        jSONArray.put(insideNotificationItem.getAdClickCheckUrl());
        jSONArray.put(insideNotificationItem.getCompatibleType());
        jSONArray.put(insideNotificationItem.getInnerPriority());
        jSONArray.put(insideNotificationItem.getDisplayStyle());
        jSONArray.put(insideNotificationItem.isNoShowOnForeground());
        jSONArray.put(insideNotificationItem.getExtentStatus());
        jSONArray.put(insideNotificationItem.getCustomValue());
        jSONArray.put(insideNotificationItem.getMessageBizType());
        jSONArray.put(insideNotificationItem.getWindowPeriod());
        return jSONArray.toString();
    }

    public static InsideNotificationItem a(String str) {
        InsideNotificationItem insideNotificationItem = new InsideNotificationItem();
        try {
        } catch (JSONException e) {
            t.a("MessageConvertUtil", "notify msg pack to obj error", e);
        }
        if (TextUtils.isEmpty(str)) {
            t.a("MessageConvertUtil", "notify msg pack to obj is null");
            return null;
        }
        JSONArray jSONArray = new JSONArray(str);
        insideNotificationItem.setTargetType(JSONArrayProtectorUtils.getInt(jSONArray, 0));
        insideNotificationItem.setTragetContext(JSONArrayProtectorUtils.getString(jSONArray, 1));
        insideNotificationItem.setTitle(JSONArrayProtectorUtils.getString(jSONArray, 2));
        insideNotificationItem.setContent(JSONArrayProtectorUtils.getString(jSONArray, 3));
        insideNotificationItem.setNotifyType(JSONArrayProtectorUtils.getInt(jSONArray, 4));
        insideNotificationItem.setPurePicUrl(JSONArrayProtectorUtils.getString(jSONArray, 5));
        insideNotificationItem.setIconUrl(JSONArrayProtectorUtils.getString(jSONArray, 6));
        insideNotificationItem.setCoverUrl(JSONArrayProtectorUtils.getString(jSONArray, 7));
        insideNotificationItem.setSkipContent(JSONArrayProtectorUtils.getString(jSONArray, 8));
        insideNotificationItem.setSkipType(JSONArrayProtectorUtils.getInt(jSONArray, 9));
        insideNotificationItem.setShowTime(JSONArrayProtectorUtils.getBoolean(jSONArray, 10));
        if (jSONArray.length() > 11) {
            insideNotificationItem.setParams(q.a(new JSONObject(JSONArrayProtectorUtils.getString(jSONArray, 11))));
        }
        if (jSONArray.length() > 15) {
            insideNotificationItem.setAppType(JSONArrayProtectorUtils.getInt(jSONArray, 12));
            insideNotificationItem.setReactPackage(JSONArrayProtectorUtils.getString(jSONArray, 13));
            insideNotificationItem.setIsShowBigPicOnMobileNet(JSONArrayProtectorUtils.getBoolean(jSONArray, 14));
            insideNotificationItem.setSuitReactVersion(JSONArrayProtectorUtils.getString(jSONArray, 15));
        }
        if (jSONArray.length() > 16) {
            insideNotificationItem.setMessageType(JSONArrayProtectorUtils.getInt(jSONArray, 16));
        }
        if (jSONArray.length() > 18) {
            insideNotificationItem.setIsMacroReplace(JSONArrayProtectorUtils.getInt(jSONArray, 17));
            insideNotificationItem.setAdClickCheckUrl(JSONArrayProtectorUtils.getString(jSONArray, 18));
        }
        if (jSONArray.length() > 19) {
            insideNotificationItem.setCompatibleType(JSONArrayProtectorUtils.getInt(jSONArray, 19));
        }
        if (jSONArray.length() > 20) {
            insideNotificationItem.setInnerPriority(JSONArrayProtectorUtils.getInt(jSONArray, 20));
        }
        if (jSONArray.length() > 21) {
            insideNotificationItem.setDisplayStyle(JSONArrayProtectorUtils.getInt(jSONArray, 21));
        }
        if (jSONArray.length() > 22 && JSONArrayProtectorUtils.getBoolean(jSONArray, 22)) {
            insideNotificationItem.noShowOnForeground();
        }
        if (jSONArray.length() > 24) {
            insideNotificationItem.setExtentStatus(JSONArrayProtectorUtils.getInt(jSONArray, 23));
            insideNotificationItem.setCustomValue(JSONArrayProtectorUtils.getString(jSONArray, 24));
        }
        if (jSONArray.length() > 26) {
            insideNotificationItem.setMessageBizType(JSONArrayProtectorUtils.getInt(jSONArray, 25));
            insideNotificationItem.setWindowPeriod(JSONArrayProtectorUtils.getString(jSONArray, 26));
            return insideNotificationItem;
        }
        return insideNotificationItem;
    }
}
