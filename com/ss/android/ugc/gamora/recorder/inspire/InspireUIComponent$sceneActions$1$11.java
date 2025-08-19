package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0GHO;
import X.C0GT8;
import X.C2274291DtI;
import X.C417920GKd;
import android.os.Parcelable;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationToolThemeStyleColorEnable;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.property.ToolSingleCreationFixAigcJumper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireUIComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function0<Unit> {
    public InspireUIComponent$sceneActions$1$11(Object obj) {
        super(0, obj, InspireUIComponent.class, "jumpToAiFusionArchivesPage", "jumpToAiFusionArchivesPage()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean zIsNightMode;
        Integer numValueOf;
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        AiPortraitModelListResponse aiPortraitModelListResponse = ((C0GT8) uIStateComponent.getState()).LJFF;
        List<String> listEmptyList = ((C0GT8) uIStateComponent.getState()).LJI.LIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
            zIsNightMode = TiktokSkinHelper.isNightMode();
        } else {
            zIsNightMode = true;
        }
        if (aiPortraitModelListResponse != null && aiPortraitModelListResponse.getStatusCodeImpl() == 0) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C2274291DtI.LJ(uIStateComponent), "//tools/ai_creation/profile/portrait/lora");
            Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
            smartRouteBuildRoute.withParam("enter_from", "inspiration_tab");
            smartRouteBuildRoute.withParam("from", "inspiration_ai_record_list_banner");
            if (ToolSingleCreationFixAigcJumper.LIZ()) {
                smartRouteBuildRoute.withParam("key_enter_edit_type", "infini");
            }
            smartRouteBuildRoute.withParam("no_look_cnt", listEmptyList.size());
            smartRouteBuildRoute.withParam("ai_creation_lora_portrait_data", (Parcelable) new AiProfileModelResponse(aiPortraitModelListResponse.getStatusCodeImpl(), null, C0GHO.LIZIZ(aiPortraitModelListResponse), -1));
            smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse);
            smartRouteBuildRoute.withParamStringList("extra_ai_fusion_unread_task_list_data", new ArrayList<>(listEmptyList));
            smartRouteBuildRoute.withParam("force_dark", zIsNightMode);
            smartRouteBuildRoute.open();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi portrait model is null, status code is ");
        if (aiPortraitModelListResponse != null) {
            numValueOf = Integer.valueOf(aiPortraitModelListResponse.getStatusCodeImpl());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C417920GKd.LJI("Record_Inspire", StringBuilderCache.release(sb));
    }
}
