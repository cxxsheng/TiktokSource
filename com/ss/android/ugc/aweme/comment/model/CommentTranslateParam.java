package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentTranslateParam {
    public Boolean forceFolded;
    public Boolean isFolded;
    public Boolean isLongComment;
    public Function0<Unit> onSpanClick;
    public Boolean singleLineFold;
    public String text;
    public List<TextExtraStruct> textExtra;
    public TranslateStatus translateStatus;
    public String truncatedText;

    public CommentTranslateParam() {
        this(null);
    }

    public final Boolean LIZ() {
        return this.forceFolded;
    }

    public final Function0<Unit> LIZIZ() {
        return this.onSpanClick;
    }

    public final Boolean LIZJ() {
        return this.singleLineFold;
    }

    public final String LIZLLL() {
        return this.text;
    }

    public final List<TextExtraStruct> LJ() {
        return this.textExtra;
    }

    public final TranslateStatus LJFF() {
        return this.translateStatus;
    }

    public final String LJI() {
        return this.truncatedText;
    }

    public final Boolean LJII() {
        return this.isFolded;
    }

    public final Boolean LJIIIIZZ() {
        return this.isLongComment;
    }

    public final void LJIIIZ(Boolean bool) {
        this.isFolded = bool;
    }

    public final void LJIIJ(Boolean bool) {
        this.isLongComment = bool;
    }

    public final void LJIIJJI(Function0<Unit> function0) {
        this.onSpanClick = function0;
    }

    public final void LJIIL(Boolean bool) {
        this.singleLineFold = bool;
    }

    public final void LJIILIIL(String str) {
        this.text = str;
    }

    public final void LJIILJJIL(List<TextExtraStruct> list) {
        this.textExtra = list;
    }

    public final void LJIILLIIL(String str) {
        this.truncatedText = str;
    }

    public final void LJIILL(TranslateStatus translateStatus) {
        Intrinsics.checkNotNullParameter(translateStatus, "<set-?>");
        this.translateStatus = translateStatus;
    }

    public CommentTranslateParam(Object obj) {
        TranslateStatus translateStatus = TranslateStatus.NONE;
        Intrinsics.checkNotNullParameter(translateStatus, "translateStatus");
        this.text = null;
        this.isFolded = null;
        this.truncatedText = null;
        this.isLongComment = null;
        this.singleLineFold = null;
        this.onSpanClick = null;
        this.forceFolded = null;
        this.textExtra = null;
        this.translateStatus = translateStatus;
    }
}
