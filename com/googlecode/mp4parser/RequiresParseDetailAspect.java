package com.googlecode.mp4parser;

import O.O;
import X.C21731419uX;
import X.InterfaceC21731219uV;
import org.mp4parser.aspectj.lang.NoAspectBoundException;

/* loaded from: classes41.dex */
public class RequiresParseDetailAspect {
    public static /* synthetic */ Throwable ajc$initFailureCause;
    public static final /* synthetic */ RequiresParseDetailAspect ajc$perSingletonInstance = null;

    public static /* synthetic */ void ajc$postClinit() {
        ajc$perSingletonInstance = new RequiresParseDetailAspect();
    }

    public static boolean hasAspect() {
        if (ajc$perSingletonInstance != null) {
            return true;
        }
        return false;
    }

    static {
        try {
            ajc$postClinit();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    public static RequiresParseDetailAspect aspectOf() {
        RequiresParseDetailAspect requiresParseDetailAspect = ajc$perSingletonInstance;
        if (requiresParseDetailAspect != null) {
            return requiresParseDetailAspect;
        }
        throw new NoAspectBoundException("com.googlecode.mp4parser.RequiresParseDetailAspect", ajc$initFailureCause);
    }

    public void before(InterfaceC21731219uV interfaceC21731219uV) {
        if (((C21731419uX) interfaceC21731219uV).LIZIZ instanceof AbstractBox) {
            C21731419uX c21731419uX = (C21731419uX) interfaceC21731219uV;
            if (!((AbstractBox) c21731419uX.LIZIZ).isParsed()) {
                ((AbstractBox) c21731419uX.LIZIZ).parseDetails();
                return;
            }
            return;
        }
        throw new RuntimeException(O.C("Only methods in subclasses of ", AbstractBox.class.getName(), " can  be annotated with ParseDetail"));
    }
}
