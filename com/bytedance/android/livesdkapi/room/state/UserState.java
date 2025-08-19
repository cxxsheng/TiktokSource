package com.bytedance.android.livesdkapi.room.state;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class UserState implements IUserState {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Map<String, String> LIZLLL;
    public final Bundle LJ;

    @Override // com.bytedance.android.livesdkapi.room.state.IUserState
    public Bundle getExtra() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IUserState
    public Map<String, String> getReportParams() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IUserState
    public String getSecUid() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IUserState
    public String getUid() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.room.state.IUserState
    public Function0<Boolean> isLoginFunc() {
        return this.LIZJ;
    }

    public UserState(String uid, String secUid, Function0 isLoginFunc, LiveMode streamType, Map reportParams, Bundle extra) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(isLoginFunc, "isLoginFunc");
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = uid;
        this.LIZIZ = secUid;
        this.LIZJ = isLoginFunc;
        this.LIZLLL = reportParams;
        this.LJ = extra;
    }
}
