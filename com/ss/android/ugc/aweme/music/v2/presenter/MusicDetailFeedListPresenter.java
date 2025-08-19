package com.ss.android.ugc.aweme.music.v2.presenter;

import X.C1336620kmH;
import X.C1337990koU;
import X.C2037807rp;
import X.C510280Jt1;
import Y.ASListenerS18S0100000_28;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.music.ab.MusicDetailPadAdapt;
import com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRecyclerView;
import com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRecyclerView$initLayoutManager$1;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailFeedListPresenter {
    public final Activity LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewModelProvider LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public Observer<BreakPointUpdate> LJFF;
    public MusicDetailRecyclerView LJI;
    public int LJII;

    public final void LIZ(View root) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(root, "root");
        MusicDetailRecyclerView musicDetailRecyclerView = (MusicDetailRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.rsg);
        Integer value = ((C2037807rp) this.LIZLLL.getValue()).a.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 3;
        }
        MusicDetailRecyclerView$initLayoutManager$1 musicDetailRecyclerView$initLayoutManager$1 = new MusicDetailRecyclerView$initLayoutManager$1(iIntValue, musicDetailRecyclerView, musicDetailRecyclerView.getContext());
        musicDetailRecyclerView$initLayoutManager$1.setSpanSizeLookup(new C1337990koU(musicDetailRecyclerView, iIntValue));
        musicDetailRecyclerView.setLayoutManager(musicDetailRecyclerView$initLayoutManager$1);
        musicDetailRecyclerView.addOnScrollListener(new ASListenerS18S0100000_28(this, 4));
        this.LJI = musicDetailRecyclerView;
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(this.LIZ);
        breakPointConfig.setOrientation(3);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0knH
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                if ((!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) || !((Boolean) MusicDetailPadAdapt.LIZ.getValue()).booleanValue()) {
                    return;
                }
                C1336620kmH c1336620kmH = (C1336620kmH) this.a.LJ.getValue();
                AvailableWindowSize pageSize = breakPointUpdate.getPageSize();
                c1336620kmH.getClass();
                Intrinsics.checkNotNullParameter(pageSize, "pageSize");
                MutableLiveData<AvailableWindowSize> mutableLiveData = c1336620kmH.a;
                Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
                if (!Intrinsics.areEqual(pageSize, mutableLiveData.getValue())) {
                    mutableLiveData.setValue(pageSize);
                }
            }
        };
        duxWindowAdaptManager.getClass();
        this.LJFF = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        ((C1336620kmH) this.LJ.getValue()).a.observe(this.LIZIZ, new C510280Jt1(new ALambdaS912S0100000_28(this, 275)));
    }

    public MusicDetailFeedListPresenter(FragmentActivity activity, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = viewModelProvider;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 453));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 454));
    }
}
