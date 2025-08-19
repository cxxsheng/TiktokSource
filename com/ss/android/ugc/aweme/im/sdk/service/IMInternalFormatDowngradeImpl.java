package com.ss.android.ugc.aweme.im.sdk.service;

import X.C1709470uTe;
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
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.sdk.ai.GetFormatProfileDataResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.exview.ExViewStub;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMInternalFormatDowngradeImpl implements IIMInternalFormatService {
    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void enterFormat(Context context, long j, long j2, Bundle extraParams, Bundle mobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public Object getFormatAIComponentDelegate(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public ExViewStub getFormatAiGuidanceView(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public ExViewStub getFormatAiLikeView(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public ExViewStub getFormatAiSugLoadingView(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public Object getFormatCellInteract(InjectionAware injectionAware, Message msg, Object obj) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(msg, "msg");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public String getFormatQuerySource(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public InterfaceC1746800vRr getIMFormatStreamTyperServcie() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public boolean isBlockSingleFormatChat() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public boolean isSingleFormatAdaptEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public boolean isSingleFormatEnableFilterSelfBotWithOwner() {
        return false;
    }

    public IMInternalFormatDowngradeImpl() {
        IMLog2.LIZJ(IMModuleTag.FORMAT, "IMInternalFormatDowngradeImpl init");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public boolean checkFormatImEnterSwitch() {
        IMLog2.LIZJ(IMModuleTag.FORMAT, "checkFormatImEnterSwitch no impl");
        return false;
    }

    public List<Object> provideMarkdownTagHandler() {
        IMLog2.LIZJ(IMModuleTag.FORMAT, "provideMarkdownTagHandler no impl");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public Object providePrivateConfig() {
        IMLog2.LIZJ(IMModuleTag.FORMAT, "providePrivateConfig no impl");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public int getFollowStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "getFollowStatus no impl");
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public Bundle getFormatCommonLogParams(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "getFormatCommonLogParams no impl");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void launchPrivacyPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "launchPrivacyPage no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public boolean shouldBlockFormatEntry(IMUser iMUser) {
        if (!IMUserExtKt.LJFF(iMUser, false)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public Observable<Long> getFormatIdFromBotId(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "getFormatIdFromBotId no impl");
        Observable<Long> observableJust = Observable.just(-1L);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public boolean shouldBlockFormatEntry(Conversation conversation) {
        if (!ConversationExtKt.LLJILJIL(conversation, false)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void clearFormatConversationHistory(String conversationId, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "clearHistory no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void launchFormatFucDesc(Context context, String avatarUid) {
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "launchFormatFucDesc no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public boolean finalIneterceptEnterFormat(Context context, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "finalIneterceptEnterFormat no impl");
        return true;
    }

    public Observable<GetFormatProfileDataResponse> getProfileData(long j, long j2) {
        IMLog2.LIZJ(IMModuleTag.FORMAT, "getProfileCardData no impl");
        Observable<GetFormatProfileDataResponse> observableJust = Observable.just(new GetFormatProfileDataResponse());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    public void openMyActivatePage(Context context, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "openMyActivatePage no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void openMyManagerPage(Context context, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "openMyManagerPage no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void openSugPage(Context context, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(map, "map");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "openSugPage no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void launchReportView(Context context, long j, Pair<String, String> reportParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "launchReportView no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public InterfaceC1709500uTh formatInterceptLongClickConfig(SessionInfo sessionInfo, Message currentMsg, BaseContent baseContent, InterfaceC1709500uTh delegate) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(currentMsg, "currentMsg");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C1709470uTe(sessionInfo, currentMsg, baseContent, delegate);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void launchUserProfile(String avatarUid, Context context, boolean z, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        Intrinsics.checkNotNullParameter(context, "context");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "launchUserProfile no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void bindRootUI(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext, int i, boolean z) {
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "bindRootUI no impl");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService
    public void mobFormatEntranceShow(String enterFrom, String enterMethod, String conversationId, String botId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(botId, "botId");
        IMLog2.LIZJ(IMModuleTag.FORMAT, "mobFormatEntranceShow no impl");
    }
}
