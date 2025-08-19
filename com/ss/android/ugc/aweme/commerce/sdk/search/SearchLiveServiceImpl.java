package com.ss.android.ugc.aweme.commerce.sdk.search;

import X.C047S;
import X.C621260OIf;
import X.InterfaceC621280OIh;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.service.search.ISearchLiveService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SearchLiveServiceImpl implements ISearchLiveService {
    public static volatile SearchLiveServiceImpl LIZ;

    public static SearchLiveServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (SearchLiveServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchLiveServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ISearchLiveService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchLiveService.class, false);
        if (serviceFromMap != null) {
            return (ISearchLiveService) serviceFromMap;
        }
        return LJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0OIm] */
    @Override // com.ss.android.ugc.aweme.commerce.service.search.ISearchLiveService
    public final void LIZ() {
        ICommonSearchService.LIZ.getClass();
        ICommonSearchService iCommonSearchService = (ICommonSearchService) ServiceManagerExt.getOrNull(ICommonSearchService.class);
        if (iCommonSearchService != 0) {
            iCommonSearchService.LIZ(new ICommonSearchViewHolderFactory() { // from class: X.0OIm
                @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
                public final int getItemType() {
                    return 36;
                }

                @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
                public final void setECViewHolderParam(ECViewHolderParam eCViewHolderParam) {
                }

                @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory
                public final ICommonSearchViewHolder LIZ(RecyclerView parent, String layoutType, ECViewHolderParam eCViewHolderParam) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                    return new C621270OIg(parent, new FrameLayout(parent.getContext()));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.search.ISearchLiveService
    public final void LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService == null) {
            return;
        }
        iLiveCommerceService.startShowFloatInNextLifecycle(activity, "search_result");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.search.ISearchLiveService
    public final C621260OIf LIZIZ(PhotoSearchAppbarLayout photoSearchAppbarLayout, Object obj, int i, String str, InterfaceC621280OIh interfaceC621280OIh) {
        String str2;
        if (photoSearchAppbarLayout != null && obj != null) {
            try {
                Context context = photoSearchAppbarLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C621260OIf c621260OIf = new C621260OIf(photoSearchAppbarLayout, context);
                AppBarLayout.LayoutParams layoutParams = new AppBarLayout.LayoutParams(-1, -2);
                ((LinearLayout.LayoutParams) layoutParams).bottomMargin = C047S.LIZ(12);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c621260OIf, layoutParams);
                if (!(obj instanceof String) || (str2 = (String) obj) == null) {
                    str2 = "";
                }
                c621260OIf.LIZIZ(str2, str, interfaceC621280OIh);
                photoSearchAppbarLayout.addView(c621260OIf, i);
                return c621260OIf;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sea.sea295", "bilivcar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
