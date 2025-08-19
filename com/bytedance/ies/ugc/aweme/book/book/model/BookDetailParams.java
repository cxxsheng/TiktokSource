package com.bytedance.ies.ugc.aweme.book.book.model;

import X.C400001aF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class BookDetailParams implements Serializable {
    public final String bookId;
    public final String cid;
    public long createTime;
    public final String defaultTab;
    public final String enterFrom;
    public final String enterMethod;
    public final String fromAuthorId;
    public final String fromGroupId;
    public final boolean fullScreen;
    public volatile boolean isDeserialize;
    public boolean isRetry;
    public final boolean isUseActivity;
    public final String logExtra;
    public final Lazy logMap$delegate;
    public final String previousEnterFrom;
    public final Boolean showBookDetail;

    public final BookDetailParams copy(String bookId, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, Boolean bool, String str6, String str7, String str8, boolean z3, long j) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        return new BookDetailParams(bookId, str, str2, str3, str4, z, z2, str5, bool, str6, str7, str8, z3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookDetailParams)) {
            return false;
        }
        BookDetailParams bookDetailParams = (BookDetailParams) obj;
        return Intrinsics.areEqual(this.bookId, bookDetailParams.bookId) && Intrinsics.areEqual(this.enterFrom, bookDetailParams.enterFrom) && Intrinsics.areEqual(this.enterMethod, bookDetailParams.enterMethod) && Intrinsics.areEqual(this.fromGroupId, bookDetailParams.fromGroupId) && Intrinsics.areEqual(this.fromAuthorId, bookDetailParams.fromAuthorId) && this.fullScreen == bookDetailParams.fullScreen && this.isUseActivity == bookDetailParams.isUseActivity && Intrinsics.areEqual(this.previousEnterFrom, bookDetailParams.previousEnterFrom) && Intrinsics.areEqual(this.showBookDetail, bookDetailParams.showBookDetail) && Intrinsics.areEqual(this.defaultTab, bookDetailParams.defaultTab) && Intrinsics.areEqual(this.cid, bookDetailParams.cid) && Intrinsics.areEqual(this.logExtra, bookDetailParams.logExtra) && this.isRetry == bookDetailParams.isRetry && this.createTime == bookDetailParams.createTime;
    }

    public int hashCode() {
        int iHashCode = this.bookId.hashCode() * 31;
        String str = this.enterFrom;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterMethod;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fromGroupId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fromAuthorId;
        int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.fullScreen ? 1231 : 1237)) * 31) + (this.isUseActivity ? 1231 : 1237)) * 31;
        String str5 = this.previousEnterFrom;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.showBookDetail;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.defaultTab;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cid;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.logExtra;
        int iHashCode10 = (((iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.isRetry ? 1231 : 1237)) * 31;
        long j = this.createTime;
        return iHashCode10 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "BookDetailParams(bookId=" + this.bookId + ", enterFrom=" + this.enterFrom + ", enterMethod=" + this.enterMethod + ", fromGroupId=" + this.fromGroupId + ", fromAuthorId=" + this.fromAuthorId + ", fullScreen=" + this.fullScreen + ", isUseActivity=" + this.isUseActivity + ", previousEnterFrom=" + this.previousEnterFrom + ", showBookDetail=" + this.showBookDetail + ", defaultTab=" + this.defaultTab + ", cid=" + this.cid + ", logExtra=" + this.logExtra + ", isRetry=" + this.isRetry + ", createTime=" + this.createTime + ')';
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getCid() {
        return this.cid;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getDefaultTab() {
        return this.defaultTab;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getFromAuthorId() {
        return this.fromAuthorId;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final boolean getFullScreen() {
        return this.fullScreen;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getPreviousEnterFrom() {
        return this.previousEnterFrom;
    }

    public final Boolean getShowBookDetail() {
        return this.showBookDetail;
    }

    public final boolean isRetry() {
        return this.isRetry;
    }

    public final boolean isUseActivity() {
        return this.isUseActivity;
    }

    public final Map<String, String> getLogExtraMap() {
        Object objCreateFailure;
        Object obj = null;
        if (this.logExtra == null) {
            return null;
        }
        if (this.isDeserialize) {
            return (Map) this.logMap$delegate.getValue();
        }
        this.isDeserialize = true;
        try {
            ((Map) this.logMap$delegate.getValue()).putAll(C400001aF.LIZ(new JSONObject(this.logExtra)));
            objCreateFailure = (Map) this.logMap$delegate.getValue();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.mo.boo13", "glexma", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Map) obj;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setRetry(boolean z) {
        this.isRetry = z;
    }

    public BookDetailParams(String bookId, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, Boolean bool, String str6, String str7, String str8, boolean z3, long j) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        this.bookId = bookId;
        this.enterFrom = str;
        this.enterMethod = str2;
        this.fromGroupId = str3;
        this.fromAuthorId = str4;
        this.fullScreen = z;
        this.isUseActivity = z2;
        this.previousEnterFrom = str5;
        this.showBookDetail = bool;
        this.defaultTab = str6;
        this.cid = str7;
        this.logExtra = str8;
        this.isRetry = z3;
        this.createTime = j;
        this.logMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(109));
    }
}
