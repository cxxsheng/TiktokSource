package com.ss.android.ugc.aweme.port.internal.draft;

import X.C1343360kx9;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.MVTargetPageType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ReshootHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(Activity context, RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(context);
        AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new ALambdaS91S1200000_9(context, "draft_again", config, 10));
        asyncResultExecute.onSuccess(AFLambdaS362S0000000_9.get$arr$(186));
        asyncResultExecute.onFailure(new ALambdaS893S0100000_9(context, 280));
    }

    public static void LIZJ(Activity context, RecordConfig config, String stickerId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        String shootway = config.getShootway();
        if (shootway == null) {
            shootway = "draft_again";
        }
        C1343360kx9 c1343360kx9LJIILL = iToolsExternalBusinessServiceLJJJJZI.LJIILL(context, shootway, null);
        c1343360kx9LJIILL.LJJIZ = config;
        c1343360kx9LJIILL.LJIILIIL = "prop_auto";
        String enterFrom = config.getEnterFrom();
        String str = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        c1343360kx9LJIILL.LJIILJJIL = enterFrom;
        String shootEnterFrom = config.getShootEnterFrom();
        if (shootEnterFrom != null) {
            str = shootEnterFrom;
        }
        c1343360kx9LJIILL.LJIILL = str;
        String enterFrom2 = config.getEnterFrom();
        if (enterFrom2 == null) {
            enterFrom2 = "draft";
        }
        c1343360kx9LJIILL.LJJJ = enterFrom2;
        c1343360kx9LJIILL.LJJ = true;
        AICreationStickerInfo aiCreationStickerInfo = config.getAiCreationStickerInfo();
        if (aiCreationStickerInfo != null && aiCreationStickerInfo.isAIGCSticker()) {
            c1343360kx9LJIILL.LJJI = true;
            c1343360kx9LJIILL.LJJIIZ = false;
            c1343360kx9LJIILL.LJJL = config.getAigcGenerateResourceType();
        }
        c1343360kx9LJIILL.LJJIIJZLJL(CollectionsKt__CollectionsKt.arrayListOf(stickerId));
    }

    public static void LIZ(Activity context, String shootWay, String mvId, String str, String str2, Bundle bundle) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Pair[] pairArr = new Pair[4];
        BizData bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
        bizData.setShootWay(shootWay);
        if (str3 == null) {
            str3 = "draft";
        }
        bizData.setEnterFrom(str3);
        bizData.setEnterMethod(str2);
        pairArr[0] = TuplesKt.to("biz_data", bizData);
        pairArr[1] = TuplesKt.to("common_data", new CommonData(InitialScene.INITIALSCENE_ALBUM, 0));
        DataConfig dataConfig = new DataConfig(null, null, null, null, null);
        MVDataConfig mVDataConfig = new MVDataConfig(null, null, null, new ArrayList(), null, null);
        mVDataConfig.setTemplateId(mvId);
        mVDataConfig.setTargetPageType(MVTargetPageType.MVTARGETPAGETYPE_ALBUM);
        dataConfig.setMvData(mVDataConfig);
        pairArr[2] = TuplesKt.to("data_config", dataConfig);
        pairArr[3] = TuplesKt.to("infini_editor", CreationDslKt.infiniEditor(new ALambdaS893S0100000_9(bundle, 279)));
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://studio/composer?config=");
        sb.append(FormatExtensionKtKt.toJSONString(mapMapOf));
        SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
    }
}
