package com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui;

import X.AbstractC1304410jwK;
import X.AbstractC1304430jwM;
import X.C09ET;
import X.C1017930cUG;
import X.C1304220jw1;
import X.C1304440jwN;
import X.C1305060jxN;
import X.C1305070jxO;
import X.C1305130jxU;
import X.C1306290jzM;
import X.C1316904yq;
import X.InterfaceC1304990jxG;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.MtEmptyView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumRecentEvent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.model.TeenCollectAlbumViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenCollectTabFragment extends TeenAwemeListFragment {
    public final AObjectS165S0100000_28 A;
    public C1304440jwN v;
    public final Lazy w;
    public int x;
    public int y;
    public final AObjectS165S0100000_28 z;

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/awemelist/collection/ui/TeenCollectTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenCollectTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void initAdapter() {
        this.v = new C1304440jwN(this);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void JV() {
        super.JV();
        NV().Zk1();
    }

    public final TeenCollectAlbumViewModel NV() {
        return (TeenCollectAlbumViewModel) this.w.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void FV() {
        super.FV();
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            UiExtKt.LIZLLL(statusView, AFLambdaS386S0000000_28.get$arr$(185));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        MutableLiveData<C1305130jxU<Aweme>> mutableLiveData;
        super.onDestroyView();
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData = abstractC1304410jwK.w) != null) {
            mutableLiveData.removeObserver(this.z);
        }
        NV().g.removeObserver(this.A);
    }

    public TeenCollectTabFragment() {
        super(3);
        this.w = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 851));
        this.x = -1;
        this.y = -1;
        this.z = new AObjectS165S0100000_28(this, 199);
        this.A = new AObjectS165S0100000_28(this, 198);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void EV() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.v);
            recyclerView.setOnFlingListener(new C1017930cUG(getRecyclerView(), this));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void GV() {
        MtEmptyView mtEmptyViewLIZ = MtEmptyView.LIZ(getActivity());
        this.n = DmtStatusView.Builder.createDefaultBuilder(getContext());
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        CharSequence text = zV(R.string.__res_0x7f11896c).getText();
        DmtDefaultStatus dmtDefaultStatus = builder.LIZ;
        dmtDefaultStatus.LJ = text;
        dmtDefaultStatus.LJIILJJIL = true;
        builder.LIZIZ(zV(R.string.__res_0x7f11896a).getText());
        mtEmptyViewLIZ.setStatus(builder.build());
        MtEmptyView mtEmptyViewLIZ2 = MtEmptyView.LIZ(getActivity());
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.LIZIZ(zV(R.string.__res_0x7f115413).getText());
        mtEmptyViewLIZ2.setStatus(builder2.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mtEmptyViewLIZ2, new ACListenerS40S0100000_2(this, 4164));
        DmtStatusView.Builder builder3 = this.n;
        if (builder3 != null) {
            builder3.setEmptyView(mtEmptyViewLIZ);
        }
        DmtStatusView.Builder builder4 = this.n;
        if (builder4 != null) {
            builder4.setErrorView(mtEmptyViewLIZ2);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    public final void HV(Bundle bundle) {
        MutableLiveData<C1305130jxU<Aweme>> mutableLiveData;
        this.o = (AbstractC1304410jwK) ViewModelProviders.of(this).get(C1305060jxN.class);
        super.HV(bundle);
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData = abstractC1304410jwK.w) != null) {
            mutableLiveData.observeForever(this.z);
        }
        NV().g.observeForever(this.A);
        NV().a.observe(this, new C1316904yq(new ALambdaS912S0100000_28(this, 515)));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment
    /* renamed from: OV, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IV(java.lang.Integer r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            super.IV(r6)
            int r0 = r6.intValue()
            r5.x = r0
            int r0 = r6.intValue()
            r4 = 0
            r3 = -1
            r2 = -2
            if (r0 == r2) goto L64
            int r0 = r5.y
            if (r0 == r2) goto L64
            int r0 = r6.intValue()
            if (r0 != r3) goto L50
            int r0 = r5.y
            if (r0 != r3) goto L50
            r0 = -1
        L24:
            r1 = 8
            if (r0 == r2) goto L3d
            if (r0 != r3) goto L50
            androidx.recyclerview.widget.RecyclerView r0 = r5.getRecyclerView()
            if (r0 == 0) goto L33
            r0.setVisibility(r1)
        L33:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r5.getStatusView()
            if (r0 == 0) goto L3c
            r0.showEmpty()
        L3c:
            return
        L3d:
            androidx.recyclerview.widget.RecyclerView r0 = r5.getRecyclerView()
            if (r0 == 0) goto L46
            r0.setVisibility(r1)
        L46:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r5.getStatusView()
            if (r0 == 0) goto L3c
            r0.showError()
            return
        L50:
            androidx.recyclerview.widget.RecyclerView r0 = r5.getRecyclerView()
            if (r0 == 0) goto L59
            r0.setVisibility(r4)
        L59:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r1 = r5.getStatusView()
            if (r1 == 0) goto L3c
            r0 = 1
            r1.reset(r0)
            return
        L64:
            r0 = -2
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment.IV(java.lang.Integer):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoDiggEvent(DiggChangeEvent event) {
        List<Aweme> list;
        Aweme next;
        long diggCount;
        Intrinsics.checkNotNullParameter(event, "event");
        C1304440jwN c1304440jwN = this.v;
        if (c1304440jwN != null && (list = c1304440jwN.b) != null) {
            Iterator<Aweme> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(next.getAid(), event.getAweme().getAid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme = next;
            if (aweme != null) {
                aweme.setUserDigg(event.getAweme().getUserDigg());
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    AwemeStatistics statistics2 = event.getAweme().getStatistics();
                    if (statistics2 != null) {
                        diggCount = statistics2.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    statistics.setDiggCount(diggCount);
                }
                C1304440jwN c1304440jwN2 = this.v;
                if (c1304440jwN2 != null) {
                    c1304440jwN2.notifyDataSetChanged();
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        List arrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        TeenAlbumInfo teenAlbumInfo = event.LIZ;
        C1305130jxU<TeenAlbumInfo> value = NV().g.getValue();
        if (value == null || (arrayList = value.LIZIZ) == null) {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((TeenAlbumInfo) it.next()).getAlbumId(), teenAlbumInfo.getAlbumId())) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 != -1) {
            z = true;
        } else {
            z = false;
        }
        Integer collectStatus = teenAlbumInfo.getCollectStatus();
        if (collectStatus != null && collectStatus.intValue() == 1 && !z) {
            arrayList.add(0, teenAlbumInfo);
            NV().al1(new C1305130jxU<>(0, arrayList, (Integer) 0, 8));
            this.y = 0;
            IV(Integer.valueOf(this.x));
            return;
        }
        Integer collectStatus2 = teenAlbumInfo.getCollectStatus();
        if (collectStatus2 == null || collectStatus2.intValue() != 0 || !z) {
            return;
        }
        arrayList.remove(i2);
        NV().al1(new C1305130jxU<>(0, arrayList, Integer.valueOf(i2), 8));
        if (arrayList.isEmpty()) {
            i = -1;
        }
        this.y = i;
        IV(Integer.valueOf(this.x));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRecentWatchEvent(TeenAlbumRecentEvent event) {
        List<TeenAlbumInfo> list;
        Intrinsics.checkNotNullParameter(event, "event");
        C1305130jxU<TeenAlbumInfo> value = NV().g.getValue();
        if (value != null && (list = value.LIZIZ) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (TeenAlbumInfo teenAlbumInfo : list) {
                if (Intrinsics.areEqual(teenAlbumInfo.getAlbumId(), event.getInfo().getAlbumId())) {
                    teenAlbumInfo.setStatus(event.getInfo().getStatus());
                    teenAlbumInfo.setPageToken(event.getInfo().getPageToken());
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
        C1304440jwN c1304440jwN = this.v;
        if (c1304440jwN != null) {
            TeenAlbumInfo albumInfo = event.getInfo();
            Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
            C1304220jw1 c1304220jw1 = c1304440jwN.e;
            if (c1304220jw1 != null) {
                AbstractC1304430jwM c1306290jzM = c1304220jw1.g;
                if (c1306290jzM == null) {
                    c1306290jzM = new C1306290jzM(c1304220jw1.a);
                } else {
                    Intrinsics.checkNotNull(c1306290jzM, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.profile.awemelist.collection.adapter.TeenCollectInnerAlbumAdapter");
                }
                int size = ((ArrayList) c1306290jzM.a).size();
                int i = -1;
                for (int i2 = 0; i2 < size; i2++) {
                    if (Intrinsics.areEqual(((TeenAlbumInfo) ((ArrayList) c1306290jzM.a).get(i2)).getAlbumId(), albumInfo.getAlbumId())) {
                        ((ArrayList) c1306290jzM.a).set(i2, albumInfo);
                        i = i2;
                    }
                }
                if (i >= 0 && i < ((ArrayList) c1306290jzM.a).size()) {
                    Iterator<RecyclerView.ViewHolder> it = c1306290jzM.d.iterator();
                    while (it.hasNext()) {
                        RecyclerView.ViewHolder next = it.next();
                        if (next.getAdapterPosition() == i && (next instanceof InterfaceC1304990jxG)) {
                            ((InterfaceC1304990jxG) next).p(albumInfo);
                        }
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoCollectEvent(C1305070jxO event) {
        int i;
        boolean z;
        List<Aweme> arrayList;
        List<Aweme> arrayList2;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null) {
            Iterator<Aweme> it = abstractC1304410jwK.Yk1().iterator();
            i = 0;
            while (it.hasNext()) {
                String aid2 = it.next().getAid();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        if (event.LIZIZ) {
            if (!z && aweme != null) {
                aweme.teenCollectStatus = 1;
                AbstractC1304410jwK abstractC1304410jwK2 = this.o;
                if (abstractC1304410jwK2 != null) {
                    arrayList2 = abstractC1304410jwK2.Yk1();
                } else {
                    arrayList2 = new ArrayList<>();
                }
                arrayList2.add(0, aweme);
                AbstractC1304410jwK abstractC1304410jwK3 = this.o;
                if (abstractC1304410jwK3 != null) {
                    abstractC1304410jwK3.bl1(new C1305130jxU<>(0, (List) arrayList2, (Integer) 0, 8));
                }
                IV(0);
                return;
            }
            return;
        }
        if (!z) {
            return;
        }
        if (aweme != null) {
            aweme.teenCollectStatus = 0;
        }
        AbstractC1304410jwK abstractC1304410jwK4 = this.o;
        if (abstractC1304410jwK4 != null) {
            arrayList = abstractC1304410jwK4.Yk1();
        } else {
            arrayList = new ArrayList<>();
        }
        arrayList.remove(i);
        AbstractC1304410jwK abstractC1304410jwK5 = this.o;
        if (abstractC1304410jwK5 != null) {
            abstractC1304410jwK5.bl1(new C1305130jxU<>(0, arrayList, Integer.valueOf(i), 8));
        }
        if (arrayList.isEmpty()) {
            IV(-1);
        } else {
            IV(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        vV(new ALambdaS912S0100000_28(this, 516));
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36ab, viewGroup, false);
    }
}
