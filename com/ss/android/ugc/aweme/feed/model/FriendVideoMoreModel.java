package com.ss.android.ugc.aweme.feed.model;

import X.C0LMX;
import X.C0Z3G;
import X.C410940FxB;
import android.os.Message;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FriendVideoMoreModel extends C0Z3G<Aweme, FeedItemList> implements C0LMX {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList != null) {
            return feedItemList.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList == null || feedItemList.hasMore != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        List<Aweme> items;
        FeedItemList feedItemList = (FeedItemList) this.mData;
        if (feedItemList == null || (items = feedItemList.getItems()) == null) {
            return new ArrayList();
        }
        return items;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 0 || params.length != 2) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.param.FeedParam");
        LJIIZILJ((FeedParam) obj);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.param.FeedParam");
        LJIIZILJ((FeedParam) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(FeedParam feedParam) {
        String ids;
        int hasMore;
        long j;
        if (this.mListQueryType == 1) {
            ids = feedParam.getIds();
        } else {
            ids = "";
        }
        if (this.mListQueryType == 1) {
            hasMore = feedParam.getHasMore();
        } else {
            FeedItemList feedItemList = (FeedItemList) this.mData;
            if (feedItemList != null) {
                hasMore = feedItemList.hasMore;
            } else {
                hasMore = 0;
            }
        }
        FeedItemList feedItemList2 = (FeedItemList) this.mData;
        if (feedItemList2 != null) {
            j = feedItemList2.cursor;
        } else {
            j = 0;
        }
        C410940FxB.LIZ(ids, j, hasMore).subscribe(new Consumer() { // from class: com.ss.android.ugc.aweme.feed.model.FriendVideoMoreModel$fetchData$1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeedItemList feedItemList3 = (FeedItemList) obj;
                Message messageObtain = Message.obtain();
                if (feedItemList3.status_code == 0) {
                    messageObtain.obj = feedItemList3;
                } else {
                    ApiServerException apiServerException = new ApiServerException(feedItemList3.status_code);
                    apiServerException.setErrorMsg(feedItemList3.status_msg);
                    messageObtain.obj = apiServerException;
                }
                this.this$0.mHandler.sendMessage(messageObtain);
            }
        }, new Consumer() { // from class: com.ss.android.ugc.aweme.feed.model.FriendVideoMoreModel$fetchData$2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = obj;
                this.this$0.mHandler.sendMessage(messageObtain);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> items;
        Aweme awemeLLIIIZ;
        ?? r8 = (FeedItemList) obj;
        if (r8 != 0) {
            if (r8.getItems() != null) {
                List<Aweme> items2 = r8.getItems();
                Intrinsics.checkNotNull(items2);
                int size = items2.size();
                for (int i = 0; i < size; i++) {
                    List<Aweme> items3 = r8.getItems();
                    Intrinsics.checkNotNull(items3);
                    Aweme aweme = items3.get(i);
                    if (aweme != null && (aweme.isSelfSee() || aweme.isProhibited())) {
                        awemeLLIIIZ = AwemeService.LJIJI().LJIJ(0, aweme);
                    } else {
                        awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                    }
                    RequestIdService.LJ().LIZJ(i, awemeLLIIIZ.getAid(), r8.getRequestId());
                    List<Aweme> items4 = r8.getItems();
                    Intrinsics.checkNotNull(items4);
                    items4.set(i, awemeLLIIIZ);
                }
            }
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    T t2 = this.mData;
                    if (t2 == 0) {
                        this.mData = r8;
                        return;
                    }
                    if (CollectionUtils.isEmpty(((FeedItemList) t2).getItems())) {
                        if (r8.getItems() != null) {
                            ((FeedItemList) this.mData).setItems(r8.getItems());
                        }
                    } else if (r8.getItems() != null && (items = ((FeedItemList) this.mData).getItems()) != null) {
                        List<Aweme> items5 = r8.getItems();
                        Intrinsics.checkNotNull(items5);
                        items.addAll(items5);
                    }
                    ((FeedItemList) this.mData).setCursor(r8.getCursor());
                    ((FeedItemList) this.mData).setHasMore(r8.getHasMore());
                    return;
                }
                return;
            }
            this.mData = r8;
        }
    }
}
