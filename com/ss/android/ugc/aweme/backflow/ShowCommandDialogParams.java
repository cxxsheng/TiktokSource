package com.ss.android.ugc.aweme.backflow;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ShowCommandDialogParams implements Serializable {
    public final String code;
    public final boolean isGoToPageDirectly;
    public final boolean isShowInCurrentShareUserPage;
    public final int qrCodeType;
    public final String reflowTime;
    public final String type;

    public final ShowCommandDialogParams copy(String str, int i, String str2, boolean z, String str3, boolean z2) {
        return new ShowCommandDialogParams(str, i, str2, z, str3, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowCommandDialogParams)) {
            return false;
        }
        ShowCommandDialogParams showCommandDialogParams = (ShowCommandDialogParams) obj;
        return Intrinsics.areEqual(this.code, showCommandDialogParams.code) && this.qrCodeType == showCommandDialogParams.qrCodeType && Intrinsics.areEqual(this.type, showCommandDialogParams.type) && this.isGoToPageDirectly == showCommandDialogParams.isGoToPageDirectly && Intrinsics.areEqual(this.reflowTime, showCommandDialogParams.reflowTime) && this.isShowInCurrentShareUserPage == showCommandDialogParams.isShowInCurrentShareUserPage;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.qrCodeType) * 31;
        String str2 = this.type;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isGoToPageDirectly ? 1231 : 1237)) * 31;
        String str3 = this.reflowTime;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.isShowInCurrentShareUserPage ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowCommandDialogParams(code=");
        sb.append(this.code);
        sb.append(", qrCodeType=");
        sb.append(this.qrCodeType);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", isGoToPageDirectly=");
        sb.append(this.isGoToPageDirectly);
        sb.append(", reflowTime=");
        sb.append(this.reflowTime);
        sb.append(", isShowInCurrentShareUserPage=");
        sb.append(this.isShowInCurrentShareUserPage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCode() {
        return this.code;
    }

    public final int getQrCodeType() {
        return this.qrCodeType;
    }

    public final String getReflowTime() {
        return this.reflowTime;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean isGoToPageDirectly() {
        return this.isGoToPageDirectly;
    }

    public final boolean isShowInCurrentShareUserPage() {
        return this.isShowInCurrentShareUserPage;
    }

    public ShowCommandDialogParams() {
        this(null, 0, "", false, "default", false);
    }

    public ShowCommandDialogParams(String str, int i, String str2, boolean z, String str3, boolean z2) {
        this.code = str;
        this.qrCodeType = i;
        this.type = str2;
        this.isGoToPageDirectly = z;
        this.reflowTime = str3;
        this.isShowInCurrentShareUserPage = z2;
    }
}
