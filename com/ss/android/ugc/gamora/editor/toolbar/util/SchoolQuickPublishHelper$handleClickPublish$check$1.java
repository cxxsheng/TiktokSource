package com.ss.android.ugc.gamora.editor.toolbar.util;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SchoolQuickPublishHelper$handleClickPublish$check$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ List<Function1<Function0<Unit>, Unit>> $checkList;
    public final /* synthetic */ Function0<Unit> $complete;
    public final /* synthetic */ int $index;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SchoolQuickPublishHelper$handleClickPublish$check$1(int i, List<? extends Function1<? super Function0<Unit>, Unit>> list, Function0<Unit> function0) {
        super(0);
        this.$index = i;
        this.$checkList = list;
        this.$complete = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        int i = this.$index + 1;
        List<Function1<Function0<Unit>, Unit>> list = this.$checkList;
        Function0<Unit> function0 = this.$complete;
        if (i >= list.size()) {
            function0.invoke();
        } else {
            list.get(i).invoke(new SchoolQuickPublishHelper$handleClickPublish$check$1(i, list, function0));
        }
        return Unit.INSTANCE;
    }
}
