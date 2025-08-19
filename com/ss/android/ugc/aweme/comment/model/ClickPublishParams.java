package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ClickPublishParams {
    public String commentTemplateType;
    public final String emojiOrder = "";
    public final List<TextExtraStruct> extraStructList;
    public String gifBitmapFilePath;
    public final InputContent inputContent;
    public boolean interceptPublish;
    public boolean isQuickComment;
    public final PublishMobParam publishMobParam;
    public final String sendMethod;
    public final CharSequence textContent;

    public final void LJIIIZ() {
        this.interceptPublish = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickPublishParams)) {
            return false;
        }
        ClickPublishParams clickPublishParams = (ClickPublishParams) obj;
        return Intrinsics.areEqual(this.textContent, clickPublishParams.textContent) && Intrinsics.areEqual(this.extraStructList, clickPublishParams.extraStructList) && Intrinsics.areEqual(this.inputContent, clickPublishParams.inputContent) && Intrinsics.areEqual(this.sendMethod, clickPublishParams.sendMethod) && Intrinsics.areEqual(this.emojiOrder, clickPublishParams.emojiOrder) && Intrinsics.areEqual(this.publishMobParam, clickPublishParams.publishMobParam);
    }

    public final int hashCode() {
        CharSequence charSequence = this.textContent;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        List<TextExtraStruct> list = this.extraStructList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        InputContent inputContent = this.inputContent;
        int iHashCode3 = (iHashCode2 + (inputContent == null ? 0 : inputContent.hashCode())) * 31;
        String str = this.sendMethod;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.emojiOrder;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PublishMobParam publishMobParam = this.publishMobParam;
        return iHashCode5 + (publishMobParam != null ? publishMobParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickPublishParams(textContent=");
        sb.append((Object) this.textContent);
        sb.append(", extraStructList=");
        sb.append(this.extraStructList);
        sb.append(", inputContent=");
        sb.append(this.inputContent);
        sb.append(", sendMethod=");
        sb.append(this.sendMethod);
        sb.append(", emojiOrder=");
        sb.append(this.emojiOrder);
        sb.append(", publishMobParam=");
        sb.append(this.publishMobParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.commentTemplateType;
    }

    public final String LIZIZ() {
        return this.emojiOrder;
    }

    public final List<TextExtraStruct> LIZJ() {
        return this.extraStructList;
    }

    public final String LIZLLL() {
        return this.gifBitmapFilePath;
    }

    public final boolean LJ() {
        return this.interceptPublish;
    }

    public final PublishMobParam LJFF() {
        return this.publishMobParam;
    }

    public final String LJI() {
        return this.sendMethod;
    }

    public final boolean LJII() {
        return this.isQuickComment;
    }

    public final InputContent getInputContent() {
        return this.inputContent;
    }

    public final CharSequence getTextContent() {
        return this.textContent;
    }

    public final void LJIIIIZZ(String str) {
        this.gifBitmapFilePath = str;
    }

    public ClickPublishParams(CharSequence charSequence, List list, InputContent inputContent, String str, PublishMobParam publishMobParam) {
        this.textContent = charSequence;
        this.extraStructList = list;
        this.inputContent = inputContent;
        this.sendMethod = str;
        this.publishMobParam = publishMobParam;
    }
}
