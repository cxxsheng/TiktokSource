package com.ss.android.ugc.aweme.ad.personality;

import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface PersonalityAdApi {
    @GET("/api/ad/personality_switch/")
    Observable<PersonalityAdResponse> getAdPersonalitySwitch();
}
