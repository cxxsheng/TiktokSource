package com.bytedance.caijing.sdk.infra.base.api.container.jsworker;

import android.content.Context;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJJSWorkerModel implements ICJTag {
    public static final Companion Companion = new Companion();
    public Context context;
    public Map<String, Object> globalProps;
    public Map<String, IJSBMethod> jsbMap;
    public IJSWorkerLifecycle lifecycle;
    public String tag = "default";

    public static final class Companion {

        public static final class Builder {
            public Context context;
            public Map<String, Object> globalProps;
            public Map<String, IJSBMethod> jsbMap;
            public IJSWorkerLifecycle lifecycle;
            public String tag = "default";

            public static final class JSWorkerLifecycleWrapper implements IJSWorkerLifecycle, ICJTag {
                public final IJSWorkerLifecycle lifecycle;

                @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
                public String CJTag() {
                    return "CJJSWorkerLifecycleWrapper";
                }

                public final IJSWorkerLifecycle getLifecycle() {
                    return this.lifecycle;
                }

                public JSWorkerLifecycleWrapper(IJSWorkerLifecycle iJSWorkerLifecycle) {
                    this.lifecycle = iJSWorkerLifecycle;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsworker.CJJSWorkerModel.IJSWorkerLifecycle
                public void onJSError(String error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jsError: ");
                    sb.append(error);
                    ICJTagKt.e(this, StringBuilderCache.release(sb), null);
                    IJSWorkerLifecycle iJSWorkerLifecycle = this.lifecycle;
                    if (iJSWorkerLifecycle != null) {
                        iJSWorkerLifecycle.onJSError(error);
                    }
                }
            }

            public final Context getContext() {
                return this.context;
            }

            public final CJJSWorkerModel build() {
                Map<String, Object> linkedHashMap = this.globalProps;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                this.globalProps = linkedHashMap;
                linkedHashMap.put("cj_JSWorker", ProfileManager.VERSION);
                CJJSWorkerModel cJJSWorkerModel = new CJJSWorkerModel();
                cJJSWorkerModel.setTag(this.tag);
                cJJSWorkerModel.setContext(this.context);
                cJJSWorkerModel.setGlobalProps(this.globalProps);
                cJJSWorkerModel.setJsbMap(this.jsbMap);
                cJJSWorkerModel.setLifecycle(new JSWorkerLifecycleWrapper(this.lifecycle));
                return cJJSWorkerModel;
            }

            public final void setContext(Context context) {
                this.context = context;
            }

            public final Builder withContext(Context context) {
                this.context = context;
                return this;
            }

            public final Builder withGlobalProps(Map<String, Object> map) {
                this.globalProps = map;
                return this;
            }

            public final Builder withLifeCycle(IJSWorkerLifecycle lifecycle) {
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                this.lifecycle = lifecycle;
                return this;
            }

            public final Builder withTag(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                this.tag = tag;
                return this;
            }

            public Builder(Context context) {
                this.context = context;
            }

            public final Builder withJSBridge(String jsbName, IJSBMethod jsb) {
                Intrinsics.checkNotNullParameter(jsbName, "jsbName");
                Intrinsics.checkNotNullParameter(jsb, "jsb");
                if (this.jsbMap == null) {
                    this.jsbMap = new LinkedHashMap();
                }
                Map<String, IJSBMethod> map = this.jsbMap;
                if (map != null) {
                    map.put(jsbName, jsb);
                }
                return this;
            }
        }
    }

    public interface IJSWorkerLifecycle {
        void onJSError(String str);
    }

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public String CJTag() {
        return "CJJSWorkerModel";
    }

    public final Context getContext() {
        return this.context;
    }

    public final Map<String, Object> getGlobalProps() {
        return this.globalProps;
    }

    public final Map<String, IJSBMethod> getJsbMap() {
        return this.jsbMap;
    }

    public final IJSWorkerLifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setGlobalProps(Map<String, Object> map) {
        this.globalProps = map;
    }

    public final void setJsbMap(Map<String, IJSBMethod> map) {
        this.jsbMap = map;
    }

    public final void setLifecycle(IJSWorkerLifecycle iJSWorkerLifecycle) {
        this.lifecycle = iJSWorkerLifecycle;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }
}
