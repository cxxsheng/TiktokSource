package com.ss.android.ugc.aweme.discover.model;

import X.C2226908hE;
import X.C2227308hI;
import X.InterfaceC502110Jfq;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GuideSearchWord extends GsTypeData implements InterfaceC502110Jfq<C2226908hE> {

    @SerializedName("attached_text")
    public List<GSAttachedText> attachedTextList;
    public boolean hasLabel;

    @SerializedName("icon")
    public GsIconStruct icon;

    @SerializedName("id")
    public String id;
    public boolean isExpandMinHeightForAttachedText;
    public boolean isExpandMinHeightForLabel;
    public boolean isHeader;

    @SerializedName("gs_label")
    public GsLabel label;

    @SerializedName("log_info")
    public Map<String, ? extends Object> logInfo;

    @SerializedName("query_id")
    public String queryId;

    @SerializedName("search_keyword")
    public String searchKeyword;

    @SerializedName("search_mode")
    public Integer searchMode;
    public boolean selectable;
    public boolean selected;
    public boolean shouldMob;

    @SerializedName("transparent_param")
    public Map<String, ? extends Object> transparentParam;

    @SerializedName("type")
    public String type;
    public String viewWord;

    @SerializedName("word")
    public String word;

    @SerializedName("words_image")
    public UrlModel wordImage;

    public static /* synthetic */ void getSearchMode$annotations() {
    }

    public final List<GSAttachedText> getAttachedTextList() {
        return this.attachedTextList;
    }

    public final boolean getHasLabel() {
        return this.hasLabel;
    }

    public final GsIconStruct getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final GsLabel getLabel() {
        return this.label;
    }

    public final Map<String, Object> getLogInfo() {
        return this.logInfo;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public final Integer getSearchMode() {
        return this.searchMode;
    }

    public final boolean getSelectable() {
        return this.selectable;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final boolean getShouldMob() {
        return this.shouldMob;
    }

    public final Map<String, Object> getTransparentParam() {
        return this.transparentParam;
    }

    public final String getType() {
        return this.type;
    }

    public final String getViewWord() {
        return this.viewWord;
    }

    public final String getWord() {
        return this.word;
    }

    public final UrlModel getWordImage() {
        return this.wordImage;
    }

    public final boolean isExpandMinHeightForAttachedText() {
        return this.isExpandMinHeightForAttachedText;
    }

    public final boolean isExpandMinHeightForLabel() {
        return this.isExpandMinHeightForLabel;
    }

    public final boolean isHeader() {
        return this.isHeader;
    }

    public GuideSearchWord() {
        this(1);
    }

    public String toString() {
        String str = this.word;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        return "";
    }

    @Override // X.InterfaceC502110Jfq
    public List<C2226908hE> getPreloadImages() {
        ArrayList arrayList = new ArrayList();
        UrlModel urlModel = this.wordImage;
        if (urlModel != null) {
            C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
            Intrinsics.checkNotNullExpressionValue(c2226908hELIZ, "convert(...)");
            arrayList.add(c2226908hELIZ);
        }
        return arrayList;
    }

    public final void setAttachedTextList(List<GSAttachedText> list) {
        this.attachedTextList = list;
    }

    public final void setExpandMinHeightForAttachedText(boolean z) {
        this.isExpandMinHeightForAttachedText = z;
    }

    public final void setExpandMinHeightForLabel(boolean z) {
        this.isExpandMinHeightForLabel = z;
    }

    public final void setHasLabel(boolean z) {
        this.hasLabel = z;
    }

    public final void setHeader(boolean z) {
        this.isHeader = z;
    }

    public final void setIcon(GsIconStruct gsIconStruct) {
        this.icon = gsIconStruct;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLabel(GsLabel gsLabel) {
        this.label = gsLabel;
    }

    public final void setLogInfo(Map<String, ? extends Object> map) {
        this.logInfo = map;
    }

    public final void setQueryId(String str) {
        this.queryId = str;
    }

    public final void setSearchKeyword(String str) {
        this.searchKeyword = str;
    }

    public final void setSearchMode(Integer num) {
        this.searchMode = num;
    }

    public final void setSelectable(boolean z) {
        this.selectable = z;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setShouldMob(boolean z) {
        this.shouldMob = z;
    }

    public final void setTransparentParam(Map<String, ? extends Object> map) {
        this.transparentParam = map;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setViewWord(String str) {
        this.viewWord = str;
    }

    public final void setWord(String str) {
        this.word = str;
    }

    public final void setWordImage(UrlModel urlModel) {
        this.wordImage = urlModel;
    }

    public GuideSearchWord(int i) {
        super(i);
        this.selectable = true;
        this.shouldMob = true;
    }
}
