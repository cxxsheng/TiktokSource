package com.ss.android.ugc.aweme.socialnotice.quick.presenter;

import X.AnonymousClass1580;
import X.C10755042k;
import X.C1364950lVy;
import X.C159X;
import X.C2241141Cgv;
import X.C2241231Ch4;
import X.C2241271Ch8;
import X.C2241471ChS;
import X.C2241561Chb;
import X.C2241601Chf;
import X.C512380JwP;
import X.InterfaceC2241531ChY;
import X.InterfaceC2241581Chd;
import Y.AObjectS183S0100000_48;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeTagFilterVM;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.TagScrollGroup;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS144S0101000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class NoticeTagFilterPresenter extends BaseNoticePresenter<NoticeTagFilterVM> {
    public static final /* synthetic */ KProperty<Object>[] g;
    public TagScrollGroup c;
    public final Lazy d;
    public final C1364950lVy e;
    public final C2241471ChS f;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final boolean U() {
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NoticeTagFilterPresenter.class, "singleNoticeFragmentApi", "getSingleNoticeFragmentApi()Lcom/ss/android/ugc/aweme/socialnotice/quick/exposeapi/NoticeSingleFragmentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1ChS] */
    public NoticeTagFilterPresenter() {
        super(NoticeTagFilterVM.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 531));
        this.e = new C1364950lVy(this);
        this.f = new C2241601Chf() { // from class: X.1ChS
            @Override // X.C2241601Chf, X.InterfaceC2242101CiT
            public final void LJLIIL() {
                this.LIZ.T().fl1();
            }

            @Override // X.InterfaceC2242101CiT
            public final void d1() {
                this.LIZ.T().g = true;
            }
        };
    }

    public final void X() {
        TagScrollGroup tagScrollGroup;
        List<View> allChildView;
        C10755042k c10755042k;
        C159X c159x;
        boolean z;
        TagScrollGroup tagScrollGroup2 = this.c;
        if (tagScrollGroup2 != null && tagScrollGroup2.getVisibility() == 0 && (tagScrollGroup = this.c) != null && (allChildView = tagScrollGroup.getAllChildView()) != null) {
            for (View view : allChildView) {
                if ((view instanceof C10755042k) && (c159x = (c10755042k = (C10755042k) view).c) != null && c159x.LJFF != c159x.LIZIZ()) {
                    int i = c159x.LJFF;
                    DuxBadgeView duxBadgeView = c10755042k.b;
                    if (duxBadgeView != null) {
                        if (i > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ViewExtensionsKt.LJIIJJI(duxBadgeView, z);
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onColdLaunchPushClearUnreadEvent(AnonymousClass1580 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        X();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        X();
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        TagScrollGroup tagScrollGroup = (TagScrollGroup) getQuery().find(R.id.zxo).viewNullable();
        if (tagScrollGroup != null) {
            tagScrollGroup.setCanReverseSelect(false);
            tagScrollGroup.setAutoScrollToCenter(true);
            tagScrollGroup.setOnSelectListener(new InterfaceC2241581Chd() { // from class: com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeTagFilterPresenter$initView$1$1
                @Override // X.InterfaceC2241581Chd
                public final void LIZ(Set<Integer> set) {
                    int iIntValue;
                    Iterator it = ((HashSet) set).iterator();
                    if (it != null && it.hasNext()) {
                        Integer num = (Integer) ((HashSet) set).iterator().next();
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        NoticeTagFilterVM noticeTagFilterVMT = this.LIZ.T();
                        ALambdaS144S0101000_48 aLambdaS144S0101000_48 = new ALambdaS144S0101000_48(iIntValue, this.LIZ, 11);
                        noticeTagFilterVMT.getClass();
                        aLambdaS144S0101000_48.invoke(noticeTagFilterVMT.bl1());
                    }
                }
            });
        } else {
            tagScrollGroup = null;
        }
        this.c = tagScrollGroup;
        InterfaceC2241531ChY interfaceC2241531ChY = (InterfaceC2241531ChY) this.e.getValue(this, g[0]);
        if (interfaceC2241531ChY != null) {
            interfaceC2241531ChY.Gi1(this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        String qualifiedName;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        String qualifiedName2;
        MutableLiveData<?> mutableLiveDataPutIfAbsent2;
        String qualifiedName3;
        MutableLiveData<?> mutableLiveDataPutIfAbsent3;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        T().cl1(getQContext().lifecycleOwner(), new AObjectS183S0100000_48(this, 92));
        NoticeTagFilterVM noticeTagFilterVMT = T();
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C2241561Chb.class);
        AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 93);
        if (lifecycleOwner != null && (qualifiedName3 = orCreateKotlinClass.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = noticeTagFilterVMT.Zk1();
            MutableLiveData<?> mutableLiveData = concurrentHashMapZk1.get(qualifiedName3);
            if (mutableLiveData == null && (mutableLiveDataPutIfAbsent3 = concurrentHashMapZk1.putIfAbsent(qualifiedName3, (mutableLiveData = new MutableLiveData<>()))) != null) {
                mutableLiveData = mutableLiveDataPutIfAbsent3;
            }
            mutableLiveData.observe(lifecycleOwner, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_48, 437)));
        }
        BaseNoticeVM baseNoticeVM = (BaseNoticeVM) this.d.getValue();
        LifecycleOwner lifecycleOwner2 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(C2241271Ch8.class);
        AObjectS183S0100000_48 aObjectS183S0100000_482 = new AObjectS183S0100000_48(this, 94);
        if (lifecycleOwner2 != null && (qualifiedName2 = orCreateKotlinClass2.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk12 = baseNoticeVM.Zk1();
            MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk12.get(qualifiedName2);
            if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent2 = concurrentHashMapZk12.putIfAbsent(qualifiedName2, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                mutableLiveData2 = mutableLiveDataPutIfAbsent2;
            }
            mutableLiveData2.observe(lifecycleOwner2, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_482, 438)));
        }
        BaseNoticeVM baseNoticeVM2 = (BaseNoticeVM) this.d.getValue();
        LifecycleOwner lifecycleOwner3 = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(C2241231Ch4.class);
        AObjectS183S0100000_48 aObjectS183S0100000_483 = new AObjectS183S0100000_48(this, 95);
        if (lifecycleOwner3 != null && (qualifiedName = orCreateKotlinClass3.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk13 = baseNoticeVM2.Zk1();
            MutableLiveData<?> mutableLiveData3 = concurrentHashMapZk13.get(qualifiedName);
            if (mutableLiveData3 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk13.putIfAbsent(qualifiedName, (mutableLiveData3 = new MutableLiveData<>()))) != null) {
                mutableLiveData3 = mutableLiveDataPutIfAbsent;
            }
            mutableLiveData3.observe(lifecycleOwner3, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_483, 439)));
        }
    }
}
