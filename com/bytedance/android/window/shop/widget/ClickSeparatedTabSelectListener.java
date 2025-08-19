package com.bytedance.android.window.shop.widget;

import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes7.dex */
public abstract class ClickSeparatedTabSelectListener implements ECTabLayout.OnTabSelectedListener {
    public final Map<ECTabLayout.Tab, Boolean> a = new LinkedHashMap();

    public void LIZ(ECTabLayout.Tab tab, ActionType actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    public abstract void LIZIZ(ECTabLayout.Tab tab, ActionType actionType);

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(ECTabLayout.Tab tab) {
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final /* synthetic */ void onTabSelected(ECTabLayout.Tab tab, boolean z) {
        ECTabLayout.BaseOnTabSelectedListener.CC.$default$onTabSelected(this, tab, z);
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(ECTabLayout.Tab tab) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType CLICK;
        public static final ActionType NONE;
        public static final ActionType SCROLL;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("SCROLL", 0);
            SCROLL = actionType;
            ActionType actionType2 = new ActionType("CLICK", 1);
            CLICK = actionType2;
            ActionType actionType3 = new ActionType("NONE", 2);
            NONE = actionType3;
            ActionType[] actionTypeArr = {actionType, actionType2, actionType3};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i) {
        }
    }

    @Override // com.bytedance.android.ui.base.widget.tablayout.ECTabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(ECTabLayout.Tab tab) {
        Object tag;
        ActionType actionType;
        ECTabLayout.TabView tabView;
        ECTabLayout.TabView tabView2;
        boolean zAreEqual = Intrinsics.areEqual(TypeIntrinsics.asMutableMap(this.a).remove(tab), Boolean.TRUE);
        if (tab != null && (tabView2 = tab.view) != null) {
            tag = tabView2.getTag();
        } else {
            tag = null;
        }
        if (!(tag instanceof ActionType) || (actionType = (ActionType) tag) == null) {
            if (zAreEqual) {
                actionType = ActionType.CLICK;
            } else {
                actionType = ActionType.SCROLL;
            }
        }
        if (tab != null && (tabView = tab.view) != null) {
            tabView.setTag(null);
        }
        LIZIZ(tab, actionType);
    }
}
