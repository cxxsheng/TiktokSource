package com.ss.android.ugc.aweme.im.sdk.detail.api;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class BaseGroupChatDetailFragment extends DialogFragment implements FragmentManager.OnBackStackChangedListener, SceneInterface {
    public int backStackEntryCountWhenAddListener;
    public FragmentManager fragmentManagerForListener;
    public Callback<Object> mCallback;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/api/BaseGroupChatDetailFragment";
    }

    public String getSceneSimpleName() {
        return "BaseGroupChatDetailFragment";
    }

    public final Callback<Object> getMCallback() {
        return this.mCallback;
    }

    @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public void onBackStackChanged() {
        int backStackEntryCount;
        int i;
        View view = getView();
        if (view != null) {
            FragmentManager fragmentManager = this.fragmentManagerForListener;
            if (fragmentManager != null) {
                backStackEntryCount = fragmentManager.getBackStackEntryCount();
            } else {
                backStackEntryCount = 0;
            }
            if (backStackEntryCount == this.backStackEntryCountWhenAddListener) {
                i = 1;
            } else {
                i = 4;
            }
            view.setImportantForAccessibility(i);
        }
    }

    public final void setCallback(Callback<Object> callback) {
        this.mCallback = callback;
    }

    public final void setMCallback(Callback<Object> callback) {
        this.mCallback = callback;
    }

    public final void addBackStackListener(FragmentManager fm) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.fragmentManagerForListener = fm;
        this.backStackEntryCountWhenAddListener = fm.getBackStackEntryCount();
        fm.removeOnBackStackChangedListener(this);
        fm.addOnBackStackChangedListener(this);
    }
}
