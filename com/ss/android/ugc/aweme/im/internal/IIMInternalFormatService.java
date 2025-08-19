package com.ss.android.ugc.aweme.im.internal;

import X.InterfaceC1709500uTh;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1746800vRr;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.exview.ExViewStub;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes29.dex */
public interface IIMInternalFormatService {
    void bindRootUI(Context context, InterfaceC1721500un3 interfaceC1721500un3, InterfaceC1728110uxi interfaceC1728110uxi, int i, boolean z);

    boolean checkFormatImEnterSwitch();

    void clearFormatConversationHistory(String str, long j);

    void enterFormat(Context context, long j, long j2, Bundle bundle, Bundle bundle2);

    boolean finalIneterceptEnterFormat(Context context, SessionInfo sessionInfo);

    InterfaceC1709500uTh formatInterceptLongClickConfig(SessionInfo sessionInfo, Message message, BaseContent baseContent, InterfaceC1709500uTh interfaceC1709500uTh);

    int getFollowStatus(Context context);

    Object getFormatAIComponentDelegate(View view);

    ExViewStub getFormatAiGuidanceView(ViewStub viewStub, Context context);

    ExViewStub getFormatAiLikeView(ViewStub viewStub, Context context);

    ExViewStub getFormatAiSugLoadingView(ViewStub viewStub, Context context);

    Object getFormatCellInteract(InjectionAware injectionAware, Message message, Object obj);

    Bundle getFormatCommonLogParams(Context context);

    Observable<Long> getFormatIdFromBotId(String str);

    String getFormatQuerySource(String str);

    InterfaceC1746800vRr getIMFormatStreamTyperServcie();

    boolean isBlockSingleFormatChat();

    boolean isSingleFormatAdaptEnable();

    boolean isSingleFormatEnableFilterSelfBotWithOwner();

    void launchFormatFucDesc(Context context, String str);

    void launchPrivacyPage(Context context);

    void launchReportView(Context context, long j, Pair<String, String> pair);

    void launchUserProfile(String str, Context context, boolean z, HashMap<String, String> map);

    void mobFormatEntranceShow(String str, String str2, String str3, String str4, Map<String, String> map);

    void openMyManagerPage(Context context, Map<String, String> map);

    void openSugPage(Context context, Map<String, String> map);

    Object providePrivateConfig();

    boolean shouldBlockFormatEntry(Conversation conversation);

    boolean shouldBlockFormatEntry(IMUser iMUser);
}
