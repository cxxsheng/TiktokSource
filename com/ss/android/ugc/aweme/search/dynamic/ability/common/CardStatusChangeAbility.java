package com.ss.android.ugc.aweme.search.dynamic.ability.common;

import X.AbstractC892640YtH;
import X.C885630Yhy;
import X.C889360Ynz;
import X.C889660YoT;
import X.C893960YvP;
import X.InterfaceC1341470ku6;
import X.InterfaceC889820Yoj;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class CardStatusChangeAbility extends AbstractC892640YtH {
    public CollectActionPresenter c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(508));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 942));

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "CardStatusChangeAbility";
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
    }

    public final Context LJIILL() {
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null) {
            return dynamicCardContextLJIIJJI.a;
        }
        return null;
    }

    public final SearchDynamicPatch LJIILLIIL() {
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null) {
            return C889660YoT.LIZIZ(c893960YvP);
        }
        return null;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILJJIL(SearchAbilityDispatcher owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LJIILJJIL(owner);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Lazy lazy = SearchTool.LIZ;
        FragmentActivity fragmentActivityLJFF = SearchTool.LJFF(LJIILL());
        if (fragmentActivityLJFF != null) {
            C885630Yhy.LIZ(fragmentActivityLJFF).Yk1(fragmentActivityLJFF, (Observer) this.e.getValue());
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Lazy lazy = SearchTool.LIZ;
        FragmentActivity fragmentActivityLJFF = SearchTool.LJFF(LJIILL());
        if (fragmentActivityLJFF != null) {
            C885630Yhy.LIZ(fragmentActivityLJFF).Zk1((Observer) this.e.getValue());
        }
    }

    public final void LJIJ(C889360Ynz c889360Ynz) {
        final Aweme aweme;
        String strOptString;
        List<Aweme> awemeList;
        SearchDynamicPatch searchDynamicPatchLJIILLIIL = LJIILLIIL();
        if (searchDynamicPatchLJIILLIIL != null && (awemeList = searchDynamicPatchLJIILLIIL.getAwemeList()) != null) {
            aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, c889360Ynz.LIZIZ);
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
            if (Intrinsics.areEqual(aid, c889360Ynz.LIZ)) {
                if (LJIILL() != null) {
                    Context contextLJIILL = LJIILL();
                    Intrinsics.checkNotNull(contextLJIILL);
                    CollectHelper collectHelper = new CollectHelper(contextLJIILL, c889360Ynz.LJ);
                    collectHelper.LIZJ = aweme;
                    CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
                    this.c = collectActionPresenter;
                    Intrinsics.checkNotNull(collectActionPresenter);
                    JSONObject jSONObject = c889360Ynz.LJFF;
                    if (jSONObject != null && (strOptString = jSONObject.optString("enter_from")) != null) {
                        str = strOptString;
                    }
                    collectActionPresenter.setEnterFrom(str);
                    CollectActionPresenter collectActionPresenter2 = this.c;
                    Intrinsics.checkNotNull(collectActionPresenter2);
                    collectActionPresenter2.setShowCollectToast(false);
                    CollectActionPresenter collectActionPresenter3 = this.c;
                    Intrinsics.checkNotNull(collectActionPresenter3);
                    collectActionPresenter3.setShowUnCollectToast(false);
                    collectHelper.LIZ(aweme, new ALambdaS546S0200000_21(aweme, this, 86));
                    CollectActionPresenter collectActionPresenter4 = this.c;
                    if (collectActionPresenter4 != null) {
                        collectActionPresenter4.LJJ(new InterfaceC1341470ku6() { // from class: X.0YHw
                            @Override // X.InterfaceC1341470ku6
                            public final void onCollectSuccess(BaseResponse response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                            }

                            @Override // X.InterfaceC1341470ku6
                            public final void onCollectFailed(Exception e) {
                                IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
                                Intrinsics.checkNotNullParameter(e, "e");
                                IAwemeService iAwemeService = (IAwemeService) this.d.getValue();
                                Aweme aweme2 = aweme;
                                int i = !aweme2.isCollected() ? 1 : 0;
                                if (aweme.isCollected()) {
                                    collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
                                } else {
                                    collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
                                }
                                iAwemeService.LJIILL(aweme2, i, collectEventReason);
                            }
                        });
                        return;
                    }
                    return;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(X.C889360Ynz r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.common.CardStatusChangeAbility.LJIJI(X.0Ynz):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0093 A[Catch: JSONException -> 0x00d7, TryCatch #0 {JSONException -> 0x00d7, blocks: (B:24:0x0045, B:25:0x004b, B:27:0x004f, B:49:0x008d, B:51:0x0093, B:52:0x0097, B:54:0x009b, B:57:0x00a2, B:59:0x00a8, B:61:0x00ae, B:62:0x00b2, B:64:0x00b6, B:66:0x00ba, B:68:0x00c0, B:70:0x00cc, B:71:0x00d6, B:30:0x0058, B:39:0x0073, B:33:0x0061, B:44:0x0080, B:36:0x006a, B:41:0x0077, B:46:0x0084), top: B:83:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSearchCardStatusChanged(X.C889360Ynz r12) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.ability.common.CardStatusChangeAbility.onSearchCardStatusChanged(X.0Ynz):void");
    }

    public final void LJIJJ(String str, String str2, String str3, JSONObject jSONObject) throws JSONException {
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("aweme_id", str);
            jSONObject2.put("action", str2);
            jSONObject2.put("source", str3);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            interfaceC889820YojLJIIJ.sendEvent("searchCardStatusChange", jSONObject2);
        }
    }
}
