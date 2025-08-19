package com.ss.ugc.effectplatform.task;

import X.C2314821FcT;
import X.C2315491FdY;
import X.C2317171FgG;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import java.util.List;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class QueryInfoStickerListCacheTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final String LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final String LJIILIIL;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 490));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        C2315491FdY c2315491FdYQueryToStream;
        QueryInfoStickerResponse queryInfoStickerResponse;
        List<InfoStickerEffect> effects;
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII);
        List<InfoStickerEffect> collection = null;
        if (interfaceC2315181Fd3 == null) {
            c2315491FdYQueryToStream = null;
        } else {
            c2315491FdYQueryToStream = interfaceC2315181Fd3.queryToStream(C2317171FgG.LJ(this.LJIIJJI, this.LJIIL, this.LJIIIZ.LJFF, this.LJIIJ));
        }
        if (c2315491FdYQueryToStream == null) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10004), 122));
            return;
        }
        try {
            String strLJII = FileManager.LJII(FileManager.LIZ, c2315491FdYQueryToStream);
            IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
            if (iJsonConverter != null) {
                queryInfoStickerResponse = (QueryInfoStickerResponse) iJsonConverter.LIZ.convertJsonToObj(strLJII, QueryInfoStickerResponse.class);
            } else {
                queryInfoStickerResponse = null;
            }
            FileManager.LIZIZ(c2315491FdYQueryToStream);
            if (queryInfoStickerResponse != null && queryInfoStickerResponse.checkValue()) {
                C2314821FcT c2314821FcT = C2314821FcT.LIZ;
                String str = this.LJIIIZ.LJIIIZ;
                QueryInfoStickerListModel data = queryInfoStickerResponse.getData();
                if (data == null) {
                    effects = null;
                } else {
                    effects = data.getEffects();
                }
                c2314821FcT.getClass();
                C2314821FcT.LJI(str, effects);
                String str2 = this.LJIIIZ.LJIIIZ;
                QueryInfoStickerListModel data2 = queryInfoStickerResponse.getData();
                if (data2 != null) {
                    collection = data2.getCollection();
                }
                C2314821FcT.LJI(str2, collection);
                LJIIIIZZ(new ALambdaS575S0200000_50(this, queryInfoStickerResponse, 123));
                return;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.u.eff1.ta.QueryInfoStickerListCacheTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("Json Parse Exception: ", th);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("FetchCategoryEffectCacheTask", strStringPlus, null);
            } finally {
                FileManager.LIZ.getClass();
                FileManager.LIZIZ(c2315491FdYQueryToStream);
            }
        }
        LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10004), 122));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueryInfoStickerListCacheTask(EffectConfig effectConfig, String panel, Integer num, Integer num2, String taskId) {
        super(taskId, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = panel;
        this.LJIIJJI = num;
        this.LJIIL = num2;
        this.LJIILIIL = taskId;
    }
}
