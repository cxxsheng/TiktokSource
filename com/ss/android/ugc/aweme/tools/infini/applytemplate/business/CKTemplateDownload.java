package com.ss.android.ugc.aweme.tools.infini.applytemplate.business;

import X.C545170LJo;
import X.InterfaceC1876150yoU;
import X.InterfaceC422920GbP;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKTemplateDownload implements InterfaceC422920GbP {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(732));

    @Override // X.InterfaceC422920GbP
    public final void LIZ(final GenericTemplate model, boolean z, final Function0<Unit> onSuccess, final Function1<? super String, Unit> onFail) {
        String title;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[applyTemplateCheckDownload] isResourceReady: ");
        sb.append(z);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        if (z) {
            onSuccess.invoke();
            return;
        }
        if (((InterfaceC1876150yoU) this.LIZ.getValue()).isGenericTemplateReady(model)) {
            C545170LJo.LIZ("[applyTemplateCheckDownload] isGenericTemplateReady invoke");
            onSuccess.invoke();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[applyTemplateCheckDownload] ");
        CKGenericTemplateModel genericTemplateModel = model.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb2.append(title);
        sb2.append(" has no cache start download");
        C545170LJo.LIZ(StringBuilderCache.release(sb2));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((InterfaceC1876150yoU) this.LIZ.getValue()).LJIIIIZZ(model, ResourcePriorityStrategy.InsertFrontAndPauseRunning, new NPGenericTemplatePresetProcessCallback() { // from class: X.0GYk
            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onSuccess(NPPreset nPPreset) {
                String title2;
                super.onSuccess(nPPreset);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[applyTemplateCheckDownload] ");
                CKGenericTemplateModel genericTemplateModel2 = model.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    title2 = genericTemplateModel2.getTitle();
                } else {
                    title2 = null;
                }
                sb3.append(title2);
                sb3.append(" download success spend:");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                C545170LJo.LIZ(StringBuilderCache.release(sb3));
                onSuccess.invoke();
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onFailure(NPError nPError) {
                String title2;
                String msg;
                Integer numValueOf;
                super.onFailure(nPError);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[applyTemplateCheckDownload] ");
                CKGenericTemplateModel genericTemplateModel2 = model.getGenericTemplateModel();
                String msg2 = null;
                if (genericTemplateModel2 != null) {
                    title2 = genericTemplateModel2.getTitle();
                } else {
                    title2 = null;
                }
                sb3.append(title2);
                sb3.append(" download Fail spend:");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb3.append(' ');
                if (nPError != null) {
                    msg = nPError.getMsg();
                } else {
                    msg = null;
                }
                sb3.append(msg);
                sb3.append(' ');
                if (nPError != null) {
                    numValueOf = Integer.valueOf(nPError.getCode());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                C545170LJo.LIZ(StringBuilderCache.release(sb3));
                Function1<String, Unit> function1 = onFail;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("download resource fail, error=");
                if (nPError != null) {
                    msg2 = nPError.getMsg();
                }
                sb4.append(msg2);
                function1.invoke(StringBuilderCache.release(sb4));
            }
        });
    }
}
