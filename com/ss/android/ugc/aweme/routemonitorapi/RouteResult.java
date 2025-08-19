package com.ss.android.ugc.aweme.routemonitorapi;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.vivo.push.BuildConfig;

/* loaded from: classes21.dex */
public enum RouteResult {
    SUCCESS(CameraPositionSearchWaitTime.DEFAULT),
    FAIL_EXCEPTION_STARTAPPACTIVITY(101),
    FAIL_ROMA_INTERCEPT(401),
    FAIL_PRIVACYPOLICYNOTAGREED(404),
    FAIL_TEENAGEMODE(406),
    FAIL_ANTI_ADDICTION(407),
    FAIL_PUSH_CHECK(408),
    FAIL_EMPTY_SCHEME_HOST(409),
    FAIL_PARSEURI(502),
    FAIL_LEGO_MATERIAL(503),
    FAIL_INTENTINVALID_STARTDEFAULTHOMEPAGE(BuildConfig.VERSION_CODE),
    FAIL_INTENTINVALID_BIZHANDLED_NOTTOFEED(505),
    FAIL_MATERIAL_AB_IS_FALLBACK(601),
    FAIL_PUSH_DETAIL_GID_EMPTY(650),
    FAIL_PUSH_DETAIL_NETWORK_ERROR(651),
    FAIL_PUSH_DETAIL_FIRST_GID_ERROR(652),
    FAIL_PUSH_LANDING_ERROR(1001);

    public int errorCode;

    RouteResult(int i) {
        this.errorCode = i;
    }
}
