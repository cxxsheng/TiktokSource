package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1402430mUQ;
import X.C1402880mV9;
import X.C1404910mYQ;
import X.C1405120mYl;
import X.C851903Ek;
import X.C982903m4;
import X.InterfaceC1400690mRc;
import X.InterfaceC1404360mXX;
import X.InterfaceC1404920mYR;
import X.InterfaceC1659530tB6;
import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentBottomSnackBarComponent extends MomentBaseFeedComponent implements InterfaceC1404920mYR {
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentBottomSnackBarComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        ((C1404910mYQ) this.o.getValue()).LIZ();
    }

    public final void LJLIL() {
        C982903m4<C1402430mUQ> c982903m4Dm;
        C1402430mUQ value = null;
        if (!LJIILJJIL().LIZIZ().LIZ(this.n)) {
            ((C1404910mYQ) this.o.getValue()).LIZIZ(null);
            return;
        }
        C1404910mYQ c1404910mYQ = (C1404910mYQ) this.o.getValue();
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI != null && (c982903m4Dm = c1402880mV9LJJLI.dm()) != null) {
            value = c982903m4Dm.getValue();
        }
        c1404910mYQ.LIZIZ(value);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJLIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentBottomSnackBarComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 168));
    }

    @Override // X.InterfaceC1404920mYR
    public final void LJJIJL(C1402430mUQ momentModel) {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        InterfaceC1404360mXX momentComponentService;
        Intrinsics.checkNotNullParameter(momentModel, "momentModel");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) != null) {
            momentComponentService.LIZ();
            MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
            IMomentPublishModel iMomentPublishModel = momentModel.LIZJ;
            if (iMomentPublishModel == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("publish draft permission = ");
            sb.append(iMomentPublishModel.getPermissionType());
            sb.append(", after permission = ");
            C1405120mYl c1405120mYl = C1405120mYl.LIZIZ;
            sb.append(c1405120mYl.LIZJ());
            ALog.i("MomentBottomSnackBarComponent", StringBuilderCache.release(sb));
            if (c1405120mYl.LIZIZ().contains(Integer.valueOf(iMomentPublishModel.getPermissionType()))) {
                iMomentPublishModel.setPermission(c1405120mYl.LIZJ());
            }
            momentPublishManager.commitRetryTask(getContext(), iMomentPublishModel);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        InterfaceC1404360mXX momentComponentService;
        C982903m4<InterfaceC1400690mRc> c982903m4Ek0;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJIILIIL().d41().observe(lifecycleOwner, new C851903Ek(new ALambdaS913S0100000_29(this, 138)));
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI != null && (c982903m4Ek0 = c1402880mV9LJJLI.Ek0()) != null) {
            c982903m4Ek0.observe(lifecycleOwner, new C851903Ek(new ALambdaS913S0100000_29(this, 139)));
        }
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) != null) {
            momentComponentService.LIZ();
            MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
            PublishSubject publishSubject = MomentPublishManager.LJFF;
            final AFLambdaS387S0000000_29 aFLambdaS387S0000000_29 = AFLambdaS387S0000000_29.get$arr$(48);
            Disposable disposableSubscribe = publishSubject.filter(new Predicate(aFLambdaS387S0000000_29) { // from class: X.0mY8
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS387S0000000_29, "function");
                    this.a = aFLambdaS387S0000000_29;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 137), 36), new AConsumerS116S0100000_29((Function1) AFLambdaS365S0000000_12.get$arr$(194), 36));
            if (disposableSubscribe != null) {
                this.k.add(disposableSubscribe);
            }
        }
    }
}
