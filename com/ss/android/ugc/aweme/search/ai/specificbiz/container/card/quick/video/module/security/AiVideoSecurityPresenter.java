package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.security;

import X.C0Z4V;
import X.C0Z4X;
import X.C1200500hEj;
import X.C1205140hMD;
import X.C1207240hPb;
import X.C882050YcC;
import X.InterfaceC1203780hK1;
import android.view.View;
import androidx.fragment.app.Fragment;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.VideoComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.bottom.AiVideoBottomAreaModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.control.AiVideoPlayControlModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.mask.AiVideoMaskModule;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes20.dex */
public final class AiVideoSecurityPresenter extends C882050YcC<C1207240hPb<AiVideoCardInfo>> {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 645));

    public final void V() {
        FeedStructModel feedStructModel;
        C1200500hEj.LIZJ("VideoSecurity", "removeCurrentCard");
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null) {
            FlatFeedModelToListHelperKt.LJIIIIZZ(feedStructModel.getFeedModel()).LIZ(feedStructModel).remove();
        }
    }

    public final void U() {
        C1200500hEj.LIZJ("VideoSecurity", "hideSecurityFrame");
        View view = (View) this.c.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) this.c.getValue();
        if (view2 != null) {
            view2.setClickable(false);
        }
        getQContext().getUiManager().setVisibility(VideoComponentModule.class, 0);
        getQContext().getUiManager().setVisibility(AiVideoBottomAreaModule.class, 0);
        getQContext().getUiManager().setVisibility(AiVideoPlayControlModule.class, 0);
        getQContext().getUiManager().setVisibility(AiVideoMaskModule.class, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C882050YcC
    public final void T(C1207240hPb<AiVideoCardInfo> model) {
        boolean zBooleanValue;
        AiVideoCardInfo aiVideoCardInfo;
        Aweme aweme;
        final String aid;
        AiVideoCardInfo aiVideoCardInfo2;
        Boolean boolIsPassVideoSecurityCheck;
        AiVideoCardInfo aiVideoCardInfo3;
        String searchId;
        C1207240hPb c1207240hPb;
        Fragment fragment;
        C0Z4V c0z4vLIZ;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        if (c1207240hPb2 != null && (aiVideoCardInfo3 = (AiVideoCardInfo) c1207240hPb2.c) != null && (searchId = aiVideoCardInfo3.getSearchId()) != null && (c1207240hPb = (C1207240hPb) this.b) != null && (fragment = c1207240hPb.b) != null && (c0z4vLIZ = C0Z4X.LIZ(fragment)) != null && (c1205140hMD = c0z4vLIZ.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1LJ.LLLLLJIL(searchId, true)) != null && (boolValueOf = Boolean.valueOf(aiCardClientDataHolderLLLLLJIL.r)) != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            C1200500hEj.LIZJ("VideoSecurity", "isFromHistory=true, checkOnline");
            C1207240hPb c1207240hPb3 = (C1207240hPb) this.b;
            if (c1207240hPb3 != null && (aiVideoCardInfo2 = (AiVideoCardInfo) c1207240hPb3.c) != null && (boolIsPassVideoSecurityCheck = aiVideoCardInfo2.isPassVideoSecurityCheck()) != null) {
                if (boolIsPassVideoSecurityCheck.booleanValue()) {
                    U();
                    return;
                } else {
                    V();
                    return;
                }
            }
            C1200500hEj.LIZJ("VideoSecurity", "checkVideoStatusOnline");
            C1207240hPb c1207240hPb4 = (C1207240hPb) this.b;
            if (c1207240hPb4 != null && (aiVideoCardInfo = (AiVideoCardInfo) c1207240hPb4.c) != null && (aweme = aiVideoCardInfo.getAweme()) != null && (aid = aweme.getAid()) != null) {
                C1200500hEj.LIZJ("VideoSecurity", "showSecurityFrame");
                View view = (View) this.c.getValue();
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = (View) this.c.getValue();
                if (view2 != null) {
                    view2.setClickable(true);
                }
                getQContext().getUiManager().setVisibility(VideoComponentModule.class, 4);
                getQContext().getUiManager().setVisibility(AiVideoBottomAreaModule.class, 4);
                getQContext().getUiManager().setVisibility(AiVideoPlayControlModule.class, 4);
                getQContext().getUiManager().setVisibility(AiVideoMaskModule.class, 4);
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(aid);
                realApiLIZ.checkVideoStatus(jSONArray).continueWith(new Continuation() { // from class: X.0hPe
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        AiVideoCardInfo aiVideoCardInfo4;
                        Map map;
                        AiVideoCardInfo aiVideoCardInfo5;
                        if (this.a.hasBind()) {
                            if (task != null && (map = (Map) task.getResult()) != null && Intrinsics.areEqual(map.get(aid), Boolean.TRUE)) {
                                C1207240hPb c1207240hPb5 = (C1207240hPb) this.a.b;
                                if (c1207240hPb5 != null && (aiVideoCardInfo5 = (AiVideoCardInfo) c1207240hPb5.c) != null) {
                                    aiVideoCardInfo5.setPassVideoSecurityCheck(Boolean.TRUE);
                                }
                                this.a.U();
                            } else {
                                C1207240hPb c1207240hPb6 = (C1207240hPb) this.a.b;
                                if (c1207240hPb6 != null && (aiVideoCardInfo4 = (AiVideoCardInfo) c1207240hPb6.c) != null) {
                                    aiVideoCardInfo4.setPassVideoSecurityCheck(Boolean.FALSE);
                                }
                                this.a.V();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
            U();
            return;
        }
        C1200500hEj.LIZJ("VideoSecurity", "isFromHistory=false");
        U();
    }
}
