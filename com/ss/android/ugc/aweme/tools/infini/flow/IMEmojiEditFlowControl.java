package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C1883160yzn;
import X.C679720Qed;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC676000QWt;
import X.InterfaceC679710Qec;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import android.app.Activity;
import android.content.Context;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS0S1411000_16;
import kotlin.jvm.internal.ALambdaS120S0101000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class IMEmojiEditFlowControl implements IFlowControlService, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMEmojiEditFlowControl";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IMEmojiEditFlowControl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IMEmojiEditFlowControl.class, "aiTextApi", "getAiTextApi()Lcom/ss/android/ugc/aweme/tools/infini/aitext/InfiniAiTextApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(IMEmojiEditFlowControl.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, X.0Qey] */
    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, final IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        String string = this.a.getApplicationContext().getString(R.string.__res_0x7f112ad5);
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = string;
        c1883160yzn.LIZLLL = true;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            ?? LIZ = CreativeStyleProgressFactory.LIZ(validTopActivity, 1800, creativeStyleProgressBuilder);
            LIZ.show();
            objectRef.element = LIZ;
        }
        new C679720Qed(this.a, this.b, this.c).processFlow(serializable, new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.tools.infini.flow.IMEmojiEditFlowControl.processFlow.2
            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final String getCallbackTag() {
                return "IMEmojiEditFlowControl.processFlow";
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
            public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                EditorCompileFlowResult editorCompileFlowResult;
                Pair<List<String>, List<String>> result;
                List<String> first;
                Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                IMEmojiEditFlowControl iMEmojiEditFlowControl = IMEmojiEditFlowControl.this;
                if (iFlowResult instanceof EditorCompileFlowResult) {
                    editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
                } else {
                    editorCompileFlowResult = null;
                }
                iMEmojiEditFlowControl.getClass();
                ArrayList arrayList = new ArrayList();
                if (editorCompileFlowResult != null && (result = editorCompileFlowResult.getResult()) != null && (first = result.getFirst()) != null) {
                    for (String str2 : first) {
                        MediaModel mediaModel = new MediaModel(-1L);
                        mediaModel.setFilePath(str2);
                        mediaModel.setThumbnail(str2);
                        mediaModel.setWidth(1080);
                        mediaModel.setHeight(1080);
                        mediaModel.setType(0);
                        arrayList.add(mediaModel);
                    }
                }
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS0S1411000_16((List) arrayList, (List<MediaModel>) objectRef, (Ref.ObjectRef<InterfaceC679930Qey>) IMEmojiEditFlowControl.this, (IMEmojiEditFlowControl) callback, (IFlowResultCallback) str, (String) z, (boolean) i, 1));
                IMEmojiEditFlowControl iMEmojiEditFlowControl2 = IMEmojiEditFlowControl.this;
                int size = arrayList.size();
                iMEmojiEditFlowControl2.getClass();
                CreativeMonitorExperiment.LJII("add_pic_to_emoji", new ALambdaS120S0101000_16(iMEmojiEditFlowControl2, size, 13));
                ImShootEditFlowControlKt.LIZ("IMEmojiEditFlowControl.processFlow");
            }
        });
        return true;
    }

    public IMEmojiEditFlowControl(Context context, ObjectContainer diContainer, InfiniFlowControlComponent flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = context;
        this.b = diContainer;
        this.c = flowControlApi;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC676000QWt.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
    }
}
