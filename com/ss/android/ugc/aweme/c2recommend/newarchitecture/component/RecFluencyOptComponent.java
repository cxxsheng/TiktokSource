package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.C1B8J;
import X.C1BHU;
import X.C1BIP;
import X.C1BIY;
import X.C1BN0;
import X.C383250Etc;
import X.C625102Pe;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.exp.C2RecSyncFrameStateOptExp;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RecFluencyOptComponent extends C1B8J {
    public Field c;
    public Method d;
    public int g;
    public final String b = "C2SyncFrameOpt";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 277));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 276));

    @Override // X.C1B8J
    public final void LJJIII(final View view, Bundle bundle) throws SecurityException {
        C2OtherEntranceViewModel c2OtherEntranceViewModel;
        MutableLiveData<C1BIY> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = view.getVisibility();
        if (((C1BHU) C2RecSyncFrameStateOptExp.LIZIZ.getValue()).LJ()) {
            if (this.c == null) {
                Field fieldLIZ = C625102Pe.LIZ(View.class, "mViewFlags");
                this.c = fieldLIZ;
                if (fieldLIZ != null) {
                    try {
                        fieldLIZ.setAccessible(true);
                    } catch (SecurityException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.new8.com3.rec36", "ovcr", "java/lang/SecurityException", ProfileManager.VERSION);
                    }
                }
            }
            if (this.d == null) {
                try {
                    this.d = C625102Pe.LIZJ(ViewGroup.class, "dispatchVisibilityAggregated", Boolean.TYPE);
                } catch (NoSuchMethodException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2r.new8.com3.rec36", "ovcr", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                }
            }
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BIO
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                        this.a.LJJIIJZLJL(view, 4);
                        Log.d(this.a.b, "双列去单列，隐藏双列rootView");
                    } else {
                        if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                            return;
                        }
                        this.a.LJJIIJZLJL(view, 0);
                        Log.d(this.a.b, "单列去双列，显示双列rootView");
                    }
                }
            }, "homepage_hot_container");
        }
        if (C2RecommendFeedNewEntryExp.LJII() && (c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.f.getValue()) != null && (mutableLiveData = c2OtherEntranceViewModel.a) != null) {
            mutableLiveData.observe(LJIILIIL().getFragment().getViewLifecycleOwner(), new C383250Etc(new ALambdaS518S0200000_46(this, view, 26)));
        }
        if (C2FeedSwitchPreviewEntry.LIZIZ()) {
            LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenCreated(new RecFluencyOptComponent$onViewCreated$3(this, view, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIJZLJL(View view, int i) {
        ViewGroup viewGroup;
        Integer num;
        if (view == 0) {
            return;
        }
        if (this.g == i) {
            Log.d(this.b, "RecFluency setVisibility return, mVisibility: " + this.g + ", visibility: " + i);
            return;
        }
        Lazy lazy = C2RecSyncFrameStateOptExp.LIZIZ;
        Object obj = null;
        if (((C1BHU) lazy.getValue()).LIZIZ()) {
            if (i == 0) {
                if (view instanceof C1BIP) {
                    C1BIP c1bip = (C1BIP) view;
                    if (c1bip != null) {
                        c1bip.setEnableDrawChild(true);
                    }
                    view.invalidate();
                    Log.d(this.b, "setEnableDrawChild(true)");
                }
            } else if (view instanceof C1BIP) {
                C1BIP c1bip2 = (C1BIP) view;
                if (c1bip2 != null) {
                    c1bip2.setEnableDrawChild(false);
                }
                view.invalidate();
                Log.d(this.b, "setEnableDrawChild(false)");
            }
            this.g = i;
            return;
        }
        if (((C1BHU) lazy.getValue()).LJ()) {
            try {
                Field field = this.c;
                if (field != null) {
                    obj = field.get(view);
                }
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    num.intValue();
                    int iIntValue = (num.intValue() & (-13)) | i;
                    Field field2 = this.c;
                    if (field2 != null) {
                        field2.set(view, Integer.valueOf(iIntValue));
                    }
                }
                if (i == 0 && (view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    Log.d(this.b, "try tryDispatchVisibleAggregated");
                    Method method = this.d;
                    if (method != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, viewGroup, new Object[]{Boolean.TRUE});
                    }
                }
                this.g = i;
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.new8.com3.rec36", "sevis1", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        view.setVisibility(i);
        this.g = i;
    }
}
