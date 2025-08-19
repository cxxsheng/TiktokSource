package com.ss.android.ugc.aweme.story.shootvideo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.ImSocialEffectModel;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS0S1210100_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS6S0120000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMShootUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Intent intent, final boolean z) {
        Activity activity;
        final InfiniIMShareModel infiniIMShareModel;
        String printString;
        ImSocialEffectModel imSocialEffectModel;
        final String shootWay;
        final boolean zIsAigcEffect;
        IMStartEditPageParam startEditPageParam;
        ImShootBaseData baseData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            Serializable serializableExtra = intent.getSerializableExtra("im_shoot_in_data");
            if (serializableExtra instanceof InfiniIMShareModel) {
                infiniIMShareModel = (InfiniIMShareModel) serializableExtra;
            } else {
                infiniIMShareModel = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_media onEditResult imEditOutData ");
            if (infiniIMShareModel != null) {
                printString = infiniIMShareModel.toPrintString();
            } else {
                printString = null;
            }
            sb.append(printString);
            CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("launchStoryRecordActivityNew imSocialEffectModel ");
            if (infiniIMShareModel != null) {
                imSocialEffectModel = infiniIMShareModel.getImSocialEffectModel();
            } else {
                imSocialEffectModel = null;
            }
            sb2.append(imSocialEffectModel);
            CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb2));
            if (infiniIMShareModel == null || (startEditPageParam = infiniIMShareModel.getStartEditPageParam()) == null || (baseData = startEditPageParam.getBaseData()) == null || (shootWay = baseData.getShootWay()) == null) {
                shootWay = "im_shoot";
            }
            if (infiniIMShareModel != null) {
                zIsAigcEffect = infiniIMShareModel.isAigcEffect();
            } else {
                zIsAigcEffect = false;
            }
            Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.story.shootvideo.IMShootUtils$launchStoryRecordActivityNew$creation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                    boolean z2;
                    Creation creation3 = creation2;
                    Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                    creation3.setCamera(CreationDslKt.camera(new ALambdaS893S0100000_9(infiniIMShareModel, 676)));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mango/edit, launchStoryRecordActivityNew shoot way = ");
                    sb3.append(shootWay);
                    IMLog.i(StringBuilderCache.release(sb3));
                    boolean z3 = z;
                    InfiniIMShareModel infiniIMShareModel2 = infiniIMShareModel;
                    if (!CreationReviewerExtKt.LJJ(shootWay) && !zIsAigcEffect) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    creation3.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS6S0120000_12(infiniIMShareModel2, z3, z2, 1)));
                    creation3.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS82S0110000_12(zIsAigcEffect, infiniIMShareModel, 25)));
                    creation3.setCallback(CreationDslKt.callback(new ALambdaS896S0100000_12(infiniIMShareModel, 941)));
                    creation3.setBizData(CreationDslKt.bizData(new ALambdaS137S1100000_12(shootWay, infiniIMShareModel, 92)));
                    creation3.setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(830)));
                    return Unit.INSTANCE;
                }
            });
            long jCurrentTimeMillis = System.currentTimeMillis();
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new ALambdaS0S1210100_12(activity, zIsAigcEffect, creation, shootWay, jCurrentTimeMillis, 1));
        }
    }
}
