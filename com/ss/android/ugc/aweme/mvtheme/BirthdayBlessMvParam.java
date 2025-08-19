package com.ss.android.ugc.aweme.mvtheme;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BirthdayBlessMvParam implements Serializable {

    @SerializedName("template_items")
    public final List<BirthdayEffectTemplate> templateItems;

    public final BirthdayBlessMvParam copy(List<BirthdayEffectTemplate> templateItems) {
        Intrinsics.checkNotNullParameter(templateItems, "templateItems");
        return new BirthdayBlessMvParam(templateItems);
    }

    public final List<BirthdayEffectTemplate> getTemplateItems() {
        return this.templateItems;
    }

    public final int getTemplateCount() {
        return this.templateItems.size();
    }

    public int hashCode() {
        return Objects.hash(this.templateItems);
    }

    public String toString() {
        return CheckNpe.toStringFormat("BirthdayBlessMvParam:%s", this.templateItems);
    }

    public BirthdayBlessMvParam(List<BirthdayEffectTemplate> templateItems) {
        Intrinsics.checkNotNullParameter(templateItems, "templateItems");
        this.templateItems = templateItems;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BirthdayBlessMvParam)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((BirthdayBlessMvParam) obj).templateItems}, new Object[]{this.templateItems});
    }

    public final BirthdayEffectTemplate getCurrentTemplate(String str) {
        Object next;
        Iterator<T> it = this.templateItems.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((BirthdayEffectTemplate) next).getEffectId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (BirthdayEffectTemplate) next;
    }

    public final BirthdayEffectTemplate getNextTemplate(String str) {
        int iNextIndex;
        List<BirthdayEffectTemplate> list = this.templateItems;
        ListIterator<BirthdayEffectTemplate> listIterator = list.listIterator(list.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (Intrinsics.areEqual(listIterator.previous().getEffectId(), str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        BirthdayEffectTemplate birthdayEffectTemplate = (BirthdayEffectTemplate) CollectionsKt___CollectionsKt.getOrNull(this.templateItems, iNextIndex + 1);
        if (birthdayEffectTemplate == null) {
            return (BirthdayEffectTemplate) CollectionsKt___CollectionsKt.firstOrNull((List) this.templateItems);
        }
        return birthdayEffectTemplate;
    }
}
