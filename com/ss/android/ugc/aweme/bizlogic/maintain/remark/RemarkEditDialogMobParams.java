package com.ss.android.ugc.aweme.bizlogic.maintain.remark;

import X.C854750XYg;
import X.C854760XYh;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RemarkEditDialogMobParams implements Serializable {
    public static final C854760XYh Companion = new Object() { // from class: X.0XYh
    };
    public final String enterFrom;
    public final String enterMethod;
    public final String previousPage;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    @JvmStatic
    public static final RemarkEditDialogMobParams build() {
        Companion.getClass();
        return new C854750XYg().LIZ();
    }

    @JvmStatic
    public static final RemarkEditDialogMobParams build(Function1<? super C854750XYg, Unit> block) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        C854750XYg c854750XYg = new C854750XYg();
        block.invoke(c854750XYg);
        return c854750XYg.LIZ();
    }

    public RemarkEditDialogMobParams(C854750XYg c854750XYg, DefaultConstructorMarker defaultConstructorMarker) {
        this.enterFrom = c854750XYg.LIZ;
        this.previousPage = c854750XYg.LIZIZ;
        this.enterMethod = c854750XYg.LIZJ;
    }
}
