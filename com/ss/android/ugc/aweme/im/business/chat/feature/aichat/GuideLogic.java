package com.ss.android.ugc.aweme.im.business.chat.feature.aichat;

import X.C973990bLO;
import android.graphics.Bitmap;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GuideLogic extends NestedRipsLogic<C973990bLO> {
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        String strLIZ = IMAbAIChatFoundationSetting.LIZJ().LIZ();
        if (strLIZ != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(new ArrayList());
            List<String> urlList = urlModel.getUrlList();
            if (urlList != null) {
                urlList.add(strLIZ);
            }
            ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
            ConsumerC consumerC = new ConsumerC() { // from class: X.0uRj
                @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                public final void accept(Object obj) {
                    this.LIZ.setState(new ALambdaS907S0100000_23((Bitmap) obj, 408));
                }
            };
            imFrescoUtils.getClass();
            ImFrescoUtils.LIZLLL(-1, -1, consumerC, urlModel, "GuideLogic");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
