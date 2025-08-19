package com.ss.android.ugc.aweme.services.external.feature.beauty;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public interface IBeautyPanelProxies {

    public interface BeautyCategory {
        List<ComposerBeauty> getBeautyList();

        EffectCategoryResponse getCategoryResponse();
    }

    public interface PanelView {
        void hide();

        void show();
    }

    public interface PanelViewEventTracker {
        void buryBeautifyEntrance();

        void buryClickBeautify(ComposerBeauty composerBeauty);

        void buryClickBeautyCategory(BeautyCategory beautyCategory);

        void buryEnableBeautyCategory(boolean z);

        void buryResetBeautify(ComposerBeauty composerBeauty);

        void burySelectBeautify(ComposerBeauty composerBeauty);
    }

    public interface PanelViewFactory {
        PanelView create(Context context, ViewGroup viewGroup, PanelViewListener panelViewListener);
    }

    public interface PanelViewListener {
        void batchAddNodes(List<BeautyComposerInfo> list, int i);

        int[] checkComposerNodeExclusion(String str, String str2);

        void onDismiss();

        void onShow();

        void replaceNodes(List<BeautyComposerInfo> list, List<BeautyComposerInfo> list2, int i);

        void updateComposerNode(String str, String str2, float f);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes9.dex */
    public static final class BeautyCategoryGender {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BeautyCategoryGender[] $VALUES;
        public final String flag;
        public static final BeautyCategoryGender MALE = new BeautyCategoryGender("MALE", 0, "0");
        public static final BeautyCategoryGender FEMALE = new BeautyCategoryGender("FEMALE", 1, ProfileManager.VERSION);
        public static final BeautyCategoryGender ALL = new BeautyCategoryGender("ALL", 2, "2");
        public static final BeautyCategoryGender CUR = new BeautyCategoryGender("CUR", 3, GeckoXAdapter.INVALID_BUCKET_ID);

        public static final /* synthetic */ BeautyCategoryGender[] $values() {
            return new BeautyCategoryGender[]{MALE, FEMALE, ALL, CUR};
        }

        public static EnumEntries<BeautyCategoryGender> getEntries() {
            return $ENTRIES;
        }

        public final String getFlag() {
            return this.flag;
        }

        public static BeautyCategoryGender[] values() {
            return (BeautyCategoryGender[]) $VALUES.clone();
        }

        static {
            BeautyCategoryGender[] beautyCategoryGenderArr$values = $values();
            $VALUES = beautyCategoryGenderArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(beautyCategoryGenderArr$values);
        }

        public static BeautyCategoryGender valueOf(String str) {
            return (BeautyCategoryGender) Enum.valueOf(BeautyCategoryGender.class, str);
        }

        public BeautyCategoryGender(String str, int i, String str2) {
            this.flag = str2;
        }
    }

    /* loaded from: classes9.dex */
    public static final class BeautyComposerInfo {
        public final String effectId;
        public final String extra;
        public final String nodePath;

        private Object[] getObjects() {
            return new Object[]{this.effectId, this.nodePath, this.extra};
        }

        public final BeautyComposerInfo copy(String effectId, String nodePath, String extra) {
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(nodePath, "nodePath");
            Intrinsics.checkNotNullParameter(extra, "extra");
            return new BeautyComposerInfo(effectId, nodePath, extra);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BeautyComposerInfo) {
                return CheckNpe.checkEqual(((BeautyComposerInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IBeautyPanelProxies$BeautyComposerInfo:%s,%s,%s", getObjects());
        }

        public final String getEffectId() {
            return this.effectId;
        }

        public final String getExtra() {
            return this.extra;
        }

        public final String getNodePath() {
            return this.nodePath;
        }

        public BeautyComposerInfo(String effectId, String nodePath, String extra) {
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(nodePath, "nodePath");
            Intrinsics.checkNotNullParameter(extra, "extra");
            this.effectId = effectId;
            this.nodePath = nodePath;
            this.extra = extra;
        }
    }

    /* loaded from: classes45.dex */
    public static final class CategoryResponse {
        public final String id;
        public final String name;

        private Object[] getObjects() {
            return new Object[]{this.id, this.name};
        }

        public final CategoryResponse copy(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new CategoryResponse(id, name);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CategoryResponse) {
                return CheckNpe.checkEqual(((CategoryResponse) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IBeautyPanelProxies$CategoryResponse:%s,%s", getObjects());
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public CategoryResponse(String id, String name) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
        }
    }

    /* loaded from: classes45.dex */
    public static final class ComposerBeauty {
        public final Effect effect;

        private Object[] getObjects() {
            return new Object[]{this.effect};
        }

        public final ComposerBeauty copy(Effect effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            return new ComposerBeauty(effect);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ComposerBeauty) {
                return CheckNpe.checkEqual(((ComposerBeauty) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IBeautyPanelProxies$ComposerBeauty:%s", getObjects());
        }

        public final Effect getEffect() {
            return this.effect;
        }

        public ComposerBeauty(Effect effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            this.effect = effect;
        }
    }
}
