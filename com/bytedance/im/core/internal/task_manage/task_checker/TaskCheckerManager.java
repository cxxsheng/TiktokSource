package com.bytedance.im.core.internal.task_manage.task_checker;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TaskCheckerManager extends MultiInstanceBaseObject {
    public final IntegerIdTaskExistChecker a;
    public final StringIdTaskExistChecker b;
    public final IntegerIdTaskExistChecker c;
    public final IntegerIdTaskExistChecker d;
    public final IntegerIdTaskExistChecker e;
    public final IntegerIdTaskExistChecker f;
    public final StringIdTaskExistChecker g;
    public final StringIdTaskExistChecker h;
    public final InitFetchConvKvTaskExistChecker i;
    public final IntegerIdTaskExistChecker j;
    public final IntegerIdTaskExistChecker k;
    public final StringIdTaskExistChecker l;

    /* renamed from: m, reason: collision with root package name */
    public final LongIdTaskExistChecker f7857m;
    public final StringIdTaskExistChecker n;
    public final SendMsgKvTaskExistChecker o;

    public final void clearAll() {
        this.a.LIZIZ();
        this.b.LIZIZ();
        this.c.LIZIZ();
        this.d.LIZIZ();
        this.e.LIZIZ();
        this.f.LIZIZ();
        this.g.LIZIZ();
        this.h.LIZIZ();
        ((ConcurrentHashMap) this.i.LIZ).clear();
        this.j.LIZIZ();
        this.k.LIZIZ();
        this.l.LIZIZ();
        this.f7857m.LIZIZ();
        this.n.LIZIZ();
        ((ConcurrentHashMap) this.o.LIZ).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckerManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new IntegerIdTaskExistChecker();
        this.b = new StringIdTaskExistChecker();
        this.c = new IntegerIdTaskExistChecker();
        this.d = new IntegerIdTaskExistChecker();
        this.e = new IntegerIdTaskExistChecker();
        this.f = new IntegerIdTaskExistChecker();
        this.g = new StringIdTaskExistChecker();
        this.h = new StringIdTaskExistChecker();
        this.i = new InitFetchConvKvTaskExistChecker();
        this.j = new IntegerIdTaskExistChecker();
        this.k = new IntegerIdTaskExistChecker();
        this.l = new StringIdTaskExistChecker();
        this.f7857m = new LongIdTaskExistChecker();
        this.n = new StringIdTaskExistChecker();
        this.o = new SendMsgKvTaskExistChecker();
    }
}
