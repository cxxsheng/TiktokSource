package com.ss.android.ugc.aweme.mate.feedcard.vm;

import X.C03WC;
import X.C19326610cX;
import X.C19326710cY;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;

/* loaded from: classes33.dex */
public final class MateObdFeedAddMateCardVM extends ViewModel {
    public Disposable a;
    public final Lazy b;
    public final List<User> c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RequestState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestState[] $VALUES;
        public static final RequestState Fail;
        public static final RequestState Loading;
        public static final RequestState Success;

        public static EnumEntries<RequestState> getEntries() {
            return $ENTRIES;
        }

        public static RequestState[] values() {
            return (RequestState[]) $VALUES.clone();
        }

        static {
            RequestState requestState = new RequestState("Loading", 0);
            Loading = requestState;
            RequestState requestState2 = new RequestState("Success", 1);
            Success = requestState2;
            RequestState requestState3 = new RequestState("Fail", 2);
            Fail = requestState3;
            RequestState[] requestStateArr = {requestState, requestState2, requestState3};
            $VALUES = requestStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestStateArr);
        }

        public static RequestState valueOf(String str) {
            return (RequestState) Enum.valueOf(RequestState.class, str);
        }

        public RequestState(String str, int i) {
        }
    }

    public MateObdFeedAddMateCardVM() {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10mv
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "MateObdAddUserCardProvider";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 3 && i != 5) {
                    return;
                }
                this.a.getClass();
                Disposable disposable = this.a.a;
                if (disposable != null) {
                    disposable.dispose();
                }
                ((ArrayList) this.a.c).clear();
            }
        });
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(427));
        this.c = new ArrayList();
    }

    public final void Yk1(LifecycleOwner lifecycleOwner) {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        ((LiveData) this.b.getValue()).setValue(RequestState.Loading);
        RecommendRequestApiImpl recommendRequestApiImplLIZIZ = RelationService.INSTANCE.recommendService().LIZIZ();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZIZ = 54;
        Disposable disposableSubscribe = recommendRequestApiImplLIZIZ.LIZ(new C19326710cY(c19326610cX), 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 569), 103), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 570), 103));
        this.a = disposableSubscribe;
        if (lifecycleOwner != null && disposableSubscribe != null) {
            C03WC.LIZIZ(disposableSubscribe, lifecycleOwner);
        }
    }
}
