package com.ss.android.ugc.aweme.services.composer.flow.service;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public interface IFlowControlUIAlbum {

    public static final class DefaultImpls {
        public static boolean isAlbumHideFirstItemIfNoPermission(IFlowControlUIAlbum iFlowControlUIAlbum) {
            return false;
        }

        public static void setLifecycleOwner(IFlowControlUIAlbum iFlowControlUIAlbum, LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        }

        public static boolean showStoragePermissionGuideDialog(IFlowControlUIAlbum iFlowControlUIAlbum, Context context, Function0<Unit> onGoSetting) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onGoSetting, "onGoSetting");
            return false;
        }
    }

    View getAlbumFirstItemView(Context context);

    FlowControlUIAlbumBottom getBottomView(Context context);

    FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context);

    View getTopView(Context context);

    String getUITag();

    void initData(int i, MutableLiveData<Integer> mutableLiveData);

    boolean isAlbumHideFirstItemIfNoPermission();

    void setLifecycleOwner(LifecycleOwner lifecycleOwner);

    boolean shouldShowAlbumFirstItemView();

    boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0);
}
