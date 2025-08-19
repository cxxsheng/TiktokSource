package com.ss.android.ugc.awemepushlib.manager;

import X.C19523911Jy;
import X.C19524011Jz;
import X.InterfaceC547490LSm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttcjpaysdk.code.skm.api.CJSkm;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class PushCustomActionManager {
    public static final HashMap<String, LinkedList<InterfaceC547490LSm>> LIZ = new HashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CustomActionPushType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CustomActionPushType[] $VALUES;
        public static final CustomActionPushType CUSTOM_ACTION_PUSH_BLOCK;
        public static final CustomActionPushType CUSTOM_ACTION_PUSH_INNER;
        public static final CustomActionPushType CUSTOM_ACTION_PUSH_OUTER;
        public static final CustomActionPushType CUSTOM_ACTION_PUSH_UN_BLOCK;
        public static final C19523911Jy Companion;
        public static final CustomActionPushType UNKNOWN;
        public final int type;

        public static EnumEntries<CustomActionPushType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static CustomActionPushType[] values() {
            return (CustomActionPushType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v8, types: [X.11Jy] */
        static {
            CustomActionPushType customActionPushType = new CustomActionPushType("CUSTOM_ACTION_PUSH_OUTER", 0, 11);
            CUSTOM_ACTION_PUSH_OUTER = customActionPushType;
            CustomActionPushType customActionPushType2 = new CustomActionPushType("CUSTOM_ACTION_PUSH_INNER", 1, 12);
            CUSTOM_ACTION_PUSH_INNER = customActionPushType2;
            CustomActionPushType customActionPushType3 = new CustomActionPushType("CUSTOM_ACTION_PUSH_BLOCK", 2, 13);
            CUSTOM_ACTION_PUSH_BLOCK = customActionPushType3;
            CustomActionPushType customActionPushType4 = new CustomActionPushType("CUSTOM_ACTION_PUSH_UN_BLOCK", 3, 14);
            CUSTOM_ACTION_PUSH_UN_BLOCK = customActionPushType4;
            CustomActionPushType customActionPushType5 = new CustomActionPushType("UNKNOWN", 4, -1);
            UNKNOWN = customActionPushType5;
            CustomActionPushType[] customActionPushTypeArr = {customActionPushType, customActionPushType2, customActionPushType3, customActionPushType4, customActionPushType5};
            $VALUES = customActionPushTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(customActionPushTypeArr);
            Companion = new Object() { // from class: X.11Jy
            };
        }

        public static CustomActionPushType valueOf(String str) {
            return (CustomActionPushType) Enum.valueOf(CustomActionPushType.class, str);
        }

        public CustomActionPushType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    static {
        CJSkm.INSTANCE.getClass();
        CJSkm.LIZJ("registerPushMsgListeners");
        CJSkm.LIZJ.pushSdkReady = true;
        if (CJSkm.LIZIZ()) {
            CJSkm.LIZ().registerPushMsgListener();
        }
    }

    public static boolean LIZ(PushBody model) {
        JSONObject jSONObject;
        String strOptString;
        CustomActionPushType customActionPushType;
        LinkedList<InterfaceC547490LSm> linkedList;
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            jSONObject = new JSONObject(model.h);
            int iOptInt = jSONObject.optInt("custom_action", -1);
            strOptString = jSONObject.optString("msg_type");
            CustomActionPushType.Companion.getClass();
            CustomActionPushType[] customActionPushTypeArrValues = CustomActionPushType.values();
            int length = customActionPushTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    customActionPushType = customActionPushTypeArrValues[i];
                    if (customActionPushType.getType() == iOptInt) {
                        break;
                    }
                    i++;
                } else {
                    customActionPushType = CustomActionPushType.UNKNOWN;
                    break;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.pus27", "hcusact", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (customActionPushType == CustomActionPushType.UNKNOWN) {
            return false;
        }
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() != 0 && (linkedList = LIZ.get(strOptString)) != null && linkedList.size() > 0) {
            Iterator<InterfaceC547490LSm> it = linkedList.iterator();
            while (it.hasNext()) {
                it.next().LIZ(jSONObject);
            }
        }
        int i2 = model.w;
        if (i2 != 0) {
            if (i2 == 1) {
                int i3 = C19524011Jz.LIZ[customActionPushType.ordinal()];
                if (i3 != 1 && i3 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        int i4 = C19524011Jz.LIZ[customActionPushType.ordinal()];
        if (i4 != 1 && i4 != 3) {
            return false;
        }
        return true;
    }
}
