package com.minigame.merge.miniapp.base.storage.transfer;

import X.C472780IZd;
import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaConstants;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameStorageTransferManager {
    public static final /* synthetic */ int LIZ = 0;

    public static final class TransferTask {
        public final String LIZ;
        public final StorageTransferType LIZIZ;
        public final AtomicInteger LIZJ;
        public final CountDownLatch LIZLLL;

        public enum StorageTransferType {
            SP_TO_KEVA,
            KEVA_TO_SP,
            NOT_TRANSFER
        }

        public final void LIZ() {
            String str;
            String str2;
            String appId = this.LIZ;
            Intrinsics.checkNotNullParameter(appId, "appId");
            Application hostApplication = HostAppInfoUtil.getHostApplication();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.bytedance.mgl.shared_sp_new_mgl_storage_");
            sb.append(appId);
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(hostApplication, StringBuilderCache.release(sb), 4);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getHostApplication().get…ntext.MODE_MULTI_PROCESS)");
            Keva kevaLIZ = MiniGameStorageTransferManager.LIZ(this.LIZ);
            StorageTransferType storageTransferType = this.LIZIZ;
            if (storageTransferType == StorageTransferType.SP_TO_KEVA) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doExecute, appId:");
                sb2.append(this.LIZ);
                sb2.append(", type:SP_TO_KEVA");
                BdpLogger.i("MiniGameStorageTransferManager", StringBuilderCache.release(sb2));
                List list = CollectionsKt___CollectionsKt.toList(sharedPreferences.getAll().entrySet());
                JSONArray jSONArray = new JSONArray();
                int size = list.size();
                long length = 0;
                for (int i = 0; i < size; i++) {
                    String str3 = (String) ((Map.Entry) list.get(i)).getKey();
                    try {
                        Object value = ((Map.Entry) list.get(i)).getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                        str2 = (String) value;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.sto1.tra.MiniGameStorageTransferManager$TransferTask", "doExecute", "java/lang/Exception", ProfileManager.VERSION);
                        str2 = null;
                    }
                    if (str3 != null && (i != 0 || !StringsKt__StringsJVMKt.startsWith$default(str3, "__", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str3, "__", false, 2, null))) {
                        if (str2 != null) {
                            kevaLIZ.storeString(str3, str2);
                        }
                        if (!StringsKt__StringsJVMKt.endsWith$default(str3, "__type__", false, 2, null) && str2 != null) {
                            length += str2.length();
                            jSONArray.put(str3);
                        }
                    }
                }
                kevaLIZ.storeString("__minigame_keva_keys_list__", jSONArray.toString());
                kevaLIZ.storeLong("__minigame_keva_size__", length);
                Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(kevaLIZ.buildNewMap(KevaConstants.FLAG_CURRENT_KEY_MAP).keySet());
                mutableSet.removeAll(sharedPreferences.getAll().keySet());
                for (String str4 : mutableSet) {
                    if (!Intrinsics.areEqual(str4, "__minigame_keva_keys_list__") && !Intrinsics.areEqual(str4, "__minigame_keva_size__")) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("keva remove key: ");
                        sb3.append(str4);
                        BdpLogger.i("MiniGameStorageTransferManager", StringBuilderCache.release(sb3));
                        kevaLIZ.erase(str4);
                    }
                }
                Keva.getRepo("com.bytedance.mgl.storage_transfer_record").storeInt(this.LIZ, 1);
                return;
            }
            if (storageTransferType == StorageTransferType.KEVA_TO_SP) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("doExecute, appId:");
                sb4.append(this.LIZ);
                sb4.append(", type:KEVA_TO_SP");
                BdpLogger.i("MiniGameStorageTransferManager", StringBuilderCache.release(sb4));
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                for (Map.Entry entry : CollectionsKt___CollectionsKt.toList(kevaLIZ.getAll().entrySet())) {
                    String str5 = (String) entry.getKey();
                    try {
                        Object value2 = entry.getValue();
                        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.String");
                        str = (String) value2;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.ba.sto1.tra.MiniGameStorageTransferManager$TransferTask", "doExecute", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("class cast failed, key: ");
                        sb5.append(str5);
                        sb5.append(", value: ");
                        sb5.append(entry.getValue());
                        BdpLogger.e("MiniGameStorageTransferManager", StringBuilderCache.release(sb5));
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str5, "__minigame_keva_keys_list__") && !Intrinsics.areEqual(str5, "__minigame_keva_size__") && str != null) {
                        editorEdit.putString(str5, str);
                    }
                }
                Set<String> mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(sharedPreferences.getAll().keySet());
                mutableSet2.removeAll(kevaLIZ.buildNewMap(KevaConstants.FLAG_CURRENT_KEY_MAP).keySet());
                for (String str6 : mutableSet2) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("sp remove key: ");
                    sb6.append(str6);
                    BdpLogger.i("MiniGameStorageTransferManager", StringBuilderCache.release(sb6));
                    editorEdit.remove(str6);
                }
                if (editorEdit.commit()) {
                    Keva.getRepo("com.bytedance.mgl.storage_transfer_record").storeInt(this.LIZ, 0);
                    return;
                } else {
                    BdpLogger.e("MiniGameStorageTransferManager", "同步失败，下次启动重试");
                    return;
                }
            }
            BdpLogger.i("MiniGameStorageTransferManager", "do not transfer");
        }

        public TransferTask(String appId, StorageTransferType type) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(type, "type");
            this.LIZ = appId;
            this.LIZIZ = type;
            this.LIZJ = new AtomicInteger(0);
            this.LIZLLL = new CountDownLatch(1);
        }
    }

    public static Keva LIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.mgl.mgl_storage_");
        sb.append(appId);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(KEVA_PREFIX + appId)");
        return repo;
    }

    public static void LIZIZ(String appId) {
        boolean zOptBoolean;
        TransferTask.StorageTransferType storageTransferType;
        Intrinsics.checkNotNullParameter(appId, "appId");
        int i = Keva.getRepo("com.bytedance.mgl.storage_transfer_record").getInt(appId, -1);
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mg_api_performance_opt");
        if (jSONObjectLIZIZ != null) {
            zOptBoolean = jSONObjectLIZIZ.optBoolean("storage", false);
        } else {
            zOptBoolean = false;
        }
        if (!zOptBoolean && i == 1) {
            storageTransferType = TransferTask.StorageTransferType.KEVA_TO_SP;
        } else {
            JSONObject jSONObjectLIZIZ2 = C472780IZd.LIZIZ("mg_api_performance_opt");
            if (jSONObjectLIZIZ2 != null && jSONObjectLIZIZ2.optBoolean("storage", false) && (i == -1 || i == 0)) {
                storageTransferType = TransferTask.StorageTransferType.SP_TO_KEVA;
            } else {
                storageTransferType = TransferTask.StorageTransferType.NOT_TRANSFER;
            }
        }
        if (storageTransferType == TransferTask.StorageTransferType.NOT_TRANSFER) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip transfer: ");
            sb.append(appId);
            BdpLogger.i("MiniGameStorageTransferManager", StringBuilderCache.release(sb));
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(new TransferTask(appId, storageTransferType), 364));
    }
}
