package com.ss.android.ugc.aweme.socialnotice.fans;

import X.C0XH9;
import X.C110I;
import X.C116U;
import X.C19343010fB;
import X.C19437810uT;
import X.C2244551CmQ;
import X.C556160Lkp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FansNoticePresenter extends C2244551CmQ<C116U, C0XH9<BaseNotice>> {
    @Override // X.C2244551CmQ
    public final void showLoading() {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            if (((C116U) t2).d) {
                ((C0XH9) this.mView).showLoadMoreLoading();
            } else {
                ((C0XH9) this.mView).showLoading();
            }
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        List<BaseNotice> items;
        List<BaseNotice> items2;
        FollowNotice followNotice;
        User user;
        boolean z;
        List<BaseNotice> items3;
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            if ((this.mView instanceof C110I) && t2 != 0 && t2.getData() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateVcdInfo: vcdMergeTotal=");
                sb.append(((NoticeResponse) this.mModel.getData()).vcdMergeTotal);
                sb.append(", mModel.data.vcdToastText=");
                sb.append(((NoticeResponse) this.mModel.getData()).vcdToastText);
                C19437810uT.LIZ(StringBuilderCache.release(sb));
                K k = this.mView;
                Intrinsics.checkNotNull(k, "null cannot be cast to non-null type com.ss.android.ugc.aweme.socialnotice.listener.INoticeVcdView");
                ((C110I) k).LIZIZ(((NoticeResponse) this.mModel.getData()).vcdToastText);
            }
            C116U c116u = (C116U) this.mModel;
            if (c116u.d) {
                C0XH9 c0xh9 = (C0XH9) this.mView;
                List<BaseNotice> items4 = c116u.getData().getItems();
                if (((NoticeResponse) this.mModel.getData()).isHasMore() && (items3 = ((NoticeResponse) this.mModel.getData()).getItems()) != null && !items3.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                c0xh9.onLoadMoreResult(items4, z);
            } else {
                List<BaseNotice> items5 = c116u.getData().getItems();
                if (items5 != null && !items5.isEmpty()) {
                    ((C0XH9) this.mView).onRefreshResult(((NoticeResponse) this.mModel.getData()).getItems(), ((NoticeResponse) this.mModel.getData()).isHasMore());
                } else {
                    ((C0XH9) this.mView).showLoadEmpty();
                }
            }
            T t3 = this.mModel;
            if (t3 != 0 && t3.getData() != null && ((NoticeResponse) this.mModel.getData()).getItems() != null && (items = ((NoticeResponse) this.mModel.getData()).getItems()) != null && (!items.isEmpty()) && (items2 = ((NoticeResponse) this.mModel.getData()).getItems()) != null) {
                ArrayList arrayList = new ArrayList();
                for (BaseNotice baseNotice : items2) {
                    if (baseNotice != null && (followNotice = baseNotice.getFollowNotice()) != null && (user = followNotice.getUser()) != null) {
                        arrayList.add(user);
                    }
                }
                if (!arrayList.isEmpty()) {
                    C556160Lkp.LIZ.LJJJJJ();
                    BasicUserService basicUserService = BasicUserService.LIZ;
                    C19343010fB c19343010fB = SyncConfig.Companion;
                    AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(705);
                    c19343010fB.getClass();
                    basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), arrayList);
                }
            }
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            if (((C116U) t2).d) {
                ((C0XH9) this.mView).showLoadMoreError(exc);
            } else {
                ((C0XH9) this.mView).showLoadError(exc);
            }
        }
    }
}
