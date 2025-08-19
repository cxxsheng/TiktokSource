package com.ss.android.ugc.gamora.editor.text;

import X.C0S6X;
import X.C2317371Fga;
import X.InterfaceC709620Rll;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.gamora.editor.text.content.TextContentData;
import java.io.Serializable;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.EditTextRootScene$goQuickPublish$1$1", f = "EditTextRootScene.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EditTextRootScene$goQuickPublish$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isStory;
    public final /* synthetic */ String $it;
    public int label;
    public final /* synthetic */ EditTextRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextRootScene$goQuickPublish$1$1(EditTextRootScene editTextRootScene, String str, boolean z, Continuation<? super EditTextRootScene$goQuickPublish$1$1> continuation) {
        super(2, continuation);
        this.this$0 = editTextRootScene;
        this.$it = str;
        this.$isStory = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditTextRootScene$goQuickPublish$1$1(this.this$0, this.$it, this.$isStory, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int length;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ((InterfaceC709620Rll) this.this$0.i.getValue()).kb0();
            String textContent = ((TextContentData) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, this.$it, TextContentData.class)).getTextContent();
            VideoPublishEditModel videoPublishEditModel = this.this$0.b;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel = null;
            }
            EditOriginTextModel originTextModel = videoPublishEditModel.getOriginTextModel();
            if (originTextModel != null) {
                String str = this.$it;
                if (str == null) {
                    str = "";
                }
                originTextModel.setContent(str);
            }
            VideoPublishEditModel videoPublishEditModel2 = this.this$0.b;
            if (videoPublishEditModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel2 = null;
            }
            EditOriginTextModel originTextModel2 = videoPublishEditModel2.getOriginTextModel();
            if (originTextModel2 != null) {
                originTextModel2.setTextContent(textContent);
            }
            VideoPublishEditModel videoPublishEditModel3 = this.this$0.b;
            if (videoPublishEditModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel3 = null;
            }
            EditOriginTextModel originTextModel3 = videoPublishEditModel3.getOriginTextModel();
            if (originTextModel3 != null) {
                if (textContent != null) {
                    length = textContent.length();
                } else {
                    length = 0;
                }
                originTextModel3.setTextLength(length);
            }
            VideoPublishEditModel videoPublishEditModel4 = this.this$0.b;
            if (videoPublishEditModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel4 = null;
            }
            videoPublishEditModel4.getPublishSafeModel().setClickStoryPublishBtnTime(Boxing.boxLong(System.currentTimeMillis()));
            EditTextRootScene editTextRootScene = this.this$0;
            this.label = 1;
            editTextRootScene.LLJJIJIIJIL();
            if (Unit.INSTANCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Intent intent = new Intent();
        boolean z = this.$isStory;
        EditTextRootScene editTextRootScene2 = this.this$0;
        intent.putExtra("new_comer_publish_story", z);
        VideoPublishEditModel videoPublishEditModel5 = editTextRootScene2.b;
        if (videoPublishEditModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel5 = null;
        }
        Intrinsics.checkNotNull(videoPublishEditModel5, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra("args", (Serializable) videoPublishEditModel5);
        VideoPublishEditModel videoPublishEditModel6 = this.this$0.b;
        if (videoPublishEditModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mModel");
            videoPublishEditModel6 = null;
        }
        if (videoPublishEditModel6.isEditPageIMShare()) {
            C0S6X c0s6x = (C0S6X) ServiceManager.get().getService(C0S6X.class);
            Activity activityRequireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            VideoPublishEditModel videoPublishEditModel7 = this.this$0.b;
            if (videoPublishEditModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mModel");
                videoPublishEditModel7 = null;
            }
            c0s6x.LJIIIIZZ(activityRequireActivity, videoPublishEditModel7, null);
        } else {
            ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().quickPublish((FragmentActivity) this.this$0.getActivity(), intent, "video_edit_page");
        }
        return Unit.INSTANCE;
    }
}
