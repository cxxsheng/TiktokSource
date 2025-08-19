package com.bytedance.sdk.account.bdplatform.api;

import X.C2360041HJv;
import X.C2360071HJy;
import com.bytedance.sdk.account.bdplatform.model.AuthCodeResponse;
import com.bytedance.sdk.account.bdplatform.model.AuthInfoResponse;
import com.bytedance.sdk.account.bdplatform.model.TicketResponse;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import java.util.Map;

/* loaded from: classes48.dex */
public interface IBDAuthorizeModel {
    C2360041HJv requestCommonInfo(SendAuth$Request sendAuth$Request, String str, String str2, Map<String, String> map);

    AuthCodeResponse requestGetAuthCode(SendAuth$Request sendAuth$Request, String str);

    AuthCodeResponse requestGetAuthCode(SendAuth$Request sendAuth$Request, String str, String str2, String str3, String str4, Map<String, String> map);

    AuthCodeResponse requestGetAuthCode(SendAuth$Request sendAuth$Request, String str, String str2, Map<String, String> map);

    AuthCodeResponse requestGetAuthCode(SendAuth$Request sendAuth$Request, String str, Map<String, String> map);

    AuthCodeResponse requestGetAuthCodeV2(SendAuth$Request sendAuth$Request, String str, String str2, String str3, Map<String, String> map);

    AuthInfoResponse requestGetAuthInfo(SendAuth$Request sendAuth$Request, String str);

    AuthInfoResponse requestGetAuthInfo(SendAuth$Request sendAuth$Request, String str, String str2, String str3, String str4, Map<String, String> map);

    AuthInfoResponse requestGetAuthInfo(SendAuth$Request sendAuth$Request, String str, String str2, Map<String, String> map);

    AuthInfoResponse requestGetAuthInfo(SendAuth$Request sendAuth$Request, String str, Map<String, String> map);

    C2360071HJy requestGetAuthInfoV2(SendAuth$Request sendAuth$Request, String str, String str2, String str3, Map<String, String> map);

    TicketResponse requestGetTicket(SendAuth$Request sendAuth$Request);

    TicketResponse requestGetTicket(SendAuth$Request sendAuth$Request, String str, String str2, String str3, Map<String, String> map);

    TicketResponse requestGetTicket(SendAuth$Request sendAuth$Request, String str, Map<String, String> map);

    TicketResponse requestGetTicket(SendAuth$Request sendAuth$Request, Map<String, String> map);
}
