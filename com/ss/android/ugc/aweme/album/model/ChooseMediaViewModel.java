package com.ss.android.ugc.aweme.album.model;

import X.AnonymousClass0985;
import X.C099G;
import X.C0QM5;
import X.C0QUG;
import X.C418110GKw;
import X.C526060KdN;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.model.OpenedChooseMediaPageState;
import com.ss.android.ugc.aweme.album.settings.AlbumOtherPerfOptimize;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS4S0112000_16;
import kotlin.jvm.internal.ALambdaS6S0111000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes9.dex */
public final class ChooseMediaViewModel extends BaseJediViewModel<ChooseMediaState> {
    public final ArrayList<MyMediaModel> a = new ArrayList<>();
    public final ArrayList<MyMediaModel> b = new ArrayList<>();
    public final ArrayList<MyMediaModel> c = new ArrayList<>();
    public final ArrayList<MyMediaModel> d = new ArrayList<>();
    public final ArrayList<MyMediaModel> e = new ArrayList<>();
    public final MutableSharedFlow<List<C099G>> f = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    public final MutableSharedFlow<AvAlbumTab> g = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    public final MutableSharedFlow<Unit> h = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    public final MutableSharedFlow<Unit> i = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    public final MutableSharedFlow<Integer> j = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    public final MutableLiveData<C526060KdN> k;
    public final MutableLiveData<C526060KdN> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C526060KdN> f8571m;
    public final MutableLiveData<C526060KdN> n;
    public final MutableLiveData<C526060KdN> o;
    public final MutableLiveData<C526060KdN> p;
    public final MutableLiveData<FirstFrameState> q;
    public final MutableLiveData<MediaListState> r;
    public final MutableSharedFlow<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableSharedFlow<Unit> f8572t;
    public final MutableLiveData<Unit> u;
    public final MutableLiveData<Unit> v;
    public int w;
    public AvAlbumModel x;
    public boolean y;

    public final void Gl1() {
        setState(AFLambdaS371S0000000_16.get$arr$(59));
    }

    public final void Ll1() {
        setState(AFLambdaS371S0000000_16.get$arr$(60));
    }

    public final void dl1() {
        setState(AFLambdaS371S0000000_16.get$arr$(53));
    }

    public final void fl1() {
        setState(AFLambdaS371S0000000_16.get$arr$(54));
    }

    public final void hl1() {
        setState(AFLambdaS371S0000000_16.get$arr$(55));
    }

    public final int jl1() {
        AvAlbumModel avAlbumModel = this.x;
        if (avAlbumModel != null) {
            return avAlbumModel.a;
        }
        return -1;
    }

    public final void ll1() {
        setState(AFLambdaS371S0000000_16.get$arr$(56));
    }

    public final void showDialog() {
        setState(AFLambdaS371S0000000_16.get$arr$(58));
    }

    public final void ql1() {
        MediaListState value = this.r.getValue();
        if (value == null) {
            value = new MediaListState(new ArrayList(), 0L);
        }
        value.getValue();
        this.r.postValue(value);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ChooseMediaState(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, UserPublishActiveness.INVALID_VALUE, null);
    }

    public final void resetState() {
        this.w = 0;
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        setState(AFLambdaS371S0000000_16.get$arr$(57));
        MutableLiveData<C526060KdN> mutableLiveData = this.k;
        C526060KdN c526060KdN = C0QM5.LIZ;
        mutableLiveData.setValue(c526060KdN);
        this.l.setValue(c526060KdN);
        this.f8571m.setValue(c526060KdN);
        this.n.setValue(c526060KdN);
        this.o.setValue(c526060KdN);
        this.p.setValue(c526060KdN);
        this.y = false;
        this.f.resetReplayCache();
        this.g.resetReplayCache();
        this.j.resetReplayCache();
        ToolsLogUtil.i(C418110GKw.LIZIZ, "resetFirstFrameLoaded = false");
        this.q.setValue(new FirstFrameState(false, false));
    }

    public ChooseMediaViewModel() {
        C526060KdN c526060KdN = C0QM5.LIZ;
        this.k = new MutableLiveData<>(c526060KdN);
        this.l = new MutableLiveData<>(c526060KdN);
        this.f8571m = new MutableLiveData<>(c526060KdN);
        this.n = new MutableLiveData<>(c526060KdN);
        this.o = new MutableLiveData<>(c526060KdN);
        this.p = new MutableLiveData<>(c526060KdN);
        this.q = new MutableLiveData<>(new FirstFrameState(false, false));
        this.r = new MutableLiveData<>(new MediaListState(new ArrayList(), 0L));
        this.s = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f8572t = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
    }

    public final void Al1(PermissionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setState(new ALambdaS900S0100000_16(state, 143));
    }

    public final void Cl1(List<MyMediaModel> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        setState(new ALambdaS900S0100000_16(mediaList, (List<String>) 144));
    }

    public final void El1(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        setState(new ALambdaS900S0100000_16(media, 145));
    }

    public final void Fl1(ArrayList<MyMediaModel> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        setState(new ALambdaS900S0100000_16((ArrayList) mediaList, (ArrayList<C0QUG>) 146));
    }

    public final void cl1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 8));
    }

    public final void el1(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        setState(new ALambdaS900S0100000_16(media, 131));
    }

    public final void gl1(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        setState(new ALambdaS900S0100000_16(media, 132));
    }

    public final void il1(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        setState(new ALambdaS900S0100000_16(media, 133));
    }

    public final void pl1(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        setState(new ALambdaS900S0100000_16(media, 137));
    }

    public final void rl1(OpenedChooseMediaPageState.InSceneAnimationEnd openedChooseMediaPageState) {
        Intrinsics.checkNotNullParameter(openedChooseMediaPageState, "openedChooseMediaPageState");
        setState(new ALambdaS900S0100000_16(openedChooseMediaPageState, 138));
    }

    public final void sl1(MyMediaModel myMediaModel) {
        setState(new ALambdaS900S0100000_16(myMediaModel, 139));
    }

    public final void tl1(MyMediaModel myMediaModel) {
        setState(new ALambdaS900S0100000_16(myMediaModel, 140));
    }

    public final void ul1(ArrayList<MyMediaModel> mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        setState(new ALambdaS900S0100000_16((ArrayList) mediaList, (ArrayList<C0QUG>) 141));
    }

    public final void xl1(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        setState(new ALambdaS900S0100000_16(media, 142));
    }

    public final void yl1(boolean z) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFirstFrameLoaded = true fromGuardian:");
        sb.append(z);
        ToolsLogUtil.i(c418110GKw, StringBuilderCache.release(sb));
        FirstFrameState value = this.q.getValue();
        if (value != null && value.getHasFirstFrameLoaded() && !z) {
            return;
        }
        this.q.postValue(new FirstFrameState(true, z));
    }

    public final void Hl1(MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        Iterator<MyMediaModel> it = this.d.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next().getId() == media.getId()) {
                if (i != -1) {
                    this.d.set(i, media);
                }
            } else {
                i++;
            }
        }
        this.k.setValue(new C526060KdN(this.d, true, "", null, 8));
        if (this.w == 1) {
            zl1(this.d, null);
        }
        setState(new ALambdaS900S0100000_16(media, 134));
    }

    public final void vl1(Integer num, Integer num2) {
        setState(new ALambdaS489S0200000_16(num, num2, 29));
    }

    public final void wl1(Integer num, Integer num2) {
        setState(new ALambdaS489S0200000_16(num, num2, 30));
    }

    public final void nl1(MyMediaModel media, LivePhotoMode newLivePhotoState) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(newLivePhotoState, "newLivePhotoState");
        media.getClass();
        media.y = newLivePhotoState;
        setState(new ALambdaS900S0100000_16(media, 136));
    }

    public final void ml1(LifecycleOwner lifecycleOwner, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(block, "block");
        if ((AlbumOtherPerfOptimize.LIZ() & 8) != 0) {
            this.q.observe(lifecycleOwner, new AnonymousClass0985(new ALambdaS900S0100000_16(block, (Function0<Unit>) 135)));
        } else {
            block.invoke();
        }
    }

    public final MyMediaModel kl1(int i, long j) {
        MyMediaModel next;
        MyMediaModel next2;
        MyMediaModel myMediaModel = null;
        if (i != 1) {
            if (i == 4) {
                Iterator<MyMediaModel> it = this.c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2.getId() == j) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                MyMediaModel myMediaModel2 = next2;
                if (myMediaModel2 != null) {
                    return myMediaModel2;
                }
            }
        } else {
            Iterator<MyMediaModel> it2 = this.b.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next.getId() == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            MyMediaModel myMediaModel3 = next;
            if (myMediaModel3 != null) {
                return myMediaModel3;
            }
        }
        Iterator<MyMediaModel> it3 = this.d.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            MyMediaModel next3 = it3.next();
            if (next3.getId() == j) {
                myMediaModel = next3;
                break;
            }
        }
        return myMediaModel;
    }

    public final void zl1(ArrayList<MyMediaModel> arrayList, Function0<Unit> function0) {
        System.currentTimeMillis();
        MediaListState value = this.r.getValue();
        if (value == null) {
            value = new MediaListState(new ArrayList(), 0L);
        }
        value.getMediaList().clear();
        Iterator<MyMediaModel> it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next().e = i;
            i++;
        }
        value.getMediaList().addAll(arrayList);
        this.r.setValue(new MediaListState(value.getMediaList(), value.getValue() + 1));
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void Jl1(int i, String str, boolean z) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = z;
        if (AlbumExtensionKt.LJIIZILJ(this.x)) {
            booleanRef.element = true;
        }
        setState(new ALambdaS18S1101000_16(str, booleanRef, i, 2));
    }

    public final void ol1(MyMediaModel media, int i, boolean z) {
        Intrinsics.checkNotNullParameter(media, "media");
        media.d = Boolean.valueOf(z);
        setState(new ALambdaS6S0111000_16(media, i, z, 0));
    }

    public final void Il1(String folderKey, boolean z, ArrayList mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(folderKey, "folderKey");
        this.n.setValue(new C526060KdN(mediaList, z, folderKey, null, 8));
        this.a.clear();
        this.a.addAll(mediaList);
        if (this.w == 4) {
            zl1(this.a, null);
        }
    }

    public final void Kl1(String folderKey, boolean z, ArrayList mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(folderKey, "folderKey");
        this.o.setValue(new C526060KdN(mediaList, z, folderKey, null, 8));
        this.e.clear();
        this.e.addAll(mediaList);
        if (this.w == 5) {
            zl1(this.e, null);
        }
    }

    public final void Bl1(int i, int i2, ArrayList<CutSameVideoImageExtraData> arrayList, boolean z) {
        setState(new ALambdaS4S0112000_16(i, i2, (int) arrayList, (ArrayList<CutSameVideoImageExtraData>) z, false));
    }

    public final void Dl1(final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        setState(new Function1<ChooseMediaState, ChooseMediaState>() { // from class: com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel$showOrHideSmartVideoBtn$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ChooseMediaState invoke(ChooseMediaState chooseMediaState) {
                ChooseMediaState setState = chooseMediaState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.selectMediaState, setState.unSelectMediaState, setState.previewMediaState, setState.changeLivePhotoState, setState.changeSlotLivePhotoState, setState.openedChooseMediaPage, setState.photoMediaList, setState.videoMediaList, setState.allMediaList, setState.previewNextBtnState, setState.previewNextBtnClickState, setState.previewNextBtnMediaState, setState.previewDockerState, setState.previewDockerInitMediaList, setState.previewDockerAddMediaState, setState.previewDockerDelMediaState, setState.previewDockerSwapState, setState.previewSwapState, setState.getPreviewSmartBtnState().copy(z, z2, z3, z4), setState.previewSmartBtnClickState, setState.mixVideoSelectState, setState.previewSmartBtnMediaState, setState.permissionState, setState.firstFrameState, setState.showDialogState, setState.previewNoteBtnMediaState, setState.previewNoteBtnClickState, setState.unSelectMultipleMediaState, setState.previewDockerDelMultipleMediaState, setState.editMediaModelState, setState.originPicState);
            }
        });
    }
}
