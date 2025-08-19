package com.ss.android.ugc.aweme.search.ai.data;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiTextCardPerformanceInfo {
    public Boolean card_has_dfeault_content;
    public Boolean card_is_reuse;
    public Long content_len;
    public Long full_duration;
    public Long ts_answer_attach_to_window;
    public Long ts_card_attach_to_window;
    public Long ts_card_bind;
    public Long ts_card_bind_done;
    public Long ts_card_bind_markdown;
    public Long ts_card_bind_markdown_done;
    public Long ts_card_create;
    public Long ts_card_create_done;
    public Long ts_card_render_first_word;
    public Long ts_card_render_first_word_markdown;
    public Long ts_card_render_first_word_markdown_done;
    public Long ts_card_render_first_word_prepared;
    public Long ts_card_render_first_word_typing_done;
    public Long ts_card_render_last_word;
    public Long ts_card_render_reference;
    public Long ts_card_render_reference_done;

    public final AiTextCardPerformanceInfo copy(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Long l12, Long l13, Long l14, Long l15, Long l16, Boolean bool, Boolean bool2, Long l17, Long l18) {
        return new AiTextCardPerformanceInfo(l, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13, l14, l15, l16, bool, bool2, l17, l18);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiTextCardPerformanceInfo)) {
            return false;
        }
        AiTextCardPerformanceInfo aiTextCardPerformanceInfo = (AiTextCardPerformanceInfo) obj;
        return Intrinsics.areEqual(this.ts_card_create, aiTextCardPerformanceInfo.ts_card_create) && Intrinsics.areEqual(this.ts_card_create_done, aiTextCardPerformanceInfo.ts_card_create_done) && Intrinsics.areEqual(this.ts_card_bind, aiTextCardPerformanceInfo.ts_card_bind) && Intrinsics.areEqual(this.ts_card_bind_done, aiTextCardPerformanceInfo.ts_card_bind_done) && Intrinsics.areEqual(this.ts_card_attach_to_window, aiTextCardPerformanceInfo.ts_card_attach_to_window) && Intrinsics.areEqual(this.ts_answer_attach_to_window, aiTextCardPerformanceInfo.ts_answer_attach_to_window) && Intrinsics.areEqual(this.ts_card_render_first_word_prepared, aiTextCardPerformanceInfo.ts_card_render_first_word_prepared) && Intrinsics.areEqual(this.ts_card_bind_markdown, aiTextCardPerformanceInfo.ts_card_bind_markdown) && Intrinsics.areEqual(this.ts_card_bind_markdown_done, aiTextCardPerformanceInfo.ts_card_bind_markdown_done) && Intrinsics.areEqual(this.ts_card_render_reference, aiTextCardPerformanceInfo.ts_card_render_reference) && Intrinsics.areEqual(this.ts_card_render_reference_done, aiTextCardPerformanceInfo.ts_card_render_reference_done) && Intrinsics.areEqual(this.ts_card_render_first_word_typing_done, aiTextCardPerformanceInfo.ts_card_render_first_word_typing_done) && Intrinsics.areEqual(this.ts_card_render_first_word_markdown, aiTextCardPerformanceInfo.ts_card_render_first_word_markdown) && Intrinsics.areEqual(this.ts_card_render_first_word_markdown_done, aiTextCardPerformanceInfo.ts_card_render_first_word_markdown_done) && Intrinsics.areEqual(this.ts_card_render_first_word, aiTextCardPerformanceInfo.ts_card_render_first_word) && Intrinsics.areEqual(this.ts_card_render_last_word, aiTextCardPerformanceInfo.ts_card_render_last_word) && Intrinsics.areEqual(this.card_is_reuse, aiTextCardPerformanceInfo.card_is_reuse) && Intrinsics.areEqual(this.card_has_dfeault_content, aiTextCardPerformanceInfo.card_has_dfeault_content) && Intrinsics.areEqual(this.content_len, aiTextCardPerformanceInfo.content_len) && Intrinsics.areEqual(this.full_duration, aiTextCardPerformanceInfo.full_duration);
    }

    public int hashCode() {
        Long l = this.ts_card_create;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.ts_card_create_done;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.ts_card_bind;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.ts_card_bind_done;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.ts_card_attach_to_window;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.ts_answer_attach_to_window;
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.ts_card_render_first_word_prepared;
        int iHashCode7 = (iHashCode6 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.ts_card_bind_markdown;
        int iHashCode8 = (iHashCode7 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.ts_card_bind_markdown_done;
        int iHashCode9 = (iHashCode8 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.ts_card_render_reference;
        int iHashCode10 = (iHashCode9 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.ts_card_render_reference_done;
        int iHashCode11 = (iHashCode10 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.ts_card_render_first_word_typing_done;
        int iHashCode12 = (iHashCode11 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.ts_card_render_first_word_markdown;
        int iHashCode13 = (iHashCode12 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.ts_card_render_first_word_markdown_done;
        int iHashCode14 = (iHashCode13 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.ts_card_render_first_word;
        int iHashCode15 = (iHashCode14 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.ts_card_render_last_word;
        int iHashCode16 = (iHashCode15 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Boolean bool = this.card_is_reuse;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.card_has_dfeault_content;
        int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l17 = this.content_len;
        int iHashCode19 = (iHashCode18 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.full_duration;
        return iHashCode19 + (l18 != null ? l18.hashCode() : 0);
    }

    public String toString() {
        return "AiTextCardPerformanceInfo(ts_card_create=" + this.ts_card_create + ", ts_card_create_done=" + this.ts_card_create_done + ", ts_card_bind=" + this.ts_card_bind + ", ts_card_bind_done=" + this.ts_card_bind_done + ", ts_card_attach_to_window=" + this.ts_card_attach_to_window + ", ts_answer_attach_to_window=" + this.ts_answer_attach_to_window + ", ts_card_render_first_word_prepared=" + this.ts_card_render_first_word_prepared + ", ts_card_bind_markdown=" + this.ts_card_bind_markdown + ", ts_card_bind_markdown_done=" + this.ts_card_bind_markdown_done + ", ts_card_render_reference=" + this.ts_card_render_reference + ", ts_card_render_reference_done=" + this.ts_card_render_reference_done + ", ts_card_render_first_word_typing_done=" + this.ts_card_render_first_word_typing_done + ", ts_card_render_first_word_markdown=" + this.ts_card_render_first_word_markdown + ", ts_card_render_first_word_markdown_done=" + this.ts_card_render_first_word_markdown_done + ", ts_card_render_first_word=" + this.ts_card_render_first_word + ", ts_card_render_last_word=" + this.ts_card_render_last_word + ", card_is_reuse=" + this.card_is_reuse + ", card_has_dfeault_content=" + this.card_has_dfeault_content + ", content_len=" + this.content_len + ", full_duration=" + this.full_duration + ')';
    }

    public final Boolean getCard_has_dfeault_content() {
        return this.card_has_dfeault_content;
    }

    public final Boolean getCard_is_reuse() {
        return this.card_is_reuse;
    }

    public final Long getContent_len() {
        return this.content_len;
    }

    public final Long getFull_duration() {
        return this.full_duration;
    }

    public final Long getTs_answer_attach_to_window() {
        return this.ts_answer_attach_to_window;
    }

    public final Long getTs_card_attach_to_window() {
        return this.ts_card_attach_to_window;
    }

    public final Long getTs_card_bind() {
        return this.ts_card_bind;
    }

    public final Long getTs_card_bind_done() {
        return this.ts_card_bind_done;
    }

    public final Long getTs_card_bind_markdown() {
        return this.ts_card_bind_markdown;
    }

    public final Long getTs_card_bind_markdown_done() {
        return this.ts_card_bind_markdown_done;
    }

    public final Long getTs_card_create() {
        return this.ts_card_create;
    }

    public final Long getTs_card_create_done() {
        return this.ts_card_create_done;
    }

    public final Long getTs_card_render_first_word() {
        return this.ts_card_render_first_word;
    }

    public final Long getTs_card_render_first_word_markdown() {
        return this.ts_card_render_first_word_markdown;
    }

    public final Long getTs_card_render_first_word_markdown_done() {
        return this.ts_card_render_first_word_markdown_done;
    }

    public final Long getTs_card_render_first_word_prepared() {
        return this.ts_card_render_first_word_prepared;
    }

    public final Long getTs_card_render_first_word_typing_done() {
        return this.ts_card_render_first_word_typing_done;
    }

    public final Long getTs_card_render_last_word() {
        return this.ts_card_render_last_word;
    }

    public final Long getTs_card_render_reference() {
        return this.ts_card_render_reference;
    }

    public final Long getTs_card_render_reference_done() {
        return this.ts_card_render_reference_done;
    }

    public AiTextCardPerformanceInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setCard_has_dfeault_content(Boolean bool) {
        this.card_has_dfeault_content = bool;
    }

    public final void setCard_is_reuse(Boolean bool) {
        this.card_is_reuse = bool;
    }

    public final void setContent_len(Long l) {
        this.content_len = l;
    }

    public final void setFull_duration(Long l) {
        this.full_duration = l;
    }

    public final void setTs_answer_attach_to_window(Long l) {
        this.ts_answer_attach_to_window = l;
    }

    public final void setTs_card_attach_to_window(Long l) {
        this.ts_card_attach_to_window = l;
    }

    public final void setTs_card_bind(Long l) {
        this.ts_card_bind = l;
    }

    public final void setTs_card_bind_done(Long l) {
        this.ts_card_bind_done = l;
    }

    public final void setTs_card_bind_markdown(Long l) {
        this.ts_card_bind_markdown = l;
    }

    public final void setTs_card_bind_markdown_done(Long l) {
        this.ts_card_bind_markdown_done = l;
    }

    public final void setTs_card_create(Long l) {
        this.ts_card_create = l;
    }

    public final void setTs_card_create_done(Long l) {
        this.ts_card_create_done = l;
    }

    public final void setTs_card_render_first_word(Long l) {
        this.ts_card_render_first_word = l;
    }

    public final void setTs_card_render_first_word_markdown(Long l) {
        this.ts_card_render_first_word_markdown = l;
    }

    public final void setTs_card_render_first_word_markdown_done(Long l) {
        this.ts_card_render_first_word_markdown_done = l;
    }

    public final void setTs_card_render_first_word_prepared(Long l) {
        this.ts_card_render_first_word_prepared = l;
    }

    public final void setTs_card_render_first_word_typing_done(Long l) {
        this.ts_card_render_first_word_typing_done = l;
    }

    public final void setTs_card_render_last_word(Long l) {
        this.ts_card_render_last_word = l;
    }

    public final void setTs_card_render_reference(Long l) {
        this.ts_card_render_reference = l;
    }

    public final void setTs_card_render_reference_done(Long l) {
        this.ts_card_render_reference_done = l;
    }

    public AiTextCardPerformanceInfo(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Long l9, Long l10, Long l11, Long l12, Long l13, Long l14, Long l15, Long l16, Boolean bool, Boolean bool2, Long l17, Long l18) {
        this.ts_card_create = l;
        this.ts_card_create_done = l2;
        this.ts_card_bind = l3;
        this.ts_card_bind_done = l4;
        this.ts_card_attach_to_window = l5;
        this.ts_answer_attach_to_window = l6;
        this.ts_card_render_first_word_prepared = l7;
        this.ts_card_bind_markdown = l8;
        this.ts_card_bind_markdown_done = l9;
        this.ts_card_render_reference = l10;
        this.ts_card_render_reference_done = l11;
        this.ts_card_render_first_word_typing_done = l12;
        this.ts_card_render_first_word_markdown = l13;
        this.ts_card_render_first_word_markdown_done = l14;
        this.ts_card_render_first_word = l15;
        this.ts_card_render_last_word = l16;
        this.card_is_reuse = bool;
        this.card_has_dfeault_content = bool2;
        this.content_len = l17;
        this.full_duration = l18;
    }
}
