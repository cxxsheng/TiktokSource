package com.ss.android.ugc.aweme.services.external.feature.beauty;

import android.content.Context;
import com.ss.android.ugc.aweme.services.external.feature.beauty.IBeautyPanelProxies;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public interface IBeautyConfigureProxies {

    public interface GlobalContext {
        void setContext(Context context);

        void setIsInDouyinRegion(boolean z);
    }

    public interface PanelViewConfigure {
        int getListSelectDotColor();

        int getTabViewUnSelectColor();

        void setListSelectDotColor(int i);

        void setTabViewUnSelectColor(int i);
    }

    public static final class BeautyFilterConfig {
        public final int abGroup;
        public final IBeautyPanelProxies.BeautyCategoryGender defaultGender;
        public final boolean hasTitle;
        public final String sequenceKey;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.abGroup), this.sequenceKey, Boolean.valueOf(this.hasTitle), this.defaultGender};
        }

        public final BeautyFilterConfig copy(int i, String sequenceKey, boolean z, IBeautyPanelProxies.BeautyCategoryGender defaultGender) {
            Intrinsics.checkNotNullParameter(sequenceKey, "sequenceKey");
            Intrinsics.checkNotNullParameter(defaultGender, "defaultGender");
            return new BeautyFilterConfig(i, sequenceKey, z, defaultGender);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BeautyFilterConfig) {
                return CheckNpe.checkEqual(((BeautyFilterConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IBeautyConfigureProxies$BeautyFilterConfig:%s,%s,%s,%s", getObjects());
        }

        public final int getAbGroup() {
            return this.abGroup;
        }

        public final IBeautyPanelProxies.BeautyCategoryGender getDefaultGender() {
            return this.defaultGender;
        }

        public final boolean getHasTitle() {
            return this.hasTitle;
        }

        public final String getSequenceKey() {
            return this.sequenceKey;
        }

        public BeautyFilterConfig(int i, String sequenceKey, boolean z, IBeautyPanelProxies.BeautyCategoryGender defaultGender) {
            Intrinsics.checkNotNullParameter(sequenceKey, "sequenceKey");
            Intrinsics.checkNotNullParameter(defaultGender, "defaultGender");
            this.abGroup = i;
            this.sequenceKey = sequenceKey;
            this.hasTitle = z;
            this.defaultGender = defaultGender;
        }
    }
}
