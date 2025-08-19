package com.ss.android.ugc.aweme.trade.goods.entity;

import X.C1290770jaK;
import X.C1291020jaj;
import X.C1291670jbm;
import X.C1916670zrq;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.Map;

/* loaded from: classes21.dex */
public class GoodsDetailStringJsonAdapterFactory implements TypeAdapterFactory {
    public final boolean a;
    public final boolean b;

    public GoodsDetailStringJsonAdapterFactory() {
        boolean z;
        if (ABManager.getInstance().getIntValue(true, "dito_lynx_data_serialization_3", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = ABManager.getInstance().getIntValue(true, "dito_lynx_data_serialization_3", 31744, 0) == 2;
    }

    public static class Adapter<T> extends TypeAdapter<T> {
        public final Gson LIZ;
        public final TypeToken<T> LIZIZ;
        public final boolean LIZJ;
        public final boolean LIZLLL;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final T com_google_gson_DefaultDateTypeAdapter__read$___twin___(JsonReader jsonReader) {
            Object objFromJson;
            boolean z;
            int i = C1291020jaj.LIZ[jsonReader.peek().ordinal()];
            boolean z2 = true;
            if (i != 1) {
                if (i != 2) {
                    return (T) GsonProtectorUtils.fromJson(this.LIZ, jsonReader, this.LIZIZ.getType());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strNextString = jsonReader.nextString();
                boolean z3 = false;
                try {
                    if (this.LIZJ) {
                        objFromJson = (T) this.LIZ.fromJson(new C1290770jaK(strNextString), this.LIZIZ.getType());
                    } else if (this.LIZLLL) {
                        this.LIZ.fromJson(new C1290770jaK(strNextString), this.LIZIZ.getType());
                        objFromJson = this.LIZ.fromJson(strNextString, this.LIZIZ.getType());
                        Map mapLIZ = C1291670jbm.LIZ(this.LIZ);
                        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sonic diff result:");
                        sb.append(mapLIZ);
                        c1916670zrq.d("goods_detail_string_json_adapter", StringBuilderCache.release(sb));
                        if (mapLIZ != null && mapLIZ.size() > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("diffResult:");
                            sb2.append(mapLIZ);
                            c1916670zrq.e("goods_detail_string_json_adapter", StringBuilderCache.release(sb2));
                            Throwable th = new Throwable("diffResult not equal");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("goodsdetail sonic json diff error,diffResult:");
                            sb3.append(mapLIZ);
                            sb3.append("\ncontent:");
                            sb3.append(strNextString);
                            Ensure.ensureNotReachHere(th, StringBuilderCache.release(sb3));
                        }
                        z2 = false;
                        z3 = true;
                    } else {
                        objFromJson = this.LIZ.fromJson(strNextString, this.LIZIZ.getType());
                        z2 = false;
                    }
                    z = z3;
                    z3 = z2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.ent1.goo42", "rea", "java/lang/Exception", ProfileManager.VERSION);
                    objFromJson = (T) GsonProtectorUtils.fromJson(this.LIZ, strNextString, this.LIZIZ.getType());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("goodsdetail sonic json parse error:");
                    sb4.append(e.getMessage());
                    sb4.append(",content:");
                    sb4.append(strNextString);
                    Ensure.ensureNotReachHere(e, StringBuilderCache.release(sb4));
                    C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("sonic parse error:");
                    sb5.append(e.getMessage());
                    c1916670zrq2.e("goods_detail_string_json_adapter", StringBuilderCache.release(sb5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    z = false;
                }
                C1916670zrq.LIZ.d("goods_detail_string_json_adapter", "goodsdetail parse useSimd:" + z3 + ",useSimdDiff:" + z + ",cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return (T) objFromJson;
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
        if (ABManager.getInstance().getIntValue(true, "goods_detail_migrate_data_parse", 31744, 0) == 1) {
            return null;
        }
        return new Adapter(gson, typeToken, this.a, this.b);
    }
}
