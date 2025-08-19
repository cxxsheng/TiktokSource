package com.bytedance.android.livesdkapi.jsb;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface IExternalLiveLynxCallback {
    boolean enableInvoke(String str, JSONObject jSONObject, String str2);

    boolean onFallback(int i, String str);

    void onFirstScreen(View view);

    void onInnerFallback(int i, String str);

    void onLoadFailed(View view, String str);

    void onLoadSuccess(View view);

    void onPageStart(View view, String str);

    void onReceivedError(View view, String str);

    void onRuntimeReady(View view);

    void onScrollStart(View view, ExternalLiveLynxScrollInfo externalLiveLynxScrollInfo);

    void onScrollStop(View view, ExternalLiveLynxScrollInfo externalLiveLynxScrollInfo);

    void onTemplateLoaded(View view, boolean z);

    void onTemplateLoaded(View view, boolean z, String str);

    /* loaded from: classes26.dex */
    public static final class ExternalLiveLynxScrollInfo {
        public final String LIZ;
        public final String LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ExternalLiveLynxScrollInfo) {
                return CheckNpe.checkEqual(((ExternalLiveLynxScrollInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("IExternalLiveLynxCallback$ExternalLiveLynxScrollInfo:%s,%s", LIZ());
        }

        public final String getScrollMonitorTag() {
            return this.LIZIZ;
        }

        public final String getTagName() {
            return this.LIZ;
        }

        public ExternalLiveLynxScrollInfo(String tagName, String scrollMonitorTag) {
            Intrinsics.checkNotNullParameter(tagName, "tagName");
            Intrinsics.checkNotNullParameter(scrollMonitorTag, "scrollMonitorTag");
            this.LIZ = tagName;
            this.LIZIZ = scrollMonitorTag;
        }
    }
}
