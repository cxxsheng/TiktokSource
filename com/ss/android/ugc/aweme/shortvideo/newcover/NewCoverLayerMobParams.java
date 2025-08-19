package com.ss.android.ugc.aweme.shortvideo.newcover;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NewCoverLayerMobParams implements Serializable {
    public int coverHeight;
    public float coverWhratio;
    public int coverWidth;
    public boolean isCoverTemplate;
    public int isDragCover;
    public boolean isNewText;
    public boolean isPicAdjust;
    public boolean isPicUpload;
    public boolean isRecTitleBefore;
    public boolean isRecommendPic;
    public int isRecommendText;
    public boolean isSticker;
    public boolean isText;
    public boolean isTextTemplate;
    public int textNum;
    public final List<String> fontName = new ArrayList();
    public final List<String> fontID = new ArrayList();
    public final List<String> textColor = new ArrayList();
    public final List<String> coverTitleID = new ArrayList();
    public String coverTemplateID = "";
    public String coverTabName = "";
    public List<String> textTemplateID = new ArrayList();
    public List<String> textTemplateContent = new ArrayList();
    public List<String> textContent = new ArrayList();
    public String videoCoverSource = "";
    public String cutCoordinate = "";
    public Set<String> recommendTextList = new LinkedHashSet();
    public String itemId = "";

    public final int getCoverHeight() {
        return this.coverHeight;
    }

    public final String getCoverTabName() {
        return this.coverTabName;
    }

    public final String getCoverTemplateID() {
        return this.coverTemplateID;
    }

    public final List<String> getCoverTitleID() {
        return this.coverTitleID;
    }

    public final float getCoverWhratio() {
        return this.coverWhratio;
    }

    public final int getCoverWidth() {
        return this.coverWidth;
    }

    public final String getCutCoordinate() {
        return this.cutCoordinate;
    }

    public final List<String> getFontID() {
        return this.fontID;
    }

    public final List<String> getFontName() {
        return this.fontName;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Set<String> getRecommendTextList() {
        return this.recommendTextList;
    }

    public final List<String> getTextColor() {
        return this.textColor;
    }

    public final List<String> getTextContent() {
        return this.textContent;
    }

    public final int getTextNum() {
        return this.textNum;
    }

    public final List<String> getTextTemplateContent() {
        return this.textTemplateContent;
    }

    public final List<String> getTextTemplateID() {
        return this.textTemplateID;
    }

    public final String getVideoCoverSource() {
        return this.videoCoverSource;
    }

    public final boolean isCoverTemplate() {
        return this.isCoverTemplate;
    }

    public final int isDragCover() {
        return this.isDragCover;
    }

    public final boolean isNewText() {
        return this.isNewText;
    }

    public final boolean isPicAdjust() {
        return this.isPicAdjust;
    }

    public final boolean isPicUpload() {
        return this.isPicUpload;
    }

    public final boolean isRecTitleBefore() {
        return this.isRecTitleBefore;
    }

    public final boolean isRecommendPic() {
        return this.isRecommendPic;
    }

    public final int isRecommendText() {
        return this.isRecommendText;
    }

    public final boolean isSticker() {
        return this.isSticker;
    }

    public final boolean isText() {
        return this.isText;
    }

    public final boolean isTextTemplate() {
        return this.isTextTemplate;
    }

    public final void setCoverHeight(int i) {
        this.coverHeight = i;
    }

    public final void setCoverTemplate(boolean z) {
        this.isCoverTemplate = z;
    }

    public final void setCoverWhratio(float f) {
        this.coverWhratio = f;
    }

    public final void setCoverWidth(int i) {
        this.coverWidth = i;
    }

    public final void setDragCover(int i) {
        this.isDragCover = i;
    }

    public final void setNewText(boolean z) {
        this.isNewText = z;
    }

    public final void setPicAdjust(boolean z) {
        this.isPicAdjust = z;
    }

    public final void setPicUpload(boolean z) {
        this.isPicUpload = z;
    }

    public final void setRecTitleBefore(boolean z) {
        this.isRecTitleBefore = z;
    }

    public final void setRecommendPic(boolean z) {
        this.isRecommendPic = z;
    }

    public final void setRecommendText(int i) {
        this.isRecommendText = i;
    }

    public final void setSticker(boolean z) {
        this.isSticker = z;
    }

    public final void setText(boolean z) {
        this.isText = z;
    }

    public final void setTextNum(int i) {
        this.textNum = i;
    }

    public final void setTextTemplate(boolean z) {
        this.isTextTemplate = z;
    }

    public final void setCoverTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverTabName = str;
    }

    public final void setCoverTemplateID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverTemplateID = str;
    }

    public final void setCutCoordinate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cutCoordinate = str;
    }

    public final void setItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemId = str;
    }

    public final void setRecommendTextList(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.recommendTextList = set;
    }

    public final void setTextContent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textContent = list;
    }

    public final void setTextTemplateContent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textTemplateContent = list;
    }

    public final void setTextTemplateID(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textTemplateID = list;
    }

    public final void setVideoCoverSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoCoverSource = str;
    }
}
