package com.ss.android.ugc.aweme.base.module;

import X.C389501Wo;
import X.C861140XjZ;
import X.C864420Xor;
import X.C864480Xox;
import X.C864620XpB;
import X.C864680XpH;
import X.C877450YNo;
import X.InterfaceC864470Xow;
import X.InterfaceC887930Ylg;
import android.view.View;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.absettings.SearchCommentUpdateAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class InteractComponentFollowFeedPresenter extends SearchBasePresenter implements InterfaceC887930Ylg, InterfaceC864470Xow {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 15));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 14));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 13));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 16));

    @Override // X.InterfaceC887930Ylg
    public final void LLLLIILLL() {
    }

    @Override // X.InterfaceC887930Ylg
    public final void p1(AwemeStatus awemeStatus, UrlModel urlModel, int i, int i2) {
    }

    @Override // X.InterfaceC887930Ylg
    public final void T1() {
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        C861140XjZ c861140XjZ = (C861140XjZ) this.i.getValue();
        if (c861140XjZ != null && (qLiveData2 = c861140XjZ.g) != null) {
            qLiveData2.postValue(0);
        }
        C864420Xor c864420Xor = (C864420Xor) this.k.getValue();
        if (c864420Xor != null && (qLiveData = c864420Xor.b) != null) {
            qLiveData.postValue(0);
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void N0() {
        String aid;
        QLiveData<String> qLiveData;
        if (!((Boolean) SearchCommentUpdateAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
        if (awemeById == null && (awemeById = getAweme()) == null) {
            return;
        }
        String strLIZ = C877450YNo.LIZ(awemeById);
        C864420Xor c864420Xor = (C864420Xor) this.k.getValue();
        if (c864420Xor != null && (qLiveData = c864420Xor.e) != null) {
            qLiveData.postValue(strLIZ);
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void l0() {
        String aid;
        AwemeStatistics statistics;
        QLiveData<C864680XpH> qLiveData;
        Aweme aweme;
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
        if (awemeById == null && (awemeById = getAweme()) == null) {
            return;
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null) {
            aweme.setStatistics(awemeById.getStatistics());
            aweme.setUserDigg(awemeById.getUserDigg());
        }
        String strLIZIZ = C877450YNo.LIZIZ(awemeById);
        if (strLIZIZ != null && (statistics = awemeById.getStatistics()) != null) {
            long diggCount = statistics.getDiggCount();
            int userDigg = awemeById.getUserDigg();
            C864480Xox c864480Xox = (C864480Xox) this.j.getValue();
            if (c864480Xox != null && (qLiveData = c864480Xox.b) != null) {
                qLiveData.postValue(new C864680XpH(strLIZIZ, diggCount, userDigg));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            model.r = this;
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void Q(int i) {
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        C861140XjZ c861140XjZ = (C861140XjZ) this.i.getValue();
        if (c861140XjZ != null && (qLiveData2 = c861140XjZ.h) != null) {
            qLiveData2.postValue(Integer.valueOf(i));
        }
        C864420Xor c864420Xor = (C864420Xor) this.k.getValue();
        if (c864420Xor != null && (qLiveData = c864420Xor.c) != null) {
            qLiveData.postValue(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void y(Aweme aweme) {
        QLiveData<C864620XpB> qLiveData;
        Boolean boolValueOf;
        C864480Xox c864480Xox = (C864480Xox) this.j.getValue();
        if (c864480Xox != null && (qLiveData = c864480Xox.c) != null) {
            Boolean boolValueOf2 = null;
            if (aweme != null) {
                boolValueOf = Boolean.valueOf(aweme.isCanPlay());
                boolValueOf2 = Boolean.valueOf(aweme.isDelete());
            } else {
                boolValueOf = null;
            }
            qLiveData.postValue(new C864620XpB(boolValueOf, boolValueOf2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    @Override // X.InterfaceC864470Xow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onShareEvent(com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent r10) {
        /*
            r9 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r9.getAweme()
            if (r8 != 0) goto Lc
            return
        Lc:
            java.lang.Long r0 = r10.getShareCount()
            if (r0 == 0) goto L6c
            java.lang.String r0 = r10.getAid()
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r7 = r8.getStatistics()
            java.lang.Long r0 = r10.getShareCount()
            r5 = 0
            if (r0 != 0) goto L30
            if (r7 == 0) goto L7b
            long r0 = r7.getShareCount()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto L7b
        L30:
            long r1 = r0.longValue()
        L34:
            int r0 = r10.getAddCount()
            long r3 = (long) r0
            long r1 = r1 + r3
            if (r7 == 0) goto L6d
            r7.setShareCount(r1)
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.getAuthor()
            if (r0 == 0) goto L6d
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L6d
            java.lang.String r3 = r10.getAid()
            java.lang.String r0 = r8.getAid()
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 == 0) goto L6d
            java.lang.String r1 = X.C1HGI.LIZIZ(r1)
        L5b:
            kotlin.Lazy r0 = r9.l
            java.lang.Object r0 = r0.getValue()
            X.0Xoc r0 = (X.C864270Xoc) r0
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r0 = r0.b
            if (r0 == 0) goto L6c
            r0.postValue(r1)
        L6c:
            return
        L6d:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            r0 = 2131853297(0x7f117ff1, float:1.9340237E38)
            java.lang.String r1 = r1.getString(r0)
            goto L5b
        L7b:
            r1 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.InteractComponentFollowFeedPresenter.onShareEvent(com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent):void");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (searchCardParams != null) {
            searchCardParams.r = this;
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void LLLZ(int i, Boolean bool) {
        QLiveData<Pair<Integer, Boolean>> qLiveData;
        QLiveData<Pair<Integer, Boolean>> qLiveData2;
        C861140XjZ c861140XjZ = (C861140XjZ) this.i.getValue();
        if (c861140XjZ != null && (qLiveData2 = c861140XjZ.i) != null) {
            qLiveData2.postValue(new Pair<>(Integer.valueOf(i), bool));
        }
        C864420Xor c864420Xor = (C864420Xor) this.k.getValue();
        if (c864420Xor != null && (qLiveData = c864420Xor.d) != null) {
            qLiveData.postValue(new Pair<>(Integer.valueOf(i), bool));
        }
    }
}
