package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply;

import X.C05I4;
import X.C0MFH;
import X.C0MZL;
import X.C1746200vQt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaRefState extends C05I4 {
    public final C0MFH clickListener;
    public final Boolean contentIsEnable;
    public final Pair<Integer, Integer> contentSize;
    public final C0MZL coverUrlModel;
    public final String invalidHint;
    public final Boolean isSender;
    public final C1746200vQt preloadPicData;
    public final Boolean removeLikePanel;
    public final String tips;

    public final MediaRefState copy(String str, String str2, C0MZL c0mzl, C1746200vQt c1746200vQt, Pair<Integer, Integer> pair, Boolean bool, Boolean bool2, Boolean bool3, C0MFH c0mfh) {
        return new MediaRefState(str, str2, c0mzl, c1746200vQt, pair, bool, bool2, bool3, c0mfh);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaRefState)) {
            return false;
        }
        MediaRefState mediaRefState = (MediaRefState) obj;
        return Intrinsics.areEqual(this.tips, mediaRefState.tips) && Intrinsics.areEqual(this.invalidHint, mediaRefState.invalidHint) && Intrinsics.areEqual(this.coverUrlModel, mediaRefState.coverUrlModel) && Intrinsics.areEqual(this.preloadPicData, mediaRefState.preloadPicData) && Intrinsics.areEqual(this.contentSize, mediaRefState.contentSize) && Intrinsics.areEqual(this.isSender, mediaRefState.isSender) && Intrinsics.areEqual(this.removeLikePanel, mediaRefState.removeLikePanel) && Intrinsics.areEqual(this.contentIsEnable, mediaRefState.contentIsEnable) && Intrinsics.areEqual(this.clickListener, mediaRefState.clickListener);
    }

    public int hashCode() {
        String str = this.tips;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.invalidHint;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0MZL c0mzl = this.coverUrlModel;
        int iHashCode3 = (iHashCode2 + (c0mzl == null ? 0 : c0mzl.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.preloadPicData;
        int iHashCode4 = (iHashCode3 + (c1746200vQt == null ? 0 : c1746200vQt.hashCode())) * 31;
        Pair<Integer, Integer> pair = this.contentSize;
        int iHashCode5 = (iHashCode4 + (pair == null ? 0 : pair.hashCode())) * 31;
        Boolean bool = this.isSender;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.removeLikePanel;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.contentIsEnable;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        C0MFH c0mfh = this.clickListener;
        return iHashCode8 + (c0mfh != null ? c0mfh.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaRefState(tips=");
        sb.append(this.tips);
        sb.append(", invalidHint=");
        sb.append(this.invalidHint);
        sb.append(", coverUrlModel=");
        sb.append(this.coverUrlModel);
        sb.append(", preloadPicData=");
        sb.append(this.preloadPicData);
        sb.append(", contentSize=");
        sb.append(this.contentSize);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", removeLikePanel=");
        sb.append(this.removeLikePanel);
        sb.append(", contentIsEnable=");
        sb.append(this.contentIsEnable);
        sb.append(", clickListener=");
        sb.append(this.clickListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0MFH getClickListener() {
        return this.clickListener;
    }

    public final Boolean getContentIsEnable() {
        return this.contentIsEnable;
    }

    public final Pair<Integer, Integer> getContentSize() {
        return this.contentSize;
    }

    public final C0MZL getCoverUrlModel() {
        return this.coverUrlModel;
    }

    public final String getInvalidHint() {
        return this.invalidHint;
    }

    public final C1746200vQt getPreloadPicData() {
        return this.preloadPicData;
    }

    public final Boolean getRemoveLikePanel() {
        return this.removeLikePanel;
    }

    public final String getTips() {
        return this.tips;
    }

    public final Boolean isSender() {
        return this.isSender;
    }

    public MediaRefState() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public MediaRefState(String str, String str2, C0MZL c0mzl, C1746200vQt c1746200vQt, Pair<Integer, Integer> pair, Boolean bool, Boolean bool2, Boolean bool3, C0MFH c0mfh) {
        this.tips = str;
        this.invalidHint = str2;
        this.coverUrlModel = c0mzl;
        this.preloadPicData = c1746200vQt;
        this.contentSize = pair;
        this.isSender = bool;
        this.removeLikePanel = bool2;
        this.contentIsEnable = bool3;
        this.clickListener = c0mfh;
    }
}
