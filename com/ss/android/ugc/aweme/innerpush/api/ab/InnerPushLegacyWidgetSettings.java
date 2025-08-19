package com.ss.android.ugc.aweme.innerpush.api.ab;

import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("and_legal_widget_inner_push")
/* loaded from: classes19.dex */
public final class InnerPushLegacyWidgetSettings {
    public static final InnerPushLegacyWidgetSettings INSTANCE = new InnerPushLegacyWidgetSettings();

    @Group(isDefault = true, value = "默认Widget")
    public static final Config[] DEFAULT = new Config[0];
    public static final Lazy handlers$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(339));

    public static final class Config implements Serializable {

        @SerializedName("business")
        public final String business;

        @SerializedName("widget")
        public final String widget;

        public final Config copy(String str, String str2) {
            return new Config(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.business, config.business) && Intrinsics.areEqual(this.widget, config.widget);
        }

        public int hashCode() {
            String str = this.business;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.widget;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(business=");
            sb.append(this.business);
            sb.append(", widget=");
            sb.append(this.widget);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBusiness() {
            return this.business;
        }

        public final String getWidget() {
            return this.widget;
        }

        public Config() {
            this("", "");
        }

        public Config(String str, String str2) {
            this.business = str;
            this.widget = str2;
        }
    }

    public final Config[] getDEFAULT() {
        return DEFAULT;
    }

    private final Config[] getHandlers() {
        return (Config[]) handlers$delegate.getValue();
    }

    @JvmStatic
    public static final boolean isValid(String bannerType, String widget) {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        Intrinsics.checkNotNullParameter(widget, "widget");
        InnerPushLegacyWidgetSettings innerPushLegacyWidgetSettings = INSTANCE;
        if (innerPushLegacyWidgetSettings.getHandlers().length == 0) {
            return true;
        }
        Config[] handlers = innerPushLegacyWidgetSettings.getHandlers();
        boolean z = false;
        for (Config config : handlers) {
            if (TextUtils.equals(config.getBusiness(), bannerType) && TextUtils.equals(config.getWidget(), widget)) {
                z = true;
            }
        }
        return z;
    }
}
