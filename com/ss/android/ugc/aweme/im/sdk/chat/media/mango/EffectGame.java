package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C503950Jio;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class EffectGame implements Serializable {
    public transient int a = -1;
    public transient boolean b;
    public transient Boolean c;

    @SerializedName("cover_url")
    public String coverUrl;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("effect_type")
    public Integer effectType;

    @SerializedName("friend_count")
    public Integer friendCount;

    @SerializedName("friend_info")
    public List<FriendInfo> friendInfo;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("im_social_effect")
    public String imSocialEffectStr;

    @SerializedName("parse_Bg_color")
    public Integer parseBgColor;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    /* loaded from: classes17.dex */
    public static final class FriendInfo implements Serializable {

        @SerializedName("avatar_thumb")
        public UrlModel avatarThumb;

        @SerializedName("nickname")
        public String nickname;

        @SerializedName("sec_uid")
        public String secUid;

        @SerializedName("uid")
        public Long userId;

        public final UrlModel getAvatarThumb() {
            return this.avatarThumb;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final String getSecUid() {
            return this.secUid;
        }

        public final Long getUserId() {
            return this.userId;
        }

        public final void setAvatarThumb(UrlModel urlModel) {
            this.avatarThumb = urlModel;
        }

        public final void setNickname(String str) {
            this.nickname = str;
        }

        public final void setSecUid(String str) {
            this.secUid = str;
        }

        public final void setUserId(Long l) {
            this.userId = l;
        }
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Integer getEffectType() {
        return this.effectType;
    }

    public final Integer getFriendCount() {
        return this.friendCount;
    }

    public final List<FriendInfo> getFriendInfo() {
        return this.friendInfo;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getImSocialEffectStr() {
        return this.imSocialEffectStr;
    }

    public final Integer getParseBgColor() {
        return this.parseBgColor;
    }

    public final int getShowPosition() {
        return this.a;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean isDuetTogether() {
        return this.c;
    }

    public final boolean isMockData() {
        return this.b;
    }

    public int hashCode() {
        String str = this.effectId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String getParseColorCacheKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.effectId);
        sb.append('_');
        sb.append(this.coverUrl);
        return String.valueOf(StringBuilderCache.release(sb).hashCode());
    }

    /* renamed from: isDuetTogether, reason: collision with other method in class */
    public final boolean m905isDuetTogether() {
        Boolean boolValueOf;
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        C503950Jio c503950Jio = (C503950Jio) IMExtKt.LJIJJLI(new ALambdaS879S0100000_48(this, 214), (IMExtKt$tryCatch$1) 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0014: CHECK_CAST (r0v3 'c503950Jio' X.0Jio) = (X.0Jio) (wrap:java.lang.Object:0x0010: INVOKE 
              (wrap:kotlin.jvm.internal.ALambdaS879S0100000_48:0x000d: CONSTRUCTOR (r2v0 'this' com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame A[IMMUTABLE_TYPE, THIS]), (214 int) A[MD:(com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame, int):void (m), WRAPPED] (LINE:262157) call: kotlin.jvm.internal.ALambdaS879S0100000_48.<init>(com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame, int):void type: CONSTRUCTOR)
              (wrap:com.im.infra.utils.IMExtKt$tryCatch$1:0x0005: CHECK_CAST (com.im.infra.utils.IMExtKt$tryCatch$1) (wrap:kotlin.jvm.functions.Function1<java.lang.Exception, kotlin.Unit>:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:16908290) call: com.im.infra.utils.IMExtKt$tryCatch$1.<init>():void type: CONSTRUCTOR))
             STATIC call: com.im.infra.utils.IMExtKt.LJIJJLI(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):java.lang.Object A[MD:(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):java.lang.Object (m), WRAPPED] (LINE:16908295)) in method: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame.isDuetTogether():boolean, file: classes44.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.im.infra.utils.IMExtKt$tryCatch$1, state: NOT_LOADED
            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:345)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:345)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
            	... 19 more
            */
        /*
            this = this;
            java.lang.Boolean r0 = r2.c
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            kotlin.jvm.internal.ALambdaS879S0100000_48 r1 = new kotlin.jvm.internal.ALambdaS879S0100000_48
            r0 = 214(0xd6, float:3.0E-43)
            r1.<init>(r2, r0)
            java.lang.Object r0 = com.im.infra.utils.IMExtKt.LJIL(r1)
            X.0Jio r0 = (X.C503950Jio) r0
            if (r0 == 0) goto L29
            boolean r0 = r0.LIZ()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L20:
            r2.c = r0
            if (r0 == 0) goto L2c
            boolean r0 = r0.booleanValue()
            return r0
        L29:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L20
        L2c:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame.m905isDuetTogether():boolean");
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDuetTogether(Boolean bool) {
        this.c = bool;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectType(Integer num) {
        this.effectType = num;
    }

    public final void setFriendCount(Integer num) {
        this.friendCount = num;
    }

    public final void setFriendInfo(List<FriendInfo> list) {
        this.friendInfo = list;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setImSocialEffectStr(String str) {
        this.imSocialEffectStr = str;
    }

    public final void setMockData(boolean z) {
        this.b = z;
    }

    public final void setParseBgColor(Integer num) {
        this.parseBgColor = num;
    }

    public final void setShowPosition(int i) {
        this.a = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectGame)) {
            return false;
        }
        return Intrinsics.areEqual(this.effectId, ((EffectGame) obj).effectId);
    }
}
