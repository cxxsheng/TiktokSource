package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class RequestCompleteSpringFestivalTaskError {
    public static final RequestCompleteSpringFestivalTaskError INSTANCE = new RequestCompleteSpringFestivalTaskError();
    public static final ArrayList<ErrorCode> allError;
    public static final ErrorCode getSessionFail;

    static {
        ArrayList<ErrorCode> arrayList = new ArrayList<>();
        allError = arrayList;
        ErrorCode errorCode = new ErrorCode(12013, "");
        getSessionFail = errorCode;
        arrayList.add(errorCode);
    }
}
