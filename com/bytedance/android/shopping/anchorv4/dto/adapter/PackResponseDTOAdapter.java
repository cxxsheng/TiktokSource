package com.bytedance.android.shopping.anchorv4.dto.adapter;

import X.C0D4A;
import X.C0DZH;
import X.C337140D3l;
import X.C345780DaH;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PackResponseDTOAdapter extends TypeAdapter<PackResponseDTO> {
    public final Gson LIZ;
    public final TypeAdapter<PackResponseDTO> LIZIZ;
    public final PackTypeAdapterHelper LIZJ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final PackResponseDTO LIZIZ(JsonReader jsonReader) {
        Integer numLIZLLL = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        jsonReader.beginObject();
        String strLJII = "";
        String strLJII2 = "";
        int iIntValue = 0;
        boolean zBooleanValue = false;
        Integer numLIZLLL2 = null;
        PackParsedDTO packParsedDTO = null;
        PromotionLogPbData promotionLogPbData = null;
        String strLJII3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1097344819:
                        if (!strNextName.equals("log_pb")) {
                            break;
                        } else {
                            promotionLogPbData = (PromotionLogPbData) C0DZH.LJI(jsonReader, new ALambdaS838S0100000_7(jsonReader, 370));
                            break;
                        }
                    case -891699686:
                        if (!strNextName.equals("status_code")) {
                            break;
                        } else {
                            Integer numLIZLLL3 = C0DZH.LIZLLL(jsonReader);
                            if (numLIZLLL3 != null) {
                                iIntValue = numLIZLLL3.intValue();
                                break;
                            } else {
                                iIntValue = 0;
                                break;
                            }
                        }
                    case -62025539:
                        if (!strNextName.equals("chunk_count")) {
                            break;
                        } else {
                            numLIZLLL = C0DZH.LIZLLL(jsonReader);
                            break;
                        }
                    case -56530816:
                        if (!strNextName.equals("chunk_index")) {
                            break;
                        } else {
                            numLIZLLL2 = C0DZH.LIZLLL(jsonReader);
                            break;
                        }
                    case 3351639:
                        if (!strNextName.equals("mini")) {
                            break;
                        } else {
                            Boolean boolLIZIZ = C0DZH.LIZIZ(jsonReader);
                            if (boolLIZIZ != null) {
                                zBooleanValue = boolLIZIZ.booleanValue();
                                break;
                            } else {
                                zBooleanValue = false;
                                break;
                            }
                        }
                    case 248339892:
                        if (!strNextName.equals("status_msg")) {
                            break;
                        } else {
                            strLJII2 = C0DZH.LJII(jsonReader);
                            if (strLJII2 != null) {
                                break;
                            } else {
                                strLJII2 = "";
                                break;
                            }
                        }
                    case 954925063:
                        if (!strNextName.equals("message")) {
                            break;
                        } else {
                            strLJII = C0DZH.LJII(jsonReader);
                            if (strLJII != null) {
                                break;
                            } else {
                                strLJII = "";
                                break;
                            }
                        }
                    case 985309939:
                        if (!strNextName.equals("bdturing")) {
                            break;
                        } else {
                            strLJII3 = C0DZH.LJII(jsonReader);
                            break;
                        }
                    case 1962741657:
                        if (!strNextName.equals("promotion_v3")) {
                            break;
                        } else {
                            packParsedDTO = (PackParsedDTO) C0DZH.LJI(jsonReader, new ALambdaS532S0200000_7(jsonReader, this, 70));
                            break;
                        }
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        PackResponseDTO packResponseDTO = new PackResponseDTO();
        packResponseDTO.setStatusCode(iIntValue);
        packResponseDTO.setMessage(strLJII);
        packResponseDTO.setStatusMsg(strLJII2);
        packResponseDTO.setMini(zBooleanValue);
        packResponseDTO.setChunkCount(numLIZLLL);
        packResponseDTO.setChunkIndex(numLIZLLL2);
        packResponseDTO.setParsedDTO(packParsedDTO);
        packResponseDTO.setLogPb(promotionLogPbData);
        packResponseDTO.setBdturing(strLJII3);
        return packResponseDTO;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO, com.google.gson.JsonElement] */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final PackResponseDTO com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) throws JSONException, IOException {
        boolean z;
        PackResponseDTO packResponseDTOLIZIZ;
        int i;
        int i2;
        String imprId;
        if (this == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
        }
        PackResponseDTO packResponseDTOLIZIZ2 = null;
        String message = null;
        if (jsonReader == null) {
            return null;
        }
        int iIntValue = 1;
        int iIntValue2 = 0;
        if (C337140D3l.LIZIZ.LJIILJJIL() == 3) {
            z = true;
        } else {
            z = false;
        }
        String strLIZ = "java/lang/Exception";
        if (z) {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            C345780DaH.LIZ(jsonReader, jsonWriter);
            jsonWriter.close();
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Pair pair = TuplesKt.to(new JsonReader(new StringReader(string)), new JsonReader(new StringReader(string)));
            JsonReader jsonReader2 = (JsonReader) pair.getFirst();
            JsonReader jsonReader3 = (JsonReader) pair.getSecond();
            PackResponseDTO packResponseDTOCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ = this.LIZIZ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader2);
            try {
                packResponseDTOLIZIZ = LIZIZ(jsonReader3);
                e = null;
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.dt.ada.PackResponseDTOAdapter", "dif", "java/lang/Exception", ProfileManager.VERSION);
                C0D4A.LIZ("read pack manually diff", e);
                packResponseDTOLIZIZ = null;
            }
            String json = GsonProtectorUtils.toJson(this.LIZ, packResponseDTOCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___);
            String json2 = GsonProtectorUtils.toJson(this.LIZ, packResponseDTOLIZIZ);
            try {
                JsonElement jsonElement = (JsonElement) this.LIZ.fromJson(json, JsonElement.class);
                JsonElement jsonElement2 = (JsonElement) this.LIZ.fromJson(json2, JsonElement.class);
                Intrinsics.checkNotNull(jsonElement);
                Intrinsics.checkNotNull(jsonElement2);
                strLIZ = LIZ(jsonElement, jsonElement2, "");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.dt.ada.PackResponseDTOAdapter", "dif", strLIZ, ProfileManager.VERSION);
                strLIZ = null;
            }
            if (strLIZ == null) {
                i = 1;
            } else {
                i = 0;
            }
            ECEventService eCEventService = ECEventService.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.put("EVENT_FUNCTION_FEATURE", "TEMAI_MONITOR");
            jSONObject.put("has_diff", i ^ 1);
            if (strLIZ != null) {
                jSONObject.put("diff_result", strLIZ);
            }
            if (packResponseDTOCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ != null) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("has_old_result", i2);
            if (packResponseDTOCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ != null) {
                Integer chunkIndex = packResponseDTOCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___.getChunkIndex();
                if (chunkIndex != null) {
                    iIntValue2 = chunkIndex.intValue();
                }
                jSONObject.put("chunk_index", iIntValue2);
                Integer chunkCount = packResponseDTOCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___.getChunkCount();
                if (chunkCount != null) {
                    iIntValue = chunkCount.intValue();
                }
                jSONObject.put("chunk_count", iIntValue);
                PromotionLogPbData logPb = packResponseDTOCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                jSONObject.put("log_id", imprId);
            }
            if (i == 0) {
                if (e != null) {
                    message = e.getMessage();
                }
                jSONObject.put("read_error", message);
            }
            eCEventService.logV3("ec_pdp_res_parse_diff", jSONObject);
            return packResponseDTOCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___;
        }
        try {
            packResponseDTOLIZIZ2 = LIZIZ(jsonReader);
            return packResponseDTOLIZIZ2;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.anc1.dt.ada.PackResponseDTOAdapter", "rea", "java/lang/Exception", ProfileManager.VERSION);
            C0D4A.LIZ("read pack manually", e3);
            ECExceptionMonitor.ensureNotReachHere(e3);
            return packResponseDTOLIZIZ2;
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, PackResponseDTO packResponseDTO) {
        this.LIZIZ.write(jsonWriter, packResponseDTO);
    }

    public PackResponseDTOAdapter(Gson gson, TypeAdapter<PackResponseDTO> delegate) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = gson;
        this.LIZIZ = delegate;
        this.LIZJ = new PackTypeAdapterHelper(gson);
    }

    public static String LIZ(JsonElement jsonElement, JsonElement jsonElement2, String str) {
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        if (jsonElement.isJsonObject() && jsonElement2.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            JsonObject asJsonObject2 = jsonElement2.getAsJsonObject();
            Set<String> setKeySet = asJsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            Set<String> setKeySet2 = asJsonObject2.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "keySet(...)");
            for (String str2 : SetsKt___SetsKt.plus((Set) setKeySet, (Iterable) setKeySet2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('.');
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                JsonElement jsonElement5 = asJsonObject.get(str2);
                JsonElement jsonElement6 = asJsonObject2.get(str2);
                if (jsonElement5 == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Missing key '");
                    sb2.append(strRelease);
                    sb2.append("' in old object");
                    return StringBuilderCache.release(sb2);
                }
                if (jsonElement6 == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Missing key '");
                    sb3.append(strRelease);
                    sb3.append("' in new object");
                    return StringBuilderCache.release(sb3);
                }
                String strLIZ = LIZ(jsonElement5, jsonElement6, strRelease);
                if (strLIZ != null) {
                    return strLIZ;
                }
            }
        } else if (jsonElement.isJsonArray() && jsonElement2.isJsonArray()) {
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            JsonArray asJsonArray2 = jsonElement2.getAsJsonArray();
            int iMax = Math.max(asJsonArray.size(), asJsonArray2.size());
            for (int i = 0; i < iMax; i++) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str);
                sb4.append('[');
                sb4.append(i);
                sb4.append(']');
                String strRelease2 = StringBuilderCache.release(sb4);
                if (i < asJsonArray.size()) {
                    jsonElement3 = asJsonArray.get(i);
                } else {
                    jsonElement3 = null;
                }
                if (i < asJsonArray2.size()) {
                    jsonElement4 = asJsonArray2.get(i);
                } else {
                    jsonElement4 = null;
                }
                if (jsonElement3 == null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Missing element at ");
                    sb5.append(strRelease2);
                    sb5.append(" in old array");
                    return StringBuilderCache.release(sb5);
                }
                if (jsonElement4 == null) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Missing element at ");
                    sb6.append(strRelease2);
                    sb6.append(" in new array");
                    return StringBuilderCache.release(sb6);
                }
                String strLIZ2 = LIZ(jsonElement3, jsonElement4, strRelease2);
                if (strLIZ2 != null) {
                    return strLIZ2;
                }
            }
        } else if (!Intrinsics.areEqual(jsonElement, jsonElement2)) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Value mismatch at '");
            sb7.append(str);
            sb7.append("': ");
            sb7.append(jsonElement);
            sb7.append(" != ");
            sb7.append(jsonElement2);
            return StringBuilderCache.release(sb7);
        }
        return null;
    }
}
