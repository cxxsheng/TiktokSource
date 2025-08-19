package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CanvasNewStyleEffectRestoreHandler extends BaseEffectDownloadHandler<Effect> {
    public final String LIZIZ = "effect_canvas_new_style";
    public AwemeDraft LIZJ;

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJI(Effect effect) {
        Effect obj = effect;
        Intrinsics.checkNotNullParameter(obj, "obj");
        return obj.getUnzipPath();
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final String LJ(Effect effect) {
        Effect obj = effect;
        Intrinsics.checkNotNullParameter(obj, "obj");
        String original_effect_id = obj.getOriginal_effect_id();
        if (original_effect_id == null || original_effect_id.length() == 0) {
            return obj.getEffectId();
        }
        return original_effect_id;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final List<Effect> LJFF(AwemeDraft draft) {
        CanvasExtra extra;
        CanvasVideoData canvasVideoDataLJIJJ;
        List<CanvasFilterParam> transformInfo;
        CanvasFilterParam canvasFilterParam;
        CanvasVideoData canvasVideoDataLJIJJ2;
        List<CanvasFilterParam> transformInfo2;
        CanvasFilterParam canvasFilterParam2;
        String effectId;
        Effect effect;
        Intrinsics.checkNotNullParameter(draft, "draft");
        ArrayList arrayList = new ArrayList();
        CanvasVideoData canvasVideoDataLJIJJ3 = draft.LJIJJ();
        if (canvasVideoDataLJIJJ3 != null && (extra = canvasVideoDataLJIJJ3.getExtra()) != null && extra.getCanvasNewStyle() && (canvasVideoDataLJIJJ = draft.LJIJJ()) != null && (transformInfo = canvasVideoDataLJIJJ.getTransformInfo()) != null && (canvasFilterParam = transformInfo.get(0)) != null && canvasFilterParam.getAnimPath() != null && canvasFilterParam.getEffectId() != null) {
            String animPath = canvasFilterParam.getAnimPath();
            if ((animPath == null || !new File(animPath).exists()) && (canvasVideoDataLJIJJ2 = draft.LJIJJ()) != null && (transformInfo2 = canvasVideoDataLJIJJ2.getTransformInfo()) != null && (canvasFilterParam2 = transformInfo2.get(0)) != null && (effectId = canvasFilterParam2.getEffectId()) != null && (effect = BaseEffectDownloadHandlerKt.LIZ(this.LIZ, CollectionsKt__CollectionsKt.arrayListOf(effectId), AFLambdaS362S0000000_9.get$arr$(449)).get(effectId)) != null) {
                arrayList.add(effect);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shareDailyNewStyleLog draft recover file not exist ");
            sb.append(canvasFilterParam.getAnimPath());
            StringBuilderCache.release(sb);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final void LJIIL(Effect newDownloadEffect, Object draftEffect) {
        Intrinsics.checkNotNullParameter(draftEffect, "draftEffect");
        Intrinsics.checkNotNullParameter(newDownloadEffect, "newDownloadEffect");
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final void LJIILIIL(Effect obj, String path) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(path, "path");
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.BaseEffectDownloadHandler
    public final void LJIIJJI(AwemeDraft draft, Map<String, ? extends Effect> effectIdToEffectMap) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(effectIdToEffectMap, "effectIdToEffectMap");
        if (this.LIZJ == null) {
            this.LIZJ = draft;
        }
    }
}
