package kotlin.jvm.internal;

import X.C0GJP;
import X.C418540GMn;
import android.content.Context;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.CameraSupportsCommentAndReplyCameraDefaultLandingTab;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraFixMusic;
import com.ss.android.ugc.aweme.services.composer.camera.ModeDsl;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraSyncJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS3S3200000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S3200000_9 aLambdaS3S3200000_9, Object obj) {
        String nickname;
        String str;
        ModeDsl mode = (ModeDsl) obj;
        Intrinsics.checkNotNullParameter(mode, "$this$mode");
        mode.setCurrentMode(aLambdaS3S3200000_9.s1);
        User user = (User) aLambdaS3S3200000_9.l4;
        if (user == null) {
            nickname = "未知用户";
        } else {
            nickname = user.getNickname();
        }
        String str2 = aLambdaS3S3200000_9.s1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("评论 @");
        sb.append(nickname);
        mode.setModeName(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(str2, StringBuilderCache.release(sb))));
        mode.setAllowMode(CollectionsKt__CollectionsKt.mutableListOf(aLambdaS3S3200000_9.s0, aLambdaS3S3200000_9.s2, aLambdaS3S3200000_9.s1));
        if (EzPermission.isAllGranted((Context) aLambdaS3S3200000_9.l3, "android.permission.RECORD_AUDIO", "android.permission.CAMERA")) {
            if (((Boolean) CameraSupportsCommentAndReplyCameraDefaultLandingTab.LIZ.getValue()).booleanValue()) {
                str = UGCMonitor.TYPE_PHOTO;
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
        } else {
            str = aLambdaS3S3200000_9.s2;
        }
        mode.setSubModeIndicator(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(aLambdaS3S3200000_9.s1, str)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S3200000_9 aLambdaS3S3200000_9, Object obj) {
        String effectId;
        AIGCUGCLORAData aIGCUGCLORADataCopy;
        String json;
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        Effect effect = (Effect) aLambdaS3S3200000_9.l3;
        if ((effect == null || (effectId = effect.getEffectId()) == null) && (effectId = aLambdaS3S3200000_9.s2) == null) {
            effectId = "";
        }
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        String strLJIIJ = ((AIGCLoraSyncJumper) aLambdaS3S3200000_9.l4).LJIIJ;
        Integer num = null;
        if (strLJIIJ == null) {
            Effect effect2 = (Effect) aLambdaS3S3200000_9.l3;
            if (effect2 != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect2);
            } else {
                strLJIIJ = null;
            }
        }
        AIGCUGCLORAData aIGCUGCLORAData = ((AIGCLoraSyncJumper) aLambdaS3S3200000_9.l4).LJI;
        if (aIGCUGCLORAData != null) {
            aIGCUGCLORADataCopy = aIGCUGCLORAData.copy(aIGCUGCLORAData.isLoraUGC, aIGCUGCLORAData.needGenerateSticker, aIGCUGCLORAData.ugcPrompts, aIGCUGCLORAData.queueBackground, aIGCUGCLORAData.draftCover, aIGCUGCLORAData.hasTriggeredAutoMusic, aIGCUGCLORAData.isCreateRole, aIGCUGCLORAData.inputWordCount, aIGCUGCLORAData.keywordCount, aIGCUGCLORAData.aigcGeneratedMode, aIGCUGCLORAData.aiTabName, aIGCUGCLORAData.originalPropId, aIGCUGCLORAData.lokiParamStr, aLambdaS3S3200000_9.s1, aIGCUGCLORAData.modelUserType, aIGCUGCLORAData.postProcessEffect, aIGCUGCLORAData.hasAppliedPostProcessEffect, aIGCUGCLORAData.fromCustomKeywords, aIGCUGCLORAData.originalUgcPrompts, aIGCUGCLORAData.hasRole, aIGCUGCLORAData.postResultPath, aIGCUGCLORAData.postWatermarkResultPath, aIGCUGCLORAData.refImageResources, aIGCUGCLORAData.originalParams, aIGCUGCLORAData.postFirstFramePath, aIGCUGCLORAData.postProcessEffectUuid, aIGCUGCLORAData.postProcessEffectRenderCacheString, aIGCUGCLORAData.isPostProcessEffectExtraValid);
        } else {
            aIGCUGCLORADataCopy = null;
        }
        AIGCLoraSyncJumper aIGCLoraSyncJumper = (AIGCLoraSyncJumper) aLambdaS3S3200000_9.l4;
        String str = aIGCLoraSyncJumper.LJII;
        String str2 = aIGCLoraSyncJumper.LJIIIZ;
        AIGCMobData aIGCMobData = aIGCLoraSyncJumper.LJIIJJI;
        if (AICreationUgcLoraFixMusic.LIZ()) {
            num = 30000;
        }
        List<String> list = ((AIGCLoraSyncJumper) aLambdaS3S3200000_9.l4).LJIIL;
        String strLIZLLL = C0GJP.LIZLLL();
        Effect effect3 = (Effect) aLambdaS3S3200000_9.l3;
        String str3 = aLambdaS3S3200000_9.s0;
        String str4 = aLambdaS3S3200000_9.s1;
        if (effect3 != null) {
            json = GsonUtil.toJson(effect3);
        } else {
            json = null;
        }
        aiCreationComposer.setAiCreationModel(new AICreationModel(true, effect3, effectId, listEmptyList, json, str2, str3, null, str, null, aIGCMobData, strLJIIJ, null, str4, null, null, null, aIGCUGCLORADataCopy, null, null, null, null, null, null, null, null, num, null, null, list, null, null, strLIZLLL, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S3200000_9(Effect effect, String str, AIGCLoraSyncJumper aIGCLoraSyncJumper, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = effect;
        this.s2 = str;
        this.l4 = aIGCLoraSyncJumper;
        this.s1 = str2;
        this.s0 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S3200000_9(String str, User user, String str2, String str3, Context context, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l4 = user;
        this.s0 = str2;
        this.s2 = str3;
        this.l3 = context;
    }
}
