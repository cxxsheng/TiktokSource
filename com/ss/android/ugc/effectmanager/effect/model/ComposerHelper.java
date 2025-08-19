package com.ss.android.ugc.effectmanager.effect.model;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.utils.CollectionUtil;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ComposerHelper {
    public static List<String> serverURLs = new ArrayList();

    public static List<String> getServerUrls() {
        return serverURLs;
    }

    public static void setServerUrls(List<String> list) {
        serverURLs = list;
    }

    public static int versionCompare(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i = 0;
        while (i < strArrSplit.length && i < strArrSplit2.length && strArrSplit[i].equals(strArrSplit2[i])) {
            i++;
        }
        if (i < strArrSplit.length && i < strArrSplit2.length) {
            return Integer.signum(Integer.valueOf(strArrSplit[i]).compareTo(Integer.valueOf(strArrSplit2[i])));
        }
        return Integer.signum(strArrSplit.length - strArrSplit2.length);
    }

    public static ComposerNode parseComposerMaterial(String str, String str2, String str3) {
        FileUtils fileUtils = FileUtils.INSTANCE;
        new StringBuilder();
        String str4 = File.separator;
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(new JSONObject(fileUtils.getFileContent(O.C(str, str4, "config.json"))), "effect"), "Link");
            if (jSONArray.length() <= 0) {
                return null;
            }
            String string = JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, 0), AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            if (!JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, 0), "type").toLowerCase().equals("composer")) {
                return null;
            }
            new StringBuilder();
            JSONObject jSONObject = new JSONObject(fileUtils.getFileContent(O.C(str, str4, string, "content.json")));
            ComposerNode composerNode = new ComposerNode();
            composerNode.tag_name = "root";
            composerNode.UI_name = "Composer";
            composerNode.type = 4;
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, MiPushMessage.KEY_CONTENT);
            composerNode.children = new ArrayList();
            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "nodes");
            for (int i = 0; i < jSONArray2.length(); i++) {
                ComposerNode composerNode2 = parseComposerNode(JSONArrayProtectorUtils.getJSONObject(jSONArray2, i), str2, str3);
                if (composerNode2 != null) {
                    composerNode2.parent = composerNode;
                }
                composerNode.children.add(composerNode2);
            }
            return composerNode;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.ef.mo.ComposerHelper", "parseComposerMaterial", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static ComposerNode parseComposerNode(JSONObject jSONObject, String str, String str2) {
        try {
            ComposerNode composerNode = new ComposerNode();
            composerNode.type = JSONObjectProtectorUtils.getInt(jSONObject, "type");
            composerNode.file = jSONObject.optString("file", "");
            if (!CollectionUtil.isListEmpty(getServerUrls())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getServerUrls().get(0));
                sb.append(jSONObject.optString("icon", null));
                composerNode.icon = StringBuilderCache.release(sb);
                composerNode.UI_name = jSONObject.optString("UI_name", null);
                composerNode.tag_name = JSONObjectProtectorUtils.getString(jSONObject, "tag_name");
                composerNode.default_value = (float) jSONObject.optDouble("default_value", 0.0d);
                composerNode.min_value = (float) jSONObject.optDouble("min_value", 0.0d);
                composerNode.max_value = (float) jSONObject.optDouble("max_value", 0.0d);
                composerNode.switch_mode = jSONObject.optInt("switch_mode", 0);
                if (jSONObject.has("nodes")) {
                    composerNode.children = new ArrayList();
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "nodes");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        ComposerNode composerNode2 = parseComposerNode(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), str, str2);
                        if (composerNode2 != null) {
                            composerNode2.parent = composerNode;
                            composerNode.children.add(composerNode2);
                        }
                    }
                    if (composerNode.children.size() == 0 || (composerNode.children.size() == 1 && composerNode.children.get(0).type == -1)) {
                        return null;
                    }
                } else {
                    List<String> serverUrls = getServerUrls();
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : serverUrls) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str3);
                        sb2.append(composerNode.file);
                        arrayList.add(StringBuilderCache.release(sb2));
                    }
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(arrayList);
                    urlModel.setUri(composerNode.file);
                    Effect effect = new Effect();
                    effect.setFileUrl(urlModel);
                    effect.setId(composerNode.file);
                    effect.setEffectId(composerNode.file);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str2);
                    String str4 = File.separator;
                    sb3.append(str4);
                    sb3.append(effect.getId());
                    sb3.append(".zip");
                    effect.setZipPath(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str2);
                    sb4.append(str4);
                    sb4.append(effect.getId());
                    effect.setUnzipPath(StringBuilderCache.release(sb4));
                    composerNode.effect = effect;
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_info");
                    String strOptString = "0";
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("version", "0");
                    }
                    if (versionCompare(str, strOptString) < 0) {
                        return null;
                    }
                }
                return composerNode;
            }
            throw new IllegalArgumentException("serverURLs list is empty, call setServerUrls first.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.ef.mo.ComposerHelper", "parseComposerNode", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
