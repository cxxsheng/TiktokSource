package com.ss.android.ugc.aweme.lvideo.theater.player;

import X.C10CC;
import X.InterfaceC525460KcP;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes45.dex */
public final class LVTPlayerViewModel extends ViewModel implements C10CC, InterfaceC525460KcP {
    public final MutableStateFlow<Boolean> a;
    public final MutableStateFlow<Boolean> b;
    public final MutableStateFlow<Pair<Integer, Boolean>> c;
    public final MutableStateFlow<Pair<String, Integer>> d;
    public final MutableLiveData<Boolean> e;
    public final QLiveData<Boolean> f;
    public boolean g;
    public final HashMap<String, Long> h;
    public final Keva i;

    @Override // X.C10CC
    public final MutableStateFlow bt() {
        return this.d;
    }

    @Override // X.InterfaceC525460KcP
    public final MutableStateFlow isMuted() {
        return this.a;
    }

    @Override // X.C10CC
    public final MutableStateFlow ko() {
        return this.c;
    }

    @Override // X.InterfaceC525460KcP
    public final void Zt0() {
        if (this.a.getValue().booleanValue()) {
            el1();
        } else {
            al1();
        }
    }

    public final void al1() {
        this.i.storeBoolean("key_is_muted", true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LVTPlayerViewModel$mute$1(this, null), 3, null);
    }

    public final void el1() {
        this.i.storeBoolean("key_is_muted", false);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LVTPlayerViewModel$unMute$1(this, null), 3, null);
        IMuteModeService.DefaultImpls.setGlobalMuteExternal$default(MuteModeService.LIZIZ, false, null, null, null, 14, null);
    }

    public LVTPlayerViewModel() {
        Boolean bool = Boolean.TRUE;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.a = MutableStateFlow;
        this.b = StateFlowKt.MutableStateFlow(bool);
        Boolean bool2 = Boolean.FALSE;
        this.c = StateFlowKt.MutableStateFlow(new Pair(0, bool2));
        this.d = StateFlowKt.MutableStateFlow(new Pair("", 0));
        this.e = new MutableLiveData<>(bool2);
        this.f = new QLiveData<>();
        this.h = new HashMap<>();
        Keva repo = Keva.getRepo("lvideo_theater");
        this.i = repo;
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        MutableStateFlow.setValue(Boolean.valueOf((muteModeService.LJII() && muteModeService.LIZIZ()) ? true : repo.getBoolean("key_is_muted", true)));
    }

    public final Long Zk1(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.h.get(id);
    }

    public final void dl1(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.h.remove(id);
    }

    public final void bl1(long j, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.h.put(id, Long.valueOf(j));
    }

    public final void Yk1(int i, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LVTPlayerViewModel$isPlayComplete$1(this, i, z, null), 3, null);
    }

    public final void cl1(int i, String boundKey) {
        Intrinsics.checkNotNullParameter(boundKey, "boundKey");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LVTPlayerViewModel$refreshFocus$1(this, boundKey, i, null), 3, null);
    }
}
