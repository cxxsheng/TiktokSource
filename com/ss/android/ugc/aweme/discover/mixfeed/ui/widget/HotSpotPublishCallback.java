package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget;

import X.C0LC6;
import X.C20847516bG;
import X.C502410JgK;
import X.C520050KKy;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.presenter.viewmodel.SearchHotSpotPublishViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.mob.HotSpotSearchPublishMobEvent;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class HotSpotPublishCallback implements PublishCallback {
    public static final C20847516bG Companion = new Object() { // from class: X.16bG
    };

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "HotSpotPublishCallback";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        FragmentActivity fragmentActivity;
        Object obj;
        String strRelease;
        WeakReference<Activity> weakReferenceQ;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        Activity activity = null;
        if (iSearchServiceLIZIZ != null && (weakReferenceQ = iSearchServiceLIZIZ.Q()) != null) {
            activity = weakReferenceQ.get();
        }
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            String str = "shoot";
            if (result instanceof C502410JgK) {
                SearchHotSpotPublishViewModel searchHotSpotPublishViewModel = (SearchHotSpotPublishViewModel) ViewModelProviders.of(fragmentActivity).get(SearchHotSpotPublishViewModel.class);
                if (searchHotSpotPublishViewModel.a) {
                    CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                    Intrinsics.checkNotNull(createBaseAwemeResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse");
                    Aweme aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme;
                    if (aweme == null) {
                        return;
                    }
                    if (aweme.isOriginText && StringUtils.isEmpty(aweme.getOriginTextDesc())) {
                        String aid = aweme.getAid();
                        if (model.getPublishType() != 0) {
                            str = "discuss";
                        }
                        LIZ("2", "necessary param {origin_text_desc} is null!", aid, str);
                    }
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    if (iAwemeServiceLJIJI != null) {
                        iAwemeServiceLJIJI.LLIIIZ(aweme);
                    }
                    ((LiveData) searchHotSpotPublishViewModel.b.getValue()).setValue(aweme);
                    return;
                }
                return;
            }
            if (result instanceof C520050KKy) {
                C0LC6 c0lc6 = ((C520050KKy) result).LIZ;
                if (c0lc6 == null) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c0lc6);
                    sb.append("scene:");
                    sb.append(c0lc6.LIZIZ);
                    sb.append(" \n ");
                    Throwable th = c0lc6.LIZLLL;
                    if (th == null) {
                        obj = "";
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        obj = Unit.INSTANCE;
                    }
                    sb.append(obj);
                    strRelease = StringBuilderCache.release(sb);
                }
                if (model.getPublishType() != 0) {
                    str = "discuss";
                }
                LIZ(ProfileManager.VERSION, strRelease, "", str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    @Deprecated(message = "请使用onStageUpdateV2")
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
        PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
    }

    public static void LIZ(String str, String str2, String str3, String str4) {
        HotSpotSearchPublishMobEvent hotSpotSearchPublishMobEvent = new HotSpotSearchPublishMobEvent();
        hotSpotSearchPublishMobEvent.LJJI(PushMessageHelper.ERROR_TYPE, str);
        hotSpotSearchPublishMobEvent.LJJI("error_desc", str2);
        hotSpotSearchPublishMobEvent.LJJI("aweme_id", str3);
        hotSpotSearchPublishMobEvent.LJJI("publish_type", str4);
        hotSpotSearchPublishMobEvent.post();
    }
}
