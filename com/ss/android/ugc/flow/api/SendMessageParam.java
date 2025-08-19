package com.ss.android.ugc.flow.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SendMessageParam {
    public final String awemeId;
    public final String content;
    public final String enterFrom;
    public final String enterMethod;
    public final String scene;
    public final Function1<Boolean, Unit> sendResult;
    public final VideoMessageParam videoMessageParam;

    public final SendMessageParam copy(String str, String str2, String str3, VideoMessageParam videoMessageParam, String content, String scene, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new SendMessageParam(str, str2, str3, videoMessageParam, content, scene, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendMessageParam)) {
            return false;
        }
        SendMessageParam sendMessageParam = (SendMessageParam) obj;
        return Intrinsics.areEqual(this.enterFrom, sendMessageParam.enterFrom) && Intrinsics.areEqual(this.enterMethod, sendMessageParam.enterMethod) && Intrinsics.areEqual(this.awemeId, sendMessageParam.awemeId) && Intrinsics.areEqual(this.videoMessageParam, sendMessageParam.videoMessageParam) && Intrinsics.areEqual(this.content, sendMessageParam.content) && Intrinsics.areEqual(this.scene, sendMessageParam.scene) && Intrinsics.areEqual(this.sendResult, sendMessageParam.sendResult);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterMethod;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.awemeId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VideoMessageParam videoMessageParam = this.videoMessageParam;
        int iHashCode4 = (((((iHashCode3 + (videoMessageParam == null ? 0 : videoMessageParam.hashCode())) * 31) + this.content.hashCode()) * 31) + this.scene.hashCode()) * 31;
        Function1<Boolean, Unit> function1 = this.sendResult;
        return iHashCode4 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendMessageParam(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(", videoMessageParam=");
        sb.append(this.videoMessageParam);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", sendResult=");
        sb.append(this.sendResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getScene() {
        return this.scene;
    }

    public final Function1<Boolean, Unit> getSendResult() {
        return this.sendResult;
    }

    public final VideoMessageParam getVideoMessageParam() {
        return this.videoMessageParam;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SendMessageParam(String str, String str2, String str3, VideoMessageParam videoMessageParam, String content, String scene, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.enterFrom = str;
        this.enterMethod = str2;
        this.awemeId = str3;
        this.videoMessageParam = videoMessageParam;
        this.content = content;
        this.scene = scene;
        this.sendResult = function1;
    }
}
