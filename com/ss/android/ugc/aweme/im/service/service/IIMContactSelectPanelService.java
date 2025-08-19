package com.ss.android.ugc.aweme.im.service.service;

import X.C1082710eAk;
import X.C1842280xvr;
import X.C575850MbU;
import X.InterfaceC1840010xsC;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* loaded from: classes31.dex */
public interface IIMContactSelectPanelService {
    void ensureRelationSelectionActClose(Activity activity);

    void enterChooseContact(Context context, EnterRelationParams enterRelationParams);

    void enterChooseContactCrossProcess(Context context, SharePackage sharePackage, String str, String str2, boolean z, Callback<RelationPanelData> callback);

    void enterChooseContactForCoPlay(Context context, Map<String, String> map, String str, int i, List<String> list, List<String> list2);

    void enterChooseContactForFeedMore(Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, String str, String str2, Callback<RelationPanelData> callback, String str3, ShowType showType, ChooseMode chooseMode, boolean z, boolean z2, List<String> list, EnterRelationParams.GroupTypeFilter groupTypeFilter, LinkedHashSet<IMContact> linkedHashSet, boolean z3, boolean z4, ChatEnterParams chatEnterParams, boolean z5, InterfaceC1840010xsC interfaceC1840010xsC, boolean z6, boolean z7);

    void enterChooseContactForInjectUsers(Context context, Map<String, String> map, long j, String str, String str2, int i, String str3, Pair<String, String> pair, List<String> list, List<? extends IMUser> list2);

    void enterChooseContactForNormalShare(Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, Map<String, String> map, ChatEnterParams chatEnterParams);

    void enterChooseContactForParentalWithOutGroup(Context context, SharePackage sharePackage, boolean z);

    void enterChooseContactForShareAwemeImMethod(int i, Context context, SharePackage sharePackage, SimpleImShareCallback simpleImShareCallback, Callback<RelationPanelData> callback);

    void enterChooseContactForSocialGoldWithOutGroup(Context context, boolean z, SharePackage sharePackage, IImShareCallback iImShareCallback, Callback<RelationPanelData> callback, String str, String str2);

    void enterChooseContactFullScreenForShare(Context context, SharePackage sharePackage, Callback<RelationPanelData> callback);

    void enterChooseContactV2(FragmentActivity fragmentActivity, ContactParams contactParams);

    IMContactSelectDataConfig getFollowEachOtherDataConfig();

    IMContactSelectDataConfig getMyOwnGroupListConfig(List<String> list);

    IMContactSelectDataConfig getRecentAndFollow();

    IMContactSelectDataConfig groupListForIncentive();

    Object loadShareIMContact(C1082710eAk c1082710eAk, Continuation<? super List<? extends List<IMContact>>> continuation);

    void openCreateGroupAndSharePanel(Context context, SharePackage sharePackage, Map<String, String> map, String str, String str2, List<String> list, IImShareCallback iImShareCallback);

    void startContactSelectPanel(FragmentActivity fragmentActivity, ContactParams contactParams);

    void startIncentiveChatGroupList(Context context, Callback<C1842280xvr> callback);

    void startMangoContactSelectPanel(FragmentActivity fragmentActivity, C575850MbU c575850MbU);

    @Deprecated(message = "see fun startContactSelectPanel()")
    void startRelationSelectActivity(Context context, EnterRelationParams enterRelationParams);

    void startSimpleContactSelectPanel(FragmentActivity fragmentActivity);

    void wrapperShareToX(Activity activity, Bundle bundle, int i);
}
