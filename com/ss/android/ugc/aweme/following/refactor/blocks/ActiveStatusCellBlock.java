package com.ss.android.ugc.aweme.following.refactor.blocks;

import X.AbstractC19460410y7;
import X.C19461010yD;
import X.C19463010yX;
import X.C19464710yo;
import X.InterfaceC1082820eAv;
import X.InterfaceC781030Ude;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ActiveStatusCellBlock extends AbstractC19460410y7<C19463010yX, C19464710yo> {
    public final ImageView LJIIIZ;
    public InterfaceC1082820eAv LJIIJ;

    public void LJIIIZ() {
    }

    @Override // X.InterfaceC19460510y8
    public final String getTag() {
        return "active_status_block";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC19460410y7
    public final void LIZIZ(final C19463010yX data) {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        IImUserActiveService userActiveStatusService;
        UserActiveFetchScene userActiveFetchScene;
        IImUserActiveService userActiveStatusService2;
        UserActiveFetchScene userActiveFetchScene2;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        if (this.LJIIJ == null) {
            LifecycleOwner lifecycleOwner = this.LIZLLL;
            ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ = null;
            Fragment fragment = null;
            activeStatusViewHolderHolderLJ = null;
            activeStatusViewHolderHolderLJ = null;
            Context context = null;
            activeStatusViewHolderHolderLJ = null;
            activeStatusViewHolderHolderLJ = null;
            activeStatusViewHolderHolderLJ = null;
            if (lifecycleOwner != null) {
                if (lifecycleOwner instanceof Fragment) {
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin2 != null && (userActiveStatusService2 = iIMServiceCreateIIMServicebyMonsterPlugin2.getUserActiveStatusService()) != null) {
                        ImageView imageView = this.LJIIIZ;
                        C19464710yo c19464710yo = (C19464710yo) this.LIZIZ;
                        if (c19464710yo != null) {
                            userActiveFetchScene2 = c19464710yo.LIZ;
                        } else {
                            userActiveFetchScene2 = null;
                        }
                        LifecycleOwner lifecycleOwner2 = this.LIZLLL;
                        if (lifecycleOwner2 instanceof Fragment) {
                            fragment = (Fragment) lifecycleOwner2;
                        }
                        activeStatusViewHolderHolderLJ = userActiveStatusService2.LIZIZ(imageView, userActiveFetchScene2, fragment);
                    }
                } else if ((lifecycleOwner instanceof FragmentActivity) && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                    ImageView imageView2 = this.LJIIIZ;
                    C19464710yo c19464710yo2 = (C19464710yo) this.LIZIZ;
                    if (c19464710yo2 != null) {
                        userActiveFetchScene = c19464710yo2.LIZ;
                    } else {
                        userActiveFetchScene = null;
                    }
                    LifecycleOwner lifecycleOwner3 = this.LIZLLL;
                    if (lifecycleOwner3 instanceof Context) {
                        context = (Context) lifecycleOwner3;
                    }
                    activeStatusViewHolderHolderLJ = userActiveStatusService.LJ(imageView2, userActiveFetchScene, context);
                }
            }
            this.LJIIJ = activeStatusViewHolderHolderLJ;
        }
        User user = data.LIZ;
        InterfaceC1082820eAv interfaceC1082820eAv = this.LJIIJ;
        if (interfaceC1082820eAv != null) {
            interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: com.ss.android.ugc.aweme.following.refactor.blocks.ActiveStatusCellBlock$bind$1$1
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair<Boolean, String> pair) {
                    C19461010yD c19461010yD = this.LIZ.LJ;
                    if (c19461010yD != null) {
                        c19461010yD.LIZJ(new ALambdaS922S0100000_38(pair, (Pair<Boolean, String>) 383));
                    }
                    if (data.LIZ.isUserCancelled()) {
                        this.LIZ.LJIIIZ.setVisibility(8);
                    }
                    ActiveStatusCellBlock activeStatusCellBlock = this.LIZ;
                    C19464710yo c19464710yo3 = (C19464710yo) activeStatusCellBlock.LIZIZ;
                    if (c19464710yo3 != null && !c19464710yo3.LIZIZ) {
                        activeStatusCellBlock.LJIIIZ.setVisibility(8);
                    }
                    this.LIZ.LJIIIZ();
                }
            });
        }
        LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveStatusCellBlock(View view, C19464710yo config) {
        super(view, config, 4);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._4l4_res_0x7f0ac68f);
    }
}
