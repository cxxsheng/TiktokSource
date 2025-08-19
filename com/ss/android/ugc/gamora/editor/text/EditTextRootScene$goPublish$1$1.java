package com.ss.android.ugc.gamora.editor.text;

import X.C748950TJi;
import X.InterfaceC709620Rll;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.gamora.editor.text.content.TextContentData;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.EditTextRootScene$goPublish$1$1", f = "EditTextRootScene.kt", i = {}, l = {337}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EditTextRootScene$goPublish$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $it;
    public int label;
    public final /* synthetic */ EditTextRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextRootScene$goPublish$1$1(EditTextRootScene editTextRootScene, String str, Continuation<? super EditTextRootScene$goPublish$1$1> continuation) {
        super(2, continuation);
        this.this$0 = editTextRootScene;
        this.$it = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditTextRootScene$goPublish$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String textContent;
        int length;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        VideoPublishEditModel videoPublishEditModel = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ((InterfaceC709620Rll) this.this$0.i.getValue()).kb0();
            Lazy lazy = SCreationConfig.LIZ;
            String str = "";
            if (SCreationConfig.LJI()) {
                TextContentData textContentData = (TextContentData) GsonProtectorUtils.fromJson(new Gson(), this.$it, TextContentData.class);
                if (textContentData == null || (textContent = textContentData.getTextContent()) == null) {
                    textContent = "";
                }
            } else {
                textContent = ((TextContentData) GsonProtectorUtils.fromJson(new Gson(), this.$it, TextContentData.class)).getTextContent();
            }
            VideoPublishEditModel videoPublishEditModel2 = this.this$0.b;
            if (videoPublishEditModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel2 = null;
            }
            EditOriginTextModel originTextModel = videoPublishEditModel2.getOriginTextModel();
            if (originTextModel != null) {
                String str2 = this.$it;
                if (str2 != null) {
                    str = str2;
                }
                originTextModel.setContent(str);
            }
            VideoPublishEditModel videoPublishEditModel3 = this.this$0.b;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel3 = null;
            }
            EditOriginTextModel originTextModel2 = videoPublishEditModel3.getOriginTextModel();
            if (originTextModel2 != null) {
                originTextModel2.setTextContent(textContent);
            }
            VideoPublishEditModel videoPublishEditModel4 = this.this$0.b;
            if (videoPublishEditModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel4 = null;
            }
            EditOriginTextModel originTextModel3 = videoPublishEditModel4.getOriginTextModel();
            if (originTextModel3 != null) {
                if (textContent != null) {
                    length = textContent.length();
                } else {
                    length = 0;
                }
                originTextModel3.setTextLength(length);
            }
            VideoPublishEditModel videoPublishEditModel5 = this.this$0.b;
            if (videoPublishEditModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel5 = null;
            }
            EditContextModel editContextModel = videoPublishEditModel5.getEditContextModel();
            if (editContextModel != null) {
                editContextModel.setResetBizContext(Boxing.boxBoolean(false));
            }
            VideoPublishEditModel videoPublishEditModel6 = this.this$0.b;
            if (videoPublishEditModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel6 = null;
            }
            videoPublishEditModel6.getPublishSafeModel().setClickPublishBtnTime(Boxing.boxLong(System.currentTimeMillis()));
            EditTextRootScene editTextRootScene = this.this$0;
            this.label = 1;
            editTextRootScene.LLJJIJIIJIL();
            if (Unit.INSTANCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Intent intent = new Intent();
        VideoPublishEditModel videoPublishEditModel7 = this.this$0.b;
        if (videoPublishEditModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel7 = null;
        }
        intent.putExtra("args", (Serializable) videoPublishEditModel7);
        intent.putExtra("new_comer_publish_story", false);
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().quickPublish((FragmentActivity) this.this$0.getActivity(), intent, "video_edit_page");
        VideoPublishEditModel videoPublishEditModel8 = this.this$0.b;
        if (videoPublishEditModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
        } else {
            videoPublishEditModel = videoPublishEditModel8;
        }
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId != null) {
            C748950TJi.LIZIZ.LIZIZ(creationId, false);
        }
        return Unit.INSTANCE;
    }
}
