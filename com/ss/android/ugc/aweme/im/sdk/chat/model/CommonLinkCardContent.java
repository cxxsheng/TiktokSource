package com.ss.android.ugc.aweme.im.sdk.chat.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes6.dex */
public class CommonLinkCardContent extends BaseContent {

    @SerializedName("actions")
    public Map<String, LinkItem> actions;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("mention_content")
    public String mentionContent;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("receiver_template_content")
    public String receiverContent;

    @SerializedName("richTextInfos")
    public ArrayList<RichTextInfo> richTextInfos;

    public static class ExtraParams {

        @SerializedName("show_more_button")
        public String showMoreButton;
    }

    public static class LinkItem {

        @SerializedName("action_type")
        public int actionType;

        @SerializedName("ext_params")
        public ExtraParams extraParams;

        @SerializedName("name")
        public String name;

        @SerializedName("value")
        public String value;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return this.pushDetail;
    }

    public String getPlainText() {
        Map<String, LinkItem> map = this.actions;
        if (map != null && !map.isEmpty() && !TextUtils.isEmpty(this.content)) {
            String strReplace = this.content;
            TreeMap treeMap = new TreeMap(new Comparator() { // from class: X.0MYj
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return CommonLinkCardContent.lambda$getPlainText$0((Integer) obj, (Integer) obj2);
                }
            });
            for (String str : this.actions.keySet()) {
                treeMap.put(Integer.valueOf(this.content.indexOf(str)), str);
            }
            for (String str2 : treeMap.values()) {
                LinkItem linkItem = this.actions.get(str2);
                if (linkItem != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{{");
                    sb.append(str2);
                    sb.append("}}");
                    String strRelease = StringBuilderCache.release(sb);
                    String str3 = linkItem.name;
                    if (str3 == null) {
                        str3 = "";
                    }
                    strReplace = strReplace.replace(strRelease, str3);
                }
            }
            return strReplace;
        }
        return this.content;
    }

    public static /* synthetic */ int lambda$getPlainText$0(Integer num, Integer num2) {
        return num.intValue() - num2.intValue();
    }
}
