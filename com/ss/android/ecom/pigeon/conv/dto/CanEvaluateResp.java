package com.ss.android.ecom.pigeon.conv.dto;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CanEvaluateResp {
    public boolean LIZLLL;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LJ = "";
    public Map<String, ? extends List<String>> LJFF = MapsKt__MapsKt.emptyMap();
    public Map<String, ? extends List<String>> LJI = MapsKt__MapsKt.emptyMap();
    public String LJII = "";
    public String renderType = "";
    public String renderSchema = "";
    public String renderContentJson = "";

    public final String getBizConversationId() {
        return this.LIZJ;
    }

    public final boolean getCanComment() {
        return this.LIZLLL;
    }

    public final String getCommentType() {
        return this.LJII;
    }

    public final Map<String, List<String>> getCsTags() {
        return this.LJFF;
    }

    public final String getPigeonCid() {
        return this.LIZ;
    }

    public final String getRenderContentJson() {
        return this.renderContentJson;
    }

    public final String getRenderSchema() {
        return this.renderSchema;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final Map<String, List<String>> getRobotTags() {
        return this.LJI;
    }

    public final String getTalkId() {
        return this.LIZIZ;
    }

    public final String getTips() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CanEvaluateResp(pigeonCid='");
        sb.append(this.LIZ);
        sb.append("', talkId='");
        sb.append(this.LIZIZ);
        sb.append("', bizConversationId='");
        sb.append(this.LIZJ);
        sb.append("', canComment=");
        sb.append(this.LIZLLL);
        sb.append(", tips='");
        sb.append(this.LJ);
        sb.append(", csTags=");
        sb.append(this.LJFF);
        sb.append(", robotTags=");
        sb.append(this.LJI);
        sb.append(", commentType=");
        sb.append(this.LJII);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setCanComment(boolean z) {
        this.LIZLLL = z;
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.renderContentJson = str;
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.renderSchema = str;
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.renderType = str;
    }

    public final void setBizConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void setCommentType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJII = str;
    }

    public final void setCsTags(Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJFF = map;
    }

    public final void setPigeonCid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void setRobotTags(Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJI = map;
    }

    public final void setTalkId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void setTips(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }
}
