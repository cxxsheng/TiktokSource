package com.bytedance.android.livesdkapi.drawer;

import android.content.Context;
import android.os.Bundle;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public interface ILiveDrawerParentAction {
    Disposable LIZ(long j, Function1 function1, String str, String str2, String str3);

    void closeLoading();

    ILiveDoubleBallSwipeRefreshLayout createRefreshLayout(Context context);

    void enterRoom(String str, Bundle bundle);

    void logEvent(String str, String str2, Map<String, String> map);

    void showLoading();
}
