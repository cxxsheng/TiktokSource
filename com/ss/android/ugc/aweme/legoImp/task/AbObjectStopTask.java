package com.ss.android.ugc.aweme.legoImp.task;

import X.C02F1;
import X.C02F7;
import X.C1259150ilK;
import X.C1259160ilL;
import X.C1290830jaQ;
import X.C1290880jaV;
import X.C446101hg;
import X.InterfaceC1259170ilM;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaConstants;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonUtil;
import com.google.gson.JsonElement;
import com.google.gson.internal.bind.ProxyJsonReader;
import com.google.gson.stream.JsonReader;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.StringReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class AbObjectStopTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C02F7 c02f7;
        C1259150ilK.LIZJ = true;
        if (C1259150ilK.LIZ == 1) {
            C1259150ilK.LIZ = 2;
        }
        if (C1259150ilK.LIZIZ) {
            if (C02F1.LIZ()) {
                c02f7 = new C02F7() { // from class: X.02F5
                    @Override // X.C02F7
                    public final String get(String str) {
                        Object objLIZIZ = ConfigCacheManager.LIZIZ(str);
                        if (objLIZIZ == null) {
                            return null;
                        }
                        if (objLIZIZ instanceof String) {
                            return (String) objLIZIZ;
                        }
                        if (objLIZIZ instanceof JsonElement) {
                            return objLIZIZ.toString();
                        }
                        return C02F2.INSTANCE.getKeva().getString(str, null);
                    }
                };
            } else {
                c02f7 = new C02F7() { // from class: X.02F6
                    @Override // X.C02F7
                    public final String get(String str) {
                        return C02F2.INSTANCE.getKeva().getString(str, null);
                    }
                };
            }
            Keva kevaLIZLLL = C1259150ilK.LIZLLL();
            for (String str : kevaLIZLLL.buildNewMap(KevaConstants.FLAG_CURRENT_KEY_MAP).keySet()) {
                if (str != null) {
                    String str2 = C1259150ilK.LJIIIIZZ;
                    if (str.startsWith(str2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append(C1259150ilK.LIZJ());
                        if (!str.startsWith(StringBuilderCache.release(sb))) {
                            kevaLIZLLL.erase(str);
                        }
                    }
                }
            }
            Keva kevaLIZLLL2 = C1259150ilK.LIZLLL();
            HashSet hashSet = new HashSet();
            for (Map.Entry<String, Class> entry : C1259150ilK.LJI.entrySet()) {
                String key = entry.getKey();
                Boolean bool = Boolean.TRUE;
                ConcurrentHashMap<String, Boolean> concurrentHashMap = C1259150ilK.LJII;
                if (!bool.equals(concurrentHashMap.get(key)) && (!kevaLIZLLL2.contains(C1259150ilK.LJFF(key)) || Boolean.FALSE.equals(concurrentHashMap.get(key)))) {
                    hashSet.add(entry.getKey());
                }
            }
            System.currentTimeMillis();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                Class cls = C1259150ilK.LJI.get(str3);
                try {
                    String str4 = c02f7.get(str3);
                    if (str4 == null) {
                        continue;
                    } else {
                        if (C1259150ilK.LJFF == null) {
                            synchronized (C1259150ilK.class) {
                                if (C1259150ilK.LJFF == null) {
                                    C1259150ilK.LJFF = new Gson();
                                }
                            }
                        }
                        Gson gson = C1259150ilK.LJFF;
                        C1290830jaQ c1290830jaQ = new C1290830jaQ();
                        ProxyJsonReader proxyJsonReader = new ProxyJsonReader(new JsonReader(new StringReader(str4)), c1290830jaQ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(proxyJsonReader, GsonUtil.readLenient(gson));
                        Object objFromJson = gson.fromJson(proxyJsonReader, cls);
                        if (objFromJson != null) {
                            byte[] bArrLIZIZ = C1290880jaV.LIZIZ(objFromJson, c1290830jaQ);
                            C1259150ilK.LIZIZ(str4, objFromJson, gson, bArrLIZIZ, cls);
                            Keva kevaLIZLLL3 = C1259150ilK.LIZLLL();
                            String strLJFF = C1259150ilK.LJFF(str3);
                            if (bArrLIZIZ != null) {
                                kevaLIZLLL3.storeBytes(strLJFF, bArrLIZIZ);
                            } else if (kevaLIZLLL3.contains(strLJFF)) {
                                kevaLIZLLL3.erase(strLJFF);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.abo3", "ubscon", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            kevaLIZLLL2.storeLong("bson_app_version", AppContextManager.INSTANCE.getUpdateVersionCode());
            if (C1259150ilK.LJIIJJI) {
                InterfaceC1259170ilM.LIZ.getClass();
                C1259160ilL.LIZIZ.clear();
                ((ConcurrentHashMap) C446101hg.LIZ).clear();
            }
        }
    }
}
