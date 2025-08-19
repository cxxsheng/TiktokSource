package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import X.C372700Ecb;
import X.C391070FEw;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import kotlin.Pair;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes54.dex */
public final class NewMusicDiscoveryVM extends ViewModel {
    public final NewMusicDiscoveryRepo a;
    public final Flow<Pair<C391070FEw, NewMusicDiscoveryRepo.LoadStatus>> b;
    public MusicBuzModel c;
    public ChooseMusicDataModel.CurMusicFrom d;
    public MusicBuzModel e;
    public MusicBuzModel f;
    public ChooseMusicRequest g;

    public NewMusicDiscoveryVM() {
        NewMusicDiscoveryRepo newMusicDiscoveryRepo = new NewMusicDiscoveryRepo();
        this.a = newMusicDiscoveryRepo;
        this.b = (Flow) newMusicDiscoveryRepo.LJ.getValue();
        this.d = ChooseMusicDataModel.CurMusicFrom.Unknown;
    }

    public final void Yk1() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), new C372700Ecb(CoroutineExceptionHandler.Key), null, new NewMusicDiscoveryVM$fetchDiscoveryDataList$2(this, null), 2, null);
    }
}
