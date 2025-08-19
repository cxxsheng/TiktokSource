package com.ss.android.ugc.aweme.tools.infini.base.scenario;

import X.C0SR3;
import X.C2248641Ct1;
import X.C725390SQs;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.env.CreativeMonitorExperimentGetter;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NLECanvasClip extends CanvasClip {
    public final ConcurrentHashMap<String, INLEDecoration> decorationMap;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip
    public Map<String, INLEDecoration> getDecorationMap() {
        return this.decorationMap;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip
    public void addDecoration(INLEDecoration decoration) {
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        this.decorationMap.put(decoration.getClass().getSimpleName(), decoration);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip
    public <IMPL extends INLEDecoration> IMPL getDecoration(Class<IMPL> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        INLEDecoration iNLEDecoration = this.decorationMap.get(clazz.getSimpleName());
        if (iNLEDecoration instanceof INLEDecoration) {
            return (IMPL) iNLEDecoration;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NLECanvasClip newClipCopy(String resourcePath) {
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        NLECanvasClip nLECanvasClip = new NLECanvasClip(getBusinessId(), resourcePath, getOriginalPath(), getResourceType(), getRotation(), getResourceWidth(), getResourceHeight(), getDuration(), getUuid(), getVolume(), getEnable());
        nLECanvasClip.setOriginAudioBusinessId(getOriginAudioBusinessId());
        Set<Map.Entry<String, INLEDecoration>> setEntrySet = this.decorationMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            nLECanvasClip.decorationMap.put(entry.getKey(), entry.getValue());
        }
        return nLECanvasClip;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLECanvasClip(String businessId, String resourcePath, String originalPath, int i, int i2, int i3, int i4, int i5, String uuid, float f, Boolean bool) {
        super(businessId, resourcePath, originalPath, i, i2, i3, i4, i5, uuid, f, bool);
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(originalPath, "originalPath");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (((Boolean) FixResourcePathIsNullOptimized.LIZ.getValue()).booleanValue() && resourcePath.length() == 0 && originalPath.length() == 0) {
            CreativeMonitorExperimentGetter creativeMonitorExperimentGetter = CreativeMonitorExperimentGetter.LIZ;
            NLECanvasClipIllegalParamsException nLECanvasClipIllegalParamsException = new NLECanvasClipIllegalParamsException();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resourcePath(");
            sb.append(resourcePath);
            sb.append("), originalPath(");
            sb.append(originalPath);
            sb.append(')');
            creativeMonitorExperimentGetter.LIZ(StringBuilderCache.release(sb), nLECanvasClipIllegalParamsException);
            C0SR3 c0sr3 = C0SR3.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resourcePath(");
            sb2.append(resourcePath);
            sb2.append("), originalPath(");
            sb2.append(originalPath);
            sb2.append(") | ");
            sb2.append(Log.getStackTraceString(new Exception()));
            C725390SQs.LIZ(c0sr3, StringBuilderCache.release(sb2));
            C2248641Ct1.LIZIZ(AFLambdaS316S0000000_18.get$arr$(530));
        }
        this.decorationMap = new ConcurrentHashMap<>();
    }
}
