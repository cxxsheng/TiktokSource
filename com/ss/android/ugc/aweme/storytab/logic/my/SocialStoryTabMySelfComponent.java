package com.ss.android.ugc.aweme.storytab.logic.my;

import X.AnonymousClass1164;
import X.C03WC;
import X.C1176904cG;
import X.C19382810lb;
import X.C1D0T;
import X.C1D0X;
import X.C2253121D0p;
import X.C2253271D1e;
import X.InterfaceC2252991D0c;
import X.InterfaceC2253101D0n;
import Y.AConsumerS135S0100000_48;
import Y.AObserverS274S0100000_48;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.tab.framework.api.SocialTabVisibleState;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.storytab.listdata.StoryTabSocialTabRepo;
import com.ss.android.ugc.aweme.storytab.logic.SocialStoryTabComponent;
import com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager;
import com.ss.android.ugc.aweme.storytab.ui.my.MyStoryTabHeaderView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes44.dex */
public final class SocialStoryTabMySelfComponent extends SocialStoryTabComponent {
    public final C2253121D0p d;
    public final C19382810lb e;
    public boolean f;
    public Job g;

    @Override // X.InterfaceC2253001D0d
    public final InterfaceC2253101D0n LJLLJ() {
        return this.e;
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDetach() {
        super.onDetach();
        C2253271D1e.LJ((String) this.c.getValue(), "onDetach");
    }

    public final void LLFZ() {
        SocialTabVisibleState socialTabVisibleStateLIZJ;
        if (!AnonymousClass1164.LIZIZ.LJIJJ()) {
            return;
        }
        boolean z = !this.d.LJ.isAdded();
        Object objInvoke = this.d.LJI.invoke(C1D0X.class);
        if (!(objInvoke instanceof C1D0X)) {
            objInvoke = null;
        }
        C1D0X c1d0x = (C1D0X) objInvoke;
        boolean z2 = false;
        if (c1d0x != null && (socialTabVisibleStateLIZJ = c1d0x.LIZJ()) != null && socialTabVisibleStateLIZJ.LIZ) {
            z2 = true;
        }
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new SocialStoryTabMySelfComponent$showSettingsBubble$1(z, z2, this, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.10lb] */
    public SocialStoryTabMySelfComponent(C2253121D0p socialTabContext) {
        super(socialTabContext);
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.d = socialTabContext;
        this.e = new InterfaceC2253101D0n() { // from class: X.10lb
            public MyStoryTabHeaderView LIZ;

            @Override // X.InterfaceC2253101D0n
            public final int LJIIL() {
                return 0;
            }

            @Override // X.InterfaceC2253101D0n
            public final int LJJZ() {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + HomepageCommonService.LJII().LIZIZ();
            }

            @Override // X.InterfaceC2253101D0n
            public final View LJJZZIII(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                MyStoryTabHeaderView myStoryTabHeaderView = this.LIZ;
                if (myStoryTabHeaderView != null) {
                    return myStoryTabHeaderView;
                }
                MyStoryTabHeaderView myStoryTabHeaderView2 = new MyStoryTabHeaderView(context);
                this.LIZ = myStoryTabHeaderView2;
                return myStoryTabHeaderView2;
            }

            @Override // X.InterfaceC2253101D0n
            public final String LJJZZI(boolean z, boolean z2, boolean z3) {
                if (z3) {
                    return BrandService.INSTANCE.getString("暂时还没有{social_brand}");
                }
                String strLIZ = C2253271D1e.LIZIZ().LIZ();
                if (strLIZ != null) {
                    return strLIZ;
                }
                return "";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.storytab.logic.SocialStoryTabComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        IMomentPublishManager iMomentPublishManager;
        Observable<IPublishStateChangeEvent> observableObservePublishSuccess;
        Disposable disposableSubscribe;
        InterfaceC2252991D0c interfaceC2252991D0cLLJI;
        MutableLiveData mutableLiveDataBi;
        super.onViewCreated(view, bundle);
        EventBusWrapper.safeRegisterOnCreate(this, this.d.LIZLLL);
        if (view == null) {
            return;
        }
        LLFZ();
        Object objInvoke = this.d.LJI.invoke(C1D0T.class);
        InterfaceC2252991D0c interfaceC2252991D0cLLJI2 = null;
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        Object objInvoke2 = this.d.LJI.invoke(C1D0X.class);
        if (!(objInvoke2 instanceof C1D0X)) {
            objInvoke2 = null;
        }
        C1D0X c1d0x = (C1D0X) objInvoke2;
        if (c1d0t != null && (interfaceC2252991D0cLLJI = c1d0t.LLJI()) != null && (mutableLiveDataBi = interfaceC2252991D0cLLJI.bi()) != null) {
            mutableLiveDataBi.observe(this.d.LIZLLL, new C1176904cG(new ALambdaS932S0100000_48(this, 462)));
        }
        if (c1d0t != null) {
            interfaceC2252991D0cLLJI2 = c1d0t.LLJI();
        }
        Intrinsics.checkNotNull(interfaceC2252991D0cLLJI2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.storytab.listdata.StoryTabSocialTabRepo");
        MyStoryTabPostOperate myStoryTabPostOperate = new MyStoryTabPostOperate(((StoryTabSocialTabRepo) interfaceC2252991D0cLLJI2).LIZ);
        myStoryTabPostOperate.LIZIZ = new ALambdaS879S0100000_48(c1d0t, 568);
        LifecycleOwner lifecycleOwner = this.d.LIZLLL;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        EventBusWrapper.safeRegisterOnCreate(myStoryTabPostOperate, lifecycleOwner);
        if (StoryTabPublishManager.LIZJ()) {
            Disposable disposableSubscribe2 = StoryTabPublishManager.LIZIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(myStoryTabPostOperate, 460), 100));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            C03WC.LIZIZ(disposableSubscribe2, lifecycleOwner);
        }
        if (MomentService.INSTANCE.LJFF() && (iMomentPublishManager = (IMomentPublishManager) myStoryTabPostOperate.LIZJ.getValue()) != null && (observableObservePublishSuccess = iMomentPublishManager.observePublishSuccess()) != null && (disposableSubscribe = observableObservePublishSuccess.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(myStoryTabPostOperate, 461), 100), new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(164), 100))) != null) {
            C03WC.LIZIZ(disposableSubscribe, lifecycleOwner);
        }
        if (c1d0x != null) {
            c1d0x.LJJIJLIJ(this.d.LIZLLL, new AObserverS274S0100000_48(this, 31));
        }
    }
}
