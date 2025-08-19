package com.bytedance.ug.sdk.luckydog.api.window;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;

/* loaded from: classes37.dex */
public class DialogProperty {
    public final Type LIZ;
    public final Priority priority;

    /* loaded from: classes13.dex */
    public enum Type {
        UNKNOWN,
        DIALOG_FLEXIBLE
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogProperty{priority=");
        sb.append(this.priority);
        sb.append(", type=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static String getPriorityNameByValue(int i) {
        for (Priority priority : Priority.values()) {
            if (priority.value == i) {
                return priority.name();
            }
        }
        if (LuckyDogSDKApiManager.getInstance().getDebugToolStatus()) {
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
            if (luckyDogApiConfigManager.isDebug()) {
                Application application = luckyDogApiConfigManager.getApplication();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("弹窗优先级设置有误（0～4），\n下发： ");
                sb.append(i);
                sb.append("\n设置为默认值： 1");
                ToastUtil.showToast(application, StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("弹窗优先级设置有误（0～4），\n下发： ");
        sb2.append(i);
        sb2.append("\n设置为默认值： 1");
        LuckyDogLogger.i("DialogProperty", StringBuilderCache.release(sb2));
        return Priority.Default.name();
    }

    public DialogProperty(Priority priority, Type type) {
        this.priority = priority;
        this.LIZ = type;
    }

    public enum Priority {
        Highest(4),
        High(3),
        Medium(2),
        Default(1),
        Low(0);

        public final int value;

        Priority(int i) {
            this.value = i;
        }
    }
}
