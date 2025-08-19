package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.C09CK;
import X.C2298208sj;
import X.C2310908um;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.view.PanelSwitch;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.ml.video.ab.LVideoSkipOpt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MorePanelPresenter extends QPresenter {
    public final Fragment a;
    public final C09CK b;
    public final Lazy c;
    public final Lazy d;

    public MorePanelPresenter(Fragment fragment) {
        Object next;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        List<C09CK> list = C2310908um.LIZ;
        Iterator<T> it = C2310908um.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C09CK) next).LIZ, "long_video_play_skip")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.b = (C09CK) next;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 396));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 395));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        if (!LVideoSkipOpt.LIZ()) {
            getQuery().find(R.id.n_e).gone();
            return;
        }
        if (this.b == null) {
            return;
        }
        PanelSwitch panelSwitch = (PanelSwitch) getQuery().find(R.id.zrm).view();
        Aweme aweme = landscapeFeedItem.getAweme();
        boolean z = false;
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            getQuery().find(R.id.n_e).visible();
            if (this.b.LIZIZ == 1) {
                z = true;
            }
            panelSwitch.setChecked(z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(panelSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.08up
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    int i;
                    if (Intrinsics.areEqual(((LandscapeActivityVM) this.a.d.getValue()).S4.getValue(), Boolean.TRUE)) {
                        C09CK c09ck = this.a.b;
                        if (z2) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        c09ck.LIZ(i);
                    }
                    ((C05UZ) this.a.c.getValue()).o.setValue(Boolean.valueOf(z2));
                }
            });
        } else {
            getQuery().find(R.id.n_e).gone();
        }
        ((LandscapeActivityVM) this.d.getValue()).S4.observe(getQContext().lifecycleOwner(), new C2298208sj(new ALambdaS477S0200000_4(this, panelSwitch, 67)));
    }
}
