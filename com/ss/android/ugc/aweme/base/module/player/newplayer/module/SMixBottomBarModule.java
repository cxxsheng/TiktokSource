package com.ss.android.ugc.aweme.base.module.player.newplayer.module;

import X.AbstractC864200XoV;
import X.C863480XnL;
import X.C863580XnV;
import X.C865820Xr7;
import X.C865830Xr8;
import X.InterfaceC863380XnB;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SMixBottomBarModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SMixBottomBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC864200XoV() { // from class: X.0XnK
            public TextView i;
            public ImageView j;
            public TextView k;
            public ImageView l;

            /* renamed from: m, reason: collision with root package name */
            public ImageView f2455m;
            public View n;

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                C863480XnL c863480XnL;
                String strLJ;
                String strLJ2;
                String strLIZLLL;
                int i;
                int i2;
                String strLJFF;
                C865820Xr7 c865820Xr7;
                Intrinsics.checkNotNullParameter(model, "model");
                C865830Xr8 c865830Xr8 = model.b;
                if (c865830Xr8 == null) {
                    return;
                }
                ViewGroup viewGroup = null;
                C863580XnV c863580XnV = c865830Xr8.LIZ;
                if (c863580XnV != null && (c865820Xr7 = c863580XnV.LIZ) != null) {
                    c863480XnL = c865820Xr7.LIZIZ;
                } else {
                    c863480XnL = null;
                }
                this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.req);
                this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rdj);
                this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p0o);
                this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rea);
                this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rd0);
                this.f2455m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rf4);
                TextView textView = this.i;
                if (textView != null) {
                    if (c863480XnL != null) {
                        strLJFF = c863480XnL.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    textView.setText(strLJFF);
                }
                ImageView imageView = this.l;
                if (imageView != null) {
                    if (c863480XnL != null && c863480XnL.LIZ()) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    imageView.setVisibility(i2);
                }
                ImageView imageView2 = this.f2455m;
                if (imageView2 != null) {
                    if (c863480XnL != null && c863480XnL.LIZIZ()) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    imageView2.setVisibility(i);
                }
                if (c863480XnL != null && (strLIZLLL = c863480XnL.LIZLLL()) != null && strLIZLLL.length() != 0) {
                    ImageView imageView3 = this.j;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                } else {
                    ImageView imageView4 = this.j;
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                }
                if (c863480XnL != null && (strLJ = c863480XnL.LJ()) != null && strLJ.length() != 0) {
                    TextView textView2 = this.k;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    TextView textView3 = this.k;
                    if (textView3 != null) {
                        if (c863480XnL != null) {
                            strLJ2 = c863480XnL.LJ();
                        } else {
                            strLJ2 = null;
                        }
                        textView3.setText(strLJ2);
                    }
                } else {
                    TextView textView4 = this.k;
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS18S0200000_4(c863480XnL, this, 352));
                View view = getView();
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                }
                c0(viewGroup, null, this.i, this.j, this.k, this.l);
                C864720XpL c864720XpL = model.f8615J;
                if (c864720XpL != null) {
                    c864720XpL.LJIJ(getView());
                }
            }
        };
    }

    public SMixBottomBarModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C863480XnL c863480XnL;
        C863580XnV c863580XnV;
        C865820Xr7 c865820Xr7;
        if (qModel == null) {
            return 8;
        }
        C865830Xr8 config = ((InterfaceC863380XnB) qModel).getConfig();
        String strLJFF = null;
        if (config != null && (c863580XnV = config.LIZ) != null && (c865820Xr7 = c863580XnV.LIZ) != null) {
            c863480XnL = c865820Xr7.LIZIZ;
        } else {
            c863480XnL = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visibility: ");
        if (c863480XnL != null) {
            strLJFF = c863480XnL.LJFF();
        }
        sb.append(strLJFF);
        StringBuilderCache.release(sb);
        if (c863480XnL == null) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d31d4);
    }
}
