package com.ss.android.ugc.aweme.socialnotice.quick.uimodule.synccontact;

import X.C2241141Cgv;
import X.C2241271Ch8;
import X.C512380JwP;
import Y.AObjectS183S0100000_48;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes44.dex */
public final class NoticePageSyncContactPresenter extends BaseNoticePresenter<NoticePageSyncContactVM> {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
    }

    public NoticePageSyncContactPresenter() {
        super(NoticePageSyncContactVM.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 542));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 543));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 323));
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        String qualifiedName;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        BaseNoticeVM baseNoticeVM = (BaseNoticeVM) this.c.getValue();
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C2241271Ch8.class);
        AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 100);
        if (lifecycleOwner != null && (qualifiedName = orCreateKotlinClass.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = baseNoticeVM.Zk1();
            MutableLiveData<?> mutableLiveData = concurrentHashMapZk1.get(qualifiedName);
            if (mutableLiveData == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData = new MutableLiveData<>()))) != null) {
                mutableLiveData = mutableLiveDataPutIfAbsent;
            }
            mutableLiveData.observe(lifecycleOwner, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_48, 446)));
        }
    }
}
