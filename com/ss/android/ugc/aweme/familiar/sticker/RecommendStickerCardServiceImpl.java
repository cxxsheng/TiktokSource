package com.ss.android.ugc.aweme.familiar.sticker;

import X.C01BN;
import X.C1340210ks4;
import X.C1340250ks8;
import X.C156500c4;
import X.C430001f5;
import X.C502410JgK;
import Y.AConsumerS115S0100000_28;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.sticker.RecommendFeedStickerCardManager;
import com.ss.android.ugc.aweme.familiar.sticker.api.FamiliarPromotePostApi;
import com.ss.android.ugc.aweme.familiar.sticker.api.PostPromoteResponse;
import com.ss.android.ugc.aweme.familiar.sticker.api.PromotePublishType;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardCommonExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.sticker.IRecommendStickerCardService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class RecommendStickerCardServiceImpl implements IRecommendStickerCardService {
    public static RecommendStickerCardServiceImpl LIZJ() {
        return new RecommendStickerCardServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IRecommendStickerCardService
    public final void LIZIZ() {
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
        RecommendFeedStickerCardManager.LJFF = String.valueOf(System.currentTimeMillis());
        int iIntValue = 0;
        if (!CreationFeedCardCommonExperiment.LIZ.LIZ() && !C01BN.LIZ() && C156500c4.LIZ && !ComplianceServiceProvider.businessService().isGuestMode() && AccountProxyService.userService().isLogin() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !PadCommonServiceImpl.LIZJ().isPad()) {
            if (System.currentTimeMillis() >= C430001f5.LIZ().getLong("next_insert_time", 0L)) {
                FamiliarPromotePostApi.LIZ.getClass();
                FamiliarPromotePostApi value = FamiliarPromotePostApi.Companion.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
                int value2 = PromotePublishType.RECOMMEND_PROPS.getValue();
                String effectVersion = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig().getEffectVersion();
                Intrinsics.checkNotNullExpressionValue(effectVersion, "getEffectVersion(...)");
                String str = (String) StringsKt__StringsKt.split$default((CharSequence) effectVersion, new String[]{"_"}, false, 2, 2, (Object) null).get(0);
                if (!C01BN.LIZ() && C156500c4.LIZ) {
                    Integer numLJI = C1340250ks8.LIZIZ.LJI();
                    iIntValue = numLJI != null ? numLJI.intValue() : 30;
                }
                Observable<PostPromoteResponse> observableObserveOn = value.getRecommendStickerCardPostStruct(value2, str, iIntValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                observableObserveOn.doOnSubscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(55), 38)).doOnError(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(56), 38)).doOnComplete(new Action() { // from class: X.0kzM
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        RecommendFeedStickerCardManager recommendFeedStickerCardManager2 = RecommendFeedStickerCardManager.LIZ;
                    }
                }).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(57), 38), new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(274), 38));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.IRecommendStickerCardService
    public final void LIZ(String publishId, String couponId) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
        C1340210ks4 c1340210ks4 = RecommendFeedStickerCardManager.LIZJ;
        if (c1340210ks4 != null) {
            strLIZIZ = c1340210ks4.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (Intrinsics.areEqual(strLIZIZ, couponId)) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().addPublishCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.familiar.sticker.RecommendFeedStickerCardManager$addPropCardPublishCallbackIfNeed$1
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "RecommendFeedStickerCardManager";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str, float f) {
                    PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult result, PublishModel model) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(model, "model");
                    if ((result instanceof C502410JgK) && RecommendFeedStickerCardManager.LIZJ != null) {
                        RecommendFeedStickerCardManager.LIZJ = null;
                        Function0<Unit> function0 = RecommendFeedStickerCardManager.LJIIJJI;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        RecommendFeedStickerCardManager.LJIIJJI = null;
                    }
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                @Deprecated(message = "请使用onStageUpdateV2")
                public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                    PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
                }
            }, publishId);
        }
    }
}
