package com.ss.android.ugc.aweme.profile.model;

import X.C0G80;
import X.C0LMX;
import X.C0Z3G;
import X.C1093580eSH;
import X.C1972707hK;
import X.C2397141Ilx;
import X.C888750Yn0;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.forward.model.DynamicStruct;
import com.ss.android.ugc.aweme.forward.model.UserDynamicList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes36.dex */
public class UserStateFeedModel extends C0Z3G<FollowFeed, FollowFeedList> implements Cloneable, C0LMX {
    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<FollowFeed> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((FollowFeedList) t2).getItems();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FollowFeedList) t2).isHasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        if (getItems() == null) {
            return null;
        }
        return C2397141Ilx.LIZIZ.LJJLIIIJJI(getItems());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.follow.presenter.FollowFeedList] */
    public final Object clone() {
        try {
            C0G80 c0g80 = (C0G80) super.clone();
            c0g80.mData = ((FollowFeedList) this.mData).m847clone();
            return c0g80;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.use80", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        if (objArr.length >= 3) {
            LJIJJ(20, (String) objArr[1], 0L, (String) objArr[2], 0L);
        } else {
            LJIJJ(20, (String) objArr[1], 0L, null, 0L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        long maxCursor = 0;
        if (objArr.length >= 3) {
            String str = (String) objArr[1];
            String str2 = (String) objArr[2];
            if (!CollectionUtils.isEmpty(getItems())) {
                maxCursor = ((FollowFeedList) this.mData).getMaxCursor();
            }
            LJIJJ(10, str, maxCursor, str2, -1L);
            return;
        }
        String str3 = (String) objArr[1];
        if (!CollectionUtils.isEmpty(getItems())) {
            maxCursor = ((FollowFeedList) this.mData).getMaxCursor();
        }
        LJIJJ(10, str3, maxCursor, null, -1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.ss.android.ugc.aweme.follow.presenter.FollowFeedList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        Aweme forwardItem;
        ?? r11 = (FollowFeedList) obj;
        if (r11 != 0 && !CollectionUtils.isEmpty(r11.getItems())) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (this.mListQueryType == 2 && !isDataEmpty() && ((FollowFeedList) this.mData).getItems() != null) {
                ((FollowFeedList) this.mData).getItems().clear();
            }
            int size = r11.getItems().size();
            for (int i = 0; i < size; i++) {
                FollowFeed followFeed = r11.getItems().get(i);
                if (followFeed != null && followFeed.getFeedType() == 65280) {
                    Aweme aweme = followFeed.getAweme();
                    if (C2397141Ilx.LIZIZ.LJJJJLI(aweme)) {
                        Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeLLIIIZ.getAid());
                        sb.append(1);
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), r11.getRequestId());
                        followFeed.setAweme(awemeLLIIIZ);
                        r11.getItems().set(i, followFeed);
                        if (awemeLLIIIZ.getAwemeType() == 13 && (forwardItem = awemeLLIIIZ.getForwardItem()) != null) {
                            forwardItem.setRepostFromGroupId(awemeLLIIIZ.getAid());
                            forwardItem.setRepostFromUserId(awemeLLIIIZ.getAuthorUid());
                            Aweme awemeLLIIIZ2 = AwemeService.LJIJI().LLIIIZ(forwardItem);
                            IRequestIdService iRequestIdServiceLJ2 = RequestIdService.LJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(awemeLLIIIZ2.getAid());
                            sb2.append(1);
                            iRequestIdServiceLJ2.LIZJ(i, StringBuilderCache.release(sb2), r11.getRequestId());
                        }
                    }
                }
            }
            if (this.mListQueryType != 1) {
                Iterator<FollowFeed> it = r11.getItems().iterator();
                while (it.hasNext()) {
                    FollowFeed next = it.next();
                    if (!isDataEmpty() && ((FollowFeedList) this.mData).getItems().indexOf(next) >= 0) {
                        it.remove();
                    }
                }
            }
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        ((FollowFeedList) this.mData).getItems().addAll(r11.getItems());
                        FollowFeedList followFeedList = (FollowFeedList) this.mData;
                        followFeedList.setHasMore(followFeedList.getHasMore() & r11.getHasMore());
                    }
                } else {
                    r11.getItems().addAll(getItems());
                    ((FollowFeedList) this.mData).setItems(r11.getItems());
                }
            } else {
                this.mData = r11;
            }
            C1972707hK.LIZ.LJII(((FollowFeedList) this.mData).getLogPb(), ((FollowFeedList) this.mData).getRequestId());
            if (((FollowFeedList) this.mData).getMaxCursor() != 0) {
                FollowFeedList followFeedList2 = (FollowFeedList) this.mData;
                followFeedList2.setMaxCursor(Math.min(followFeedList2.getMaxCursor(), r11.getMaxCursor()));
            }
            if (((FollowFeedList) this.mData).getMinCursor() != 0) {
                FollowFeedList followFeedList3 = (FollowFeedList) this.mData;
                followFeedList3.setMinCursor(Math.max(followFeedList3.getMinCursor(), r11.getMinCursor()));
            }
            for (int i3 = 0; i3 < ((FollowFeedList) this.mData).getItems().size(); i3++) {
                if (((FollowFeedList) this.mData).getItems().get(i3).getFeedType() == 65280 && ((FollowFeedList) this.mData).getItems().get(i3).getAweme() != null) {
                    ((FollowFeedList) this.mData).getItems().get(i3).getAweme().setAwemePosition(i3);
                }
            }
            return;
        }
        int i4 = this.mListQueryType;
        if (i4 == 1) {
            this.mData = null;
        }
        T t2 = this.mData;
        if (t2 != 0 && i4 != 2) {
            ((FollowFeedList) t2).setHasMore(0);
        }
    }

    public final void LJIJJ(final int i, final String str, long j, final String str2, long j2) {
        C1093580eSH.LIZIZ.LJ(i, str, j, str2, j2).onSuccessTask(new Continuation() { // from class: X.13xV
            @Override // bolts.Continuation
            public final Object then(Task task) {
                return this.a.LJIIZILJ(i, 20, task, str, str2);
            }
        }).onSuccess(new Continuation() { // from class: X.13xU
            @Override // bolts.Continuation
            public final Object then(Task task) {
                this.a.getClass();
                UserDynamicList userDynamicList = (UserDynamicList) task.getResult();
                if (userDynamicList != null && userDynamicList.getDynamicList() != null) {
                    FollowFeedList followFeedList = new FollowFeedList();
                    ArrayList arrayList = new ArrayList();
                    for (DynamicStruct dynamicStruct : userDynamicList.getDynamicList()) {
                        FollowFeed followFeed = new FollowFeed();
                        if (dynamicStruct != null) {
                            if (dynamicStruct.getItemType() != 1) {
                                if (dynamicStruct.getAweme() != null) {
                                    dynamicStruct.getAweme().setReversionForwardAweme(false);
                                }
                                followFeed.setAweme(dynamicStruct.getAweme());
                                followFeed.setCommentList(dynamicStruct.getComments());
                                followFeed.setFeedType(65280);
                            } else {
                                followFeed.setLikeCount(dynamicStruct.getLikeCount());
                                followFeed.setFavorites(dynamicStruct.getFavorites());
                                followFeed.setBlockFavoriteTime(dynamicStruct.getBlockFavoriteTime());
                                followFeed.setFeedType(65286);
                                followFeed.setFavoriteIds(dynamicStruct.getFavoriteIds());
                            }
                        }
                        arrayList.add(followFeed);
                    }
                    followFeedList.setItems(arrayList);
                    followFeedList.setHasMore(userDynamicList.getHasMore());
                    followFeedList.setMaxCursor(userDynamicList.getMaxCursor());
                    followFeedList.setMinCursor(userDynamicList.getMinCursor());
                    return followFeedList;
                }
                return new FollowFeedList();
            }
        }).continueWith(new C888750Yn0(this.mHandler, 0));
    }

    public final Task LJIIZILJ(final int i, final int i2, Task task, final String str, final String str2) {
        final UserDynamicList userDynamicList = (UserDynamicList) task.getResult();
        if (i2 > 0 && userDynamicList != null && userDynamicList.getHasMore() == 1 && CollectionUtils.isEmpty(userDynamicList.getDynamicList())) {
            return C1093580eSH.LIZIZ.LJ(i, str, userDynamicList.getMaxCursor(), str2, -1L).onSuccessTask(new Continuation() { // from class: X.13xW
                @Override // bolts.Continuation
                public final Object then(Task task2) {
                    return this.a.LJIIZILJ(i, i2 - 1, task2, str, str2);
                }
            });
        }
        return Task.call(new Callable() { // from class: X.13xX
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return userDynamicList;
            }
        });
    }
}
