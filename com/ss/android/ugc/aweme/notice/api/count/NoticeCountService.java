package com.ss.android.ugc.aweme.notice.api.count;

import X.AbstractC1861480yQp;
import X.C205105157k;
import X.C968820bD3;
import X.InterfaceC1277040jEB;
import X.InterfaceC205119157y;
import android.os.Message;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public interface NoticeCountService {
    void checkGeneralNoticeRealShowType(int i, int i2);

    void cleanNoticeUnreadRedDot();

    void clearNewMomentAwemeIds(int i);

    void clearNoticeCountMessage();

    void clearUnreadCount(String str, int[] iArr);

    int getDemoteCountInfo(int... iArr);

    List<Integer> getDowngradeGroupList();

    C968820bD3 getDuoshanDiscoveryTabInfoStruct();

    int getFamiliarNewFriendCount(int i);

    C205105157k getFamiliarTabInfoStruct(int i);

    Map<Integer, Integer> getImUnreadGroupAndCount();

    int getInteractiveNoticeUnreadCount();

    int getInteractiveShowType(int i);

    String getLastNoticeCountSource(int i);

    Set<String> getNewMomentReducedAwemeIds();

    int getNoticeCountByGroup(int i);

    int getNoticeCountByGroupArray(int[] iArr);

    String getNoticeCountSourceName(int i);

    int getNoticeShowTypeByGroup(int i);

    int getNoticeUnReadCount(String str);

    Map<Integer, Integer> getNoticeUnReadCountInUseArray();

    Map<Integer, Integer> getNoticeUnReadMap(String str);

    Map<Integer, Integer> getNoticeUnreadMapByShowType(int i);

    InterfaceC1277040jEB getOvRedPointManager();

    Set<String> getReducedAwemeIds(int i);

    Set<String> getUnreadAwemeIds(int i);

    Integer getUnreadCountForFirstFrame();

    int getUnreadOnShow();

    int getUnreadSumByShowType(int i, int[] iArr);

    boolean hasNewDotNotification();

    void initNoticeCountFromCombine(Message message);

    boolean isFollowMainTabNoticeType(int i);

    boolean isFollowTopTabNotification(int i);

    boolean isMsgTabDowngradeExpOpen();

    void loadCountArrayFromSP();

    void logNoticeCount(String str);

    void logNoticeList(String str);

    Observable<NoticeResponse> markAsRead(int i, int i2);

    boolean needShowFriendTabNotification();

    boolean needShowNoticeCount(int i);

    boolean needShowNoticeDot(int i);

    void notifyAppLaunched();

    void observeIMDowngradeChange(LifecycleOwner lifecycleOwner, Function1<? super List<Integer>, Unit> function1);

    void printAllUnreadInfo();

    void pullUnReadNotifyCount(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z, int i);

    void pullUnReadNotifyCountAuto(boolean z, int i);

    void pullUnReadNotifyCountByAppResume();

    void pullUnReadNotifyCountManual(boolean z, int i);

    void pullUnReadSocialCount(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z, int i);

    void pullUnReadSocialCountAuto(boolean z, int i);

    void registerRedPointListener(int i, InterfaceC205119157y interfaceC205119157y);

    boolean removeReadAwemeId(int i, String str);

    void saveUnreadCountForFirstFrame(int i);

    void setCouldReduceUnreadDotCountAwemeIds(int i, Set<String> set);

    void setIsOnNotificationTab(boolean z);

    void setNoticeUnReadCount(int i, int i2, boolean z);

    void unRegisterRedPointListener(int i, InterfaceC205119157y interfaceC205119157y);

    void updateDowngradeGroupList(List<Integer> list);

    void updateImUnreadGroupType(List<Integer> list, boolean z);

    void updateNoticeSessionRips(AbstractC1861480yQp abstractC1861480yQp);

    void updateUnreadOnShow(int i);
}
