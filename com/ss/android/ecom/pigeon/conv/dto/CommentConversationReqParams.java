package com.ss.android.ecom.pigeon.conv.dto;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CommentConversationReqParams {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public List<Pair<String, String>> LJIIIZ = CollectionsKt__CollectionsKt.emptyList();

    public final String getBizCommentExt() {
        return this.LJIIIIZZ;
    }

    public final String getBizConversationId() {
        return this.LIZIZ;
    }

    public final String getCommentTag() {
        return this.LJI;
    }

    public final String getPigeonBizType() {
        return this.LIZ;
    }

    public final String getPigeonCid() {
        return this.LIZJ;
    }

    public final String getRemark() {
        return this.LJII;
    }

    public final String getServerMessageId() {
        return this.LJFF;
    }

    public final String getStar() {
        return this.LIZLLL;
    }

    public final String getTalkId() {
        return this.LJ;
    }

    public final void setBizCommentExt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIIZZ = str;
    }

    public final void setBizConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void setCommentTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final void setDynamicKvList(List<Pair<String, String>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJIIIZ = list;
    }

    public final void setPigeonBizType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void setPigeonCid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void setRemark(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJII = str;
    }

    public final void setServerMessageId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    public final void setStar(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void setTalkId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }
}
