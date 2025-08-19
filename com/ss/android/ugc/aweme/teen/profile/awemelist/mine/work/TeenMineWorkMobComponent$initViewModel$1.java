package com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work;

import X.C1298460jmj;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public final /* synthetic */ class TeenMineWorkMobComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenMineWorkMobComponent$initViewModel$1(Object obj) {
        super(1, obj, TeenMineWorkMobComponent.class, "mobTeenPersonalWorkTabShow", "mobTeenPersonalWorkTabShow(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.receiver.getClass();
        if (i == 1) {
            C1298460jmj.LIZ.onEvent("teen_personal_work_tab_show", new LinkedHashMap());
        }
    }
}
