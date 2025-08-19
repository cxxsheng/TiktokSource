package com.ss.android.ugc.aweme.poi.model.feed;

import X.C16EI;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes38.dex */
public final class ContentParams implements Serializable {
    public static final C16EI Companion = new Object() { // from class: X.16EI
    };
    public static final long serialVersionUID = 1;
    public Boolean isFolded;
    public Boolean isLongComment;
    public Boolean merchantIsLongComment;
    public String merchantTruncatedText;
    public Function0<Unit> onSpanClick;
    public Boolean singleLineFold;
    public Integer truncatedHeight;
    public String truncatedText;

    public final Boolean getMerchantIsLongComment() {
        return this.merchantIsLongComment;
    }

    public final String getMerchantTruncatedText() {
        return this.merchantTruncatedText;
    }

    public final Function0<Unit> getOnSpanClick() {
        return this.onSpanClick;
    }

    public final Boolean getSingleLineFold() {
        return this.singleLineFold;
    }

    public final Integer getTruncatedHeight() {
        return this.truncatedHeight;
    }

    public final String getTruncatedText() {
        return this.truncatedText;
    }

    public final Boolean isFolded() {
        return this.isFolded;
    }

    public final Boolean isLongComment() {
        return this.isLongComment;
    }

    public ContentParams() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setFolded(Boolean bool) {
        this.isFolded = bool;
    }

    public final void setLongComment(Boolean bool) {
        this.isLongComment = bool;
    }

    public final void setMerchantIsLongComment(Boolean bool) {
        this.merchantIsLongComment = bool;
    }

    public final void setMerchantTruncatedText(String str) {
        this.merchantTruncatedText = str;
    }

    public final void setOnSpanClick(Function0<Unit> function0) {
        this.onSpanClick = function0;
    }

    public final void setSingleLineFold(Boolean bool) {
        this.singleLineFold = bool;
    }

    public final void setTruncatedHeight(Integer num) {
        this.truncatedHeight = num;
    }

    public final void setTruncatedText(String str) {
        this.truncatedText = str;
    }

    public ContentParams(Boolean bool) {
        this(bool, null, null, null, null, null, null, null);
    }

    public ContentParams(Boolean bool, String str) {
        this(bool, str, null, null, null, null, null, null);
    }

    public ContentParams(Boolean bool, String str, Integer num) {
        this(bool, str, num, null, null, null, null, null);
    }

    public ContentParams(Boolean bool, String str, Integer num, Boolean bool2) {
        this(bool, str, num, bool2, null, null, null, null);
    }

    public ContentParams(Boolean bool, String str, Integer num, Boolean bool2, Boolean bool3) {
        this(bool, str, num, bool2, bool3, null, null, null);
    }

    public ContentParams(Boolean bool, String str, Integer num, Boolean bool2, Boolean bool3, Function0<Unit> function0) {
        this(bool, str, num, bool2, bool3, function0, null, null);
    }

    public ContentParams(Boolean bool, String str, Integer num, Boolean bool2, Boolean bool3, Function0<Unit> function0, Boolean bool4) {
        this(bool, str, num, bool2, bool3, function0, bool4, null);
    }

    public ContentParams(Boolean bool, String str, Integer num, Boolean bool2, Boolean bool3, Function0<Unit> function0, Boolean bool4, String str2) {
        this.isFolded = bool;
        this.truncatedText = str;
        this.truncatedHeight = num;
        this.isLongComment = bool2;
        this.singleLineFold = bool3;
        this.onSpanClick = function0;
        this.merchantIsLongComment = bool4;
        this.merchantTruncatedText = str2;
    }
}
