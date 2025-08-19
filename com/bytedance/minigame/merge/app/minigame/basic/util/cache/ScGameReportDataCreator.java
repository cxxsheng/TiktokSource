package com.bytedance.minigame.merge.app.minigame.basic.util.cache;

import com.bytedance.bdp.appbase.chain.Chain;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;

/* loaded from: classes4.dex */
public final class ScGameReportDataCreator extends AbsGameReportDataCreator {
    public static final Companion Companion = new Companion();
    public final SCNativeGameDataCollect scNativeGameDataCollect = new SCNativeGameDataCollect();
    public final SCWebGLGameDataCollect scWebGLGameDataCollect = new SCWebGLGameDataCollect();
    public final SCIGGameDataCollect scIGGameDataCollect = new SCIGGameDataCollect();

    public static final class Companion {
    }

    public final Chain<Map<String, Long>> getGamePkgCacheSize() {
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 268)).appendJoin(new ALambdaS948S0100000_11(this, 269)).appendJoin(new ALambdaS948S0100000_11(this, 270)).combine(AFLambdaS424S0000000_11.get$arr$(115));
    }

    public final Chain<Map<String, Long>> getLocalStorageCacheSize() {
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 271)).appendJoin(new ALambdaS948S0100000_11(this, 272)).appendJoin(new ALambdaS948S0100000_11(this, 273)).combine(AFLambdaS424S0000000_11.get$arr$(116));
    }

    public final Chain<Map<String, Long>> getLocalUserFileSize() {
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 274)).appendJoin(new ALambdaS948S0100000_11(this, 275)).appendJoin(new ALambdaS948S0100000_11(this, 276)).combine(AFLambdaS424S0000000_11.get$arr$(117));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.util.cache.AbsGameReportDataCreator
    public Chain<List<JsonObject>> getReportModel() {
        return Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 277)).appendJoin(new ALambdaS948S0100000_11(this, 278)).appendJoin(new ALambdaS948S0100000_11(this, 279)).combine(AFLambdaS424S0000000_11.get$arr$(118));
    }
}
