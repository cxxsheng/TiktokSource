package com.ss.android.ugc.aweme.story.fusion.quick;

import X.C1075890dzk;
import X.C1655810t56;
import X.C1672530tW4;
import X.C2081007yn;
import X.C818380Vwn;
import Y.AObjectS157S0100000_19;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class StoryMomentTagPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f12869m;
    public final HashSet<String> n = new HashSet<>();
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(958));

    public final void X() {
        String aid;
        String aid2;
        String authorUid;
        String aid3;
        String aid4;
        Aweme aweme = this.j;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            HashSet<String> hashSet = this.n;
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid4 = aweme2.getAid();
            } else {
                aid4 = null;
            }
            if (CollectionsKt___CollectionsKt.contains(hashSet, aid4)) {
                return;
            }
        }
        Aweme aweme3 = this.j;
        if (aweme3 != null && (aid3 = aweme3.getAid()) != null) {
            this.n.add(aid3);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        Aweme aweme4 = this.j;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        Aweme aweme5 = this.j;
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme6 = this.j;
        if (aweme6 != null) {
            numValueOf = Integer.valueOf(aweme6.getStoryTtl());
        }
        eventMapBuilderNewBuilder.appendParam("days_available", numValueOf);
        eventMapBuilderNewBuilder.appendParam("is_moment", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_temporary_tag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.story.fusion.quick.StoryMomentTagPresenter", "com.ss.android.ugc.aweme.story.fusion.quick.StoryMomentTagPresenter", "logStoryTagShow", "()V", "0");
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        V(this.j);
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f12869m = rootView;
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<C2081007yn> qLiveData3;
        QLiveData<C1672530tW4> qLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData4 = c1655810t56.e) != null) {
            qLiveData4.observe(fragment, new AObjectS157S0100000_19(this, 92));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null && (qLiveData3 = c1655810t562.f) != null) {
            qLiveData3.observe(fragment, new AObjectS157S0100000_19(this, 93));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.T) != null) {
            qLiveData2.observe(fragment, new AObjectS157S0100000_19(this, 94));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            qLiveData.observe(fragment, new AObjectS157S0100000_19(this, 95));
        }
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null && (qArchLiveData = c1655810t563.s) != null) {
            qArchLiveData.observe(fragment, new AObjectS157S0100000_19(this, 96));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x019f, code lost:
    
        if (r0 == null) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.story.fusion.quick.StoryMomentTagPresenter.V(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static String W(Context context, Aweme aweme) {
        String string;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJIJIIJIL(aweme) || privacyPermissionService.LJIJI(aweme) ? SettingsManager.getInstance().getBooleanValue("story_tag_text_remove_mate", true) || context == null || (string = context.getString(R.string.__res_0x7f112e75)) == null : !privacyPermissionService.LJJIJIL(aweme) || context == null || (string = context.getString(R.string.__res_0x7f112e74)) == null) {
            string = "";
        }
        if (!MomentService.INSTANCE.LJJJJZI(aweme)) {
            return "";
        }
        return string;
    }
}
