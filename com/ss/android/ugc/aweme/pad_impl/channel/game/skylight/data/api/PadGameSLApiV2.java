package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.data.api;

import X.C0G9M;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public interface PadGameSLApiV2 {
    @GET("/aweme/v1/pad/game/skylight/")
    Object getPadGameSkylightInfo(Continuation<? super C0G9M> continuation);
}
