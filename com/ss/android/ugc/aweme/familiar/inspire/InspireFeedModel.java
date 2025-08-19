package com.ss.android.ugc.aweme.familiar.inspire;

import X.AbstractC1023460cdB;
import X.InterfaceC410620Fwf;
import Y.AConsumerS97S0100000_9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspireFeedModel extends AbstractC1023460cdB<InspireAweme, InspireFeedsResponse> {
    public final CompositeDisposable a;
    public String b;
    public String c;
    public boolean d;
    public final int e;

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse] */
    public InspireFeedModel() {
        this.mData = new InspireFeedsResponse();
        this.a = new CompositeDisposable();
        this.d = true;
        this.e = 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<InspireAweme> getItems() {
        List<InspireAweme> list;
        InspireFeedsResponse inspireFeedsResponse = (InspireFeedsResponse) this.mData;
        if (inspireFeedsResponse == null || (list = inspireFeedsResponse.getList()) == null) {
            return new ArrayList();
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        InspireFeedsResponse inspireFeedsResponse;
        T t2 = this.mData;
        if (t2 == 0 || (inspireFeedsResponse = (InspireFeedsResponse) t2) == null || !inspireFeedsResponse.getHasMore()) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length >= 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ(params);
        LJIILL(false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ(params);
        LJIILL(true);
    }

    public final void LJIIZILJ(Object[] objArr) {
        try {
            this.b = (String) objArr[2];
            this.c = (String) objArr[3];
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.ins1.ins30", "rem12pagty", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJIILIIL(Throwable th) {
        Exception exc;
        this.mIsLoading = false;
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                if (interfaceC410620Fwf != null) {
                    if (th instanceof Exception) {
                        exc = (Exception) th;
                    } else {
                        exc = null;
                    }
                    interfaceC410620Fwf.onFailed(exc);
                }
            }
        }
    }

    public final void LJIILL(boolean z) {
        String str;
        this.mIsLoading = true;
        CompositeDisposable compositeDisposable = this.a;
        InspireFeedsAPI inspireFeedsAPI = (InspireFeedsAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(InspireFeedsAPI.class);
        HashMap map = new HashMap();
        map.put("count", String.valueOf(this.e));
        map.put("inspiration_category", ProfileManager.VERSION);
        String str2 = this.b;
        if (str2 != null) {
            map.put("enter_from", str2);
        }
        if (this.d && (str = this.c) != null) {
            map.put("insert_aweme_ids", str);
        }
        compositeDisposable.add(inspireFeedsAPI.loadVideos(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS80S0110000_9(this, z, 6), 17), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 169), 17)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse r10) {
        /*
            r9 = this;
            int r1 = r9.mListQueryType
            r0 = 4
            r5 = 0
            if (r1 != r0) goto L7e
            if (r10 == 0) goto L7e
            java.util.List r0 = r10.getList()
            if (r0 == 0) goto L76
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r0.iterator()
        L17:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r6 = r8.next()
            r4 = r6
            com.ss.android.ugc.aweme.familiar.inspire.InspireAweme r4 = (com.ss.android.ugc.aweme.familiar.inspire.InspireAweme) r4
            T r0 = r9.mData
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse r0 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse) r0
            r1 = 1
            if (r0 == 0) goto L6c
            java.util.List r0 = r0.getList()
            if (r0 == 0) goto L6c
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto L6c
            T r0 = r9.mData
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse r0 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse) r0
            if (r0 == 0) goto L6c
            java.util.List r0 = r0.getList()
            if (r0 == 0) goto L6c
            java.util.Iterator r3 = r0.iterator()
        L49:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.familiar.inspire.InspireAweme r2 = (com.ss.android.ugc.aweme.familiar.inspire.InspireAweme) r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            java.lang.String r1 = r0.getAid()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
            java.lang.String r0 = r0.getAid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L49
            goto L17
        L6c:
            r7.add(r6)
            goto L17
        L70:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r7)
            if (r0 != 0) goto L7b
        L76:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L7b:
            r10.setList(r0)
        L7e:
            r9.mIsLoading = r5
            T r0 = r9.mData
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse r0 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse) r0
            if (r0 == 0) goto L89
            r0.setHasMore(r5)
        L89:
            if (r10 == 0) goto Lc6
            java.util.List r0 = r10.getList()
            if (r0 != 0) goto L96
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L96:
            boolean r0 = r0.isEmpty()
            r9.mIsNewDataEmpty = r0
            T r1 = r9.mData
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse r1 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse) r1
            if (r1 == 0) goto La9
            boolean r0 = r10.getHasMore()
            r1.setHasMore(r0)
        La9:
            T r0 = r9.mData
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse r0 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse) r0
            if (r0 == 0) goto Lc3
            java.util.List r1 = r0.getList()
            if (r1 == 0) goto Lc3
            java.util.List r0 = r10.getList()
            if (r0 != 0) goto Lc0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        Lc0:
            r1.addAll(r0)
        Lc3:
            r10.getMaxCursor()
        Lc6:
            java.util.List<X.0Fwf> r0 = r9.mNotifyListeners
            if (r0 == 0) goto Le0
            java.util.Iterator r1 = r0.iterator()
        Lce:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r0 = r1.next()
            X.0Fwf r0 = (X.InterfaceC410620Fwf) r0
            if (r0 == 0) goto Lce
            r0.onSuccess()
            goto Lce
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel.handleData(com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse):void");
    }
}
