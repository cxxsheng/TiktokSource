package com.ss.android.ugc.aweme.shortvideo.uikit.factory;

import X.C0S0Z;
import X.C1257840ijD;
import X.InterfaceC703660Rc9;
import X.InterfaceC718480S0d;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CreativeStyleActionSheetFactory {
    public static final CreativeStyleActionSheetFactory LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreativeStyleActionSheetFactory.class, "creativeStyleActionSheetService", "getCreativeStyleActionSheetService()Lcom/ss/android/ugc/aweme/shortvideo/uikit/ICreativeStyleActionSheetService;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CreativeStyleActionSheetFactory();
        LIZJ = new C1257840ijD(AFLambdaS315S0000000_17.get$arr$(149));
    }

    @JvmStatic
    public static final InterfaceC703660Rc9 LIZ(int i, C0S0Z creativeStyleActionSheetBuilder) {
        Intrinsics.checkNotNullParameter(creativeStyleActionSheetBuilder, "creativeStyleActionSheetBuilder");
        creativeStyleActionSheetBuilder.LIZ.LJFF = i;
        CreativeStyleActionSheetFactory creativeStyleActionSheetFactory = LIZ;
        creativeStyleActionSheetFactory.getClass();
        InterfaceC718480S0d interfaceC718480S0d = (InterfaceC718480S0d) LIZJ.getValue(creativeStyleActionSheetFactory, LIZIZ[0]);
        if (interfaceC718480S0d == null) {
            interfaceC718480S0d = new InterfaceC718480S0d() { // from class: X.0S1Q
                @Override // X.InterfaceC718480S0d
                public final InterfaceC703660Rc9 LIZ(C0S0Z builder) {
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    return new InterfaceC703660Rc9() { // from class: X.0S1R
                        @Override // X.InterfaceC703660Rc9
                        public final void dismiss() {
                        }

                        @Override // X.InterfaceC703660Rc9
                        public final void show(FragmentManager manager, String tag) {
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            Intrinsics.checkNotNullParameter(tag, "tag");
                        }
                    };
                }
            };
        }
        return interfaceC718480S0d.LIZ(creativeStyleActionSheetBuilder);
    }
}
