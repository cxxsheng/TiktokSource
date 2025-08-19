package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.related_recommend;

import X.AbstractC20294214Mf;
import X.C1071660dsv;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RelatedRecExitEvent extends AbstractC20294214Mf {
    public final C1071660dsv LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExitMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExitMethod[] $VALUES;
        public static final ExitMethod BACKGROUND;
        public static final ExitMethod CHANGE_TAB;
        public static final ExitMethod CLICK_BACK_KEY;
        public static final ExitMethod CLICK_CLIENT_UP;
        public final String value;

        public static EnumEntries<ExitMethod> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ExitMethod[] values() {
            return (ExitMethod[]) $VALUES.clone();
        }

        static {
            ExitMethod exitMethod = new ExitMethod("BACKGROUND", 0, "background");
            BACKGROUND = exitMethod;
            ExitMethod exitMethod2 = new ExitMethod("CLICK_CLIENT_UP", 1, "click_client_up");
            CLICK_CLIENT_UP = exitMethod2;
            ExitMethod exitMethod3 = new ExitMethod("CHANGE_TAB", 2, "change_tab");
            CHANGE_TAB = exitMethod3;
            ExitMethod exitMethod4 = new ExitMethod("CLICK_BACK_KEY", 3, "click_back_key");
            CLICK_BACK_KEY = exitMethod4;
            ExitMethod[] exitMethodArr = {exitMethod, exitMethod2, exitMethod3, exitMethod4};
            $VALUES = exitMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exitMethodArr);
        }

        public static ExitMethod valueOf(String str) {
            return (ExitMethod) Enum.valueOf(ExitMethod.class, str);
        }

        public ExitMethod(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedRecExitEvent(C1071660dsv rootPageVM) {
        super(C2MobEventName.EXIT_DUAL_SCENE);
        Intrinsics.checkNotNullParameter(rootPageVM, "rootPageVM");
        this.LIZ = rootPageVM;
    }

    @Override // X.AbstractC20294114Me
    public final Map<String, String> LIZIZ(Object obj) {
        ExitMethod exitMethod;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String value = this.LIZ.h.getValue();
        String value2 = null;
        if (value != null) {
            int iHashCode = value.hashCode();
            if (iHashCode != -1535684361) {
                if (iHashCode == -1412691984 && value.equals("click_top_back_icon")) {
                    exitMethod = ExitMethod.CLICK_CLIENT_UP;
                }
            } else if (value.equals("system_back")) {
                exitMethod = ExitMethod.CLICK_BACK_KEY;
            }
            eventMapBuilderNewBuilder.appendParam("exit_method", value2);
            return eventMapBuilderNewBuilder.builder();
        }
        Integer value3 = this.LIZ.B.getValue();
        if (value3 != null && value3.intValue() == 0) {
            exitMethod = ExitMethod.CHANGE_TAB;
        } else {
            exitMethod = ExitMethod.BACKGROUND;
        }
        if (exitMethod != null) {
            value2 = exitMethod.getValue();
        }
        eventMapBuilderNewBuilder.appendParam("exit_method", value2);
        return eventMapBuilderNewBuilder.builder();
    }
}
