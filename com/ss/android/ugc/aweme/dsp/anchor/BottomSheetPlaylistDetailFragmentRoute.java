package com.ss.android.ugc.aweme.dsp.anchor;

import X.C2191631AjG;
import X.C2191681AjL;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.route.IRouteAction;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BottomSheetPlaylistDetailFragmentRoute implements IRouteAction {
    public static final C2191681AjL Companion = new Object() { // from class: X.1AjL
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String string;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        if (bundle != null && (string = bundle.getString("playlistId")) != null) {
            String string2 = bundle.getString("page", "extra route uri unknown page");
            String string3 = bundle.getString("enter_from", "extra route uri unknown enter_from");
            String string4 = bundle.getString("previous_page", "extra route uri unknown previous_page");
            String string5 = bundle.getString("queue_name", "extra route uri unknown queue_name");
            String string6 = bundle.getString("enter_method", "extra route uri unknown enter_method");
            String string7 = bundle.getString("group_id", "extra route uri unknown group_id");
            String string8 = bundle.getString("author_id", "extra route uri unknown author_id");
            String string9 = bundle.getString("music_id", "extra route uri unknown music_id");
            String string10 = bundle.getString("is_from_shoot_guide", "0");
            DiversionDialogTechData diversionDialogTechData = (DiversionDialogTechData) bundle.getParcelable("guide_use_luna_info");
            boolean z = bundle.getBoolean("is_music_target", false);
            String string11 = bundle.getString("show_source", "");
            C2191631AjG c2191631AjG = FeedMusicPlaylistDetailFragment.Companion;
            Intrinsics.checkNotNull(string2);
            Intrinsics.checkNotNull(string3);
            Intrinsics.checkNotNull(string4);
            Intrinsics.checkNotNull(string5);
            Intrinsics.checkNotNull(string6);
            Intrinsics.checkNotNull(string9);
            Intrinsics.checkNotNull(string7);
            Intrinsics.checkNotNull(string8);
            Intrinsics.checkNotNull(string10);
            Boolean boolValueOf = Boolean.valueOf(z);
            Intrinsics.checkNotNull(string11);
            c2191631AjG.getClass();
            FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragmentLIZ = C2191631AjG.LIZ(string, string2, string3, string4, string5, string6, string9, string7, string8, string10, diversionDialogTechData, boolValueOf, 0, string11);
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            if (fragmentActivity != null) {
                if (!fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
                    feedMusicPlaylistDetailFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BottomSheetPlaylistDetailFragment");
                }
            } else {
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) validTopActivity) != null) {
                    if (!fragmentActivity2.isDestroyed() && !fragmentActivity2.isFinishing()) {
                        feedMusicPlaylistDetailFragmentLIZ.show(fragmentActivity2.getSupportFragmentManager(), "BottomSheetPlaylistDetailFragment");
                    }
                } else {
                    EnsureManager.ensureNotReachHere("Can't show BottomSheetPlaylistDetailFragment without a FragmentActivity");
                }
            }
            return new Object();
        }
        return new Object();
    }
}
