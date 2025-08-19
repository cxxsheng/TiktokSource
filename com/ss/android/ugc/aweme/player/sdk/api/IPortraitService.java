package com.ss.android.ugc.aweme.player.sdk.api;

import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IPortraitService {
    public static final IPortraitService EMPTY = new IPortraitService() { // from class: com.ss.android.ugc.aweme.player.sdk.api.IPortraitService.1
        @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
        public final /* synthetic */ void addGroupConfig(String str, List list) {
            CC.$default$addGroupConfig(this, str, list);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
        public final /* synthetic */ Map getGroupPortraits(String str) {
            return CC.$default$getGroupPortraits(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
        public final /* synthetic */ String getPortrait(String str) {
            return CC.$default$getPortrait(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
        public final /* synthetic */ Map getPortrait(String str, Map map) {
            return CC.$default$getPortrait(this, str, map);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
        public final /* synthetic */ JSONObject getPortraits() {
            return CC.$default$getPortraits(this);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
        public final /* synthetic */ JSONObject getServerPortraits() {
            return CC.$default$getServerPortraits(this);
        }

        public final String toString() {
            return "IPortraitService.EMPTY";
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
        public final /* synthetic */ void updatePortrait(String str, String str2) {
            CC.$default$updatePortrait(this, str, str2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IPortraitService
        public final /* synthetic */ void updatePortraits(JSONObject jSONObject) {
            CC.$default$updatePortraits(this, jSONObject);
        }
    };

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.IPortraitService$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
        public static void $default$addGroupConfig(IPortraitService iPortraitService, String str, List list) {
        }

        public static Map $default$getGroupPortraits(IPortraitService iPortraitService, String str) {
            return null;
        }

        public static String $default$getPortrait(IPortraitService iPortraitService, String str) {
            return null;
        }

        public static Map $default$getPortrait(IPortraitService iPortraitService, String str, Map map) {
            return null;
        }

        public static JSONObject $default$getPortraits(IPortraitService iPortraitService) {
            return null;
        }

        public static JSONObject $default$getServerPortraits(IPortraitService iPortraitService) {
            return null;
        }

        public static void $default$updatePortrait(IPortraitService iPortraitService, String str, String str2) {
        }

        public static void $default$updatePortraits(IPortraitService iPortraitService, JSONObject jSONObject) {
        }
    }

    void addGroupConfig(String str, List<String> list);

    Map<String, String> getGroupPortraits(String str);

    String getPortrait(String str);

    Map<String, String> getPortrait(String str, Map<String, String> map);

    JSONObject getPortraits();

    JSONObject getServerPortraits();

    void updatePortrait(String str, String str2);

    void updatePortraits(JSONObject jSONObject);
}
