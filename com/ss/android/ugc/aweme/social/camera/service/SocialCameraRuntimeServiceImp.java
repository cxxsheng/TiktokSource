package com.ss.android.ugc.aweme.social.camera.service;

import X.C0TAR;
import X.InterfaceC1386410m4a;
import X.InterfaceC421880GZj;
import X.InterfaceC674290QQe;
import X.InterfaceC675780QVx;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS396S0100000_9;
import Y.AContinuationS298S0200000_9;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPreview;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPublish;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreviewAction;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreviewState;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishAction;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishState;
import com.ss.android.ugc.aweme.services.external.draft.model.DraftQueryFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.setting.performance.AssembleAdvancedSettingsWhenPublish;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.camera.permission.SocialLastPermissionPublishSetting;
import com.ss.android.ugc.aweme.social.camera.permission.SocialPermissionRemindSetting;
import com.ss.android.ugc.aweme.social.camera.text.SocialTextBgFileUtil;
import com.ss.android.ugc.aweme.social.camera.text.SocialTextCameraKeva;
import com.ss.android.ugc.aweme.social.camera.text.toolbar.SocialTextUploadImageEffectRepo;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes11.dex */
public final class SocialCameraRuntimeServiceImp implements ISocialCameraRuntimeService {
    public static volatile SocialCameraRuntimeServiceImp LIZ;

    public static SocialCameraRuntimeServiceImp LIZ() {
        if (LIZ == null) {
            synchronized (SocialCameraRuntimeServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new SocialCameraRuntimeServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final InterfaceC421880GZj LIZJ() {
        return new InterfaceC421880GZj() { // from class: X.0GZe
            @Override // X.InterfaceC421880GZj
            public final Effect LIZLLL() {
                Object objCreateFailure;
                SocialTextUploadImageEffectRepo.LIZ.getClass();
                Effect effect = SocialTextUploadImageEffectRepo.LIZIZ;
                if (effect == null) {
                    try {
                        objCreateFailure = (Effect) GsonProvider.CC.get().getGson().fromJson((String) SocialTextUploadImageEffectRepo.LIZJ.getValue(), Effect.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.tex.to.SocialTextUploadImageEffectRepo", "getLocalEffect", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextUploadImageEffectRepo, LOCAL_EFFECT: parse error: " + thM1869exceptionOrNullimpl);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Effect effect2 = (Effect) objCreateFailure;
                    C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextUploadImageEffectRepo, use local effect");
                    return effect2;
                }
                return effect;
            }

            @Override // X.InterfaceC421880GZj
            public final void LIZIZ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                SocialTextUploadImageEffectRepo.LIZ.getClass();
                C756860Tfl c756860Tfl = C756860Tfl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SocialTextUploadImageEffectRepo, updateEffect call, effect.name = ");
                sb.append(effect.getName());
                C1G59.LJIILIIL(c756860Tfl, StringBuilderCache.release(sb));
                SocialTextUploadImageEffectRepo.LIZIZ = effect;
            }

            @Override // X.InterfaceC421880GZj
            public final void LIZJ(String str) {
                Lazy lazy = SocialTextCameraKeva.LIZ;
                if (str != null) {
                    SocialTextCameraKeva.LJ().storeString(SocialTextCameraKeva.LIZLLL(), str);
                    List mutableList = ArraysKt___ArraysKt.toMutableList(SocialTextCameraKeva.LIZ());
                    mutableList.add(0, str);
                    SocialTextCameraKeva.LJ().storeStringArray(SocialTextCameraKeva.LIZJ(), (String[]) CollectionsKt___CollectionsKt.distinct(mutableList).toArray(new String[0]));
                }
            }

            @Override // X.InterfaceC421880GZj
            public final void LJFF(int i) {
                if (C2252381Cz3.LIZIZ.LIZIZ().LIZJ()) {
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(18, 32, Bitmap.Config.RGB_565);
                        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawColor(i);
                        C1G59.LJIILIIL(C756860Tfl.LIZIZ, "SocialTextCommonUtil createBitmapForFirstFrame success, colorInt = " + i);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                            InfiniComposer.Companion.setFirstFrameUltraBitmap("social_text", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.tex.SocialTextCommonUtil", "tryUseBitmapForFirstFrame", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        C1G59.LJI(C756860Tfl.LIZIZ, "SocialTextCommonUtil createBitmapForFirstFrame fail IllegalArgumentException as " + e.getMessage());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.cam1.tex.SocialTextCommonUtil", "tryUseBitmapForFirstFrame", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJI(C756860Tfl.LIZIZ, "SocialTextCommonUtil createBitmapForFirstFrame fail Exception as " + e2.getMessage());
                    } catch (OutOfMemoryError e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.so.cam1.tex.SocialTextCommonUtil", "tryUseBitmapForFirstFrame", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                        C1G59.LJI(C756860Tfl.LIZIZ, "SocialTextCommonUtil createBitmapForFirstFrame fail OutOfMemoryError as " + e3.getMessage());
                    }
                }
            }

            @Override // X.InterfaceC421880GZj
            public final void LJ(boolean z) {
                boolean z2;
                List<String> listEmptyList;
                Log log = Log.INSTANCE;
                log.d("SocialTextRuntimeService", "tryClearUselessDraft really call");
                String[] strArrLIZ = SocialTextCameraKeva.LIZ();
                if (strArrLIZ.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    C2268221DjV.LIZ().LJJLIIIJL();
                    DraftQueryService draftQueryService = C0GGK.LIZJ;
                    String str = (String) ArraysKt___ArraysKt.first(strArrLIZ);
                    RestoreRequest restoreRequest = new RestoreRequest();
                    restoreRequest.setQueryFrom(DraftQueryFrom.SOCIAL_TEXT);
                    AwemeDraft awemeDraftQueryDraft = draftQueryService.queryDraft(str, restoreRequest);
                    if (awemeDraftQueryDraft != null && C2268221DjV.LIZ().LJIJI().LIZIZ(awemeDraftQueryDraft, new DraftLoadFrom(22, false)).LIZ != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("deleteDraft for first id = ");
                        sb.append(awemeDraftQueryDraft.LJJIJIIJI());
                        log.d("SocialTextRuntimeService", StringBuilderCache.release(sb));
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld.LIZ.LIZJ(awemeDraftQueryDraft, "draft_delete_source_social_text", true, true);
                        SocialTextCameraKeva.LJFF(awemeDraftQueryDraft.LJJIJIIJI());
                    }
                }
                int length = strArrLIZ.length;
                if (z) {
                    listEmptyList = ArraysKt___ArraysKt.toList(strArrLIZ);
                } else if (length > 1) {
                    listEmptyList = ArraysKt___ArraysKt.takeLast(strArrLIZ, length - 1);
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (String str2 : listEmptyList) {
                    C2268221DjV.LIZ().LJJLIIIJL();
                    DraftQueryService draftQueryService2 = C0GGK.LIZJ;
                    RestoreRequest restoreRequest2 = new RestoreRequest();
                    restoreRequest2.setQueryFrom(DraftQueryFrom.SOCIAL_TEXT);
                    AwemeDraft awemeDraftQueryDraft2 = draftQueryService2.queryDraft(str2, restoreRequest2);
                    if (awemeDraftQueryDraft2 != null) {
                        arrayList.add(awemeDraftQueryDraft2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AwemeDraft awemeDraft = (AwemeDraft) it.next();
                    Log log2 = Log.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("deleteDraft for second and more id = ");
                    sb2.append(awemeDraft.LJJIJIIJI());
                    log2.d("SocialTextRuntimeService", StringBuilderCache.release(sb2));
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld.LIZ.LIZJ(awemeDraft, "draft_delete_source_social_text", true, true);
                    Lazy lazy = SocialTextCameraKeva.LIZ;
                    SocialTextCameraKeva.LJFF(awemeDraft.LJJIJIIJI());
                }
            }

            @Override // X.InterfaceC421880GZj
            public final void LIZ(Activity activity, C421890GZk c421890GZk) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (SocialTextBgFileUtil.LIZ()) {
                    C2252381Cz3.LIZIZ.LIZJ().LJI(activity, c421890GZk);
                } else {
                    Task.callInBackground(new ACallableS396S0100000_9(activity, 33)).continueWith(new AContinuationS298S0200000_9(activity, c421890GZk, 6), Task.UI_THREAD_EXECUTOR);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final InterfaceC674290QQe LIZLLL() {
        return new InterfaceC674290QQe() { // from class: X.0QQd
            @Override // X.InterfaceC674290QQe
            public final IFlowControlUIPublish[] LIZIZ() {
                return new IFlowControlUIPublish[]{new IFlowControlUIPublish() { // from class: X.04tT
                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish
                    public final String getUITag() {
                        return "SocialShootFlowControlUiPublish";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish
                    public final FlowControlUIPublish getView(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new FlowControlUIPublish(context) { // from class: X.04tR
                            public View a;
                            public View b;
                            public View c;

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPublish
                            public final void handleUIAction(IFlowControlUIPublishAction action) {
                                Intrinsics.checkNotNullParameter(action, "action");
                                View view = this.a;
                                if (view != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(action, 4007));
                                }
                                View view2 = this.b;
                                if (view2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(action, 4008));
                                }
                                View view3 = this.c;
                                if (view3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(action, 4009));
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPublish
                            public final void handleUIState(IFlowControlUIPublishState state) {
                                Intrinsics.checkNotNullParameter(state, "state");
                                View view = this.a;
                                boolean shouldShowIMShare = state.getShouldShowIMShare();
                                if (view != null) {
                                    if (shouldShowIMShare) {
                                        ViewExtensionsKt.LJIIIIZZ(view);
                                    } else {
                                        ViewExtensionsKt.makeGone(view);
                                    }
                                }
                                View view2 = this.b;
                                boolean shouldFriendsStoryPublish = state.getShouldFriendsStoryPublish();
                                if (view2 != null) {
                                    if (shouldFriendsStoryPublish) {
                                        ViewExtensionsKt.LJIIIIZZ(view2);
                                    } else {
                                        ViewExtensionsKt.makeGone(view2);
                                    }
                                }
                                View view3 = this.c;
                                boolean shouldCloseStoryPublish = state.getShouldCloseStoryPublish();
                                if (view3 != null) {
                                    if (shouldCloseStoryPublish) {
                                        ViewExtensionsKt.LJIIIIZZ(view3);
                                    } else {
                                        ViewExtensionsKt.makeGone(view3);
                                    }
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPublish, android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.flo.pu.SocialCameraUI", "com_ss_android_ugc_aweme_social_camera_flow_publish_SocialCameraUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context);
                                Intrinsics.checkNotNullParameter(context, "context");
                                AFLambdaS415S0000000_2 aFLambdaS415S0000000_2 = AFLambdaS415S0000000_2.get$arr$(42);
                                LinearLayout linearLayout = new LinearLayout(context);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
                                linearLayout.setOrientation(0);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3558, this, false);
                                this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                float f = 4;
                                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (ViewGroup.LayoutParams) aFLambdaS415S0000000_2.invoke(0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3553, this, false);
                                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.u60);
                                if (textView != null) {
                                    textView.setText(BrandService.INSTANCE.getString(textView.getText().toString()));
                                }
                                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, (ViewGroup.LayoutParams) aFLambdaS415S0000000_2.invoke(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0));
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3552, this, false);
                                this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
                                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.u50);
                                if (textView2 != null) {
                                    textView2.setText(BrandService.INSTANCE.getString(textView2.getText().toString()));
                                }
                                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, (ViewGroup.LayoutParams) aFLambdaS415S0000000_2.invoke(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0));
                                addView(linearLayout);
                            }
                        };
                    }
                }};
            }

            @Override // X.InterfaceC674290QQe
            public final IFlowControlUIPreview[] LJFF() {
                return new IFlowControlUIPreview[]{new IFlowControlUIPreview() { // from class: X.04tS
                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview
                    public final String getUITag() {
                        return "SocialShootFlowControlUiPreview";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview
                    public final FlowControlUIPreview getView(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new FlowControlUIPreview(context) { // from class: X.04tQ
                            public View a;
                            public View b;
                            public View c;

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPreview
                            public final void handleUIAction(IFlowControlUIPreviewAction action) {
                                Intrinsics.checkNotNullParameter(action, "action");
                                View view = this.a;
                                if (view != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(action, 4004));
                                }
                                View view2 = this.b;
                                if (view2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(action, 4005));
                                }
                                View view3 = this.c;
                                if (view3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(action, 4006));
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPreview, android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.flo.pre2.SocialCameraPreviewUI", "com_ss_android_ugc_aweme_social_camera_flow_preview_SocialCameraPreviewUI_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIPreview
                            public final void handleUIState(IFlowControlUIPreviewState state) {
                                TextView textView;
                                Intrinsics.checkNotNullParameter(state, "state");
                                View view = this.a;
                                boolean shouldFriendsStoryPublish = state.getShouldFriendsStoryPublish();
                                if (view != null) {
                                    if (shouldFriendsStoryPublish) {
                                        ViewExtensionsKt.LJIIIIZZ(view);
                                    } else {
                                        ViewExtensionsKt.makeGone(view);
                                    }
                                }
                                View view2 = this.b;
                                boolean shouldCloseStoryPublish = state.getShouldCloseStoryPublish();
                                if (view2 != null) {
                                    if (shouldCloseStoryPublish) {
                                        ViewExtensionsKt.LJIIIIZZ(view2);
                                    } else {
                                        ViewExtensionsKt.makeGone(view2);
                                    }
                                }
                                View view3 = this.c;
                                if (view3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.xoc)) != null) {
                                    textView.setText(state.getCoverText());
                                    textView.setContentDescription(state.getCoverText());
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context);
                                Intrinsics.checkNotNullParameter(context, "context");
                                AFLambdaS415S0000000_2 aFLambdaS415S0000000_2 = AFLambdaS415S0000000_2.get$arr$(41);
                                LinearLayout linearLayout = new LinearLayout(getContext());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
                                linearLayout.setOrientation(0);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3554, this, false);
                                this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                float f = 4;
                                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (ViewGroup.LayoutParams) aFLambdaS415S0000000_2.invoke(0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3553, this, false);
                                this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.u60);
                                if (textView != null) {
                                    textView.setText(BrandService.INSTANCE.getString(textView.getText().toString()));
                                }
                                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, (ViewGroup.LayoutParams) aFLambdaS415S0000000_2.invoke(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0));
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3552, this, false);
                                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
                                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.u50);
                                if (textView2 != null) {
                                    textView2.setText(BrandService.INSTANCE.getString(textView2.getText().toString()));
                                }
                                linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, (ViewGroup.LayoutParams) aFLambdaS415S0000000_2.invoke(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0));
                                addView(linearLayout);
                            }
                        };
                    }
                }};
            }

            @Override // X.InterfaceC674290QQe
            public final IFlowControlService[] LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new IFlowControlService[]{new IFlowControlService(context) { // from class: X.0QQX
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final String getActionTag() {
                        return "SocialShootAlbumFlowControl";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final FlowPage getFlowPage() {
                        return FlowPage.ALBUM;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final boolean isAsync() {
                        return IFlowControlService.DefaultImpls.isAsync(this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
                        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
                    }
                }};
            }

            @Override // X.InterfaceC674290QQe
            public final IFlowControlUIAlbum[] LJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new IFlowControlUIAlbum[]{new IFlowControlUIAlbum(context) { // from class: X.0QNq
                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final View getAlbumFirstItemView(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final View getTopView(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final String getUITag() {
                        return "SocialShootFlowControlUiAlbum";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
                        Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final boolean shouldShowAlbumFirstItemView() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final boolean isAlbumHideFirstItemIfNoPermission() {
                        return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
                        IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final FlowControlUIAlbumBottom getBottomView(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new C042M(context2);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new FlowControlUIAlbumPreviewBottom(context2) { // from class: X.03vW
                            public DmtTextView a;

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumPreviewBottom
                            public DmtTextView getSureTextView() {
                                return this.a;
                            }

                            public final DmtTextView getTextView() {
                                return this.a;
                            }

                            public final void setTextView(DmtTextView dmtTextView) {
                                Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
                                this.a = dmtTextView;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context2);
                                Intrinsics.checkNotNullParameter(context2, "context");
                                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3550, (ViewGroup) null);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fj5);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom, android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.flo.al.SocialCameraFlowControlUIPreviewBottomView", "com_ss_android_ugc_aweme_social_camera_flow_album_SocialCameraFlowControlUIPreviewBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
                    public final boolean showStoragePermissionGuideDialog(Context context2, Function0<Unit> function0) {
                        return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context2, function0);
                    }
                }};
            }

            @Override // X.InterfaceC674290QQe
            public final IFlowControlUIEditor[] LIZJ(final ObjectContainer diContainer, CreationData creationData) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                if (!(creationData instanceof CreationData)) {
                    return new IFlowControlUIEditor[0];
                }
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new IFlowControlUIEditor(creationData) { // from class: X.0Gmx
                    public final CreationData a;

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
                    public final String getUITag() {
                        return "SocialShootFlowControlUiEditor";
                    }

                    {
                        Intrinsics.checkNotNullParameter(creationData, "creationData");
                        this.a = creationData;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
                    public final FlowControlUIEditor getView(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (CreationReviewerExtKt.LLLZ(this.a)) {
                            EnsureManager.ensureNotReachHere("social_camera_in_note", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("creation", FormatExtensionKtKt.toJSONString(this.a))));
                        }
                        return new FlowControlUIEditor(this.a, context) { // from class: X.0Gmw
                            public final CreationData a;
                            public final View b;
                            public final DmtTextView c;

                            public final CreationData getCreationData() {
                                return this.a;
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
                            public View getNextView() {
                                return this.b;
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
                            public void setNextBtnText(String text) {
                                Intrinsics.checkNotNullParameter(text, "text");
                                this.c.setText(text);
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
                            public void setNextOnClickListener(Function0<? extends Object> listener) {
                                Intrinsics.checkNotNullParameter(listener, "listener");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS40S0100000_2(listener, 4644));
                            }

                            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.flo.ed.SocialShootControlUIEditorView", "com_ss_android_ugc_aweme_social_camera_flow_editor_SocialShootControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, null, 0);
                                Intrinsics.checkNotNullParameter(creationData, "creationData");
                                Intrinsics.checkNotNullParameter(context, "context");
                                this.a = creationData;
                                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d354f, (ViewGroup) null);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yn5);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                                    int i = C2276541Dwv.LIZ;
                                    if (!C2276541Dwv.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext())) {
                                        ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -1, -1, -1, 0);
                                    }
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yn6);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                this.c = dmtTextView;
                                String stringValue = ABManager.getInstance().getStringValue(true, "social_camera_edit_bottom_text", 31744, "完成");
                                String str = stringValue != null ? stringValue : "完成";
                                if (str.length() != 0) {
                                    Intrinsics.checkNotNull(str);
                                    dmtTextView.setText(str);
                                }
                                addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
                            }
                        };
                    }
                });
                listMutableListOf.add(new IFlowControlUIEditor(diContainer) { // from class: X.0QQi
                    public final ObjectContainer a;

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
                    public final String getUITag() {
                        return "social_text_mode_next_ui_editor";
                    }

                    {
                        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                        this.a = diContainer;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
                    public final FlowControlUIEditor getView(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return new C683900QlN(this.a, context);
                    }
                });
                return (IFlowControlUIEditor[]) listMutableListOf.toArray(new IFlowControlUIEditor[0]);
            }

            @Override // X.InterfaceC674290QQe
            public final IFlowControlService[] LIZLLL(final Context context, final ObjectContainer diContainer) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new IFlowControlService(context, diContainer) { // from class: X.0QQg
                    public final ObjectContainer a;

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final String getActionTag() {
                        return "SocialShootFlowControl";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final FlowPage getFlowPage() {
                        return FlowPage.EDITOR;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final boolean isAsync() {
                        return IFlowControlService.DefaultImpls.isAsync(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
                        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                        this.a = diContainer;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C0QRY.LIZIZ.LIZLLL(this.a);
                        return true;
                    }
                });
                listMutableListOf.add(new IFlowControlService(context, diContainer) { // from class: X.0QQh
                    public final ObjectContainer a;

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final String getActionTag() {
                        return "social_text_flow_next_control";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final FlowPage getFlowPage() {
                        return FlowPage.EDITOR;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final boolean isAsync() {
                        return IFlowControlService.DefaultImpls.isAsync(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
                        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
                        this.a = diContainer;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
                    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C0QRY.LIZIZ.LIZJ(this.a);
                        return true;
                    }
                });
                return (IFlowControlService[]) listMutableListOf.toArray(new IFlowControlService[0]);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final InterfaceC1386410m4a LJ() {
        return SocialCameraComponentRuntimeService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final InterfaceC675780QVx LJFF() {
        return SocialCameraTabRuntimeService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraRuntimeService
    public final C0TAR publishService() {
        return new C0TAR() { // from class: X.0TAg
            public static Keva LJII() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SocialCameraPublishServiceKeva");
                sb.append(AccountProxyService.userService().getCurUserId());
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
                Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
            @Override // X.C0TAR
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.photo.publish.PermissionWrapper LIZLLL() {
                /*
                    r6 = this;
                    com.bytedance.keva.Keva r2 = LJII()
                    java.lang.String r1 = "LastPublishPermission"
                    java.lang.String r0 = ""
                    java.lang.String r5 = r2.getString(r1, r0)
                    if (r5 == 0) goto L3d
                    boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L26
                    if (r0 != 0) goto L3d
                    X.0TAi r0 = new X.0TAi     // Catch: java.lang.Exception -> L26
                    r0.<init>()     // Catch: java.lang.Exception -> L26
                    com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L26
                    java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L26
                    java.lang.Object r0 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L26
                    goto L3e
                L26:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.so.cam1.se.soc15"
                    java.lang.String r2 = "laspubpe"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r0 = "can not read or parse data to PermissionWrapper, content="
                    java.lang.String r1 = O.O.C(r0, r5)
                    java.lang.String r0 = "CommonKevaUtils"
                    com.ss.android.agilelogger.ALog.w(r0, r1, r4)
                L3d:
                    r0 = 0
                L3e:
                    com.ss.android.ugc.aweme.photo.publish.PermissionWrapper r0 = (com.ss.android.ugc.aweme.photo.publish.PermissionWrapper) r0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C746590TAg.LIZLLL():com.ss.android.ugc.aweme.photo.publish.PermissionWrapper");
            }

            @Override // X.C0TAR
            public final SocialLastPermissionPublishSetting LIZJ(C0TDI params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return new SocialLastPermissionPublishSetting(params);
            }

            @Override // X.C0TAR
            public final SocialPermissionRemindSetting LJI(C0TDI params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return new SocialPermissionRemindSetting(params);
            }

            @Override // X.C0TAR
            public final void LIZIZ(PermissionWrapper permission) {
                Intrinsics.checkNotNullParameter(permission, "permission");
                try {
                    LJII().storeString("LastPublishPermission", GsonUtil.toJson(permission));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.se.soc15", "calaspubpe", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.w("CommonKevaUtils", "can storeGsonObject PermissionWrapper, key=LastPublishPermission", e);
                }
            }

            @Override // X.C0TAR
            public final void LIZ(PublishData publishData) throws NumberFormatException {
                PermissionWrapper permissionWrapper;
                int iLJ;
                int iLJ2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C746620TAj.class.getSimpleName());
                sb.append("#modifyPermission");
                String strRelease = StringBuilderCache.release(sb);
                C0TC6.LIZ(strRelease);
                if ((publishData instanceof PublishData) && publishData != null) {
                    if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen()) {
                        publishData.getQuickStoryModel().setPermissionRefactor(1);
                        if (!C0TEN.LJIIZILJ(publishData)) {
                            QuickStoryModel quickStoryModel = publishData.getQuickStoryModel();
                            C748930TJg.LJIIJJI(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.QUICK_STORY_PUBLISH, publishData.getCreationId(), C535410KsS.LIZIZ()), quickStoryModel);
                            EditPermissionModel editPermissionModel = publishData.getEditPermissionModel();
                            C748930TJg.LJIIJ(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.QUICK_STORY_PUBLISH_ATTACH, publishData.getCreationId(), C535410KsS.LIZIZ()), editPermissionModel);
                        }
                        AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.STORY_PUBLISH_CHECK;
                        C745360T5n c745360T5n = new C745360T5n(awemePermissionDependScene, publishData.getCreationId());
                        Lazy lazy = StoryPublishPermissionChecker.LIZ;
                        String creationId = publishData.getCreationId();
                        if (creationId == null) {
                            creationId = "";
                        }
                        Integer numLJFF = C748930TJg.LJFF(c745360T5n, publishData.getQuickStoryModel());
                        if (numLJFF != null) {
                            iLJ2 = numLJFF.intValue();
                        } else {
                            iLJ2 = C748930TJg.LJ(c745360T5n, publishData.getEditPermissionModel());
                        }
                        StoryPublishPermissionChecker.LIZJ(iLJ2, C748930TJg.LJ(c745360T5n, publishData.getEditPermissionModel()), creationId, C748930TJg.LIZJ(new C745360T5n(awemePermissionDependScene, publishData.getCreationId()), publishData.getQuickStoryModel()));
                        if (!AssembleAdvancedSettingsWhenPublish.LIZ()) {
                            publishData.getQuickStoryModel().setDownloadType("3");
                            publishData.getQuickStoryModel().setItemShare(ProfileManager.VERSION);
                            publishData.getQuickStoryModel().setItemDuet(ProfileManager.VERSION);
                            EditPermissionModel editPermissionModel2 = publishData.getEditPermissionModel();
                            if (editPermissionModel2 != null) {
                                editPermissionModel2.setDownloadType("3");
                            }
                            EditPermissionModel editPermissionModel3 = publishData.getEditPermissionModel();
                            if (editPermissionModel3 != null) {
                                editPermissionModel3.setShareToDailyType(ProfileManager.VERSION);
                            }
                            EditPermissionModel editPermissionModel4 = publishData.getEditPermissionModel();
                            if (editPermissionModel4 != null) {
                                editPermissionModel4.setDuetType(ProfileManager.VERSION);
                            }
                        }
                    } else {
                        publishData.getQuickStoryModel().setPermissionRefactor(0);
                        if (!C0TEN.LJIIZILJ(publishData)) {
                            EditPermissionModel editPermissionModel5 = publishData.getEditPermissionModel();
                            C748930TJg.LJIIJ(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.QUICK_STORY_PUBLISH_ATTACH, publishData.getCreationId(), null), editPermissionModel5);
                        }
                        EditPermissionModel editPermissionModel6 = publishData.getEditPermissionModel();
                        if (editPermissionModel6 != null) {
                            editPermissionModel6.setDownloadType("3");
                        }
                        EditPermissionModel editPermissionModel7 = publishData.getEditPermissionModel();
                        if (editPermissionModel7 != null) {
                            editPermissionModel7.setShareToDailyType(ProfileManager.VERSION);
                        }
                        EditPermissionModel editPermissionModel8 = publishData.getEditPermissionModel();
                        if (editPermissionModel8 != null) {
                            editPermissionModel8.setDuetType(ProfileManager.VERSION);
                        }
                    }
                    QuickStoryModel quickStoryModel2 = publishData.getQuickStoryModel();
                    if (quickStoryModel2 != null) {
                        quickStoryModel2.setNewStoryPublishFrom("video_post_page_bottom");
                    }
                    QuickStoryModel quickStoryModel3 = publishData.getQuickStoryModel();
                    if (quickStoryModel3 != null) {
                        quickStoryModel3.setFriendPanel(1);
                    }
                    QuickStoryModel quickStoryModel4 = publishData.getQuickStoryModel();
                    if (quickStoryModel4 != null) {
                        quickStoryModel4.set24Story(Boolean.TRUE);
                    }
                    if (C0TEN.LJIIZILJ(publishData)) {
                        EditPermissionModel editPermissionModel9 = publishData.getEditPermissionModel();
                        C745360T5n c745360T5n2 = new C745360T5n(AwemePermissionDependScene.QUICK_PUBLISH, publishData.getCreationId());
                        Lazy lazy2 = PublishPrivacyParamsOpt.LIZ;
                        if (PublishPrivacyParamsOpt.LIZ(publishData.getMobData().getEditReportModel().getShootWay())) {
                            permissionWrapper = new PermissionWrapper(C748930TJg.LJ(c745360T5n2, editPermissionModel9), C748930TJg.LIZIZ(c745360T5n2, editPermissionModel9), editPermissionModel9.getAllowRecommend(), C748930TJg.LIZLLL(c745360T5n2, editPermissionModel9), false, 0, C748930TJg.LIZ(c745360T5n2, editPermissionModel9));
                        } else {
                            Integer numLJFF2 = C748930TJg.LJFF(c745360T5n2, publishData.getQuickStoryModel());
                            if (numLJFF2 != null) {
                                iLJ = numLJFF2.intValue();
                            } else {
                                iLJ = C748930TJg.LJ(c745360T5n2, editPermissionModel9);
                            }
                            permissionWrapper = new PermissionWrapper(iLJ, C748930TJg.LIZIZ(c745360T5n2, editPermissionModel9), editPermissionModel9.getAllowRecommend(), C748930TJg.LIZLLL(c745360T5n2, editPermissionModel9), false, 0, C748930TJg.LIZJ(c745360T5n2, publishData.getQuickStoryModel()));
                        }
                        C0TAR c0tarPublishService = C763150Tpu.LIZIZ.publishService();
                        if (c0tarPublishService != null) {
                            c0tarPublishService.LIZIZ(permissionWrapper);
                        }
                    }
                    C747830TFa.LIZIZ(publishData.getEditPermissionModel(), publishData.getCreationId());
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" model is NOT PublishData");
                C0TC6.LIZ(StringBuilderCache.release(sb2));
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x009f  */
            @Override // X.C0TAR
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r13) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 577
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C746590TAg.LJFF(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
            }

            @Override // X.C0TAR
            public final void LJ(BaseShortVideoContext shortVideoContext, InterfaceC746600TAh quickPublishForDailyProgress) {
                CreationData creationData;
                LivePhotoDraftModel livePhotoModel;
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(quickPublishForDailyProgress, "quickPublishForDailyProgress");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C746620TAj.class.getSimpleName());
                sb.append("#dealQuickPublish");
                String strRelease = StringBuilderCache.release(sb);
                C0TC6.LIZ(strRelease);
                if (InfiniPublishExpOptExperiments$InfiniPublishExpOptNoNetWorkCheckSwitch.LIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f115792, C2268221DjV.LIZIZ());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(" fail:no net");
                    C0TC6.LIZ(StringBuilderCache.release(sb2));
                    return;
                }
                if (C2268221DjV.LIZ().getAccountService().isTeenModeOn()) {
                    RuntimeBehaviorManager.LIZ("TE");
                    CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), C739390Ssg.LIZJ(R.string.__res_0x7f1188ca));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" fail:teen mode");
                    C0TC6.LIZ(StringBuilderCache.release(sb3));
                    return;
                }
                if (quickPublishForDailyProgress.LIZIZ()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(" fail:rejectPublish");
                    C0TC6.LIZ(StringBuilderCache.release(sb4));
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(C746620TAj.class.getSimpleName());
                sb5.append("#clearSyncAndDownloadPermission");
                C0TC6.LIZ(StringBuilderCache.release(sb5));
                shortVideoContext.getEditPermissionModel().setDownloadType("3");
                shortVideoContext.getShareModel().setSyncPlatForms(null);
                shortVideoContext.getShareModel().setSyncOpen(false);
                VideoSyncModel.INSTANCE.videoSyncStatusLog("ShareModel_isSyncOpen", "6>>> isSyncOpen:false");
                C1G59.LIZJ(C1776250wDM.LIZIZ, "VEVideoPublishEditActivity shortCutPublish OnClick");
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                AVLocationBundle aVLocationBundleLIZIZ = C1GAI.LIZIZ(1, applicationLIZIZ);
                if (aVLocationBundleLIZIZ != null) {
                    shortVideoContext.latitude = String.valueOf(aVLocationBundleLIZIZ.getLatitude());
                    shortVideoContext.longitude = String.valueOf(aVLocationBundleLIZIZ.getLongitude());
                }
                if ((shortVideoContext instanceof CreationData) && (creationData = (CreationData) shortVideoContext) != null && CreationReviewerExtKt.LLZZZIL(creationData) && (((livePhotoModel = creationData.getLivePhotoModel()) != null && C0TWZ.LIZJ(livePhotoModel)) || C2268221DjV.LIZ().LJIIZILJ().LJJII(creationData))) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append(" transferSingleImage2Video");
                    C0TC6.LIZ(StringBuilderCache.release(sb6));
                    C2268221DjV.LIZ().LJIIZILJ().LJJIIZ((CreationData) shortVideoContext);
                }
                C748950TJi.LIZIZ.LIZIZ(C0TDB.LJIILIIL(shortVideoContext).LIZ, false);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease);
                sb7.append(" start");
                C0TC6.LIZ(StringBuilderCache.release(sb7));
                quickPublishForDailyProgress.start();
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(strRelease);
                sb8.append(" doQuickPublishDaily");
                C0TC6.LIZ(StringBuilderCache.release(sb8));
                quickPublishForDailyProgress.LIZ();
            }
        };
    }
}
