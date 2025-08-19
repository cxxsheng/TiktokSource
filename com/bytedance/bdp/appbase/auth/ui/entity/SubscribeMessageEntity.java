package com.bytedance.bdp.appbase.auth.ui.entity;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SubscribeMessageEntity {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public static final class Result {
        public final LinkedHashMap<String, Boolean> checkMap;
        public final int feedSubscribeAction;
        public final boolean isNeverAsk;
        public final Map<String, Long> reminderStatusMap;
        public final int userChoice;

        public Result(boolean z, int i, LinkedHashMap<String, Boolean> checkMap, int i2, Map<String, Long> reminderStatusMap) {
            Intrinsics.checkNotNullParameter(checkMap, "checkMap");
            Intrinsics.checkNotNullParameter(reminderStatusMap, "reminderStatusMap");
            this.isNeverAsk = z;
            this.userChoice = i;
            this.checkMap = checkMap;
            this.feedSubscribeAction = i2;
            this.reminderStatusMap = reminderStatusMap;
        }
    }

    public static final class Request {
        public boolean showFeedRecommend;
        public boolean showRememberChoiceButton;
        public final String subTitle;
        public LinkedHashMap<String, JSONObject> templateInfo;
        public String templateType;
        public final String title;

        public Request(String title, String subTitle, boolean z, boolean z2, String templateType, LinkedHashMap<String, JSONObject> templateInfo) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(templateType, "templateType");
            Intrinsics.checkNotNullParameter(templateInfo, "templateInfo");
            this.title = title;
            this.subTitle = subTitle;
            this.showRememberChoiceButton = z;
            this.showFeedRecommend = z2;
            this.templateType = templateType;
            this.templateInfo = templateInfo;
        }
    }
}
