package com.bytedance.gkfs.storage;

import X.C1561060qcH;
import X.C2221131Bpk;
import X.C2221211Bps;
import X.C2221221Bpt;
import X.C2221271Bpy;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gkfs.UtilsKt$traceTime$1$1;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaConstants;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GkFSCombinedChunkIndexing {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(BuildConfig.VERSION_CODE));
    public final Map<C2221131Bpk, Keva> LIZIZ = new LinkedHashMap();
    public final C1561060qcH LIZJ;

    public final Keva LJI() {
        return (Keva) this.LIZ.getValue();
    }

    public GkFSCombinedChunkIndexing(C1561060qcH c1561060qcH) {
        this.LIZJ = c1561060qcH;
    }

    public static JSONObject LJIIIZ(ChunkIndexingInfo chunkIndexingInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("block_id", chunkIndexingInfo.LIZJ.LIZ);
        jSONObject.put("reference", new JSONArray(chunkIndexingInfo.LIZLLL));
        return jSONObject;
    }

    public final ChunkIndexingInfo LIZJ(C2221271Bpy c2221271Bpy) {
        C2221211Bps c2221211BpsLIZLLL;
        UtilsKt$traceTime$1$1 utilsKt$traceTime$1$1 = new UtilsKt$traceTime$1$1(System.currentTimeMillis());
        ChunkIndexingInfo chunkIndexingInfoLJ = LJ(c2221271Bpy);
        if (chunkIndexingInfoLJ != null && (c2221211BpsLIZLLL = LIZLLL(c2221271Bpy, chunkIndexingInfoLJ.LIZJ)) != null) {
            return ChunkIndexingInfo.LIZ(chunkIndexingInfoLJ, c2221271Bpy, null, c2221211BpsLIZLLL, ((Number) utilsKt$traceTime$1$1.invoke()).longValue(), 6);
        }
        return null;
    }

    public final Keva LJFF(C2221131Bpk c2221131Bpk) {
        Keva keva = (Keva) ((LinkedHashMap) this.LIZIZ).get(c2221131Bpk);
        if (keva == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gkfs_block_indexing_");
            sb.append(c2221131Bpk.LIZ);
            Keva repo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
            Map<C2221131Bpk, Keva> map = this.LIZIZ;
            Intrinsics.checkExpressionValueIsNotNull(repo, "repo");
            map.put(c2221131Bpk, repo);
            return repo;
        }
        return keva;
    }

    public final ChunkIndexingInfo LJ(C2221271Bpy c2221271Bpy) {
        Object obj;
        String[] strArr;
        UtilsKt$traceTime$1$1 utilsKt$traceTime$1$1 = new UtilsKt$traceTime$1$1(System.currentTimeMillis());
        Object obj2 = null;
        String stringJustDisk = LJI().getStringJustDisk(c2221271Bpy.LIZ, null);
        if (stringJustDisk == null || stringJustDisk.length() <= 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(stringJustDisk);
        long jLongValue = ((Number) utilsKt$traceTime$1$1.invoke()).longValue();
        C2221131Bpk c2221131Bpk = new C2221131Bpk(JSONObjectProtectorUtils.getInt(jSONObject, "block_id"));
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "reference");
            int length = jSONArray.length();
            String[] strArr2 = new String[length];
            for (int i = 0; i < length; i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                Intrinsics.checkExpressionValueIsNotNull(string, "jArray.getString(index)");
                strArr2[i] = string;
            }
            Result.m1866constructorimpl(strArr2);
            obj = strArr2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.sto1.GkFSCombinedChunkIndexing", "toGeneralInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        String[] strArr3 = (String[]) obj2;
        if (strArr3 != null) {
            strArr = strArr3;
        } else {
            strArr = new String[0];
        }
        return new ChunkIndexingInfo(c2221271Bpy, c2221131Bpk, strArr, jLongValue);
    }

    public final Map<C2221131Bpk, Map<C2221271Bpy, C2221221Bpt>> LJIIIIZZ(C2221131Bpk[] c2221131BpkArr) {
        long jLongValue;
        long jLongValue2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(c2221131BpkArr.length), 16));
        int i = 0;
        for (C2221131Bpk c2221131Bpk : c2221131BpkArr) {
            Pair pair = TuplesKt.to(c2221131Bpk, new LinkedHashMap());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map<C2221131Bpk, Map<C2221271Bpy, C2221221Bpt>> mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        Keva kevaLJI = LJI();
        kevaLJI.count();
        Iterator<String> it = kevaLJI.buildNewMap(KevaConstants.FLAG_CURRENT_KEY_MAP).keySet().iterator();
        while (true) {
            boolean z = true;
            if (it.hasNext()) {
                String keyStr = it.next();
                Intrinsics.checkExpressionValueIsNotNull(keyStr, "keyStr");
                C2221271Bpy c2221271Bpy = new C2221271Bpy(keyStr);
                ChunkIndexingInfo chunkIndexingInfoLJ = LJ(c2221271Bpy);
                if (chunkIndexingInfoLJ == null) {
                    LJI().erase(keyStr);
                } else {
                    String[] strArr = chunkIndexingInfoLJ.LIZLLL;
                    Set set = ArraysKt___ArraysKt.toSet(strArr);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : set) {
                        if (new File((String) obj).exists()) {
                            arrayList.add(obj);
                        }
                    }
                    List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    C2221211Bps c2221211BpsLIZLLL = LIZLLL(c2221271Bpy, chunkIndexingInfoLJ.LIZJ);
                    UtilsKt$traceTime$1$1 utilsKt$traceTime$1$1 = new UtilsKt$traceTime$1$1(System.currentTimeMillis());
                    if (c2221211BpsLIZLLL != null && ArraysKt___ArraysKt.contains(c2221131BpkArr, chunkIndexingInfoLJ.LIZJ)) {
                        if (mutableList.isEmpty()) {
                            LJI().erase(c2221271Bpy.LIZ);
                            LIZIZ(c2221271Bpy, chunkIndexingInfoLJ.LIZJ);
                            jLongValue = ((Number) utilsKt$traceTime$1$1.invoke()).longValue();
                        } else if (mutableList.size() != strArr.length) {
                            Keva kevaLJI2 = LJI();
                            Object[] array = mutableList.toArray(new String[0]);
                            if (array != null) {
                                kevaLJI2.storeStringJustDisk(keyStr, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIIIZ(ChunkIndexingInfo.LIZ(chunkIndexingInfoLJ, null, (String[]) array, null, 0L, 27))));
                                jLongValue = ((Number) utilsKt$traceTime$1$1.invoke()).longValue();
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        } else {
                            jLongValue = Long.MIN_VALUE;
                        }
                    } else {
                        C1561060qcH c1561060qcH = this.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("can not find block relative data(info or file) for chunk ");
                        sb.append(c2221271Bpy.LIZ);
                        sb.append(" when tidyUp");
                        C1561060qcH.LIZIZ(c1561060qcH, "ChunkIndexing", StringBuilderCache.release(sb), null, false, 28);
                        LJI().erase(c2221271Bpy.LIZ);
                        LIZIZ(c2221271Bpy, chunkIndexingInfoLJ.LIZJ);
                        for (String str : mutableList) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
                            C1561060qcH c1561060qcH2 = this.LIZJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("delete ");
                            sb2.append(str);
                            sb2.append(" cause chunk ");
                            sb2.append(c2221271Bpy.LIZ);
                            sb2.append(" stale");
                            C1561060qcH.LIZLLL(c1561060qcH2, "ChunkIndexing", StringBuilderCache.release(sb2), 0, false, 28);
                        }
                        mutableList.clear();
                        jLongValue = ((Number) utilsKt$traceTime$1$1.invoke()).longValue();
                    }
                    Map<C2221271Bpy, C2221221Bpt> linkedHashMap2 = mutableMap.get(chunkIndexingInfoLJ.LIZJ);
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap<>();
                        mutableMap.put(chunkIndexingInfoLJ.LIZJ, linkedHashMap2);
                    }
                    String[] strArr2 = new String[0];
                    if (c2221211BpsLIZLLL == null) {
                        c2221211BpsLIZLLL = new C2221211Bps(0);
                    }
                    Long lValueOf = Long.valueOf(jLongValue);
                    if (lValueOf.longValue() != Long.MIN_VALUE) {
                        jLongValue2 = lValueOf.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    ChunkIndexingInfo chunkIndexingInfoLIZ = ChunkIndexingInfo.LIZ(chunkIndexingInfoLJ, null, strArr2, c2221211BpsLIZLLL, jLongValue2, 3);
                    if (jLongValue == Long.MIN_VALUE) {
                        z = false;
                    }
                    linkedHashMap2.put(c2221271Bpy, new C2221221Bpt(chunkIndexingInfoLIZ, z, mutableList.isEmpty()));
                }
            } else {
                for (C2221131Bpk c2221131Bpk2 : c2221131BpkArr) {
                    Keva kevaLJFF = LJFF(c2221131Bpk2);
                    kevaLJFF.count();
                    for (String chunkIdStr : kevaLJFF.buildNewMap(KevaConstants.FLAG_CURRENT_KEY_MAP).keySet()) {
                        Intrinsics.checkExpressionValueIsNotNull(chunkIdStr, "chunkIdStr");
                        C2221271Bpy c2221271Bpy2 = new C2221271Bpy(chunkIdStr);
                        Map<C2221271Bpy, C2221221Bpt> map = mutableMap.get(c2221131Bpk2);
                        if (map == null || map.get(c2221271Bpy2) == null) {
                            C2221211Bps c2221211BpsLIZLLL2 = LIZLLL(c2221271Bpy2, c2221131Bpk2);
                            LIZIZ(c2221271Bpy2, c2221131Bpk2);
                            Map<C2221271Bpy, C2221221Bpt> linkedHashMap3 = mutableMap.get(c2221131Bpk2);
                            if (linkedHashMap3 == null) {
                                linkedHashMap3 = new LinkedHashMap<>();
                                mutableMap.put(c2221131Bpk2, linkedHashMap3);
                            }
                            String[] strArr3 = new String[i];
                            if (c2221211BpsLIZLLL2 == null) {
                                c2221211BpsLIZLLL2 = new C2221211Bps(i);
                            }
                            linkedHashMap3.put(c2221271Bpy2, new C2221221Bpt(new ChunkIndexingInfo(c2221271Bpy2, c2221131Bpk2, strArr3, c2221211BpsLIZLLL2, 0L), true, true));
                        }
                        i = 0;
                    }
                }
                return mutableMap;
            }
        }
    }

    public final void LIZIZ(C2221271Bpy c2221271Bpy, C2221131Bpk c2221131Bpk) {
        LJFF(c2221131Bpk).erase(c2221271Bpy.LIZ);
    }

    public final C2221211Bps LIZLLL(C2221271Bpy c2221271Bpy, C2221131Bpk c2221131Bpk) {
        String stringJustDisk = LJFF(c2221131Bpk).getStringJustDisk(c2221271Bpy.LIZ, null);
        if (stringJustDisk == null || stringJustDisk.length() <= 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(stringJustDisk);
        return new C2221211Bps(JSONObjectProtectorUtils.getLong(jSONObject, "offset"), JSONObjectProtectorUtils.getInt(jSONObject, "size"));
    }

    public final ChunkIndexingInfo LIZ(C2221271Bpy c2221271Bpy, File file) {
        UtilsKt$traceTime$1$1 utilsKt$traceTime$1$1 = new UtilsKt$traceTime$1$1(System.currentTimeMillis());
        ChunkIndexingInfo chunkIndexingInfoLJ = LJ(c2221271Bpy);
        if (chunkIndexingInfoLJ != null) {
            String absolutePath = file.getAbsolutePath();
            Set mutableSet = ArraysKt___ArraysKt.toMutableSet(chunkIndexingInfoLJ.LIZLLL);
            if (mutableSet.remove(absolutePath)) {
                C1561060qcH c1561060qcH = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Remove reference ");
                sb.append(absolutePath);
                sb.append(" from chunk ");
                sb.append(c2221271Bpy);
                C1561060qcH.LIZ(c1561060qcH, "ChunkIndexing", StringBuilderCache.release(sb), 0, false, 12);
            }
            if (mutableSet.isEmpty()) {
                LJI().erase(c2221271Bpy.LIZ);
                C1561060qcH c1561060qcH2 = this.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Remove chunk ");
                sb2.append(c2221271Bpy);
                sb2.append(" indexing info cause no references");
                C1561060qcH.LIZ(c1561060qcH2, "ChunkIndexing", StringBuilderCache.release(sb2), 0, false, 12);
            } else {
                Keva kevaLJI = LJI();
                String str = c2221271Bpy.LIZ;
                Object[] array = mutableSet.toArray(new String[0]);
                if (array != null) {
                    kevaLJI.storeStringJustDisk(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJIIIZ(ChunkIndexingInfo.LIZ(chunkIndexingInfoLJ, null, (String[]) array, null, 0L, 27))));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            LIZIZ(c2221271Bpy, chunkIndexingInfoLJ.LIZJ);
            ChunkIndexingInfo chunkIndexingInfoLIZJ = LIZJ(c2221271Bpy);
            if (chunkIndexingInfoLIZJ != null) {
                return ChunkIndexingInfo.LIZ(chunkIndexingInfoLIZJ, null, null, null, ((Number) utilsKt$traceTime$1$1.invoke()).longValue(), 15);
            }
            return null;
        }
        return null;
    }

    public final void LJII(C2221271Bpy c2221271Bpy, C2221131Bpk c2221131Bpk, C2221211Bps c2221211Bps) throws JSONException, IOException {
        Keva kevaLJFF = LJFF(c2221131Bpk);
        String str = c2221271Bpy.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("offset", c2221211Bps.LIZ);
        jSONObject.put("size", c2221211Bps.LIZIZ);
        kevaLJFF.storeStringJustDisk(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C2221211Bps c2221211BpsLIZLLL = LIZLLL(c2221271Bpy, c2221131Bpk);
        if (c2221211BpsLIZLLL != null && Intrinsics.areEqual(c2221211BpsLIZLLL, c2221211Bps)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can not insert or cover block indexing of [");
        sb.append(c2221271Bpy.LIZ);
        sb.append(" : ");
        sb.append(c2221131Bpk.LIZ);
        sb.append(']');
        throw new IOException(StringBuilderCache.release(sb));
    }
}
