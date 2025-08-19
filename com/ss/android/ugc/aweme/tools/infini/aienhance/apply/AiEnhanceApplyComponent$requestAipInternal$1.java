package com.ss.android.ugc.aweme.tools.infini.aienhance.apply;

import X.C1G59;
import X.C2274291DtI;
import X.C500380Jd3;
import X.C527310KfO;
import X.C694510R5y;
import X.C760440TlX;
import X.C765390TtW;
import X.C767570Tx2;
import X.C768110Txu;
import X.InterfaceC768840Tz5;
import android.graphics.Rect;
import android.util.Size;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceFeatureTags;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.INLEFilterTypeEffectsEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AiEnhanceApplyComponent$requestAipInternal$1 implements InterfaceC768840Tz5<AIEnhanceApplyResourceModel> {
    public final /* synthetic */ AiEnhanceApplyComponent LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ C768110Txu LIZJ;
    public final /* synthetic */ long LIZLLL;
    public final /* synthetic */ Function0<Unit> LJ;
    public final /* synthetic */ Function0<Unit> LJFF;

    @Override // X.InterfaceC768840Tz5
    public final void onProgress(int i) {
        this.LIZ.w.LJFF(Integer.valueOf(i));
    }

    @Override // X.InterfaceC768840Tz5
    public final void LIZ(AigcEnhanceFeatureTags tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.LIZ.o = (String) CollectionsKt___CollectionsKt.firstOrNull((List) tags.getMainTags());
        this.LIZ.v.LJFF(tags.getDisplayTags());
    }

    @Override // X.InterfaceC768840Tz5
    public final void LIZIZ(List<? extends Effect> effects) {
        INLEFilterTypeEffectsEditor iNLEFilterTypeEffectsEditorLJIIIZ;
        Intrinsics.checkNotNullParameter(effects, "effects");
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAipInternal] onEffectResult, ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(effects, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(475), 31, null));
        C1G59.LIZJ(c765390TtW, StringBuilderCache.release(sb));
        AiEnhanceApplyComponent aiEnhanceApplyComponent = this.LIZ;
        String str = this.LIZIZ;
        for (Effect effect : effects) {
            PackEditor packEditor = aiEnhanceApplyComponent.k;
            if (packEditor != null && (iNLEFilterTypeEffectsEditorLJIIIZ = packEditor.LJIIIZ()) != null) {
                String effect_id = effect.getEffect_id();
                String unzipPath = effect.getUnzipPath();
                float f = aiEnhanceApplyComponent.n;
                String lutFallbackTag = aiEnhanceApplyComponent.o;
                if (lutFallbackTag == null) {
                    lutFallbackTag = AIEnhanceSwitch.LIZ().getLutFallbackTag();
                }
                iNLEFilterTypeEffectsEditorLJIIIZ.LJJ(effect_id, unzipPath, str, f, lutFallbackTag);
            }
        }
    }

    @Override // X.InterfaceC768840Tz5
    public final void onSuccess(Object obj, String key) {
        NLEPlayerPublic nLEPlayerPublicLIZ;
        INLETrackEditor iNLETrackEditorLJIIJ;
        AIEnhanceApplyResourceModel result = (AIEnhanceApplyResourceModel) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(result, "result");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> perfInfo = this.LIZJ.LIZIZ;
        long j = this.LIZLLL;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("request_success_cost", Long.valueOf(jCurrentTimeMillis - j));
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAipInternal] onSuccess, ");
        sb.append(key);
        sb.append(", ");
        sb.append(result);
        C1G59.LIZJ(c765390TtW, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[requestAipInternal] onSuccess, originPath:");
        sb2.append(this.LIZIZ);
        sb2.append(" aipPath:");
        sb2.append(result.LIZJ);
        C1G59.LIZJ(c765390TtW, StringBuilderCache.release(sb2));
        this.LIZ.getClass();
        AiEnhanceApplyComponent aiEnhanceApplyComponent = this.LIZ;
        String str = this.LIZIZ;
        Rect rect = this.LIZJ.LIZ;
        aiEnhanceApplyComponent.f13165m = str;
        aiEnhanceApplyComponent.p = result;
        String str2 = result.LIZJ;
        Size size = new Size(rect.width(), rect.height());
        if (str2 != null) {
            if (str2.length() != 0) {
                str = str2;
            }
            Pair pairLIZLLL = C527310KfO.LIZLLL(str);
            ClipComposer clipComposer = new ClipComposer();
            clipComposer.setFileUrl(str);
            clipComposer.setFileUri(str);
            clipComposer.setOriginRotation(0);
            int i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            clipComposer.setDuration(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            if (CreationReviewerExtKt.LLZZLLIL(aiEnhanceApplyComponent.getCreationData())) {
                i = 5000;
            }
            clipComposer.setEndTime(i);
            clipComposer.setType(InfiniResourceMode.IMAGE);
            clipComposer.setOriginWidth(((Number) pairLIZLLL.getFirst()).intValue());
            clipComposer.setOriginHeight(((Number) pairLIZLLL.getSecond()).intValue());
            CanvasClip canvasClip = (CanvasClip) CollectionsKt___CollectionsKt.first(C760440TlX.LIZ(CollectionsKt__CollectionsKt.mutableListOf(clipComposer), TuplesKt.to(Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight())), RatioUtils.INSTANCE.is9to16(((Number) pairLIZLLL.getFirst()).intValue() / ((Number) pairLIZLLL.getSecond()).floatValue()), null));
            PackEditor packEditor = aiEnhanceApplyComponent.k;
            if (packEditor != null && (iNLETrackEditorLJIIJ = packEditor.LJIIJ()) != null) {
                iNLETrackEditorLJIIJ.LJJJJI(canvasClip, 0, RenderBuz.AI_ENHANCE);
            }
            C767570Tx2 c767570Tx2 = aiEnhanceApplyComponent.l;
            if (c767570Tx2 != null && (nLEPlayerPublicLIZ = c767570Tx2.LIZ()) != null) {
                nLEPlayerPublicLIZ.LLIL();
            }
        }
        aiEnhanceApplyComponent.JZ(aiEnhanceApplyComponent.n);
        if (AIEnhanceSwitch.LIZ().getDebugInfo() || Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
            aiEnhanceApplyComponent.s.setValue(result.LIZ.toFeatureContent());
            aiEnhanceApplyComponent.f13166t.setValue(result.LIZ());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HashMap<String, Object> perfInfo2 = this.LIZJ.LIZIZ;
        Intrinsics.checkNotNullParameter(perfInfo2, "perfInfo");
        perfInfo2.put("apply_resource_cost", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
        this.LJ.invoke();
    }

    @Override // X.InterfaceC768840Tz5
    public final void LIZJ(String key, String errorMsg, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> perfInfo = this.LIZJ.LIZIZ;
        long j = this.LIZLLL;
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        perfInfo.put("request_fail_cost", Long.valueOf(jCurrentTimeMillis - j));
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAipInternal] onFailed, key：");
        sb.append(key);
        sb.append(", errorMsg：");
        sb.append(errorMsg);
        sb.append(" ,rawErrorMsg:");
        sb.append(str);
        C1G59.LJI(c765390TtW, StringBuilderCache.release(sb));
        String creationId = this.LIZ.getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        HashMap<String, Object> extra = this.LIZJ.LIZIZ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        AIEnhancePerfHelper.LJ(-1, creationId, "ai_enhance_apply", errorMsg, str, extra);
        this.LIZ.getClass();
        C694510R5y<String> c694510R5y = this.LIZ.y;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key:");
        sb2.append(key);
        sb2.append("\nrawErrorMsg:");
        sb2.append(str);
        c694510R5y.LJFF(StringBuilderCache.release(sb2));
        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(this.LIZ), errorMsg);
        this.LJFF.invoke();
    }

    public AiEnhanceApplyComponent$requestAipInternal$1(AiEnhanceApplyComponent aiEnhanceApplyComponent, String str, C768110Txu c768110Txu, long j, Function0<Unit> function0, Function0<Unit> function02) {
        this.LIZ = aiEnhanceApplyComponent;
        this.LIZIZ = str;
        this.LIZJ = c768110Txu;
        this.LIZLLL = j;
        this.LJ = function0;
        this.LJFF = function02;
    }
}
