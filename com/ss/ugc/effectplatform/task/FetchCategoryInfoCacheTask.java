package com.ss.ugc.effectplatform.task;

import X.C2315491FdY;
import X.C2317171FgG;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.model.CategoryInfoResponse;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.List;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchCategoryInfoCacheTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final List<Integer> LJIIL;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 479));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        C2315491FdY c2315491FdYQueryToStream;
        FileManager fileManager;
        CategoryInfoResponse categoryInfoResponse;
        String strLJII;
        IJsonConverter iJsonConverter;
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII);
        if (interfaceC2315181Fd3 == null) {
            c2315491FdYQueryToStream = null;
        } else {
            c2315491FdYQueryToStream = interfaceC2315181Fd3.queryToStream(C2317171FgG.LIZIZ(this.LJIIIZ.LJFF, this.LJIIJ, this.LJIIL));
        }
        try {
            if (c2315491FdYQueryToStream == null) {
                ExceptionResult exceptionResult = new ExceptionResult(10004);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("FetchCategoryInfoCacheTask", strStringPlus, null);
                LJIIIIZZ(new ALambdaS575S0200000_50(this, exceptionResult, 97));
                return;
            }
            try {
                fileManager = FileManager.LIZ;
                strLJII = FileManager.LJII(fileManager, c2315491FdYQueryToStream);
                iJsonConverter = this.LJIIIZ.LJIJJLI;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchCategoryInfoCacheTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                String strStringPlus2 = Intrinsics.stringPlus("Json Parse Exception: ", e);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZIZ("FetchCategoryInfoCacheTask", strStringPlus2, null);
                fileManager = FileManager.LIZ;
            }
            if (iJsonConverter != null) {
                categoryInfoResponse = (CategoryInfoResponse) iJsonConverter.LIZ.convertJsonToObj(strLJII, CategoryInfoResponse.class);
            } else {
                categoryInfoResponse = null;
            }
            fileManager.getClass();
            FileManager.LIZIZ(c2315491FdYQueryToStream);
            if (categoryInfoResponse != null && categoryInfoResponse.checkValue()) {
                CategoryInfoModelList data = categoryInfoResponse.getData();
                if (data == null) {
                    return;
                }
                LJIIIIZZ(new ALambdaS575S0200000_50(this, data, 98));
                return;
            }
            ExceptionResult exceptionResult2 = new ExceptionResult(10004);
            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
            String strStringPlus3 = Intrinsics.stringPlus("Failed: ", exceptionResult2);
            c2318031Fhe3.getClass();
            C2318031Fhe.LIZIZ("FetchCategoryInfoCacheTask", strStringPlus3, null);
            LJIIIIZZ(new ALambdaS575S0200000_50(this, exceptionResult2, 97));
        } catch (Throwable th) {
            FileManager.LIZ.getClass();
            FileManager.LIZIZ(c2315491FdYQueryToStream);
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchCategoryInfoCacheTask(EffectConfig effectConfig, String panel, String taskFlag, List<Integer> categoryIds) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = panel;
        this.LJIIJJI = taskFlag;
        this.LJIIL = categoryIds;
    }
}
