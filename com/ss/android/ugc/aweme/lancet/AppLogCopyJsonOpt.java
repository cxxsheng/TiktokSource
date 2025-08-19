package com.ss.android.ugc.aweme.lancet;

import X.AbstractC435801g1;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("applog_copy_json_opt")
/* loaded from: classes.dex */
public final class AppLogCopyJsonOpt extends AbstractC435801g1 {

    @Group(isDefault = true, value = "关闭")
    public static final String DISABLE;

    @Group("开启-全部")
    public static final String ENABLE_ALL;

    @Group("开启-过滤列表")
    public static final String ENABLE_DISABLE;

    @Group("开启-允许列表")
    public static final String ENABLE_ENABLE;
    public static final int FLAG_DISABLE = 0;
    public static final int FLAG_ENABLE_ALL = 1;
    public static final int FLAG_ENABLE_DISABLE = 3;
    public static final int FLAG_ENABLE_ENABLE = 2;
    public static final AppLogCopyJsonOpt INSTANCE;
    public static int enableFlag;
    public static final boolean isEnable;
    public static final List<String> list;

    @JvmStatic
    public static /* synthetic */ void isEnable$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public String kevaKey() {
        return "applog_copy_json_opt";
    }

    public static final boolean isEnable() {
        return isEnable;
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public String abValue() {
        String stringValue = ABManager.getInstance().getStringValue(true, "applog_copy_json_opt", 31744, "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    static {
        int i;
        AppLogCopyJsonOpt appLogCopyJsonOpt = new AppLogCopyJsonOpt();
        INSTANCE = appLogCopyJsonOpt;
        DISABLE = "";
        ENABLE_ALL = "___all___";
        ENABLE_ENABLE = "___enable___";
        ENABLE_DISABLE = "___disable___";
        List<String> listSplitToListBy = appLogCopyJsonOpt.splitToListBy(appLogCopyJsonOpt.getValue(), ',');
        if (listSplitToListBy.contains("___all___")) {
            i = 1;
        } else if (listSplitToListBy.contains("___enable___")) {
            i = 2;
        } else if (listSplitToListBy.contains("___disable___")) {
            i = 3;
        } else {
            i = 0;
        }
        enableFlag = i;
        list = listSplitToListBy;
        isEnable = !listSplitToListBy.isEmpty();
    }

    @JvmStatic
    public static final boolean isEnable(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnable) {
            return false;
        }
        int i = enableFlag;
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || list.contains(event)) {
                    return false;
                }
            } else {
                return list.contains(event);
            }
        }
        return true;
    }
}
