package com.bytedance.android.window.shop.repository.tab.entity;

import X.C607350NlC;
import X.C608290Nmi;
import X.C608300Nmj;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowChildCategoryVO {
    public static final /* synthetic */ int LIZIZ = 0;
    public final List<ChildCategoryVO> LIZ;

    public static final class ChildCategoryItemVO implements Serializable {
        public static final C608290Nmi Companion = new C608290Nmi();
        public final int bgColor;
        public final ChildCategoryTextVO prefix;
        public final ChildCategoryTextVO suffix;
        public final ChildCategoryTextVO title;

        public final int getBgColor() {
            return this.bgColor;
        }

        public final ChildCategoryTextVO getPrefix() {
            return this.prefix;
        }

        public final ChildCategoryTextVO getSuffix() {
            return this.suffix;
        }

        public final ChildCategoryTextVO getTitle() {
            return this.title;
        }

        public ChildCategoryItemVO(ChildCategoryTextVO childCategoryTextVO, ChildCategoryTextVO title, ChildCategoryTextVO childCategoryTextVO2, int i) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.prefix = childCategoryTextVO;
            this.title = title;
            this.suffix = childCategoryTextVO2;
            this.bgColor = i;
        }
    }

    public static final class ChildCategoryTextVO implements Serializable {
        public static final C608300Nmj Companion = new C608300Nmj();
        public final String text;
        public final int textColor;

        public final String getText() {
            return this.text;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        public ChildCategoryTextVO(String text, int i) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.textColor = i;
        }
    }

    public static final class ChildCategoryVO implements Serializable {
        public static final C607350NlC Companion = new Object() { // from class: X.0NlC
        };
        public final String id;
        public boolean selected;
        public final ChildCategoryItemVO selectedItem;
        public final ChildCategoryItemVO unselectedItem;

        public final String getId() {
            return this.id;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final ChildCategoryItemVO getSelectedItem() {
            return this.selectedItem;
        }

        public final ChildCategoryItemVO getUnselectedItem() {
            return this.unselectedItem;
        }

        public final void setSelected(boolean z) {
            this.selected = z;
        }

        public ChildCategoryVO(ChildCategoryItemVO selectedItem, ChildCategoryItemVO unselectedItem, boolean z, String id) {
            Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
            Intrinsics.checkNotNullParameter(unselectedItem, "unselectedItem");
            Intrinsics.checkNotNullParameter(id, "id");
            this.selectedItem = selectedItem;
            this.unselectedItem = unselectedItem;
            this.selected = z;
            this.id = id;
        }
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowChildCategoryVO:%s", this.LIZ);
    }

    public WindowChildCategoryVO(List<ChildCategoryVO> subCategoryVO) {
        Intrinsics.checkNotNullParameter(subCategoryVO, "subCategoryVO");
        this.LIZ = subCategoryVO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowChildCategoryVO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((WindowChildCategoryVO) obj).LIZ}, new Object[]{this.LIZ});
    }
}
