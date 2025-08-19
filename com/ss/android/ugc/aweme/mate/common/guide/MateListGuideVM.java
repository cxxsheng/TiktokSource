package com.ss.android.ugc.aweme.mate.common.guide;

import X.C0FRK;
import X.C0FRL;
import X.C0FRM;
import Y.AConsumerS96S0100000_8;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class MateListGuideVM extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public boolean a;
    public boolean b;
    public boolean c;
    public String d = "list_default";
    public String e = "";
    public final MutableSharedFlow<Integer> f = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public C0FRK g = new C0FRK("");
    public final PublishSubject<Unit> h;
    public final PublishSubject<Unit> i;
    public Disposable j;

    public final void cl1() {
        bl1("card onPageSelect");
        this.h.onNext(Unit.INSTANCE);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public MateListGuideVM() {
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.h = publishSubjectCreate;
        PublishSubject<Unit> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.i = publishSubjectCreate2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Yk1() {
        /*
            r4 = this;
            boolean r0 = r4.a
            r3 = 1
            if (r0 == 0) goto L6
            return r3
        L6:
            boolean r0 = r4.b
            r2 = 0
            if (r0 != 0) goto L38
            X.0FRK r0 = r4.g
            r0.getClass()
            com.bytedance.keva.Keva r1 = X.C0FRK.LIZ()
            java.lang.String r0 = r0.LIZIZ
            int r1 = r1.getInt(r0, r2)
            X.0FRM r0 = r4.Zk1()
            int r0 = r0.LJ()
            if (r1 >= r0) goto L38
            X.0FRK r0 = r4.g
            r0.getClass()
            com.bytedance.keva.Keva r1 = X.C0FRK.LIZ()
            java.lang.String r0 = r0.LIZJ
            int r0 = r1.getInt(r0, r2)
            if (r0 >= r3) goto L38
        L35:
            r4.a = r3
            return r3
        L38:
            r3 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM.Yk1():boolean");
    }

    public final C0FRM Zk1() {
        C0FRM c0frmLIZIZ = ((C0FRL) MateGuideCardSettings.LIZ.getValue()).LIZIZ(this.d);
        if (c0frmLIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("warning, MateGuideCardSceneConfig for ");
            sb.append(this.d);
            sb.append(" null");
            bl1(StringBuilderCache.release(sb));
            return new C0FRM();
        }
        return c0frmLIZIZ;
    }

    public final void bl1(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append(", ");
        sb.append(str);
        MateListUtils.LJI("mate_guide_card", StringBuilderCache.release(sb));
    }

    public final void al1(String guideScene, String enterFrom) {
        Intrinsics.checkNotNullParameter(guideScene, "guideScene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.d = guideScene;
        bl1("guide init");
        this.e = enterFrom;
        this.g = new C0FRK(guideScene);
        PublishSubject<Unit> publishSubject = this.h;
        PublishSubject<Unit> publishSubject2 = this.i;
        final AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = AFLambdaS421S0000000_8.get$arr$(89);
        this.j = publishSubject.zipWith(publishSubject2, new BiFunction(aFLambdaS421S0000000_8) { // from class: X.0FRN
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS421S0000000_8, "function");
                this.LIZ = aFLambdaS421S0000000_8;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this, 316), 23), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(262), 23));
    }
}
