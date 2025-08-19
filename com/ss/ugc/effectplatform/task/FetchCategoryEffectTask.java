package com.ss.ugc.effectplatform.task;

import X.AbstractC2317351FgY;
import X.C2314561Fc3;
import X.C2314631FcA;
import X.C2314821FcT;
import X.C2317171FgG;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.C423000GbX;
import X.InterfaceC2315181Fd3;
import X.InterfaceC965670b7y;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.CategoryEffectListResponse;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchCategoryEffectTask extends BaseNetworkTask<CategoryPageModel, CategoryEffectListResponse> {
    public final EffectConfig LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public final int LJIJJLI;
    public final String LJIL;
    public final Map<String, String> LJJ;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final int LJIIJJI() {
        return BuildConfig.VERSION_CODE;
    }

    /* loaded from: classes2.dex */
    public static final class CategoryVersion implements Serializable {
        public final int cursor;
        public final int sorting_position;
        public final String version;

        private Object[] getObjects() {
            return new Object[]{this.version, Integer.valueOf(this.cursor), Integer.valueOf(this.sorting_position)};
        }

        public final CategoryVersion copy(String version, int i, int i2) {
            Intrinsics.checkNotNullParameter(version, "version");
            return new CategoryVersion(version, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CategoryVersion) {
                return CheckNpe.checkEqual(((CategoryVersion) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FetchCategoryEffectTask$CategoryVersion:%s,%s,%s", getObjects());
        }

        public final int getCursor() {
            return this.cursor;
        }

        public final int getSorting_position() {
            return this.sorting_position;
        }

        public final String getVersion() {
            return this.version;
        }

        public CategoryVersion(String version, int i, int i2) {
            Intrinsics.checkNotNullParameter(version, "version");
            this.version = version;
            this.cursor = i;
            this.sorting_position = i2;
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final int LJIIL() {
        return this.LJIILLIIL.LJIJ;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        String str;
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig, true, true);
        mapLIZ.put("panel", this.LJIIZILJ);
        String str2 = this.LJIJ;
        if (str2 == null) {
            str2 = "hot";
        }
        mapLIZ.put("category", str2);
        mapLIZ.put("cursor", String.valueOf(this.LJIJJ));
        mapLIZ.put("count", String.valueOf(this.LJIJI));
        mapLIZ.put("sorting_position", String.valueOf(this.LJIJJLI));
        String str3 = this.LJIL;
        if (str3 == null) {
            str3 = "0";
        }
        mapLIZ.put("version", str3);
        String str4 = this.LJIILLIIL.LJJIIJZLJL;
        if (str4 != null) {
            mapLIZ.put("test_status", str4);
        }
        C2314561Fc3.LIZ(mapLIZ);
        Map<String, String> map = this.LJJ;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        HTTPMethod hTTPMethod = HTTPMethod.GET;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.LJIILLIIL.LJJIIZI);
        sb.append((Object) this.LJIILLIIL.LIZ);
        if (this.LJIILLIIL.LJIJJ == 2) {
            str = "/category/effects/v2";
        } else {
            str = "/category/effects";
        }
        sb.append(str);
        return new NetRequest(C423000GbX.LIZ(mapLIZ, sb.toString()), null, hTTPMethod, null, null, null, null, 250);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(stream, "stream");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, CategoryEffectListResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, CategoryEffectListResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
        String str3;
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
        super.LJIILL(str, str2, exceptionResult);
        EffectConfig effectConfig = this.LJIILLIIL;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("log_id", this.LJIILL);
            pairArr[1] = TuplesKt.to("panel", this.LJIIZILJ);
            String str4 = this.LJIJ;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            pairArr[2] = TuplesKt.to("category", str4);
            pairArr[3] = TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ));
            Map<String, String> map = this.LJJ;
            if (map != null && (str3 = map.get("source")) != null) {
                str5 = str3;
            }
            pairArr[4] = TuplesKt.to("source", str5);
            C2314631FcA.LIZ(interfaceC965670b7y, false, effectConfig, MapsKt__MapsKt.mapOf(pairArr), exceptionResult.LIZIZ);
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
        List<Effect> category_effects;
        List<Effect> collection;
        List<Effect> bind_effects;
        long j4;
        String str;
        String version;
        int cursor;
        int sorting_position;
        String strConvertObjToJson;
        InterfaceC2315181Fd3 interfaceC2315181Fd3;
        CategoryEffectModel category_effects2;
        CategoryEffectModel category_effects3;
        CategoryEffectModel category_effects4;
        IJsonConverter iJsonConverter;
        String strConvertObjToJson2;
        long jSave;
        List<Effect> category_effects5;
        List<Effect> collection2;
        List<Effect> bind_effects2;
        CategoryPageModel.Extra extra;
        String rec_id;
        List<Effect> category_effects6;
        List<Effect> collection3;
        List<Effect> bind_effects3;
        CategoryEffectListResponse result = (CategoryEffectListResponse) abstractC2317351FgY;
        Intrinsics.checkNotNullParameter(result, "result");
        CategoryPageModel data = result.getData();
        if (data != null) {
            ArrayList arrayList = new ArrayList();
            CategoryEffectModel category_effects7 = data.getCategory_effects();
            if (category_effects7 != null) {
                arrayList.addAll(category_effects7.getCategory_effects());
                arrayList.addAll(category_effects7.getCollection());
                arrayList.addAll(category_effects7.getCategory_effects());
            }
            C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, data.getUrl_prefix());
            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
            String str2 = this.LJIILLIIL.LJIIIZ;
            String str3 = this.LJIIZILJ;
            CategoryEffectModel category_effects8 = data.getCategory_effects();
            if (category_effects8 == null) {
                category_effects = null;
            } else {
                category_effects = category_effects8.getCategory_effects();
            }
            c2314821FcT.getClass();
            C2314821FcT.LIZLLL(str2, str3, category_effects);
            String str4 = this.LJIILLIIL.LJIIIZ;
            String str5 = this.LJIIZILJ;
            CategoryEffectModel category_effects9 = data.getCategory_effects();
            if (category_effects9 == null) {
                collection = null;
            } else {
                collection = category_effects9.getCollection();
            }
            C2314821FcT.LIZLLL(str4, str5, collection);
            String str6 = this.LJIILLIIL.LJIIIZ;
            String str7 = this.LJIIZILJ;
            CategoryEffectModel category_effects10 = data.getCategory_effects();
            if (category_effects10 == null) {
                bind_effects = null;
            } else {
                bind_effects = category_effects10.getBind_effects();
            }
            C2314821FcT.LIZLLL(str6, str7, bind_effects);
            CategoryPageModel data2 = result.getData();
            if (data2 != null && (extra = data2.getExtra()) != null && (rec_id = extra.getRec_id()) != null) {
                CategoryEffectModel category_effects11 = data.getCategory_effects();
                if (category_effects11 == null) {
                    category_effects6 = null;
                } else {
                    category_effects6 = category_effects11.getCategory_effects();
                }
                C2314821FcT.LJFF(rec_id, category_effects6);
                CategoryEffectModel category_effects12 = data.getCategory_effects();
                if (category_effects12 == null) {
                    collection3 = null;
                } else {
                    collection3 = category_effects12.getCollection();
                }
                C2314821FcT.LJFF(rec_id, collection3);
                CategoryEffectModel category_effects13 = data.getCategory_effects();
                if (category_effects13 == null) {
                    bind_effects3 = null;
                } else {
                    bind_effects3 = category_effects13.getBind_effects();
                }
                C2314821FcT.LJFF(rec_id, bind_effects3);
            }
            if (this.LJIILLIIL.LJIJJ == 2) {
                List<String> url_prefix = data.getUrl_prefix();
                CategoryEffectModel category_effects14 = data.getCategory_effects();
                if (category_effects14 == null) {
                    category_effects5 = null;
                } else {
                    category_effects5 = category_effects14.getCategory_effects();
                }
                C2314821FcT.LJIIIIZZ(url_prefix, category_effects5);
                List<String> url_prefix2 = data.getUrl_prefix();
                CategoryEffectModel category_effects15 = data.getCategory_effects();
                if (category_effects15 == null) {
                    collection2 = null;
                } else {
                    collection2 = category_effects15.getCollection();
                }
                C2314821FcT.LJIIIIZZ(url_prefix2, collection2);
                List<String> url_prefix3 = data.getUrl_prefix();
                CategoryEffectModel category_effects16 = data.getCategory_effects();
                if (category_effects16 == null) {
                    bind_effects2 = null;
                } else {
                    bind_effects2 = category_effects16.getBind_effects();
                }
                C2314821FcT.LJIIIIZZ(url_prefix3, bind_effects2);
            }
            String strLIZ = C2317171FgG.LIZ(this.LJIJI, this.LJIJJ, this.LJIJJLI, this.LJIIZILJ, this.LJIJ);
            try {
                iJsonConverter = this.LJIILLIIL.LJIJJLI;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchCategoryEffectTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("Json Exception: ", e);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("FetchCategoryEffectTask", strStringPlus, null);
            }
            if (iJsonConverter != null && (strConvertObjToJson2 = iJsonConverter.LIZ.convertObjToJson(result)) != null) {
                InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
                if (interfaceC2315181Fd32 == null) {
                    jSave = 0;
                } else {
                    jSave = interfaceC2315181Fd32.save(strLIZ, strConvertObjToJson2);
                }
                j4 = jSave / 1024;
            } else {
                j4 = 0;
            }
            try {
                CategoryPageModel data3 = result.getData();
                if (data3 == null || (category_effects4 = data3.getCategory_effects()) == null || (version = category_effects4.getVersion()) == null) {
                    version = "0";
                }
                CategoryPageModel data4 = result.getData();
                if (data4 != null && (category_effects3 = data4.getCategory_effects()) != null) {
                    cursor = category_effects3.getCursor();
                } else {
                    cursor = 0;
                }
                CategoryPageModel data5 = result.getData();
                if (data5 != null && (category_effects2 = data5.getCategory_effects()) != null) {
                    sorting_position = category_effects2.getSorting_position();
                } else {
                    sorting_position = 0;
                }
                CategoryVersion categoryVersion = new CategoryVersion(version, cursor, sorting_position);
                IJsonConverter iJsonConverter2 = this.LJIILLIIL.LJIJJLI;
                if (iJsonConverter2 != null && (strConvertObjToJson = iJsonConverter2.LIZ.convertObjToJson(categoryVersion)) != null && (interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII)) != null) {
                    interfaceC2315181Fd3.save(C2317171FgG.LIZLLL(this.LJIIZILJ, this.LJIJ), strConvertObjToJson);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.u.eff1.ta.FetchCategoryEffectTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                String strStringPlus2 = Intrinsics.stringPlus("Json Exception: ", e2);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZIZ("FetchCategoryEffectTask", strStringPlus2, null);
            }
            super.LJIIZILJ(j, j2, j3, result);
            long jCurrentTimeMillis = System.currentTimeMillis();
            EffectConfig effectConfig = this.LJIILLIIL;
            InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
            if (interfaceC965670b7y != null) {
                Pair[] pairArr = new Pair[9];
                pairArr[0] = TuplesKt.to("log_id", this.LJIILL);
                pairArr[1] = TuplesKt.to("panel", this.LJIIZILJ);
                String str8 = this.LJIJ;
                if (str8 == null) {
                    str8 = "";
                }
                pairArr[2] = TuplesKt.to("category", str8);
                pairArr[3] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j));
                pairArr[4] = TuplesKt.to("network_time", Long.valueOf(j2 - j));
                pairArr[5] = TuplesKt.to("json_time", Long.valueOf(j3 - j2));
                pairArr[6] = TuplesKt.to("io_time", Long.valueOf(jCurrentTimeMillis - j3));
                pairArr[7] = TuplesKt.to("size", Long.valueOf(j4));
                Map<String, String> map = this.LJJ;
                if (map == null || (str = map.get("source")) == null) {
                    str = "";
                }
                pairArr[8] = TuplesKt.to("source", str);
                C2314631FcA.LIZ(interfaceC965670b7y, true, effectConfig, MapsKt__MapsKt.mapOf(pairArr), "");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchCategoryEffectTask(EffectConfig effectConfig, String panel, String taskFlag, String str, int i, int i2, int i3, String str2, Map<String, String> map) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL, effectConfig.LJJJJZI);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = panel;
        this.LJIJ = str;
        this.LJIJI = i;
        this.LJIJJ = i2;
        this.LJIJJLI = i3;
        this.LJIL = str2;
        this.LJJ = map;
    }
}
