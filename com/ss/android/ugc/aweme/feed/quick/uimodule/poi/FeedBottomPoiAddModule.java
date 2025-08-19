package com.ss.android.ugc.aweme.feed.quick.uimodule.poi;

import X.C19270310Kk;
import X.C21577819Px;
import X.C2194908c4;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DisplayStatus;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiPatchStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedBottomPoiAddModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomPoiAddModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_STATE;
    }

    public FeedBottomPoiAddModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.POI_PATCH.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C2194908c4();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d08c8, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        PoiPatchStruct poiPatchStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (!C19270310Kk.LIZIZ.LJIILL().LIZJ(aweme, "item_patch_poi_prompt_mark_bar_close", eventType) && TextUtils.equals(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
            String eventType2 = params.getEventType();
            if (TextUtils.equals("personal_homepage", eventType2) || TextUtils.equals("message", eventType2) || Intrinsics.areEqual("trends", eventType2)) {
                IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                if (iPoiServiceLLJJJJLIIL.LJJZ(aid) && (poiPatchStruct = aweme.poiPatchStruct) != null && poiPatchStruct.canShowTips()) {
                    return 0;
                }
                PoiPatchStruct poiPatchStruct2 = aweme.poiPatchStruct;
                if (poiPatchStruct2 != null && poiPatchStruct2.isShowByOperator()) {
                    return 0;
                }
            }
        }
        return 8;
    }
}
