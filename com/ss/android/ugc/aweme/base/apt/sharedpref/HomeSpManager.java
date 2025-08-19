package com.ss.android.ugc.aweme.base.apt.sharedpref;

import X.C858580XfR;
import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class HomeSpManager {
    public static Map<Class, Object> SP_MAP = new ConcurrentHashMap();

    public static <T> T getSP(Context context, Class<T> cls) {
        final Context applicationContext;
        if (context == null || (applicationContext = context.getApplicationContext()) == null || cls == null || !cls.isInterface() || !MainTabPreferences.class.equals(cls)) {
            return null;
        }
        T t2 = (T) SP_MAP.get(cls);
        if (t2 == null || !(t2 instanceof C858580XfR)) {
            T t3 = (T) new MainTabPreferences(applicationContext) { // from class: X.0XfR
                public final SharedPreferences LIZ;

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean hasAccessLocationRequested() {
                    return this.LIZ.getBoolean("hasAccessLocationRequested", false);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean hasReadPhoneStateRequested() {
                    return this.LIZ.getBoolean("hasReadPhoneStateRequested", false);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean isSecondTabLastLandFollowTab() {
                    return this.LIZ.getBoolean("secondTabLastLandFollowTab", false);
                }

                {
                    this.LIZ = KevaSpAopHook.getSharedPreferences(applicationContext, "MainTabPreferences", 0);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final String getActivityLinkFirstLaunchTime(String str) {
                    return this.LIZ.getString("activityLinkFirstLaunchTime", str);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final long getCleanEffectsLastTime(long j) {
                    return this.LIZ.getLong("cleanEffectsLastTime", j);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final long getCleanPresetLastTime(long j) {
                    return this.LIZ.getLong("cleanPresetLastTime", j);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final String getConsumedFeedsForLocationPopup(String str) {
                    return this.LIZ.getString("consumedFeedsCountForLocationPop", str);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean getShouldShowPrivacyPolicyDialog(boolean z) {
                    return this.LIZ.getBoolean("shouldShowPrivacyPolicyDialog", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final String getUnloginContentLanguage(String str) {
                    return this.LIZ.getString("unloginContentLanguage", str);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final String hasClickActivityDot(String str) {
                    return this.LIZ.getString("hasClickActivityDot", str);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final String hasClickActivityLink(String str) {
                    return this.LIZ.getString("hasClickActivityLink", str);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean hasClickSearch(boolean z) {
                    return this.LIZ.getBoolean("hasClickSearch", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean hasClosedActivityLink(boolean z) {
                    return this.LIZ.getBoolean("hasClosedActivityLink", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean hasLocationPopupShown(boolean z) {
                    return this.LIZ.getBoolean("hasLocationPopupShown", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean hasShowUnloginContentLanguageDialog(boolean z) {
                    return this.LIZ.getBoolean("hasShowUnloginContentLanguageDialog", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean hasShowedSwipeUpGuideAfterHomeTabRefresh(boolean z) {
                    return this.LIZ.getBoolean("hasShowedSwipeUpGuideAfterRefresh", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean hasShowedSwipeUpGuideAfterPullDownRefresh(boolean z) {
                    return this.LIZ.getBoolean("hasShowedSwipeUpGuideAfterPullDownRefresh", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean isCheckContentLanguageDialogWhenFirstLaunch(boolean z) {
                    return this.LIZ.getBoolean("isCheckContentLanguageDialogWhenFirstLaunch", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setAccessLocationRequested(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("hasAccessLocationRequested", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setActivityLinkFirstLaunchTime(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("activityLinkFirstLaunchTime", str);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setCheckContentLanugageDialogWhenFirstLaunch(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("isCheckContentLanguageDialogWhenFirstLaunch", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setCleanEffectsLastTime(long j) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putLong("cleanEffectsLastTime", j);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setCleanPresetLastTime(long j) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putLong("cleanPresetLastTime", j);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setClickSearch(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("hasClickSearch", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setConsumedFeedsForLocationPopup(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("consumedFeedsCountForLocationPop", str);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setHasClickActivityDot(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("hasClickActivityDot", str);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setHasClickActivityLink(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("hasClickActivityLink", str);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setHasClosedActivityLink(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("hasClosedActivityLink", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setHasLocationPopupShown(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("hasLocationPopupShown", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setHasShowUnloginContentLanguageDialog(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("hasShowUnloginContentLanguageDialog", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setHasShowedSwipeUpGuideAfterHomeTabRefresh(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("hasShowedSwipeUpGuideAfterRefresh", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setHasShowedSwipeUpGuideAfterPullDownRefresh(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("hasShowedSwipeUpGuideAfterPullDownRefresh", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setLiveSquareGuideShown(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("liveSquareGuideShowing", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setReadPhoneStateRequested(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("hasReadPhoneStateRequested", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setSecondTabLastLandFollowTab(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("secondTabLastLandFollowTab", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setShouldCleanEffectsAtFirstLaunch(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("shouldCleanEffectsAtFirstLaunch", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setShouldShowNewDislikeGuide(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("shouldShowNewDislikeGuide", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setShouldShowNewFollowLocationGuide(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("shouldShowNewFollowLocationGuide", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setShouldShowNewLikeGuide(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("shouldShowNewLikeGuide", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setShouldShowPrivacyPolicyDialog(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("shouldShowPrivacyPolicyDialog", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setShouldShowSearchGuide(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("shouldShowNewSearchGuide", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setShowFavoritesTips(boolean z) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("showFavoritesTips", z);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final void setUnloginContentLanguage(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("unloginContentLanguage", str);
                    editorEdit.apply();
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean shouldCleanEffectsAtFirstLaunch(boolean z) {
                    return this.LIZ.getBoolean("shouldCleanEffectsAtFirstLaunch", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean shouldCloseLiveSquareGuide(boolean z) {
                    return this.LIZ.getBoolean("liveSquareGuideShowing", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean shouldShowFavoritesTips(boolean z) {
                    return this.LIZ.getBoolean("showFavoritesTips", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean shouldShowNewDislikeGuide(boolean z) {
                    return this.LIZ.getBoolean("shouldShowNewDislikeGuide", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean shouldShowNewFollowLocationGuide(boolean z) {
                    return this.LIZ.getBoolean("shouldShowNewFollowLocationGuide", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean shouldShowNewLikeGuide(boolean z) {
                    return this.LIZ.getBoolean("shouldShowNewLikeGuide", z);
                }

                @Override // com.ss.android.ugc.aweme.main.MainTabPreferences
                public final boolean shouldShowSearchGuide(boolean z) {
                    return this.LIZ.getBoolean("shouldShowNewSearchGuide", z);
                }
            };
            SP_MAP.put(cls, t3);
            return t3;
        }
        return t2;
    }
}
