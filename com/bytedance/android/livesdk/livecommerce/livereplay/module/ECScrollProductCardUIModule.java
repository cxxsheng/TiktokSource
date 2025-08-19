package com.bytedance.android.livesdk.livecommerce.livereplay.module;

import X.C0E5M;
import X.C620870OGs;
import X.C620920OGx;
import X.InterfaceC338530D8u;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.livereplay.presenter.ECScrollProductCardPresenter;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECScrollProductCardUIModule extends QUIModule {
    public final String a;
    public final ViewModelProvider.Factory b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECScrollProductCardUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECScrollProductCardPresenter(this.a, this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new ECTopButtonUIModule(this.a, this.b), new ECContainerUIModule(this.a, this.b)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECScrollProductCardUIModule(String enterFrom, C620870OGs factory) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.a = enterFrom;
        this.b = factory;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(C620920OGx.LIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("render_start");
        }
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, UtilityKotlinExtentionsKt.LIZJ(149)));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(80);
        return linearLayout;
    }
}
