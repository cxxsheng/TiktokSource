package com.ss.ugc.effectplatform.task;

import X.C2315491FdY;
import X.C2317171FgG;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.C405930Fp6;
import X.InterfaceC2315181Fd3;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchPanelEffectListCacheTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final String LJIIJ;
    public final Map<String, String> LJIIJJI;
    public final String LJIIL;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 483));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [com.ss.android.ugc.effectmanager.effect.model.EffectChannelModel] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.ss.android.ugc.effectmanager.effect.model.EffectChannelModel] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0Fp6] */
    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        C2315491FdY c2315491FdYQueryToStream;
        FileManager fileManager;
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII);
        Throwable th = null;
        ?? r3 = 0;
        if (interfaceC2315181Fd3 == null) {
            c2315491FdYQueryToStream = null;
        } else {
            c2315491FdYQueryToStream = interfaceC2315181Fd3.queryToStream(C2317171FgG.LJIIJ(this.LJIIIZ.LJFF, this.LJIIJ));
        }
        if (c2315491FdYQueryToStream == null) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10004), 110));
            return;
        }
        try {
            fileManager = FileManager.LIZ;
            String strLJII = FileManager.LJII(fileManager, c2315491FdYQueryToStream);
            IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
            if (iJsonConverter != null) {
                th = (EffectChannelModel) iJsonConverter.LIZ.convertJsonToObj(strLJII, EffectChannelModel.class);
                r3 = th;
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.u.eff1.ta.FetchPanelEffectListCacheTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("Json Parse Exception: ", th2);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("FetchPanelEffectListCacheTask", strStringPlus, th);
                InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII);
                if (interfaceC2315181Fd32 != null) {
                    interfaceC2315181Fd32.remove(C2317171FgG.LJIIJ(this.LJIIIZ.LJFF, this.LJIIJ));
                }
                fileManager = FileManager.LIZ;
                r3 = th;
            } catch (Throwable th3) {
                FileManager.LIZ.getClass();
                FileManager.LIZIZ(c2315491FdYQueryToStream);
                throw th3;
            }
        }
        fileManager.getClass();
        FileManager.LIZIZ(c2315491FdYQueryToStream);
        if (r3 != 0 && r3.checkValued()) {
            if (this.LJIIIZ.LJJJIL) {
                List<Effect> effect_list = r3.getEffect_list();
                if (effect_list != null) {
                    Iterator it = effect_list.iterator();
                    while (it.hasNext()) {
                        if (!((Effect) it.next()).verifySign()) {
                            break;
                        }
                    }
                }
                List<Effect> collection_list = r3.getCollection_list();
                if (collection_list != null) {
                    Iterator it2 = collection_list.iterator();
                    while (it2.hasNext()) {
                        if (!((Effect) it2.next()).verifySign()) {
                        }
                    }
                }
            }
            EffectChannelResponse effectChannelResponseLIZ = new C405930Fp6(this.LJIIJ, this.LJIIIZ.LJIIIZ, true).LIZ(r3);
            Map<String, String> map = this.LJIIJJI;
            if (map != null && Intrinsics.areEqual(map.get("is_on_success_current_thread"), ProfileManager.VERSION)) {
                IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIIIZ.LJJJ.LIZ(this.LJIIL);
                if (iEffectPlatformBaseListenerLIZ != null) {
                    iEffectPlatformBaseListenerLIZ.onSuccess(effectChannelResponseLIZ);
                }
                this.LJIIIZ.LJJJ.LIZJ(this.LJIIL);
                return;
            }
            LJIIIIZZ(new ALambdaS575S0200000_50(this, effectChannelResponseLIZ, 111));
            return;
        }
        LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10004), 110));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchPanelEffectListCacheTask(EffectConfig effectConfig, String panel, String taskFlag, Map map) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = panel;
        this.LJIIJJI = map;
        this.LJIIL = taskFlag;
    }
}
