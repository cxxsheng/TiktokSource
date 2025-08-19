package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC988070bi6;
import X.AbstractC992160boh;
import X.C507620Joj;
import X.C780320UcV;
import X.C787530Uo8;
import X.C794060Uyf;
import X.C988120biB;
import X.InterfaceC997190bwo;
import Y.AConsumerS106S0100000_19;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.FeedLiveCardAutoRefreshTagExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card.C2CardCoverBottomTagView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NearbyC2LiveCommentProductPresenter extends AbstractC992160boh {
    public C2CardCoverBottomTagView n;
    public Disposable o;
    public volatile boolean p;

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.AbstractC992160boh
    public final boolean LJIIZILJ() {
        return true;
    }

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
    }

    public final Room LJJI() {
        Aweme aweme;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null) {
            return null;
        }
        return AwemeUtilsKt.LIZ(aweme);
    }

    public final void LJJ() {
        if (!this.p) {
            return;
        }
        this.p = false;
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
    }

    public final void LJIJJ() {
        if (this.p) {
            return;
        }
        this.p = true;
        if (this.o == null) {
            this.o = Observable.interval(0L, ((C780320UcV) FeedLiveCardAutoRefreshTagExp.LIZIZ.getValue()).LIZIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS907S0100000_23(this, 223), 113), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(284), 113));
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.n = (C2CardCoverBottomTagView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv__res_0x7f0a170e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2LiveCommentProductPresenter(AbstractC988070bi6 viewHolder, InterfaceC997190bwo nearbyC2VideoContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        C787530Uo8 c787530Uo8LIZ = C794060Uyf.LIZ(fragment);
        if (c787530Uo8LIZ != null) {
            MutableLiveData<Pair<String, Boolean>> mutableLiveData = c787530Uo8LIZ.a;
            if (mutableLiveData != null) {
                mutableLiveData.observe(fragment, new C507620Joj(new ALambdaS903S0100000_19(this, 415)));
            }
            MutableLiveData<Pair<String, Boolean>> mutableLiveData2 = c787530Uo8LIZ.d;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe(fragment, new C507620Joj(new ALambdaS903S0100000_19(this, 416)));
            }
            MutableLiveData<Pair<String, Boolean>> mutableLiveData3 = c787530Uo8LIZ.e;
            if (mutableLiveData3 != null) {
                mutableLiveData3.observe(fragment, new C507620Joj(new ALambdaS903S0100000_19(this, 417)));
            }
            MutableLiveData<Pair<String, Boolean>> mutableLiveData4 = c787530Uo8LIZ.f;
            if (mutableLiveData4 != null) {
                mutableLiveData4.observe(fragment, new C507620Joj(new ALambdaS903S0100000_19(this, 418)));
            }
            MutableLiveData<Pair<String, Boolean>> mutableLiveData5 = c787530Uo8LIZ.b;
            if (mutableLiveData5 != null) {
                mutableLiveData5.observe(fragment, new C507620Joj(new ALambdaS903S0100000_19(this, 419)));
            }
            MutableLiveData<Pair<String, Boolean>> mutableLiveData6 = c787530Uo8LIZ.c;
            if (mutableLiveData6 != null) {
                mutableLiveData6.observe(fragment, new C507620Joj(new ALambdaS903S0100000_19(this, 420)));
            }
            MutableLiveData<Pair<String, Boolean>> mutableLiveData7 = c787530Uo8LIZ.g;
            if (mutableLiveData7 != null) {
                mutableLiveData7.observe(fragment, new C507620Joj(new ALambdaS903S0100000_19(this, 421)));
            }
            MutableLiveData<Pair<String, Boolean>> mutableLiveData8 = c787530Uo8LIZ.h;
            if (mutableLiveData8 != null) {
                mutableLiveData8.observe(fragment, new C507620Joj(new ALambdaS903S0100000_19(this, 422)));
            }
        }
    }
}
