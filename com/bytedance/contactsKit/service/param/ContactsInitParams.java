package com.bytedance.contactsKit.service.param;

import X.C194863115m;
import X.InterfaceC194853115c;
import X.InterfaceC194854115d;
import X.InterfaceC194856115f;
import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes33.dex */
public final class ContactsInitParams {
    public static final /* synthetic */ int LJIIJ = 0;
    public final InterfaceC194853115c LIZ;
    public final Application LIZIZ;
    public final Boolean LIZJ;
    public final InterfaceC194856115f LIZLLL;
    public final InterfaceC194854115d LJ;
    public final Function1<String, Boolean> LJFF;
    public final Function0<Boolean> LJI;
    public final Function2<String, Map<String, String>, Unit> LJII;
    public final boolean LJIIIIZZ;
    public final Function1<C194863115m, Boolean> LJIIIZ;

    @Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "ContactsInitParams.build()", imports = {""}))
    public static final class Builder {
        public Application LIZ;
        public InterfaceC194853115c LIZIZ;
        public Boolean LIZJ;
        public InterfaceC194856115f LIZLLL;
        public InterfaceC194854115d LJ;
        public Function1<? super String, Boolean> LJFF;
        public Function2<? super String, ? super Map<String, String>, Unit> LJII;
        public boolean LJIIIIZZ;
        public Function0<Boolean> LJI = AFLambdaS336S0000000_38.get$arr$(11);
        public Function1<? super C194863115m, Boolean> LJIIIZ = AFLambdaS396S0000000_38.get$arr$(19);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactsInitParams:\n            contactsAccountService=");
        sb.append(this.LIZ);
        sb.append("\n            application=");
        sb.append(this.LIZIZ);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public ContactsInitParams(Builder builder) {
        this.LIZ = builder.LIZIZ;
        this.LIZIZ = builder.LIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
        this.LJII = builder.LJII;
        this.LJIIIIZZ = builder.LJIIIIZZ;
        this.LJIIIZ = builder.LJIIIZ;
    }
}
