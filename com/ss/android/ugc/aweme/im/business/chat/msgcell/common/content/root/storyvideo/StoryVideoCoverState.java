package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C05I4;
import X.C0MZH;
import X.C1746200vQt;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryVideoCoverState extends C05I4 {
    public final Function1<Triple<? extends View, ? extends View, ? extends SessionInfo>, Unit> clickListener;
    public final Pair<Integer, Integer> contentSize;
    public final int coverTopMargin;
    public final StoryVideoContent currentContent;
    public final Message message;
    public final boolean needCracking;
    public final Drawable playableDrawable;
    public final Boolean preDataFromLocal;
    public final C1746200vQt preloadData;
    public final Function1<String, Unit> reportListener;
    public final C0MZH sizeConfig;
    public final Boolean videoCanPlay;

    public final StoryVideoCoverState copy(Message message, StoryVideoContent storyVideoContent, boolean z, Pair<Integer, Integer> pair, C1746200vQt c1746200vQt, Boolean bool, Boolean bool2, Drawable drawable, int i, Function1<? super Triple<? extends View, ? extends View, ? extends SessionInfo>, Unit> function1, Function1<? super String, Unit> function12, C0MZH c0mzh) {
        return new StoryVideoCoverState(message, storyVideoContent, z, pair, c1746200vQt, bool, bool2, drawable, i, function1, function12, c0mzh);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryVideoCoverState)) {
            return false;
        }
        StoryVideoCoverState storyVideoCoverState = (StoryVideoCoverState) obj;
        return Intrinsics.areEqual(this.message, storyVideoCoverState.message) && Intrinsics.areEqual(this.currentContent, storyVideoCoverState.currentContent) && this.needCracking == storyVideoCoverState.needCracking && Intrinsics.areEqual(this.contentSize, storyVideoCoverState.contentSize) && Intrinsics.areEqual(this.preloadData, storyVideoCoverState.preloadData) && Intrinsics.areEqual(this.preDataFromLocal, storyVideoCoverState.preDataFromLocal) && Intrinsics.areEqual(this.videoCanPlay, storyVideoCoverState.videoCanPlay) && Intrinsics.areEqual(this.playableDrawable, storyVideoCoverState.playableDrawable) && this.coverTopMargin == storyVideoCoverState.coverTopMargin && Intrinsics.areEqual(this.clickListener, storyVideoCoverState.clickListener) && Intrinsics.areEqual(this.reportListener, storyVideoCoverState.reportListener) && Intrinsics.areEqual(this.sizeConfig, storyVideoCoverState.sizeConfig);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        StoryVideoContent storyVideoContent = this.currentContent;
        int iHashCode2 = (((iHashCode + (storyVideoContent == null ? 0 : storyVideoContent.hashCode())) * 31) + (this.needCracking ? 1231 : 1237)) * 31;
        Pair<Integer, Integer> pair = this.contentSize;
        int iHashCode3 = (iHashCode2 + (pair == null ? 0 : pair.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.preloadData;
        int iHashCode4 = (iHashCode3 + (c1746200vQt == null ? 0 : c1746200vQt.hashCode())) * 31;
        Boolean bool = this.preDataFromLocal;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.videoCanPlay;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Drawable drawable = this.playableDrawable;
        int iHashCode7 = (((iHashCode6 + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.coverTopMargin) * 31;
        Function1<Triple<? extends View, ? extends View, ? extends SessionInfo>, Unit> function1 = this.clickListener;
        int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<String, Unit> function12 = this.reportListener;
        int iHashCode9 = (iHashCode8 + (function12 == null ? 0 : function12.hashCode())) * 31;
        C0MZH c0mzh = this.sizeConfig;
        return iHashCode9 + (c0mzh != null ? c0mzh.hashCode() : 0);
    }

    public String toString() {
        return "StoryVideoCoverState(message=" + this.message + ", currentContent=" + this.currentContent + ", needCracking=" + this.needCracking + ", contentSize=" + this.contentSize + ", preloadData=" + this.preloadData + ", preDataFromLocal=" + this.preDataFromLocal + ", videoCanPlay=" + this.videoCanPlay + ", playableDrawable=" + this.playableDrawable + ", coverTopMargin=" + this.coverTopMargin + ", clickListener=" + this.clickListener + ", reportListener=" + this.reportListener + ", sizeConfig=" + this.sizeConfig + ')';
    }

    public final Function1<Triple<? extends View, ? extends View, ? extends SessionInfo>, Unit> getClickListener() {
        return this.clickListener;
    }

    public final Pair<Integer, Integer> getContentSize() {
        return this.contentSize;
    }

    public final int getCoverTopMargin() {
        return this.coverTopMargin;
    }

    public final StoryVideoContent getCurrentContent() {
        return this.currentContent;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final boolean getNeedCracking() {
        return this.needCracking;
    }

    public final Drawable getPlayableDrawable() {
        return this.playableDrawable;
    }

    public final Boolean getPreDataFromLocal() {
        return this.preDataFromLocal;
    }

    public final C1746200vQt getPreloadData() {
        return this.preloadData;
    }

    public final Function1<String, Unit> getReportListener() {
        return this.reportListener;
    }

    public final C0MZH getSizeConfig() {
        return this.sizeConfig;
    }

    public final Boolean getVideoCanPlay() {
        return this.videoCanPlay;
    }

    public StoryVideoCoverState() {
        this(null, null, false, null, null, null, null, null, 0, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StoryVideoCoverState(Message message, StoryVideoContent storyVideoContent, boolean z, Pair<Integer, Integer> pair, C1746200vQt c1746200vQt, Boolean bool, Boolean bool2, Drawable drawable, int i, Function1<? super Triple<? extends View, ? extends View, ? extends SessionInfo>, Unit> function1, Function1<? super String, Unit> function12, C0MZH c0mzh) {
        this.message = message;
        this.currentContent = storyVideoContent;
        this.needCracking = z;
        this.contentSize = pair;
        this.preloadData = c1746200vQt;
        this.preDataFromLocal = bool;
        this.videoCanPlay = bool2;
        this.playableDrawable = drawable;
        this.coverTopMargin = i;
        this.clickListener = function1;
        this.reportListener = function12;
        this.sizeConfig = c0mzh;
    }
}
