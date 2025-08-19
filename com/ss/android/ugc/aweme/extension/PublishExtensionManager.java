package com.ss.android.ugc.aweme.extension;

import X.C2317371Fga;
import X.C545560LLb;
import android.os.Bundle;
import android.util.Log;
import android.widget.LinearLayout;
import androidx.core.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishExtensionConfig;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUtils;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import defpackage.DuxComposeApiImplAndroid;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishExtensionManager {
    public final AVPublishContentType LIZ;
    public final PublishExtensionConfig LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final IAVPublishExtension<?> LIZ() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.publish.IAVPublishExtension<*>");
        return (IAVPublishExtension) value;
    }

    public final List<Pair<Class<?>, IAVPublishExtension<?>>> LIZIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (List) value;
    }

    public final void LJ() {
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishExtensionManager onDestroy isinit=");
        sb.append(this.LIZJ);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LIZ().onDestroy();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishExtensionManager not init ");
        sb2.append(Log.getStackTraceString(new Exception()));
        c545560LLb.LJ(StringBuilderCache.release(sb2));
    }

    public final void LJFF() {
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishExtensionManager onResume isinit=");
        sb.append(this.LIZJ);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LIZ().onResume();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishExtensionManager not init ");
        sb2.append(Log.getStackTraceString(new Exception()));
        c545560LLb.LJ(StringBuilderCache.release(sb2));
    }

    public final void LJII(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishExtensionManager onSaveInstanceState isinit=");
        sb.append(this.LIZJ);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LIZ().onSaveInstanceState(outState);
        }
    }

    public final void LIZLLL(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishExtensionManager onBackPressed isinit=");
        sb.append(this.LIZJ);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LIZ().onBackPressed(publishOutput);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishExtensionManager not init ");
        sb2.append(Log.getStackTraceString(new Exception()));
        c545560LLb.LJ(StringBuilderCache.release(sb2));
    }

    public final void LJI(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishExtensionManager onSaveDraft isinit=");
        sb.append(this.LIZJ);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LIZ().onSaveDraft(publishOutput);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishExtensionManager not init ");
        sb2.append(Log.getStackTraceString(new Exception()));
        c545560LLb.LJ(StringBuilderCache.release(sb2));
    }

    public PublishExtensionManager(AVPublishContentType contentType, PublishExtensionConfig publishExtensionConfig) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.LIZ = contentType;
        this.LIZIZ = publishExtensionConfig;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 176));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 14));
    }

    public final <T> void LJIIIIZZ(Class<T> clazz, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(block, "block");
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishExtensionManager runWithModel isinit=");
        sb.append(this.LIZJ);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        DuxComposeApiImplAndroid duxComposeApiImplAndroid = (Object) AVPublishExtensionUtils.findModel(LIZIZ(), clazz);
        if (duxComposeApiImplAndroid != null) {
            block.invoke(duxComposeApiImplAndroid);
        }
    }

    public final void LIZJ(AVPublishExtensionComponent component, LinearLayout extensionWidgetContainer, Bundle bundle, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(extensionWidgetContainer, "extensionWidgetContainer");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            IAVPublishExtension iAVPublishExtension = (IAVPublishExtension) ((Pair) it.next()).second;
            if (iAVPublishExtension != null) {
                iAVPublishExtension.onCreate(component, new AVPublishExtensionUIContainer(true, extensionWidgetContainer), bundle, this.LIZ, publishOutput, extensionMisc, callback);
            }
        }
        Iterator<T> it2 = LIZIZ().iterator();
        while (it2.hasNext()) {
            IAVPublishExtension iAVPublishExtension2 = (IAVPublishExtension) ((Pair) it2.next()).second;
            if (iAVPublishExtension2 != null) {
                iAVPublishExtension2.onCreateFinish();
            }
        }
        IPublishService iPublishService = C2317371Fga.LJIILLIIL;
        LIZIZ();
        iPublishService.getClass();
        this.LIZJ = true;
    }
}
