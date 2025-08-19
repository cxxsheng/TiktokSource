package com.ss.android.ugc.aweme.services.composer;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface ISearchVideoEditorConfig {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void supplyVideoCreationConfig(Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function2, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function22, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function23, Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function24);

    public static final class AISearchBizDataDraftModel {

        @SerializedName("callback_business_id")
        public String callbackBusinessId;

        @SerializedName("core_track_params")
        public Map<String, String> coreTrackParams;

        @SerializedName("create_aweme_params")
        public Map<String, String> createAwemeParams;

        @SerializedName("publish_params")
        public Map<String, Object> publishParams;

        public final AISearchBizDataDraftModel copy(Map<String, String> map, Map<String, Object> map2, String str, Map<String, String> map3) {
            return new AISearchBizDataDraftModel(map, map2, str, map3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AISearchBizDataDraftModel)) {
                return false;
            }
            AISearchBizDataDraftModel aISearchBizDataDraftModel = (AISearchBizDataDraftModel) obj;
            return Intrinsics.areEqual(this.createAwemeParams, aISearchBizDataDraftModel.createAwemeParams) && Intrinsics.areEqual(this.publishParams, aISearchBizDataDraftModel.publishParams) && Intrinsics.areEqual(this.callbackBusinessId, aISearchBizDataDraftModel.callbackBusinessId) && Intrinsics.areEqual(this.coreTrackParams, aISearchBizDataDraftModel.coreTrackParams);
        }

        public int hashCode() {
            Map<String, String> map = this.createAwemeParams;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            Map<String, Object> map2 = this.publishParams;
            int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
            String str = this.callbackBusinessId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Map<String, String> map3 = this.coreTrackParams;
            return iHashCode3 + (map3 != null ? map3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AISearchBizDataDraftModel(createAwemeParams=");
            sb.append(this.createAwemeParams);
            sb.append(", publishParams=");
            sb.append(this.publishParams);
            sb.append(", callbackBusinessId=");
            sb.append(this.callbackBusinessId);
            sb.append(", coreTrackParams=");
            sb.append(this.coreTrackParams);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getCallbackBusinessId() {
            return this.callbackBusinessId;
        }

        public final Map<String, String> getCoreTrackParams() {
            return this.coreTrackParams;
        }

        public final Map<String, String> getCreateAwemeParams() {
            return this.createAwemeParams;
        }

        public final Map<String, Object> getPublishParams() {
            return this.publishParams;
        }

        public AISearchBizDataDraftModel() {
            this(null, null, null, null);
        }

        public final void setCallbackBusinessId(String str) {
            this.callbackBusinessId = str;
        }

        public final void setCoreTrackParams(Map<String, String> map) {
            this.coreTrackParams = map;
        }

        public final void setCreateAwemeParams(Map<String, String> map) {
            this.createAwemeParams = map;
        }

        public final void setPublishParams(Map<String, Object> map) {
            this.publishParams = map;
        }

        public AISearchBizDataDraftModel(Map<String, String> map, Map<String, Object> map2, String str, Map<String, String> map3) {
            this.createAwemeParams = map;
            this.publishParams = map2;
            this.callbackBusinessId = str;
            this.coreTrackParams = map3;
        }
    }

    public static final class AISearchEditAnchorModel {

        @SerializedName("iconUri")
        public final String iconUri;

        @SerializedName("id")
        public final String id;

        @SerializedName("source")
        public final Integer source;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public final String title;

        @SerializedName("titleTag")
        public final String titleTag;

        @SerializedName("type")
        public final Integer type;

        public final AISearchEditAnchorModel copy(String str, String str2, Integer num, String str3, Integer num2, String str4) {
            return new AISearchEditAnchorModel(str, str2, num, str3, num2, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AISearchEditAnchorModel)) {
                return false;
            }
            AISearchEditAnchorModel aISearchEditAnchorModel = (AISearchEditAnchorModel) obj;
            return Intrinsics.areEqual(this.titleTag, aISearchEditAnchorModel.titleTag) && Intrinsics.areEqual(this.title, aISearchEditAnchorModel.title) && Intrinsics.areEqual(this.type, aISearchEditAnchorModel.type) && Intrinsics.areEqual(this.id, aISearchEditAnchorModel.id) && Intrinsics.areEqual(this.source, aISearchEditAnchorModel.source) && Intrinsics.areEqual(this.iconUri, aISearchEditAnchorModel.iconUri);
        }

        public int hashCode() {
            String str = this.titleTag;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.type;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str3 = this.id;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num2 = this.source;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str4 = this.iconUri;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AISearchEditAnchorModel(titleTag=");
            sb.append(this.titleTag);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", id=");
            sb.append(this.id);
            sb.append(", source=");
            sb.append(this.source);
            sb.append(", iconUri=");
            sb.append(this.iconUri);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getIconUri() {
            return this.iconUri;
        }

        public final String getId() {
            return this.id;
        }

        public final Integer getSource() {
            return this.source;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getTitleTag() {
            return this.titleTag;
        }

        public final Integer getType() {
            return this.type;
        }

        public AISearchEditAnchorModel(String str, String str2, Integer num, String str3, Integer num2, String str4) {
            this.titleTag = str;
            this.title = str2;
            this.type = num;
            this.id = str3;
            this.source = num2;
            this.iconUri = str4;
        }
    }

    public static final class AISearchEditPublishModel {

        @SerializedName("anchor")
        public final AISearchEditAnchorModel anchor;

        public final AISearchEditPublishModel copy(AISearchEditAnchorModel aISearchEditAnchorModel) {
            return new AISearchEditPublishModel(aISearchEditAnchorModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AISearchEditPublishModel) && Intrinsics.areEqual(this.anchor, ((AISearchEditPublishModel) obj).anchor);
        }

        public int hashCode() {
            AISearchEditAnchorModel aISearchEditAnchorModel = this.anchor;
            if (aISearchEditAnchorModel == null) {
                return 0;
            }
            return aISearchEditAnchorModel.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AISearchEditPublishModel(anchor=");
            sb.append(this.anchor);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final AISearchEditAnchorModel getAnchor() {
            return this.anchor;
        }

        public AISearchEditPublishModel(AISearchEditAnchorModel aISearchEditAnchorModel) {
            this.anchor = aISearchEditAnchorModel;
        }
    }

    public static final class AISearchEditorDraftModel {

        @SerializedName("file_path")
        public final String filePath;

        @SerializedName("is_local")
        public final Boolean isLocal;

        public final AISearchEditorDraftModel copy(String str, Boolean bool) {
            return new AISearchEditorDraftModel(str, bool);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AISearchEditorDraftModel)) {
                return false;
            }
            AISearchEditorDraftModel aISearchEditorDraftModel = (AISearchEditorDraftModel) obj;
            return Intrinsics.areEqual(this.filePath, aISearchEditorDraftModel.filePath) && Intrinsics.areEqual(this.isLocal, aISearchEditorDraftModel.isLocal);
        }

        public int hashCode() {
            String str = this.filePath;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Boolean bool = this.isLocal;
            return iHashCode + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AISearchEditorDraftModel(filePath=");
            sb.append(this.filePath);
            sb.append(", isLocal=");
            sb.append(this.isLocal);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getFilePath() {
            return this.filePath;
        }

        public final Boolean isLocal() {
            return this.isLocal;
        }

        public AISearchEditorDraftModel(String str, Boolean bool) {
            this.filePath = str;
            this.isLocal = bool;
        }
    }
}
