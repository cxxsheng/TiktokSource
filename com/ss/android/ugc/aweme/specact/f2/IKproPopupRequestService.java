package com.ss.android.ugc.aweme.specact.f2;

import X.InterfaceC1108810eqq;
import com.ss.android.ugc.aweme.specact.pendant.sync.PendantSyncData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface IKproPopupRequestService {
    void coldSettingRequest(Function1<? super KproActivityResponse, Unit> function1, Function1<? super Throwable, Unit> function12);

    void doAwemeSettingRequest(boolean z, String str, boolean z2, boolean z3, boolean z4, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, boolean z5, boolean z6);

    KproActivityResponse getCurrentActivityResponse();

    int getSettingVersion();

    void grantAdReward(String str, String str2, Integer num, InterfaceC1108810eqq interfaceC1108810eqq);

    void onActivitySettingFailed(Throwable th);

    void onActivitySettingSucceed(KproActivityResponse kproActivityResponse);

    void processUpdateCommand(PendantSyncData pendantSyncData);

    void request(boolean z);

    void requestAdReward(String str, boolean z, InterfaceC1108810eqq interfaceC1108810eqq);
}
