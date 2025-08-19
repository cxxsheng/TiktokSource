package com.ss.android.ugc.aweme.friends.model;

import X.C0G80;
import X.C1008460cEz;
import X.C1271630j5S;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes44.dex */
public class SummonFriendSearchModel extends C0G80<SummonFriendList> {
    public boolean mIsRefresh;
    public String mKeyword;
    public String searchId;

    public final String LJIILIIL() {
        return this.mKeyword;
    }

    public final String LJIILL() {
        return this.searchId;
    }

    public final boolean LJIIZILJ() {
        return this.mIsRefresh;
    }

    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final SummonFriendList getData() {
        return (SummonFriendList) super.getData();
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length >= 2) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        final boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        final String str = (String) objArr[1];
        final List list = (List) objArr[2];
        this.mIsRefresh = zBooleanValue;
        this.mKeyword = str;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.friends.model.SummonFriendSearchModel.1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (zBooleanValue) {
                    SummonFriendSearchModel.this.mIsLoading = false;
                    return MentionService.INSTANCE.LIZ(str, null);
                }
                return MentionService.INSTANCE.LIZ(str, list);
            }
        }, 0);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.ss.android.ugc.aweme.friends.model.SummonFriendList] */
    @Override // X.C0G80
    public final void handleData(SummonFriendList summonFriendList) {
        String imprId;
        SummonFriendList summonFriendList2 = summonFriendList;
        if (summonFriendList2 != 0) {
            T t2 = this.mData;
            if (t2 == 0) {
                this.mData = summonFriendList2;
            } else {
                ((SummonFriendList) t2).setCursor(summonFriendList2.getCursor());
                ((SummonFriendList) this.mData).setHasMore(summonFriendList2.isHasMore());
                ((SummonFriendList) this.mData).setKeyword(summonFriendList2.getKeyword());
                ((SummonFriendList) this.mData).setRequestId(summonFriendList2.getRequestId());
                ((SummonFriendList) this.mData).sugMonitorBean = summonFriendList2.sugMonitorBean;
            }
            if (this.mIsRefresh) {
                ((SummonFriendList) this.mData).setItems(summonFriendList2.getItems());
                this.searchId = summonFriendList2.logPbBean.getImprId();
                return;
            }
            if (((SummonFriendList) this.mData).getItems() == null) {
                ((SummonFriendList) this.mData).setItems(summonFriendList2.getItems());
                return;
            }
            List<SummonFriendItem> items = summonFriendList2.getItems();
            if (!CollectionUtils.isEmpty(items)) {
                ((SummonFriendList) this.mData).getItems().addAll(items);
                return;
            }
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            if (summonFriendList2.getLogPbBean() == null) {
                imprId = "";
            } else {
                imprId = summonFriendList2.getLogPbBean().getImprId();
            }
            eventJsonBuilderNewBuilder.addValuePair("request_id", imprId);
            eventJsonBuilderNewBuilder.addValuePair("key_word", this.mKeyword);
            C1271630j5S.monitorCommonLog("summon_friend_user_list_empty", "", eventJsonBuilderNewBuilder.build());
        }
    }
}
