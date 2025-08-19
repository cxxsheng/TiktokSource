package com.ss.android.ugc.aweme.familiar.friends_story.service;

import X.AnonymousClass1463;
import X.C1023990ce2;
import X.C1025110cfq;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.friends_story.pop.StoryFlowPublishPopNotice;
import com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FamiliarStoryFlowServiceImpl implements IFamiliarStoryFlowService {
    public static volatile FamiliarStoryFlowServiceImpl LIZ;

    public static FamiliarStoryFlowServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarStoryFlowServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarStoryFlowServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final boolean isNewStoryFlowEnable() {
        return StoryExpManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final void forceSyncFocusItem() {
        Fragment fragment;
        LifecycleOwner lifecycleOwner = C1025110cfq.LIZIZ;
        if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null) {
            ((C1023990ce2) ViewModelProviders.of(fragment).get(C1023990ce2.class)).g.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final String getAnchoredPlayAid() {
        Fragment fragment;
        FamiliarFeed value;
        Aweme aweme;
        LifecycleOwner lifecycleOwner = C1025110cfq.LIZIZ;
        if (!(lifecycleOwner instanceof Fragment) || (fragment = (Fragment) lifecycleOwner) == null || (value = ((C1023990ce2) ViewModelProviders.of(fragment).get(C1023990ce2.class)).d.getValue()) == null || (aweme = value.getAweme()) == null) {
            return null;
        }
        return aweme.getAid();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final String getStoryFlowDetailCommentHint(FragmentActivity fragmentActivity) {
        Intent intent;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null) {
            return intent.getStringExtra("extra_story_flow_modify_comment_hint");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final boolean isStoryFlowDetailPage(FragmentActivity fragmentActivity) {
        if (!StoryExpManager.LIZ() || !(fragmentActivity instanceof AnonymousClass1463) || !fragmentActivity.getIntent().getBooleanExtra("extra_is_story_flow_detail", false)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final DuxPopupNotice getPublishSnackBar(Context context, Aweme aweme) {
        StoryFlowPublishPopNotice.LIZ.getClass();
        return StoryFlowPublishPopNotice.LIZ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final void putInteractiveInfoInDisk(String str, InteractiveInfo interactiveInfo) {
        Intrinsics.checkNotNullParameter(interactiveInfo, "interactiveInfo");
        if (str == null) {
            return;
        }
        Lazy lazy = Story2DiskCache.LIZ;
        Story2DiskCache.LIZJ.put(str, interactiveInfo);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final String storyFlowDetailPageMob(FragmentActivity fragmentActivity, Boolean bool) {
        if (fragmentActivity == null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) topActivity;
            } else {
                fragmentActivity = null;
            }
        }
        if (isStoryFlowDetailPage(fragmentActivity)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowService
    public final boolean storyFlowPageMob(FragmentActivity fragmentActivity, Boolean bool) {
        if (fragmentActivity == null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) topActivity;
            } else {
                fragmentActivity = null;
            }
        }
        if (!isStoryFlowDetailPage(fragmentActivity) && !FamiliarTabService.INSTANCE.baseService().LLIL()) {
            return false;
        }
        return true;
    }
}
