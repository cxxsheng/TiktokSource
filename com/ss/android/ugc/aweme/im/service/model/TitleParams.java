package com.ss.android.ugc.aweme.im.service.model;

import X.InterfaceC1840980xtl;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TitleParams {
    public Integer LIZ;
    public View LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public String LJFF;
    public Integer LJI;
    public RightTextData LJII;

    public static final class RightTextData implements Serializable {
        public int disableRightColor;
        public String disableRightText;
        public int enableRightColor;
        public String enableRightText;
        public boolean supportSelectAll;
        public InterfaceC1840980xtl titleSelectAllJudge;

        public final RightTextData copy(String enableRightText, int i, String disableRightText, int i2, boolean z, InterfaceC1840980xtl interfaceC1840980xtl) {
            Intrinsics.checkNotNullParameter(enableRightText, "enableRightText");
            Intrinsics.checkNotNullParameter(disableRightText, "disableRightText");
            return new RightTextData(enableRightText, i, disableRightText, i2, z, interfaceC1840980xtl);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RightTextData)) {
                return false;
            }
            RightTextData rightTextData = (RightTextData) obj;
            return Intrinsics.areEqual(this.enableRightText, rightTextData.enableRightText) && this.enableRightColor == rightTextData.enableRightColor && Intrinsics.areEqual(this.disableRightText, rightTextData.disableRightText) && this.disableRightColor == rightTextData.disableRightColor && this.supportSelectAll == rightTextData.supportSelectAll && Intrinsics.areEqual(this.titleSelectAllJudge, rightTextData.titleSelectAllJudge);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.enableRightText.hashCode() * 31) + this.enableRightColor) * 31) + this.disableRightText.hashCode()) * 31) + this.disableRightColor) * 31) + (this.supportSelectAll ? 1231 : 1237)) * 31;
            InterfaceC1840980xtl interfaceC1840980xtl = this.titleSelectAllJudge;
            return iHashCode + (interfaceC1840980xtl == null ? 0 : interfaceC1840980xtl.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RightTextData(enableRightText=");
            sb.append(this.enableRightText);
            sb.append(", enableRightColor=");
            sb.append(this.enableRightColor);
            sb.append(", disableRightText=");
            sb.append(this.disableRightText);
            sb.append(", disableRightColor=");
            sb.append(this.disableRightColor);
            sb.append(", supportSelectAll=");
            sb.append(this.supportSelectAll);
            sb.append(", titleSelectAllJudge=");
            sb.append(this.titleSelectAllJudge);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getDisableRightColor() {
            return this.disableRightColor;
        }

        public final String getDisableRightText() {
            return this.disableRightText;
        }

        public final int getEnableRightColor() {
            return this.enableRightColor;
        }

        public final String getEnableRightText() {
            return this.enableRightText;
        }

        public final boolean getSupportSelectAll() {
            return this.supportSelectAll;
        }

        public final InterfaceC1840980xtl getTitleSelectAllJudge() {
            return this.titleSelectAllJudge;
        }

        public final void setDisableRightColor(int i) {
            this.disableRightColor = i;
        }

        public final void setEnableRightColor(int i) {
            this.enableRightColor = i;
        }

        public final void setSupportSelectAll(boolean z) {
            this.supportSelectAll = z;
        }

        public final void setTitleSelectAllJudge(InterfaceC1840980xtl interfaceC1840980xtl) {
            this.titleSelectAllJudge = interfaceC1840980xtl;
        }

        public final void setDisableRightText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.disableRightText = str;
        }

        public final void setEnableRightText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.enableRightText = str;
        }

        public RightTextData(String enableRightText, int i, String disableRightText, int i2, boolean z, InterfaceC1840980xtl interfaceC1840980xtl) {
            Intrinsics.checkNotNullParameter(enableRightText, "enableRightText");
            Intrinsics.checkNotNullParameter(disableRightText, "disableRightText");
            this.enableRightText = enableRightText;
            this.enableRightColor = i;
            this.disableRightText = disableRightText;
            this.disableRightColor = i2;
            this.supportSelectAll = z;
            this.titleSelectAllJudge = interfaceC1840980xtl;
        }
    }
}
