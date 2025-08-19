package com.ss.android.ugc.aweme.services.external;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public interface ISingleCreationService {
    void closePage(Activity activity, SCreationPageTag sCreationPageTag);

    void finishVideoRecordNewActivityCompat(Activity activity);

    LifecycleOwner getLifecycleOwnerCompat(LifecycleOwner lifecycleOwner);

    @Deprecated(message = "请使用getLifecycleOwnerCompat", replaceWith = @ReplaceWith(expression = "getLifecycleOwnerCompatV1(lifecycleOwner)", imports = {}))
    LifecycleOwner getLifecycleOwnerCompatV1(LifecycleOwner lifecycleOwner);

    ViewModelProvider getViewModelProviderCompat(FragmentActivity fragmentActivity);

    @Deprecated(message = "请使用getViewModelProviderCompat", replaceWith = @ReplaceWith(expression = "getViewModelProviderCompatV1(activity)", imports = {}))
    ViewModelProvider getViewModelProviderCompatV1(FragmentActivity fragmentActivity);

    boolean isRecordPageCompat(Activity activity);

    public static final class DefaultImpls {
        @Deprecated(message = "请使用getLifecycleOwnerCompat", replaceWith = @ReplaceWith(expression = "getLifecycleOwnerCompatV1(lifecycleOwner)", imports = {}))
        public static LifecycleOwner getLifecycleOwnerCompatV1(ISingleCreationService iSingleCreationService, LifecycleOwner lifecycleOwner) {
            return iSingleCreationService.getLifecycleOwnerCompat(lifecycleOwner);
        }

        @Deprecated(message = "请使用getViewModelProviderCompat", replaceWith = @ReplaceWith(expression = "getViewModelProviderCompatV1(activity)", imports = {}))
        public static ViewModelProvider getViewModelProviderCompatV1(ISingleCreationService iSingleCreationService, FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return iSingleCreationService.getViewModelProviderCompat(activity);
        }
    }
}
