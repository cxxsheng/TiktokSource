package com.ss.android.ugc.push.permission_dialog;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.permission.boot.GoogleCustomSysAlertDialogStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.awemepushapi.FestivalRewardInfo;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PushPermissionGuideResponse extends BaseResponse implements IPushPermissionGuideData {
    public Map<String, Object> b;
    public PermissionScene g;
    public PushGuideMessage i;
    public JSONObject j;

    /* renamed from: m, reason: collision with root package name */
    public GoogleCustomSysAlertDialogStatus f14082m;

    @SerializedName("data")
    public final Map<String, Object> a = new HashMap();
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "default";
    public boolean h = true;
    public int k = -1;
    public boolean l = true;

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final void LJJ() {
        this.l = false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final void LJJLIIIJL() {
        this.k = 1;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final PermissionScene LJII() {
        return this.g;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJIILIIL() {
        return this.e;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJIIZILJ() {
        return this.f;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final JSONObject LJJIJIIJIL() {
        return this.j;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final boolean LJJIZ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final Map<String, Object> getData() {
        Map<String, Object> map = this.a;
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJIIIIZZ() {
        Object obj;
        String string;
        Map<String, Object> extraData = getExtraData();
        if (extraData == null || (obj = extraData.get("single_scene")) == null || (string = obj.toString()) == null) {
            return this.d;
        }
        return string;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJIILL() {
        Object obj;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj = extraData.get("sys_dialog_title")) != null) {
            return obj.toString();
        }
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final ArrayList<String> LJJIIZI() {
        Object obj;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj = extraData.get("sys_dialog_title_highlight_color")) != null && (obj instanceof ArrayList)) {
            return (ArrayList) obj;
        }
        return new ArrayList<>();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJJIJIL() {
        Object obj;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj = extraData.get("negative_btn_text")) != null) {
            return obj.toString();
        }
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final boolean LJJJ() {
        String string;
        Object obj;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj = extraData.get("subscribe_dialog_params")) != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        return !TextUtils.isEmpty(string);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJJJIL() {
        Object obj;
        String string;
        Map<String, Object> extraData = getExtraData();
        if (extraData == null || (obj = extraData.get("event_type")) == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJJJJI() {
        Object obj;
        String string;
        Map<String, Object> extraData = getExtraData();
        if (extraData == null || (obj = extraData.get("sys_dialog_style")) == null || (string = obj.toString()) == null) {
            return ProfileManager.VERSION;
        }
        return string;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final ArrayList<String> LJJJJLL() {
        Object obj;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj = extraData.get("sys_dialog_title_highlight")) != null && (obj instanceof ArrayList)) {
            return (ArrayList) obj;
        }
        return new ArrayList<>();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJJLIIIJJI() {
        Object obj;
        String string;
        Map<String, Object> extraData = getExtraData();
        if (extraData == null || (obj = extraData.get("incentive_type")) == null || (string = obj.toString()) == null) {
            return "not_incentive";
        }
        return string;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String getEnterFrom() {
        String scene;
        String str = this.c;
        if (str.length() == 0) {
            PermissionScene permissionScene = this.g;
            if (permissionScene == null || (scene = permissionScene.getScene()) == null) {
                return "";
            }
            return scene;
        }
        return str;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String getPositiveBtnText() {
        Object obj;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj = extraData.get("positive_btn_text")) != null) {
            return obj.toString();
        }
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String getSender() {
        String str;
        Object obj = getData().get("sender");
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "2";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"data\": ");
        sb.append(this.a);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final long LJFF() {
        Long l;
        long jLongValue = -1;
        try {
            Object obj = getData().get("id");
            if ((obj instanceof Long) && (l = (Long) obj) != null) {
                jLongValue = l.longValue();
                return jLongValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.pus3", "grulid", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jLongValue;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final boolean LJJJLL() {
        String string;
        Object obj;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj = extraData.get("push_guide_google_dialog_enable")) != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, ProfileManager.VERSION) && this.l) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final int LJJJLZIJ() {
        Integer num;
        int iIntValue = -1;
        try {
            Object obj = getData().get("push_show_type");
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                iIntValue = num.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.pus3", "gpussty", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return iIntValue;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String getContent() {
        String string;
        Object obj;
        String string2;
        Map<String, Object> extraData = getExtraData();
        if (extraData == null || (obj = extraData.get("text")) == null || (string2 = obj.toString()) == null || string2.length() == 0) {
            Object obj2 = getData().get("text");
            if (obj2 == null || (string = obj2.toString()) == null) {
                return "";
            }
            return string;
        }
        return string2;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final Map<String, Object> getExtraData() {
        Object obj;
        if (this.b == null && (obj = getData().get("extra_str")) != null) {
            try {
                Object objFromJson = new GsonBuilder().create().fromJson(obj.toString(), Map.class);
                Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                this.b = TypeIntrinsics.asMutableMap(objFromJson);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.pus3", "gexd", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return this.b;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final long getGroupId() {
        Long l;
        long jLongValue = -1;
        try {
            Object obj = getData().get("group_id");
            if ((obj instanceof Long) && (l = (Long) obj) != null) {
                jLongValue = l.longValue();
                return jLongValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.pus3", "ggrid", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jLongValue;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String getImageUrl() {
        Object obj;
        String string;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj = extraData.get("image_url")) != null && (string = obj.toString()) != null && string.length() != 0) {
            return string;
        }
        Object obj2 = getData().get("image_url");
        if (obj2 == null) {
            return null;
        }
        return obj2.toString();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String getTitle() {
        String string;
        Object obj;
        String string2;
        Map<String, Object> extraData = getExtraData();
        if (extraData == null || (obj = extraData.get(MiPushMessage.KEY_TITLE)) == null || (string2 = obj.toString()) == null || string2.length() == 0) {
            Object obj2 = getData().get(MiPushMessage.KEY_TITLE);
            if (obj2 == null || (string = obj2.toString()) == null) {
                return "";
            }
            return string;
        }
        return string2;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final PushGuideMessage LIZIZ() {
        Object obj;
        double dLongValue;
        Long l;
        if (this.i == null && (obj = getData().get("extra_str")) != null) {
            try {
                PushGuideMessage pushGuideMessage = (PushGuideMessage) new GsonBuilder().create().fromJson(obj.toString(), PushGuideMessage.class);
                this.i = pushGuideMessage;
                if (pushGuideMessage != null) {
                    Object obj2 = getData().get("group_id");
                    if ((obj2 instanceof Long) && (l = (Long) obj2) != null) {
                        dLongValue = l.longValue();
                    } else {
                        dLongValue = 0.0d;
                    }
                    pushGuideMessage.setGroupId(dLongValue);
                }
                PushGuideMessage pushGuideMessage2 = this.i;
                if (pushGuideMessage2 != null) {
                    pushGuideMessage2.setExtraStr(obj.toString());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.pus3", "gpusgume", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return this.i;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final int LJJIIZ() {
        Object obj;
        int iIntValue;
        int i = this.k;
        if (i != -1) {
            return i;
        }
        Map<String, Object> extraData = getExtraData();
        if (extraData != null) {
            obj = extraData.get("target_landing_type");
        } else {
            obj = null;
        }
        try {
            if (obj instanceof Number) {
                int iIntValue2 = ((Number) obj).intValue();
                this.k = iIntValue2;
                return iIntValue2;
            }
            if (!(obj instanceof String)) {
                return 0;
            }
            Integer num = NumberOperationKt.toInt(obj);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.k = iIntValue;
            return iIntValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pus3", "gtarlanty", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJJIJL() {
        String string;
        FestivalRewardInfo festivalRewardInfo;
        Object obj;
        Object obj2;
        Map<String, Object> extraData = getExtraData();
        if (extraData != null && (obj2 = extraData.get("festival_reward_info")) != null) {
            string = obj2.toString();
        } else {
            string = null;
        }
        boolean z = false;
        if (string != null && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "dynamic_animator_config_str", false, 2, (Object) null)) {
            z = true;
        }
        if (z) {
            try {
                festivalRewardInfo = (FestivalRewardInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), string, FestivalRewardInfo.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pus3", "getAnimatorConfigStr", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                festivalRewardInfo = null;
            }
            if (festivalRewardInfo == null) {
                return null;
            }
            return festivalRewardInfo.getAnimatorConfigStr();
        }
        Map<String, Object> extraData2 = getExtraData();
        if (extraData2 == null || (obj = extraData2.get("dynamic_animator_config_str")) == null) {
            return null;
        }
        return obj.toString();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final String LJJLIIIJILLIZJL() throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> extraData = getExtraData();
        Map map = null;
        if (extraData != null) {
            obj = extraData.get("ttpush_event_extra");
        } else {
            obj = null;
        }
        if (TypeIntrinsics.isMutableMap(obj)) {
            map = (Map) obj;
        }
        if (map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pus3", "gttpuseex", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f A[Catch: Exception -> 0x00d4, TryCatch #0 {Exception -> 0x00d4, blocks: (B:3:0x000e, B:5:0x0014, B:8:0x001e, B:9:0x0047, B:11:0x004d, B:13:0x0055, B:14:0x0058, B:16:0x0068, B:17:0x006c, B:19:0x007d, B:31:0x00ae, B:22:0x0086, B:25:0x008f, B:27:0x0097, B:28:0x00a5, B:32:0x00bc, B:34:0x00c4, B:18:0x006f), top: B:39:0x000e }] */
    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData> getLayoutInfo() {
        /*
            r7 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            X.101d r0 = new X.101d
            r0.<init>()
            java.lang.reflect.Type r3 = r0.getType()
            java.util.Map r1 = r7.getExtraData()     // Catch: java.lang.Exception -> Ld4
            if (r1 == 0) goto L1b
            java.lang.String r0 = "layout_info"
            java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Exception -> Ld4
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto Le9
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> Ld4
            java.lang.Object r3 = r1.fromJson(r0, r3)     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Exception -> Ld4
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch: java.lang.Exception -> Ld4
            com.google.gson.JsonParser r1 = new com.google.gson.JsonParser     // Catch: java.lang.Exception -> Ld4
            r1.<init>()     // Catch: java.lang.Exception -> Ld4
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Exception -> Ld4
            com.google.gson.JsonElement r0 = r1.parse(r0)     // Catch: java.lang.Exception -> Ld4
            com.google.gson.JsonArray r2 = r0.getAsJsonArray()     // Catch: java.lang.Exception -> Ld4
            java.util.Iterator r6 = r3.iterator()     // Catch: java.lang.Exception -> Ld4
            r3 = 0
        L47:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Exception -> Ld4
            if (r0 == 0) goto Le9
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Exception -> Ld4
            int r4 = r3 + 1
            if (r3 >= 0) goto L58
            kotlin.collections.CollectionsKt.throwIndexOverflow()     // Catch: java.lang.Exception -> Ld4
        L58:
            com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData r1 = (com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData) r1     // Catch: java.lang.Exception -> Ld4
            com.google.gson.JsonElement r0 = r2.get(r3)     // Catch: java.lang.Exception -> Ld4
            com.google.gson.JsonObject r3 = r0.getAsJsonObject()     // Catch: java.lang.Exception -> Ld4
            java.lang.String r1 = r1.getType()     // Catch: java.lang.Exception -> Ld4
            if (r1 == 0) goto L6f
            int r0 = r1.hashCode()     // Catch: java.lang.Exception -> Ld4
            switch(r0) {
                case -1010136971: goto Lbc;
                case 3344108: goto La5;
                case 3556653: goto L8f;
                case 3619493: goto L86;
                case 100313435: goto L7d;
                default: goto L6f;
            }     // Catch: java.lang.Exception -> Ld4
        L6f:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> Ld4
            java.lang.Class<com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData> r0 = com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData.class
            java.lang.Object r0 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> Ld4
            r5.add(r0)     // Catch: java.lang.Exception -> Ld4
            goto Ld1
        L7d:
            java.lang.String r0 = "image"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> Ld4
            if (r0 != 0) goto Lae
            goto L6f
        L86:
            java.lang.String r0 = "view"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> Ld4
            if (r0 != 0) goto Lae
            goto L6f
        L8f:
            java.lang.String r0 = "text"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> Ld4
            if (r0 == 0) goto L6f
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> Ld4
            java.lang.Class<com.ss.android.ugc.awemepushapi.dynamic.PushDynamicTextData> r0 = com.ss.android.ugc.awemepushapi.dynamic.PushDynamicTextData.class
            java.lang.Object r0 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> Ld4
            r5.add(r0)     // Catch: java.lang.Exception -> Ld4
            goto Ld1
        La5:
            java.lang.String r0 = "mask"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> Ld4
            if (r0 != 0) goto Lae
            goto L6f
        Lae:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> Ld4
            java.lang.Class<com.ss.android.ugc.awemepushapi.dynamic.PushDynamicImageData> r0 = com.ss.android.ugc.awemepushapi.dynamic.PushDynamicImageData.class
            java.lang.Object r0 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> Ld4
            r5.add(r0)     // Catch: java.lang.Exception -> Ld4
            goto Ld1
        Lbc:
            java.lang.String r0 = "option"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> Ld4
            if (r0 == 0) goto L6f
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> Ld4
            java.lang.Class<com.ss.android.ugc.awemepushapi.dynamic.PushDynamicOptionData> r0 = com.ss.android.ugc.awemepushapi.dynamic.PushDynamicOptionData.class
            java.lang.Object r0 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> Ld4
            r5.add(r0)     // Catch: java.lang.Exception -> Ld4
        Ld1:
            r3 = r4
            goto L47
        Ld4:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.pus.per3.pus3"
            java.lang.String r2 = "getLayoutInfo"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "PushPermissionGuide"
            java.lang.String r0 = r4.toString()
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0)
        Le9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse.getLayoutInfo():java.util.ArrayList");
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionGuideData
    public final <T> T LJJIIJ(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Object obj = getData().get("extra_str");
        if (obj != null) {
            try {
                return (T) new GsonBuilder().create().fromJson(obj.toString(), (Class) cls);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.pus3", "gexd", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
