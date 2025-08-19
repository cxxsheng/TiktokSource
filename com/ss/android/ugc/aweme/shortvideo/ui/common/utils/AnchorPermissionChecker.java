package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0R66;
import X.C0TFN;
import X.C1HPO;
import X.C1HPP;
import X.C501460Jen;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS167S0400000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AnchorPermissionChecker implements AnchorChecker {
    public static final Lazy<AnchorPermissionCheckApi> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(454));
    public final AppCompatActivity LIZ;
    public final PublishData LIZIZ;
    public final C0TFN LIZJ;
    public final MutableLiveData<AnchorChecker.CheckState> LIZLLL;
    public C1HPO LJ;
    public final C1HPP LJFF;

    @Override // com.ss.android.ugc.aweme.utils.AnchorChecker
    public final void cancelNowCheck() {
        C501460Jen.LIZ(new ALambdaS882S0100000_51(this, 324));
    }

    @Override // com.ss.android.ugc.aweme.utils.AnchorChecker
    public final AnchorTransData getCheckingAnchor() {
        C1HPO c1hpo = this.LJ;
        if (c1hpo != null) {
            return c1hpo.LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.utils.AnchorChecker
    public final boolean isCheckSuccess() {
        return this.LIZLLL.getValue() instanceof AnchorChecker.CheckState.Success;
    }

    @Override // com.ss.android.ugc.aweme.utils.AnchorChecker
    public final boolean isChecking() {
        return this.LIZLLL.getValue() instanceof AnchorChecker.CheckState.Checking;
    }

    public static String LIZLLL(AnchorTransData anchorTransData) {
        List<AnchorPublishStruct> anchorList;
        Object next;
        String title;
        if (anchorTransData.getBusinessType() == AnchorBusinessType.POI.getTYPE()) {
            return "位置";
        }
        IAnchorListManager iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ();
        if (iAnchorListManagerLJIIIIZZ != null && (anchorList = iAnchorListManagerLJIIIIZZ.getAnchorList()) != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorPublishStruct) next).getType() == anchorTransData.getBusinessType()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
            if (anchorPublishStruct != null && (title = anchorPublishStruct.getTitle()) != null) {
                return title;
            }
            return "此";
        }
        return "此";
    }

    @Override // com.ss.android.ugc.aweme.utils.AnchorChecker
    public final void LIZIZ(LifecycleOwner owner, Observer<AnchorChecker.CheckState> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.observe(owner, observer);
    }

    public final void LIZJ(AnchorChecker.CheckState checkState, AnchorChecker.OnCheckStateListener onCheckStateListener) {
        this.LIZLLL.setValue(checkState);
        if (onCheckStateListener != null) {
            onCheckStateListener.onChecked(checkState);
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.AnchorChecker
    public final void LIZ(AnchorTransData value, AnchorChecker.ExtraData extraData, AnchorChecker.OnCheckStateListener onCheckStateListener) {
        Intrinsics.checkNotNullParameter(value, "value");
        C501460Jen.LIZ(new ALambdaS167S0400000_51(this, value, onCheckStateListener, extraData, 17));
    }

    public AnchorPermissionChecker(AppCompatActivity activity, ObjectContainer diContainer, PublishData publishData, C0TFN c0tfn) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        this.LIZ = activity;
        this.LIZIZ = publishData;
        this.LIZJ = c0tfn;
        this.LIZLLL = new MutableLiveData<>();
        this.LJFF = new C1HPP();
        C0R66.LJIIIIZZ(diContainer, activity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1HPN
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.cancelNowCheck();
            }
        });
    }
}
