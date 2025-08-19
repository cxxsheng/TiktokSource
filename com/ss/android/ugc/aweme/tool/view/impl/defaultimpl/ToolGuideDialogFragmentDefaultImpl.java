package com.ss.android.ugc.aweme.tool.view.impl.defaultimpl;

import X.InterfaceC827380WQz;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.tool.view.IToolGuideDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ToolGuideDialogFragmentDefaultImpl extends DialogFragment implements IToolGuideDialogFragment, SceneInterface {
    public static volatile ToolGuideDialogFragmentDefaultImpl singletonServiceImplInstanceOfSPI;
    public InterfaceC827380WQz clickShotListener;

    public static ToolGuideDialogFragmentDefaultImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (ToolGuideDialogFragmentDefaultImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new ToolGuideDialogFragmentDefaultImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tool/view/impl/defaultimpl/ToolGuideDialogFragmentDefaultImpl";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ToolGuideDialogFragmentDefaultImpl";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tool.view.IToolGuideDialogFragment
    public void show(FragmentActivity fragmentActivity) {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.tool.view.IToolGuideDialogFragment
    public void setShotClickListener(InterfaceC827380WQz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickShotListener = listener;
    }

    public static IToolGuideDialogFragment createIToolGuideDialogFragmentbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IToolGuideDialogFragment.class, z);
        if (serviceFromMap != null) {
            return (IToolGuideDialogFragment) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
