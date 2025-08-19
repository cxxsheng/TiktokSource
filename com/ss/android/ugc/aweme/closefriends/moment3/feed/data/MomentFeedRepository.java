package com.ss.android.ugc.aweme.closefriends.moment3.feed.data;

import X.C0WG9;
import X.C1401140mSL;
import X.C1402420mUP;
import X.C1402430mUQ;
import X.C1405370mZA;
import X.C1405400mZD;
import X.C1405530mZQ;
import X.C983003m5;
import X.InterfaceC1403840mWh;
import X.InterfaceC1403920mWp;
import X.InterfaceC1404250mXM;
import X.InterfaceC1405540mZR;
import X.InterfaceC1405560mZT;
import X.InterfaceC1405900ma1;
import X.InterfaceC1406050maG;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezdatanode.state.DataNodeState;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.data.MomentFeedRepository;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes24.dex */
public final class MomentFeedRepository implements InterfaceC1404250mXM, InterfaceC1403840mWh {
    public final C1405400mZD LIZ;
    public final InterfaceC1405540mZR LIZIZ;
    public final MainCoroutineDispatcher LIZJ;
    public Job LIZLLL;
    public boolean LJ;
    public final MutableLiveData<Integer> LJFF;
    public final MutableLiveData<List<C1402430mUQ>> LJI;
    public final C983003m5<Pair<String, C1405530mZQ>> LJII;
    public final C983003m5<Pair<String, InterfaceC1403920mWp<C1402430mUQ>>> LJIIIIZZ;
    public final List<InterfaceC1405560mZT<C1405530mZQ>> LJIIIZ;
    public final List<InterfaceC1405900ma1<C1402430mUQ>> LJIIJ;
    public final MutableLiveData<Integer> LJIIJJI;
    public final MutableLiveData<String> LJIIL;

    @Override // X.InterfaceC1403840mWh
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1403840mWh
    public final boolean LJI() {
        return this.LJ;
    }

    @Override // X.InterfaceC1403840mWh
    public final MutableLiveData<Integer> LJIILIIL() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1403840mWh
    public final MutableLiveData<String> LJIILLIIL() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1403840mWh
    public final MutableLiveData LJIIZILJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1403840mWh
    public final C983003m5 LJIJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1403840mWh
    public final MutableLiveData LJIJI() {
        return this.LJI;
    }

    @Override // X.InterfaceC1403840mWh
    public final C983003m5 LJIJJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1403840mWh
    public final void LJ() {
        this.LIZIZ.LJ();
    }

    @Override // X.InterfaceC1403840mWh
    public final Integer LJIILL() {
        return this.LIZ.LIZ.LIZJ;
    }

    @Override // X.InterfaceC1403840mWh
    public final void LJIIIZ() {
        if (this.LJ) {
            return;
        }
        C1401140mSL.LIZ.LJI(this, false);
    }

    @Override // X.InterfaceC1403840mWh
    public final boolean getHasMore() {
        return !this.LIZIZ.isFinished();
    }

    @Override // X.InterfaceC1403840mWh
    public final void destroy() {
        ((ArrayList) this.LJIIIZ).clear();
        ((ArrayList) this.LJIIJ).clear();
        Job job = this.LIZLLL;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // X.InterfaceC1403840mWh
    public final int LJFF(String str) {
        return this.LIZIZ.LJIIJJI(str);
    }

    @Override // X.InterfaceC1403840mWh
    public final void LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZIZ.LIZ(uid);
    }

    @Override // X.InterfaceC1403840mWh
    public final void LIZIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZIZ.LIZIZ(aid);
    }

    @Override // X.InterfaceC1403840mWh
    public final void LIZLLL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZIZ.LIZLLL(uid);
    }

    @Override // X.InterfaceC1403840mWh
    public final boolean LJIIIIZZ(Collection<? extends C1402430mUQ> items) {
        String publishId;
        boolean zEquals;
        String aid;
        Intrinsics.checkNotNullParameter(items, "items");
        List<C1402430mUQ> items2 = this.LIZIZ.getItems();
        ArrayList arrayList = new ArrayList();
        for (C1402430mUQ c1402430mUQ : items) {
            Iterator<T> it = items2.iterator();
            while (true) {
                String publishId2 = null;
                if (it.hasNext()) {
                    Object next = it.next();
                    C1402430mUQ c1402430mUQ2 = (C1402430mUQ) next;
                    if (c1402430mUQ.LIZ != null) {
                        Aweme aweme = c1402430mUQ2.LIZ;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        Aweme aweme2 = c1402430mUQ.LIZ;
                        if (aweme2 != null) {
                            publishId2 = aweme2.getAid();
                        }
                        zEquals = TextUtils.equals(aid, publishId2);
                    } else {
                        IMomentPublishModel iMomentPublishModel = c1402430mUQ2.LIZJ;
                        if (iMomentPublishModel != null) {
                            publishId = iMomentPublishModel.getPublishId();
                        } else {
                            publishId = null;
                        }
                        IMomentPublishModel iMomentPublishModel2 = c1402430mUQ.LIZJ;
                        if (iMomentPublishModel2 != null) {
                            publishId2 = iMomentPublishModel2.getPublishId();
                        }
                        zEquals = TextUtils.equals(publishId, publishId2);
                    }
                    if (zEquals) {
                        if (next != null) {
                            arrayList.add(next);
                        }
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            return this.LIZIZ.LJIILJJIL(arrayList, true);
        }
        return false;
    }

    @Override // X.InterfaceC1403840mWh
    public final void LJIILJJIL(C1402430mUQ item) {
        Object obj;
        String publishId;
        boolean zEquals;
        String aid;
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<T> it = this.LIZIZ.getItems().iterator();
        while (true) {
            obj = null;
            String aid2 = null;
            String publishId2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C1402430mUQ c1402430mUQ = (C1402430mUQ) next;
            if (item.LIZ != null) {
                Aweme aweme = c1402430mUQ.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme2 = item.LIZ;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                zEquals = TextUtils.equals(aid, aid2);
            } else {
                IMomentPublishModel iMomentPublishModel = c1402430mUQ.LIZJ;
                if (iMomentPublishModel != null) {
                    publishId = iMomentPublishModel.getPublishId();
                } else {
                    publishId = null;
                }
                IMomentPublishModel iMomentPublishModel2 = item.LIZJ;
                if (iMomentPublishModel2 != null) {
                    publishId2 = iMomentPublishModel2.getPublishId();
                }
                zEquals = TextUtils.equals(publishId, publishId2);
            }
            if (zEquals) {
                obj = next;
                break;
            }
        }
        C1402430mUQ c1402430mUQ2 = (C1402430mUQ) obj;
        if (c1402430mUQ2 != null) {
            this.LIZIZ.LJIILLIIL(c1402430mUQ2);
        }
    }

    @Override // X.InterfaceC1403840mWh
    public final void LJIL(List<String> uid) {
        String authorUid;
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<C1402430mUQ> items = this.LIZIZ.getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : uid) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : items) {
                Aweme aweme = ((C1402430mUQ) obj2).LIZ;
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (Intrinsics.areEqual(authorUid, obj)) {
                    arrayList2.add(obj2);
                }
            }
            arrayList.addAll(arrayList2);
        }
        if (arrayList.size() > 0) {
            this.LIZIZ.LJIILJJIL(arrayList, true);
        }
    }

    @Override // X.InterfaceC1403840mWh
    public final void LJIIJ(C0WG9 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (this.LIZIZ.isLoading()) {
                return;
            }
            if (this.LIZIZ.isFinished()) {
                if (!Intrinsics.areEqual((Object) this.LJFF.getValue(), (Object) 1)) {
                    this.LJFF.postValue(1);
                    return;
                }
                return;
            }
            this.LJFF.setValue(0);
            this.LIZ.LIZ.LIZJ = Integer.valueOf(params.LIZ);
            C1405370mZA c1405370mZA = this.LIZ.LIZ;
            c1405370mZA.LJIIJ = params.LIZLLL;
            c1405370mZA.LJIIJJI = params.LJ;
            this.LIZLLL = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), this.LIZJ, null, new MomentFeedRepository$fetchNextPage$1(this, null), 2, null);
            return;
        }
        this.LJI.setValue(new ArrayList());
        this.LJFF.setValue(1);
    }

    @Override // X.InterfaceC1403840mWh
    public final void LJIJJLI(int i, C1402430mUQ item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZIZ.LJIJJLI(i, item);
    }

    @Override // X.InterfaceC1403840mWh
    public final void LJII(int i, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        C1405530mZQ c1405530mZQ = new C1405530mZQ();
        c1405530mZQ.LJII(CollectionsKt__CollectionsKt.mutableListOf(aweme));
        C1402430mUQ c1402430mUQ = (C1402430mUQ) CollectionsKt___CollectionsKt.firstOrNull(C1402420mUP.LIZJ(listEmptyList, c1405530mZQ));
        if (c1402430mUQ == null) {
            return;
        }
        this.LIZIZ.LJIJJLI(i, c1402430mUQ);
    }

    public MomentFeedRepository(C1405400mZD repoConfig, InterfaceC1405540mZR dataSource) {
        Intrinsics.checkNotNullParameter(repoConfig, "repoConfig");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = repoConfig;
        this.LIZIZ = dataSource;
        this.LIZJ = Dispatchers.getMain().getImmediate();
        this.LJFF = new MutableLiveData<>(-1);
        this.LJI = new MutableLiveData<>(CollectionsKt__CollectionsKt.emptyList());
        this.LJII = new C983003m5<>();
        this.LJIIIIZZ = new C983003m5<>();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = new ArrayList();
        InterfaceC1406050maG interfaceC1406050maG = new InterfaceC1406050maG() { // from class: X.0mZe
            @Override // X.InterfaceC1406050maG
            public final void LIZ(String tag, DataNodeState prevState, DataNodeState curState) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(prevState, "prevState");
                Intrinsics.checkNotNullParameter(curState, "curState");
            }
        };
        InterfaceC1405560mZT<C1405530mZQ> interfaceC1405560mZT = new InterfaceC1405560mZT<C1405530mZQ>() { // from class: X.0mZP
            @Override // X.InterfaceC1405560mZT
            public final void LIZ(Object resp, String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(resp, "resp");
                Iterator it = ((ArrayList) this.LIZ.LJIIIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1405560mZT) it.next()).LIZ(resp, tag);
                }
                this.LIZ.LJII.postValue(new Pair<>(tag, resp));
            }
        };
        InterfaceC1405900ma1<C1402430mUQ> interfaceC1405900ma1 = new InterfaceC1405900ma1<C1402430mUQ>() { // from class: X.0mZN
            @Override // X.InterfaceC1405900ma1
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1405900ma1
            public final void LJIIJ(String tag, C1405940ma5 dataChangeException) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(dataChangeException, "dataChangeException");
                Iterator it = ((ArrayList) this.LIZ.LJIIJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1405900ma1) it.next()).LJIIJ(tag, dataChangeException);
                }
            }

            @Override // X.InterfaceC1405900ma1
            public final void LJI(String tag, C1405640mZb dataChangeResult) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
                MomentFeedRepository momentFeedRepository = this.LIZ;
                momentFeedRepository.getClass();
                int i = C1404440mXf.LIZ[dataChangeResult.getReason().ordinal()];
                boolean z = true;
                if (i != 1) {
                    if (i != 2) {
                        z = momentFeedRepository.LJ;
                    } else {
                        z = false;
                    }
                }
                momentFeedRepository.LJ = z;
                Iterator<InterfaceC1405900ma1<C1402430mUQ>> it = this.LIZ.LJIIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJI(tag, dataChangeResult);
                }
                this.LIZ.LJIIIIZZ.postValue(new Pair<>(tag, dataChangeResult));
                MomentFeedRepository momentFeedRepository2 = this.LIZ;
                momentFeedRepository2.LJI.postValue(CollectionsKt___CollectionsKt.toMutableList((Collection) momentFeedRepository2.LIZIZ.getItems()));
            }
        };
        dataSource.LJII(interfaceC1405560mZT);
        dataSource.LJFF(interfaceC1406050maG);
        dataSource.LJIJJ(interfaceC1405900ma1);
        this.LJIIJJI = new MutableLiveData<>();
        this.LJIIL = new MutableLiveData<>();
        new MutableLiveData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1403840mWh
    public final void LJIIJJI(Aweme aweme, IMomentPublishModel iMomentPublishModel) {
        String publishId;
        if (iMomentPublishModel != null && aweme != null) {
            List<C1402430mUQ> value = this.LJI.getValue();
            C1402430mUQ c1402430mUQ = null;
            if (value != null) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    IMomentPublishModel iMomentPublishModel2 = ((C1402430mUQ) next).LIZJ;
                    if (iMomentPublishModel2 != null) {
                        publishId = iMomentPublishModel2.getPublishId();
                    } else {
                        publishId = null;
                    }
                    if (Intrinsics.areEqual(publishId, iMomentPublishModel.getPublishId())) {
                        c1402430mUQ = next;
                        break;
                    }
                }
                c1402430mUQ = c1402430mUQ;
            }
            if (c1402430mUQ != null) {
                c1402430mUQ.LIZ = aweme;
                MutableLiveData<List<C1402430mUQ>> mutableLiveData = this.LJI;
                mutableLiveData.setValue(mutableLiveData.getValue());
            } else if (this.LIZ.LIZIZ) {
                C1402430mUQ c1402430mUQ2 = new C1402430mUQ();
                c1402430mUQ2.LIZ = aweme;
                this.LIZIZ.LJIJJLI(0, c1402430mUQ2);
            }
            String str = this.LIZ.LIZ.LJIILIIL;
            if (str == null) {
                str = "";
            }
            StringBuilder sb = new StringBuilder(str);
            if (sb.length() > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(aweme.getAid());
            this.LIZ.LIZ.LJIILIIL = sb.toString();
        }
    }
}
