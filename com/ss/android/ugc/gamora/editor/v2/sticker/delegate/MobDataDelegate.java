package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.InterfaceC680210QfQ;
import X.InterfaceC738130Sqe;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MobDataDelegate implements InterfaceC738130Sqe, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC738130Sqe
    public final Map<String, Map<String, String>> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC738130Sqe
    public final int LIZ() {
        return MobUtilsKt.LJJJJLL((VideoPublishEditModel) this.b.getValue());
    }

    @Override // X.InterfaceC738130Sqe
    public final Pair<Integer, Integer> LIZJ() {
        return MobUtilsKt.LJJLIIIJ((VideoPublishEditModel) this.b.getValue());
    }

    @Override // X.InterfaceC738130Sqe
    public final String getContentSource() {
        return VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) this.b.getValue());
    }

    @Override // X.InterfaceC738130Sqe
    public final String getContentType() {
        return VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) this.b.getValue());
    }

    @Override // X.InterfaceC738130Sqe
    public final String getEnterFrom() {
        return VideoEditPageMobHelper.LJIIJ((VideoPublishEditModel) this.b.getValue());
    }

    public MobDataDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1136));
    }
}
