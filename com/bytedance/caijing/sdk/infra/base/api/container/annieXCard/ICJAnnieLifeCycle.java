package com.bytedance.caijing.sdk.infra.base.api.container.annieXCard;

import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public interface ICJAnnieLifeCycle {

    /* loaded from: classes17.dex */
    public static final class DefaultImpls {
        public static void onDataUpdated(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard) {
        }

        public static void onFirstLoadPerfReady(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard, JSONObject jSONObject) {
        }

        public static void onFirstScreen(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard) {
        }

        public static void onLoadFail(ICJAnnieLifeCycle iCJAnnieLifeCycle, Uri uri, Throwable e, ICJAnnieCard iCJAnnieCard) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
        }

        public static void onLoadFailed(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard, CJLynxError cJLynxError) {
        }

        public static void onLoadStart(ICJAnnieLifeCycle iCJAnnieLifeCycle, Uri uri, ICJAnnieCard iCJAnnieCard) {
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        public static void onLoadUriSuccess(ICJAnnieLifeCycle iCJAnnieLifeCycle, Uri uri, ICJAnnieCard iCJAnnieCard) {
        }

        public static void onModuleMethodInvoked(ICJAnnieLifeCycle iCJAnnieLifeCycle, String str, String str2, int i) {
        }

        public static void onPageStart(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard, String str) {
        }

        public static void onPageUpdate(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard) {
        }

        public static void onReceivedError(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard, CJLynxError cJLynxError) {
        }

        public static void onRuntimeReady(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard) {
        }

        public static void onTimingSetup(ICJAnnieLifeCycle iCJAnnieLifeCycle, Map<String, Object> map) {
        }

        public static void onTimingUpdate(ICJAnnieLifeCycle iCJAnnieLifeCycle, Map<String, Object> map, Map<String, Long> map2, String str) {
        }

        public static void onUpdatePerfReady(ICJAnnieLifeCycle iCJAnnieLifeCycle, ICJAnnieCard iCJAnnieCard, JSONObject jSONObject) {
        }

        public static String shouldRedirectImageUrl(ICJAnnieLifeCycle iCJAnnieLifeCycle, String str) {
            return null;
        }
    }

    void onDataUpdated(ICJAnnieCard iCJAnnieCard);

    void onFirstLoadPerfReady(ICJAnnieCard iCJAnnieCard, JSONObject jSONObject);

    void onFirstScreen(ICJAnnieCard iCJAnnieCard);

    void onLoadFail(Uri uri, Throwable th, ICJAnnieCard iCJAnnieCard);

    void onLoadFailed(ICJAnnieCard iCJAnnieCard, CJLynxError cJLynxError);

    void onLoadStart(Uri uri, ICJAnnieCard iCJAnnieCard);

    void onLoadUriSuccess(Uri uri, ICJAnnieCard iCJAnnieCard);

    void onModuleMethodInvoked(String str, String str2, int i);

    void onPageStart(ICJAnnieCard iCJAnnieCard, String str);

    void onPageUpdate(ICJAnnieCard iCJAnnieCard);

    void onReceivedError(ICJAnnieCard iCJAnnieCard, CJLynxError cJLynxError);

    void onRuntimeReady(ICJAnnieCard iCJAnnieCard);

    void onTimingSetup(Map<String, Object> map);

    void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str);

    void onUpdatePerfReady(ICJAnnieCard iCJAnnieCard, JSONObject jSONObject);

    String shouldRedirectImageUrl(String str);
}
