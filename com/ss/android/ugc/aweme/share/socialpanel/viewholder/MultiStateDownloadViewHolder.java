package com.ss.android.ugc.aweme.share.socialpanel.viewholder;

import X.C03YL;
import X.C1083890eCe;
import X.InterfaceC1084010eCq;
import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.share.download.DownloadProgressRing;
import com.ss.android.ugc.aweme.share.socialpanel.actions.MultiStateDownloadAction;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MultiStateDownloadViewHolder extends RecyclerView.ViewHolder implements InterfaceC1084010eCq {
    public final SocialActionsPanelVM a;
    public final ImageView b;
    public final DownloadProgressRing c;
    public final ImageView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public int h;
    public MultiStateDownloadAction i;

    public final void i2() {
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.f;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        ImageView imageView = this.b;
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 714);
        if (imageView != null) {
            imageView.animate().alpha(0.0f).setDuration(200L).setListener(new C03YL(imageView, aLambdaS855S0100000_24));
        }
    }

    @Override // X.InterfaceC1084010eCq
    public final void LLFII(int i) {
        j2(1, i, true);
    }

    @Override // X.InterfaceC1084010eCq
    public final void LLLLZLL(int i) {
        DownloadProgressRing downloadProgressRing = this.c;
        if (downloadProgressRing != null) {
            downloadProgressRing.setProgress(i);
        }
    }

    public static void h2(MultiStateDownloadViewHolder multiStateDownloadViewHolder, View view) {
        multiStateDownloadViewHolder.getClass();
        if (view != null) {
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(200L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiStateDownloadViewHolder(View itemView, SocialActionsPanelVM viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e3s);
        this.c = (DownloadProgressRing) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u3a);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e8h);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fwe);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fwf);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fwd);
        UnitUtils.dp2px(5.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS61S0100000_24(this, 135));
    }

    public final void j2(int i, int i2, boolean z) {
        String strKey;
        int iIntValue;
        DmtTextView dmtTextView;
        View view;
        DmtTextView dmtTextView2;
        View view2;
        C1083890eCe c1083890eCeAl1 = this.a.al1();
        MultiStateDownloadAction multiStateDownloadAction = this.i;
        if (multiStateDownloadAction != null) {
            strKey = multiStateDownloadAction.key();
        } else {
            strKey = null;
        }
        Integer num = (Integer) ((LinkedHashMap) c1083890eCeAl1.LIZ).get(strKey);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue != i2) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    dmtTextView = null;
                    view = null;
                } else {
                    dmtTextView = this.g;
                    view = this.d;
                }
            } else {
                dmtTextView = this.f;
                view = this.c;
            }
        } else {
            dmtTextView = this.e;
            view = this.b;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    dmtTextView2 = null;
                    view2 = null;
                } else {
                    dmtTextView2 = this.g;
                    view2 = this.d;
                }
            } else {
                dmtTextView2 = this.f;
                view2 = this.c;
            }
        } else {
            dmtTextView2 = this.e;
            view2 = this.b;
        }
        if (z) {
            if (dmtTextView != null) {
                dmtTextView.animate().alpha(0.0f).setDuration(200L).setListener(new C03YL(dmtTextView, null));
            }
            if (view != null) {
                view.animate().alpha(0.0f).setDuration(200L).setListener(new C03YL(view, null));
            }
            h2(this, dmtTextView2);
            h2(this, view2);
        } else {
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            if (view != null) {
                view.setVisibility(8);
            }
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (dmtTextView2 != null) {
                dmtTextView2.setAlpha(1.0f);
            }
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
        }
        this.h = i2;
        if (i2 == 2) {
            this.a.q = false;
        }
    }
}
