package com.ss.android.ugc.aweme.commercialize.depend;

import X.AbstractC1566370qkq;
import X.C1554280qRL;
import X.C1555410qTA;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.bullet.module.DefaultBridges;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BottomSheetWebPageDependImpl implements IBottomSheetWebPageDepend {
    public static volatile BottomSheetWebPageDependImpl LIZ;

    public static BottomSheetWebPageDependImpl LJ() {
        if (LIZ == null) {
            synchronized (BottomSheetWebPageDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new BottomSheetWebPageDependImpl();
                }
            }
        }
        return LIZ;
    }

    public static IBottomSheetWebPageDepend LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBottomSheetWebPageDepend.class, false);
        if (serviceFromMap != null) {
            return (IBottomSheetWebPageDepend) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.IBottomSheetWebPageDepend
    public final List<IBridgeMethod> LIZJ(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(DefaultBridges.LIZIZ(providerFactory));
        arrayList2.addAll(DefaultBridges.LIZLLL(providerFactory));
        arrayList.addAll(arrayList2);
        arrayList.add(new C1555410qTA(providerFactory));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.IBottomSheetWebPageDepend
    public final void LIZIZ(Context context, String webUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        AdContainerServiceProvider.LIZ().LJIIL(new C1554280qRL(context, webUrl, "", false, null, false, null, null, 4088));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.IBottomSheetWebPageDepend
    public final void LIZLLL(FragmentActivity activity, Aweme aweme, String url) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AbstractC1566370qkq.LJJIFFI(58, activity, aweme, url);
    }
}
