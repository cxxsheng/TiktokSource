package com.ss.android.ugc.aweme.social.camera.config.base;

import X.C0LD2;
import X.C0QTT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.feature.album.MultiMode;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.features.FeatureAlbum;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS313S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DefaultFeatureConfigMerger implements C0QTT {
    @Override // X.C0QTT
    public final PageAlbum LIZ(PageAlbum pageAlbum) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(pageAlbum, "<this>");
        FeatureAlbum feature = pageAlbum.getFeature();
        if (feature == null) {
            feature = new FeatureAlbum(null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null);
        } else {
            C0LD2.LIZ(feature, FeatureAlbum.class, new ALambdaS313S0000000_16(0));
            try {
                Result.m1866constructorimpl(feature);
                objCreateFailure = feature;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.ba.DefaultFeatureConfigMerger", "merp", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("merge social camera but prams not compat: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            }
        }
        Boolean bool = Boolean.TRUE;
        feature.setEnableDraft(bool);
        MultiMode multiMode = feature.getMultiMode();
        if (multiMode == null) {
            multiMode = MultiMode.MULTI_MODE_MULTI;
        }
        feature.setMultiMode(multiMode);
        Boolean addLivePhotoTab = feature.getAddLivePhotoTab();
        if (addLivePhotoTab == null) {
            addLivePhotoTab = bool;
        }
        feature.setAddLivePhotoTab(addLivePhotoTab);
        Boolean enableLivePhoto = feature.getEnableLivePhoto();
        if (enableLivePhoto == null) {
            enableLivePhoto = bool;
        }
        feature.setEnableLivePhoto(enableLivePhoto);
        feature.setHideBottomBarWhenEnter(true);
        feature.setNextButtonBackground(Integer.valueOf(R.drawable.__res_0x7f085c08));
        feature.setDisableNotes(bool);
        pageAlbum.setFeature(feature);
        return pageAlbum;
    }
}
