package com.ss.android.ugc.aweme.base.module.player.newplayer.mask;

import X.C1167820gO1;
import X.C1181120gjT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.o.common.view.ViewGroupStub;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SMaskTopRightModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SMaskTopRightModule";
    }

    public SMaskTopRightModule() {
        super(null, R.id.xd__res_0x7f0a991b, null, null, 13);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C1181120gjT.LIZ("SMaskTopRightModule", "[presenter]");
        return new QPresenter() { // from class: X.0XnA
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C865830Xr8 config;
                InterfaceC863380XnB interfaceC863380XnB;
                Iterator<View> it = ViewExtensionKt.LIZ(getView()).iterator();
                while (it.hasNext()) {
                    it.next().setVisibility(8);
                }
                Integer numValueOf = null;
                if ((qModel instanceof InterfaceC863380XnB) && (interfaceC863380XnB = (InterfaceC863380XnB) qModel) != null) {
                    config = interfaceC863380XnB.getConfig();
                } else {
                    config = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onBind] config:");
                if (config != null) {
                    numValueOf = Integer.valueOf(config.hashCode());
                }
                sb.append(numValueOf);
                sb.append(' ');
                sb.append(getView());
                C1181120gjT.LIZ("SMaskTopRightModule", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[visibility] model:");
        if (qModel != null) {
            numValueOf = Integer.valueOf(qModel.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1181120gjT.LIZ("SMaskTopRightModule", StringBuilderCache.release(sb));
        if (qModel == null) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCreateView] ");
        sb.append(viewGroup);
        C1181120gjT.LIZ("SMaskTopRightModule", StringBuilderCache.release(sb));
        if (viewGroup == null) {
            return new FrameLayout(context);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xd__res_0x7f0a991b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroupStub viewGroupStub = (ViewGroupStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroupStub, "<this>");
        viewGroupStub.setLayoutInflater(new C1167820gO1(viewGroupStub.getContext()));
        ViewGroup viewGroupLIZ = viewGroupStub.LIZ();
        Intrinsics.checkNotNullExpressionValue(viewGroupLIZ, "inflate(...)");
        return viewGroupLIZ;
    }
}
