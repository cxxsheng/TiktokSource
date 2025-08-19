package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsReflectApiHandler extends AbsGameSyncApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public static final class CallbackParamBuilder {
        public static final Companion Companion = new Companion();
        public final SandboxJsonObject params = new SandboxJsonObject();

        public final SandboxJsonObject build() {
            return this.params;
        }

        public static final class Companion {
            public final CallbackParamBuilder create() {
                return new CallbackParamBuilder();
            }
        }

        public final CallbackParamBuilder result(String str) {
            this.params.put("result", str);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsReflectApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
