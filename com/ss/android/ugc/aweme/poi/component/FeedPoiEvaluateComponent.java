package com.ss.android.ugc.aweme.poi.component;

import X.C1036520cyF;
import X.C1328480kZ9;
import X.InterfaceC1036500cyD;
import X.InterfaceC1659530tB6;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.extend.PhotoEntrancePriority;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.ugc.aweme.SpecialImageStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FeedPoiEvaluateComponent extends AbsFeedComponent {
    public final C1036520cyF j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPoiEvaluateComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC1036500cyD.class, this.j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cyF] */
    public FeedPoiEvaluateComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new InterfaceC1036500cyD() { // from class: X.0cyF
            @Override // X.InterfaceC1036500cyD
            public final PhotoEntrancePriority getPriority() {
                return PhotoEntrancePriority.GOOD_EVALUATE;
            }

            @Override // X.InterfaceC1036500cyD
            public final boolean LJIIIZ(C1036510cyE params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Aweme aweme = params.LIZ;
                if (C21629519e6.LJJIJIIJIL(aweme)) {
                    return true;
                }
                FeedParam feedParamP = feedContext.getFeedParamP();
                SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
                if (specialImageStruct == null || specialImageStruct.imageType != 4 || PoiCommentAsNoteExperiment.ClickType.LIZ()) {
                    return false;
                }
                String str = specialImageStruct.detailSchema;
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    Result.m1866constructorimpl(jSONObject.put("enter_from", this.getEventType()).put("enter_method", params.LIZJ).put("group_id", aweme.getAid()).put("author_id", aweme.getAuthorUid()).put("search_keyword", feedParamP.getSearchKeyword()).put("search_id", feedParamP.getSearchId()).put("log_pb", C14KB.LIZJ(aweme, Integer.valueOf(feedParamP.getPageType()))).put("pic_from_source", specialImageStruct.imageType).put("special_image_extra_info", C21629519e6.LJIIIZ(aweme)).put("aweme_type", aweme.getAwemeType()).put("media_type", aweme.mediaType));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.com3.FeedPoiEvaluateComponent$eventListener$1", "onPhotoEntranceEnter", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                String string = Uri.parse(str).buildUpon().appendQueryParameter("track_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                SmartRouter.buildRoute(this.getContext(), string).open();
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC1036500cyD.class, this.j);
        }
    }
}
