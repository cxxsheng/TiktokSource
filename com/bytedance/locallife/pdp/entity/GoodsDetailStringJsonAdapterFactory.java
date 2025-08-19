package com.bytedance.locallife.pdp.entity;

import X.C1290770jaK;
import X.C1291010jai;
import X.C1291680jbn;
import X.C1294740jgj;
import X.C1916390zrO;
import X.InterfaceC1494380osj;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.Map;

/* loaded from: classes21.dex */
public class GoodsDetailStringJsonAdapterFactory implements TypeAdapterFactory {
    public final boolean a = C1294740jgj.LIZ();
    public final boolean b = C1294740jgj.LIZIZ();

    public static class Adapter<T> extends TypeAdapter<T> {
        public final Gson LIZ;
        public final TypeToken<T> LIZIZ;
        public final boolean LIZJ;
        public final boolean LIZLLL;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader jsonReader) {
            Object objFromJson;
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_DefaultDateTypeAdapter__read$___twin___(jsonReader);
            }
            int i = C1291010jai.LIZ[jsonReader.peek().ordinal()];
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    return GsonProtectorUtils.fromJson(this.LIZ, jsonReader, this.LIZIZ.getType());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strNextString = jsonReader.nextString();
                boolean z2 = false;
                try {
                    if (this.LIZJ) {
                        objFromJson = this.LIZ.fromJson(new C1290770jaK(strNextString), this.LIZIZ.getType());
                    } else if (this.LIZLLL) {
                        this.LIZ.fromJson(new C1290770jaK(strNextString), this.LIZIZ.getType());
                        objFromJson = this.LIZ.fromJson(strNextString, this.LIZIZ.getType());
                        Map mapLIZ = C1291680jbn.LIZ(this.LIZ);
                        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sonic diff result:");
                        sb.append(mapLIZ);
                        c1916390zrO.d("goods_detail_string_json_adapter", StringBuilderCache.release(sb));
                        if (mapLIZ != null && mapLIZ.size() > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("diffResult:");
                            sb2.append(mapLIZ);
                            c1916390zrO.e("goods_detail_string_json_adapter", StringBuilderCache.release(sb2));
                            InterfaceC1494380osj interfaceC1494380osjLJJLIIIJJI = HostServiceUtilsKt.LJJLIIIJJI();
                            Throwable th = new Throwable("diffResult not equal");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("goodsdetail sonic json diff error,diffResult:");
                            sb3.append(mapLIZ);
                            sb3.append("\ncontent:");
                            sb3.append(strNextString);
                            interfaceC1494380osjLJJLIIIJJI.ensureNotReachHere(th, StringBuilderCache.release(sb3));
                        }
                        z = false;
                        z2 = true;
                    } else {
                        objFromJson = this.LIZ.fromJson(strNextString, this.LIZIZ.getType());
                        z = false;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.pd.ent1.goo42", "com_bytedance_locallife_pdp_entity_GoodsDetailStringJsonAdapterFactory$Adapter__read$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    objFromJson = GsonProtectorUtils.fromJson(this.LIZ, strNextString, this.LIZIZ.getType());
                    InterfaceC1494380osj interfaceC1494380osjLJJLIIIJJI2 = HostServiceUtilsKt.LJJLIIIJJI();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("goodsdetail sonic json parse error:");
                    sb4.append(e.getMessage());
                    sb4.append(",content:");
                    sb4.append(strNextString);
                    interfaceC1494380osjLJJLIIIJJI2.ensureNotReachHere(e, StringBuilderCache.release(sb4));
                    C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("sonic parse error:");
                    sb5.append(e.getMessage());
                    c1916390zrO2.e("goods_detail_string_json_adapter", StringBuilderCache.release(sb5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    z = false;
                }
                C1916390zrO.LIZ.d("goods_detail_string_json_adapter", "goodsdetail parse useSimd:" + z + ",useSimdDiff:" + z2 + ",cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return objFromJson;
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, T t2) {
            jsonWriter.value(GsonProtectorUtils.toJson(this.LIZ, t2));
        }

        public Adapter(Gson gson, TypeToken<T> typeToken, boolean z, boolean z2) {
            this.LIZ = gson;
            this.LIZIZ = typeToken;
            this.LIZJ = z;
            this.LIZLLL = z2;
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (HostServiceUtilsKt.LJIJJ().LIZ("goods_detail_migrate_data_parse", 0) == 1) {
            return null;
        }
        return new Adapter(gson, typeToken, this.a, this.b);
    }
}
