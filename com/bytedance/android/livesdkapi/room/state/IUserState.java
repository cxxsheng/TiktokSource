package com.bytedance.android.livesdkapi.room.state;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public interface IUserState {
    Bundle getExtra();

    Map<String, String> getReportParams();

    String getSecUid();

    String getUid();

    Function0<Boolean> isLoginFunc();
}
