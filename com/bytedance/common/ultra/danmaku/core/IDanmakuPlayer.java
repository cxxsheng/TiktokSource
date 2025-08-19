package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.core.IUpdateDriver;
import com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource;
import com.bytedance.common.ultra.danmaku.empty.ESHolderKey;
import com.bytedance.common.ultra.danmaku.features.IDanmakuFeature;
import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes14.dex */
public interface IDanmakuPlayer extends IDanmakuMonitor {
    public static final Companion Companion = Companion.$$INSTANCE;

    DanmakuConfig config();

    IDanmakuDataSource currentDataSource();

    int currentPlayDanmakuCount();

    DanmakuTime danmakuTime();

    <T extends IDanmakuItem> T findDanmakuByPosition(float f, float f2);

    StateFlow<IUpdateDriver.DriverState> getDriverStateFlow();

    <T extends IDanmakuFeature> void invoke(KClass<T> kClass, Function1<? super T, Unit> function1);

    void modifyConfig(Function1<? super DanmakuConfig, DanmakuConfig> function1);

    StateFlow<IDanmakuPlayback.State> playBackState();

    void playback(Function2<? super IDanmakuPlayback, ? super Continuation<? super Unit>, ? extends Object> function2);

    void prepareRenderCanvas();

    void release();

    void reset();

    void setDanmakuView(IDanmakuView iDanmakuView);

    void setDataSource(IDanmakuDataSource iDanmakuDataSource);

    void tryUpdatePlayTime(long j);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IDanmakuPlayer create(DanmakuConfig config, ESHolderKey esHolderKey) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(esHolderKey, "esHolderKey");
            return new DanmakuPlayer(config, new DanmakuMonitor(), esHolderKey);
        }
    }
}
