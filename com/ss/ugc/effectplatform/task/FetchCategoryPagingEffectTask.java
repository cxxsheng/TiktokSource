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
public final class FetchCategoryPagingEffectTask extends BaseNetworkTask<CategoryPageModel, CategoryEffectListResponse> {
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
            return CheckNpe.toStringFormat("FetchCategoryPagingEffectTask$CategoryVersion:%s,%s,%s", getObjects());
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
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig, true, true);
        mapLIZ.put("panel", this.LJIIZILJ);
        String str = this.LJIJ;
        if (str == null) {
            str = "hot";
        }
        mapLIZ.put("category", str);
        mapLIZ.put("cursor", String.valueOf(this.LJIJJ));
        mapLIZ.put("count", String.valueOf(this.LJIJI));
        mapLIZ.put("sorting_position", String.valueOf(this.LJIJJLI));
        String str2 = this.LJIL;
        if (str2 == null) {
            str2 = "0";
        }
        mapLIZ.put("version", str2);
        String str3 = this.LJIILLIIL.LJJIIJZLJL;
        if (str3 != null) {
            mapLIZ.put("test_status", str3);
        }
        C2314561Fc3.LIZ(mapLIZ);
        Map<String, String> map = this.LJJ;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/category/page/effects"), null, HTTPMethod.GET, null, null, null, null, 250);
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(java.lang.String r23, java.lang.String r24, com.ss.ugc.effectplatform.model.ExceptionResult r25) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.task.FetchCategoryPagingEffectTask.LJIILL(java.lang.String, java.lang.String, com.ss.ugc.effectplatform.model.ExceptionResult):void");
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
        List<Effect> category_effects;
        List<Effect> collection;
        List<Effect> bind_effects;
        long length;
        long j4;
        IJsonConverter iJsonConverter;
        String strConvertObjToJson;
        String version;
        int cursor;
        int sorting_position;
        String strConvertObjToJson2;
        InterfaceC2315181Fd3 interfaceC2315181Fd3;
        CategoryEffectModel category_effects2;
        CategoryEffectModel category_effects3;
        CategoryEffectModel category_effects4;
        IJsonConverter iJsonConverter2;
        String strConvertObjToJson3;
        long jSave;
        List<Effect> category_effects5;
        List<Effect> collection2;
        List<Effect> bind_effects2;
        CategoryPageModel.Extra extra;
        String rec_id;
        List<Effect> category_effects6;
        List<Effect> collection3;
        List<Effect> bind_effects3;
        List<Effect> bind_effects4;
        List<Effect> collection4;
        List<Effect> category_effects7;
        CategoryEffectListResponse result = (CategoryEffectListResponse) abstractC2317351FgY;
        Intrinsics.checkNotNullParameter(result, "result");
        CategoryPageModel data = result.getData();
        if (data != null) {
            ArrayList arrayList = new ArrayList();
            CategoryEffectModel category_effects8 = data.getCategory_effects();
            if (category_effects8 != null && (category_effects7 = category_effects8.getCategory_effects()) != null) {
                arrayList.addAll(category_effects7);
            }
            CategoryEffectModel category_effects9 = data.getCategory_effects();
            if (category_effects9 != null && (collection4 = category_effects9.getCollection()) != null) {
                arrayList.addAll(collection4);
            }
            CategoryEffectModel category_effects10 = data.getCategory_effects();
            if (category_effects10 != null && (bind_effects4 = category_effects10.getBind_effects()) != null) {
                arrayList.addAll(bind_effects4);
            }
            C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, data.getUrl_prefix());
            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
            String str = this.LJIILLIIL.LJIIIZ;
            String str2 = this.LJIIZILJ;
            CategoryEffectModel category_effects11 = data.getCategory_effects();
            if (category_effects11 == null) {
                category_effects = null;
            } else {
                category_effects = category_effects11.getCategory_effects();
            }
            c2314821FcT.getClass();
            C2314821FcT.LIZLLL(str, str2, category_effects);
            String str3 = this.LJIILLIIL.LJIIIZ;
            String str4 = this.LJIIZILJ;
            CategoryEffectModel category_effects12 = data.getCategory_effects();
            if (category_effects12 == null) {
                collection = null;
            } else {
                collection = category_effects12.getCollection();
            }
            C2314821FcT.LIZLLL(str3, str4, collection);
            String str5 = this.LJIILLIIL.LJIIIZ;
            String str6 = this.LJIIZILJ;
            CategoryEffectModel category_effects13 = data.getCategory_effects();
            if (category_effects13 == null) {
                bind_effects = null;
            } else {
                bind_effects = category_effects13.getBind_effects();
            }
            C2314821FcT.LIZLLL(str5, str6, bind_effects);
            CategoryPageModel data2 = result.getData();
            if (data2 != null && (extra = data2.getExtra()) != null && (rec_id = extra.getRec_id()) != null) {
                CategoryEffectModel category_effects14 = data.getCategory_effects();
                if (category_effects14 == null) {
                    category_effects6 = null;
                } else {
                    category_effects6 = category_effects14.getCategory_effects();
                }
                C2314821FcT.LJFF(rec_id, category_effects6);
                CategoryEffectModel category_effects15 = data.getCategory_effects();
                if (category_effects15 == null) {
                    collection3 = null;
                } else {
                    collection3 = category_effects15.getCollection();
                }
                C2314821FcT.LJFF(rec_id, collection3);
                CategoryEffectModel category_effects16 = data.getCategory_effects();
                if (category_effects16 == null) {
                    bind_effects3 = null;
                } else {
                    bind_effects3 = category_effects16.getBind_effects();
                }
                C2314821FcT.LJFF(rec_id, bind_effects3);
            }
            if (this.LJIILLIIL.LJIJJ == 2) {
                List<String> url_prefix = data.getUrl_prefix();
                CategoryEffectModel category_effects17 = data.getCategory_effects();
                if (category_effects17 == null) {
                    category_effects5 = null;
                } else {
                    category_effects5 = category_effects17.getCategory_effects();
                }
                C2314821FcT.LJIIIIZZ(url_prefix, category_effects5);
                List<String> url_prefix2 = data.getUrl_prefix();
                CategoryEffectModel category_effects18 = data.getCategory_effects();
                if (category_effects18 == null) {
                    collection2 = null;
                } else {
                    collection2 = category_effects18.getCollection();
                }
                C2314821FcT.LJIIIIZZ(url_prefix2, collection2);
                List<String> url_prefix3 = data.getUrl_prefix();
                CategoryEffectModel category_effects19 = data.getCategory_effects();
                if (category_effects19 == null) {
                    bind_effects2 = null;
                } else {
                    bind_effects2 = category_effects19.getBind_effects();
                }
                C2314821FcT.LJIIIIZZ(url_prefix3, bind_effects2);
            }
            int i = this.LJIJJ;
            if (i == 0) {
                String strLIZJ = C2317171FgG.LIZJ(this.LJIJI, i, this.LJIJJLI, this.LJIIZILJ, this.LJIJ);
                try {
                    iJsonConverter2 = this.LJIILLIIL.LJIJJLI;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchCategoryPagingEffectTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    String strStringPlus = Intrinsics.stringPlus("Json Exception: ", e);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZIZ("FetchCategoryEffectTask", strStringPlus, null);
                }
                if (iJsonConverter2 != null && (strConvertObjToJson3 = iJsonConverter2.LIZ.convertObjToJson(result)) != null) {
                    InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
                    if (interfaceC2315181Fd32 == null) {
                        jSave = 0;
                    } else {
                        jSave = interfaceC2315181Fd32.save(strLIZJ, strConvertObjToJson3);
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
                    IJsonConverter iJsonConverter3 = this.LJIILLIIL.LJIJJLI;
                    if (iJsonConverter3 != null && (strConvertObjToJson2 = iJsonConverter3.LIZ.convertObjToJson(categoryVersion)) != null && (interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII)) != null) {
                        interfaceC2315181Fd3.save(C2317171FgG.LIZLLL(this.LJIIZILJ, this.LJIJ), strConvertObjToJson2);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.u.eff1.ta.FetchCategoryPagingEffectTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                    C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                    String strStringPlus2 = Intrinsics.stringPlus("Json Exception: ", e2);
                    c2318031Fhe2.getClass();
                    C2318031Fhe.LIZIZ("FetchCategoryEffectTask", strStringPlus2, null);
                }
            } else {
                try {
                    iJsonConverter = this.LJIILLIIL.LJIJJLI;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.u.eff1.ta.FetchCategoryPagingEffectTask", "con1j", "java/lang/Exception", ProfileManager.VERSION);
                    C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                    String strStringPlus3 = Intrinsics.stringPlus("Json Exception: ", e3);
                    c2318031Fhe3.getClass();
                    C2318031Fhe.LIZIZ("FetchCategoryEffectTask", strStringPlus3, null);
                }
                if (iJsonConverter != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(result)) != null) {
                    length = strConvertObjToJson.length();
                } else {
                    length = 0;
                }
                j4 = length / 1024;
            }
            super.LJIIZILJ(j, j2, j3, result);
            long jCurrentTimeMillis = System.currentTimeMillis();
            EffectConfig effectConfig = this.LJIILLIIL;
            InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
            if (interfaceC965670b7y != null) {
                Pair[] pairArr = new Pair[8];
                pairArr[0] = TuplesKt.to("log_id", this.LJIILL);
                pairArr[1] = TuplesKt.to("panel", this.LJIIZILJ);
                String str7 = this.LJIJ;
                if (str7 == null) {
                    str7 = "";
                }
                pairArr[2] = TuplesKt.to("category", str7);
                pairArr[3] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j));
                pairArr[4] = TuplesKt.to("network_time", Long.valueOf(j2 - j));
                pairArr[5] = TuplesKt.to("json_time", Long.valueOf(j3 - j2));
                pairArr[6] = TuplesKt.to("io_time", Long.valueOf(jCurrentTimeMillis - j3));
                pairArr[7] = TuplesKt.to("size", Long.valueOf(j4));
                C2314631FcA.LIZIZ(interfaceC965670b7y, true, "category_paged", effectConfig, MapsKt__MapsKt.mapOf(pairArr), "");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchCategoryPagingEffectTask(EffectConfig effectConfig, String panel, String taskFlag, String str, int i, int i2, int i3, String str2, Map<String, String> map) {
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
