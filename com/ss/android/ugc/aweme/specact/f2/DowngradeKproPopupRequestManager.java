package com.ss.android.ugc.aweme.specact.f2;

import X.InterfaceC1108810eqq;
import com.ss.android.ugc.aweme.specact.pendant.sync.PendantSyncData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DowngradeKproPopupRequestManager implements IKproPopupRequestService {
    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public void coldSettingRequest(Function1<? super KproActivityResponse, Unit> onSuccess, Function1<? super Throwable, Unit> onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public void doAwemeSettingRequest(boolean z, String str, boolean z2, boolean z3, boolean z4, String diversionChannel, String diversionType, String crossToken, String taskType, String gdLabel, String diversionChannelType, Boolean bool, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(diversionChannel, "diversionChannel");
        Intrinsics.checkNotNullParameter(diversionType, "diversionType");
        Intrinsics.checkNotNullParameter(crossToken, "crossToken");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        Intrinsics.checkNotNullParameter(diversionChannelType, "diversionChannelType");
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public KproActivityResponse getCurrentActivityResponse() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public int getSettingVersion() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public void grantAdReward(String reqFrom, String token, Integer num, InterfaceC1108810eqq callback) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public void onActivitySettingFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public void onActivitySettingSucceed(KproActivityResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public void processUpdateCommand(PendantSyncData lifeNoticeStruct) {
        Intrinsics.checkNotNullParameter(lifeNoticeStruct, "lifeNoticeStruct");
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public void request(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.specact.f2.IKproPopupRequestService
    public void requestAdReward(String reqFrom, boolean z, InterfaceC1108810eqq callback) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public void setSettingVersion(int i) {
    }
}
