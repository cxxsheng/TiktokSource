package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MessageSortedListUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new MessageSortedListUtils();
    }

    @JvmStatic
    public static final boolean LIZJ(Message message) {
        if (message == null) {
            return false;
        }
        if (!message.isDeleted() && message.getSvrStatus() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ(List<Message> list, Message msg) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(msg, "msg");
        int iIndexOf = list.indexOf(msg);
        if (iIndexOf >= 0) {
            list.set(iIndexOf, msg);
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJI(List list, Message element) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(element, "element");
        int iIndexOf = list.indexOf(element);
        if (iIndexOf < 0) {
            list.add(0, element);
        } else {
            list.set(iIndexOf, element);
        }
    }

    @JvmStatic
    public static final void LIZ(List<Message> list, List<Message> list2) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list2 != null && !list2.isEmpty()) {
            for (Message message : list2) {
                if (LIZJ(message)) {
                    LJI(list, message);
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(List<Message> list, List<Message> list2) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list2 != null && !list2.isEmpty()) {
            for (Message message : list2) {
                if (LIZJ(message)) {
                    int iIndexOf = list.indexOf(message);
                    if (iIndexOf < 0) {
                        list.add(message);
                    } else {
                        list.set(iIndexOf, message);
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final void LJFF(List<Message> list, List<Message> list2) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list2 != null && !list2.isEmpty()) {
            for (Message message : list2) {
                if (LIZJ(message)) {
                    LJ(list, message);
                }
            }
        }
    }

    @JvmStatic
    public static final boolean LIZLLL(List<Message> list, Message msg) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = 0;
        if (!LIZJ(msg)) {
            return false;
        }
        int iIndexOf = list.indexOf(msg);
        if (iIndexOf < 0) {
            int size = list.size();
            int size2 = list.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                long orderIndex = msg.getOrderIndex();
                Message message = list.get(i);
                Intrinsics.checkNotNull(message);
                if (orderIndex > message.getOrderIndex()) {
                    size = i;
                    break;
                }
                i++;
            }
            list.add(size, msg);
            return true;
        }
        list.set(iIndexOf, msg);
        return true;
    }
}
