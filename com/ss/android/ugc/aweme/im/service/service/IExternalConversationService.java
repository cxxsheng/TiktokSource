package com.ss.android.ugc.aweme.im.service.service;

import X.C038P;
import X.C1361160lPr;
import android.content.Context;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import kotlin.Deprecated;

/* loaded from: classes24.dex */
public interface IExternalConversationService extends IImConversationService {
    @Deprecated(message = "")
    boolean LIZJ(Context context, EnterChatParamsV2 enterChatParamsV2, String str, String str2, String str3, C038P c038p);

    void LJI(IMUser iMUser, String str);

    Integer LJIIJ(String str);

    String LJIIJJI(String str);

    void LJIL(IMUser iMUser);

    @Deprecated(message = "")
    void LJJ(Context context, String str, C1361160lPr c1361160lPr);

    void LJJIFFI();

    boolean LJJIIZI(Context context, String str, long j, String str2, String str3, boolean z, IPushParamsManager.Params params);
}
