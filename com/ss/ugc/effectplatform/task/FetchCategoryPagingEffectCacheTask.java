package com.ss.ugc.effectplatform.task;

import X.C2315491FdY;
import X.C2317171FgG;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.CategoryEffectListResponse;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchCategoryPagingEffectCacheTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 480));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.ss.ugc.effectplatform.model.net.CategoryEffectListResponse] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.1FgY, com.ss.ugc.effectplatform.model.net.CategoryEffectListResponse] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        C2315491FdY c2315491FdYQueryToStream;
        FileManager fileManager;
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII);
        Throwable th = null;
        ?? r5 = 0;
        if (interfaceC2315181Fd3 == null) {
            c2315491FdYQueryToStream = null;
        } else {
            c2315491FdYQueryToStream = interfaceC2315181Fd3.queryToStream(C2317171FgG.LIZJ(this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIIJ, this.LJIIL));
        }
        if (c2315491FdYQueryToStream == null) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10004), 99));
            return;
        }
        try {
            fileManager = FileManager.LIZ;
            String strLJII = FileManager.LJII(fileManager, c2315491FdYQueryToStream);
            IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
            if (iJsonConverter != null) {
                th = (CategoryEffectListResponse) iJsonConverter.LIZ.convertJsonToObj(strLJII, CategoryEffectListResponse.class);
                r5 = th;
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.u.eff1.ta.FetchCategoryPagingEffectCacheTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("Json Parse Exception: ", th2);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("FetchCategoryPagingEffectCacheTask", strStringPlus, th);
                fileManager = FileManager.LIZ;
                r5 = th;
            } catch (Throwable th3) {
                FileManager.LIZ.getClass();
                FileManager.LIZIZ(c2315491FdYQueryToStream);
                throw th3;
            }
        }
        fileManager.getClass();
        FileManager.LIZIZ(c2315491FdYQueryToStream);
        if (r5 == 0 || !r5.checkValue() || (this.LJIIIZ.LJJJIL && !r5.verifySign())) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10004), 99));
            return;
        }
        CategoryPageModel data = r5.getData();
        if (data == null) {
            return;
        }
        CategoryEffectModel category_effects = data.getCategory_effects();
        if (category_effects != null) {
            category_effects.setCache(true);
        }
        LJIIIIZZ(new ALambdaS575S0200000_50(this, data, 100));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchCategoryPagingEffectCacheTask(EffectConfig effectConfig, String panel, String taskFlag, String str, int i, int i2, int i3) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = panel;
        this.LJIIJJI = taskFlag;
        this.LJIIL = str;
        this.LJIILIIL = i;
        this.LJIILJJIL = i2;
        this.LJIILL = i3;
    }
}
