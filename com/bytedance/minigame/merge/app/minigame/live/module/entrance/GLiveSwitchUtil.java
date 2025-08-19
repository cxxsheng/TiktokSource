package com.bytedance.minigame.merge.app.minigame.live.module.entrance;

import X.C0J1S;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveSwitchUtil {
    public static final GLiveSwitchUtil INSTANCE = new GLiveSwitchUtil();

    public final void subscribeSwitchState(final GameLiveServiceImpl service, final Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        final BdpAppContext appContext = service.getAppContext();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ((SuffixMetaServiceInterface) appContext.getService(SuffixMetaServiceInterface.class)).subscribe(new C0J1S() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveSwitchUtil.subscribeSwitchState.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0J1S
            public void onSuccess(SuffixMetaEntity entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                if (entity.a) {
                    objectRef.element = entity;
                    AppBrandLogger.d("GLive.client.m.entrance.switch", "suffix meta local data got");
                } else {
                    AppBrandLogger.i("GLive.client.m.entrance.switch", "suffix meta online data got");
                    ((SuffixMetaServiceInterface) appContext.getService(SuffixMetaServiceInterface.class)).unsubscribe(this);
                    BdpPool.runOnMain(new ALambdaS285S0300000_11(service, (GameLiveServiceImpl) entity, (SuffixMetaEntity) onResult, (Function1<? super Boolean, Unit>) 16));
                }
            }

            @Override // X.C0J1S
            public void onError(String str) {
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (booleanRef2.element) {
                    AppBrandLogger.e("GLive.client.m.entrance.switch", "suffix meta error!");
                    ((SuffixMetaServiceInterface) appContext.getService(SuffixMetaServiceInterface.class)).unsubscribe(this);
                    BdpPool.runOnMain(new ALambdaS285S0300000_11(service, (GameLiveServiceImpl) objectRef, (Ref.ObjectRef<SuffixMetaEntity>) onResult, (Function1<? super Boolean, Unit>) 15));
                } else {
                    booleanRef2.element = true;
                    AppBrandLogger.w("GLive.client.m.entrance.switch", "suffix meta retried");
                    ((SuffixMetaServiceInterface) appContext.getService(SuffixMetaServiceInterface.class)).requestSuffixMeta();
                }
            }
        });
    }

    public final void callResult(GameLiveServiceImpl gameLiveServiceImpl, SuffixMetaEntity suffixMetaEntity, Function1<? super Boolean, Unit> function1) {
        boolean z;
        boolean z2;
        boolean z3;
        GLiveConfigHelper mCfgHelper$minigame_ext_live_stream_release = gameLiveServiceImpl.getMCfgHelper$minigame_ext_live_stream_release();
        String string = GameSettings.BdpGameLiveConfig.GAME_LIVE_SWITCH.toString();
        Intrinsics.checkNotNullExpressionValue(string, "GAME_LIVE_SWITCH.toString()");
        boolean z4 = false;
        if (mCfgHelper$minigame_ext_live_stream_release.getInt(string, 0) != 0) {
            z = true;
        } else {
            z = false;
        }
        JSONObject cfgFromHostFirst = gameLiveServiceImpl.getMCfgHelper$minigame_ext_live_stream_release().getCfgFromHostFirst();
        if (cfgFromHostFirst != null && cfgFromHostFirst.optInt(GameSettings.BdpGameLiveConfig.HOST_LIVE_SWITCH.toString(), 0) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (suffixMetaEntity != null && (suffixMetaEntity.e & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("suffix meta got. sdk?");
        sb.append(z);
        sb.append(", host?");
        sb.append(z2);
        sb.append(", game?");
        sb.append(z3);
        AppBrandLogger.i("GLive.client.m.entrance.switch", StringBuilderCache.release(sb));
        if (z && z2 && z3) {
            z4 = true;
        }
        function1.invoke(Boolean.valueOf(z4));
    }
}
