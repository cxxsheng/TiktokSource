package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GU1;
import X.C1301720jrz;
import X.C2268221DjV;
import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import android.app.Application;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes2.dex */
public abstract class BaseEffectDownloadHandler<T> implements InterfaceC426510GhC {
    public final C0GU1 LIZ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    public abstract String LJ(T t2);

    public abstract List<T> LJFF(AwemeDraft awemeDraft);

    public abstract String LJI(T t2);

    public abstract String LJIIIIZZ();

    public void LJIIJJI(AwemeDraft draft, Map<String, ? extends Effect> effectIdToEffectMap) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(effectIdToEffectMap, "effectIdToEffectMap");
    }

    public void LJIIL(Effect effect, Object obj) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    public abstract void LJIILIIL(T t2, String str);

    public boolean LJIILJJIL(T t2) {
        return false;
    }

    public C0GU1 LJII() {
        return this.LIZ;
    }

    public BaseEffectDownloadHandler() {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        this.LIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public boolean LJIIIZ(String str) {
        return FileUtils.LIZJ(str);
    }

    public boolean LJIILL(T t2) {
        Integer intOrNull;
        String strLJ = LJ(t2);
        if (strLJ == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJ)) == null || intOrNull.intValue() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC426510GhC
    public C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseEffectDownloadHandler] ");
        sb.append(LJIIIIZZ());
        sb.append(" starts check");
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        HashSet hashSet = new HashSet();
        for (T t2 : LJFF(params.LIZ)) {
            if (LJIILL(t2) && (!LJIIIZ(LJI(t2)) || LJIILJJIL(t2))) {
                String strLJ = LJ(t2);
                if (strLJ != null) {
                    hashSet.add(strLJ);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            params.LJ.put(LJIIIIZZ(), hashSet);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[BaseEffectDownloadHandler] ");
            sb2.append(LJIIIIZZ());
            sb2.append(" need to download: ");
            sb2.append(hashSet);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
            return C429090GlM.LJII;
        }
        return C429090GlM.LJI;
    }

    @Override // X.InterfaceC426510GhC
    public C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseEffectDownloadHandler] ");
        sb.append(LJIIIIZZ());
        sb.append(" starts download");
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        DraftMobUtils.LJIILIIL(params.LIZ, false, LJIIIIZZ(), null);
        HashSet hashSet = (HashSet) params.LJ.get(LJIIIIZZ());
        if (hashSet == null) {
            return C429090GlM.LJI;
        }
        C0GU1 c0gu1LJII = LJII();
        Context context = params.LIZJ.get();
        if (context != null) {
            C1301720jrz.LIZIZ(new ALambdaS534S0200000_9(context, c0gu1LJII, 44));
        }
        Map<String, ? extends Effect> mapLIZ = BaseEffectDownloadHandlerKt.LIZ(c0gu1LJII, hashSet, progressCallback);
        LJIIJJI(params.LIZ, mapLIZ);
        ArrayList arrayList = new ArrayList();
        DraftMobUtils.LJIILIIL(params.LIZ, true, LJIIIIZZ(), null);
        for (T t2 : LJFF(params.LIZ)) {
            if (LJIILL(t2)) {
                String strLJI = LJI(t2);
                Effect effect = mapLIZ.get(LJ(t2));
                if (effect != null) {
                    LJIIL(effect, t2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[BaseEffectDownloadHandler] ");
                    sb2.append(LJIIIIZZ());
                    sb2.append(" replace path: ");
                    sb2.append(strLJI);
                    sb2.append(" -> ");
                    sb2.append(effect.getUnzipPath());
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                    AwemeDraft draft = params.LIZ;
                    String path = effect.getUnzipPath();
                    Intrinsics.checkNotNullParameter(draft, "draft");
                    Intrinsics.checkNotNullParameter(path, "path");
                    LJIILIIL(t2, path);
                }
                if (!LJIIIZ(LJI(t2))) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[BaseEffectDownloadHandler] ");
                    sb3.append(LJIIIIZZ());
                    sb3.append(" download failed: ");
                    sb3.append(LJI(t2));
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                    arrayList.add(t2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return C429090GlM.LJI;
        }
        return LJIIJ(params, mapLIZ, arrayList);
    }

    public C429090GlM LJIIJ(C426490GhA params, Map<String, ? extends Effect> idToEffectsMap, List<? extends T> failedObjects) {
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(idToEffectsMap, "idToEffectsMap");
        Intrinsics.checkNotNullParameter(failedObjects, "failedObjects");
        Context context = params.LIZJ.get();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f112681);
        } else {
            string = null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = failedObjects.iterator();
        while (it.hasNext()) {
            String strLJ = LJ(it.next());
            if (strLJ != null) {
                arrayList.add(strLJ);
            }
        }
        return new C429090GlM(-401, string, null, true, 3, arrayList, 32);
    }
}
