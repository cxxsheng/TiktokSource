package com.bytedance.user.engagement.service;

import X.C0I0E;
import X.C0I0F;
import X.C0I0G;
import X.C0I0H;
import X.C0I0L;
import X.C404620Fmz;
import X.C463140HzB;
import X.C463400Hzb;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.user.engagement.service.model.ReportAction;
import com.bytedance.user.engagement.service.model.ServiceCard;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface SysSuggestionService {
    void clearPicCache(String str, List<String> list);

    void convertPicUrlToUri(String str, String str2, C0I0H c0i0h);

    String convertUriWithCardInfo(ServiceCard serviceCard, String str);

    void dispatchCardClick(Uri uri, Bundle bundle);

    void donation(JSONArray jSONArray, C0I0E c0i0e);

    JSONObject getCardSuggestionDonationData(HashMap<String, String> map);

    String getSecUid();

    void init();

    boolean isServiceEnable(String str);

    boolean isSysSuggestionEnable(SuggestionType suggestionType);

    void onSysSuggestionClick(String str, JSONObject jSONObject);

    void reportSysSuggestionAction(ReportAction reportAction, Uri uri, JSONObject jSONObject);

    C0I0L requestCardShowData(C463400Hzb c463400Hzb);

    void sendEvent(C404620Fmz c404620Fmz);

    void setServiceCardConfiguration(C0I0G c0i0g);

    void startSuggestion(C463140HzB c463140HzB, boolean z);

    void updateCardUIData(ServiceCard serviceCard, JSONObject jSONObject, boolean z);

    public enum SuggestionType {
        HW_XIAOYI(1),
        Unknown(0),
        OPPO_SYS(2);

        public static final C0I0F Companion = new Object() { // from class: X.0I0F
        };
        public final int value;

        public final int getValue() {
            return this.value;
        }

        SuggestionType(int i) {
            this.value = i;
        }
    }
}
