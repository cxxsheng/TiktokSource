package com.bytedance.android.livesdk.vscore_impl.paidlive;

import X.C07NN;
import X.C07PC;
import X.C07PE;
import X.C07PH;
import X.C07PJ;
import X.C07PK;
import X.C07PP;
import X.C07U5;
import X.C07VH;
import X.C1634230sWI;
import X.C183P;
import X.C1876307Gk;
import X.C1876507Gm;
import X.C1910007Tj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1530005s7;
import X.InterfaceC1819206xf;
import X.InterfaceC1912107Ue;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayPresenter;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.widget.replay.PaidReplayPlayerTipServiceWidget;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.replay.PaidReplayCallback;
import com.bytedance.android.livesdkapi.replay.paid.ReplayUpdatePaidData;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPaidManagerService implements InterfaceC1819206xf, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1819206xf
    public final C1876307Gk LJIIJ() {
        return new C1876307Gk();
    }

    @Override // X.InterfaceC1819206xf
    public final PaidReplayPlayerTipServiceWidget LJIILJJIL() {
        return new PaidReplayPlayerTipServiceWidget();
    }

    @Override // X.InterfaceC1819206xf
    public final MutableLiveData<ReplayUpdatePaidData> LJIIIIZZ(DataCenter dataCenter) {
        C1876507Gm c1876507GmLg = C07NN.LIZLLL(dataCenter).lg();
        if (c1876507GmLg != null) {
            return c1876507GmLg.b;
        }
        return null;
    }

    @Override // X.InterfaceC1819206xf
    public final boolean LJIJI(DataCenter dataCenter) {
        return C07NN.LIZLLL(dataCenter).ug();
    }

    @Override // X.InterfaceC1819206xf
    public final String LJII(DataCenter dataCenter) {
        if (C07PE.LIZ.getValue().booleanValue()) {
            return C07NN.LIZLLL(dataCenter).xg(PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY);
        }
        return null;
    }

    @Override // X.InterfaceC1819206xf
    public final PaidSceneEnum LJFF(Episode episode) {
        IMainEpisode iMainEpisode;
        if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null) {
            if (iMainEpisode.isPaidCameraReplay()) {
                return PaidSceneEnum.PAID_REPLAY_CAMERA;
            }
            if (iMainEpisode.isPrivilegeCameraReplay()) {
                return PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA;
            }
        }
        return PaidSceneEnum.PAID_REPLAY_ROOM;
    }

    @Override // X.InterfaceC1819206xf
    public final void LIZIZ(InterfaceC1530005s7 interfaceC1530005s7, PaidSceneViewEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!(interfaceC1530005s7 instanceof IPaidScope)) {
            return;
        }
        C07PC.LJIIIZ((IPaidScope) interfaceC1530005s7, entry);
    }

    @Override // X.InterfaceC1819206xf
    public final void LIZJ(DataCenter dataCenter, Function0 onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C07NN.LIZLLL(dataCenter).vg(onSuccess);
    }

    @Override // X.InterfaceC1819206xf
    public final Map<String, String> LJIIJJI(DataCenter dataCenter, PaidSceneEnum sceneEnum) {
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        return C07NN.LIZLLL(dataCenter).Ng(sceneEnum);
    }

    @Override // X.InterfaceC1819206xf
    public final void LJJIIJZLJL(long j, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        C07NN.LIZ(j, null).LIZIZ(null, enterExtra);
    }

    @Override // X.InterfaceC1819206xf
    public final void LJIJJ(InterfaceC1530005s7 interfaceC1530005s7, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(interfaceC1530005s7 instanceof IPaidScope)) {
            return;
        }
        C07NN.LIZIZ((IPaidScope) interfaceC1530005s7).LLIFFJFJJ(action);
    }

    @Override // X.InterfaceC1819206xf
    public final Map<String, String> LJJ(DataCenter dataCenter, Episode episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        return C07NN.LIZLLL(dataCenter).Ng(LJFF(episode));
    }

    @Override // X.InterfaceC1819206xf
    public final C07PJ LJIIZILJ(ViewGroup viewGroup, Episode episode) {
        IMainEpisode iMainEpisode;
        Intrinsics.checkNotNullParameter(episode, "episode");
        if (!C07PE.LIZ.getValue().booleanValue() && ((iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) == null || iMainEpisode.subscribeReplayInfo() == null)) {
            return null;
        }
        C07PJ c07pj = new C07PJ(episode);
        c07pj.b = viewGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayerContainer view=");
        sb.append(viewGroup);
        c07pj.Jg(StringBuilderCache.release(sb));
        return c07pj;
    }

    @Override // X.InterfaceC1819206xf
    public final boolean LJIJ(DataCenter dataCenter, PaidInteractEntry entry) {
        Episode episodeLIZ;
        IMainEpisode iMainEpisode;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!C07PE.LIZ.getValue().booleanValue() && (dataCenter == null || (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) == null || (iMainEpisode = (IMainEpisode) episodeLIZ.castToOrNull(IMainEpisode.class)) == null || iMainEpisode.subscribeReplayInfo() == null)) {
            return true;
        }
        return C07NN.LIZLLL(dataCenter).hg(entry);
    }

    @Override // X.InterfaceC1819206xf
    public final boolean LJJII(DataCenter dataCenter, Boolean bool) {
        Episode episodeLIZ;
        IMainEpisode iMainEpisode;
        if (!C07PE.LIZ.getValue().booleanValue() && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (dataCenter != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && (iMainEpisode = (IMainEpisode) episodeLIZ.castToOrNull(IMainEpisode.class)) != null && iMainEpisode.subscribeReplayInfo() != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1819206xf
    public final boolean LJJIIJ(DataCenter dataCenter, PaidSceneEnum sceneEnum) {
        InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtAl1;
        PaidSceneState value;
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        C07U5 c07u5Rg = C07NN.LIZLLL(dataCenter).rg(sceneEnum);
        if (c07u5Rg != null && (interfaceC1162204ZtAl1 = c07u5Rg.al1()) != null && (value = interfaceC1162204ZtAl1.getValue()) != null) {
            return value.isTempWatching();
        }
        return false;
    }

    @Override // X.InterfaceC1819206xf
    public final void LIZLLL(long j, int i, PaidSceneViewEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        C07PC.LJIIIIZZ(j, i, entry);
    }

    @Override // X.InterfaceC1819206xf
    public final boolean LJIIIZ(DataCenter dataCenter, PaidSceneEnum scene, List<? extends PaidSceneEnum> list) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C07NN.LIZLLL(dataCenter).Dg(scene, list);
    }

    @Override // X.InterfaceC1819206xf
    public final boolean LJIILL(long j, int i, PaidSceneViewEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return C07PC.LIZLLL(j, i, entry);
    }

    @Override // X.InterfaceC1819206xf
    public final void LJIILIIL(IPaidScope scope, PaidSceneViewEntry scene, boolean z) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C07NN.LIZIZ(scope).LIZLLL(scene, z);
    }

    @Override // X.InterfaceC1819206xf
    public final void LJIILLIIL(DataCenter dataCenter, LifecycleOwner lifecycleOwner, PaidReplayCallback callback) {
        Observable<Pair<PaidSceneEnum, PaidSceneState>> observablePc;
        Observable<Pair<PaidSceneEnum, PaidSceneState>> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C07PH c07phRg = C07NN.LIZLLL(dataCenter).Rg();
        if (c07phRg != null && (observablePc = c07phRg.Pc()) != null && (observableObserveOn = observablePc.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(lifecycleOwner))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, 903), 590));
        }
    }

    @Override // X.InterfaceC1819206xf
    public final void LJJIFFI(DataCenter dataCenter, PaidSceneEnum sceneEnum, Map extraMap, Episode episode) {
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        C07NN.LIZLLL(dataCenter).yg(sceneEnum, extraMap, false, episode);
    }

    @Override // X.InterfaceC1819206xf
    public final void LJJI(InterfaceC1530005s7 interfaceC1530005s7, ViewGroup viewGroup, PaidReplayPresenter paidReplayPresenter, Map map) {
        if (!(interfaceC1530005s7 instanceof IPaidScope)) {
            return;
        }
        ScopeManager.LIZ.getClass();
        C07PK c07pk = (C07PK) ScopeManager.LJFF(interfaceC1530005s7, C07PK.class);
        if (c07pk != null) {
            c07pk.f = viewGroup;
            C07NN.LIZIZ((IPaidScope) interfaceC1530005s7).Lg(InterfaceC1912107Ue.class, c07pk);
        }
        IPaidScope iPaidScope = (IPaidScope) interfaceC1530005s7;
        C07NN.LIZIZ(iPaidScope).zg(false);
        C1910007Tj c1910007Tj = (C1910007Tj) ScopeManager.LJFF(interfaceC1530005s7, C1910007Tj.class);
        if (c1910007Tj != null) {
            c1910007Tj.LIZIZ(paidReplayPresenter);
        }
        C07NN.LIZIZ(iPaidScope).Ig(map);
    }

    @Override // X.InterfaceC1819206xf
    public final void LJIL(long j, String userId, boolean z, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C07NN.LIZ(j, null).Cg(null, error);
    }

    @Override // X.InterfaceC1819206xf
    public final IPaidScope LIZ(long j, int i, final FragmentActivity activity, final LifecycleOwner fragmentLifecycle, final DataCenter dataCenter, final VideoContext videoContext, final Function0 episode, final ReplayPaidInfo replayPaidInfo, final Function0 showResolutionChangeAnim, PaidSceneViewEntry entry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentLifecycle, "fragmentLifecycle");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(showResolutionChangeAnim, "showResolutionChangeAnim");
        Intrinsics.checkNotNullParameter(entry, "entry");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create: id:");
        sb.append(j);
        sb.append(", fragmentHash:");
        sb.append(i);
        sb.append(", entry:");
        sb.append(entry.name());
        ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j);
        sb2.append('_');
        sb2.append(i);
        String strRelease = StringBuilderCache.release(sb2);
        if (entry.isInRoom() || entry.isAnchor()) {
            LinkedHashMap<String, IPaidScope> linkedHashMap = C07PC.LIZ;
            if (linkedHashMap.containsKey(strRelease)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("create[in_room]: id:");
                sb3.append(strRelease);
                sb3.append(", duplicated");
                ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb3));
                return linkedHashMap.get(strRelease);
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(j);
        sb4.append('_');
        sb4.append(entry);
        String strRelease2 = StringBuilderCache.release(sb4);
        if (entry.isPreview()) {
            Map<String, IPaidScope> map = C07PC.LIZIZ;
            if (map.containsKey(strRelease2)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("create[preview]: id:");
                sb5.append(strRelease2);
                sb5.append(", duplicated");
                ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb5));
                return (IPaidScope) ((LinkedHashMap) map).get(strRelease2);
            }
        }
        ScopeManager.LIZ.getClass();
        IPaidScope.__ScopeImpl __scopeimpl = new IPaidScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setFragmentHashCode(i);
        __scopeimpl.setId(j);
        __scopeimpl.setPaidSceneViewEntry(entry);
        __scopeimpl.setPaidScopeDataProvider(new C07PP(fragmentLifecycle, activity, dataCenter, videoContext, episode, replayPaidInfo, showResolutionChangeAnim) { // from class: com.bytedance.android.livesdk.vscore_api.paidlive.scope.PaidScopeUtil$createReplayFragmentScope$scope$1$1
            public final LifecycleOwner LIZJ;
            public final FragmentActivity LIZLLL;
            public final DataCenter LJ;
            public final Pair<C1876507Gm, Disposable> LJFF = C183P.LIZ(PaidScopeUtil$createReplayFragmentScope$scope$1$1$scopeDataContext$1.INSTANCE);
            public final VideoContext LJI;
            public final Function0<Episode> LJII;
            public final ReplayPaidInfo LJIIIIZZ;
            public final Function0<Unit> LJIIIZ;

            @Override // X.C07PT
            public final LifecycleOwner LIZ() {
                return this.LIZJ;
            }

            @Override // X.C07PT
            public final Pair<C1876507Gm, Disposable> LIZIZ() {
                return this.LJFF;
            }

            @Override // X.C07PT
            public final Function0<Unit> LIZJ() {
                return this.LJIIIZ;
            }

            @Override // X.C07PT
            public final FragmentActivity getActivityContext() {
                return this.LIZLLL;
            }

            @Override // X.C07PT
            public final DataCenter getDataCenter() {
                return this.LJ;
            }

            @Override // X.C07PT
            public final Function0<Episode> getEpisode() {
                return this.LJII;
            }

            @Override // X.C07PT
            public final ReplayPaidInfo getReplayPaidInfo() {
                return this.LJIIIIZZ;
            }

            @Override // X.C07PT
            public final VideoContext getVideoContext() {
                return this.LJI;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZJ = fragmentLifecycle;
                this.LIZLLL = activity;
                this.LJ = dataCenter;
                this.LJI = videoContext;
                this.LJII = episode;
                this.LJIIIIZZ = replayPaidInfo;
                this.LJIIIZ = showResolutionChangeAnim;
            }
        });
        __scopeimpl.__buildScope();
        if (entry.isPreview()) {
            C07PC.LIZIZ.put(strRelease2, __scopeimpl);
            return __scopeimpl;
        }
        C07PC.LIZ.put(strRelease, __scopeimpl);
        return __scopeimpl;
    }
}
