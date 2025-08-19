package com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce;

import X.AbstractC892640YtH;
import X.C0YAL;
import X.C1074350dxG;
import X.C1074380dxJ;
import X.C889090YnY;
import X.C889360Ynz;
import X.C889660YoT;
import X.C893560Yul;
import X.C893960YvP;
import X.InterfaceC537170KvI;
import X.InterfaceC889340Ynx;
import X.InterfaceC889820Yoj;
import android.content.Context;
import android.view.View;
import androidx.core.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class DiggPresenterAbility extends AbstractC892640YtH {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(509));
    public final C889090YnY d = new h() { // from class: X.0YnY
        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final boolean isViewValid() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void oZ(Exception exc, Aweme aweme) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void onItemDiggSuccess(Pair<String, Integer> pair) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final void setPresenter(C1074340dxF c1074340dxF) {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
        public final Context getContext() {
            Context context;
            DynamicCardContext dynamicCardContextLJIIJJI = this.a.LJIIJJI();
            if (dynamicCardContextLJIIJJI != null) {
                context = dynamicCardContextLJIIJJI.a;
            } else {
                context = null;
            }
            Intrinsics.checkNotNull(context);
            return context;
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "DiggPresenterAbility";
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
    }

    public final C1074350dxG LJIILL() {
        return (C1074350dxG) this.c.getValue();
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILJJIL(SearchAbilityDispatcher owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LJIILJJIL(owner);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LJIILL().unBindView();
        LJIILL().unBindModel();
        C1074350dxG c1074350dxGLJIILL = LJIILL();
        c1074350dxGLJIILL.getClass();
        EventBusWrapper.unregister(c1074350dxGLJIILL);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C1074350dxG c1074350dxGLJIILL = LJIILL();
        c1074350dxGLJIILL.getClass();
        EventBusWrapper.register(c1074350dxGLJIILL);
        LJIILL().bindModel(new C1074380dxJ());
        LJIILL().LJJ(this.d);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        List<Aweme> awemeList;
        Aweme aweme;
        IAwemeService iAwemeServiceLJIJI;
        AbsSearchViewHolder absSearchViewHolder;
        C0YAL c0yalK2;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        Object objLIZJ = null;
        if (interfaceC889820YojLJIIJ != null) {
            objLIZJ = interfaceC889820YojLJIIJ.LIZJ();
        }
        if ((objLIZJ instanceof C893560Yul) && (absSearchViewHolder = (AbsSearchViewHolder) objLIZJ) != null && (c0yalK2 = absSearchViewHolder.k2()) != null) {
            c0yalK2.LIZIZ(LJIILL());
        }
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) != null && (awemeList = searchDynamicPatchLIZIZ.getAwemeList()) != null && (!awemeList.isEmpty()) && (aweme = awemeList.get(0)) != null && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null) {
            iAwemeServiceLJIJI.LLIIIZ(aweme);
        }
    }

    @Subscribe
    public final void onSearchCardStatusChanged(C889360Ynz event) {
        Aweme aweme;
        Object objLIZJ;
        AbsSearchViewHolder absSearchViewHolder;
        C0YAL c0yalK2;
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        C893960YvP c893960YvP = this.b;
        SearchDynamicPatch searchDynamicPatchLIZIZ2 = null;
        if (c893960YvP != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) != null && (awemeList = searchDynamicPatchLIZIZ.getAwemeList()) != null) {
            aweme = awemeList.get(event.LIZIZ);
        } else {
            aweme = null;
        }
        String str = "";
        if (aweme != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
                if (aweme == null) {
                    return;
                }
            }
            if (Intrinsics.areEqual(aid, event.LIZ)) {
                try {
                    String str2 = event.LIZLLL;
                    if (Intrinsics.areEqual(str2, "video_digg") || Intrinsics.areEqual(str2, "video_digg_cancel")) {
                        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                        if (interfaceC889820YojLJIIJ != null) {
                            objLIZJ = interfaceC889820YojLJIIJ.LIZJ();
                        } else {
                            objLIZJ = null;
                        }
                        if ((objLIZJ instanceof C893560Yul) && (absSearchViewHolder = (AbsSearchViewHolder) objLIZJ) != null && (c0yalK2 = absSearchViewHolder.k2()) != null) {
                            InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
                            C893960YvP c893960YvP2 = this.b;
                            if (c893960YvP2 != null) {
                                searchDynamicPatchLIZIZ2 = C889660YoT.LIZIZ(c893960YvP2);
                            }
                            c0yalK2.LIZ(interfaceC889820YojLJIIJ2, searchDynamicPatchLIZIZ2, event);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.abi.eco1.dig9", "oseacarstacha1", "org/json/JSONException", ProfileManager.VERSION);
                    InterfaceC537170KvI interfaceC537170KvI = event.LJI;
                    if (interfaceC537170KvI != null) {
                        interfaceC537170KvI.onFailed(0, e.getMessage());
                    }
                    CompletionBlock<InterfaceC889340Ynx> completionBlock = event.LJII;
                    if (completionBlock != null) {
                        String message = e.getMessage();
                        if (message != null) {
                            str = message;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str, null, 4, null);
                    }
                }
            }
        }
    }
}
