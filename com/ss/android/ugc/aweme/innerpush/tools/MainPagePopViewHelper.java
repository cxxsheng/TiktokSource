package com.ss.android.ugc.aweme.innerpush.tools;

import X.C1BXO;
import X.C1D5G;
import X.InterfaceC853700XUf;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.closefriends.popview.CloseFriendsFeedTrigger;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarFeedPageSelected;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarPopViewTrigger;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.MainPopViewTrigger;
import com.ss.android.ugc.aweme.main.manager.VolumeChangeTrigger;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes33.dex */
public final class MainPagePopViewHelper {
    public static final MainPagePopViewHelper INSTANCE = new MainPagePopViewHelper();
    public static final List<String> addUserProfileRegistryIdList;
    public static final List<Trigger> strongTriggerList;
    public static final List<String> userProfileRegistryIdList;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ThemeGuideRegistry");
        arrayList.add("FillCollegePopViewRegistry");
        arrayList.add("PrivacyFavoriteGuideRegistry");
        arrayList.add("UniqueIdGuideRegistry");
        arrayList.add("AvatarAndNickNameGuideRegistry");
        arrayList.add("RecommendUserDialogRegistryForProfile");
        userProfileRegistryIdList = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("SignatureOptPanelRegistry");
        arrayList2.add("CompleteProfileV2Registry");
        arrayList2.add("CloseFollowingListRegistry");
        arrayList2.add("CollectFolderConvertRegistry");
        arrayList2.add("ProfileGuideFillFlowMeTabRegistry");
        arrayList2.add("CollectOpenProfileGuideRegistry");
        addUserProfileRegistryIdList = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(MainPopViewTrigger.LIZ);
        arrayList3.add(MessagePopViewTrigger.LIZ);
        arrayList3.add(FamiliarPopViewTrigger.LIZ);
        arrayList3.add(FamiliarFeedPageSelected.LIZ);
        arrayList3.add(PublishSuccessPopViewTrigger.LIZ);
        arrayList3.add(VolumeChangeTrigger.LIZ);
        arrayList3.add(CloseFriendsFeedTrigger.LIZ);
        strongTriggerList = arrayList3;
    }

    private final boolean isDialogShowingInMainPageV2() {
        List<String> listLJFF = PopViewManager.LJFF();
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.DEFAULT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exp showingPopViewTags ");
        sb.append(listLJFF.size());
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (HomepageCommonService.LJII().LJIJJLI()) {
            InnerPushLog2.i(innerPushModuleTag, "isDialogShowingInMainPage IHomepageService show", null);
            return true;
        }
        if (MainActivityTabServiceImpl.LJI().LIZ(currentActivity)) {
            InnerPushLog2.i(innerPushModuleTag, "isUnderProfileTab", null);
            for (String str : addUserProfileRegistryIdList) {
                if (listLJFF.contains(str)) {
                    InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.DEFAULT;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("evade UserProfileRegistryId: ");
                    sb2.append(str);
                    InnerPushLog2.i(innerPushModuleTag2, StringBuilderCache.release(sb2), null);
                    return true;
                }
            }
        }
        for (Trigger trigger : strongTriggerList) {
            if (!PopViewManager.LJI(trigger).isEmpty()) {
                InnerPushModuleTag innerPushModuleTag3 = InnerPushModuleTag.DEFAULT;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("showing popview ");
                sb3.append(trigger);
                InnerPushLog2.i(innerPushModuleTag3, StringBuilderCache.release(sb3), null);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isDialogShowingInMainPage() {
        String simpleName;
        boolean zIsEmpty;
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (HomepageCommonService.LJII().LJIJJLI()) {
            InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "global window showing", null);
            return true;
        }
        if (currentActivity instanceof IMainActivity) {
            IMainActivity iMainActivity = (IMainActivity) currentActivity;
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null && mPFHomeTabBubbleAbility.V01() != null) {
                return true;
            }
            InterfaceC853700XUf mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility();
            if (mPFHomeCaptionAbility != null && mPFHomeCaptionAbility.lk()) {
                ALog.d("MainPagePopViewHelper", "show push fail, homepage caption is showing");
                return true;
            }
            if (iMainActivity.getCurFragment() instanceof C1BXO) {
                if ((!PopViewManager.LJI(FamiliarPopViewTrigger.LIZ).isEmpty()) || (!PopViewManager.LJI(FamiliarFeedPageSelected.LIZ).isEmpty())) {
                    return true;
                }
                return false;
            }
            Fragment curFragment = iMainActivity.getCurFragment();
            if (curFragment != null && (simpleName = curFragment.getClass().getSimpleName()) != null) {
                switch (simpleName.hashCode()) {
                    case -870435373:
                        if (!simpleName.equals("FeedFamiliarFragment") || (!(!PopViewManager.LJI(FamiliarPopViewTrigger.LIZ).isEmpty()) && !(!PopViewManager.LJI(FamiliarFeedPageSelected.LIZ).isEmpty()))) {
                        }
                        break;
                    case 1142609737:
                        if (simpleName.equals("MainFragment")) {
                            zIsEmpty = PopViewManager.LJI(MainPopViewTrigger.LIZ).isEmpty();
                            break;
                        }
                        break;
                    case 1195144109:
                        if (simpleName.equals("MyProfileFragment")) {
                            List<String> listLJFF = PopViewManager.LJFF();
                            Iterator<T> it = userProfileRegistryIdList.iterator();
                            while (it.hasNext()) {
                                if (listLJFF.contains(it.next())) {
                                    break;
                                }
                            }
                            break;
                        }
                        break;
                    case 1467383772:
                        if (simpleName.equals("MessagesFragment")) {
                            zIsEmpty = PopViewManager.LJI(MessagePopViewTrigger.LIZ).isEmpty();
                            break;
                        }
                        break;
                }
                return true;
            }
        }
        return false;
    }
}
