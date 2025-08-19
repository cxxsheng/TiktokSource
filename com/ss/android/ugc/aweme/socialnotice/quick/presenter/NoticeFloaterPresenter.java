package com.ss.android.ugc.aweme.socialnotice.quick.presenter;

import X.C03FS;
import X.C1364990lW2;
import X.C205135158o;
import X.C2241141Cgv;
import X.C2241271Ch8;
import X.C2241431ChO;
import X.C2241551Cha;
import X.C2241591Che;
import X.C2241671Chm;
import X.C2241711Chq;
import X.C2241721Chr;
import X.C2241761Chv;
import X.C2241771Chw;
import X.C2241781Chx;
import X.C280560AsN;
import X.C512380JwP;
import Y.AObjectS183S0100000_48;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes44.dex */
public final class NoticeFloaterPresenter extends BaseNoticePresenter<C2241671Chm> {
    public C2241781Chx c;
    public C2241761Chv d;
    public C2241771Chw e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter, com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        T().getClass();
    }

    public NoticeFloaterPresenter() {
        super(C2241671Chm.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 525));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 527));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 526));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        T().getClass();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.i_w_res_0x7f0a3fc8).viewNullable();
        if (viewGroup != null) {
            this.c = new C2241781Chx(viewGroup);
        }
        if (this.c != null) {
            if (C2241431ChO.LJII(this.b) || C2241431ChO.LJFF(this.b) || C2241431ChO.LJIIIIZZ(this.b)) {
                Lazy lazy = IMSecurityUtils.LIZ;
                LifecycleOwner owner = getQContext().lifecycleOwner();
                C205135158o c205135158o = new C205135158o(new ALambdaS925S0100000_41(this, 110));
                Intrinsics.checkNotNullParameter(owner, "owner");
                IMSecurityUtils.LIZIZ().LJIIIZ(owner, c205135158o);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        MutableLiveData mutableLiveDataYk1;
        String qualifiedName;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        String qualifiedName2;
        MutableLiveData<?> mutableLiveDataPutIfAbsent2;
        String qualifiedName3;
        MutableLiveData<?> mutableLiveDataPutIfAbsent3;
        String qualifiedName4;
        MutableLiveData<?> mutableLiveDataPutIfAbsent4;
        String qualifiedName5;
        MutableLiveData<?> mutableLiveDataPutIfAbsent5;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        C2241671Chm c2241671ChmT = T();
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C2241721Chr.class);
        AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 86);
        if (lifecycleOwner != null && (qualifiedName5 = orCreateKotlinClass.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = c2241671ChmT.Zk1();
            MutableLiveData<?> mutableLiveData = concurrentHashMapZk1.get(qualifiedName5);
            if (mutableLiveData == null && (mutableLiveDataPutIfAbsent5 = concurrentHashMapZk1.putIfAbsent(qualifiedName5, (mutableLiveData = new MutableLiveData<>()))) != null) {
                mutableLiveData = mutableLiveDataPutIfAbsent5;
            }
            mutableLiveData.observe(lifecycleOwner, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_48, 430)));
        }
        C2241671Chm c2241671ChmT2 = T();
        LifecycleOwner lifecycleOwner2 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(C2241711Chq.class);
        AObjectS183S0100000_48 aObjectS183S0100000_482 = new AObjectS183S0100000_48(this, 87);
        if (lifecycleOwner2 != null && (qualifiedName4 = orCreateKotlinClass2.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk12 = c2241671ChmT2.Zk1();
            MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk12.get(qualifiedName4);
            if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent4 = concurrentHashMapZk12.putIfAbsent(qualifiedName4, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                mutableLiveData2 = mutableLiveDataPutIfAbsent4;
            }
            mutableLiveData2.observe(lifecycleOwner2, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_482, 431)));
        }
        BaseNoticeVM baseNoticeVM = (BaseNoticeVM) this.f.getValue();
        LifecycleOwner lifecycleOwner3 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(C2241271Ch8.class);
        AObjectS183S0100000_48 aObjectS183S0100000_483 = new AObjectS183S0100000_48(this, 88);
        if (lifecycleOwner3 != null && (qualifiedName3 = orCreateKotlinClass3.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk13 = baseNoticeVM.Zk1();
            MutableLiveData<?> mutableLiveData3 = concurrentHashMapZk13.get(qualifiedName3);
            if (mutableLiveData3 == null && (mutableLiveDataPutIfAbsent3 = concurrentHashMapZk13.putIfAbsent(qualifiedName3, (mutableLiveData3 = new MutableLiveData<>()))) != null) {
                mutableLiveData3 = mutableLiveDataPutIfAbsent3;
            }
            mutableLiveData3.observe(lifecycleOwner3, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_483, 432)));
        }
        BaseNoticeVM baseNoticeVM2 = (BaseNoticeVM) this.f.getValue();
        LifecycleOwner lifecycleOwner4 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(C2241551Cha.class);
        AObjectS183S0100000_48 aObjectS183S0100000_484 = new AObjectS183S0100000_48(this, 89);
        if (lifecycleOwner4 != null && (qualifiedName2 = orCreateKotlinClass4.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk14 = baseNoticeVM2.Zk1();
            MutableLiveData<?> mutableLiveData4 = concurrentHashMapZk14.get(qualifiedName2);
            if (mutableLiveData4 == null && (mutableLiveDataPutIfAbsent2 = concurrentHashMapZk14.putIfAbsent(qualifiedName2, (mutableLiveData4 = new MutableLiveData<>()))) != null) {
                mutableLiveData4 = mutableLiveDataPutIfAbsent2;
            }
            mutableLiveData4.observe(lifecycleOwner4, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_484, 433)));
        }
        BaseNoticeVM baseNoticeVM3 = (BaseNoticeVM) this.f.getValue();
        LifecycleOwner lifecycleOwner5 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(C2241591Che.class);
        AObjectS183S0100000_48 aObjectS183S0100000_485 = new AObjectS183S0100000_48(this, 90);
        if (lifecycleOwner5 != null && (qualifiedName = orCreateKotlinClass5.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk15 = baseNoticeVM3.Zk1();
            MutableLiveData<?> mutableLiveData5 = concurrentHashMapZk15.get(qualifiedName);
            if (mutableLiveData5 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk15.putIfAbsent(qualifiedName, (mutableLiveData5 = new MutableLiveData<>()))) != null) {
                mutableLiveData5 = mutableLiveDataPutIfAbsent;
            }
            mutableLiveData5.observe(lifecycleOwner5, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_485, 434)));
        }
        BaseNoticeVM baseNoticeVM4 = (BaseNoticeVM) this.h.getValue();
        if (baseNoticeVM4 != null && (mutableLiveDataYk1 = baseNoticeVM4.Yk1(Reflection.getOrCreateKotlinClass(C1364990lW2.class))) != null) {
            C280560AsN.LIZ(mutableLiveDataYk1, new ALambdaS913S0100000_29(nContext, 564)).observe(getQContext().lifecycleOwner(), new C03FS(new ALambdaS932S0100000_48(this, 435)));
        }
    }
}
