package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import X.C559630LqQ;
import android.content.res.Resources;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGreetIngTextChangeSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SayHelloContent extends BaseContent {

    @SerializedName("stickers")
    public List<? extends Emoji> emojiList;

    @SerializedName("hello_text")
    public String helloText;

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("joker_stickers")
    public List<? extends Emoji> jokerEmojiList;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("pos")
    public Integer pos = 0;

    @SerializedName("push_content")
    public String pushContent;

    public final String getHelloText() {
        return this.helloText;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final Integer getPos() {
        return this.pos;
    }

    public final String getPushContent() {
        return this.pushContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        String str = this.hintText;
        if (str != null && str.length() != 0) {
            return str;
        }
        String str2 = this.nickname;
        if (str2 != null && str2.length() != 0) {
            Lazy lazy = IMGreetIngTextChangeSetting.LIZ;
            if (IMGreetIngTextChangeSetting.LIZIZ) {
                String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1148cf);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str3 = String.format(string, Arrays.copyOf(new Object[]{this.nickname}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                return str3;
            }
            String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1148ce);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str4 = String.format(string2, Arrays.copyOf(new Object[]{this.nickname}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        }
        String msgHint = super.getMsgHint();
        Intrinsics.checkNotNull(msgHint);
        return msgHint;
    }

    public final void setEmojiList(List<? extends Emoji> list) {
        this.emojiList = list;
    }

    public final void setHelloText(String str) {
        this.helloText = str;
    }

    public final void setJokerEmojiList(List<? extends Emoji> list) {
        this.jokerEmojiList = list;
    }

    public final void setMsgHint(String str) {
        this.msgHint = str;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setPos(Integer num) {
        this.pos = num;
    }

    public final void setPushContent(String str) {
        this.pushContent = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    @Deprecated(message = "")
    public BaseContent fillContent(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() == 1011 || msg.getMsgType() == 1002 || msg.getMsgType() == 9997 || msg.getMsgType() == 1010) {
            this.msgHint = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e99);
        }
        return this;
    }

    public final List<Emoji> getEmojiList(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        List list = this.emojiList;
        if (list != null) {
            return list;
        }
        JsonObject jsonObject = (JsonObject) GsonUtil.LJII(JsonObject.class, message.getContent());
        String string = null;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElement = jsonObject.get("stickers");
        if (jsonElement != null) {
            string = jsonElement.toString();
        }
        List<Emoji> list2 = (List) GsonUtil.LJIIIIZZ(string, new TypeToken<List<? extends Emoji>>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent$getEmojiList$result$1
        }.getType());
        this.emojiList = list2;
        return list2;
    }

    public final List<Emoji> getJokerEmojiList(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        List list = this.jokerEmojiList;
        if (list != null) {
            return list;
        }
        JsonObject jsonObject = (JsonObject) GsonUtil.LJII(JsonObject.class, message.getContent());
        String string = null;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElement = jsonObject.get("joker_stickers");
        if (jsonElement != null) {
            string = jsonElement.toString();
        }
        List<Emoji> list2 = (List) GsonUtil.LJIIIIZZ(string, new TypeToken<List<? extends Emoji>>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent$getJokerEmojiList$result$1
        }.getType());
        this.jokerEmojiList = list2;
        return list2;
    }

    public static final class TrimmingGsonDeserializer implements JsonDeserializer<SayHelloContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.JsonDeserializer
        public SayHelloContent deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            BaseContent baseContent;
            String asString;
            String asString2;
            String asString3;
            String asString4;
            int iValueOf;
            if (Intrinsics.areEqual(type, SayHelloContent.class)) {
                if (!(jsonElement instanceof JsonObject)) {
                    return null;
                }
                if (jsonDeserializationContext == null) {
                    baseContent = null;
                } else {
                    try {
                        baseContent = (BaseContent) jsonDeserializationContext.deserialize(jsonElement, BaseContent.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.say", "des2", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                        return null;
                    }
                }
                SayHelloContent sayHelloContent = new SayHelloContent();
                sayHelloContent.copyFrom(baseContent);
                JsonElement jsonElement2 = ((JsonObject) jsonElement).get("nickname");
                if (jsonElement2 != null) {
                    asString = jsonElement2.getAsString();
                } else {
                    asString = null;
                }
                sayHelloContent.setNickname(asString);
                JsonElement jsonElement3 = ((JsonObject) jsonElement).get("hello_text");
                if (jsonElement3 != null) {
                    asString2 = jsonElement3.getAsString();
                } else {
                    asString2 = null;
                }
                sayHelloContent.setHelloText(asString2);
                JsonElement jsonElement4 = ((JsonObject) jsonElement).get("hint_text");
                if (jsonElement4 != null) {
                    asString3 = jsonElement4.getAsString();
                } else {
                    asString3 = null;
                }
                sayHelloContent.hintText = asString3;
                JsonElement jsonElement5 = ((JsonObject) jsonElement).get("push_content");
                if (jsonElement5 != null) {
                    asString4 = jsonElement5.getAsString();
                } else {
                    asString4 = null;
                }
                sayHelloContent.setPushContent(asString4);
                JsonElement jsonElement6 = ((JsonObject) jsonElement).get("pos");
                if (jsonElement6 != null) {
                    iValueOf = Integer.valueOf(jsonElement6.getAsInt());
                } else {
                    iValueOf = 0;
                }
                sayHelloContent.setPos(iValueOf);
                sayHelloContent.jokerEmojiList = null;
                sayHelloContent.emojiList = null;
                return sayHelloContent;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("typeOfT=");
            sb.append(type);
            throw new JsonParseException(StringBuilderCache.release(sb));
        }
    }
}
