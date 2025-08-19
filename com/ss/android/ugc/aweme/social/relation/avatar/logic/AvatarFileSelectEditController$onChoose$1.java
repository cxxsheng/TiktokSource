package com.ss.android.ugc.aweme.social.relation.avatar.logic;

import X.C536370Ku0;
import X.C536430Ku6;
import android.app.Activity;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OnActivityResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarFileSelectEditController$onChoose$1", f = "AvatarFileSelectEditController.kt", i = {}, l = {94, 107}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AvatarFileSelectEditController$onChoose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activityContext;
    public final /* synthetic */ C536370Ku0 $fileResult;
    public int label;
    public final /* synthetic */ AvatarFileSelectEditController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarFileSelectEditController$onChoose$1(Activity activity, AvatarFileSelectEditController avatarFileSelectEditController, C536370Ku0 c536370Ku0, Continuation<? super AvatarFileSelectEditController$onChoose$1> continuation) {
        super(2, continuation);
        this.$activityContext = activity;
        this.this$0 = avatarFileSelectEditController;
        this.$fileResult = c536370Ku0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvatarFileSelectEditController$onChoose$1(this.$activityContext, this.this$0, this.$fileResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarFileSelectEditController$onChoose$1$1", f = "AvatarFileSelectEditController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarFileSelectEditController$onChoose$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C536430Ku6 $fileProcessResult;
        public final /* synthetic */ C536370Ku0 $fileResult;
        public final /* synthetic */ Activity $validAct;
        public int label;
        public final /* synthetic */ AvatarFileSelectEditController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AvatarFileSelectEditController avatarFileSelectEditController, Activity activity, C536370Ku0 c536370Ku0, C536430Ku6 c536430Ku6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = avatarFileSelectEditController;
            this.$validAct = activity;
            this.$fileResult = c536370Ku0;
            this.$fileProcessResult = c536430Ku6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$validAct, this.$fileResult, this.$fileProcessResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            int i;
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                final AvatarFileSelectEditController avatarFileSelectEditController = this.this$0;
                final Activity activity = this.$validAct;
                final C536370Ku0 c536370Ku0 = this.$fileResult;
                final C536430Ku6 c536430Ku6 = this.$fileProcessResult;
                avatarFileSelectEditController.getClass();
                if (c536370Ku0.LIZIZ == 1) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("real openCrop,activity=");
                sb.append(activity.getClass().getSimpleName());
                RelationLog.i("avatar_setting_log", StringBuilderCache.release(sb));
                OnActivityResultCallback onActivityResultCallback = new OnActivityResultCallback() { // from class: X.0Ku7
                    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
                    @Override // com.bytedance.router.OnActivityResultCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onActivityResult(int r20, int r21, android.content.Intent r22) {
                        /*
                            Method dump skipped, instructions count: 439
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C536440Ku7.onActivityResult(int, int, android.content.Intent):void");
                    }
                };
                if (z) {
                    i = 10019;
                } else {
                    i = 10020;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//profile/crop");
                if (!c536430Ku6.LIZLLL) {
                    str = "original_url";
                } else {
                    str = "original_uri";
                }
                smartRouteBuildRoute.withParam(str, c536430Ku6.LIZIZ);
                String str2 = avatarFileSelectEditController.b.LIZ;
                if (str2 == null) {
                    str2 = "";
                }
                smartRouteBuildRoute.withParam("enter_from", str2);
                smartRouteBuildRoute.withParam("is_oval", true);
                smartRouteBuildRoute.withParam("extra_is_from_camera", z);
                smartRouteBuildRoute.withParam("extra_request_code", i);
                smartRouteBuildRoute.withParam("rect_ratio", 1.0f);
                smartRouteBuildRoute.withParam("rect_margin", UtilityKotlinExtentionsKt.LIZ(30.0f));
                smartRouteBuildRoute.withParam("extra_min_width", 250);
                smartRouteBuildRoute.withParam("extra_min_height", 250);
                smartRouteBuildRoute.withParam("extra_disallow_avatar_story", false);
                smartRouteBuildRoute.withParam("disable_restart_album", true);
                smartRouteBuildRoute.withParam("is_open_with_router_callback", true);
                if (z && c536430Ku6.LIZJ.length() > 0) {
                    smartRouteBuildRoute.withParam("input_photo_secure_frame_path", c536430Ku6.LIZJ);
                }
                if (SettingsManager.getInstance().getBooleanValue("avatar_file_select_edit_url_transfer", true)) {
                    smartRouteBuildRoute.withParam("original_url", c536430Ku6.LIZIZ);
                }
                smartRouteBuildRoute.open(BuildConfig.VERSION_CODE, onActivityResultCallback);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarFileSelectEditController$onChoose$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
