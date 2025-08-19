package com.ss.android.ugc.aweme.services.mvtheme;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class OpenEditPageWithMvThemeParam {
    public final FragmentActivity activity;
    public final TinyCameraToolSession cameraSession;
    public final Effect effect;
    public final Map<String, Object> extra;
    public final Bundle imSceneParams;
    public final Function1<Boolean, Unit> onFinishCallback;
    public final List<String> srcFilePathList;
    public final List<String> urlPrefixList;

    public final OpenEditPageWithMvThemeParam copy(FragmentActivity activity, TinyCameraToolSession cameraSession, List<String> srcFilePathList, Effect effect, List<String> urlPrefixList, Map<String, Object> extra, Function1<? super Boolean, Unit> function1, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraSession, "cameraSession");
        Intrinsics.checkNotNullParameter(srcFilePathList, "srcFilePathList");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new OpenEditPageWithMvThemeParam(activity, cameraSession, srcFilePathList, effect, urlPrefixList, extra, function1, bundle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenEditPageWithMvThemeParam)) {
            return false;
        }
        OpenEditPageWithMvThemeParam openEditPageWithMvThemeParam = (OpenEditPageWithMvThemeParam) obj;
        return Intrinsics.areEqual(this.activity, openEditPageWithMvThemeParam.activity) && Intrinsics.areEqual(this.cameraSession, openEditPageWithMvThemeParam.cameraSession) && Intrinsics.areEqual(this.srcFilePathList, openEditPageWithMvThemeParam.srcFilePathList) && Intrinsics.areEqual(this.effect, openEditPageWithMvThemeParam.effect) && Intrinsics.areEqual(this.urlPrefixList, openEditPageWithMvThemeParam.urlPrefixList) && Intrinsics.areEqual(this.extra, openEditPageWithMvThemeParam.extra) && Intrinsics.areEqual(this.onFinishCallback, openEditPageWithMvThemeParam.onFinishCallback) && Intrinsics.areEqual(this.imSceneParams, openEditPageWithMvThemeParam.imSceneParams);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.activity.hashCode() * 31) + this.cameraSession.hashCode()) * 31) + this.srcFilePathList.hashCode()) * 31) + this.effect.hashCode()) * 31) + this.urlPrefixList.hashCode()) * 31) + this.extra.hashCode()) * 31;
        Function1<Boolean, Unit> function1 = this.onFinishCallback;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Bundle bundle = this.imSceneParams;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenEditPageWithMvThemeParam(activity=");
        sb.append(this.activity);
        sb.append(", cameraSession=");
        sb.append(this.cameraSession);
        sb.append(", srcFilePathList=");
        sb.append(this.srcFilePathList);
        sb.append(", effect=");
        sb.append(this.effect);
        sb.append(", urlPrefixList=");
        sb.append(this.urlPrefixList);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", onFinishCallback=");
        sb.append(this.onFinishCallback);
        sb.append(", imSceneParams=");
        sb.append(this.imSceneParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final TinyCameraToolSession getCameraSession() {
        return this.cameraSession;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final Bundle getImSceneParams() {
        return this.imSceneParams;
    }

    public final Function1<Boolean, Unit> getOnFinishCallback() {
        return this.onFinishCallback;
    }

    public final List<String> getSrcFilePathList() {
        return this.srcFilePathList;
    }

    public final List<String> getUrlPrefixList() {
        return this.urlPrefixList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OpenEditPageWithMvThemeParam(FragmentActivity activity, TinyCameraToolSession cameraSession, List<String> srcFilePathList, Effect effect, List<String> urlPrefixList, Map<String, Object> extra, Function1<? super Boolean, Unit> function1, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraSession, "cameraSession");
        Intrinsics.checkNotNullParameter(srcFilePathList, "srcFilePathList");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.activity = activity;
        this.cameraSession = cameraSession;
        this.srcFilePathList = srcFilePathList;
        this.effect = effect;
        this.urlPrefixList = urlPrefixList;
        this.extra = extra;
        this.onFinishCallback = function1;
        this.imSceneParams = bundle;
    }
}
