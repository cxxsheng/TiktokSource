package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsShowRevisitGuideApiHandler extends AbsGameAsyncApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public final void callbackNoSuchImpl() {
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), "current host has no revisit guide", 21100, 87, "D").build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsShowRevisitGuideApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
