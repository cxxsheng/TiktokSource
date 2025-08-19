package com.ss.android.ugc.aweme.feed.cocreate.util;

import X.C809850Vj2;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.services.cocreator.ICoCreatorService;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS595S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CoCreatorRuleInfoPanelHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BottomActionViewStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BottomActionViewStyle[] $VALUES;
        public static final BottomActionViewStyle FEED_WITHOUT_PERMISSION;
        public static final BottomActionViewStyle FEED_WITH_PERMISSION;

        public static EnumEntries<BottomActionViewStyle> getEntries() {
            return $ENTRIES;
        }

        public static BottomActionViewStyle[] values() {
            return (BottomActionViewStyle[]) $VALUES.clone();
        }

        static {
            BottomActionViewStyle bottomActionViewStyle = new BottomActionViewStyle("FEED_WITH_PERMISSION", 0);
            FEED_WITH_PERMISSION = bottomActionViewStyle;
            BottomActionViewStyle bottomActionViewStyle2 = new BottomActionViewStyle("FEED_WITHOUT_PERMISSION", 1);
            FEED_WITHOUT_PERMISSION = bottomActionViewStyle2;
            BottomActionViewStyle[] bottomActionViewStyleArr = {bottomActionViewStyle, bottomActionViewStyle2};
            $VALUES = bottomActionViewStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bottomActionViewStyleArr);
        }

        public static BottomActionViewStyle valueOf(String str) {
            return (BottomActionViewStyle) Enum.valueOf(BottomActionViewStyle.class, str);
        }

        public BottomActionViewStyle(String str, int i) {
        }
    }

    public static void LIZ(Context context, C809850Vj2 stateCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stateCallBack, "stateCallBack");
        Hive.INSTANCE.loadServiceByUser(ICoCreatorService.class, "showCoCreatorRuleInfoPanel", new ALambdaS595S0200000_19(context, stateCallBack, 12));
    }
}
