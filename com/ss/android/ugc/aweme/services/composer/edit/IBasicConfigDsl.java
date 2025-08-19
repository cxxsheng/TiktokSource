package com.ss.android.ugc.aweme.services.composer.edit;

import com.ss.ugc.aweme.sticker.BasicConfig;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IBasicConfigDsl extends Serializable {
    BasicConfigCompat basicConfig(Function1<? super BasicConfigDsl, Unit> function1);

    BasicConfig getBasic();

    void setBasic(BasicConfig basicConfig);

    public static final class DefaultImpls {
        public static BasicConfigCompat basicConfig(IBasicConfigDsl iBasicConfigDsl, Function1<? super BasicConfigDsl, Unit> init) {
            BasicConfigCompat basicConfigCompat;
            Intrinsics.checkNotNullParameter(init, "init");
            BasicConfig basic = iBasicConfigDsl.getBasic();
            if ((basic instanceof BasicConfigDsl) && (basicConfigCompat = (BasicConfigCompat) basic) != null) {
                init.invoke(basicConfigCompat);
                return basicConfigCompat;
            }
            return new BasicConfigCompat();
        }
    }
}
