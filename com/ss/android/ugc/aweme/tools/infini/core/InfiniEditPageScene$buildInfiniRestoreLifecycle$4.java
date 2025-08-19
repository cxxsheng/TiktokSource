package com.ss.android.ugc.aweme.tools.infini.core;

import X.C2268221DjV;
import X.C738060SqX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.NativeTextTemplate;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.editor.TextComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final /* synthetic */ class InfiniEditPageScene$buildInfiniRestoreLifecycle$4 extends FunctionReferenceImpl implements Function2<CreationData, InfiniComposer, Unit> {
    public InfiniEditPageScene$buildInfiniRestoreLifecycle$4(Object obj) {
        super(2, obj, InfiniEditPageScene.class, "onComposerRestoreEnd", "onComposerRestoreEnd(Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;Lcom/ss/android/ugc/aweme/services/composer/editor/InfiniComposer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(CreationData creationData, InfiniComposer infiniComposer) throws NumberFormatException {
        invoke2(creationData, infiniComposer);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CreationData p0, InfiniComposer p1) throws NumberFormatException {
        NativeTextTemplateModel nativeTextTemplateModel;
        Object next;
        Object objCreateFailure;
        int i;
        String topColor;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        InfiniEditPageScene infiniEditPageScene = (InfiniEditPageScene) this.receiver;
        infiniEditPageScene.getClass();
        CreationData creationData = infiniEditPageScene.b;
        creationData.getEditorData().setEnterFrom(p1.getEnterFrom());
        creationData.getEditorData().getAudioData().restoreFirstTime(p1.getAudio());
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(553));
        for (PackComposer packComposer : p1.getPacks()) {
            TextComposer text = packComposer.getText();
            if (text != null) {
                Iterator<T> it = creationData.getEditorData().getPackData().iterator();
                while (true) {
                    nativeTextTemplateModel = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((InfiniPackData) next).getUuid(), packComposer.getUuid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InfiniPackData infiniPackData = (InfiniPackData) next;
                if (infiniPackData != null) {
                    try {
                        objCreateFailure = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(text.getExtraList());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.InfiniEditPageSceneKt", "restoreNativeText", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    String str = (String) objCreateFailure;
                    List<String> text2 = text.getText();
                    List<TextExtraStruct> extraList = text.getExtraList();
                    if (str == null) {
                        str = "";
                    }
                    NativeTextContentData nativeTextContentData = new NativeTextContentData(text2, extraList, str, text.getContentHeight());
                    float textSize = text.getTextSize();
                    NativeTextTemplate target = text.getTarget();
                    if (target != null) {
                        int height = target.getHeight();
                        nativeTextTemplateModel = new NativeTextTemplateModel(target.getText(), target.getTemplateId(), target.getImageUri(), target.getLocalPath(), target.getWidth(), height, target.getPaddingLeft(), target.getPaddingRight(), target.getPaddingTop(), target.getPaddingBottom(), target.getName());
                    }
                    int i2 = ((C738060SqX) lazy.getValue()).LIZ.getInt("native_text_font_color", -197380);
                    int i3 = ((C738060SqX) lazy.getValue()).LIZ.getInt("native_text_font_bg_color", 0);
                    if (text.getTarget() == null) {
                        CanvasBackground background = ((ClipComposer) CollectionsKt___CollectionsKt.first((List) packComposer.getClips())).getBackground();
                        if (background != null && (topColor = background.getTopColor()) != null) {
                            i = Integer.parseInt(topColor);
                        } else {
                            i = -15395563;
                        }
                    } else {
                        i = ((C738060SqX) lazy.getValue()).LIZ.getInt("native_text_edit_bg_color", -15395563);
                    }
                    infiniPackData.setNativeTextData(new InfiniNativeTextData(nativeTextContentData, null, nativeTextTemplateModel, textSize, null, i2, i3, i, null, 0, null, null, 3858, null));
                }
            }
        }
    }
}
