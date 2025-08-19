package com.bytedance.minigame.merge.app.minigame.basic.util.cache;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCGameDataCollect;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS948S0100000_11;

/* loaded from: classes4.dex */
public final class SCNativeGameDataCollect extends SCGameDataCollect {
    public SCNativeGameDataCollect() {
        super(SCGameDataCollect.SCEngine.NATIVE);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCGameDataCollect
    public Chain<Map<String, Long>> getGamePkgCacheSize() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS948S0100000_11(this, 262));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCGameDataCollect
    public Chain<Map<String, Long>> getLocalStorageCacheSize() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS948S0100000_11(this, 263));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.util.cache.SCGameDataCollect
    public Chain<Map<String, Long>> getLocalUserFileSize() {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS948S0100000_11(this, 264));
    }
}
