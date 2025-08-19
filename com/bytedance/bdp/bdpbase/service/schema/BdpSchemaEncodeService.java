package com.bytedance.bdp.bdpbase.service.schema;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpSchemaEncodeService extends IBdpService {
    String generateUniqId(String str);

    void sendMpSchemaEncodeResultEvent(SchemaInfo schemaInfo, SchemaActionEnum schemaActionEnum, String str, boolean z, JSONObject jSONObject);

    public static final class DefaultImpls {
        public static /* synthetic */ void sendMpSchemaEncodeResultEvent$default(BdpSchemaEncodeService bdpSchemaEncodeService, SchemaInfo schemaInfo, SchemaActionEnum schemaActionEnum, String str, boolean z, JSONObject jSONObject, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    z = false;
                }
                if ((i & 16) != 0) {
                    jSONObject = null;
                }
                bdpSchemaEncodeService.sendMpSchemaEncodeResultEvent(schemaInfo, schemaActionEnum, str, z, jSONObject);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMpSchemaEncodeResultEvent");
        }
    }
}
