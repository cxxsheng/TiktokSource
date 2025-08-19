package com.bytedance.android.livesdkapi.floatview;

import X.C914060Zmj;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class InnerFloatWindowHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType CLICK;
        public static final ActionType CLOSE;
        public static final ActionType MUTECLICK;
        public static final ActionType RETURNCLICK;
        public static final ActionType SHOW;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("SHOW", 0);
            SHOW = actionType;
            ActionType actionType2 = new ActionType("CLICK", 1);
            CLICK = actionType2;
            ActionType actionType3 = new ActionType("MUTECLICK", 2);
            MUTECLICK = actionType3;
            ActionType actionType4 = new ActionType("CLOSE", 3);
            CLOSE = actionType4;
            ActionType actionType5 = new ActionType("RETURNCLICK", 4);
            RETURNCLICK = actionType5;
            ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i) {
        }
    }

    public static void LIZ(List list, ActionType action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        int i = C914060Zmj.LIZ[action.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = (IVideoFloatManager.VideoFloatManagerListener) it.next();
                                if (videoFloatManagerListener != null) {
                                    videoFloatManagerListener.onReturnClick();
                                }
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener2 = (IVideoFloatManager.VideoFloatManagerListener) it2.next();
                        if (videoFloatManagerListener2 != null) {
                            videoFloatManagerListener2.onClose(z);
                        }
                    }
                    return;
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener3 = (IVideoFloatManager.VideoFloatManagerListener) it3.next();
                    if (videoFloatManagerListener3 != null) {
                        videoFloatManagerListener3.onMuteButtonClick(z);
                    }
                }
                return;
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener4 = (IVideoFloatManager.VideoFloatManagerListener) it4.next();
                if (videoFloatManagerListener4 != null) {
                    videoFloatManagerListener4.onClick();
                }
            }
            return;
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener5 = (IVideoFloatManager.VideoFloatManagerListener) it5.next();
            if (videoFloatManagerListener5 != null) {
                videoFloatManagerListener5.onShow();
            }
        }
    }
}
