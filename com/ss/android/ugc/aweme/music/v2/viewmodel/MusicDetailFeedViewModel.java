package com.ss.android.ugc.aweme.music.v2.viewmodel;

import X.AbstractC1023460cdB;
import X.AbstractC1336680kmN;
import X.C1332420kfV;
import X.C1334710kjC;
import X.C1336690kmO;
import X.C1336700kmP;
import X.C1336710kmQ;
import X.C1336720kmR;
import X.C1336730kmS;
import X.C1336760kmV;
import X.InterfaceC1335140kjt;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.utils.MusicPageReqUtils;
import com.ss.android.ugc.aweme.utils.StepMobType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;

/* loaded from: classes22.dex */
public final class MusicDetailFeedViewModel extends ViewModel {
    public MusicDetailFragmentData a;
    public final MutableLiveData<MusicAwemeList> c = new MutableLiveData<>(new MusicAwemeList());
    public final MutableLiveData<AbstractC1336680kmN> d = new MutableLiveData<>(C1336710kmQ.LIZ);
    public final MutableLiveData<Aweme> e = new MutableLiveData<>();
    public long f = -1;
    public final AnonymousClass1 b = new BaseListPresenter<C1336760kmV>() { // from class: com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailFeedViewModel.1
        @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onSuccess() {
            T t2 = this.mModel;
            if (t2 == 0) {
                return;
            }
            MusicDetailFeedViewModel.this.c.setValue(t2.getData());
            int listQueryType = ((AbstractC1023460cdB) this.mModel).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 4 && listQueryType != 6 && listQueryType != 8) {
                    return;
                }
                if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                    MusicDetailFeedViewModel.this.d.setValue(C1336700kmP.LIZ);
                    return;
                } else {
                    MusicDetailFeedViewModel.this.d.setValue(C1336730kmS.LIZ);
                    return;
                }
            }
            MusicDetailFeedViewModel.this.Yk1(new ALambdaS912S0100000_28(this, 285));
            if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                MusicDetailFeedViewModel.this.d.setValue(C1336730kmS.LIZ);
            } else if (((AbstractC1023460cdB) this.mModel).isHasMore()) {
                MusicDetailFeedViewModel.this.d.setValue(C1336700kmP.LIZ);
                MusicDetailFeedViewModel.this.Zk1(true);
            } else {
                MusicDetailFeedViewModel.this.d.setValue(C1336730kmS.LIZ);
            }
        }

        @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) {
            T t2 = this.mModel;
            if (t2 == 0) {
                return;
            }
            if (((AbstractC1023460cdB) t2).getListQueryType() == 1) {
                MusicDetailFeedViewModel.this.Yk1(new ALambdaS912S0100000_28(exc, 284));
            }
            MusicDetailFeedViewModel.this.d.setValue(new C1336690kmO(exc));
        }
    };

    public final void Yk1(Function1<? super C1334710kjC, Unit> function1) {
        Integer activityId;
        if (this.f <= 0) {
            return;
        }
        C1334710kjC c1334710kjC = new C1334710kjC();
        c1334710kjC.LJFF = SystemClock.elapsedRealtime() - this.f;
        function1.invoke(c1334710kjC);
        MusicDetailFragmentData musicDetailFragmentData = this.a;
        if (musicDetailFragmentData != null) {
            activityId = musicDetailFragmentData.getActivityId();
        } else {
            activityId = null;
        }
        InterfaceC1335140kjt interfaceC1335140kjtLIZIZ = C1332420kfV.LIZIZ(activityId);
        if (interfaceC1335140kjtLIZIZ != null) {
            interfaceC1335140kjtLIZIZ.LIZ(StepMobType.FEED, c1334710kjC);
        }
        this.f = -1L;
    }

    public final void Zk1(boolean z) {
        int i;
        MusicDetailFragmentData musicDetailFragmentData = this.a;
        if (musicDetailFragmentData == null) {
            onFailed(new Exception("page params is null"));
            return;
        }
        if (z) {
            i = 4;
        } else {
            this.f = SystemClock.elapsedRealtime();
            i = 1;
        }
        sendRequest(Integer.valueOf(i), MusicPageReqUtils.LIZIZ(musicDetailFragmentData));
        this.d.setValue(C1336720kmR.LIZ);
    }
}
