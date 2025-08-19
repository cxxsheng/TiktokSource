package com.ss.android.ugc.aweme.services.video;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IVegaCacheManager {

    public interface LazyNotifier {
        void onAnchorInfoLoaded(String str, UrlModel urlModel, String str2);
    }

    public interface LazyVegaHashTagNotifier {
        void onVegaHashTagLoaded(List<String> list);
    }

    String changeSourceInfo(String str, String str2, CommerceModel commerceModel);

    void fillShareIdIfNeed(String str, String str2, LinkedHashMap<String, String> linkedHashMap, CommerceModel commerceModel);

    void getShareIdFromSourceInfo(String str, String str2, String str3);

    @Deprecated(message = "不再维护,使用getVegaAnchorCacheInfo获取锚点信息")
    Pair<String, String> getSourceInfoAnchorClientKeyInfo(String str, String str2);

    Pair<Integer, VegaAnchorInfo> getVegaAnchorCacheInfo(String str, String str2);

    Pair<Integer, List<String>> getVegaHashTagCacheInfo(String str, String str2);

    VegaAnchorInfo observeVegaAnchorLoad(String str, LifecycleOwner lifecycleOwner, String str2, LazyNotifier lazyNotifier);

    List<String> observeVegaHashTagLoad(String str, LifecycleOwner lifecycleOwner, String str2, LazyVegaHashTagNotifier lazyVegaHashTagNotifier);

    boolean supportHandleClientKey(String str);

    public static final class VegaAnchorInfo {
        public final UrlModel iconUrlModel;
        public final String id;
        public final String name;

        public final VegaAnchorInfo copy(String name, UrlModel urlModel, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new VegaAnchorInfo(name, urlModel, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VegaAnchorInfo)) {
                return false;
            }
            VegaAnchorInfo vegaAnchorInfo = (VegaAnchorInfo) obj;
            return Intrinsics.areEqual(this.name, vegaAnchorInfo.name) && Intrinsics.areEqual(this.iconUrlModel, vegaAnchorInfo.iconUrlModel) && Intrinsics.areEqual(this.id, vegaAnchorInfo.id);
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            UrlModel urlModel = this.iconUrlModel;
            int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
            String str = this.id;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VegaAnchorInfo(name=");
            sb.append(this.name);
            sb.append(", iconUrlModel=");
            sb.append(this.iconUrlModel);
            sb.append(", id=");
            sb.append(this.id);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final UrlModel getIconUrlModel() {
            return this.iconUrlModel;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public VegaAnchorInfo(String name, UrlModel urlModel, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.iconUrlModel = urlModel;
            this.id = str;
        }
    }
}
