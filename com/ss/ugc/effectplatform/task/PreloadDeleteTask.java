package com.ss.ugc.effectplatform.task;

import X.C2314971Fci;
import X.C2315001Fcl;
import X.C2315061Fcr;
import X.C2315971FeK;
import X.C2318031Fhe;
import X.InterfaceC2316351Few;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import bytekn.foundation.io.file.FileManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.model.net.DeleteCmd;
import java.util.List;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PreloadDeleteTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final DeleteCmd LJIIJ;
    public final InterfaceC2316351Few LJIIJJI;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        try {
            LJIIIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.PreloadDeleteTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 489));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ() {
        Cursor cursorRawQuery;
        DeleteCmd deleteCmd = this.LJIIJ;
        if (deleteCmd == null) {
            return;
        }
        deleteCmd.getBusi_key_list();
        List<String> resource_key_list = this.LJIIJ.getResource_key_list();
        C2314971Fci c2314971FciLIZ = C2315971FeK.LIZ(this.LJIIIZ.LJJIJIIJI);
        if (resource_key_list != null) {
            for (Object resourceKey : resource_key_list) {
                C2315061Fcr c2315061Fcr = null;
                if (c2314971FciLIZ != null) {
                    Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
                    SQLiteDatabase sQLiteDatabaseLIZIZ = c2314971FciLIZ.LIZIZ();
                    if (sQLiteDatabaseLIZIZ != null) {
                        try {
                            cursorRawQuery = sQLiteDatabaseLIZIZ.rawQuery("select * from preload_table where resource_key=?", new String[]{resourceKey});
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.PreloadDBManager", "queryByResourceKey", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (cursorRawQuery != null) {
                            if (cursorRawQuery.moveToFirst() && !cursorRawQuery.isAfterLast()) {
                                String string = cursorRawQuery.getString(0);
                                Intrinsics.checkNotNullExpressionValue(string, "result.getString(0)");
                                String string2 = cursorRawQuery.getString(1);
                                Intrinsics.checkNotNullExpressionValue(string2, "result.getString(1)");
                                String string3 = cursorRawQuery.getString(2);
                                Intrinsics.checkNotNullExpressionValue(string3, "result.getString(2)");
                                String string4 = cursorRawQuery.getString(3);
                                Intrinsics.checkNotNullExpressionValue(string4, "result.getString(3)");
                                long j = cursorRawQuery.getLong(4);
                                String string5 = cursorRawQuery.getString(5);
                                Intrinsics.checkNotNullExpressionValue(string5, "result.getString(5)");
                                c2315061Fcr = new C2315061Fcr(string, string2, string3, string4, j, string5);
                            }
                            cursorRawQuery.close();
                            if (c2315061Fcr != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(this.LJIIIZ.LJIIJ);
                                FileManager.LIZ.getClass();
                                sb.append(FileManager.LJFF);
                                sb.append(c2315061Fcr.LIZ);
                                String strRelease = StringBuilderCache.release(sb);
                                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[预加载][配置处理][删除过期文件");
                                sb2.append(c2315061Fcr.LIZ);
                                sb2.append(']');
                                String strRelease2 = StringBuilderCache.release(sb2);
                                c2318031Fhe.getClass();
                                C2318031Fhe.LIZLLL("JKL", strRelease2);
                                FileManager.LJIILJJIL(strRelease);
                                c2314971FciLIZ.LIZLLL(c2315061Fcr.LIZ);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadDeleteTask(EffectConfig effectConfig, DeleteCmd deleteCmd, String taskFlag, C2315001Fcl listener) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = deleteCmd;
        this.LJIIJJI = listener;
    }
}
