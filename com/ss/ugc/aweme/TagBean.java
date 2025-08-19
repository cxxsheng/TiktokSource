package com.ss.ugc.aweme;

import java.io.Serializable;

/* loaded from: classes28.dex */
public final class TagBean implements Serializable {
    public String authorId;
    public String enterFrom;
    public float globalContainerHeight;
    public float globalContainerWidth;
    public float globalX;
    public float globalY;
    public String groupId;
    public int pageIndex;
    public int picCnt;
    public int relationTag;
    public TagInteractionStickerStruct tagInteractStruct;
    public float x = 0.5f;
    public float y = 0.5f;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final float getGlobalContainerHeight() {
        return this.globalContainerHeight;
    }

    public final float getGlobalContainerWidth() {
        return this.globalContainerWidth;
    }

    public final float getGlobalX() {
        return this.globalX;
    }

    public final float getGlobalY() {
        return this.globalY;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getPicCnt() {
        return this.picCnt;
    }

    public final int getRelationTag() {
        return this.relationTag;
    }

    public final TagInteractionStickerStruct getTagInteractStruct() {
        return this.tagInteractStruct;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setGlobalContainerHeight(float f) {
        this.globalContainerHeight = f;
    }

    public final void setGlobalContainerWidth(float f) {
        this.globalContainerWidth = f;
    }

    public final void setGlobalX(float f) {
        this.globalX = f;
    }

    public final void setGlobalY(float f) {
        this.globalY = f;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public final void setPicCnt(int i) {
        this.picCnt = i;
    }

    public final void setRelationTag(int i) {
        this.relationTag = i;
    }

    public final void setTagInteractStruct(TagInteractionStickerStruct tagInteractionStickerStruct) {
        this.tagInteractStruct = tagInteractionStickerStruct;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }
}
