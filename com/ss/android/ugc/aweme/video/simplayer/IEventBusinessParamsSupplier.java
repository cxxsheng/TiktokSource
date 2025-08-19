package com.ss.android.ugc.aweme.video.simplayer;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes36.dex */
public interface IEventBusinessParamsSupplier {
    public static final IEventBusinessParamsSupplier DEF = new IEventBusinessParamsSupplier() { // from class: com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier.1
        @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
        public final Map<String, String> getVideoPlayBlockInfo(String str, Object obj) {
            return new HashMap();
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
        public final Map<String, String> getVideoPlayEndInfo(String str, Object obj) {
            return new HashMap();
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
        public final Map<String, String> getVideoPlayFail(String str, Object obj) {
            return new HashMap();
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
        public final Map<String, String> getVideoPlayQualityInfo(String str, Object obj) {
            return new HashMap();
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
        public final Map<String, String> getVideoPlayRequestInfo(String str, Object obj) {
            return new HashMap();
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier
        public final Map<String, String> getVideoPlayRequestResponseInfo(String str, Object obj) {
            return new HashMap();
        }
    };

    Map<String, String> getVideoPlayBlockInfo(String str, Object obj);

    Map<String, String> getVideoPlayEndInfo(String str, Object obj);

    Map<String, String> getVideoPlayFail(String str, Object obj);

    Map<String, String> getVideoPlayQualityInfo(String str, Object obj);

    Map<String, String> getVideoPlayRequestInfo(String str, Object obj);

    Map<String, String> getVideoPlayRequestResponseInfo(String str, Object obj);
}
