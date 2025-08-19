package com.ss.android.ugc.aweme.o.comment.core.viewmodel;

import X.C1043940dAD;
import X.C1341520kuB;
import X.C1341530kuC;
import X.C1355820lHF;
import X.C14C6;
import X.C20289814Kn;
import X.C20289914Ko;
import X.InterfaceC20290314Ks;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes36.dex */
public final class CommentViewModel extends QViewModel {
    public int b;
    public Aweme f;
    public QModel g;
    public C14C6 h;
    public C1341530kuC a = C1341520kuB.LIZIZ(LoggerType.COMMENT);
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(777));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(706));
    public final C20289914Ko e = new C20289914Ko();
    public final MutableLiveData<C1355820lHF> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();
    public final C20289814Kn k = new InterfaceC20290314Ks() { // from class: X.14Kn
        @Override // X.InterfaceC20290314Ks
        public final void LIZ(String aid, AbstractC1355850lHI eventType) {
            long commentCount;
            AwemeStatistics statistics;
            AwemeStatistics statistics2;
            Long lValueOf;
            Aweme aweme;
            AwemeStatistics statistics3;
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Aweme aweme2 = this.LIZ.f;
            String aid2 = null;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid);
                if (awemeById != null && (statistics2 = awemeById.getStatistics()) != null && (lValueOf = Long.valueOf(statistics2.getCommentCount())) != null && (aweme = this.LIZ.f) != null && (statistics3 = aweme.getStatistics()) != null) {
                    statistics3.setCommentCount(lValueOf.longValue());
                }
                Aweme aweme3 = this.LIZ.f;
                if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
                    commentCount = statistics.getCommentCount();
                } else {
                    commentCount = 0;
                }
                this.LIZ.i.postValue(new C1355820lHF(aid, commentCount, eventType));
            }
        }
    };

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD c1043940dAD) {
        boolean z;
        boolean z2 = false;
        if (c1043940dAD != null && c1043940dAD.LIZJ == this.b) {
            if (c1043940dAD.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            if (!Intrinsics.areEqual(this.j.getValue(), Boolean.valueOf(z))) {
                MutableLiveData<Boolean> mutableLiveData = this.j;
                if (c1043940dAD.LIZ == 1) {
                    z2 = true;
                }
                mutableLiveData.setValue(Boolean.valueOf(z2));
            }
        }
    }
}
