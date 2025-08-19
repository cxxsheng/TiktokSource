package com.bytedance.android.livesdk.microom.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C2441109ag;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface MicOfficialChannelApi {
    @GET("/webcast/official_channel/grab_mic_show/")
    Observable<C12M5<C2441109ag>> getGrabMicShowRequest(@Query("show_id") long j);

    @GET("/webcast/official_channel/modify_grab_mic_switch/")
    Observable<AbstractC19783912Ly> modifyGrabMicSwitchRequest(@Query("switch_status") long j, @Query("channel_uid") String str);
}
